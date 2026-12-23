package org.busya.business.calendar.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.busya.business.calendar.data.ParsedQuickEvent
import org.busya.business.calendar.data.QuickAddParser
import org.busya.business.calendar.data.RecurrenceEngine
import org.busya.business.calendar.ui.theme.LocalBusyaPalette

@Composable
fun QuickAddDialog(
    state: MainUiState,
    onDismiss: () -> Unit,
    onAdd: (String) -> Unit,
    onOpenFull: (ParsedQuickEvent) -> Unit
) {
    val p = LocalBusyaPalette.current
    var text by remember { mutableStateOf("") }
    val cals = remember(state.vault, state.hiddenUnlocked) { RecurrenceEngine.activeCalendars(state.vault, state.hiddenUnlocked) }
    val defCal = remember(state.vault, state.hiddenUnlocked) { RecurrenceEngine.defaultCalendar(state.vault, state.hiddenUnlocked) }
    val parsed = remember(text, cals) {
        if (text.isNotBlank()) QuickAddParser.parse(text, cals, defCal.id) else null
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = p.surface,
        title = { Text("Быстрый ввод события", fontWeight = FontWeight.ExtraBold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    placeholder = { Text("Созвон завтра в 15:30 на 1.5ч #работа") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(p.surface2)
                        .border(1.dp, p.borderStrong, RoundedCornerShape(10.dp))
                        .padding(10.dp)
                ) {
                    if (parsed == null) {
                        Text(
                            "Начните вводить фразу — дата, время, длительность и календарь определятся автоматически.",
                            color = p.text2,
                            fontSize = 12.sp
                        )
                    } else {
                        val calName = cals.firstOrNull { it.id == parsed.calendarId }?.name ?: defCal.name
                        val timeStr = if (parsed.allDay) "Весь день" else "${parsed.startTime}–${parsed.endTime} (${parsed.durMin} мин)"
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(parsed.title, color = p.accent, fontWeight = FontWeight.Bold, fontSize = 13.5.sp)
                            Text("${parsed.dateStr} • $timeStr", color = p.text, fontSize = 12.sp)
                            Text("Календарь: $calName ${parsed.tags.joinToString(" ")}", color = p.text2, fontSize = 11.5.sp)
                        }
                    }
                }
                Text(
                    "Подсказки: сегодня, завтра, послезавтра, пн..вс, 25.12, в 14:30, на 45м, на 2ч, #работа",
                    color = p.text3,
                    fontSize = 11.sp
                )
            }
        },
        dismissButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                TextButton(onClick = onDismiss) { Text("Отмена") }
                TextButton(onClick = {
                    val pEv = parsed ?: QuickAddParser.parse("Новое событие", cals, defCal.id)
                    onOpenFull(pEv)
                }) { Text("Полная форма") }
            }
        },
        confirmButton = {
            Button(
                onClick = { if (text.isNotBlank()) onAdd(text) },
                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.accentInk)
            ) {
                Text("Добавить", fontWeight = FontWeight.Bold)
            }
        }
    )
}
