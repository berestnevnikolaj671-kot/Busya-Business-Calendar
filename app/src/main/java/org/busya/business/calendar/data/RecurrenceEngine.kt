package org.busya.business.calendar.data

import org.busya.business.calendar.model.CalendarItem
import org.busya.business.calendar.model.EventOccurrence
import org.busya.business.calendar.model.Vault
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

object RecurrenceEngine {
    fun expandEvents(
        vault: Vault,
        rangeStartMs: Long,
        rangeEndMs: Long,
        hiddenUnlocked: Boolean = false,
        searchQuery: String = "",
        ignoreVisibility: Boolean = false,
        ignoreSearch: Boolean = false,
        capUnboundedToMs: Long? = null
    ): List<EventOccurrence> {
        val visibleCalIds = vault.calendars
            .filter { !it.deleted && (!it.hidden || hiddenUnlocked) && (ignoreVisibility || it.visible) }
            .map { it.id }
            .toSet()

        val calById = vault.calendars.associateBy { it.id }
        val cliById = vault.clients.filter { !it.deleted }.associateBy { it.id }
        val q = searchQuery.trim().lowercase()
        val zone = ZoneId.systemDefault()
        val results = mutableListOf<EventOccurrence>()

        for (ev in vault.events) {
            if (ev.deleted) continue
            if (ev.calendarId !in visibleCalIds) continue
            if (!ignoreSearch && q.isNotEmpty()) {
                val calName = calById[ev.calendarId]?.name ?: ""
                val cliName = cliById[ev.clientId]?.name ?: ""
                val hay = listOf(ev.title, ev.location, ev.notes, ev.tags.joinToString(" "), cliName, calName)
                    .joinToString(" ").lowercase()
                if (!hay.contains(q)) continue
            }

            val baseStartDt = DateUtils.parseDateTime(ev.start) ?: continue
            val baseEndDt = DateUtils.parseDateTime(ev.end) ?: baseStartDt.plusHours(1)
            val baseStartMs = baseStartDt.atZone(zone).toInstant().toEpochMilli()
            val baseEndMs = baseEndDt.atZone(zone).toInstant().toEpochMilli()

            val allDaySpanDays = if (ev.allDay) DateUtils.dayDiff(baseStartDt.toLocalDate(), baseEndDt.toLocalDate()) else 0
            val durMs = maxOf(if (ev.allDay) 86_340_000L else 60_000L, baseEndMs - baseStartMs)
            val rep = ev.repeat
            val exset = ev.exdates.toSet()

            fun makeOccEnd(occStartDt: LocalDateTime, occStartMs: Long): Long = if (ev.allDay) {
                occStartDt.toLocalDate().plusDays(allDaySpanDays.toLong())
                    .atTime(23, 59, 0)
                    .atZone(zone).toInstant().toEpochMilli()
            } else {
                occStartMs + durMs
            }

            if (rep.freq.isEmpty() || rep.freq == "none") {
                val occEndMs = makeOccEnd(baseStartDt, baseStartMs)
                if (baseStartMs <= rangeEndMs && occEndMs >= rangeStartMs) {
                    results.add(EventOccurrence(ev, baseStartMs, occEndMs, DateUtils.toIsoDate(baseStartDt.toLocalDate())))
                }
                continue
            }

            val hasCount = rep.count > 0
            val hasUntil = DateUtils.isValidDateStr(rep.until)
            val isUnbounded = !hasCount && !hasUntil
            val effEndMs = if (isUnbounded && capUnboundedToMs != null) minOf(rangeEndMs, capUnboundedToMs) else rangeEndMs
            val untilMs = if (hasUntil) DateUtils.parseLocalDateTimeMs(rep.until, "23:59") else Long.MAX_VALUE
            val maxCount = if (hasCount) rep.count else 12_000
            val weekdays = if (rep.weekdays.isNotEmpty()) rep.weekdays else listOf(DateUtils.jsDow(baseStartDt.toLocalDate()))

            var generated = 0
            var safety = 0

            when (rep.freq) {
                "monthly" -> {
                    val rangeStartDate = DateUtils.msToLocalDate(rangeStartMs)
                    var monthIdx = if (!hasCount && baseStartMs < rangeStartMs) {
                        maxOf(0, (rangeStartDate.year - baseStartDt.year) * 12 + (rangeStartDate.monthValue - baseStartDt.monthValue) - 2)
                    } else 0
                    while (safety < 12_000) {
                        safety++
                        val cur = baseStartDt.plusMonths(monthIdx++.toLong())
                        val curMs = cur.atZone(zone).toInstant().toEpochMilli()
                        if (curMs > effEndMs || curMs > untilMs || generated >= maxCount) break
                        generated++
                        val occEndMs = makeOccEnd(cur, curMs)
                        val ds = DateUtils.toIsoDate(cur.toLocalDate())
                        if (ds !in exset && occEndMs >= rangeStartMs) {
                            results.add(EventOccurrence(ev, curMs, occEndMs, ds))
                        }
                    }
                }
                "yearly" -> {
                    val rangeStartDate = DateUtils.msToLocalDate(rangeStartMs)
                    var yearIdx = if (!hasCount && baseStartMs < rangeStartMs) {
                        maxOf(0, rangeStartDate.year - baseStartDt.year - 2)
                    } else 0
                    while (safety < 12_000) {
                        safety++
                        val cur = baseStartDt.plusYears(yearIdx++.toLong())
                        val curMs = cur.atZone(zone).toInstant().toEpochMilli()
                        if (curMs > effEndMs || curMs > untilMs || generated >= maxCount) break
                        generated++
                        val occEndMs = makeOccEnd(cur, curMs)
                        val ds = DateUtils.toIsoDate(cur.toLocalDate())
                        if (ds !in exset && occEndMs >= rangeStartMs) {
                            results.add(EventOccurrence(ev, curMs, occEndMs, ds))
                        }
                    }
                }
                else -> {
                    var cur = baseStartDt
                    if (!hasCount && baseStartMs < rangeStartMs - 7L * 86_400_000L) {
                        val diff = Duration.between(baseStartDt.toLocalDate().atStartOfDay(), DateUtils.msToLocalDate(rangeStartMs).atStartOfDay()).toDays() - 2
                        if (diff > 0) cur = cur.plusDays(diff)
                    }
                    while (safety < 12_000) {
                        safety++
                        val curMs = cur.atZone(zone).toInstant().toEpochMilli()
                        if (curMs > effEndMs || curMs > untilMs || generated >= maxCount) break
                        val dow = DateUtils.jsDow(cur.toLocalDate())
                        val hit = when (rep.freq) {
                            "daily" -> true
                            "weekdays" -> dow in 1..5
                            "weekly" -> dow in weekdays
                            else -> false
                        }
                        if (hit) {
                            generated++
                            val occEndMs = makeOccEnd(cur, curMs)
                            val ds = DateUtils.toIsoDate(cur.toLocalDate())
                            if (ds !in exset && curMs <= effEndMs && occEndMs >= rangeStartMs) {
                                results.add(EventOccurrence(ev, curMs, occEndMs, ds))
                            }
                        }
                        cur = cur.plusDays(1)
                    }
                }
            }
        }

        results.sortBy { it.startMs }
        return results
    }

    fun activeCalendars(vault: Vault, hiddenUnlocked: Boolean): List<CalendarItem> =
        vault.calendars.filter { !it.deleted && (!it.hidden || hiddenUnlocked) }

    fun defaultCalendar(vault: Vault, hiddenUnlocked: Boolean): CalendarItem =
        activeCalendars(vault, hiddenUnlocked).firstOrNull()
            ?: vault.calendars.firstOrNull { !it.deleted }
            ?: CalendarItem("cal_personal", "Личное", "#d4af37")

    fun dateRangeForMonth(date: LocalDate): Pair<Long, Long> {
        val first = date.withDayOfMonth(1)
        val last = date.withDayOfMonth(date.lengthOfMonth())
        return DateUtils.startOfDayMs(first) to DateUtils.endOfDayMs(last)
    }
}
