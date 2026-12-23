package org.busya.business.calendar.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.busya.business.calendar.data.BusinessLogic
import org.busya.business.calendar.data.DateUtils
import org.busya.business.calendar.data.RecurrenceEngine
import org.busya.business.calendar.model.*
import org.busya.business.calendar.ui.theme.LocalBusyaPalette
import org.busya.business.calendar.ui.theme.contrastInk
import org.busya.business.calendar.ui.theme.parseHexColor
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.util.Locale

@Composable
fun KpiStrip(
    state: MainUiState,
    onEventsClick: () -> Unit,
    onHoursClick: () -> Unit,
    onBillClick: () -> Unit,
    onTasksClick: () -> Unit,
    onSyncClick: () -> Unit
) {
    val p = LocalBusyaPalette.current
    val (mStart, mEnd) = remember(state.cursor) { RecurrenceEngine.dateRangeForMonth(state.cursor) }
    val occs = remember(state.vault, state.cursor, state.hiddenUnlocked, state.searchQuery) {
        RecurrenceEngine.expandEvents(state.vault, mStart, mEnd, state.hiddenUnlocked, state.searchQuery)
    }
    val cliById = remember(state.vault.clients) { state.vault.clients.filter { !it.deleted }.associateBy { it.id } }
    var hrs = 0.0
    var bill = 0.0
    for (o in occs) {
        val h = DateUtils.clippedHoursInRange(o.startMs, o.endMs, o.event.allDay, mStart, mEnd)
        hrs += h
        if (o.event.billable) bill += h * BusinessLogic.resolveHourlyRate(o.event, cliById[o.event.clientId], state.prefs.defaultRate)
    }
    val openTasks = state.vault.tasks.count { !it.deleted && !it.done }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(p.surface)
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 10.dp, vertical = 7.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        KpiChip("В месяце", "${occs.size}", p.accent, onEventsClick)
        KpiChip("Часов", String.format(Locale.US, "%.1f ч", hrs), p.info, onHoursClick)
        KpiChip("Биллинг", BusinessLogic.formatMoney(bill, state.prefs.currency), p.ok, onBillClick)
        KpiChip("Задачи", "$openTasks", p.warn, onTasksClick)
        KpiChip(
            "Облако",
            state.syncStatus,
            if (state.syncError) p.danger else if (state.cloud.isConfigured()) p.ok else p.text2,
            onSyncClick
        )
    }
    HorizontalDivider(color = p.border)
}

@Composable
private fun KpiChip(label: String, value: String, tint: Color, onClick: () -> Unit) {
    val p = LocalBusyaPalette.current
    Column(
        modifier = Modifier
            .widthIn(min = 102.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(p.surface2)
            .border(1.dp, p.border, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 11.dp, vertical = 7.dp)
    ) {
        Text(label.uppercase(), color = p.text3, fontSize = 9.5.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        Text(value, color = tint, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, maxLines = 1)
    }
}

@Composable
fun MonthView(
    state: MainUiState,
    onCreateEvent: (String, String) -> Unit,
    onEditEvent: (CalendarEvent, String) -> Unit,
    onOpenDay: (LocalDate) -> Unit
) {
    val p = LocalBusyaPalette.current
    val calById = remember(state.vault.calendars) { state.vault.calendars.associateBy { it.id } }
    val firstOfMonth = state.cursor.withDayOfMonth(1)
    val gridStart = DateUtils.weekStart(firstOfMonth, state.prefs.weekStart)
    val gridEnd = gridStart.plusDays(41)
    val occs = remember(state.vault, state.cursor, state.hiddenUnlocked, state.searchQuery, state.prefs.weekStart) {
        RecurrenceEngine.expandEvents(
            state.vault,
            DateUtils.startOfDayMs(gridStart),
            DateUtils.endOfDayMs(gridEnd),
            state.hiddenUnlocked,
            state.searchQuery
        )
    }
    val byDay = remember(occs) {
        val map = mutableMapOf<LocalDate, MutableList<EventOccurrence>>()
        for (o in occs) {
            val sDate = DateUtils.msToLocalDate(o.startMs)
            val span = DateUtils.getOccurrenceSpanDays(o, 42)
            for (k in 0..span) {
                val d = sDate.plusDays(k.toLong())
                map.getOrPut(d) { mutableListOf() }.add(o)
            }
        }
        map
    }
    val dows = if (state.prefs.weekStart == 1) listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
    else listOf("Вс", "Пн", "Вт", "Ср", "Чт", "Пт", "Сб")
    val today = LocalDate.now()

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(p.surface)
                .padding(vertical = 6.dp)
        ) {
            for (d in dows) {
                val isWknd = d == "Сб" || d == "Вс"
                Text(
                    d,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    color = if (isWknd) p.accent else p.text3,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
        HorizontalDivider(color = p.border)

        Column(modifier = Modifier.fillMaxSize()) {
            for (week in 0 until 6) {
                Row(modifier = Modifier.fillMaxWidth().weight(1f)) {
                    for (dow in 0 until 7) {
                        val d = gridStart.plusDays((week * 7 + dow).toLong())
                        val isCurrentMonth = d.monthValue == state.cursor.monthValue
                        val isToday = d == today
                        val dayOccs = byDay[d].orEmpty()

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .background(if (isCurrentMonth) p.surface else p.bg.copy(alpha = 0.7f))
                                .border(0.5.dp, p.border)
                                .clickable { onCreateEvent(DateUtils.toIsoDate(d), "10:00") }
                                .padding(3.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(if (isToday) p.accent else Color.Transparent),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "${d.dayOfMonth}",
                                    color = if (isToday) p.accentInk else if (isCurrentMonth) p.text2 else p.text3.copy(alpha = 0.5f),
                                    fontSize = 11.sp,
                                    fontWeight = if (isToday) FontWeight.ExtraBold else FontWeight.SemiBold
                                )
                            }

                            dayOccs.take(2).forEach { o ->
                                val calColor = parseHexColor(calById[o.event.calendarId]?.color ?: "#d4af37")
                                val ink = contrastInk(calColor)
                                val prefix = if (o.event.privacy == "private") "🔒 " else ""
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(calColor.copy(alpha = if (o.event.status == "tentative") 0.72f else 1f))
                                        .clickable { onEditEvent(o.event, o.occDate) }
                                        .padding(horizontal = 3.dp, vertical = 1.dp)
                                ) {
                                    Text(
                                        "$prefix${o.event.title}",
                                        color = ink,
                                        fontSize = 9.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            if (dayOccs.size > 2) {
                                Text(
                                    "+${dayOccs.size - 2}",
                                    color = p.accent,
                                    fontSize = 9.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .clickable { onOpenDay(d) }
                                        .padding(horizontal = 2.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TimeGridView(
    state: MainUiState,
    dayCount: Int,
    onCreateEvent: (String, String) -> Unit,
    onEditEvent: (CalendarEvent, String) -> Unit,
    onOpenDay: (LocalDate) -> Unit
) {
    val p = LocalBusyaPalette.current
    val calById = remember(state.vault.calendars) { state.vault.calendars.associateBy { it.id } }
    val cliById = remember(state.vault.clients) { state.vault.clients.filter { !it.deleted }.associateBy { it.id } }
    val base = if (dayCount == 7) DateUtils.weekStart(state.cursor, state.prefs.weekStart) else state.cursor
    val days = remember(base, dayCount) { (0 until dayCount).map { base.plusDays(it.toLong()) } }
    val rangeStart = DateUtils.startOfDayMs(days.first())
    val rangeEnd = DateUtils.endOfDayMs(days.last())
    val occs = remember(state.vault, rangeStart, rangeEnd, state.hiddenUnlocked, state.searchQuery) {
        RecurrenceEngine.expandEvents(state.vault, rangeStart, rangeEnd, state.hiddenUnlocked, state.searchQuery)
    }

    val hourH = 54.dp
    val hasTz2 = dayCount == 1 && state.prefs.secondTz.isNotEmpty()
    val tz2 = remember(state.prefs.secondTz) {
        if (state.prefs.secondTz.isNotEmpty()) try { ZoneId.of(state.prefs.secondTz) } catch (_: Exception) { null } else null
    }
    val wsH = DateUtils.parseTime(state.prefs.workStart).hour
    val weH = DateUtils.parseTime(state.prefs.workEnd).hour
    val today = LocalDate.now()
    val nowTime = LocalTime.now()
    val colWidth = if (dayCount == 7) 108.dp else 280.dp
    val hScroll = rememberScrollState()
    val vScroll = rememberScrollState(initial = (minOf(wsH, 8) * 54))

    Column(modifier = Modifier.fillMaxSize()) {
        // Header row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(p.surface)
                .then(if (dayCount == 7) Modifier.horizontalScroll(hScroll) else Modifier)
        ) {
            Box(modifier = Modifier.width(50.dp).padding(vertical = 8.dp), contentAlignment = Alignment.Center) {
                Text(ZoneId.systemDefault().id.substringAfterLast('/').take(5), color = p.text3, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            }
            if (hasTz2 && tz2 != null) {
                Box(modifier = Modifier.width(50.dp).padding(vertical = 8.dp), contentAlignment = Alignment.Center) {
                    Text(tz2.id.substringAfterLast('/').take(5), color = p.text3, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }
            }
            days.forEach { d ->
                val isToday = d == today
                Column(
                    modifier = Modifier
                        .then(if (dayCount == 7) Modifier.width(colWidth) else Modifier.weight(1f))
                        .clickable { onOpenDay(d) }
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(DateUtils.dayShortLabel(d).take(2).uppercase(), color = p.text3, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(if (isToday) p.accent else Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("${d.dayOfMonth}", color = if (isToday) p.accentInk else p.text, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                    }
                }
            }
        }
        HorizontalDivider(color = p.border)

        // All-day row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(p.surface2)
                .then(if (dayCount == 7) Modifier.horizontalScroll(hScroll) else Modifier)
                .padding(vertical = 3.dp)
        ) {
            Box(modifier = Modifier.width(if (hasTz2) 100.dp else 50.dp), contentAlignment = Alignment.Center) {
                Text("Весь д.", color = p.text3, fontSize = 9.sp)
            }
            days.forEach { d ->
                val ds = DateUtils.startOfDayMs(d)
                val de = DateUtils.endOfDayMs(d)
                val allDayOccs = occs.filter { it.event.allDay && it.startMs <= de && it.endMs >= ds }
                Column(
                    modifier = Modifier
                        .then(if (dayCount == 7) Modifier.width(colWidth) else Modifier.weight(1f))
                        .padding(horizontal = 2.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    allDayOccs.forEach { o ->
                        val calColor = parseHexColor(calById[o.event.calendarId]?.color ?: "#d4af37")
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(4.dp))
                                .background(calColor)
                                .clickable { onEditEvent(o.event, o.occDate) }
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text(o.event.title, color = contrastInk(calColor), fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
        HorizontalDivider(color = p.border)

        // Time body
        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(vScroll)
                .then(if (dayCount == 7) Modifier.horizontalScroll(hScroll) else Modifier)
        ) {
            // Local hour gutter
            Column(modifier = Modifier.width(50.dp).background(p.surface)) {
                for (h in 0 until 24) {
                    Box(modifier = Modifier.height(hourH).fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                        if (h > 0) {
                            Text(
                                String.format(Locale.US, "%02d:00", h),
                                color = p.text3,
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                modifier = Modifier.padding(end = 5.dp)
                            )
                        }
                    }
                }
            }
            // Second timezone gutter (Day view)
            if (hasTz2 && tz2 != null) {
                Column(modifier = Modifier.width(50.dp).background(p.surface2)) {
                    for (h in 0 until 24) {
                        val ref = LocalDateTime.of(days[0], LocalTime.of(h, 0)).atZone(ZoneId.systemDefault()).toInstant()
                        val txt = Instant.ofEpochMilli(ref.toEpochMilli()).atZone(tz2).toLocalTime()
                        Box(modifier = Modifier.height(hourH).fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                            if (h > 0) {
                                Text(
                                    DateUtils.formatTime(txt),
                                    color = p.accent,
                                    fontSize = 9.5.sp,
                                    fontFamily = FontFamily.Monospace,
                                    modifier = Modifier.padding(end = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Day columns
            days.forEach { d ->
                val dayS = DateUtils.startOfDayMs(d)
                val dayEndExcl = DateUtils.startOfDayMs(d.plusDays(1))
                val daySegments = occs
                    .filter { !it.event.allDay && it.startMs < dayEndExcl && it.endMs > dayS }
                    .map { Triple(it, maxOf(it.startMs, dayS), minOf(it.endMs, dayEndExcl)) }
                    .sortedBy { it.second }

                Box(
                    modifier = Modifier
                        .then(if (dayCount == 7) Modifier.width(colWidth) else Modifier.weight(1f))
                        .height(hourH * 24)
                        .border(0.5.dp, p.border)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        for (h in 0 until 24) {
                            val isWork = h in wsH until weH
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(hourH)
                                    .background(if (isWork) p.accentSoft.copy(alpha = 0.08f) else p.surface)
                                    .border(0.5.dp, p.border.copy(alpha = 0.6f))
                                    .clickable {
                                        onCreateEvent(DateUtils.toIsoDate(d), String.format(Locale.US, "%02d:00", h))
                                    }
                            )
                        }
                    }

                    daySegments.forEachIndexed { idx, (o, segS, segE) ->
                        val sDt = DateUtils.msToLocalDateTime(segS)
                        val startMin = sDt.hour * 60 + sDt.minute
                        val durMin = maxOf(25.0, (segE - segS) / 60_000.0)
                        val overlap = daySegments.take(idx).count { it.second < segE && it.third > segS }
                        val calColor = parseHexColor(calById[o.event.calendarId]?.color ?: "#d4af37")
                        val ink = contrastInk(calColor)
                        val cli = cliById[o.event.clientId]
                        val dispEnd = if (segE >= dayEndExcl) "24:00" else DateUtils.formatTime(segE)
                        val leftPad = minOf(48, 3 + overlap * 16).dp

                        Column(
                            modifier = Modifier
                                .padding(top = hourH * (startMin / 60f), start = leftPad, end = 2.dp)
                                .fillMaxWidth()
                                .height((hourH * (durMin.toFloat() / 60f)).coerceAtLeast(24.dp))
                                .clip(RoundedCornerShape(7.dp))
                                .background(calColor)
                                .clickable { onEditEvent(o.event, o.occDate) }
                                .padding(horizontal = 6.dp, vertical = 3.dp)
                        ) {
                            Text(
                                (if (o.event.privacy == "private") "🔒 " else "") + o.event.title,
                                color = ink,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                "${DateUtils.formatTime(segS)}–$dispEnd${if (cli != null) " • ${cli.name}" else ""}",
                                color = ink.copy(alpha = 0.88f),
                                fontSize = 9.5.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    if (d == today) {
                        val nowMin = nowTime.hour * 60 + nowTime.minute
                        Box(
                            modifier = Modifier
                                .padding(top = hourH * (nowMin / 60f))
                                .fillMaxWidth()
                                .height(2.dp)
                                .background(p.danger)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AgendaView(
    state: MainUiState,
    onEditEvent: (CalendarEvent, String) -> Unit
) {
    val p = LocalBusyaPalette.current
    val ctx = LocalContext.current
    val calById = remember(state.vault.calendars) { state.vault.calendars.associateBy { it.id } }
    val cliById = remember(state.vault.clients) { state.vault.clients.filter { !it.deleted }.associateBy { it.id } }
    val start = state.cursor.withDayOfMonth(1)
    val end = start.plusMonths(2).minusDays(1)
    val occs = remember(state.vault, start, end, state.hiddenUnlocked, state.searchQuery) {
        RecurrenceEngine.expandEvents(
            state.vault,
            DateUtils.startOfDayMs(start),
            DateUtils.endOfDayMs(end),
            state.hiddenUnlocked,
            state.searchQuery
        )
    }

    if (occs.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
            Text(
                "Событий пока нет.\nНажмите «+» или воспользуйтесь быстрым вводом фразой.",
                color = p.text3,
                textAlign = TextAlign.Center
            )
        }
        return
    }

    val grouped = remember(occs) {
        val map = sortedMapOf<LocalDate, MutableList<EventOccurrence>>()
        for (o in occs) {
            val sDate = DateUtils.msToLocalDate(o.startMs)
            val span = DateUtils.getOccurrenceSpanDays(o, 31)
            for (k in 0..span) {
                val d = sDate.plusDays(k.toLong())
                if (d > end) break
                map.getOrPut(d) { mutableListOf() }.add(o)
            }
        }
        map.toList()
    }
    val today = LocalDate.now()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        grouped.forEach { (date, items) ->
            val dayS = DateUtils.startOfDayMs(date)
            val dayE = DateUtils.endOfDayMs(date)
            item(key = "hdr_$date") {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        DateUtils.dayLabel(date),
                        color = if (date == today) p.accent else p.text2,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (date == today) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(99.dp))
                                .background(p.accentSoft)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text("Сегодня", color = p.accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                HorizontalDivider(color = if (date == today) p.accent else p.border)
            }

            items(items) { o ->
                val cal = calById[o.event.calendarId]
                val calColor = parseHexColor(cal?.color ?: "#d4af37")
                val cli = cliById[o.event.clientId]
                val hrs = DateUtils.clippedHoursInRange(o.startMs, o.endMs, o.event.allDay, dayS, dayE)
                val sum = if (o.event.billable) hrs * BusinessLogic.resolveHourlyRate(o.event, cli, state.prefs.defaultRate) else 0.0
                val urlMatch = Regex("https?://\\S+", RegexOption.IGNORE_CASE).find(o.event.location)
                val sMs = maxOf(o.startMs, dayS)
                val eMs = minOf(o.endMs, dayE + 1)
                val timeLbl = if (o.event.allDay) "Весь день" else "${DateUtils.formatTime(sMs)}–${if (eMs >= dayE) "24:00" else DateUtils.formatTime(eMs)}"

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(p.surface)
                        .border(1.dp, p.border, RoundedCornerShape(12.dp))
                        .clickable { onEditEvent(o.event, o.occDate) }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        timeLbl,
                        color = p.text2,
                        fontSize = 11.5.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.width(82.dp)
                    )
                    Box(modifier = Modifier.width(4.dp).height(38.dp).clip(RoundedCornerShape(99.dp)).background(calColor))
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            (if (o.event.privacy == "private") "🔒 " else "") + o.event.title,
                            color = p.text,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            if (cal != null) {
                                Text(cal.name, color = calColor, fontSize = 10.5.sp, fontWeight = FontWeight.SemiBold)
                            }
                            if (cli != null) {
                                Text("• ${cli.name}", color = p.text3, fontSize = 10.5.sp)
                            }
                            if (o.event.billable) {
                                Text(
                                    BusinessLogic.formatMoney(sum, state.prefs.currency),
                                    color = p.ok,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        if (o.event.location.isNotBlank()) {
                            Text(o.event.location, color = p.text3, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                    if (urlMatch != null) {
                        Button(
                            onClick = {
                                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(urlMatch.value)))
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text("Войти", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun YearHeatmapView(
    state: MainUiState,
    onOpenDay: (LocalDate) -> Unit
) {
    val p = LocalBusyaPalette.current
    val y = state.cursor.year
    val occs = remember(state.vault, y, state.hiddenUnlocked, state.searchQuery) {
        RecurrenceEngine.expandEvents(
            state.vault,
            DateUtils.startOfDayMs(LocalDate.of(y, 1, 1)),
            DateUtils.endOfDayMs(LocalDate.of(y, 12, 31)),
            state.hiddenUnlocked,
            state.searchQuery
        )
    }
    val hoursMap = remember(occs) {
        val map = mutableMapOf<LocalDate, Double>()
        for (o in occs) {
            val sDate = DateUtils.msToLocalDate(o.startMs)
            val span = DateUtils.getOccurrenceSpanDays(o, 60)
            for (k in 0..span) {
                val d = sDate.plusDays(k.toLong())
                if (d.year != y) continue
                val h = DateUtils.clippedHoursInRange(o.startMs, o.endMs, o.event.allDay, DateUtils.startOfDayMs(d), DateUtils.endOfDayMs(d))
                map[d] = (map[d] ?: 0.0) + h
            }
        }
        map
    }
    val today = LocalDate.now()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Тепловая карта загрузки $y", color = p.text, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
        }
        items((1..12).chunked(2)) { pair ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { month ->
                    val first = LocalDate.of(y, month, 1)
                    val offset = (DateUtils.jsDow(first) - state.prefs.weekStart + 7) % 7
                    val totalDays = first.lengthOfMonth()
                    val mHrs = (1..totalDays).sumOf { hoursMap[LocalDate.of(y, month, it)] ?: 0.0 }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(p.surface)
                            .border(1.dp, p.border, RoundedCornerShape(12.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(DateUtils.shortMonthTitle(first).replaceFirstChar { it.titlecase(DateUtils.RU_LOCALE) }, color = p.text, fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                            Text("${mHrs.toInt()} ч", color = p.text3, fontSize = 11.sp)
                        }
                        val cells = List(offset) { null } + (1..totalDays).map { LocalDate.of(y, month, it) }
                        cells.chunked(7).forEach { week ->
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                for (i in 0 until 7) {
                                    val d = week.getOrNull(i)
                                    if (d == null) {
                                        Spacer(Modifier.weight(1f).aspectRatio(1f))
                                    } else {
                                        val h = hoursMap[d] ?: 0.0
                                        val bg = when {
                                            h >= 6.0 -> p.danger.copy(alpha = 0.85f)
                                            h >= 4.0 -> p.warn.copy(alpha = 0.8f)
                                            h >= 2.0 -> p.accent.copy(alpha = 0.55f)
                                            h > 0.0 -> p.accent.copy(alpha = 0.25f)
                                            else -> p.surface2
                                        }
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .aspectRatio(1f)
                                                .clip(RoundedCornerShape(3.dp))
                                                .background(bg)
                                                .then(if (d == today) Modifier.border(1.5.dp, p.ok, RoundedCornerShape(3.dp)) else Modifier)
                                                .clickable { onOpenDay(d) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                "${d.dayOfMonth}",
                                                fontSize = 8.sp,
                                                color = if (h >= 2.0) contrastInk(bg) else p.text3
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
