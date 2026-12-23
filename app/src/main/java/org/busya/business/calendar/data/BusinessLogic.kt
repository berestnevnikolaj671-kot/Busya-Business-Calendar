package org.busya.business.calendar.data

import org.busya.business.calendar.model.*
import java.text.NumberFormat
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToLong

data class BillingRow(
    val date: String,
    val title: String,
    val clientName: String,
    val hours: Double,
    val rate: Double,
    val sum: Double
)

object BusinessLogic {
    fun formatMoney(amount: Double, currency: String): String {
        val nf = NumberFormat.getNumberInstance(DateUtils.RU_LOCALE).apply {
            maximumFractionDigits = 2
            minimumFractionDigits = 0
        }
        val rounded = (amount * 100.0).roundToLong() / 100.0
        return "${nf.format(rounded)} $currency"
    }

    fun resolveHourlyRate(ev: CalendarEvent, cli: ClientItem?, defaultRate: Double): Double {
        if (ev.hourlyRateExplicit && ev.hourlyRate != null) return ev.hourlyRate.coerceAtLeast(0.0)
        if (ev.hourlyRate != null && ev.hourlyRate > 0.0) return ev.hourlyRate
        if (cli != null) return cli.rate.coerceAtLeast(0.0)
        return defaultRate.coerceAtLeast(0.0)
    }

    fun getBillingRows(
        vault: Vault,
        prefs: AppPrefs,
        period: String, // month | prevMonth | year | all
        clientIdFilter: String
    ): List<BillingRow> {
        val now = LocalDate.now()
        val (startMs, endMs, capMs) = when (period) {
            "month" -> Triple(
                DateUtils.startOfDayMs(now.withDayOfMonth(1)),
                DateUtils.endOfDayMs(now.withDayOfMonth(now.lengthOfMonth())),
                null
            )
            "prevMonth" -> {
                val pm = now.minusMonths(1)
                Triple(
                    DateUtils.startOfDayMs(pm.withDayOfMonth(1)),
                    DateUtils.endOfDayMs(pm.withDayOfMonth(pm.lengthOfMonth())),
                    null
                )
            }
            "year" -> Triple(
                DateUtils.startOfDayMs(LocalDate.of(now.year, 1, 1)),
                DateUtils.endOfDayMs(LocalDate.of(now.year, 12, 31)),
                null
            )
            else -> Triple(
                DateUtils.startOfDayMs(LocalDate.of(2000, 1, 1)),
                DateUtils.endOfDayMs(LocalDate.of(2100, 12, 31)),
                DateUtils.endOfDayMs(now.withDayOfMonth(now.lengthOfMonth()))
            )
        }
        val cliById = vault.clients.filter { !it.deleted }.associateBy { it.id }
        return RecurrenceEngine.expandEvents(
            vault = vault,
            rangeStartMs = startMs,
            rangeEndMs = endMs,
            hiddenUnlocked = true,
            ignoreVisibility = true,
            ignoreSearch = true,
            capUnboundedToMs = capMs
        ).filter { it.event.billable && (clientIdFilter.isEmpty() || it.event.clientId == clientIdFilter) }
            .map { o ->
                val cli = cliById[o.event.clientId]
                val hrs = DateUtils.clippedHoursInRange(o.startMs, o.endMs, o.event.allDay, startMs, endMs)
                val rate = resolveHourlyRate(o.event, cli, prefs.defaultRate)
                val rHrs = (hrs * 100.0).roundToLong() / 100.0
                val rSum = (hrs * rate * 100.0).roundToLong() / 100.0
                BillingRow(
                    date = o.occDate,
                    title = o.event.title,
                    clientName = cli?.name ?: "Без клиента",
                    hours = rHrs,
                    rate = rate,
                    sum = rSum
                )
            }
    }

    fun buildBillingCsv(rows: List<BillingRow>, currency: String): String {
        fun q(v: String) = "\"${v.replace("\"", "\"\"")}\""
        val lines = mutableListOf(
            listOf("Дата", "Работа", "Клиент", "Часы", "Ставка ($currency)", "Сумма ($currency)").joinToString(";") { q(it) }
        )
        rows.forEach { r ->
            lines.add(
                listOf(
                    r.date, r.title, r.clientName,
                    String.format(Locale.US, "%.2f", r.hours).replace('.', ','),
                    r.rate.toString(),
                    String.format(Locale.US, "%.2f", r.sum).replace('.', ',')
                ).joinToString(";") { q(it) }
            )
        }
        return "\uFEFF" + lines.joinToString("\r\n")
    }

    private fun escHtml(s: String): String = s
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")

    fun buildInvoiceHtml(
        rows: List<BillingRow>,
        issuer: String,
        customerLabel: String,
        periodLabel: String,
        currency: String
    ): String {
        val totalHrs = rows.sumOf { it.hours }
        val totalSum = rows.sumOf { it.sum }
        val today = LocalDate.now()
        val docNum = "BC-${today.format(DateTimeFormatter.ofPattern("yyyyMMdd"))}"
        val tr = if (rows.isEmpty()) {
            "<tr><td colspan='7'>Нет оплачиваемых записей за выбранный период.</td></tr>"
        } else {
            rows.mapIndexed { idx, r ->
                "<tr><td>${idx + 1}</td><td>${escHtml(r.date)}</td><td>${escHtml(r.title)}</td><td>${escHtml(r.clientName)}</td>" +
                    "<td>${String.format(Locale.US, "%.2f", r.hours)}</td><td>${escHtml(formatMoney(r.rate, currency))}</td>" +
                    "<td><strong>${escHtml(formatMoney(r.sum, currency))}</strong></td></tr>"
            }.joinToString("")
        }
        return """
            <!DOCTYPE html><html lang="ru"><head><meta charset="UTF-8"><title>Акт / Счёт $docNum</title>
            <style>body{font-family:system-ui,-apple-system,Segoe UI,Roboto,sans-serif;max-width:860px;margin:24px auto;padding:16px;color:#141926}
            table{width:100%;border-collapse:collapse;margin:14px 0}th,td{border:1px solid #cbd5e1;padding:7px 9px;text-align:left}th{background:#f1f5f9}
            @media print{.no-print{display:none}}</style></head><body>
            <div class="no-print" style="margin-bottom:14px"><button onclick="window.print()" style="padding:8px 14px;cursor:pointer">Печать / PDF</button></div>
            <div style="display:flex;justify-content:space-between;flex-wrap:wrap;gap:10px;border-bottom:2px solid #141926;padding-bottom:10px">
              <div><h2 style="margin:0;font-size:18px">АКТ / СЧЁТ № ${escHtml(docNum)}</h2>
              <div style="color:#4b556b;font-size:12px">Дата: ${today.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))} • Период: ${escHtml(periodLabel)}</div></div>
              <div style="text-align:right;font-size:12px"><div><strong>Исполнитель:</strong> ${escHtml(issuer)}</div>
              <div><strong>Заказчик:</strong> ${escHtml(customerLabel)}</div></div>
            </div>
            <table><thead><tr><th>№</th><th>Дата</th><th>Работа</th><th>Клиент</th><th>Часы</th><th>Ставка</th><th>Сумма</th></tr></thead>
            <tbody>$tr</tbody></table>
            <div style="display:flex;justify-content:flex-end;gap:20px;font-size:14px;padding-top:6px">
              <div>Всего часов: <strong>${String.format(Locale.US, "%.2f", totalHrs)} ч</strong></div>
              <div>Итого к оплате: <strong>${escHtml(formatMoney(totalSum, currency))}</strong></div>
            </div></body></html>
        """.trimIndent()
    }

    fun calcFreeBusy(
        vault: Vault,
        prefs: AppPrefs,
        durationMin: Int,
        daysCount: Int,
        globalBufferMin: Int
    ): String {
        val zone = ZoneId.systemDefault()
        val ws = DateUtils.parseTime(prefs.workStart)
        val we = DateUtils.parseTime(prefs.workEnd)
        val globalBufMs = globalBufferMin * 60_000L
        val maxEvBufMs = (vault.events.filter { !it.deleted }.maxOfOrNull { it.bufferMin } ?: 0) * 60_000L
        val padWindowMs = maxOf(globalBufMs, maxEvBufMs)
        val nowMs = System.currentTimeMillis()
        val lines = mutableListOf("Свободные окна ($durationMin мин, ${zone.id}) — Busya Calendar:")
        val today = LocalDate.now()

        for (i in 0 until daysCount) {
            val d = today.plusDays(i.toLong())
            val dayS = LocalDateTime.of(d, ws).atZone(zone).toInstant().toEpochMilli()
            val dayE = LocalDateTime.of(d, we).atZone(zone).toInstant().toEpochMilli()
            if (dayE <= dayS) continue

            val rawBusy = RecurrenceEngine.expandEvents(
                vault, dayS - padWindowMs, dayE + padWindowMs,
                hiddenUnlocked = true, ignoreVisibility = true, ignoreSearch = true
            ).filter { it.event.status != "free" }
                .map { o ->
                    val pad = maxOf(globalBufMs, o.event.bufferMin * 60_000L)
                    maxOf(dayS, o.startMs - pad) to minOf(dayE, o.endMs + pad)
                }
                .filter { (s, e) -> e > s }
                .sortedBy { it.first }

            val merged = mutableListOf<Pair<Long, Long>>()
            for (intv in rawBusy) {
                if (merged.isEmpty() || intv.first > merged.last().second) merged.add(intv)
                else merged[merged.lastIndex] = merged.last().first to maxOf(merged.last().second, intv.second)
            }

            var ptr = maxOf(dayS, nowMs)
            val slots = mutableListOf<String>()
            for ((bs, be) in merged) {
                if (bs - ptr >= durationMin * 60_000L) {
                    slots.add("${DateUtils.formatTime(ptr)}–${DateUtils.formatTime(bs)}")
                }
                ptr = maxOf(ptr, be)
            }
            if (dayE - ptr >= durationMin * 60_000L) {
                slots.add("${DateUtils.formatTime(ptr)}–${DateUtils.formatTime(dayE)}")
            }
            if (slots.isNotEmpty()) {
                lines.add("• ${DateUtils.dayShortLabel(d)}: ${slots.joinToString(", ")}")
            }
        }
        return if (lines.size > 1) lines.joinToString("\n") else "Свободных окон в рабочие часы не найдено."
    }

    fun checkConflicts(
        vault: Vault,
        editingId: String,
        origOccDate: String,
        startDate: String,
        endDate: String,
        startTime: String,
        endTime: String,
        allDay: Boolean,
        resourceId: String,
        bufferMin: Int,
        status: String
    ): List<String> {
        val bufMs = bufferMin * 60_000L
        val sMs = DateUtils.parseLocalDateTimeMs(startDate, if (allDay) "00:00" else startTime)
        val eMs = DateUtils.parseLocalDateTimeMs(endDate.ifEmpty { startDate }, if (allDay) "23:59" else endTime)
        val sBuf = sMs - bufMs
        val eBuf = eMs + bufMs
        val curEv = if (editingId.isNotEmpty()) vault.events.firstOrNull { it.id == editingId } else null
        val isEditingSeriesBase = curEv != null && curEv.repeat.freq != "none" && startDate == curEv.start.take(10)

        val occs = RecurrenceEngine.expandEvents(
            vault, sBuf - 86_400_000L, eBuf + 86_400_000L,
            hiddenUnlocked = true, ignoreVisibility = true, ignoreSearch = true
        ).filter { o ->
            if (o.event.id != editingId) true
            else if (isEditingSeriesBase) false
            else o.occDate != origOccDate && o.occDate != startDate
        }

        val warnings = mutableListOf<String>()
        if (resourceId.isNotEmpty()) {
            val conflict = occs.firstOrNull { it.event.resourceId == resourceId && it.startMs < eBuf && it.endMs > sBuf }
            if (conflict != null) warnings.add("Ресурс занят событием «${conflict.event.title}» (${conflict.occDate}).")
        }
        if (!allDay && status != "free") {
            val overlap = occs.firstOrNull {
                if (it.event.allDay || it.event.status == "free") false
                else {
                    val evBuf = it.event.bufferMin * 60_000L
                    (it.startMs - evBuf) < eBuf && (it.endMs + evBuf) > sBuf
                }
            }
            if (overlap != null) {
                warnings.add("Накладка по времени с «${overlap.event.title}» (${DateUtils.formatTime(overlap.startMs)}–${DateUtils.formatTime(overlap.endMs)}).")
            }
        }
        return warnings
    }
}
