package org.busya.business.calendar.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.busya.business.calendar.crypto.CryptoEngine
import org.busya.business.calendar.ui.theme.LocalBusyaPalette

@Composable
fun LockScreen(
    mode: LockMode,
    busy: Boolean,
    error: String,
    onSetup: (String, String) -> Unit,
    onUnlock: (String) -> Unit,
    onSkip: () -> Unit,
    onReset: () -> Unit
) {
    val p = LocalBusyaPalette.current
    var pw by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var showPw by remember { mutableStateOf(false) }
    var showResetDlg by remember { mutableStateOf(false) }

    val (strength, strengthLabel) = remember(pw) { CryptoEngine.passwordStrength(pw) }
    val strengthColor = when {
        strength < 0.4f -> p.danger
        strength < 0.75f -> p.warn
        else -> p.ok
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(p.bg)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 430.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(p.surface)
                .border(1.dp, p.borderStrong, RoundedCornerShape(18.dp))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(p.accent),
                    contentAlignment = Alignment.Center
                ) {
                    Text("B", color = p.accentInk, fontSize = 22.sp, fontWeight = FontWeight.Black)
                }
                Column {
                    Text("Busya Calendar", color = p.text, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                    Text(
                        if (mode == LockMode.SETUP) "Первичная настройка E2EE" else "Сейф зашифрован и заблокирован",
                        color = p.text3,
                        fontSize = 12.sp
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(p.surface2)
                    .border(1.dp, p.border, RoundedCornerShape(10.dp))
                    .padding(12.dp)
            ) {
                Text(
                    if (mode == LockMode.SETUP) {
                        "Создайте мастер-пароль для защиты сейфа (AES-256-GCM). Для синхронизации с веб-версией вводите один и тот же пароль."
                    } else {
                        "Введите мастер-пароль для расшифровки базы AES-256-GCM прямо на устройстве."
                    },
                    color = p.text2,
                    fontSize = 12.5.sp,
                    lineHeight = 18.sp
                )
            }

            OutlinedTextField(
                value = pw,
                onValueChange = { pw = it },
                label = { Text(if (mode == LockMode.SETUP) "Придумайте мастер-пароль" else "Мастер-пароль") },
                singleLine = true,
                visualTransformation = if (showPw) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { showPw = !showPw }) {
                        Icon(
                            if (showPw) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = "Показать пароль",
                            tint = p.text3
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            if (mode == LockMode.SETUP) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    LinearProgressIndicator(
                        progress = { strength },
                        color = strengthColor,
                        trackColor = p.surface3,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(99.dp))
                    )
                    Text(strengthLabel, color = p.text3, fontSize = 11.sp)
                }

                OutlinedTextField(
                    value = confirm,
                    onValueChange = { confirm = it },
                    label = { Text("Подтвердите мастер-пароль") },
                    singleLine = true,
                    visualTransformation = if (showPw) VisualTransformation.None else PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (error.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(p.danger.copy(alpha = 0.16f))
                        .border(1.dp, p.danger.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                        .padding(10.dp)
                ) {
                    Text(error, color = p.text, fontSize = 12.5.sp)
                }
            }

            Button(
                onClick = { if (mode == LockMode.SETUP) onSetup(pw, confirm) else onUnlock(pw) },
                enabled = !busy,
                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
            ) {
                if (busy) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), color = p.accentInk, strokeWidth = 2.dp)
                    Spacer(Modifier.width(8.dp))
                    Text("Обработка...", fontWeight = FontWeight.Bold)
                } else {
                    Text(
                        if (mode == LockMode.SETUP) "Создать сейф и войти" else "Расшифровать и войти",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            HorizontalDivider(color = p.border)

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                if (mode == LockMode.SETUP) {
                    TextButton(onClick = onSkip) {
                        Text("Войти без пароля", color = p.text2, fontSize = 12.sp)
                    }
                } else {
                    Spacer(Modifier.width(1.dp))
                }
                TextButton(onClick = { showResetDlg = true }) {
                    Text("Сбросить локальный сейф", color = p.text3, fontSize = 12.sp)
                }
            }

            Text(
                "Zero-Knowledge E2EE • Offline-First • ${CryptoEngine.label()}",
                color = p.text3,
                fontSize = 10.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }

    if (showResetDlg) {
        AlertDialog(
            onDismissRequest = { showResetDlg = false },
            title = { Text("Сбросить локальный сейф") },
            text = { Text("Все локальные данные, токены облака и настройки на этом устройстве будут удалены.") },
            confirmButton = {
                TextButton(onClick = { showResetDlg = false; onReset() }) {
                    Text("Сбросить", color = p.danger)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDlg = false }) { Text("Отмена") }
            }
        )
    }
}
