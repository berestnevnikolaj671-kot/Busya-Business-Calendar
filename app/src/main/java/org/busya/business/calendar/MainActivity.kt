package org.busya.business.calendar

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import org.busya.business.calendar.data.DateUtils
import org.busya.business.calendar.data.IcsCodec
import org.busya.business.calendar.data.ParsedQuickEvent
import org.busya.business.calendar.model.CalendarEvent
import org.busya.business.calendar.model.CalendarViewMode
import org.busya.business.calendar.ui.*
import org.busya.business.calendar.ui.theme.BusyaTheme
import org.busya.business.calendar.ui.theme.LocalBusyaPalette
import org.busya.business.calendar.widget.BusyaWidgetProvider
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    private val vm: MainViewModel by viewModels()
    private var pendingWidgetQuickAdd by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (intent?.getBooleanExtra(BusyaWidgetProvider.EXTRA_OPEN_QUICK_ADD, false) == true) {
            pendingWidgetQuickAdd = true
        }
        setContent {
            val state by vm.state.collectAsState()
            BusyaTheme(theme = state.prefs.theme, accentHex = state.prefs.accent) {
                BusyaAppRoot(
                    state = state,
                    vm = vm,
                    widgetQuickAdd = pendingWidgetQuickAdd,
                    onConsumeWidgetQuickAdd = { pendingWidgetQuickAdd = false }
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.getBooleanExtra(BusyaWidgetProvider.EXTRA_OPEN_QUICK_ADD, false)) {
            pendingWidgetQuickAdd = true
        }
    }
}

@Composable
private fun BusyaAppRoot(
    state: MainUiState,
    vm: MainViewModel,
    widgetQuickAdd: Boolean,
    onConsumeWidgetQuickAdd: () -> Unit
) {
    val p = LocalBusyaPalette.current
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val snackbarHostState = remember { SnackbarHostState() }

    // Modal states
    var showQuickAdd by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var settingsTab by remember { mutableIntStateOf(0) }
    var showClients by remember { mutableStateOf(false) }
    var showBilling by remember { mutableStateOf(false) }
    var showFreeBusy by remember { mutableStateOf(false) }
    var showAnalytics by remember { mutableStateOf(false) }
    var showResources by remember { mutableStateOf(false) }
    var showHidden by remember { mutableStateOf(false) }
    var showViewMenu by remember { mutableStateOf(false) }

    // Event editor state
    var showEventModal by remember { mutableStateOf(false) }
    var editingEvent by remember { mutableStateOf<CalendarEvent?>(null) }
    var editOrigOcc by remember { mutableStateOf("") }
    var editDefDate by remember { mutableStateOf(DateUtils.toIsoDate(LocalDate.now())) }
    var editDefTime by remember { mutableStateOf("10:00") }
    var prefill by remember { mutableStateOf<ParsedQuickEvent?>(null) }

    // File export/import state
    var pendingSaveContent by remember { mutableStateOf<Pair<String, String>?>(null) }
    var pendingPasswordImport by remember { mutableStateOf<Pair<String, String>?>(null) } // ("bcal"|"ro", content)
    var importPwText by remember { mutableStateOf("") }

    val notifPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        vm.showToast(if (granted) "Уведомления разрешены!" else "Разрешение отклонено — включите в настройках Android")
    }

    val createDocLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("*/*")
    ) { uri ->
        val content = pendingSaveContent?.first ?: return@rememberLauncherForActivityResult
        pendingSaveContent = null
        if (uri != null) {
            try {
                ctx.contentResolver.openOutputStream(uri)?.use { it.write(content.toByteArray(Charsets.UTF_8)) }
                vm.showToast("Файл успешно сохранён")
            } catch (e: Exception) {
                vm.showToast("Ошибка сохранения: ${e.message}")
            }
        }
    }

    var activeImportKind by remember { mutableStateOf("") }
    val openDocLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        try {
            val text = ctx.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() } ?: return@rememberLauncherForActivityResult
            when (activeImportKind) {
                "ics" -> vm.importIcs(text)
                "json" -> vm.importPlainJson(text)
                "bcal" -> pendingPasswordImport = "bcal" to text
                "ro" -> pendingPasswordImport = "ro" to text
            }
        } catch (e: Exception) {
            vm.showToast("Ошибка чтения файла: ${e.message}")
        }
    }

    LaunchedEffect(state.toast) {
        val msg = state.toast ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg, duration = SnackbarDuration.Short)
        vm.clearToast()
    }

    LaunchedEffect(widgetQuickAdd, state.lockMode) {
        if (widgetQuickAdd && state.lockMode == LockMode.NONE) {
            showQuickAdd = true
            onConsumeWidgetQuickAdd()
        }
    }

    fun openNewEvent(date: String = DateUtils.toIsoDate(state.cursor), time: String = "10:00", pf: ParsedQuickEvent? = null) {
        editingEvent = null
        editOrigOcc = ""
        editDefDate = date
        editDefTime = time
        prefill = pf
        showEventModal = true
    }

    fun openEditEvent(ev: CalendarEvent, occDate: String) {
        editingEvent = ev
        editOrigOcc = occDate
        editDefDate = occDate
        editDefTime = ev.start.drop(11).take(5).ifEmpty { "10:00" }
        prefill = null
        showEventModal = true
    }

    if (state.lockMode != LockMode.NONE) {
        LockScreen(
            mode = state.lockMode,
            busy = state.lockBusy,
            error = state.lockError,
            onSetup = { pw, c -> vm.setupPassword(pw, c) },
            onUnlock = { pw -> vm.unlock(pw) },
            onSkip = { vm.skipPasswordSetup() },
            onReset = { vm.resetVault() }
        )
        return
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                state = state,
                vm = vm,
                onNewEvent = { openNewEvent() },
                onQuickAdd = { showQuickAdd = true },
                onOpenClients = { showClients = true },
                onOpenBilling = { showBilling = true },
                onOpenFreeBusy = { showFreeBusy = true },
                onOpenAnalytics = { showAnalytics = true },
                onOpenResources = { showResources = true },
                onOpenHidden = { showHidden = true },
                onOpenSettings = { settingsTab = 0; showSettings = true },
                onScheduleTask = { taskTitle ->
                    openNewEvent(
                        DateUtils.toIsoDate(state.cursor),
                        "10:00",
                        ParsedQuickEvent(taskTitle, DateUtils.toIsoDate(state.cursor), "10:00", DateUtils.toIsoDate(state.cursor), "11:00", 60, false, listOf("#задача"), "")
                    )
                },
                onCloseDrawer = { scope.launch { drawerState.close() } }
            )
        }
    ) {
        Scaffold(
            containerColor = p.bg,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                Surface(color = p.surface, tonalElevation = 0.dp) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .statusBarsPadding()
                                .height(54.dp)
                                .padding(horizontal = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Меню", tint = p.text)
                            }
                            IconButton(onClick = { vm.stepPeriod(-1) }, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Default.ChevronLeft, contentDescription = "Назад", tint = p.text2)
                            }
                            val periodTitle = when (state.viewMode) {
                                CalendarViewMode.YEAR -> "${state.cursor.year}"
                                CalendarViewMode.DAY -> DateUtils.dayShortLabel(state.cursor)
                                else -> DateUtils.monthTitle(state.cursor)
                            }
                            Text(
                                periodTitle,
                                color = p.text,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f).padding(horizontal = 4.dp)
                            )
                            IconButton(onClick = { vm.stepPeriod(1) }, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Default.ChevronRight, contentDescription = "Вперёд", tint = p.text2)
                            }
                            Box {
                                TextButton(onClick = { showViewMenu = true }) {
                                    Text(state.viewMode.label, color = p.accent, fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                                    Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = p.accent, modifier = Modifier.size(18.dp))
                                }
                                DropdownMenu(expanded = showViewMenu, onDismissRequest = { showViewMenu = false }) {
                                    CalendarViewMode.entries.forEach { mode ->
                                        DropdownMenuItem(
                                            text = { Text(mode.label, fontWeight = if (mode == state.viewMode) FontWeight.Bold else FontWeight.Normal) },
                                            onClick = { showViewMenu = false; vm.setViewMode(mode) }
                                        )
                                    }
                                }
                            }
                        }
                        HorizontalDivider(color = p.border)
                    }
                }
            },
            bottomBar = {
                Surface(color = p.surface) {
                    Column {
                        HorizontalDivider(color = p.borderStrong)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .navigationBarsPadding()
                                .height(58.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            BottomNavBtn("Меню", Icons.Default.Menu) { scope.launch { drawerState.open() } }
                            BottomNavBtn("Сегодня", Icons.Default.Today) { vm.goToday() }
                            BottomNavBtn("Ввод", Icons.Default.AutoAwesome) { showQuickAdd = true }
                            BottomNavBtn(
                                "Синхр.",
                                Icons.Default.Sync,
                                dotColor = if (state.syncError) p.danger else if (state.cloud.isConfigured()) p.ok else null
                            ) { vm.syncNow(silent = false) }
                            BottomNavBtn("Настр.", Icons.Default.Settings) { settingsTab = 0; showSettings = true }
                        }
                    }
                }
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { openNewEvent() },
                    containerColor = p.accent,
                    contentColor = p.accentInk,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Новое событие")
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (state.prefs.showKpi) {
                    KpiStrip(
                        state = state,
                        onEventsClick = { vm.setViewMode(CalendarViewMode.AGENDA) },
                        onHoursClick = { showAnalytics = true },
                        onBillClick = { showBilling = true },
                        onTasksClick = { scope.launch { drawerState.open() } },
                        onSyncClick = { settingsTab = 2; showSettings = true }
                    )
                }

                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    when (state.viewMode) {
                        CalendarViewMode.MONTH -> MonthView(
                            state = state,
                            onCreateEvent = { ds, t -> openNewEvent(ds, t) },
                            onEditEvent = { ev, occ -> openEditEvent(ev, occ) },
                            onOpenDay = { d -> vm.setCursor(d); vm.setViewMode(CalendarViewMode.DAY) }
                        )
                        CalendarViewMode.WEEK -> TimeGridView(
                            state = state,
                            dayCount = 7,
                            onCreateEvent = { ds, t -> openNewEvent(ds, t) },
                            onEditEvent = { ev, occ -> openEditEvent(ev, occ) },
                            onOpenDay = { d -> vm.setCursor(d); vm.setViewMode(CalendarViewMode.DAY) }
                        )
                        CalendarViewMode.DAY -> TimeGridView(
                            state = state,
                            dayCount = 1,
                            onCreateEvent = { ds, t -> openNewEvent(ds, t) },
                            onEditEvent = { ev, occ -> openEditEvent(ev, occ) },
                            onOpenDay = { d -> vm.setCursor(d) }
                        )
                        CalendarViewMode.AGENDA -> AgendaView(
                            state = state,
                            onEditEvent = { ev, occ -> openEditEvent(ev, occ) }
                        )
                        CalendarViewMode.YEAR -> YearHeatmapView(
                            state = state,
                            onOpenDay = { d -> vm.setCursor(d); vm.setViewMode(CalendarViewMode.DAY) }
                        )
                    }
                }
            }
        }
    }

    // Dialogs & Modals
    if (showQuickAdd) {
        QuickAddDialog(
            state = state,
            onDismiss = { showQuickAdd = false },
            onAdd = { raw -> vm.saveQuickEvent(raw); showQuickAdd = false },
            onOpenFull = { parsed ->
                showQuickAdd = false
                openNewEvent(parsed.dateStr, parsed.startTime, parsed)
            }
        )
    }

    if (showEventModal) {
        EventModal(
            state = state,
            editingEvent = editingEvent,
            origOccDate = editOrigOcc,
            defaultDate = editDefDate,
            defaultTime = editDefTime,
            prefillTitle = prefill?.title ?: "",
            prefillEndDate = prefill?.endDateStr ?: "",
            prefillEndTime = prefill?.endTime ?: "",
            prefillAllDay = prefill?.allDay ?: false,
            prefillTags = prefill?.tags?.joinToString(" ") ?: "",
            prefillCalId = prefill?.calendarId ?: "",
            onDismiss = { showEventModal = false },
            onSave = { ev -> vm.saveEvent(ev); showEventModal = false },
            onDelete = { id -> vm.deleteEvent(id); showEventModal = false },
            onDeleteSingle = { id, occ -> vm.deleteSingleOccurrence(id, occ); showEventModal = false },
            onSaveTemplate = { name, dur, calId, notes -> vm.saveTemplate(name, dur, calId, notes) },
            onNotesToTasks = { title, notes -> vm.convertNotesToTasks(title, notes) },
            onShareIcs = { ev ->
                val ics = IcsCodec.buildIcs(listOf(ev))
                pendingSaveContent = ics to "${ev.title.take(30).ifBlank { "event" }}.ics"
                createDocLauncher.launch("${ev.title.take(30).ifBlank { "event" }}.ics")
            },
            onToast = { vm.showToast(it) }
        )
    }

    if (showSettings) {
        SettingsModal(
            state = state,
            vm = vm,
            initialTab = settingsTab,
            onDismiss = { showSettings = false },
            onRequestNotifPermission = {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                } else {
                    vm.showToast("Уведомления разрешены на вашей версии Android")
                }
            },
            onExportIcs = {
                val fname = "busya-calendar-${DateUtils.toIsoDate(LocalDate.now())}.ics"
                pendingSaveContent = vm.exportIcsString() to fname
                createDocLauncher.launch(fname)
            },
            onImportIcs = {
                activeImportKind = "ics"
                openDocLauncher.launch(arrayOf("*/*"))
            },
            onExportBcal = {
                val bcal = vm.exportBcalString()
                if (bcal == null) {
                    vm.showToast("Задайте мастер-пароль для шифрования .bcal")
                } else {
                    val fname = "busya-backup-${DateUtils.toIsoDate(LocalDate.now())}.bcal"
                    pendingSaveContent = bcal to fname
                    createDocLauncher.launch(fname)
                }
            },
            onImportBcal = {
                activeImportKind = "bcal"
                openDocLauncher.launch(arrayOf("*/*"))
            },
            onExportJson = {
                val fname = "busya-calendar-${DateUtils.toIsoDate(LocalDate.now())}.json"
                pendingSaveContent = vm.exportJsonString() to fname
                createDocLauncher.launch(fname)
            },
            onImportJson = {
                activeImportKind = "json"
                openDocLauncher.launch(arrayOf("*/*"))
            },
            onExportGuestRo = { calId, gPw ->
                val fname = "busya-guest-${DateUtils.toIsoDate(LocalDate.now())}.bcal-ro"
                pendingSaveContent = vm.exportGuestRoString(calId, gPw) to fname
                createDocLauncher.launch(fname)
            },
            onImportGuestRo = {
                activeImportKind = "ro"
                openDocLauncher.launch(arrayOf("*/*"))
            }
        )
    }

    if (showClients) ClientsDialog(state, vm) { showClients = false }
    if (showBilling) {
        BillingDialog(
            state = state,
            vm = vm,
            onDismiss = { showBilling = false },
            onExportCsv = { csv ->
                val fname = "busya-timesheet-${DateUtils.toIsoDate(LocalDate.now())}.csv"
                pendingSaveContent = csv to fname
                createDocLauncher.launch(fname)
            },
            onExportHtml = { html ->
                val fname = "busya-invoice-${DateUtils.toIsoDate(LocalDate.now())}.html"
                pendingSaveContent = html to fname
                createDocLauncher.launch(fname)
            }
        )
    }
    if (showFreeBusy) FreeBusyDialog(state, vm) { showFreeBusy = false }
    if (showAnalytics) AnalyticsDialog(state) { showAnalytics = false }
    if (showResources) ResourcesDialog(state, vm) { showResources = false }
    if (showHidden) HiddenVaultDialog(state, vm) { showHidden = false }

    pendingPasswordImport?.let { (kind, content) ->
        AlertDialog(
            onDismissRequest = { pendingPasswordImport = null; importPwText = "" },
            title = { Text(if (kind == "bcal") "Пароль бэкапа .bcal" else "Гостевой пароль .bcal-ro") },
            text = {
                OutlinedTextField(
                    value = importPwText,
                    onValueChange = { importPwText = it },
                    label = { Text("Пароль") },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    val pw = importPwText
                    pendingPasswordImport = null
                    importPwText = ""
                    if (kind == "bcal") vm.importBcal(content, pw) else vm.importGuestRo(content, pw)
                }) { Text("Открыть") }
            },
            dismissButton = {
                TextButton(onClick = { pendingPasswordImport = null; importPwText = "" }) { Text("Отмена") }
            }
        )
    }
}

@Composable
private fun BottomNavBtn(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    dotColor: androidx.compose.ui.graphics.Color? = null,
    onClick: () -> Unit
) {
    val p = LocalBusyaPalette.current
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Box {
            Icon(icon, contentDescription = label, tint = p.text2, modifier = Modifier.size(21.dp))
            if (dotColor != null) {
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .align(Alignment.TopEnd)
                        .clip(RoundedCornerShape(99.dp))
                        .background(dotColor)
                )
            }
        }
        Text(label, color = p.text3, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}
