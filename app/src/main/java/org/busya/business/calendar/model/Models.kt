package org.busya.business.calendar.model

import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

fun newUid(prefix: String = "id"): String =
    "${prefix}_${System.currentTimeMillis().toString(36)}_${UUID.randomUUID().toString().take(6)}"

data class RepeatRule(
    val freq: String = "none", // none | daily | weekdays | weekly | monthly | yearly
    val weekdays: List<Int> = emptyList(), // 0=Sun..6=Sat (JS-compatible)
    val count: Int = 0,
    val until: String = ""
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("freq", freq)
        put("weekdays", JSONArray(weekdays))
        put("count", count)
        put("until", until)
    }

    companion object {
        fun fromJson(obj: JSONObject?): RepeatRule {
            if (obj == null) return RepeatRule()
            val wds = mutableListOf<Int>()
            val arr = obj.optJSONArray("weekdays")
            if (arr != null) {
                for (i in 0 until arr.length()) wds.add(arr.optInt(i))
            }
            return RepeatRule(
                freq = obj.optString("freq", "none"),
                weekdays = wds,
                count = obj.optInt("count", 0),
                until = obj.optString("until", "")
            )
        }
    }
}

data class Attendee(
    val email: String,
    val status: String = "pending" // pending | accepted | tentative | declined
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("email", email)
        put("status", status)
    }

    companion object {
        fun fromJson(obj: JSONObject): Attendee = Attendee(
            email = obj.optString("email", "").trim(),
            status = obj.optString("status", "pending")
        )
    }
}

data class CalendarItem(
    val id: String,
    val name: String,
    val color: String = "#d4af37",
    val visible: Boolean = true,
    val hidden: Boolean = false,
    val deleted: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("name", name)
        put("color", color)
        put("visible", visible)
        put("hidden", hidden)
        if (deleted) put("deleted", true)
        put("updatedAt", updatedAt)
    }

    companion object {
        fun fromJson(obj: JSONObject): CalendarItem = CalendarItem(
            id = obj.optString("id", newUid("cal")),
            name = obj.optString("name", "Календарь"),
            color = obj.optString("color", "#d4af37"),
            visible = obj.optBoolean("visible", true),
            hidden = obj.optBoolean("hidden", false),
            deleted = obj.optBoolean("deleted", false),
            updatedAt = obj.optLong("updatedAt", 1L)
        )
    }
}

data class CalendarEvent(
    val id: String,
    val icsUid: String = "",
    val recurrenceId: String = "",
    val calendarId: String,
    val title: String,
    val start: String, // yyyy-MM-ddTHH:mm
    val end: String,
    val allDay: Boolean = false,
    val status: String = "busy", // busy | free | tentative | ooo
    val privacy: String = "public", // public | private
    val repeat: RepeatRule = RepeatRule(),
    val exdates: List<String> = emptyList(),
    val location: String = "",
    val resourceId: String = "",
    val clientId: String = "",
    val bufferMin: Int = 0,
    val billable: Boolean = false,
    val hourlyRate: Double? = null,
    val hourlyRateExplicit: Boolean = false,
    val reminder: Int = 15, // -1 = none
    val tags: List<String> = emptyList(),
    val attendees: String = "",
    val attendeesList: List<Attendee> = emptyList(),
    val notes: String = "",
    val deleted: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun effectiveAttendees(): List<Attendee> {
        if (attendeesList.isNotEmpty()) return attendeesList.filter { it.email.isNotBlank() }
        if (attendees.isBlank()) return emptyList()
        return attendees.split(Regex("[,\\s;]+"))
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { Attendee(it, "pending") }
    }

    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("icsUid", icsUid)
        if (recurrenceId.isNotEmpty()) put("recurrenceId", recurrenceId)
        put("calendarId", calendarId)
        put("title", title)
        put("start", start)
        put("end", end)
        put("allDay", allDay)
        put("status", status)
        put("privacy", privacy)
        put("repeat", repeat.toJson())
        put("exdates", JSONArray(exdates))
        put("location", location)
        put("resourceId", resourceId)
        put("clientId", clientId)
        put("bufferMin", bufferMin)
        put("billable", billable)
        if (hourlyRate != null) put("hourlyRate", hourlyRate) else put("hourlyRate", JSONObject.NULL)
        put("hourlyRateExplicit", hourlyRateExplicit)
        put("reminder", reminder)
        put("tags", JSONArray(tags))
        put("attendees", attendees)
        put("attendeesList", JSONArray().apply { attendeesList.forEach { put(it.toJson()) } })
        put("notes", notes)
        if (deleted) put("deleted", true)
        put("updatedAt", updatedAt)
    }

    companion object {
        fun fromJson(obj: JSONObject): CalendarEvent {
            val ex = mutableListOf<String>()
            obj.optJSONArray("exdates")?.let { arr -> for (i in 0 until arr.length()) ex.add(arr.optString(i)) }
            val tg = mutableListOf<String>()
            obj.optJSONArray("tags")?.let { arr -> for (i in 0 until arr.length()) tg.add(arr.optString(i)) }
            val att = mutableListOf<Attendee>()
            obj.optJSONArray("attendeesList")?.let { arr ->
                for (i in 0 until arr.length()) arr.optJSONObject(i)?.let { att.add(Attendee.fromJson(it)) }
            }
            val rate: Double? = if (obj.isNull("hourlyRate")) null else obj.optDouble("hourlyRate").takeIf { !it.isNaN() }
            return CalendarEvent(
                id = obj.optString("id", newUid("ev")),
                icsUid = obj.optString("icsUid", ""),
                recurrenceId = obj.optString("recurrenceId", ""),
                calendarId = obj.optString("calendarId", "cal_personal"),
                title = obj.optString("title", "Событие"),
                start = obj.optString("start", ""),
                end = obj.optString("end", ""),
                allDay = obj.optBoolean("allDay", false),
                status = obj.optString("status", "busy"),
                privacy = obj.optString("privacy", "public"),
                repeat = RepeatRule.fromJson(obj.optJSONObject("repeat")),
                exdates = ex,
                location = obj.optString("location", ""),
                resourceId = obj.optString("resourceId", ""),
                clientId = obj.optString("clientId", ""),
                bufferMin = obj.optInt("bufferMin", 0),
                billable = obj.optBoolean("billable", false),
                hourlyRate = rate,
                hourlyRateExplicit = obj.optBoolean("hourlyRateExplicit", false),
                reminder = if (obj.has("reminder") && !obj.isNull("reminder")) obj.optInt("reminder", 15) else -1,
                tags = tg,
                attendees = obj.optString("attendees", ""),
                attendeesList = att,
                notes = obj.optString("notes", ""),
                deleted = obj.optBoolean("deleted", false),
                updatedAt = obj.optLong("updatedAt", 1L)
            )
        }
    }
}

data class TaskItem(
    val id: String,
    val title: String,
    val priority: String = "med", // high | med | low
    val done: Boolean = false,
    val deleted: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("title", title)
        put("priority", priority)
        put("done", done)
        if (deleted) put("deleted", true)
        put("updatedAt", updatedAt)
    }

    companion object {
        fun fromJson(obj: JSONObject): TaskItem = TaskItem(
            id = obj.optString("id", newUid("task")),
            title = obj.optString("title", ""),
            priority = obj.optString("priority", "med"),
            done = obj.optBoolean("done", false),
            deleted = obj.optBoolean("deleted", false),
            updatedAt = obj.optLong("updatedAt", 1L)
        )
    }
}

data class ResourceItem(
    val id: String,
    val name: String,
    val deleted: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("name", name)
        if (deleted) put("deleted", true)
        put("updatedAt", updatedAt)
    }

    companion object {
        fun fromJson(obj: JSONObject): ResourceItem = ResourceItem(
            id = obj.optString("id", newUid("res")),
            name = obj.optString("name", ""),
            deleted = obj.optBoolean("deleted", false),
            updatedAt = obj.optLong("updatedAt", 1L)
        )
    }
}

data class EventTemplate(
    val id: String,
    val name: String,
    val durationMin: Int = 60,
    val calendarId: String = "cal_work",
    val notes: String = "",
    val deleted: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("name", name)
        put("durationMin", durationMin)
        put("calendarId", calendarId)
        put("notes", notes)
        if (deleted) put("deleted", true)
        put("updatedAt", updatedAt)
    }

    companion object {
        fun fromJson(obj: JSONObject): EventTemplate = EventTemplate(
            id = obj.optString("id", newUid("tpl")),
            name = obj.optString("name", ""),
            durationMin = obj.optInt("durationMin", 60),
            calendarId = obj.optString("calendarId", "cal_work"),
            notes = obj.optString("notes", ""),
            deleted = obj.optBoolean("deleted", false),
            updatedAt = obj.optLong("updatedAt", 1L)
        )
    }
}

data class ClientItem(
    val id: String,
    val name: String,
    val contact: String = "",
    val rate: Double = 0.0,
    val deleted: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("name", name)
        put("contact", contact)
        put("rate", rate)
        if (deleted) put("deleted", true)
        put("updatedAt", updatedAt)
    }

    companion object {
        fun fromJson(obj: JSONObject): ClientItem = ClientItem(
            id = obj.optString("id", newUid("cli")),
            name = obj.optString("name", ""),
            contact = obj.optString("contact", ""),
            rate = obj.optDouble("rate", 0.0).takeIf { !it.isNaN() } ?: 0.0,
            deleted = obj.optBoolean("deleted", false),
            updatedAt = obj.optLong("updatedAt", 1L)
        )
    }
}

data class Vault(
    val version: Int = 2,
    val updatedAt: Long = System.currentTimeMillis(),
    val calendars: List<CalendarItem> = emptyList(),
    val events: List<CalendarEvent> = emptyList(),
    val tasks: List<TaskItem> = emptyList(),
    val resources: List<ResourceItem> = emptyList(),
    val templates: List<EventTemplate> = emptyList(),
    val clients: List<ClientItem> = emptyList()
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("version", version)
        put("updatedAt", updatedAt)
        put("calendars", JSONArray().apply { calendars.forEach { put(it.toJson()) } })
        put("events", JSONArray().apply { events.forEach { put(it.toJson()) } })
        put("tasks", JSONArray().apply { tasks.forEach { put(it.toJson()) } })
        put("resources", JSONArray().apply { resources.forEach { put(it.toJson()) } })
        put("templates", JSONArray().apply { templates.forEach { put(it.toJson()) } })
        put("clients", JSONArray().apply { clients.forEach { put(it.toJson()) } })
    }

    companion object {
        fun fromJson(obj: JSONObject): Vault {
            fun <T> parseList(key: String, parser: (JSONObject) -> T): List<T> {
                val arr = obj.optJSONArray(key) ?: return emptyList()
                val out = mutableListOf<T>()
                for (i in 0 until arr.length()) arr.optJSONObject(i)?.let { out.add(parser(it)) }
                return out
            }
            return Vault(
                version = obj.optInt("version", 2),
                updatedAt = obj.optLong("updatedAt", System.currentTimeMillis()),
                calendars = parseList("calendars", CalendarItem::fromJson),
                events = parseList("events", CalendarEvent::fromJson),
                tasks = parseList("tasks", TaskItem::fromJson),
                resources = parseList("resources", ResourceItem::fromJson),
                templates = parseList("templates", EventTemplate::fromJson),
                clients = parseList("clients", ClientItem::fromJson)
            ).normalized()
        }

        fun isValidImport(obj: JSONObject?): Boolean {
            if (obj == null) return false
            val keys = listOf("calendars", "events", "tasks", "resources", "templates", "clients")
            val hasAny = keys.any { obj.optJSONArray(it) != null }
            return hasAny && keys.all { !obj.has(it) || obj.isNull(it) || obj.optJSONArray(it) != null }
        }
    }

    fun normalized(): Vault {
        val cals = if (calendars.any { !it.deleted && !it.hidden }) {
            calendars
        } else {
            calendars + CalendarItem(
                id = "cal_personal",
                name = "Личное",
                color = "#d4af37",
                visible = true,
                hidden = false,
                updatedAt = System.currentTimeMillis()
            )
        }
        return copy(version = 2, calendars = cals)
    }
}

data class AppPrefs(
    val theme: String = "gold", // gold | dark | amoled | light
    val accent: String = "#d4af37",
    val weekStart: Int = 1, // 1=Mon, 0=Sun
    val workStart: String = "09:00",
    val workEnd: String = "18:00",
    val currency: String = "₽",
    val defaultRate: Double = 2500.0,
    val issuerName: String = "Busya Project",
    val secondTz: String = "",
    val showKpi: Boolean = true,
    val notifSound: Boolean = true,
    val skipPasswordSetup: Boolean = false,
    val autoLockMin: Int = 15,
    val hiddenPassHash: String = "",
    val widgetEnabled: Boolean = true,
    val widgetMaskPrivate: Boolean = true
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("theme", theme)
        put("accent", accent)
        put("weekStart", weekStart)
        put("workStart", workStart)
        put("workEnd", workEnd)
        put("currency", currency)
        put("defaultRate", defaultRate)
        put("issuerName", issuerName)
        put("secondTz", secondTz)
        put("showKpi", showKpi)
        put("notifSound", notifSound)
        put("skipPasswordSetup", skipPasswordSetup)
        put("autoLockMin", autoLockMin)
        put("hiddenPassHash", hiddenPassHash)
        put("widgetEnabled", widgetEnabled)
        put("widgetMaskPrivate", widgetMaskPrivate)
    }

    companion object {
        fun fromJson(obj: JSONObject?): AppPrefs {
            if (obj == null) return AppPrefs()
            return AppPrefs(
                theme = obj.optString("theme", "gold"),
                accent = obj.optString("accent", "#d4af37"),
                weekStart = obj.optInt("weekStart", 1),
                workStart = obj.optString("workStart", "09:00"),
                workEnd = obj.optString("workEnd", "18:00"),
                currency = obj.optString("currency", "₽"),
                defaultRate = obj.optDouble("defaultRate", 2500.0).takeIf { !it.isNaN() } ?: 2500.0,
                issuerName = obj.optString("issuerName", "Busya Project"),
                secondTz = obj.optString("secondTz", ""),
                showKpi = obj.optBoolean("showKpi", true),
                notifSound = obj.optBoolean("notifSound", true),
                skipPasswordSetup = obj.optBoolean("skipPasswordSetup", false),
                autoLockMin = obj.optInt("autoLockMin", 15),
                hiddenPassHash = obj.optString("hiddenPassHash", ""),
                widgetEnabled = obj.optBoolean("widgetEnabled", true),
                widgetMaskPrivate = obj.optBoolean("widgetMaskPrivate", true)
            )
        }
    }
}

data class CloudConfig(
    val provider: String = "github", // github | webdav
    val autoIntervalSec: Int = 5,
    val ghRepo: String = "",
    val ghBranch: String = "main",
    val ghPath: String = "busya-vault.bcal",
    val ghToken: String = "",
    val davUrl: String = "",
    val davUser: String = "",
    val davPass: String = "",
    val lastSyncAt: Long = 0L,
    val lastRemoteSha: String = "",
    val lastRemoteEtag: String = "",
    val pendingPush: Boolean = false,
    val forceRekeyPush: Boolean = false
) {
    fun sanitizeRepo(): String = ghRepo.trim()
        .replace(Regex("^https?://(www\\.)?github\\.com/", RegexOption.IGNORE_CASE), "")
        .replace(Regex("\\.git$", RegexOption.IGNORE_CASE), "")
        .trim('/')

    fun isConfigured(): Boolean = if (provider == "github") {
        sanitizeRepo().isNotEmpty() && ghToken.trim().isNotEmpty()
    } else {
        davUrl.trim().isNotEmpty()
    }

    fun toJson(): JSONObject = JSONObject().apply {
        put("provider", provider)
        put("autoIntervalSec", autoIntervalSec)
        put("ghRepo", ghRepo)
        put("ghBranch", ghBranch)
        put("ghPath", ghPath)
        put("ghToken", ghToken)
        put("davUrl", davUrl)
        put("davUser", davUser)
        put("davPass", davPass)
        put("lastSyncAt", lastSyncAt)
        put("lastRemoteSha", lastRemoteSha)
        put("lastRemoteEtag", lastRemoteEtag)
        put("pendingPush", pendingPush)
        put("forceRekeyPush", forceRekeyPush)
    }

    companion object {
        fun fromJson(obj: JSONObject?): CloudConfig {
            if (obj == null) return CloudConfig()
            return CloudConfig(
                provider = obj.optString("provider", "github"),
                autoIntervalSec = obj.optInt("autoIntervalSec", 5),
                ghRepo = obj.optString("ghRepo", ""),
                ghBranch = obj.optString("ghBranch", "main"),
                ghPath = obj.optString("ghPath", "busya-vault.bcal"),
                ghToken = obj.optString("ghToken", ""),
                davUrl = obj.optString("davUrl", ""),
                davUser = obj.optString("davUser", ""),
                davPass = obj.optString("davPass", ""),
                lastSyncAt = obj.optLong("lastSyncAt", 0L),
                lastRemoteSha = obj.optString("lastRemoteSha", ""),
                lastRemoteEtag = obj.optString("lastRemoteEtag", ""),
                pendingPush = obj.optBoolean("pendingPush", false),
                forceRekeyPush = obj.optBoolean("forceRekeyPush", false)
            )
        }
    }
}

data class EventOccurrence(
    val event: CalendarEvent,
    val startMs: Long,
    val endMs: Long,
    val occDate: String // yyyy-MM-dd
)

enum class CalendarViewMode(val label: String) {
    MONTH("Месяц"),
    WEEK("Неделя"),
    DAY("День"),
    AGENDA("Повестка"),
    YEAR("Год")
}

data class TimerState(
    val running: Boolean = false,
    val startedAt: Long = 0L,
    val title: String = "",
    val clientId: String = ""
)
