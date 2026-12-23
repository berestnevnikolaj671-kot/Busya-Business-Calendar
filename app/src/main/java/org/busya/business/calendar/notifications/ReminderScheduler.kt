package org.busya.business.calendar.notifications

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.RingtoneManager
import android.os.Build
import org.busya.business.calendar.data.DateUtils
import org.busya.business.calendar.data.RecurrenceEngine
import org.busya.business.calendar.model.Vault
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

data class ScheduledReminder(
    val key: String,
    val requestCode: Int,
    val triggerAtMs: Long,
    val eventStartMs: Long,
    val title: String,
    val body: String,
    val isPrivate: Boolean
)

/**
 * Reliable native Android reminder scheduler backed by AlarmManager.
 * Fixes HTML version limitation where notifications stopped when the browser tab closed.
 */
object ReminderScheduler {
    const val CHANNEL_ID = "busya_reminders"
    const val ACTION_REMINDER = "org.busya.business.calendar.ACTION_REMINDER"
    const val ACTION_SNOOZE = "org.busya.business.calendar.ACTION_SNOOZE"
    const val EXTRA_TITLE = "extra_title"
    const val EXTRA_BODY = "extra_body"
    const val EXTRA_KEY = "extra_key"
    const val EXTRA_REQ_CODE = "extra_req_code"
    const val EXTRA_SOUND = "extra_sound"

    private const val SCHEDULE_FILE = "reminder_schedule.json"
    private const val MAX_SCHEDULED = 60
    private const val HORIZON_DAYS = 30L

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (nm.getNotificationChannel(CHANNEL_ID) != null) return
        val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        val audioAttr = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_NOTIFICATION_EVENT)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Напоминания о событиях",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Точные уведомления о встречах и напоминаниях Busya Calendar"
            enableVibration(true)
            vibrationPattern = longArrayOf(0, 180, 90, 180)
            enableLights(true)
            setSound(soundUri, audioAttr)
            lockscreenVisibility = android.app.Notification.VISIBILITY_PUBLIC
        }
        nm.createNotificationChannel(channel)
    }

    fun canScheduleExact(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return true
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        return am.canScheduleExactAlarms()
    }

    fun rescheduleAll(context: Context, vault: Vault, soundEnabled: Boolean) {
        ensureChannel(context)
        val existing = loadSchedule(context)
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        // Cancel previously scheduled alarms
        for (item in existing) {
            cancelAlarm(context, am, item.requestCode)
        }

        val now = System.currentTimeMillis()
        val horizonMs = now + HORIZON_DAYS * 86_400_000L
        val hiddenCalIds = vault.calendars.filter { it.hidden }.map { it.id }.toSet()

        val occurrences = RecurrenceEngine.expandEvents(
            vault = vault,
            rangeStartMs = now - 60_000L,
            rangeEndMs = horizonMs,
            hiddenUnlocked = false, // Never leak hidden-vault reminders to system tray
            ignoreVisibility = true,
            ignoreSearch = true
        )

        val upcoming = mutableListOf<ScheduledReminder>()
        for (o in occurrences) {
            if (o.event.calendarId in hiddenCalIds) continue
            val rem = o.event.reminder
            if (rem < 0) continue
            val triggerMs = o.startMs - rem * 60_000L
            if (triggerMs <= now - 60_000L || triggerMs > horizonMs) continue
            val key = "${o.event.id}_${o.startMs}_$rem"
            val reqCode = (key.hashCode() and 0x7FFFFFFF)
            val isPriv = o.event.privacy == "private"
            val timeStr = if (o.event.allDay) "Весь день" else DateUtils.formatTime(o.startMs)
            val title = if (isPriv) "🔒 Личное событие" else o.event.title
            val body = if (isPriv) timeStr else buildString {
                append(timeStr)
                if (o.event.location.isNotBlank()) append(" • ${o.event.location}")
            }
            upcoming.add(
                ScheduledReminder(
                    key = key,
                    requestCode = reqCode,
                    triggerAtMs = maxOf(triggerMs, now + 1_500L),
                    eventStartMs = o.startMs,
                    title = title,
                    body = body,
                    isPrivate = isPriv
                )
            )
        }

        val limited = upcoming.sortedBy { it.triggerAtMs }.take(MAX_SCHEDULED)
        saveSchedule(context, limited)
        for (item in limited) {
            scheduleExactOrFallback(context, am, item, soundEnabled)
        }
    }

    fun restoreFromDisk(context: Context) {
        ensureChannel(context)
        val prefs = context.getSharedPreferences("busya_cal_prefs", Context.MODE_PRIVATE)
        val sound = try {
            val raw = prefs.getString("prefs_json", null)
            if (raw != null) JSONObject(raw).optBoolean("notifSound", true) else true
        } catch (_: Exception) { true }

        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val now = System.currentTimeMillis()
        val items = loadSchedule(context).filter { it.triggerAtMs > now - 30_000L }
        saveSchedule(context, items)
        for (item in items) {
            scheduleExactOrFallback(context, am, item.copy(triggerAtMs = maxOf(item.triggerAtMs, now + 1_500L)), sound)
        }
    }

    fun scheduleSnooze(context: Context, title: String, body: String, key: String, soundEnabled: Boolean, delayMin: Int = 10) {
        ensureChannel(context)
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val snoozeKey = "${key}_snz_${System.currentTimeMillis()}"
        val reqCode = (snoozeKey.hashCode() and 0x7FFFFFFF)
        val item = ScheduledReminder(
            key = snoozeKey,
            requestCode = reqCode,
            triggerAtMs = System.currentTimeMillis() + delayMin * 60_000L,
            eventStartMs = System.currentTimeMillis(),
            title = title,
            body = "$body (отложено)",
            isPrivate = false
        )
        scheduleExactOrFallback(context, am, item, soundEnabled)
    }

    fun cancelAll(context: Context) {
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        for (item in loadSchedule(context)) {
            cancelAlarm(context, am, item.requestCode)
        }
        File(context.filesDir, SCHEDULE_FILE).delete()
    }

    private fun scheduleExactOrFallback(
        context: Context,
        am: AlarmManager,
        item: ScheduledReminder,
        soundEnabled: Boolean
    ) {
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            action = ACTION_REMINDER
            putExtra(EXTRA_TITLE, item.title)
            putExtra(EXTRA_BODY, item.body)
            putExtra(EXTRA_KEY, item.key)
            putExtra(EXTRA_REQ_CODE, item.requestCode)
            putExtra(EXTRA_SOUND, soundEnabled)
        }
        val pi = PendingIntent.getBroadcast(
            context,
            item.requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        try {
            if (canScheduleExact(context)) {
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, item.triggerAtMs, pi)
            } else {
                am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, item.triggerAtMs, pi)
            }
        } catch (_: SecurityException) {
            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, item.triggerAtMs, pi)
        }
    }

    private fun cancelAlarm(context: Context, am: AlarmManager, requestCode: Int) {
        val intent = Intent(context, ReminderReceiver::class.java).apply { action = ACTION_REMINDER }
        val pi = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
        if (pi != null) {
            am.cancel(pi)
            pi.cancel()
        }
    }

    private fun saveSchedule(context: Context, items: List<ScheduledReminder>) {
        val arr = JSONArray()
        for (it in items) {
            arr.put(JSONObject().apply {
                put("key", it.key)
                put("reqCode", it.requestCode)
                put("triggerAtMs", it.triggerAtMs)
                put("eventStartMs", it.eventStartMs)
                put("title", it.title)
                put("body", it.body)
                put("isPrivate", it.isPrivate)
            })
        }
        File(context.filesDir, SCHEDULE_FILE).writeText(arr.toString(), Charsets.UTF_8)
    }

    private fun loadSchedule(context: Context): List<ScheduledReminder> {
        val file = File(context.filesDir, SCHEDULE_FILE)
        if (!file.exists()) return emptyList()
        return try {
            val arr = JSONArray(file.readText(Charsets.UTF_8))
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    add(
                        ScheduledReminder(
                            key = o.optString("key"),
                            requestCode = o.optInt("reqCode"),
                            triggerAtMs = o.optLong("triggerAtMs"),
                            eventStartMs = o.optLong("eventStartMs"),
                            title = o.optString("title"),
                            body = o.optString("body"),
                            isPrivate = o.optBoolean("isPrivate", false)
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
