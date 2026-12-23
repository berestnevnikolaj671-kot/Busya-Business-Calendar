package org.busya.business.calendar.data

import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.busya.business.calendar.crypto.CryptoEngine
import org.busya.business.calendar.model.CloudConfig
import org.busya.business.calendar.model.Vault
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.time.Instant

data class SyncResult(
    val ok: Boolean,
    val message: String,
    val updatedVault: Vault? = null,
    val updatedCloud: CloudConfig
)

object CloudSyncManager {
    private const val TIMEOUT_MS = 15_000

    private fun utf8ToB64(str: String): String =
        Base64.encodeToString(str.toByteArray(StandardCharsets.UTF_8), Base64.NO_WRAP)

    private fun b64ToUtf8(b64: String): String =
        String(Base64.decode(b64.replace(Regex("\\s+"), ""), Base64.DEFAULT), StandardCharsets.UTF_8)

    private fun http(
        urlStr: String,
        method: String = "GET",
        headers: Map<String, String> = emptyMap(),
        body: String? = null
    ): Triple<Int, Map<String, List<String>>, String> {
        val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
            requestMethod = method
            connectTimeout = TIMEOUT_MS
            readTimeout = TIMEOUT_MS
            useCaches = false
            headers.forEach { (k, v) -> setRequestProperty(k, v) }
            if (body != null) {
                doOutput = true
                outputStream.use { it.write(body.toByteArray(StandardCharsets.UTF_8)) }
            }
        }
        val code = conn.responseCode
        val stream = if (code in 200..299) conn.inputStream else conn.errorStream
        val text = stream?.bufferedReader(StandardCharsets.UTF_8)?.use { it.readText() } ?: ""
        val hdrs = conn.headerFields.filterKeys { it != null }
        conn.disconnect()
        return Triple(code, hdrs, text)
    }

    private fun ghHeaders(token: String, contentType: String? = null): Map<String, String> {
        val cleanToken = token.replace(Regex("[\\r\\n\\s]+"), "")
        val map = mutableMapOf(
            "Accept" to "application/vnd.github+json",
            "Authorization" to "Bearer $cleanToken"
        )
        if (contentType != null) map["Content-Type"] = contentType
        return map
    }

    private fun fetchGhBlobText(repo: String, sha: String, token: String): String {
        val (code, _, text) = http(
            "https://api.github.com/repos/$repo/git/blobs/${URLEncoder.encode(sha, "UTF-8")}",
            headers = ghHeaders(token)
        )
        if (code !in 200..299) throw RuntimeException("GitHub Blob HTTP $code")
        val data = JSONObject(text)
        val content = data.optString("content", "")
        return if (content.isNotEmpty()) b64ToUtf8(content) else ""
    }

    suspend fun sync(
        localVault: Vault,
        cloud: CloudConfig,
        masterPassword: String,
        dirty: Boolean
    ): SyncResult = withContext(Dispatchers.IO) {
        if (!cloud.isConfigured()) {
            return@withContext SyncResult(false, "Сначала укажите репозиторий и токен в Настройки → Облако", null, cloud)
        }
        if (masterPassword.isEmpty()) {
            return@withContext SyncResult(false, "Для E2EE-синхронизации задайте мастер-пароль", null, cloud)
        }
        try {
            val res = if (cloud.provider == "github") {
                syncGitHub(localVault, cloud, masterPassword, dirty, retryLeft = 2)
            } else {
                syncWebDav(localVault, cloud, masterPassword, dirty)
            }
            res
        } catch (e: Exception) {
            SyncResult(false, e.message ?: "Ошибка синхронизации", null, cloud)
        }
    }

    private fun syncGitHub(
        localVault: Vault,
        cloud: CloudConfig,
        masterPassword: String,
        dirty: Boolean,
        retryLeft: Int
    ): SyncResult {
        val repo = cloud.sanitizeRepo()
        val branch = cloud.ghBranch.trim().ifEmpty { "main" }
        val path = cloud.ghPath.trim().trimStart('/').ifEmpty { "busya-vault.bcal" }
        val encPath = path.split("/").joinToString("/") { URLEncoder.encode(it, "UTF-8").replace("+", "%20") }
        val baseUrl = "https://api.github.com/repos/$repo/contents/$encPath"
        val rekeyMode = cloud.forceRekeyPush

        var remoteSha: String? = null
        var remoteVault: Vault? = null
        var remoteUpdatedAt = 0L

        val (getCode, _, getText) = http(
            "$baseUrl?ref=${URLEncoder.encode(branch, "UTF-8")}&_t=${System.currentTimeMillis()}",
            headers = ghHeaders(cloud.ghToken)
        )

        if (getCode == 200) {
            val meta = JSONObject(getText)
            remoteSha = meta.optString("sha").takeIf { it.isNotEmpty() }
            if (!rekeyMode) {
                var rawText = meta.optString("content", "").takeIf { it.isNotEmpty() }?.let { b64ToUtf8(it) } ?: ""
                if (rawText.isBlank() && remoteSha != null && (meta.optString("encoding") == "none" || meta.optLong("size") > 0)) {
                    rawText = fetchGhBlobText(repo, remoteSha, cloud.ghToken)
                }
                if (rawText.isNotBlank()) {
                    val dec = CryptoEngine.decryptJson(JSONObject(rawText), masterPassword)
                    if (!Vault.isValidImport(dec)) throw RuntimeException("Структура облачного сейфа повреждена")
                    remoteVault = Vault.fromJson(dec)
                    remoteUpdatedAt = remoteVault.updatedAt
                }
            }
        } else if (getCode == 403 && getText.contains("too_large", ignoreCase = true)) {
            val parts = path.split("/")
            val fileName = parts.last()
            val dirPath = parts.dropLast(1).joinToString("/") { URLEncoder.encode(it, "UTF-8").replace("+", "%20") }
            val dirUrl = "https://api.github.com/repos/$repo/contents/$dirPath?ref=${URLEncoder.encode(branch, "UTF-8")}&_t=${System.currentTimeMillis()}"
            val (dirCode, _, dirText) = http(dirUrl, headers = ghHeaders(cloud.ghToken))
            if (dirCode !in 200..299) throw RuntimeException("GitHub DIR HTTP $dirCode")
            val list = JSONArray(dirText)
            for (i in 0 until list.length()) {
                val it = list.optJSONObject(i) ?: continue
                if (it.optString("name") == fileName) {
                    remoteSha = it.optString("sha").takeIf { s -> s.isNotEmpty() }
                    break
                }
            }
            if (remoteSha == null) throw RuntimeException("Файл > 1 МБ не найден в каталоге GitHub")
            if (!rekeyMode) {
                val rawText = fetchGhBlobText(repo, remoteSha, cloud.ghToken)
                if (rawText.isNotBlank()) {
                    val dec = CryptoEngine.decryptJson(JSONObject(rawText), masterPassword)
                    if (!Vault.isValidImport(dec)) throw RuntimeException("Структура облачного сейфа повреждена")
                    remoteVault = Vault.fromJson(dec)
                    remoteUpdatedAt = remoteVault.updatedAt
                }
            }
        } else if (getCode != 404) {
            throw RuntimeException("GitHub GET HTTP $getCode: ${getText.take(140)}")
        }

        val merged = if (!rekeyMode && remoteVault != null) VaultStore.mergeVaults(localVault, remoteVault) else localVault.normalized()
        val needPush = rekeyMode || dirty || cloud.pendingPush || remoteSha == null || localVault.updatedAt > remoteUpdatedAt

        var newSha = remoteSha ?: cloud.lastRemoteSha
        if (needPush) {
            val env = CryptoEngine.encryptJson(merged.toJson(), masterPassword)
            val putBody = JSONObject().apply {
                put("message", if (rekeyMode) "busya-rekey ${Instant.now()}" else "busya-sync ${Instant.now()}")
                put("content", utf8ToB64(env.toString()))
                put("branch", branch)
                if (remoteSha != null) put("sha", remoteSha)
            }
            val (putCode, _, putText) = http(
                baseUrl,
                method = "PUT",
                headers = ghHeaders(cloud.ghToken, "application/json"),
                body = putBody.toString()
            )
            if (putCode == 409) {
                if (retryLeft <= 0) throw RuntimeException("Конфликт записи GitHub (HTTP 409) — повторите синхронизацию")
                return syncGitHub(localVault, cloud.copy(lastRemoteSha = ""), masterPassword, dirty, retryLeft - 1)
            }
            if (putCode !in 200..299) throw RuntimeException("GitHub PUT HTTP $putCode: ${putText.take(140)}")
            val saved = JSONObject(putText)
            newSha = saved.optJSONObject("content")?.optString("sha")?.takeIf { it.isNotEmpty() } ?: newSha
        }

        val updatedCloud = cloud.copy(
            lastSyncAt = System.currentTimeMillis(),
            lastRemoteSha = newSha,
            pendingPush = false,
            forceRekeyPush = false
        )
        return SyncResult(true, "Синхронизация завершена успешно!", if (!rekeyMode) merged else null, updatedCloud)
    }

    private fun syncWebDav(
        localVault: Vault,
        cloud: CloudConfig,
        masterPassword: String,
        dirty: Boolean
    ): SyncResult {
        val url = cloud.davUrl.trim()
        val auth = if (cloud.davUser.isNotEmpty()) {
            mapOf("Authorization" to "Basic ${utf8ToB64("${cloud.davUser}:${cloud.davPass}")}")
        } else emptyMap()

        var remoteExists = false
        var remoteEtag = ""
        var remoteVault: Vault? = null
        var remoteUpdatedAt = 0L

        val (getCode, getHdrs, getText) = http(url, method = "GET", headers = auth)
        if (getCode in 200..299) {
            remoteExists = true
            remoteEtag = getHdrs.entries.firstOrNull { it.key.equals("ETag", ignoreCase = true) }?.value?.firstOrNull() ?: ""
            if (!cloud.forceRekeyPush && getText.isNotBlank()) {
                val dec = CryptoEngine.decryptJson(JSONObject(getText), masterPassword)
                if (!Vault.isValidImport(dec)) throw RuntimeException("Структура облачного сейфа повреждена")
                remoteVault = Vault.fromJson(dec)
                remoteUpdatedAt = remoteVault.updatedAt
            }
        } else if (getCode != 404) {
            throw RuntimeException("WebDAV GET HTTP $getCode")
        }

        val merged = if (!cloud.forceRekeyPush && remoteVault != null) VaultStore.mergeVaults(localVault, remoteVault) else localVault.normalized()
        val needPush = cloud.forceRekeyPush || dirty || cloud.pendingPush || !remoteExists || localVault.updatedAt > remoteUpdatedAt

        var newEtag = remoteEtag
        if (needPush) {
            val env = CryptoEngine.encryptJson(merged.toJson(), masterPassword)
            val putHdrs = auth + ("Content-Type" to "application/json")
            val (putCode, putHdrsRes, _) = http(url, method = "PUT", headers = putHdrs, body = env.toString())
            if (putCode !in 200..299) throw RuntimeException("WebDAV PUT HTTP $putCode")
            newEtag = putHdrsRes.entries.firstOrNull { it.key.equals("ETag", ignoreCase = true) }?.value?.firstOrNull() ?: newEtag
        }

        val updatedCloud = cloud.copy(
            lastSyncAt = System.currentTimeMillis(),
            lastRemoteEtag = newEtag,
            pendingPush = false,
            forceRekeyPush = false
        )
        return SyncResult(true, "WebDAV синхронизация завершена!", if (!cloud.forceRekeyPush) merged else null, updatedCloud)
    }

    fun exportConnectionCode(cloud: CloudConfig): String {
        val obj = JSONObject().apply {
            put("p", cloud.provider)
            put("r", cloud.ghRepo)
            put("b", cloud.ghBranch)
            put("f", cloud.ghPath)
            put("t", cloud.ghToken)
            put("u", cloud.davUrl)
            put("du", cloud.davUser)
            put("dp", cloud.davPass)
            put("i", cloud.autoIntervalSec)
        }
        return utf8ToB64(obj.toString())
    }

    fun importConnectionCode(code: String): CloudConfig {
        val obj = JSONObject(b64ToUtf8(code.trim()))
        return CloudConfig(
            provider = obj.optString("p", "github"),
            ghRepo = obj.optString("r", ""),
            ghBranch = obj.optString("b", "main"),
            ghPath = obj.optString("f", "busya-vault.bcal"),
            ghToken = obj.optString("t", ""),
            davUrl = obj.optString("u", ""),
            davUser = obj.optString("du", ""),
            davPass = obj.optString("dp", ""),
            autoIntervalSec = obj.optInt("i", 5)
        )
    }

    suspend fun diagnose(cloud: CloudConfig): String = withContext(Dispatchers.IO) {
        val lines = mutableListOf("Криптодвижок: ${CryptoEngine.label()}")
        try {
            val (code, _, _) = http("https://api.github.com")
            lines.add("Доступ к api.github.com: HTTP $code (ОК)")
        } catch (e: Exception) {
            lines.add("Доступ к api.github.com: ОШИБКА — ${e.message}")
        }
        if (cloud.provider == "github" && cloud.sanitizeRepo().isNotEmpty() && cloud.ghToken.isNotEmpty()) {
            val repo = cloud.sanitizeRepo()
            try {
                val (code, _, _) = http("https://api.github.com/repos/$repo", headers = ghHeaders(cloud.ghToken))
                lines.add("Репозиторий $repo: HTTP $code ${if (code in 200..299) "(доступ подтверждён)" else "(проверьте токен/имя)"}")
            } catch (e: Exception) {
                lines.add("Проверка репозитория: ОШИБКА — ${e.message}")
            }
        }
        lines.joinToString("\n")
    }
}
