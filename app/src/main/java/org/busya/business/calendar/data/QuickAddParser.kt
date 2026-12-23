package org.busya.business.calendar.data

import org.busya.business.calendar.model.CalendarItem
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import kotlin.math.roundToInt

data class ParsedQuickEvent(
    val title: String,
    val dateStr: String,
    val startTime: String,
    val endDateStr: String,
    val endTime: String,
    val durMin: Int,
    val allDay: Boolean,
    val tags: List<String>,
    val calendarId: String
)

object QuickAddParser {
    fun parse(raw: String, calendars: List<CalendarItem>, defaultCalendarId: String): ParsedQuickEvent {
        var text = raw.trim()
        val now = LocalDate.now()
        var date = now
        var startH = 10
        var startM = 0
        var hasTime = false
        var durMin = 60
        val tags = mutableListOf<String>()
        var calendarId = defaultCalendarId

        // 1. Tags (#работа)
        val tagRegex = Regex("#([^\\s#,;]+)")
        text = tagRegex.replace(text) { m ->
            val t = m.groupValues[1]
            tags.add("#$t")
            val match = calendars.firstOrNull { !it.deleted && it.name.lowercase().contains(t.lowercase()) }
            if (match != null) calendarId = match.id
            ""
        }

        // 2. Duration (unit mandatory so "на 2 этаже" is untouched)
        val durRegex = Regex("(^|[\\s,;])на\\s+(\\d+(?:[.,]\\d+)?)\\s*(ч|час|часа|часов|м|мин|минут)\\.?(?=$|[\\s,;!?])", RegexOption.IGNORE_CASE)
        text = durRegex.replace(text) { m ->
            val pre = m.groupValues[1]
            val num = m.groupValues[2].replace(',', '.').toDoubleOrNull() ?: 1.0
            val unit = m.groupValues[3]
            durMin = if (unit.lowercase().startsWith("м")) {
                maxOf(15, num.roundToInt())
            } else {
                maxOf(15, (num * 60).roundToInt())
            }
            pre
        }

        // 3. Time ("в 15:30", "15:30", "в 9ч")
        val timeColonRegex = Regex("(^|[\\s,;])(?:в\\s+)?([01]?\\d|2[0-3]):([0-5]\\d)(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE)
        timeColonRegex.find(text)?.let { m ->
            startH = m.groupValues[2].toInt()
            startM = m.groupValues[3].toInt()
            hasTime = true
            text = text.replaceRange(m.range, m.groupValues[1])
        }
        if (!hasTime) {
            val timeHourRegex = Regex("(^|[\\s,;])в\\s+([01]?\\d|2[0-3])(?:\\s*ч\\.?)?(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE)
            timeHourRegex.find(text)?.let { m ->
                startH = m.groupValues[2].toInt()
                startM = 0
                hasTime = true
                text = text.replaceRange(m.range, m.groupValues[1])
            }
        }

        // 4. Relative / Cyrillic date keywords & dd.MM(.yyyy)
        val reAfterTomorrow = Regex("(^|[\\s,;])послезавтра(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE)
        val reTomorrow = Regex("(^|[\\s,;])завтра(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE)
        val reToday = Regex("(^|[\\s,;])сегодня(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE)

        when {
            reAfterTomorrow.containsMatchIn(text) -> {
                date = date.plusDays(2)
                text = reAfterTomorrow.replace(text, "$1")
            }
            reTomorrow.containsMatchIn(text) -> {
                date = date.plusDays(1)
                text = reTomorrow.replace(text, "$1")
            }
            reToday.containsMatchIn(text) -> {
                text = reToday.replace(text, "$1")
            }
            else -> {
                val dateRegex = Regex("(^|[\\s,;(])(\\d{1,2})\\.(\\d{1,2})(?:\\.(\\d{4}))?(?=$|[\\s,;.)!?])")
                var matchedDate = false
                for (m in dateRegex.findAll(text)) {
                    val dd = m.groupValues[2].toIntOrNull() ?: continue
                    val mm = m.groupValues[3].toIntOrNull() ?: continue
                    val yy = m.groupValues[4].toIntOrNull() ?: now.year
                    if (mm !in 1..12 || dd !in 1..31) continue
                    val cand = try { LocalDate.of(yy, mm, dd) } catch (_: Exception) { continue }
                    date = cand
                    text = text.replaceRange(m.range, m.groupValues[1])
                    matchedDate = true
                    break
                }
                if (!matchedDate) {
                    val dows = listOf(
                        Regex("(^|[\\s,;])(?:в\\s+)?(понедельник|пн)(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE) to 1,
                        Regex("(^|[\\s,;])(?:во?\\s+)?(вторник|вт)(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE) to 2,
                        Regex("(^|[\\s,;])(?:в\\s+)?(среду|среда|ср)(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE) to 3,
                        Regex("(^|[\\s,;])(?:в\\s+)?(четверг|чт)(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE) to 4,
                        Regex("(^|[\\s,;])(?:в\\s+)?(пятницу|пятница|пт)(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE) to 5,
                        Regex("(^|[\\s,;])(?:в\\s+)?(субботу|суббота|сб)(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE) to 6,
                        Regex("(^|[\\s,;])(?:в\\s+)?(воскресенье|вс)(?=$|[\\s,;.)!?])", RegexOption.IGNORE_CASE) to 0
                    )
                    for ((re, targetDow) in dows) {
                        if (re.containsMatchIn(text)) {
                            val delta = ((targetDow - DateUtils.jsDow(date) + 7) % 7).let { if (it == 0) 7 else it }
                            date = date.plusDays(delta.toLong())
                            text = re.replace(text, "$1")
                            break
                        }
                    }
                }
            }
        }

        val title = text
            .replace(Regex("\\s*,\\s*,+"), ",")
            .trim(' ', ',', ';', '\t')
            .replace(Regex("\\s+"), " ")
            .ifEmpty { "Новое событие" }

        val startDt = LocalDateTime.of(date, LocalTime.of(startH, startM))
        val endDt = startDt.plusMinutes(durMin.toLong())
        return ParsedQuickEvent(
            title = title,
            dateStr = DateUtils.toIsoDate(startDt.toLocalDate()),
            startTime = DateUtils.formatTime(startDt.toLocalTime()),
            endDateStr = DateUtils.toIsoDate(endDt.toLocalDate()),
            endTime = DateUtils.formatTime(endDt.toLocalTime()),
            durMin = durMin,
            allDay = !hasTime,
            tags = tags,
            calendarId = calendarId
        )
    }
}
