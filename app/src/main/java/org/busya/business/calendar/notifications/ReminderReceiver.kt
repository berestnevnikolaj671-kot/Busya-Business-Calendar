package org.busya.business.calendar.notifications

import android.Manifest
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import org.busya.business.calendar.MainActivity
import org.busya.business.calendar.R

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            ReminderScheduler.ACTION_SNOOZE -> {
                val title = intent.getStringExtra(ReminderScheduler.EXTRA_TITLE) ?: "Напоминание"
                val body = intent.getStringExtra(ReminderScheduler.EXTRA_BODY) ?: ""
                val key = intent.getStringExtra(ReminderScheduler.EXTRA_KEY) ?: "snz"
                val reqCode = intent.getIntExtra(ReminderScheduler.EXTRA_REQ_CODE, 0)
                val sound = intent.getBooleanExtra(ReminderScheduler.EXTRA_SOUND, true)
                val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                nm.cancel(reqCode)
                ReminderScheduler.scheduleSnooze(context, title, body, key, sound, delayMin = 10)
            }
            ReminderScheduler.ACTION_REMINDER -> {
                val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
                val wakeLock = pm?.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "busya:reminder")
                try {
                    wakeLock?.acquire(5_000L)
                    val title = intent.getStringExtra(ReminderScheduler.EXTRA_TITLE) ?: "Busya Calendar"
                    val body = intent.getStringExtra(ReminderScheduler.EXTRA_BODY) ?: "Скоро начнётся событие"
                    val key = intent.getStringExtra(ReminderScheduler.EXTRA_KEY) ?: "rem"
                    val reqCode = intent.getIntExtra(ReminderScheduler.EXTRA_REQ_CODE, key.hashCode())
                    val sound = intent.getBooleanExtra(ReminderScheduler.EXTRA_SOUND, true)
                    showNotification(context, title, body, key, reqCode, sound)
                } finally {
                    if (wakeLock?.isHeld == true) wakeLock.release()
                }
            }
        }
    }

    companion object {
        fun showNotification(
            context: Context,
            title: String,
            body: String,
            key: String,
            notifId: Int,
            soundEnabled: Boolean = true
        ) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                if (!granted) return
            }
            ReminderScheduler.ensureChannel(context)

            val openIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val openPi = PendingIntent.getActivity(
                context,
                notifId,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val snoozeIntent = Intent(context, ReminderReceiver::class.java).apply {
                action = ReminderScheduler.ACTION_SNOOZE
                putExtra(ReminderScheduler.EXTRA_TITLE, title)
                putExtra(ReminderScheduler.EXTRA_BODY, body)
                putExtra(ReminderScheduler.EXTRA_KEY, key)
                putExtra(ReminderScheduler.EXTRA_REQ_CODE, notifId)
                putExtra(ReminderScheduler.EXTRA_SOUND, soundEnabled)
            }
            val snoozePi = PendingIntent.getBroadcast(
                context,
                notifId + 1,
                snoozeIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val builder = NotificationCompat.Builder(context, ReminderScheduler.CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(NotificationCompat.BigTextStyle().bigText(body))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setCategory(NotificationCompat.CATEGORY_EVENT)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setAutoCancel(true)
                .setContentIntent(openPi)
                .addAction(0, "Отложить 10 мин", snoozePi)

            if (!soundEnabled) {
                builder.setSilent(true)
            } else {
                builder.setDefaults(NotificationCompat.DEFAULT_ALL)
            }

            val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            nm.notify(notifId, builder.build())
        }
    }
}
