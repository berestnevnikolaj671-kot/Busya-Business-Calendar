package org.busya.business.calendar.data

import org.busya.business.calendar.model.Attendee
import org.busya.business.calendar.model.CalendarEvent
import org.busya.business.calendar.model.RepeatRule
import org.busya.business.calendar.model.newUid
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt

object IcsCodec {
    private val DOW_MAP = arrayOf("SU", "MO", "TU", "WE", "TH", "FR", "SA")
    private val DOW_REV = mapOf("SU" to 0, "MO" to 1, "TU" to 2, "WE" to 3, "TH" to 4, "FR" to 5, "SA" to 6)
    private val UTC_FMT = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'")
    private val DATE_FMT = DateTimeFormatter.ofPattern("yyyyMMdd")

    private fun esc(s: String): String = s
        .replace("\\", "\\\\")
        .replace(";", "\\;")
        .replace(",", "\\,")
        .replace("\r\n", "\\n")
        .replace("\n", "\\n")

    private fun unesc(s: String): String = s
        .replace("\\n", "\n", ignoreCase = true)
        .replace("\\,", ",")
        .replace("\\;", ";")
        .replace("\\\\", "\\")

    private fun toIcsDate(dtStr: String, allDay: Boolean): String {
        val dt = DateUtils.parseDateTime(dtStr) ?: LocalDateTime.now()
        return if (allDay) dt.toLocalDate().format(DATE_FMT)
        else dt.atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneOffset.UTC).format(UTC_FMT)
    }

    fun buildIcs(events: List<CalendarEvent>): String {
        val lines = mutableListOf(
            "BEGIN:VCALENDAR",
            "VERSION:2.0",
            "PRODID:-//Busya Calendar//Kotlin//RU",
            "CALSCALE:GREGORIAN"
        )
        val stamp = Instant.now().atZone(ZoneOffset.UTC).format(UTC_FMT)
        for (ev in events) {
            lines.add("BEGIN:VEVENT")
            val uidVal = ev.icsUid.ifEmpty { "${ev.id}@busya.local" }
            lines.add("UID:$uidVal")
            lines.add("DTSTAMP:$stamp")
            if (ev.allDay) {
                lines.add("DTSTART;VALUE=DATE:${toIcsDate(ev.start, true)}")
                val endDt = DateUtils.parseDateTime(ev.end)?.toLocalDate() ?: DateUtils.parseDate(ev.start.take(10))
                lines.add("DTEND;VALUE=DATE:${endDt.plusDays(1).format(DATE_FMT)}")
            } else {
                lines.add("DTSTART:${toIcsDate(ev.start, false)}")
                lines.add("DTEND:${toIcsDate(ev.end, false)}")
            }
            val rep = ev.repeat
            if (rep.freq.isNotEmpty() && rep.freq != "none") {
                var rule = when (rep.freq) {
                    "daily" -> "FREQ=DAILY"
                    "weekdays" -> "FREQ=WEEKLY;BYDAY=MO,TU,WE,TH,FR"
                    "weekly" -> {
                        val wds = if (rep.weekdays.isNotEmpty()) rep.weekdays else {
                            val d = DateUtils.parseDate(ev.start.take(10))
                            listOf(DateUtils.jsDow(d))
                        }
                        "FREQ=WEEKLY;BYDAY=${wds.joinToString(",") { DOW_MAP[it.coerceIn(0, 6)] }}"
                    }
                    "monthly" -> "FREQ=MONTHLY"
                    "yearly" -> "FREQ=YEARLY"
                    else -> ""
                }
                if (rule.isNotEmpty()) {
                    if (rep.count > 0) rule += ";COUNT=${rep.count}"
                    else if (DateUtils.isValidDateStr(rep.until)) {
                        rule += if (ev.allDay) ";UNTIL=${rep.until.replace("-", "")}"
                        else ";UNTIL=${toIcsDate("${rep.until}T23:59", false)}"
                    }
                    lines.add("RRULE:$rule")
                }
            }
            for (ds in ev.exdates) {
                if (!DateUtils.isValidDateStr(ds)) continue
                if (ev.allDay) lines.add("EXDATE;VALUE=DATE:${ds.replace("-", "")}")
                else {
                    val t = if (ev.start.length >= 16) ev.start.substring(11, 16) else "00:00"
                    lines.add("EXDATE:${toIcsDate("${ds}T$t", false)}")
                }
            }
            lines.add("SUMMARY:${esc(ev.title.replace("\n", " "))}")
            if (ev.location.isNotEmpty()) lines.add("LOCATION:${esc(ev.location)}")
            if (ev.notes.isNotEmpty()) lines.add("DESCRIPTION:${esc(ev.notes)}")
            for (att in ev.effectiveAttendees()) {
                val ps = when (att.status) {
                    "accepted" -> "ACCEPTED"
                    "declined" -> "DECLINED"
                    "tentative" -> "TENTATIVE"
                    else -> "NEEDS-ACTION"
                }
                lines.add("ATTENDEE;PARTSTAT=$ps:mailto:${att.email}")
            }
            if (ev.reminder >= 0) {
                lines.add("BEGIN:VALARM")
                lines.add("ACTION:DISPLAY")
                lines.add("DESCRIPTION:${esc(ev.title.ifEmpty { "Напоминание" })}")
                lines.add("TRIGGER:-PT${ev.reminder}M")
                lines.add("END:VALARM")
            }
            lines.add("END:VEVENT")
        }
        lines.add("END:VCALENDAR")
        return lines.joinToString("\r\n")
    }

    fun parseIcs(text: String, defaultCalendarId: String): List<CalendarEvent> {
        val unfolded = text.replace(Regex("\r?\n[ \t]"), "")
        val blocks = unfolded.split("BEGIN:VEVENT").drop(1)
        val out = mutableListOf<CalendarEvent>()
        val dtRegex = Regex("(\\d{4})(\\d{2})(\\d{2})(?:T(\\d{2})(\\d{2}))?")

        fun parseDt(raw: String, params: String = ""): String? {
            val m = dtRegex.find(raw) ?: return null
            val y = m.groupValues[1].toInt()
            val mo = m.groupValues[2].toInt()
            val d = m.groupValues[3].toInt()
            if (m.groupValues[4].isEmpty()) {
                return DateUtils.toIsoDate(LocalDate.of(y, mo, d)) + "T00:00"
            }
            val hh = m.groupValues[4].toInt()
            val mm = m.groupValues[5].toInt()
            if (raw.uppercase().endsWith("Z")) {
                val dt = LocalDateTime.of(y, mo, d, hh, mm).atZone(ZoneOffset.UTC)
                    .withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime()
                return DateUtils.toIsoDateTime(dt)
            }
            val tzMatch = Regex("TZID=([^;:]+)", RegexOption.IGNORE_CASE).find(params)
            if (tzMatch != null) {
                return try {
                    val zone = ZoneId.of(tzMatch.groupValues[1].trim())
                    val dt = LocalDateTime.of(y, mo, d, hh, mm).atZone(zone)
                        .withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime()
                    DateUtils.toIsoDateTime(dt)
                } catch (_: Exception) {
                    DateUtils.toIsoDateTime(LocalDateTime.of(y, mo, d, hh, mm))
                }
            }
            return DateUtils.toIsoDateTime(LocalDateTime.of(y, mo, d, hh, mm))
        }

        fun parseDurationMin(dur: String): Int {
            val m = Regex("^(-)?P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?$", RegexOption.IGNORE_CASE).find(dur.trim())
                ?: return 0
            val w = m.groupValues[2].toIntOrNull() ?: 0
            val d = m.groupValues[3].toIntOrNull() ?: 0
            val h = m.groupValues[4].toIntOrNull() ?: 0
            val mi = m.groupValues[5].toIntOrNull() ?: 0
            val s = m.groupValues[6].toIntOrNull() ?: 0
            val totalSec = ((w * 7 + d) * 86400) + h * 3600 + mi * 60 + s
            return (totalSec / 60.0).roundToInt().coerceAtLeast(0)
        }

        for (rawBlk in blocks) {
            val blkNoEnd = rawBlk.split(Regex("END:VEVENT", RegexOption.IGNORE_CASE))[0]
            var reminder = -1
            Regex("BEGIN:VALARM[\\s\\S]*?END:VALARM", RegexOption.IGNORE_CASE).find(blkNoEnd)?.let { alarm ->
                Regex("^TRIGGER(?:;[^:]*)?:(.*)$", setOf(RegexOption.MULTILINE, RegexOption.IGNORE_CASE))
                    .find(alarm.value)?.let { trig ->
                        val tVal = trig.groupValues[1].trim()
                        if (tVal.startsWith("-")) reminder = parseDurationMin(tVal.removePrefix("-"))
                    }
            }
            val blk = blkNoEnd.replace(Regex("BEGIN:VALARM[\\s\\S]*?END:VALARM", RegexOption.IGNORE_CASE), "")

            fun getLine(key: String): Pair<String, String> {
                val m = Regex("^$key(;[^:]*)?:(.*)$", setOf(RegexOption.MULTILINE, RegexOption.IGNORE_CASE)).find(blk)
                return if (m != null) (m.groupValues[1] to m.groupValues[2].trim()) else ("" to "")
            }

            val (sParams, sVal) = getLine("DTSTART")
            if (sVal.isEmpty()) continue
            val start = parseDt(sVal, sParams) ?: continue
            val allDay = Regex("VALUE=DATE(?![-A-Z])", RegexOption.IGNORE_CASE).containsMatchIn(sParams) || sVal.length == 8
            val (eParams, eVal) = getLine("DTEND")
            val (_, durVal) = getLine("DURATION")
            var end = if (eVal.isNotEmpty()) parseDt(eVal, eParams) ?: start else start

            if (allDay) {
                end = if (eVal.isNotEmpty() && end > start) {
                    val d = DateUtils.parseDate(end.take(10)).minusDays(1)
                    "${DateUtils.toIsoDate(d)}T23:59"
                } else "${start.take(10)}T23:59"
            } else if (eVal.isEmpty()) {
                val mins = parseDurationMin(durVal).takeIf { it > 0 } ?: 60
                val sDt = DateUtils.parseDateTime(start) ?: continue
                end = DateUtils.toIsoDateTime(sDt.plusMinutes(mins.toLong()))
            } else if (end < start) {
                val sDt = DateUtils.parseDateTime(start) ?: continue
                end = DateUtils.toIsoDateTime(sDt.plusHours(1))
            }

            val (_, rVal) = getLine("RRULE")
            var repeat = RepeatRule()
            if (rVal.isNotEmpty()) {
                val parts = rVal.split(";").mapNotNull {
                    val kv = it.split("=")
                    if (kv.size == 2) kv[0].uppercase() to kv[1].uppercase() else null
                }.toMap()
                val freqRaw = parts["FREQ"]
                var freq = "none"
                var wds = emptyList<Int>()
                when (freqRaw) {
                    "DAILY" -> freq = "daily"
                    "MONTHLY" -> freq = "monthly"
                    "YEARLY" -> freq = "yearly"
                    "WEEKLY" -> {
                        wds = parts["BYDAY"]?.split(",")?.mapNotNull { DOW_REV[it.takeLast(2)] } ?: emptyList()
                        freq = if (wds.size == 5 && listOf(1, 2, 3, 4, 5).all { it in wds }) "weekdays" else "weekly"
                    }
                }
                val count = parts["COUNT"]?.toIntOrNull()?.coerceAtLeast(0) ?: 0
                val until = parts["UNTIL"]?.let { parseDt(it)?.take(10) } ?: ""
                repeat = RepeatRule(freq, wds, count, until)
            }

            val exdates = mutableSetOf<String>()
            Regex("^EXDATE(;[^:]*)?:(.*)$", setOf(RegexOption.MULTILINE, RegexOption.IGNORE_CASE))
                .findAll(blk).forEach { m ->
                    m.groupValues[2].split(",").forEach { rawEx ->
                        parseDt(rawEx.trim(), m.groupValues[1])?.let { exdates.add(it.take(10)) }
                    }
                }

            val attendeesList = mutableListOf<Attendee>()
            Regex("^ATTENDEE(;[^:]*)?:(.*)$", setOf(RegexOption.MULTILINE, RegexOption.IGNORE_CASE))
                .findAll(blk).forEach { m ->
                    val email = m.groupValues[2].replace(Regex("^mailto:", RegexOption.IGNORE_CASE), "").trim()
                    if (email.isEmpty()) return@forEach
                    val psRaw = Regex("PARTSTAT=([A-Z-]+)", RegexOption.IGNORE_CASE)
                        .find(m.groupValues[1])?.groupValues?.get(1)?.uppercase() ?: "NEEDS-ACTION"
                    val status = when (psRaw) {
                        "ACCEPTED" -> "accepted"
                        "DECLINED" -> "declined"
                        "TENTATIVE" -> "tentative"
                        else -> "pending"
                    }
                    attendeesList.add(Attendee(email, status))
                }

            val (_, rawUid) = getLine("UID")
            val (recParams, recVal) = getLine("RECURRENCE-ID")
            val recId = if (recVal.isNotEmpty()) parseDt(recVal, recParams)?.take(10) ?: "" else ""
            val uidKey = if (rawUid.isNotEmpty()) (if (recId.isNotEmpty()) "$rawUid#$recId" else rawUid) else ""
            val evId = if (uidKey.isNotEmpty()) "ev_ics_${uidKey.replace(Regex("[^a-zA-Z0-9_-]"), "_").take(96)}" else newUid("ev_ics")

            out.add(
                CalendarEvent(
                    id = evId,
                    icsUid = rawUid,
                    recurrenceId = recId,
                    calendarId = defaultCalendarId,
                    title = unesc(getLine("SUMMARY").second).ifEmpty { "Импортированное событие" },
                    start = start,
                    end = end,
                    allDay = allDay,
                    repeat = repeat,
                    exdates = exdates.toList(),
                    location = unesc(getLine("LOCATION").second),
                    reminder = reminder,
                    tags = listOf("#ics"),
                    attendees = attendeesList.joinToString(", ") { it.email },
                    attendeesList = attendeesList,
                    notes = unesc(getLine("DESCRIPTION").second),
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
        return out
    }
}
