package org.busya.business.calendar.crypto

import android.util.Base64
import org.json.JSONObject
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

/**
 * Zero-Knowledge AES-256-GCM + PBKDF2-HMAC-SHA256 encryption engine.
 * 100% wire-compatible with the HTML Busya Calendar `.bcal` envelope format (`busya-cal-e2ee-v2`).
 */
object CryptoEngine {
    private const val ITERATIONS = 100_000
    private const val KEY_BITS = 256
    private const val SALT_LEN = 16
    private const val IV_LEN = 12
    private const val TAG_BITS = 128
    private val rng = SecureRandom()

    fun label(): String = "Android JCA (AES-256-GCM / PBKDF2-SHA256)"

    fun hashText(text: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(text.toByteArray(StandardCharsets.UTF_8))
        return Base64.encodeToString(digest, Base64.NO_WRAP)
    }

    fun encryptJson(json: JSONObject, password: String): JSONObject {
        require(password.isNotEmpty()) { "Шифрование отменено: отсутствует мастер-пароль" }
        val plain = json.toString().toByteArray(StandardCharsets.UTF_8)
        val salt = ByteArray(SALT_LEN).also { rng.nextBytes(it) }
        val iv = ByteArray(IV_LEN).also { rng.nextBytes(it) }

        val key = deriveKey(password, salt, ITERATIONS)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key, GCMParameterSpec(TAG_BITS, iv))
        val ct = cipher.doFinal(plain)

        return JSONObject().apply {
            put("format", "busya-cal-e2ee-v2")
            put("alg", "AES-256-GCM")
            put("kdf", "PBKDF2-SHA256")
            put("iter", ITERATIONS)
            put("salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            put("iv", Base64.encodeToString(iv, Base64.NO_WRAP))
            put("ct", Base64.encodeToString(ct, Base64.NO_WRAP))
        }
    }

    fun decryptJson(envelope: JSONObject, password: String): JSONObject {
        require(password.isNotEmpty()) { "Введите мастер-пароль" }
        val saltB64 = envelope.optString("salt", "")
        val ivB64 = envelope.optString("iv", "")
        val ctB64 = envelope.optString("ct")
            .ifEmpty { envelope.optString("ciphertext") }
            .ifEmpty { envelope.optString("data") }
        require(saltB64.isNotEmpty() && ivB64.isNotEmpty() && ctB64.isNotEmpty()) {
            "В контейнере отсутствуют salt/iv/ct"
        }

        val iter = envelope.optInt("iter", envelope.optInt("iterations", ITERATIONS)).coerceIn(1_000, 500_000)
        val salt = Base64.decode(saltB64, Base64.DEFAULT)
        val iv = Base64.decode(ivB64, Base64.DEFAULT)
        val ct = Base64.decode(ctB64, Base64.DEFAULT)

        val key = deriveKey(password, salt, iter)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(TAG_BITS, iv))
        val plain = try {
            cipher.doFinal(ct)
        } catch (e: Exception) {
            throw SecurityException("Неверный мастер-пароль или данные повреждены")
        }
        return JSONObject(String(plain, StandardCharsets.UTF_8))
    }

    private fun deriveKey(password: String, salt: ByteArray, iterations: Int): SecretKeySpec {
        val spec = PBEKeySpec(password.toCharArray(), salt, iterations, KEY_BITS)
        val factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
        val bytes = factory.generateSecret(spec).encoded
        return SecretKeySpec(bytes, "AES")
    }

    fun passwordStrength(pw: String): Pair<Float, String> {
        var score = 0
        if (pw.length >= 4) score += 25
        if (pw.length >= 8) score += 25
        if (Regex("[A-ZА-Я]").containsMatchIn(pw) && Regex("[a-zа-я]").containsMatchIn(pw)) score += 20
        if (Regex("\\d").containsMatchIn(pw)) score += 15
        if (Regex("[^A-Za-zА-Яа-я0-9]").containsMatchIn(pw)) score += 15
        val label = when {
            score < 40 -> "Слабый пароль"
            score < 75 -> "Средний пароль"
            else -> "Надёжный пароль"
        }
        return (score / 100f) to label
    }
}
