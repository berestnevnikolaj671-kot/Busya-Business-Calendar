package org.busya.business.calendar.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.busya.business.calendar.data.DateUtils
import org.busya.business.calendar.data.RecurrenceEngine
import org.busya.business.calendar.model.CalendarItem
import org.busya.business.calendar.ui.theme.LocalBusyaPalette
import org.busya.business.calendar.ui.theme.parseHexColor
import java.time.LocalDate
import java.util.Locale

@Composable
fun DrawerContent(
    state: MainUiState,
    vm: MainViewModel,
    onNewEvent: () -> Unit,
    onQuickAdd: () -> Unit,
    onOpenClients: () -> Unit,
    onOpenBilling: () -> Unit,
    onOpenFreeBusy: () -> Unit,
    onOpenAnalytics: () -> Unit,
    onOpenResources: () -> Unit,
    onOpenHidden: () -> Unit,
    onOpenSettings: () -> Unit,
    onScheduleTask: (String) -> Unit,
    onCloseDrawer: () -> Unit
) {
    val p = LocalBusyaPalette.current
    var newTaskText by remember { mutableStateOf("") }
    var showAddCalDlg by remember { mutableStateOf(false) }
    var timerElapsedSec by remember { mutableLongStateOf(0L) }

    LaunchedEffect(state.timer.running, state.timer.startedAt) {
        while (state.timer.running) {
            timerElapsedSec = ((System.currentTimeMillis() - state.timer.startedAt) / 1000L).coerceAtLeast(0L)
            delay(1000L)
        }
        timerElapsedSec = 0L
    }

    ModalDrawerSheet(
        drawerContainerColor = p.surface,
        drawerContentColor = p.text,
        modifier = Modifier.width(305.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Brand + primary actions
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier.size(34.dp).clip(RoundedCornerShape(9.dp)).background(p.accent),
                    contentAlignment = Alignment.Center
                ) {
                    Text("B", color = p.accentInk, fontWeight = FontWeight.Black, fontSize = 18.sp)
                }
                Column(Modifier.weight(1f)) {
                    Text("Busya Calendar", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = p.text)
                    Text("E2EE • Offline-First", color = p.text3, fontSize = 11.sp)
                }
            }

            Button(
                onClick = { onCloseDrawer(); onNewEvent() },
                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(42.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Создать событие", fontWeight = FontWeight.Bold)
            }

            OutlinedButton(
                onClick = { onCloseDrawer(); onQuickAdd() },
                modifier = Modifier.fillMaxWidth().height(38.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp), tint = p.accent)
                Spacer(Modifier.width(6.dp))
                Text("Быстрый ввод фразой...", color = p.text, fontSize = 12.5.sp)
            }

            // Search
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = { vm.setSearch(it) },
                placeholder = { Text("Поиск событий, #тегов...", fontSize = 12.5.sp) },
                singleLine = true,
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = p.text3, modifier = Modifier.size(18.dp)) },
                trailingIcon = {
                    if (state.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { vm.setSearch("") }) {
                            Icon(Icons.Default.Close, contentDescription = "Очистить", tint = p.text3, modifier = Modifier.size(16.dp))
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            // Mini calendar
            MiniCalendarCard(state, vm, onCloseDrawer)

            // Calendars list
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("КАЛЕНДАРИ", color = p.text3, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                    Row {
                        IconButton(onClick = { onCloseDrawer(); onOpenHidden() }, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Default.Lock, contentDescription = "Скрытый контур", tint = if (state.hiddenUnlocked) p.ok else p.text3, modifier = Modifier.size(16.dp))
                        }
                        IconButton(onClick = { showAddCalDlg = true }, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Default.Add, contentDescription = "Новый календарь", tint = p.accent, modifier = Modifier.size(18.dp))
                        }
                    }
                }
                val activeCals = RecurrenceEngine.activeCalendars(state.vault, state.hiddenUnlocked)
                val primCount = state.vault.calendars.count { !it.deleted && !it.hidden }
                activeCals.forEach { cal ->
                    CalendarListRow(
                        cal = cal,
                        canDelete = cal.hidden || primCount > 1,
                        onToggle = { vm.toggleCalendarVisible(cal.id, it) },
                        onDelete = { vm.deleteCalendar(cal.id) }
                    )
                }
            }

            // To-Do Tasks
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                val openCount = state.vault.tasks.count { !it.deleted && !it.done }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("ЗАДАЧИ (TO-DO)", color = p.text3, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                    Text("$openCount", color = p.accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = newTaskText,
                        onValueChange = { newTaskText = it },
                        placeholder = { Text("Новая задача...", fontSize = 12.sp) },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = {
                            if (newTaskText.isNotBlank()) {
                                vm.addTask(newTaskText)
                                newTaskText = ""
                            }
                        },
                        modifier = Modifier.size(40.dp).clip(RoundedCornerShape(9.dp)).background(p.surface2).border(1.dp, p.border, RoundedCornerShape(9.dp))
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Добавить задачу", tint = p.accent)
                    }
                }
                state.vault.tasks.filter { !it.deleted }.sortedBy { it.done }.forEach { t ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(p.surface2)
                            .border(1.dp, p.border, RoundedCornerShape(8.dp))
                            .padding(horizontal = 6.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(checked = t.done, onCheckedChange = { vm.toggleTask(t.id, it) }, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            t.title,
                            color = if (t.done) p.text3 else p.text,
                            textDecoration = if (t.done) TextDecoration.LineThrough else TextDecoration.None,
                            fontSize = 12.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { onCloseDrawer(); onScheduleTask(t.title) }, modifier = Modifier.size(26.dp)) {
                            Icon(Icons.Default.Event, contentDescription = "В календарь", tint = p.accent, modifier = Modifier.size(15.dp))
                        }
                        IconButton(onClick = { vm.deleteTask(t.id) }, modifier = Modifier.size(26.dp)) {
                            Icon(Icons.Default.Close, contentDescription = "Удалить", tint = p.text3, modifier = Modifier.size(15.dp))
                        }
                    }
                }
            }

            // Live Work Time Tracker
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(p.surface2)
                    .border(1.dp, if (state.timer.running) p.ok else p.border, RoundedCornerShape(12.dp))
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("ТРЕКЕР ВРЕМЕНИ", color = p.text3, fontSize = 10.5.sp, fontWeight = FontWeight.ExtraBold)
                    Text(if (state.timer.running) "Идёт запись" else "Готов", color = if (state.timer.running) p.ok else p.text3, fontSize = 10.5.sp, fontWeight = FontWeight.Bold)
                }
                OutlinedTextField(
                    value = state.timer.title,
                    onValueChange = { vm.updateTimerDraft(it, state.timer.clientId) },
                    placeholder = { Text("Над чем работаете?", fontSize = 12.sp) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    val h = timerElapsedSec / 3600
                    val m = (timerElapsedSec % 3600) / 60
                    val s = timerElapsedSec % 60
                    Text(
                        String.format(Locale.US, "%02d:%02d:%02d", h, m, s),
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        color = if (state.timer.running) p.ok else p.text
                    )
                    Button(
                        onClick = { vm.toggleWorkTimer() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (state.timer.running) p.danger else p.accent,
                            contentColor = if (state.timer.running) Color.White else p.accentInk
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.height(34.dp)
                    ) {
                        Text(if (state.timer.running) "Стоп и в кал." else "Старт", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Business tools grid
            Text("БИЗНЕС И ИНСТРУМЕНТЫ", color = p.text3, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ToolTile("Клиенты CRM", Icons.Default.People, Modifier.weight(1f)) { onCloseDrawer(); onOpenClients() }
                    ToolTile("Биллинг / Акт", Icons.Default.Receipt, Modifier.weight(1f)) { onCloseDrawer(); onOpenBilling() }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ToolTile("Своб. окна", Icons.Default.Schedule, Modifier.weight(1f)) { onCloseDrawer(); onOpenFreeBusy() }
                    ToolTile("Аналитика", Icons.Default.BarChart, Modifier.weight(1f)) { onCloseDrawer(); onOpenAnalytics() }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ToolTile("Ресурсы", Icons.Default.MeetingRoom, Modifier.weight(1f)) { onCloseDrawer(); onOpenResources() }
                    ToolTile("Настройки", Icons.Default.Settings, Modifier.weight(1f)) { onCloseDrawer(); onOpenSettings() }
                }
            }

            OutlinedButton(
                onClick = { onCloseDrawer(); vm.lockNow() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Заблокировать сейф")
            }
        }
    }

    if (showAddCalDlg) {
        AddCalendarDialog(
            onDismiss = { showAddCalDlg = false },
            onAdd = { name, color, hidden ->
                vm.addCalendar(name, color, hidden)
                showAddCalDlg = false
            }
        )
    }
}

@Composable
private fun MiniCalendarCard(state: MainUiState, vm: MainViewModel, onCloseDrawer: () -> Unit) {
    val p = LocalBusyaPalette.current
    val first = state.miniCursor.withDayOfMonth(1)
    val start = DateUtils.weekStart(first, state.prefs.weekStart)
    val dows = if (state.prefs.weekStart == 1) listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
    else listOf("Вс", "Пн", "Вт", "Ср", "Чт", "Пт", "Сб")
    val today = LocalDate.now()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(p.surface2)
            .border(1.dp, p.border, RoundedCornerShape(12.dp))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { vm.stepMiniCursor(-1) }, modifier = Modifier.size(28.dp)) {
                Icon(Icons.Default.ChevronLeft, contentDescription = "Назад", tint = p.text2)
            }
            Text(DateUtils.monthTitle(first), fontWeight = FontWeight.Bold, fontSize = 12.5.sp, color = p.text)
            IconButton(onClick = { vm.stepMiniCursor(1) }, modifier = Modifier.size(28.dp)) {
                Icon(Icons.Default.ChevronRight, contentDescription = "Вперёд", tint = p.text2)
            }
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            dows.forEach { Text(it, modifier = Modifier.weight(1f), textAlign = TextAlign.Center, fontSize = 10.sp, color = p.text3, fontWeight = FontWeight.Bold) }
        }
        for (w in 0 until 6) {
            Row(modifier = Modifier.fillMaxWidth()) {
                for (i in 0 until 7) {
                    val d = start.plusDays((w * 7 + i).toLong())
                    val isSel = d == state.cursor
                    val isToday = d == today
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(26.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isSel) p.accent else if (isToday) p.accentSoft else Color.Transparent)
                            .clickable { vm.setCursor(d); onCloseDrawer() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "${d.dayOfMonth}",
                            fontSize = 11.sp,
                            fontWeight = if (isSel || isToday) FontWeight.ExtraBold else FontWeight.Normal,
                            color = if (isSel) p.accentInk else if (isToday) p.accent else if (d.monthValue == first.monthValue) p.text2 else p.text3.copy(alpha = 0.45f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CalendarListRow(
    cal: CalendarItem,
    canDelete: Boolean,
    onToggle: (Boolean) -> Unit,
    onDelete: () -> Unit
) {
    val p = LocalBusyaPalette.current
    val cColor = parseHexColor(cal.color)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(9.dp))
            .background(p.surface2)
            .border(1.dp, p.border, RoundedCornerShape(9.dp))
            .padding(horizontal = 6.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Checkbox(checked = cal.visible, onCheckedChange = onToggle, modifier = Modifier.size(28.dp))
        Box(modifier = Modifier.size(11.dp).clip(RoundedCornerShape(3.dp)).background(cColor))
        Text(
            (if (cal.hidden) "🔒 " else "") + cal.name,
            color = p.text,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        if (canDelete) {
            IconButton(onClick = onDelete, modifier = Modifier.size(26.dp)) {
                Icon(Icons.Default.Delete, contentDescription = "Удалить", tint = p.text3, modifier = Modifier.size(16.dp))
            }
        }
    }
}

@Composable
private fun ToolTile(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier,
    onClick: () -> Unit
) {
    val p = LocalBusyaPalette.current
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(p.surface2)
            .border(1.dp, p.border, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(icon, contentDescription = null, tint = p.accent, modifier = Modifier.size(18.dp))
        Text(label, color = p.text, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}

@Composable
private fun AddCalendarDialog(onDismiss: () -> Unit, onAdd: (String, String, Boolean) -> Unit) {
    val p = LocalBusyaPalette.current
    var name by remember { mutableStateOf("") }
    var color by remember { mutableStateOf("#d4af37") }
    var hidden by remember { mutableStateOf(false) }
    val colors = listOf("#d4af37", "#2ecc71", "#4f7cff", "#8b5cf6", "#f59e0b", "#ef4444", "#06b6d4")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новый календарь") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Название") },
                    placeholder = { Text("Проекты / Семья") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    colors.forEach { hex ->
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(parseHexColor(hex))
                                .border(if (color == hex) 2.5.dp else 0.dp, p.text, CircleShape)
                                .clickable { color = hex }
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = hidden, onCheckedChange = { hidden = it })
                    Text("Скрытый (двойное дно)", fontSize = 13.sp)
                }
            }
        },
        confirmButton = {
            Button(onClick = { if (name.isNotBlank()) onAdd(name.trim(), color, hidden) }) { Text("Создать") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}
