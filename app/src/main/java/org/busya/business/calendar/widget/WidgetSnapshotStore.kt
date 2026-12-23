package org.busya.business.calendar.widget

import android.content.Context
import org.busya.business.calendar.data.DateUtils
import org.busya.business.calendar.data.RecurrenceEngine
import org.busya.business.calendar.model.AppPrefs
import org.busya.business.calendar.model.Vault
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.time.LocalDate

data class WidgetEventRow(
    val title: String,
    val meta: String,
    val colorHex: String
)

/**
 * Stores a sanitized, non-sensitive snapshot of the next 7 days of upcoming events
 * so the home screen widget stays responsive while the E2EE vault is locked.
 * Hidden-vault calendars are NEVER exported to the widget.
 */
object WidgetSnapshotStore {
    private const val SNAPSHOT_FILE = "widget_snapshot.json"

    fun updateSnapshot(context: Context, vault: Vault, prefs: AppPrefs) {
        if (!prefs.widgetEnabled) {
            clearSnapshot(context)
            BusyaWidgetProvider.refreshAll(context)
            return
        }
        val today = LocalDate.now()
        val startMs = DateUtils.startOfDayMs(today)
        val endMs = DateUtils.endOfDayMs(today.plusDays(7))
        val calById = vault.calendars.associateBy { it.id }
        val hiddenCalIds = vault.calendars.filter { it.hidden }.map { it.id }.toSet()
        val nowMs = System.currentTimeMillis()

        val occurrences = RecurrenceEngine.expandEvents(
            vault = vault,
            rangeStartMs = startMs,
            rangeEndMs = endMs,
            hiddenUnlocked = false,
            ignoreVisibility = false,
            ignoreSearch = true
        ).filter { it.event.calendarId !in hiddenCalIds && it.endMs >= nowMs }
            .take(20)

        val arr = JSONArray()
        for (o in occurrences) {
            val cal = calById[o.event.calendarId]
            val isPriv = o.event.privacy == "private" && prefs.widgetMaskPrivate
            val title = if (isPriv) "🔒 Личное событие" else o.event.title
            val d = DateUtils.msToLocalDate(o.startMs)
            val datePrefix = when (d) {
                today -> "Сегодня"
                today.plusDays(1) -> "Завтра"
                else -> DateUtils.dayShortLabel(d)
            }
            val timePart = if (o.event.allDay) "весь день" else "${DateUtils.formatTime(o.startMs)}–${DateUtils.formatTime(o.endMs)}"
            val locPart = if (!isPriv && o.event.location.isNotBlank()) " • ${o.event.location}" else ""
            arr.put(JSONObject().apply {
                put("title", title)
                put("meta", "$datePrefix, $timePart$locPart")
                put("color", cal?.color ?: "#d4af37")
            })
        }
        File(context.filesDir, SNAPSHOT_FILE).writeText(arr.toString(), Charsets.UTF_8)
        BusyaWidgetProvider.refreshAll(context)
    }

    fun loadSnapshot(context: Context): List<WidgetEventRow> {
        val file = File(context.filesDir, SNAPSHOT_FILE)
        if (!file.exists()) return emptyList()
        return try {
            val arr = JSONArray(file.readText(Charsets.UTF_8))
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    add(
                        WidgetEventRow(
                            title = o.optString("title", "Событие"),
                            meta = o.optString("meta", ""),
                            colorHex = o.optString("color", "#d4af37")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun clearSnapshot(context: Context) {
        File(context.filesDir, SNAPSHOT_FILE).delete()
    }
}
