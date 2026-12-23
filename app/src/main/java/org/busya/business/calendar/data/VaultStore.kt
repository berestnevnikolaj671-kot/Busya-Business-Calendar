package org.busya.business.calendar.data

import android.content.Context
import org.busya.business.calendar.crypto.CryptoEngine
import org.busya.business.calendar.model.*
import org.json.JSONObject
import java.io.File

class VaultStore(context: Context) {
    private val prefs = context.getSharedPreferences("busya_cal_prefs", Context.MODE_PRIVATE)
    private val vaultFile = File(context.filesDir, "busya_vault_data.json")

    fun createDefaultVault(): Vault {
        val today = DateUtils.toIsoDate(DateUtils.today())
        return Vault(
            version = 2,
            updatedAt = System.currentTimeMillis(),
            calendars = listOf(
                CalendarItem("cal_personal", "Личное", "#d4af37", true, false, false, 1L),
                CalendarItem("cal_work", "Работа и встречи", "#2ecc71", true, false, false, 1L),
                CalendarItem("cal_release", "Релизы Busya", "#4f7cff", true, false, false, 1L)
            ),
            events = listOf(
                CalendarEvent(
                    id = "ev_demo_welcome",
                    calendarId = "cal_release",
                    title = "Старт работы в Busya Calendar",
                    start = "${today}T10:00",
                    end = "${today}T11:00",
                    location = "Офлайн + E2EE облако",
                    tags = listOf("#старт", "#busya"),
                    notes = "- [x] Нативное приложение на Kotlin\n- [x] Точные уведомления AlarmManager\n- [x] Виджет на рабочий стол\n- [ ] Настроить GitHub / WebDAV синхронизацию",
                    updatedAt = 1L
                )
            ),
            tasks = listOf(
                TaskItem("task_demo_1", "Проверить облачную синхронизацию", "high", false, false, 1L),
                TaskItem("task_demo_2", "Добавить клиентов в CRM", "med", false, false, 1L)
            ),
            resources = listOf(
                ResourceItem("res_room1", "Переговорная А", false, 1L),
                ResourceItem("res_proj", "Проектор 4K", false, 1L)
            ),
            templates = listOf(
                EventTemplate(
                    "tpl_standup",
                    "Ежедневный созвон (30 мин)",
                    30,
                    "cal_work",
                    "- [ ] Что сделано\n- [ ] План на сегодня\n- [ ] Блокеры",
                    false,
                    1L
                )
            ),
            clients = emptyList()
        )
    }

    fun loadPrefs(): AppPrefs {
        val raw = prefs.getString("prefs_json", null) ?: return AppPrefs()
        return try { AppPrefs.fromJson(JSONObject(raw)) } catch (_: Exception) { AppPrefs() }
    }

    fun savePrefs(p: AppPrefs) {
        prefs.edit().putString("prefs_json", p.toJson().toString()).apply()
    }

    fun loadCloud(): CloudConfig {
        val raw = prefs.getString("cloud_json", null) ?: return CloudConfig()
        return try { CloudConfig.fromJson(JSONObject(raw)) } catch (_: Exception) { CloudConfig() }
    }

    fun saveCloud(c: CloudConfig) {
        prefs.edit().putString("cloud_json", c.toJson().toString()).apply()
    }

    fun loadTimer(): TimerState {
        val raw = prefs.getString("live_timer_json", null) ?: return TimerState()
        return try {
            val obj = JSONObject(raw)
            TimerState(
                running = obj.optBoolean("running", false),
                startedAt = obj.optLong("startedAt", 0L),
                title = obj.optString("title", ""),
                clientId = obj.optString("clientId", "")
            )
        } catch (_: Exception) { TimerState() }
    }

    fun saveTimer(t: TimerState) {
        val obj = JSONObject().apply {
            put("running", t.running)
            put("startedAt", t.startedAt)
            put("title", t.title)
            put("clientId", t.clientId)
        }
        prefs.edit().putString("live_timer_json", obj.toString()).apply()
    }

    sealed class StoredVault {
        data class Encrypted(val envelope: JSONObject) : StoredVault()
        data class Plain(val vault: Vault) : StoredVault()
        object Empty : StoredVault()
    }

    fun readStoredVault(): StoredVault {
        if (!vaultFile.exists()) return StoredVault.Empty
        return try {
            val root = JSONObject(vaultFile.readText(Charsets.UTF_8))
            if (root.optBoolean("encrypted", false) && root.has("envelope")) {
                StoredVault.Encrypted(root.getJSONObject("envelope"))
            } else if (root.has("data")) {
                StoredVault.Plain(Vault.fromJson(root.getJSONObject("data")))
            } else {
                StoredVault.Empty
            }
        } catch (_: Exception) {
            StoredVault.Empty
        }
    }

    fun writeVault(vault: Vault, masterPassword: String?) {
        val root = JSONObject()
        if (!masterPassword.isNullOrEmpty()) {
            val env = CryptoEngine.encryptJson(vault.toJson(), masterPassword)
            root.put("encrypted", true)
            root.put("envelope", env)
        } else {
            root.put("encrypted", false)
            root.put("data", vault.toJson())
        }
        vaultFile.writeText(root.toString(), Charsets.UTF_8)
    }

    fun clearAll() {
        prefs.edit().clear().apply()
        if (vaultFile.exists()) vaultFile.delete()
    }

    companion object {
        private fun <T> mergeById(
            a: List<T>,
            b: List<T>,
            idOf: (T) -> String,
            updatedOf: (T) -> Long,
            deletedOf: (T) -> Boolean
        ): List<T> {
            val map = LinkedHashMap<String, T>()
            for (item in a + b) {
                val id = idOf(item)
                if (id.isEmpty()) continue
                val prev = map[id]
                if (prev == null) {
                    map[id] = item
                    continue
                }
                val itT = updatedOf(item)
                val prT = updatedOf(prev)
                if (itT > prT || (itT == prT && deletedOf(item) && !deletedOf(prev))) {
                    map[id] = item
                }
            }
            return map.values.toList()
        }

        fun mergeVaults(local: Vault, remote: Vault): Vault {
            return Vault(
                version = 2,
                updatedAt = maxOf(local.updatedAt, remote.updatedAt, System.currentTimeMillis()),
                calendars = mergeById(local.calendars, remote.calendars, { it.id }, { it.updatedAt }, { it.deleted }),
                events = mergeById(local.events, remote.events, { it.id }, { it.updatedAt }, { it.deleted }),
                tasks = mergeById(local.tasks, remote.tasks, { it.id }, { it.updatedAt }, { it.deleted }),
                resources = mergeById(local.resources, remote.resources, { it.id }, { it.updatedAt }, { it.deleted }),
                templates = mergeById(local.templates, remote.templates, { it.id }, { it.updatedAt }, { it.deleted }),
                clients = mergeById(local.clients, remote.clients, { it.id }, { it.updatedAt }, { it.deleted })
            ).normalized()
        }
    }
}
