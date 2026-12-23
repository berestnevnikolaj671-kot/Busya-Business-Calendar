package org.busya.business.calendar.ui

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.busya.business.calendar.crypto.CryptoEngine
import org.busya.business.calendar.data.CloudSyncManager
import org.busya.business.calendar.data.RecurrenceEngine
import org.busya.business.calendar.notifications.ReminderScheduler
import org.busya.business.calendar.ui.theme.LocalBusyaPalette
import org.busya.business.calendar.ui.theme.parseHexColor

@Composable
fun SettingsModal(
    state: MainUiState,
    vm: MainViewModel,
    initialTab: Int = 0,
    onDismiss: () -> Unit,
    onRequestNotifPermission: () -> Unit,
    onExportIcs: () -> Unit,
    onImportIcs: () -> Unit,
    onExportBcal: () -> Unit,
    onImportBcal: () -> Unit,
    onExportJson: () -> Unit,
    onImportJson: () -> Unit,
    onExportGuestRo: (String, String) -> Unit,
    onImportGuestRo: () -> Unit
) {
    val p = LocalBusyaPalette.current
    val ctx = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var tab by remember { mutableIntStateOf(initialTab) }
    val tabs = listOf("Общие", "E2EE", "Облако", "Импорт")

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            color = p.surface,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
                .border(1.dp, p.borderStrong, RoundedCornerShape(18.dp))
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Настройки Busya Calendar", color = p.text, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, contentDescription = "Закрыть", tint = p.text2) }
                }

                TabRow(selectedTabIndex = tab, containerColor = p.surface2, contentColor = p.accent) {
                    tabs.forEachIndexed { idx, lbl ->
                        Tab(selected = tab == idx, onClick = { tab = idx }, text = { Text(lbl, fontSize = 12.sp, fontWeight = FontWeight.Bold) })
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (tab) {
                        0 -> {
                            // Theme selector
                            Text("Тема оформления", color = p.text2, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("gold" to "Золото", "dark" to "Тёмная", "amoled" to "AMOLED", "light" to "Светлая").forEach { (id, lbl) ->
                                    val active = state.prefs.theme == id
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(if (active) p.accentSoft else p.surface2)
                                            .border(if (active) 2.dp else 1.dp, if (active) p.accent else p.border, RoundedCornerShape(10.dp))
                                            .clickable {
                                                val defAccent = when (id) {
                                                    "dark" -> "#4f7cff"
                                                    "light" -> "#9a7415"
                                                    else -> "#d4af37"
                                                }
                                                vm.updatePrefs(state.prefs.copy(theme = id, accent = defAccent))
                                            }
                                            .padding(vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(lbl, color = p.text, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }

                            // Accent dots
                            Text("Акцентный цвет", color = p.text2, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                listOf("#d4af37", "#4f7cff", "#8b5cf6", "#10b981", "#f59e0b", "#ef4444", "#06b6d4").forEach { hex ->
                                    val active = state.prefs.accent.equals(hex, ignoreCase = true)
                                    Box(
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clip(CircleShape)
                                            .background(parseHexColor(hex))
                                            .border(if (active) 2.5.dp else 0.dp, p.text, CircleShape)
                                            .clickable { vm.updatePrefs(state.prefs.copy(accent = hex)) }
                                    )
                                }
                            }

                            var workStart by remember(state.prefs.workStart) { mutableStateOf(state.prefs.workStart) }
                            var workEnd by remember(state.prefs.workEnd) { mutableStateOf(state.prefs.workEnd) }
                            var defaultRate by remember(state.prefs.defaultRate) { mutableStateOf(state.prefs.defaultRate.toInt().toString()) }

                            SimpleDropdown(
                                "Первый день недели",
                                if (state.prefs.weekStart == 1) "Понедельник" else "Воскресенье",
                                listOf("1" to "Понедельник", "0" to "Воскресенье")
                            ) { vm.updatePrefs(state.prefs.copy(weekStart = it.toIntOrNull() ?: 1)) }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(value = workStart, onValueChange = { workStart = it }, label = { Text("Начало дня") }, modifier = Modifier.weight(1f), singleLine = true)
                                OutlinedTextField(value = workEnd, onValueChange = { workEnd = it }, label = { Text("Конец дня") }, modifier = Modifier.weight(1f), singleLine = true)
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(Modifier.weight(1f)) {
                                    SimpleDropdown(
                                        "Валюта",
                                        state.prefs.currency,
                                        listOf("₽" to "₽ (RUB)", "$" to "$ (USD)", "€" to "€ (EUR)", "£" to "£ (GBP)", "₸" to "₸ (KZT)")
                                    ) { vm.updatePrefs(state.prefs.copy(currency = it)) }
                                }
                                OutlinedTextField(
                                    value = defaultRate,
                                    onValueChange = { defaultRate = it.filter(Char::isDigit) },
                                    label = { Text("Ставка/ч") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            SimpleDropdown(
                                "Второй часовой пояс (вид «День»)",
                                state.prefs.secondTz.ifEmpty { "Отключён" },
                                listOf(
                                    "" to "Отключён", "UTC" to "UTC", "Europe/Moscow" to "Москва (UTC+3)",
                                    "Europe/London" to "Лондон", "Europe/Berlin" to "Берлин",
                                    "America/New_York" to "Нью-Йорк", "Asia/Tokyo" to "Токио", "Asia/Almaty" to "Алматы"
                                )
                            ) { vm.updatePrefs(state.prefs.copy(secondTz = it)) }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = state.prefs.showKpi, onCheckedChange = { vm.updatePrefs(state.prefs.copy(showKpi = it)) })
                                Text("Показывать KPI-панель", color = p.text, fontSize = 13.sp)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = state.prefs.notifSound, onCheckedChange = { vm.updatePrefs(state.prefs.copy(notifSound = it)) })
                                Text("Звуковой сигнал напоминаний", color = p.text, fontSize = 13.sp)
                            }

                            // Notifications card
                            Column(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(p.surface2).border(1.dp, p.border, RoundedCornerShape(10.dp)).padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val exactOk = ReminderScheduler.canScheduleExact(ctx)
                                Text("Уведомления (AlarmManager)", color = p.text, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(
                                    if (exactOk) "Точные будильники разрешены — напоминания сработают даже при закрытом приложении и в режиме сна."
                                    else "Точные будильники ограничены системой — включите разрешение для мгновенной доставки.",
                                    color = if (exactOk) p.ok else p.warn,
                                    fontSize = 12.sp
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Button(onClick = onRequestNotifPermission, modifier = Modifier.height(34.dp), contentPadding = PaddingValues(horizontal = 10.dp)) {
                                        Text("Разрешить", fontSize = 11.5.sp)
                                    }
                                    OutlinedButton(onClick = { vm.sendTestNotification() }, modifier = Modifier.height(34.dp), contentPadding = PaddingValues(horizontal = 10.dp)) {
                                        Text("Тест", fontSize = 11.5.sp)
                                    }
                                    if (!exactOk && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                                        OutlinedButton(
                                            onClick = {
                                                ctx.startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                                                    data = Uri.parse("package:${ctx.packageName}")
                                                })
                                            },
                                            modifier = Modifier.height(34.dp),
                                            contentPadding = PaddingValues(horizontal = 10.dp)
                                        ) { Text("Точные", fontSize = 11.5.sp) }
                                    }
                                }
                            }

                            // Widget card
                            Column(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(p.surface2).border(1.dp, p.border, RoundedCornerShape(10.dp)).padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text("Виджет на рабочий стол", color = p.text, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(checked = state.prefs.widgetEnabled, onCheckedChange = { vm.updatePrefs(state.prefs.copy(widgetEnabled = it)) })
                                    Text("Передавать события в виджет (без скрытых)", fontSize = 12.5.sp, color = p.text)
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(checked = state.prefs.widgetMaskPrivate, onCheckedChange = { vm.updatePrefs(state.prefs.copy(widgetMaskPrivate = it)) })
                                    Text("Маскировать «Личные» события в виджете", fontSize = 12.5.sp, color = p.text)
                                }
                                Text("Добавьте виджет «Busya Calendar» через долгое нажатие на рабочий стол Android.", color = p.text3, fontSize = 11.sp)
                            }

                            Button(
                                onClick = {
                                    vm.updatePrefs(state.prefs.copy(
                                        workStart = workStart,
                                        workEnd = workEnd,
                                        defaultRate = defaultRate.toDoubleOrNull() ?: 2500.0
                                    ))
                                    vm.showToast("Параметры сохранены")
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Сохранить параметры", fontWeight = FontWeight.Bold) }
                        }

                        1 -> {
                            var newMasterPw by remember { mutableStateOf("") }
                            var autoLockMin by remember(state.prefs.autoLockMin) { mutableIntStateOf(state.prefs.autoLockMin) }
                            var hiddenPw by remember { mutableStateOf("") }
                            val cals = RecurrenceEngine.activeCalendars(state.vault, state.hiddenUnlocked)
                            var guestCalId by remember { mutableStateOf(cals.firstOrNull()?.id ?: "") }
                            var guestPw by remember { mutableStateOf("") }

                            Text("Криптоядро: ${CryptoEngine.label()}", color = p.ok, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            OutlinedTextField(
                                value = newMasterPw,
                                onValueChange = { newMasterPw = it },
                                label = { Text("Новый мастер-пароль (E2EE)") },
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            SimpleDropdown(
                                "Автоблокировка",
                                if (autoLockMin == 0) "Отключена" else "$autoLockMin мин",
                                listOf("0" to "Отключена", "5" to "5 мин", "15" to "15 мин", "30" to "30 мин", "60" to "60 мин")
                            ) { autoLockMin = it.toIntOrNull() ?: 15 }
                            Button(
                                onClick = { vm.changeMasterPassword(newMasterPw, autoLockMin); newMasterPw = "" },
                                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Установить / Сменить мастер-пароль", fontWeight = FontWeight.Bold) }

                            HorizontalDivider(color = p.border)
                            Text("Скрытый контур («двойное дно»)", color = p.text, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                OutlinedTextField(
                                    value = hiddenPw,
                                    onValueChange = { hiddenPw = it },
                                    label = { Text("Второй пароль") },
                                    visualTransformation = PasswordVisualTransformation(),
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                                Button(onClick = { vm.setHiddenPassword(hiddenPw); hiddenPw = "" }) { Text("Сохр.") }
                            }

                            HorizontalDivider(color = p.border)
                            Text("Гостевой пакет «Только чтение» (.bcal-ro)", color = p.text, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            SimpleDropdown("Календарь", cals.firstOrNull { it.id == guestCalId }?.name ?: "", cals.map { it.id to it.name }) { guestCalId = it }
                            OutlinedTextField(
                                value = guestPw,
                                onValueChange = { guestPw = it },
                                label = { Text("Гостевой пароль (мин. 4 симв.)") },
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedButton(
                                onClick = {
                                    if (guestPw.length < 4) vm.showToast("Минимум 4 символа")
                                    else onExportGuestRo(guestCalId, guestPw)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Выгрузить .bcal-ro") }
                        }

                        2 -> {
                            var provider by remember(state.cloud.provider) { mutableStateOf(state.cloud.provider) }
                            var interval by remember(state.cloud.autoIntervalSec) { mutableIntStateOf(state.cloud.autoIntervalSec) }
                            var ghRepo by remember(state.cloud.ghRepo) { mutableStateOf(state.cloud.ghRepo) }
                            var ghBranch by remember(state.cloud.ghBranch) { mutableStateOf(state.cloud.ghBranch) }
                            var ghPath by remember(state.cloud.ghPath) { mutableStateOf(state.cloud.ghPath) }
                            var ghToken by remember(state.cloud.ghToken) { mutableStateOf(state.cloud.ghToken) }
                            var davUrl by remember(state.cloud.davUrl) { mutableStateOf(state.cloud.davUrl) }
                            var davUser by remember(state.cloud.davUser) { mutableStateOf(state.cloud.davUser) }
                            var davPass by remember(state.cloud.davPass) { mutableStateOf(state.cloud.davPass) }
                            var connCodeInput by remember { mutableStateOf("") }

                            SimpleDropdown(
                                "Провайдер облачного сейфа",
                                if (provider == "github") "GitHub REST API" else "WebDAV",
                                listOf("github" to "GitHub REST API (рекомендуется)", "webdav" to "WebDAV (Nextcloud / Disroot / Яндекс)")
                            ) { provider = it }

                            SimpleDropdown(
                                "Фоновый опрос",
                                if (interval == 0) "Только вручную" else "Каждые $interval сек",
                                listOf("0" to "Только вручную", "3" to "Каждые 3 сек", "5" to "Каждые 5 сек", "10" to "Каждые 10 сек", "30" to "Каждые 30 сек")
                            ) { interval = it.toIntOrNull() ?: 5 }

                            if (provider == "github") {
                                OutlinedTextField(value = ghRepo, onValueChange = { ghRepo = it }, label = { Text("Репозиторий (user/repo)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = ghBranch, onValueChange = { ghBranch = it }, label = { Text("Ветка") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = ghPath, onValueChange = { ghPath = it }, label = { Text("Файл сейфа") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = ghToken, onValueChange = { ghToken = it }, label = { Text("GitHub PAT токен") }, visualTransformation = PasswordVisualTransformation(), singleLine = true, modifier = Modifier.fillMaxWidth())
                            } else {
                                OutlinedTextField(value = davUrl, onValueChange = { davUrl = it }, label = { Text("URL файла WebDAV") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = davUser, onValueChange = { davUser = it }, label = { Text("Логин") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = davPass, onValueChange = { davPass = it }, label = { Text("Пароль") }, visualTransformation = PasswordVisualTransformation(), singleLine = true, modifier = Modifier.fillMaxWidth())
                            }

                            fun currentCloud() = state.cloud.copy(
                                provider = provider, autoIntervalSec = interval,
                                ghRepo = ghRepo, ghBranch = ghBranch, ghPath = ghPath, ghToken = ghToken,
                                davUrl = davUrl, davUser = davUser, davPass = davPass
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { vm.saveCloud(currentCloud()); vm.showToast("Настройки облака сохранены") },
                                    colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
                                    modifier = Modifier.weight(1f)
                                ) { Text("Сохранить", fontWeight = FontWeight.Bold) }
                                OutlinedButton(
                                    onClick = { vm.saveCloud(currentCloud()); vm.syncNow(silent = false) },
                                    modifier = Modifier.weight(1f)
                                ) { Text("Синхронизировать") }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = {
                                    clipboard.setText(AnnotatedString(CloudSyncManager.exportConnectionCode(currentCloud())))
                                    vm.showToast("Код подключения скопирован!")
                                }, modifier = Modifier.weight(1f)) { Text("Коп. код", fontSize = 12.sp) }
                                OutlinedButton(onClick = { vm.runDiagnostics() }, modifier = Modifier.weight(1f)) {
                                    Text("Диагностика", fontSize = 12.sp)
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                OutlinedTextField(
                                    value = connCodeInput,
                                    onValueChange = { connCodeInput = it },
                                    label = { Text("Вставить код подключения") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                                Button(onClick = {
                                    try {
                                        val cfg = CloudSyncManager.importConnectionCode(connCodeInput)
                                        vm.saveCloud(cfg)
                                        connCodeInput = ""
                                        vm.showToast("Код подключения применён!")
                                    } catch (_: Exception) { vm.showToast("Некорректный код") }
                                }) { Text("Ок") }
                            }

                            if (state.diagLog.isNotEmpty()) {
                                Text(
                                    state.diagLog,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 11.sp,
                                    color = p.text2,
                                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(p.bg).border(1.dp, p.border, RoundedCornerShape(8.dp)).padding(10.dp)
                                )
                            }
                        }

                        3 -> {
                            Button(onClick = onExportIcs, modifier = Modifier.fillMaxWidth()) { Text("Экспорт календаря (.ics)") }
                            OutlinedButton(onClick = onImportIcs, modifier = Modifier.fillMaxWidth()) { Text("Импорт (.ics)") }
                            HorizontalDivider(color = p.border)
                            Button(onClick = onExportBcal, modifier = Modifier.fillMaxWidth()) { Text("Зашифрованный бэкап (.bcal)") }
                            OutlinedButton(onClick = onImportBcal, modifier = Modifier.fillMaxWidth()) { Text("Восстановить (.bcal)") }
                            HorizontalDivider(color = p.border)
                            Button(onClick = onExportJson, modifier = Modifier.fillMaxWidth()) { Text("Открытый JSON (.json)") }
                            OutlinedButton(onClick = onImportJson, modifier = Modifier.fillMaxWidth()) { Text("Импорт JSON (.json)") }
                            HorizontalDivider(color = p.border)
                            OutlinedButton(onClick = onImportGuestRo, modifier = Modifier.fillMaxWidth()) { Text("Открыть гостевой пакет (.bcal-ro)") }
                        }
                    }
                }

                HorizontalDivider(color = p.border)
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Закрыть") }
                }
            }
        }
    }
}
