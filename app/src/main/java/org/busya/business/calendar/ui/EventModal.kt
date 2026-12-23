package org.busya.business.calendar.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.busya.business.calendar.data.BusinessLogic
import org.busya.business.calendar.data.DateUtils
import org.busya.business.calendar.data.RecurrenceEngine
import org.busya.business.calendar.model.*
import org.busya.business.calendar.ui.theme.LocalBusyaPalette
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventModal(
    state: MainUiState,
    editingEvent: CalendarEvent?,
    origOccDate: String,
    defaultDate: String,
    defaultTime: String,
    prefillTitle: String = "",
    prefillEndDate: String = "",
    prefillEndTime: String = "",
    prefillAllDay: Boolean = false,
    prefillTags: String = "",
    prefillCalId: String = "",
    onDismiss: () -> Unit,
    onSave: (CalendarEvent) -> Unit,
    onDelete: (String) -> Unit,
    onDeleteSingle: (String, String) -> Unit,
    onSaveTemplate: (String, Int, String, String) -> Unit,
    onNotesToTasks: (String, String) -> Unit,
    onShareIcs: (CalendarEvent) -> Unit,
    onToast: (String) -> Unit
) {
    val p = LocalBusyaPalette.current
    val ctx = LocalContext.current
    val activeCals = remember(state.vault, state.hiddenUnlocked) { RecurrenceEngine.activeCalendars(state.vault, state.hiddenUnlocked) }
    val defCal = remember(state.vault, state.hiddenUnlocked) { RecurrenceEngine.defaultCalendar(state.vault, state.hiddenUnlocked) }
    val resources = remember(state.vault.resources) { state.vault.resources.filter { !it.deleted } }
    val clients = remember(state.vault.clients) { state.vault.clients.filter { !it.deleted } }
    val templates = remember(state.vault.templates) { state.vault.templates.filter { !it.deleted } }

    val initStartDt = remember { DateUtils.parseDateTime("${defaultDate}T$defaultTime") ?: LocalDateTime.now() }
    val initEndDt = remember { initStartDt.plusHours(1) }

    var title by remember { mutableStateOf(editingEvent?.title ?: prefillTitle) }
    var calendarId by remember { mutableStateOf(editingEvent?.calendarId ?: prefillCalId.ifEmpty { defCal.id }) }
    var status by remember { mutableStateOf(editingEvent?.status ?: "busy") }
    var privacy by remember { mutableStateOf(editingEvent?.privacy ?: "public") }
    var allDay by remember { mutableStateOf(editingEvent?.allDay ?: prefillAllDay) }
    var startDate by remember { mutableStateOf(editingEvent?.start?.take(10) ?: DateUtils.toIsoDate(initStartDt.toLocalDate())) }
    var startTime by remember { mutableStateOf(editingEvent?.start?.drop(11)?.take(5)?.ifEmpty { "10:00" } ?: DateUtils.formatTime(initStartDt.toLocalTime())) }
    var endDate by remember { mutableStateOf(editingEvent?.end?.take(10) ?: prefillEndDate.ifEmpty { DateUtils.toIsoDate(initEndDt.toLocalDate()) }) }
    var endTime by remember { mutableStateOf(editingEvent?.end?.drop(11)?.take(5)?.ifEmpty { "11:00" } ?: prefillEndTime.ifEmpty { DateUtils.formatTime(initEndDt.toLocalTime()) }) }
    var repeatFreq by remember { mutableStateOf(editingEvent?.repeat?.freq ?: "none") }
    var repeatCount by remember { mutableStateOf(editingEvent?.repeat?.count?.takeIf { it > 0 }?.toString() ?: "") }
    var repeatUntil by remember { mutableStateOf(editingEvent?.repeat?.until ?: "") }
    var weekdays by remember { mutableStateOf(editingEvent?.repeat?.weekdays?.toSet() ?: emptySet()) }
    var location by remember { mutableStateOf(editingEvent?.location ?: "") }
    var resourceId by remember { mutableStateOf(editingEvent?.resourceId ?: "") }
    var clientId by remember { mutableStateOf(editingEvent?.clientId ?: "") }
    var bufferMin by remember { mutableIntStateOf(editingEvent?.bufferMin ?: 0) }
    var billable by remember { mutableStateOf(editingEvent?.billable ?: false) }
    var hourlyRateStr by remember { mutableStateOf(editingEvent?.hourlyRate?.toString() ?: state.prefs.defaultRate.toInt().toString()) }
    var reminder by remember { mutableIntStateOf(editingEvent?.reminder ?: 15) }
    var tagsStr by remember { mutableStateOf(editingEvent?.tags?.joinToString(" ") ?: prefillTags) }
    var attendeeInput by remember { mutableStateOf("") }
    var attendees by remember { mutableStateOf(editingEvent?.effectiveAttendees() ?: emptyList()) }
    var notes by remember { mutableStateOf(editingEvent?.notes ?: "") }
    var mdPreview by remember { mutableStateOf(false) }

    val conflicts = remember(startDate, endDate, startTime, endTime, allDay, resourceId, bufferMin, status) {
        BusinessLogic.checkConflicts(
            state.vault, editingEvent?.id ?: "", origOccDate,
            startDate, endDate, startTime, endTime, allDay, resourceId, bufferMin, status
        )
    }

    val urlMatch = Regex("https?://\\S+", RegexOption.IGNORE_CASE).find(location)
    val estHrs = DateUtils.clippedHoursInRange(
        DateUtils.parseLocalDateTimeMs(startDate, if (allDay) "00:00" else startTime),
        DateUtils.parseLocalDateTimeMs(endDate.ifEmpty { startDate }, if (allDay) "23:59" else endTime),
        allDay,
        DateUtils.parseLocalDateTimeMs(startDate, if (allDay) "00:00" else startTime),
        DateUtils.parseLocalDateTimeMs(endDate.ifEmpty { startDate }, if (allDay) "23:59" else endTime)
    )
    val estRate = hourlyRateStr.toDoubleOrNull()?.coerceAtLeast(0.0) ?: state.prefs.defaultRate

    fun buildCurrentEvent(): CalendarEvent {
        val effEndDate = if (endDate < startDate) startDate else endDate
        val sStr = "${startDate}T${if (allDay) "00:00" else startTime}"
        var eStr = "${effEndDate}T${if (allDay) "23:59" else endTime}"
        if (!allDay && eStr <= sStr) {
            val next = (DateUtils.parseDateTime(sStr) ?: LocalDateTime.now()).plusHours(1)
            eStr = DateUtils.toIsoDateTime(next)
        }
        val tags = tagsStr.split(Regex("\\s+")).filter { it.isNotBlank() }.map { if (it.startsWith("#")) it else "#$it" }
        val explicit = hourlyRateStr.isNotBlank()
        return CalendarEvent(
            id = editingEvent?.id ?: newUid("ev"),
            icsUid = editingEvent?.icsUid ?: "",
            recurrenceId = editingEvent?.recurrenceId ?: "",
            calendarId = calendarId.ifEmpty { defCal.id },
            title = title.trim(),
            start = sStr,
            end = eStr,
            allDay = allDay,
            status = status,
            privacy = privacy,
            repeat = RepeatRule(repeatFreq, weekdays.toList().sorted(), repeatCount.toIntOrNull() ?: 0, repeatUntil),
            exdates = editingEvent?.exdates ?: emptyList(),
            location = location.trim(),
            resourceId = resourceId,
            clientId = clientId,
            bufferMin = bufferMin,
            billable = billable,
            hourlyRate = if (explicit) hourlyRateStr.toDoubleOrNull()?.coerceAtLeast(0.0) else null,
            hourlyRateExplicit = explicit,
            reminder = reminder,
            tags = tags,
            attendees = attendees.joinToString(", ") { it.email },
            attendeesList = attendees,
            notes = notes,
            updatedAt = System.currentTimeMillis()
        )
    }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            color = p.surface,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.92f)
                .border(1.dp, p.borderStrong, RoundedCornerShape(18.dp))
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        if (editingEvent != null) "Редактировать событие" else "Новое событие",
                        color = p.text,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp
                    )
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, contentDescription = "Закрыть", tint = p.text2) }
                }
                HorizontalDivider(color = p.border)

                // Body
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Templates bar
                    if (templates.isNotEmpty() && editingEvent == null) {
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            templates.forEach { tpl ->
                                AssistChip(
                                    onClick = {
                                        if (title.isBlank()) title = tpl.name
                                        calendarId = tpl.calendarId
                                        if (tpl.notes.isNotBlank()) notes = tpl.notes
                                        val s = DateUtils.parseDateTime("${startDate}T$startTime") ?: LocalDateTime.now()
                                        val e = s.plusMinutes(tpl.durationMin.toLong())
                                        endDate = DateUtils.toIsoDate(e.toLocalDate())
                                        endTime = DateUtils.formatTime(e.toLocalTime())
                                    },
                                    label = { Text(tpl.name, fontSize = 11.sp) }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Название события *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Calendar picker
                    SimpleDropdown("Календарь", activeCals.firstOrNull { it.id == calendarId }?.name ?: defCal.name,
                        activeCals.map { it.id to it.name }) { calendarId = it }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(Modifier.weight(1f)) {
                            SimpleDropdown(
                                "Статус",
                                mapOf("busy" to "Занят", "free" to "Свободен", "tentative" to "Под вопросом", "ooo" to "Вне офиса")[status] ?: status,
                                listOf("busy" to "Занят", "free" to "Свободен", "tentative" to "Под вопросом", "ooo" to "Вне офиса")
                            ) { status = it }
                        }
                        Box(Modifier.weight(1f)) {
                            SimpleDropdown(
                                "Приватность",
                                if (privacy == "private") "Личное" else "Обычное",
                                listOf("public" to "Обычное", "private" to "Личное (скрывать)")
                            ) { privacy = it }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = allDay, onCheckedChange = { allDay = it })
                        Text("Весь день", color = p.text)
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = startDate,
                            onValueChange = { startDate = it },
                            label = { Text("Начало (yyyy-MM-dd)") },
                            singleLine = true,
                            modifier = Modifier.weight(1.2f)
                        )
                        if (!allDay) {
                            OutlinedTextField(
                                value = startTime,
                                onValueChange = { startTime = it },
                                label = { Text("Время") },
                                singleLine = true,
                                modifier = Modifier.weight(0.8f)
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = endDate,
                            onValueChange = { endDate = it },
                            label = { Text("Конец (yyyy-MM-dd)") },
                            singleLine = true,
                            modifier = Modifier.weight(1.2f)
                        )
                        if (!allDay) {
                            OutlinedTextField(
                                value = endTime,
                                onValueChange = { endTime = it },
                                label = { Text("Время") },
                                singleLine = true,
                                modifier = Modifier.weight(0.8f)
                            )
                        }
                    }

                    // Recurrence
                    val freqLabels = listOf(
                        "none" to "Не повторяется",
                        "daily" to "Ежедневно",
                        "weekdays" to "По будням (Пн–Пт)",
                        "weekly" to "Еженедельно",
                        "monthly" to "Ежемесячно",
                        "yearly" to "Ежегодно"
                    )
                    SimpleDropdown("Повтор (RRULE)", freqLabels.firstOrNull { it.first == repeatFreq }?.second ?: "Не повторяется", freqLabels) {
                        repeatFreq = it
                    }
                    if (repeatFreq == "weekly") {
                        val dows = listOf(1 to "Пн", 2 to "Вт", 3 to "Ср", 4 to "Чт", 5 to "Пт", 6 to "Сб", 0 to "Вс")
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.horizontalScroll(rememberScrollState())) {
                            dows.forEach { (dow, lbl) ->
                                FilterChip(
                                    selected = dow in weekdays,
                                    onClick = { weekdays = if (dow in weekdays) weekdays - dow else weekdays + dow },
                                    label = { Text(lbl, fontSize = 11.sp) }
                                )
                            }
                        }
                    }
                    if (repeatFreq != "none") {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = repeatCount,
                                onValueChange = { repeatCount = it.filter(Char::isDigit) },
                                label = { Text("Кол-во") },
                                singleLine = true,
                                modifier = Modifier.weight(0.8f)
                            )
                            OutlinedTextField(
                                value = repeatUntil,
                                onValueChange = { repeatUntil = it },
                                label = { Text("До (yyyy-MM-dd)") },
                                singleLine = true,
                                modifier = Modifier.weight(1.2f)
                            )
                        }
                    }

                    // Location + Join Call
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedTextField(
                            value = location,
                            onValueChange = { location = it },
                            label = { Text("Место / Ссылка на созвон") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        if (urlMatch != null) {
                            Button(
                                onClick = { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(urlMatch.value))) },
                                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
                                modifier = Modifier.height(50.dp)
                            ) { Text("Войти", fontSize = 12.sp) }
                        }
                    }

                    // Resource & Buffer
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(Modifier.weight(1f)) {
                            SimpleDropdown(
                                "Ресурс",
                                resources.firstOrNull { it.id == resourceId }?.name ?: "Без ресурса",
                                listOf("" to "Без ресурса") + resources.map { it.id to it.name }
                            ) { resourceId = it }
                        }
                        Box(Modifier.weight(1f)) {
                            val bufs = listOf("0" to "Без буфера", "5" to "5 мин", "10" to "10 мин", "15" to "15 мин", "30" to "30 мин")
                            SimpleDropdown("Буфер", bufs.firstOrNull { it.first == bufferMin.toString() }?.second ?: "0", bufs) {
                                bufferMin = it.toIntOrNull() ?: 0
                            }
                        }
                    }

                    // Client & Billing
                    SimpleDropdown(
                        "Клиент / Проект (CRM)",
                        clients.firstOrNull { it.id == clientId }?.name ?: "Без клиента",
                        listOf("" to "Без клиента") + clients.map { it.id to "${it.name} (${BusinessLogic.formatMoney(it.rate, state.prefs.currency)}/ч)" }
                    ) { id ->
                        clientId = id
                        val c = clients.firstOrNull { it.id == id }
                        if (c != null) {
                            billable = true
                            hourlyRateStr = c.rate.toString()
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Checkbox(checked = billable, onCheckedChange = { billable = it })
                        Text("Оплачиваемое", fontSize = 13.sp, color = p.text)
                        OutlinedTextField(
                            value = hourlyRateStr,
                            onValueChange = { hourlyRateStr = it },
                            label = { Text("Ставка/ч") },
                            singleLine = true,
                            modifier = Modifier.width(110.dp)
                        )
                        if (billable) {
                            Text(
                                BusinessLogic.formatMoney(estHrs * estRate, state.prefs.currency),
                                color = p.ok,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }

                    if (conflicts.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(p.warn.copy(alpha = 0.16f))
                                .border(1.dp, p.warn.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                                .padding(10.dp)
                        ) {
                            Text("Внимание: ${conflicts.joinToString(" ")}", color = p.text, fontSize = 12.sp)
                        }
                    }

                    // Reminder & Tags
                    val remOpts = listOf(
                        "-1" to "Без напоминания",
                        "0" to "В момент начала",
                        "5" to "За 5 мин",
                        "15" to "За 15 мин",
                        "30" to "За 30 мин",
                        "60" to "За 1 час",
                        "1440" to "За 1 день"
                    )
                    SimpleDropdown(
                        "Напоминание",
                        remOpts.firstOrNull { it.first == reminder.toString() }?.second ?: "За $reminder мин",
                        remOpts
                    ) { reminder = it.toIntOrNull() ?: 15 }

                    OutlinedTextField(
                        value = tagsStr,
                        onValueChange = { tagsStr = it },
                        label = { Text("Теги (через пробел)") },
                        placeholder = { Text("#работа #релиз #срочно") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Attendees & RSVP
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedTextField(
                            value = attendeeInput,
                            onValueChange = { attendeeInput = it },
                            label = { Text("Email участника") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        Button(onClick = {
                            val parts = attendeeInput.split(Regex("[,\\s;]+")).map { it.trim() }.filter { it.isNotEmpty() }
                            val next = attendees.toMutableList()
                            for (email in parts) {
                                if (next.none { it.email.equals(email, ignoreCase = true) }) next.add(Attendee(email, "pending"))
                            }
                            attendees = next
                            attendeeInput = ""
                        }) { Text("+") }
                    }
                    attendees.forEachIndexed { idx, att ->
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(p.surface2).padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(att.email, color = p.text, fontSize = 12.sp, modifier = Modifier.weight(1f))
                            val stLabel = mapOf("pending" to "Ожидает", "accepted" to "Придёт", "tentative" to "Возможно", "declined" to "Отказ")
                            TextButton(onClick = {
                                val order = listOf("pending", "accepted", "tentative", "declined")
                                val nextSt = order[(order.indexOf(att.status) + 1) % order.size]
                                attendees = attendees.toMutableList().also { it[idx] = att.copy(status = nextSt) }
                            }) { Text(stLabel[att.status] ?: att.status, fontSize = 11.sp) }
                            IconButton(onClick = { attendees = attendees.toMutableList().also { it.removeAt(idx) } }, modifier = Modifier.size(28.dp)) {
                                Icon(Icons.Default.Close, contentDescription = "Удалить", tint = p.text3, modifier = Modifier.size(16.dp))
                            }
                        }
                    }

                    // Notes + MoM + Checklist
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        TextButton(onClick = {
                            val tpl = "=== ПРОТОКОЛ ВСТРЕЧИ (MoM) ===\nПовестка:\n- \nРешения:\n- \nЗадачи:\n- [ ] Задача 1\n- [ ] Задача 2"
                            notes = if (notes.isBlank()) tpl else "$notes\n\n$tpl"
                        }) { Text("Протокол (MoM)", fontSize = 11.5.sp) }
                        TextButton(onClick = { onNotesToTasks(title, notes) }) { Text("Пункты → Задачи", fontSize = 11.5.sp) }
                        TextButton(onClick = { mdPreview = !mdPreview }) { Text(if (mdPreview) "Редактор" else "Чек-лист", fontSize = 11.5.sp) }
                    }

                    if (!mdPreview) {
                        OutlinedTextField(
                            value = notes,
                            onValueChange = { notes = it },
                            label = { Text("Заметки (Markdown: - [ ] пункт)") },
                            minLines = 3,
                            modifier = Modifier.fillMaxWidth()
                        )
                    } else {
                        val lines = notes.lines().toMutableList()
                        Column(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(p.surface2).padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            lines.forEachIndexed { idx, ln ->
                                val m = Regex("^\\s*-\\s*\\[([ xX])]\\s*(.*)$").find(ln)
                                if (m != null) {
                                    val checked = m.groupValues[1].equals("x", ignoreCase = true)
                                    val txt = m.groupValues[2]
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Checkbox(checked = checked, onCheckedChange = { c ->
                                            lines[idx] = "- [${if (c) "x" else " "}] $txt"
                                            notes = lines.joinToString("\n")
                                        })
                                        Text(txt, color = if (checked) p.text3 else p.text, textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None)
                                    }
                                } else if (ln.isNotBlank()) {
                                    Text(ln, color = p.text2, fontSize = 12.5.sp)
                                }
                            }
                        }
                    }

                    // Extra actions
                    if (editingEvent != null) {
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(onClick = { onShareIcs(buildCurrentEvent()) }) { Text(".ics", fontSize = 12.sp) }
                            OutlinedButton(onClick = {
                                val ev = buildCurrentEvent()
                                onSaveTemplate(ev.title, 60, ev.calendarId, ev.notes)
                            }) { Text("В шаблон", fontSize = 12.sp) }
                            if (editingEvent.repeat.freq != "none" && origOccDate.isNotEmpty()) {
                                OutlinedButton(onClick = { onDeleteSingle(editingEvent.id, origOccDate) }) {
                                    Text("Только этот день", fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }

                // Footer
                HorizontalDivider(color = p.border)
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (editingEvent != null) {
                        TextButton(onClick = { onDelete(editingEvent.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = null, tint = p.danger, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Удалить", color = p.danger)
                        }
                    } else {
                        Spacer(Modifier.width(1.dp))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextButton(onClick = onDismiss) { Text("Отмена") }
                        Button(
                            onClick = {
                                if (title.isBlank()) { onToast("Введите название события"); return@Button }
                                if (!DateUtils.isValidDateStr(startDate)) { onToast("Укажите дату yyyy-MM-dd"); return@Button }
                                onSave(buildCurrentEvent())
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk)
                        ) {
                            Text("Сохранить", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SimpleDropdown(
    label: String,
    selectedText: String,
    options: List<Pair<String, String>>,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val p = LocalBusyaPalette.current
    Box {
        OutlinedTextField(
            value = selectedText,
            onValueChange = {},
            label = { Text(label) },
            readOnly = true,
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true },
            enabled = false,
            colors = OutlinedTextFieldDefaults.colors(
                disabledTextColor = p.text,
                disabledBorderColor = p.borderStrong,
                disabledLabelColor = p.text2
            )
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { (key, lbl) ->
                DropdownMenuItem(
                    text = { Text(lbl) },
                    onClick = { expanded = false; onSelect(key) }
                )
            }
        }
    }
}
