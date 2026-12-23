package org.busya.business.calendar.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.busya.business.calendar.data.BusinessLogic
import org.busya.business.calendar.data.DateUtils
import org.busya.business.calendar.data.RecurrenceEngine
import org.busya.business.calendar.ui.theme.LocalBusyaPalette
import org.busya.business.calendar.ui.theme.parseHexColor
import java.time.LocalDate
import java.util.Locale

@Composable
private fun BaseModalDialog(title: String, onDismiss: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    val p = LocalBusyaPalette.current
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            color = p.surface,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.86f)
                .border(1.dp, p.borderStrong, RoundedCornerShape(18.dp))
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(title, color = p.text, fontWeight = FontWeight.ExtraBold, fontSize = 15.5.sp)
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, contentDescription = "Закрыть", tint = p.text2) }
                }
                HorizontalDivider(color = p.border)
                Column(
                    modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    content = content
                )
            }
        }
    }
}

@Composable
fun ClientsDialog(state: MainUiState, vm: MainViewModel, onDismiss: () -> Unit) {
    val p = LocalBusyaPalette.current
    var name by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var rateStr by remember { mutableStateOf("") }
    val clients = state.vault.clients.filter { !it.deleted }

    BaseModalDialog("Клиенты и проекты (мини-CRM)", onDismiss) {
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Компания / Клиент *") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = contact, onValueChange = { contact = it }, label = { Text("Контакт / Email") }, singleLine = true, modifier = Modifier.weight(1.3f))
            OutlinedTextField(value = rateStr, onValueChange = { rateStr = it }, label = { Text("Ставка/ч") }, singleLine = true, modifier = Modifier.weight(0.7f))
        }
        Button(
            onClick = {
                if (name.isNotBlank()) {
                    vm.addClient(name, contact, rateStr.toDoubleOrNull())
                    name = ""; contact = ""; rateStr = ""
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
            modifier = Modifier.fillMaxWidth()
        ) { Text("+ Добавить клиента", fontWeight = FontWeight.Bold) }

        HorizontalDivider(color = p.border)
        if (clients.isEmpty()) {
            Text("Список клиентов пуст.", color = p.text3, fontSize = 12.5.sp)
        } else {
            val rows = BusinessLogic.getBillingRows(state.vault, state.prefs, "all", "")
            clients.forEach { cli ->
                val hrs = rows.filter { it.clientName == cli.name }.sumOf { it.hours }
                val sum = rows.filter { it.clientName == cli.name }.sumOf { it.sum }
                Row(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(p.surface2).border(1.dp, p.border, RoundedCornerShape(10.dp)).padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(cli.name, color = p.text, fontWeight = FontWeight.Bold, fontSize = 13.5.sp)
                        Text("${cli.contact.ifEmpty { "Без контакта" }} • ${BusinessLogic.formatMoney(cli.rate, state.prefs.currency)}/ч", color = p.text3, fontSize = 11.5.sp)
                        Text("${String.format(Locale.US, "%.1f", hrs)} ч • ${BusinessLogic.formatMoney(sum, state.prefs.currency)}", color = p.ok, fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                    }
                    IconButton(onClick = { vm.deleteClient(cli.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Удалить", tint = p.danger)
                    }
                }
            }
        }
    }
}

@Composable
fun BillingDialog(
    state: MainUiState,
    vm: MainViewModel,
    onDismiss: () -> Unit,
    onExportCsv: (String) -> Unit,
    onExportHtml: (String) -> Unit
) {
    val p = LocalBusyaPalette.current
    var period by remember { mutableStateOf("month") }
    var clientId by remember { mutableStateOf("") }
    var issuer by remember(state.prefs.issuerName) { mutableStateOf(state.prefs.issuerName) }
    val clients = state.vault.clients.filter { !it.deleted }
    val periodLabels = mapOf("month" to "Текущий месяц", "prevMonth" to "Прошлый месяц", "year" to "Текущий год", "all" to "Всё время")
    val rows = remember(state.vault, period, clientId, state.prefs) {
        BusinessLogic.getBillingRows(state.vault, state.prefs, period, clientId)
    }
    val totalHrs = rows.sumOf { it.hours }
    val totalSum = rows.sumOf { it.sum }

    BaseModalDialog("Биллинг, табель и акт / счёт", onDismiss) {
        SimpleDropdown("Период", periodLabels[period] ?: period, periodLabels.toList()) { period = it }
        SimpleDropdown(
            "Клиент",
            clients.firstOrNull { it.id == clientId }?.name ?: "Все клиенты",
            listOf("" to "Все клиенты") + clients.map { it.id to it.name }
        ) { clientId = it }
        OutlinedTextField(value = issuer, onValueChange = { issuer = it }, label = { Text("Исполнитель") }, singleLine = true, modifier = Modifier.fillMaxWidth())

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCard("Сессий", "${rows.size}", Modifier.weight(1f))
            StatCard("Часов", String.format(Locale.US, "%.2f", totalHrs), Modifier.weight(1f))
            StatCard("Итого", BusinessLogic.formatMoney(totalSum, state.prefs.currency), Modifier.weight(1.4f))
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = { onExportCsv(BusinessLogic.buildBillingCsv(rows, state.prefs.currency)) },
                modifier = Modifier.weight(1f)
            ) { Text("CSV (Excel)", fontSize = 12.sp) }
            Button(
                onClick = {
                    vm.updatePrefs(state.prefs.copy(issuerName = issuer.ifBlank { "Busya Project" }))
                    val cust = clients.firstOrNull { it.id == clientId }?.name ?: "Сводный отчёт"
                    onExportHtml(BusinessLogic.buildInvoiceHtml(rows, issuer, cust, periodLabels[period] ?: "", state.prefs.currency))
                },
                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
                modifier = Modifier.weight(1f)
            ) { Text("Акт (.html)", fontSize = 12.sp, fontWeight = FontWeight.Bold) }
        }

        HorizontalDivider(color = p.border)
        if (rows.isEmpty()) {
            Text("Нет оплачиваемых записей за выбранный период.", color = p.text3, fontSize = 12.5.sp)
        } else {
            rows.forEach { r ->
                Row(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(p.surface2).padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(r.title, color = p.text, fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                        Text("${r.date} • ${r.clientName} • ${String.format(Locale.US, "%.2f", r.hours)} ч", color = p.text3, fontSize = 11.sp)
                    }
                    Text(BusinessLogic.formatMoney(r.sum, state.prefs.currency), color = p.ok, fontWeight = FontWeight.ExtraBold, fontSize = 12.5.sp)
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier) {
    val p = LocalBusyaPalette.current
    Column(
        modifier = modifier.clip(RoundedCornerShape(10.dp)).background(p.surface2).border(1.dp, p.border, RoundedCornerShape(10.dp)).padding(10.dp)
    ) {
        Text(label.uppercase(), color = p.text3, fontSize = 9.5.sp, fontWeight = FontWeight.Bold)
        Text(value, color = p.text, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, maxLines = 1)
    }
}

@Composable
fun FreeBusyDialog(state: MainUiState, vm: MainViewModel, onDismiss: () -> Unit) {
    val p = LocalBusyaPalette.current
    val clipboard = LocalClipboardManager.current
    var duration by remember { mutableIntStateOf(60) }
    var days by remember { mutableIntStateOf(7) }
    var buffer by remember { mutableIntStateOf(15) }
    var output by remember { mutableStateOf(BusinessLogic.calcFreeBusy(state.vault, state.prefs, 60, 7, 15)) }

    BaseModalDialog("Поиск свободных окон (Free-Busy)", onDismiss) {
        SimpleDropdown("Длительность", "$duration мин", listOf("30" to "30 мин", "45" to "45 мин", "60" to "60 мин", "90" to "90 мин", "120" to "2 часа")) {
            duration = it.toIntOrNull() ?: 60
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(Modifier.weight(1f)) {
                SimpleDropdown("Горизонт", "$days дн.", listOf("3" to "3 дня", "7" to "7 дней", "14" to "14 дней")) { days = it.toIntOrNull() ?: 7 }
            }
            Box(Modifier.weight(1f)) {
                SimpleDropdown("Буфер", "$buffer мин", listOf("0" to "0 мин", "10" to "10 мин", "15" to "15 мин", "30" to "30 мин")) { buffer = it.toIntOrNull() ?: 15 }
            }
        }
        Button(
            onClick = { output = BusinessLogic.calcFreeBusy(state.vault, state.prefs, duration, days, buffer) },
            colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Найти свободные окна", fontWeight = FontWeight.Bold) }

        OutlinedTextField(value = output, onValueChange = {}, readOnly = true, minLines = 6, modifier = Modifier.fillMaxWidth())

        OutlinedButton(onClick = {
            clipboard.setText(AnnotatedString(output))
            vm.showToast("Карточка свободных окон скопирована")
        }, modifier = Modifier.fillMaxWidth()) { Text("Скопировать карточку") }
    }
}

@Composable
fun AnalyticsDialog(state: MainUiState, onDismiss: () -> Unit) {
    val p = LocalBusyaPalette.current
    val (mStart, mEnd) = RecurrenceEngine.dateRangeForMonth(state.cursor)
    val occs = remember(state.vault, mStart, mEnd, state.hiddenUnlocked) {
        RecurrenceEngine.expandEvents(state.vault, mStart, mEnd, state.hiddenUnlocked)
    }
    val calById = state.vault.calendars.associateBy { it.id }
    val cliById = state.vault.clients.filter { !it.deleted }.associateBy { it.id }
    val hoursByCal = mutableMapOf<String, Double>()
    var totalH = 0.0
    var billableH = 0.0
    var revenue = 0.0
    val hoursByDay = mutableMapOf<Int, Double>()

    for (o in occs) {
        val h = DateUtils.clippedHoursInRange(o.startMs, o.endMs, o.event.allDay, mStart, mEnd)
        hoursByCal[o.event.calendarId] = (hoursByCal[o.event.calendarId] ?: 0.0) + h
        totalH += h
        if (o.event.billable) {
            billableH += h
            revenue += h * BusinessLogic.resolveHourlyRate(o.event, cliById[o.event.clientId], state.prefs.defaultRate)
        }
        val d = DateUtils.msToLocalDate(o.startMs)
        if (d.monthValue == state.cursor.monthValue && d.year == state.cursor.year) {
            hoursByDay[d.dayOfMonth] = (hoursByDay[d.dayOfMonth] ?: 0.0) + h
        }
    }
    val overloaded = hoursByDay.values.count { it >= 6.0 }

    BaseModalDialog("Аналитика времени и загрузки", onDismiss) {
        if (totalH <= 0.0) {
            Text("В этом месяце пока нет событий для статистики.", color = p.text3)
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Всего", String.format(Locale.US, "%.1f ч", totalH), Modifier.weight(1f))
                StatCard("Оплач.", String.format(Locale.US, "%.1f ч", billableH), Modifier.weight(1f))
                StatCard("≥6ч", "$overloaded дн.", Modifier.weight(0.9f))
            }
            StatCard("Выручка за месяц", BusinessLogic.formatMoney(revenue, state.prefs.currency), Modifier.fillMaxWidth())

            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.size(160.dp)) {
                    var startAngle = -90f
                    hoursByCal.forEach { (calId, hrs) ->
                        val sweep = (hrs / totalH * 360.0).toFloat()
                        val col = parseHexColor(calById[calId]?.color ?: "#d4af37")
                        drawArc(col, startAngle, sweep, false, style = Stroke(width = 28f, cap = StrokeCap.Butt))
                        startAngle += sweep
                    }
                }
                Text(String.format(Locale.US, "%.1f ч", totalH), color = p.text, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
            }

            hoursByCal.forEach { (calId, hrs) ->
                val cal = calById[calId]
                val pct = ((hrs / totalH) * 100).toInt()
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(10.dp).clip(RoundedCornerShape(3.dp)).background(parseHexColor(cal?.color ?: "#d4af37")))
                        Text(cal?.name ?: "Календарь", color = p.text, fontSize = 13.sp)
                    }
                    Text("${String.format(Locale.US, "%.1f", hrs)} ч ($pct%)", color = p.text2, fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                }
            }
        }
    }
}

@Composable
fun ResourcesDialog(state: MainUiState, vm: MainViewModel, onDismiss: () -> Unit) {
    val p = LocalBusyaPalette.current
    var name by remember { mutableStateOf("") }
    val list = state.vault.resources.filter { !it.deleted }

    BaseModalDialog("Ресурсы и переговорные", onDismiss) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Переговорная / Проектор") }, singleLine = true, modifier = Modifier.weight(1f))
            Button(onClick = { if (name.isNotBlank()) { vm.addResource(name); name = "" } }) { Text("+") }
        }
        if (list.isEmpty()) Text("Ресурсов пока нет.", color = p.text3)
        list.forEach { r ->
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp)).background(p.surface2).padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(r.name, color = p.text, fontWeight = FontWeight.SemiBold)
                IconButton(onClick = { vm.deleteResource(r.id) }) {
                    Icon(Icons.Default.Delete, contentDescription = "Удалить", tint = p.danger)
                }
            }
        }
    }
}

@Composable
fun HiddenVaultDialog(state: MainUiState, vm: MainViewModel, onDismiss: () -> Unit) {
    val p = LocalBusyaPalette.current
    var pw by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = p.surface,
        title = { Text("Скрытый контур («двойное дно»)") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    if (state.hiddenUnlocked) "Скрытые календари сейчас видны."
                    else "Введите второй пароль, чтобы показать скрытые календари.",
                    color = p.text2,
                    fontSize = 13.sp
                )
                if (!state.hiddenUnlocked) {
                    OutlinedTextField(
                        value = pw,
                        onValueChange = { pw = it },
                        label = { Text("Второй пароль") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        },
        confirmButton = {
            if (state.hiddenUnlocked) {
                Button(onClick = { vm.hideHiddenVault(); onDismiss() }, colors = ButtonDefaults.buttonColors(containerColor = p.danger)) {
                    Text("Скрыть обратно")
                }
            } else {
                Button(onClick = { if (vm.unlockHidden(pw)) onDismiss() }) { Text("Открыть") }
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}
