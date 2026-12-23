package org.busya.business.calendar.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.busya.business.calendar.crypto.CryptoEngine
import org.busya.business.calendar.data.*
import org.busya.business.calendar.model.*
import org.busya.business.calendar.notifications.ReminderReceiver
import org.busya.business.calendar.notifications.ReminderScheduler
import org.busya.business.calendar.widget.WidgetSnapshotStore
import org.json.JSONObject
import java.time.LocalDate
import java.time.LocalDateTime

enum class LockMode { SETUP, UNLOCK, NONE }

data class MainUiState(
    val lockMode: LockMode = LockMode.SETUP,
    val lockBusy: Boolean = false,
    val lockError: String = "",
    val vault: Vault = Vault(),
    val prefs: AppPrefs = AppPrefs(),
    val cloud: CloudConfig = CloudConfig(),
    val viewMode: CalendarViewMode = CalendarViewMode.MONTH,
    val cursor: LocalDate = LocalDate.now(),
    val miniCursor: LocalDate = LocalDate.now(),
    val searchQuery: String = "",
    val hiddenUnlocked: Boolean = false,
    val syncBusy: Boolean = false,
    val syncStatus: String = "Локально",
    val syncError: Boolean = false,
    val diagLog: String = "",
    val timer: TimerState = TimerState(),
    val toast: String? = null
)

class MainViewModel(app: Application) : AndroidViewModel(app) {
    private val store = VaultStore(app)
    private val _state = MutableStateFlow(MainUiState())
    val state: StateFlow<MainUiState> = _state.asStateFlow()

    private var masterPassword: String? = null
    private var lastActivityMs: Long = System.currentTimeMillis()
    private var syncDirty: Boolean = false
    private var pushJob: Job? = null
    private var pollJob: Job? = null
    private var autoLockJob: Job? = null

    init {
        val prefs = store.loadPrefs()
        val cloud = store.loadCloud()
        val timer = store.loadTimer()
        val stored = store.readStoredVault()
        val defaultVault = store.createDefaultVault()

        when (stored) {
            is VaultStore.StoredVault.Encrypted -> {
                _state.value = MainUiState(
                    lockMode = LockMode.UNLOCK,
                    prefs = prefs,
                    cloud = cloud,
                    timer = timer,
                    syncStatus = if (cloud.isConfigured()) "Готов" else "Локально"
                )
            }
            is VaultStore.StoredVault.Plain -> {
                _state.value = MainUiState(
                    lockMode = if (prefs.skipPasswordSetup) LockMode.NONE else LockMode.SETUP,
                    vault = stored.vault,
                    prefs = prefs,
                    cloud = cloud,
                    timer = timer,
                    syncStatus = if (cloud.isConfigured()) "Готов" else "Локально"
                )
                refreshSideEffects(stored.vault, prefs)
            }
            VaultStore.StoredVault.Empty -> {
                _state.value = MainUiState(
                    lockMode = LockMode.SETUP,
                    vault = defaultVault,
                    prefs = prefs,
                    cloud = cloud,
                    timer = timer,
                    syncStatus = if (cloud.isConfigured()) "Готов" else "Локально"
                )
            }
        }
        startAutoLockWatcher()
    }

    fun touchActivity() { lastActivityMs = System.currentTimeMillis() }

    fun showToast(msg: String) {
        _state.value = _state.value.copy(toast = msg)
    }

    fun clearToast() {
        _state.value = _state.value.copy(toast = null)
    }

    private fun refreshSideEffects(vault: Vault, prefs: AppPrefs) {
        val ctx = getApplication<Application>()
        viewModelScope.launch(Dispatchers.IO) {
            ReminderScheduler.rescheduleAll(ctx, vault, prefs.notifSound)
            WidgetSnapshotStore.updateSnapshot(ctx, vault, prefs)
        }
    }

    private fun startAutoLockWatcher() {
        autoLockJob?.cancel()
        autoLockJob = viewModelScope.launch {
            while (true) {
                delay(20_000L)
                val s = _state.value
                val min = s.prefs.autoLockMin
                if (min > 0 && masterPassword != null && s.lockMode == LockMode.NONE) {
                    if (System.currentTimeMillis() - lastActivityMs > min * 60_000L) {
                        lockNow()
                        showToast("Сейф автоматически заблокирован")
                    }
                }
            }
        }
    }

    private fun restartPoller() {
        pollJob?.cancel()
        val sec = _state.value.cloud.autoIntervalSec
        if (sec > 0 && _state.value.cloud.isConfigured() && masterPassword != null) {
            pollJob = viewModelScope.launch {
                while (true) {
                    delay(sec * 1000L)
                    if (_state.value.lockMode == LockMode.NONE && !_state.value.syncBusy) {
                        syncNow(silent = true)
                    }
                }
            }
        }
    }

    private fun schedulePush() {
        pushJob?.cancel()
        pushJob = viewModelScope.launch {
            delay(750L)
            if (_state.value.cloud.isConfigured() && masterPassword != null && !_state.value.syncBusy) {
                syncNow(silent = true)
            }
        }
    }

    fun setupPassword(pw: String, confirm: String) {
        if (pw.length < 4) {
            _state.value = _state.value.copy(lockError = "Пароль должен содержать минимум 4 символа.")
            return
        }
        if (pw != confirm) {
            _state.value = _state.value.copy(lockError = "Пароли не совпадают.")
            return
        }
        _state.value = _state.value.copy(lockBusy = true, lockError = "")
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val vault = _state.value.vault.normalized()
                val prefs = _state.value.prefs.copy(skipPasswordSetup = false)
                store.savePrefs(prefs)
                store.writeVault(vault, pw)
                masterPassword = pw
                lastActivityMs = System.currentTimeMillis()
                _state.value = _state.value.copy(
                    lockMode = LockMode.NONE,
                    lockBusy = false,
                    vault = vault,
                    prefs = prefs
                )
                refreshSideEffects(vault, prefs)
                restartPoller()
                showToast("Мастер-пароль создан, сейф зашифрован AES-256-GCM!")
            } catch (e: Exception) {
                _state.value = _state.value.copy(lockBusy = false, lockError = e.message ?: "Ошибка шифрования")
            }
        }
    }

    fun skipPasswordSetup() {
        viewModelScope.launch(Dispatchers.IO) {
            val prefs = _state.value.prefs.copy(skipPasswordSetup = true)
            val vault = _state.value.vault.normalized()
            store.savePrefs(prefs)
            store.writeVault(vault, null)
            masterPassword = null
            _state.value = _state.value.copy(lockMode = LockMode.NONE, prefs = prefs, vault = vault)
            refreshSideEffects(vault, prefs)
            showToast("Вход без шифрования сохранён (пароль можно задать в Настройках)")
        }
    }

    fun unlock(pw: String) {
        if (pw.isEmpty()) {
            _state.value = _state.value.copy(lockError = "Введите мастер-пароль.")
            return
        }
        _state.value = _state.value.copy(lockBusy = true, lockError = "")
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val stored = store.readStoredVault()
                val vault = when (stored) {
                    is VaultStore.StoredVault.Encrypted -> {
                        val dec = CryptoEngine.decryptJson(stored.envelope, pw)
                        if (!Vault.isValidImport(dec)) throw RuntimeException("Структура расшифрованного сейфа повреждена")
                        Vault.fromJson(dec)
                    }
                    is VaultStore.StoredVault.Plain -> stored.vault
                    VaultStore.StoredVault.Empty -> store.createDefaultVault()
                }
                masterPassword = pw
                lastActivityMs = System.currentTimeMillis()
                _state.value = _state.value.copy(lockMode = LockMode.NONE, lockBusy = false, vault = vault)
                refreshSideEffects(vault, _state.value.prefs)
                restartPoller()
                if (_state.value.cloud.isConfigured()) syncNow(silent = true)
            } catch (e: Exception) {
                _state.value = _state.value.copy(lockBusy = false, lockError = e.message ?: "Неверный мастер-пароль")
            }
        }
    }

    fun lockNow() {
        if (masterPassword == null) {
            showToast("Задайте мастер-пароль в Настройки → Шифрование")
            return
        }
        pollJob?.cancel()
        pushJob?.cancel()
        masterPassword = null
        _state.value = _state.value.copy(
            lockMode = LockMode.UNLOCK,
            hiddenUnlocked = false,
            lockError = "",
            vault = Vault()
        )
    }

    fun resetVault() {
        val ctx = getApplication<Application>()
        pollJob?.cancel()
        pushJob?.cancel()
        masterPassword = null
        syncDirty = false
        ReminderScheduler.cancelAll(ctx)
        WidgetSnapshotStore.clearSnapshot(ctx)
        store.clearAll()
        val fresh = store.createDefaultVault()
        _state.value = MainUiState(lockMode = LockMode.SETUP, vault = fresh)
        showToast("Локальный сейф полностью сброшен")
    }

    private fun commitVault(newVault: Vault, triggerCloud: Boolean = true) {
        val stamped = newVault.copy(updatedAt = System.currentTimeMillis()).normalized()
        _state.value = _state.value.copy(vault = stamped)
        val pw = masterPassword
        val prefs = _state.value.prefs
        viewModelScope.launch(Dispatchers.IO) {
            store.writeVault(stamped, pw)
            if (triggerCloud && _state.value.cloud.isConfigured()) {
                syncDirty = true
                val cloud = _state.value.cloud.copy(pendingPush = true)
                store.saveCloud(cloud)
                _state.value = _state.value.copy(cloud = cloud)
                schedulePush()
            }
        }
        refreshSideEffects(stamped, prefs)
    }

    // Navigation
    fun setViewMode(mode: CalendarViewMode) { _state.value = _state.value.copy(viewMode = mode) }
    fun setCursor(date: LocalDate) { _state.value = _state.value.copy(cursor = date, miniCursor = date.withDayOfMonth(1)) }
    fun stepMiniCursor(months: Long) { _state.value = _state.value.copy(miniCursor = _state.value.miniCursor.plusMonths(months)) }
    fun goToday() { setCursor(LocalDate.now()) }
    fun setSearch(q: String) { _state.value = _state.value.copy(searchQuery = q) }

    fun stepPeriod(dir: Int) {
        val c = _state.value.cursor
        val next = when (_state.value.viewMode) {
            CalendarViewMode.YEAR -> c.plusYears(dir.toLong())
            CalendarViewMode.WEEK -> c.plusWeeks(dir.toLong())
            CalendarViewMode.DAY -> c.plusDays(dir.toLong())
            else -> c.plusMonths(dir.toLong())
        }
        setCursor(next)
    }

    // Events CRUD
    fun saveEvent(ev: CalendarEvent) {
        val list = _state.value.vault.events.toMutableList()
        val idx = list.indexOfFirst { it.id == ev.id }
        val updated = ev.copy(updatedAt = System.currentTimeMillis())
        if (idx >= 0) list[idx] = updated else list.add(updated)
        commitVault(_state.value.vault.copy(events = list))
        showToast(if (idx >= 0) "Событие обновлено" else "Событие добавлено")
    }

    fun deleteEvent(id: String) {
        val list = _state.value.vault.events.map {
            if (it.id == id) it.copy(deleted = true, updatedAt = System.currentTimeMillis()) else it
        }
        commitVault(_state.value.vault.copy(events = list))
        showToast("Событие удалено")
    }

    fun deleteSingleOccurrence(id: String, occDate: String) {
        val list = _state.value.vault.events.map {
            if (it.id == id) it.copy(exdates = (it.exdates + occDate).distinct(), updatedAt = System.currentTimeMillis()) else it
        }
        commitVault(_state.value.vault.copy(events = list))
        showToast("День $occDate исключён из серии")
    }

    fun saveQuickEvent(raw: String) {
        if (raw.isBlank()) return
        val s = _state.value
        val defCal = RecurrenceEngine.defaultCalendar(s.vault, s.hiddenUnlocked)
        val p = QuickAddParser.parse(raw, RecurrenceEngine.activeCalendars(s.vault, s.hiddenUnlocked), defCal.id)
        val ev = CalendarEvent(
            id = newUid("ev"),
            calendarId = p.calendarId,
            title = p.title,
            start = "${p.dateStr}T${if (p.allDay) "00:00" else p.startTime}",
            end = "${p.endDateStr}T${if (p.allDay) "23:59" else p.endTime}",
            allDay = p.allDay,
            tags = p.tags,
            reminder = 15
        )
        saveEvent(ev)
    }

    // Calendars CRUD
    fun toggleCalendarVisible(id: String, visible: Boolean) {
        val list = _state.value.vault.calendars.map {
            if (it.id == id) it.copy(visible = visible, updatedAt = System.currentTimeMillis()) else it
        }
        commitVault(_state.value.vault.copy(calendars = list))
    }

    fun addCalendar(name: String, color: String, hidden: Boolean) {
        val cal = CalendarItem(newUid("cal"), name, color, true, hidden, false, System.currentTimeMillis())
        commitVault(_state.value.vault.copy(calendars = _state.value.vault.calendars + cal))
        if (hidden && _state.value.prefs.hiddenPassHash.isEmpty()) {
            showToast("Задайте второй пароль в Настройки → Шифрование!")
        }
    }

    fun deleteCalendar(id: String) {
        val target = _state.value.vault.calendars.firstOrNull { it.id == id } ?: return
        val primCount = _state.value.vault.calendars.count { !it.deleted && !it.hidden }
        if (!target.hidden && primCount <= 1) {
            showToast("Нельзя удалить последний основной календарь")
            return
        }
        val list = _state.value.vault.calendars.map {
            if (it.id == id) it.copy(deleted = true, updatedAt = System.currentTimeMillis()) else it
        }
        commitVault(_state.value.vault.copy(calendars = list))
    }

    // Tasks CRUD
    fun addTask(title: String, priority: String = "med") {
        if (title.isBlank()) return
        val t = TaskItem(newUid("task"), title.trim(), priority, false, false, System.currentTimeMillis())
        commitVault(_state.value.vault.copy(tasks = _state.value.vault.tasks + t))
    }

    fun toggleTask(id: String, done: Boolean) {
        val list = _state.value.vault.tasks.map {
            if (it.id == id) it.copy(done = done, updatedAt = System.currentTimeMillis()) else it
        }
        commitVault(_state.value.vault.copy(tasks = list))
    }

    fun deleteTask(id: String) {
        val list = _state.value.vault.tasks.map {
            if (it.id == id) it.copy(deleted = true, updatedAt = System.currentTimeMillis()) else it
        }
        commitVault(_state.value.vault.copy(tasks = list))
    }

    fun convertNotesToTasks(eventTitle: String, notes: String) {
        val items = notes.lines().mapNotNull { ln ->
            Regex("^\\s*-\\s*\\[\\s]\\s*(.+)$").find(ln)?.groupValues?.get(1)?.trim()?.takeIf { it.isNotEmpty() }
        }
        if (items.isEmpty()) {
            showToast("Нет пунктов вида «- [ ] текст»")
            return
        }
        val prefix = if (eventTitle.isNotBlank()) "[${eventTitle.take(18)}] " else ""
        val added = items.map { TaskItem(newUid("task"), "$prefix$it", "med", false, false, System.currentTimeMillis()) }
        commitVault(_state.value.vault.copy(tasks = _state.value.vault.tasks + added))
        showToast("Создано задач из протокола: ${added.size}")
    }

    // Templates, Resources, Clients
    fun saveTemplate(name: String, durationMin: Int, calendarId: String, notes: String) {
        val tpl = EventTemplate(newUid("tpl"), name, durationMin.coerceAtLeast(15), calendarId, notes, false, System.currentTimeMillis())
        commitVault(_state.value.vault.copy(templates = _state.value.vault.templates + tpl))
        showToast("Сохранено в шаблоны")
    }

    fun addResource(name: String) {
        if (name.isBlank()) return
        val res = ResourceItem(newUid("res"), name.trim(), false, System.currentTimeMillis())
        commitVault(_state.value.vault.copy(resources = _state.value.vault.resources + res))
    }

    fun deleteResource(id: String) {
        val list = _state.value.vault.resources.map {
            if (it.id == id) it.copy(deleted = true, updatedAt = System.currentTimeMillis()) else it
        }
        commitVault(_state.value.vault.copy(resources = list))
    }

    fun addClient(name: String, contact: String, rate: Double?) {
        if (name.isBlank()) return
        val r = rate ?: _state.value.prefs.defaultRate
        val cli = ClientItem(newUid("cli"), name.trim(), contact.trim(), r.coerceAtLeast(0.0), false, System.currentTimeMillis())
        commitVault(_state.value.vault.copy(clients = _state.value.vault.clients + cli))
        showToast("Клиент «${cli.name}» добавлен")
    }

    fun deleteClient(id: String) {
        val list = _state.value.vault.clients.map {
            if (it.id == id) it.copy(deleted = true, updatedAt = System.currentTimeMillis()) else it
        }
        commitVault(_state.value.vault.copy(clients = list))
    }

    // Live Work Timer
    fun updateTimerDraft(title: String, clientId: String) {
        val t = _state.value.timer.copy(title = title, clientId = clientId)
        _state.value = _state.value.copy(timer = t)
        if (t.running) store.saveTimer(t)
    }

    fun toggleWorkTimer() {
        val cur = _state.value.timer
        if (!cur.running) {
            val started = cur.copy(
                running = true,
                startedAt = System.currentTimeMillis(),
                title = cur.title.ifBlank { "Рабочая сессия" }
            )
            _state.value = _state.value.copy(timer = started)
            store.saveTimer(started)
            showToast("Таймер запущен")
        } else {
            val startMs = cur.startedAt
            val endMs = maxOf(System.currentTimeMillis(), startMs + 60_000L)
            val startDt = DateUtils.msToLocalDateTime(startMs)
            val endDt = DateUtils.msToLocalDateTime(endMs)
            val cli = _state.value.vault.clients.firstOrNull { !it.deleted && it.id == cur.clientId }
            val rate = cli?.rate ?: _state.value.prefs.defaultRate
            val workCal = _state.value.vault.calendars.firstOrNull { !it.deleted && it.id == "cal_work" }
                ?: RecurrenceEngine.defaultCalendar(_state.value.vault, _state.value.hiddenUnlocked)
            val mins = maxOf(1L, (endMs - startMs) / 60_000L)
            val ev = CalendarEvent(
                id = newUid("ev_trk"),
                calendarId = workCal.id,
                title = cur.title.ifBlank { "Рабочая сессия" },
                start = DateUtils.toIsoDateTime(startDt),
                end = DateUtils.toIsoDateTime(endDt),
                location = "Трекер времени",
                clientId = cur.clientId,
                billable = cur.clientId.isNotEmpty() || rate > 0.0,
                hourlyRate = rate,
                hourlyRateExplicit = true,
                reminder = -1,
                tags = listOf("#трекер"),
                notes = "Записано трекером Busya Calendar ($mins мин)."
            )
            val stopped = TimerState()
            _state.value = _state.value.copy(timer = stopped)
            store.saveTimer(stopped)
            saveEvent(ev)
        }
    }

    // Prefs & Security
    fun updatePrefs(newPrefs: AppPrefs) {
        _state.value = _state.value.copy(prefs = newPrefs)
        store.savePrefs(newPrefs)
        refreshSideEffects(_state.value.vault, newPrefs)
    }

    fun changeMasterPassword(newPw: String, autoLockMin: Int) {
        val prefs = _state.value.prefs.copy(autoLockMin = autoLockMin, skipPasswordSetup = newPw.isEmpty() && masterPassword == null)
        _state.value = _state.value.copy(prefs = prefs)
        store.savePrefs(prefs)
        if (newPw.isEmpty()) {
            showToast("Параметры безопасности обновлены")
            return
        }
        if (newPw.length < 4) {
            showToast("Минимум 4 символа")
            return
        }
        val oldPw = masterPassword
        masterPassword = newPw
        viewModelScope.launch(Dispatchers.IO) {
            store.writeVault(_state.value.vault, newPw)
            if (_state.value.cloud.isConfigured()) {
                val nextCloud = _state.value.cloud.copy(
                    forceRekeyPush = (oldPw != null && oldPw != newPw),
                    pendingPush = true
                )
                store.saveCloud(nextCloud)
                _state.value = _state.value.copy(cloud = nextCloud)
                syncNow(silent = false)
            } else {
                showToast("Мастер-пароль обновлён!")
            }
            restartPoller()
        }
    }

    fun setHiddenPassword(pw: String) {
        if (pw.isEmpty()) return
        val hash = CryptoEngine.hashText(pw)
        updatePrefs(_state.value.prefs.copy(hiddenPassHash = hash))
        showToast("Пароль скрытого контура сохранён")
    }

    fun unlockHidden(pw: String): Boolean {
        val hash = _state.value.prefs.hiddenPassHash
        if (hash.isEmpty()) {
            showToast("Сначала задайте второй пароль в Настройки → Шифрование")
            return false
        }
        return if (CryptoEngine.hashText(pw) == hash) {
            _state.value = _state.value.copy(hiddenUnlocked = true)
            showToast("Скрытый контур открыт")
            true
        } else {
            showToast("Неверный второй пароль")
            false
        }
    }

    fun hideHiddenVault() {
        _state.value = _state.value.copy(hiddenUnlocked = false)
    }

    fun sendTestNotification() {
        val ctx = getApplication<Application>()
        ReminderReceiver.showNotification(
            ctx,
            "Busya Calendar — Тест",
            "Точные уведомления и напоминания работают корректно!",
            "test_${System.currentTimeMillis()}",
            999999,
            _state.value.prefs.notifSound
        )
        showToast("Тестовое уведомление отправлено")
    }

    // Cloud Sync
    fun saveCloud(cloud: CloudConfig) {
        val clean = cloud.copy(ghRepo = cloud.sanitizeRepo(), ghToken = cloud.ghToken.replace(Regex("[\\r\\n\\s]+"), ""))
        val prev = _state.value.cloud
        val changedEndpoint = prev.provider != clean.provider || prev.ghRepo != clean.ghRepo ||
            prev.ghBranch != clean.ghBranch || prev.ghPath != clean.ghPath || prev.davUrl != clean.davUrl
        val finalCloud = if (changedEndpoint) clean.copy(lastRemoteSha = "", lastRemoteEtag = "", lastSyncAt = 0L, forceRekeyPush = false) else clean
        _state.value = _state.value.copy(cloud = finalCloud, syncStatus = if (finalCloud.isConfigured()) "Готов" else "Локально")
        store.saveCloud(finalCloud)
        restartPoller()
    }

    fun syncNow(silent: Boolean = false) {
        val s = _state.value
        val pw = masterPassword
        if (!s.cloud.isConfigured()) {
            if (!silent) showToast("Сначала настройте облако в Настройки → Облако")
            return
        }
        if (pw.isNullOrEmpty()) {
            if (!silent) showToast("Для E2EE-синхронизации задайте мастер-пароль")
            return
        }
        if (s.syncBusy) return

        _state.value = s.copy(syncBusy = true, syncStatus = "Обмен...", syncError = false)
        viewModelScope.launch {
            val res = CloudSyncManager.sync(s.vault, s.cloud, pw, syncDirty)
            store.saveCloud(res.updatedCloud)
            if (res.ok) {
                syncDirty = false
                val newVault = res.updatedVault ?: _state.value.vault
                if (res.updatedVault != null) {
                    withContext(Dispatchers.IO) { store.writeVault(newVault, pw) }
                    refreshSideEffects(newVault, _state.value.prefs)
                }
                _state.value = _state.value.copy(
                    syncBusy = false,
                    syncStatus = DateUtils.formatTime(System.currentTimeMillis()),
                    syncError = false,
                    cloud = res.updatedCloud,
                    vault = newVault
                )
                if (!silent) showToast(res.message)
            } else {
                _state.value = _state.value.copy(
                    syncBusy = false,
                    syncStatus = "Ошибка",
                    syncError = true,
                    cloud = res.updatedCloud
                )
                if (!silent) showToast(res.message)
            }
        }
    }

    fun runDiagnostics() {
        viewModelScope.launch {
            _state.value = _state.value.copy(diagLog = "Проверка сети...")
            val log = CloudSyncManager.diagnose(_state.value.cloud)
            _state.value = _state.value.copy(diagLog = log)
        }
    }

    // Import / Export helpers
    fun exportIcsString(): String {
        val allowed = RecurrenceEngine.activeCalendars(_state.value.vault, _state.value.hiddenUnlocked).map { it.id }.toSet()
        return IcsCodec.buildIcs(_state.value.vault.events.filter { !it.deleted && it.calendarId in allowed })
    }

    fun exportJsonString(): String = _state.value.vault.toJson().toString(2)

    fun exportBcalString(): String? {
        val pw = masterPassword ?: return null
        return CryptoEngine.encryptJson(_state.value.vault.toJson(), pw).toString(2)
    }

    fun exportGuestRoString(calId: String, guestPw: String): String {
        val cal = _state.value.vault.calendars.firstOrNull { it.id == calId }
            ?: RecurrenceEngine.defaultCalendar(_state.value.vault, _state.value.hiddenUnlocked)
        val evs = org.json.JSONArray()
        _state.value.vault.events.filter { !it.deleted && it.calendarId == calId }.forEach { e ->
            val obj = if (e.privacy == "private") {
                JSONObject().apply {
                    put("id", e.id); put("calendarId", e.calendarId); put("title", "Занято")
                    put("start", e.start); put("end", e.end); put("allDay", e.allDay)
                    put("status", "busy"); put("privacy", "private")
                    put("repeat", e.repeat.toJson()); put("exdates", org.json.JSONArray(e.exdates))
                }
            } else e.toJson()
            evs.put(obj)
        }
        val pkg = JSONObject().apply {
            put("type", "busya-readonly")
            put("calendar", JSONObject().apply { put("id", cal.id); put("name", cal.name); put("color", cal.color) })
            put("events", evs)
        }
        return CryptoEngine.encryptJson(pkg, guestPw).toString(2)
    }

    fun importIcs(text: String) {
        val defCal = RecurrenceEngine.defaultCalendar(_state.value.vault, _state.value.hiddenUnlocked).id
        val imported = IcsCodec.parseIcs(text.removePrefix("\uFEFF"), defCal)
        val curEvents = _state.value.vault.events.toMutableList()
        var added = 0
        var updated = 0
        for (imp in imported) {
            if (imp.recurrenceId.isNotEmpty() && imp.icsUid.isNotEmpty()) {
                val mi = curEvents.indexOfFirst { !it.deleted && it.recurrenceId.isEmpty() && it.icsUid == imp.icsUid }
                if (mi >= 0) {
                    val m = curEvents[mi]
                    curEvents[mi] = m.copy(exdates = (m.exdates + imp.recurrenceId).distinct(), updatedAt = System.currentTimeMillis())
                }
            }
            val ei = curEvents.indexOfFirst {
                if (imp.icsUid.isNotEmpty() && it.icsUid.isNotEmpty()) {
                    it.icsUid == imp.icsUid && it.recurrenceId == imp.recurrenceId
                } else it.id == imp.id
            }
            if (ei >= 0) {
                val old = curEvents[ei]
                curEvents[ei] = imp.copy(
                    id = old.id, calendarId = old.calendarId, clientId = old.clientId, resourceId = old.resourceId,
                    billable = old.billable, hourlyRate = old.hourlyRate, hourlyRateExplicit = old.hourlyRateExplicit,
                    bufferMin = old.bufferMin, deleted = false, updatedAt = System.currentTimeMillis()
                )
                updated++
            } else {
                curEvents.add(imp)
                added++
            }
        }
        commitVault(_state.value.vault.copy(events = curEvents))
        showToast("Импорт .ics: добавлено $added, обновлено $updated")
    }

    fun importPlainJson(text: String) {
        try {
            val obj = JSONObject(text.removePrefix("\uFEFF"))
            if (!Vault.isValidImport(obj)) throw RuntimeException("Некорректная структура JSON")
            val merged = VaultStore.mergeVaults(_state.value.vault, Vault.fromJson(obj))
            commitVault(merged)
            showToast("JSON импортирован и объединён")
        } catch (e: Exception) {
            showToast("Ошибка JSON: ${e.message}")
        }
    }

    fun importBcal(text: String, pw: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val env = JSONObject(text.removePrefix("\uFEFF"))
                val dec = CryptoEngine.decryptJson(env, pw)
                if (!Vault.isValidImport(dec)) throw RuntimeException("Некорректный формат .bcal")
                val merged = VaultStore.mergeVaults(_state.value.vault, Vault.fromJson(dec))
                commitVault(merged)
                showToast("Бэкап .bcal успешно объединён!")
            } catch (e: Exception) {
                showToast(e.message ?: "Ошибка расшифровки .bcal")
            }
        }
    }

    fun importGuestRo(text: String, pw: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val env = JSONObject(text.removePrefix("\uFEFF"))
                val pkg = CryptoEngine.decryptJson(env, pw)
                val calObj = pkg.optJSONObject("calendar") ?: throw RuntimeException("Нет календаря в .bcal-ro")
                val evArr = pkg.optJSONArray("events") ?: throw RuntimeException("Нет событий в .bcal-ro")
                val calId = newUid("cal_guest")
                val calName = calObj.optString("name", "Гость")
                val cal = CalendarItem(calId, "[Гость] $calName", calObj.optString("color", "#06b6d4"), true, false, false, System.currentTimeMillis())
                val newEvs = buildList {
                    for (i in 0 until evArr.length()) {
                        evArr.optJSONObject(i)?.let {
                            add(CalendarEvent.fromJson(it).copy(id = newUid("ev_ro"), calendarId = calId, updatedAt = System.currentTimeMillis()))
                        }
                    }
                }
                commitVault(_state.value.vault.copy(
                    calendars = _state.value.vault.calendars + cal,
                    events = _state.value.vault.events + newEvs
                ))
                showToast("Гостевой календарь «$calName» добавлен")
            } catch (e: Exception) {
                showToast(e.message ?: "Ошибка открытия .bcal-ro")
            }
        }
    }
}
