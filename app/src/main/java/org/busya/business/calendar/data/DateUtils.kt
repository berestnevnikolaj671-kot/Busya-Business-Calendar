package org.busya.business.calendar.data

import org.busya.business.calendar.model.EventOccurrence
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

object DateUtils {
    val RU_LOCALE = Locale("ru", "RU")
    val ISO_DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val TIME_HM: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
    val ISO_DT: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm")

    fun today(): LocalDate = LocalDate.now()

    fun toIsoDate(date: LocalDate): String = date.format(ISO_DATE)

    fun toIsoDateTime(dt: LocalDateTime): String = dt.format(ISO_DT)

    fun formatTime(ms: Long, zone: ZoneId = ZoneId.systemDefault()): String =
        Instant.ofEpochMilli(ms).atZone(zone).toLocalTime().format(TIME_HM)

    fun formatTime(time: LocalTime): String = time.format(TIME_HM)

    fun isValidDateStr(s: String?): Boolean =
        s != null && Regex("^\\d{4}-\\d{2}-\\d{2}$").matches(s)

    fun parseDate(s: String?, fallback: LocalDate = LocalDate.now()): LocalDate = try {
        if (isValidDateStr(s)) LocalDate.parse(s, ISO_DATE) else fallback
    } catch (_: Exception) { fallback }

    fun parseTime(s: String?, fallback: LocalTime = LocalTime.of(10, 0)): LocalTime = try {
        if (!s.isNullOrBlank()) LocalTime.parse(s.take(5), TIME_HM) else fallback
    } catch (_: Exception) { fallback }

    fun parseDateTime(raw: String?): LocalDateTime? {
        if (raw.isNullOrBlank()) return null
        return try {
            val clean = raw.trim()
            if (clean.length == 10) {
                LocalDate.parse(clean, ISO_DATE).atStartOfDay()
            } else {
                val datePart = clean.substring(0, 10)
                val timePart = if (clean.length >= 16) clean.substring(11, 16) else "00:00"
                LocalDateTime.of(LocalDate.parse(datePart, ISO_DATE), LocalTime.parse(timePart, TIME_HM))
            }
        } catch (_: Exception) { null }
    }

    fun parseLocalDateTimeMs(dateStr: String, timeStr: String): Long =
        LocalDateTime.of(parseDate(dateStr), parseTime(timeStr))
            .atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

    fun msToLocalDate(ms: Long): LocalDate =
        Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault()).toLocalDate()

    fun msToLocalDateTime(ms: Long): LocalDateTime =
        Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault()).toLocalDateTime()

    fun startOfDayMs(date: LocalDate): Long =
        date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()

    fun endOfDayMs(date: LocalDate): Long =
        date.atTime(23, 59, 59, 999_000_000).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

    /** JS-compatible day of week: 0=Sunday, 1=Monday .. 6=Saturday */
    fun jsDow(date: LocalDate): Int = when (date.dayOfWeek) {
        DayOfWeek.SUNDAY -> 0
        DayOfWeek.MONDAY -> 1
        DayOfWeek.TUESDAY -> 2
        DayOfWeek.WEDNESDAY -> 3
        DayOfWeek.THURSDAY -> 4
        DayOfWeek.FRIDAY -> 5
        DayOfWeek.SATURDAY -> 6
    }

    fun weekStart(date: LocalDate, weekStartPref: Int): LocalDate {
        val diff = (jsDow(date) - weekStartPref + 7) % 7
        return date.minusDays(diff.toLong())
    }

    fun dayDiff(start: LocalDate, end: LocalDate): Int =
        ChronoUnit.DAYS.between(start, end).toInt().coerceAtLeast(0)

    fun getOccurrenceSpanDays(o: EventOccurrence, maxDays: Int = 42): Int {
        val sDate = msToLocalDate(o.startMs)
        val effEndMs = if (!o.event.allDay && o.endMs > o.startMs) {
            val endDt = msToLocalDateTime(o.endMs)
            if (endDt.hour == 0 && endDt.minute == 0) o.endMs - 1 else o.endMs
        } else o.endMs
        return dayDiff(sDate, msToLocalDate(effEndMs)).coerceAtMost(maxDays)
    }

    fun clippedHoursInRange(occStartMs: Long, occEndMs: Long, allDay: Boolean, rangeStartMs: Long, rangeEndMs: Long): Double {
        if (allDay) {
            val sMs = maxOf(occStartMs, rangeStartMs)
            val eMs = minOf(occEndMs, rangeEndMs)
            if (eMs < sMs) return 0.0
            val days = dayDiff(msToLocalDate(sMs), msToLocalDate(eMs)) + 1
            return days.coerceAtLeast(0) * 8.0
        }
        val sMs = maxOf(occStartMs, rangeStartMs)
        val eMs = minOf(occEndMs, rangeEndMs)
        return if (eMs <= sMs) 0.0 else (eMs - sMs) / 3_600_000.0
    }

    fun monthTitle(date: LocalDate): String {
        val fmt = DateTimeFormatter.ofPattern("LLLL yyyy", RU_LOCALE)
        return date.format(fmt).replaceFirstChar { it.titlecase(RU_LOCALE) }
    }

    fun shortMonthTitle(date: LocalDate): String {
        val fmt = DateTimeFormatter.ofPattern("LLL", RU_LOCALE)
        return date.format(fmt).trimEnd('.')
    }

    fun dayLabel(date: LocalDate): String {
        val fmt = DateTimeFormatter.ofPattern("EEEE, d MMMM", RU_LOCALE)
        return date.format(fmt).replaceFirstChar { it.titlecase(RU_LOCALE) }
    }

    fun dayShortLabel(date: LocalDate): String {
        val fmt = DateTimeFormatter.ofPattern("EEE, d MMM", RU_LOCALE)
        return date.format(fmt)
    }
}
