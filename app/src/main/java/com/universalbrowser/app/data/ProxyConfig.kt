package com.universalbrowser.app.data

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import org.json.JSONArray
import org.json.JSONObject
import java.security.KeyStore
import java.util.Locale
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

data class ProxyConfig(
    val enabled: Boolean = false,
    val type: String = "http",
    val host: String = "",
    val port: Int = 8080,
    val username: String = "",
    val password: String = "",
    val targetDomains: String = ""
) {
    fun normalizedType(): String = normalizeType(type)

    fun geckoProxyType(): String = when (normalizedType()) {
        "socks4" -> "socks4"
        "socks5" -> "socks"
        "https" -> "https"
        else -> "http"
    }

    fun parsedTargetDomains(): List<String> =
        targetDomains.split(",")
            .map { it.trim().lowercase(Locale.ROOT) }
            .filter { it.isNotEmpty() }

    fun toJson(): JSONObject {
        val domainsArray = JSONArray().apply {
            parsedTargetDomains().forEach { put(it) }
        }
        val active = enabled && host.trim().isNotEmpty() && port in 1..65535
        return JSONObject()
            .put("enabled", active)
            .put("type", normalizedType())
            .put("host", host.trim())
            .put("port", port)
            .put("username", username)
            .put("password", password)
            .put("targetDomains", targetDomains.trim())
            .put("domains", domainsArray)
    }

    fun toGeckoProxyPayload(failoverNodes: List<FreeProxyNode> = emptyList()): JSONObject {
        val domainsArray = JSONArray().apply {
            parsedTargetDomains().forEach { put(it) }
        }
        val failoverArray = JSONArray().apply {
            failoverNodes.forEach { node ->
                val h = node.host.trim()
                if (h.isNotEmpty() && node.port in 1..65535) {
                    val norm = normalizeType(node.type)
                    val nType = if (norm == "socks5") "socks" else norm
                    put(
                        JSONObject()
                            .put("type", nType)
                            .put("host", h)
                            .put("port", node.port)
                    )
                }
            }
        }
        val isActive = enabled && host.trim().isNotEmpty() && port in 1..65535
        return JSONObject()
            .put("enabled", isActive)
            .put("type", if (isActive) geckoProxyType() else "direct")
            .put("host", host.trim())
            .put("port", port)
            .put("username", username)
            .put("password", password)
            .put("targetDomains", targetDomains.trim())
            .put("domains", domainsArray)
            .put("failoverNodes", failoverArray)
    }

    companion object {
        fun normalizeType(raw: String?): String = when (raw?.trim()?.lowercase(Locale.ROOT)) {
            "socks4", "socks4a" -> "socks4"
            "socks5", "socks5h", "socks" -> "socks5"
            "https" -> "https"
            else -> "http"
        }
    }
}

/**
 * Encrypts proxy credentials at rest using Android Keystore (AES-256-GCM)
 * and migrates any legacy plaintext username/password keys on first load.
 */
private object ProxySecretBox {
    private const val ANDROID_KEYSTORE = "AndroidKeyStore"
    private const val KEY_ALIAS = "rabbit_proxy_creds_aes_v7"
    private const val TRANSFORMATION = "AES/GCM/NoPadding"

    private fun getOrCreateKey(): SecretKey? = runCatching {
        val ks = KeyStore.getInstance(ANDROID_KEYSTORE).apply { load(null) }
        (ks.getKey(KEY_ALIAS, null) as? SecretKey)?.let { return@runCatching it }
        val gen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, ANDROID_KEYSTORE)
        gen.init(
            KeyGenParameterSpec.Builder(
                KEY_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            )
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build()
        )
        gen.generateKey()
    }.getOrNull()

    fun encrypt(plain: String): String {
        if (plain.isEmpty()) return ""
        val key = getOrCreateKey() ?: return ""
        return runCatching {
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(Cipher.ENCRYPT_MODE, key)
            val iv = cipher.iv
            val encrypted = cipher.doFinal(plain.toByteArray(Charsets.UTF_8))
            val combined = ByteArray(1 + iv.size + encrypted.size)
            combined[0] = iv.size.toByte()
            System.arraycopy(iv, 0, combined, 1, iv.size)
            System.arraycopy(encrypted, 0, combined, 1 + iv.size, encrypted.size)
            Base64.encodeToString(combined, Base64.NO_WRAP)
        }.getOrDefault("")
    }

    fun decrypt(encoded: String?): String {
        if (encoded.isNullOrBlank()) return ""
        val key = getOrCreateKey() ?: return ""
        return runCatching {
            val combined = Base64.decode(encoded, Base64.NO_WRAP)
            if (combined.size < 2) return@runCatching ""
            val ivLen = combined[0].toInt() and 0xFF
            if (combined.size <= 1 + ivLen) return@runCatching ""
            val iv = combined.copyOfRange(1, 1 + ivLen)
            val ciphertext = combined.copyOfRange(1 + ivLen, combined.size)
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(128, iv))
            String(cipher.doFinal(ciphertext), Charsets.UTF_8)
        }.getOrDefault("")
    }
}

class ProxyStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): ProxyConfig {
        migrateLegacyPlaintextIfNeeded()
        return ProxyConfig(
            enabled = prefs.getBoolean("enabled", false),
            type = ProxyConfig.normalizeType(prefs.getString("type", "http")),
            host = prefs.getString("host", "").orEmpty().trim(),
            port = prefs.getInt("port", 8080).coerceIn(1, 65535),
            username = ProxySecretBox.decrypt(prefs.getString(KEY_ENC_USERNAME, null)),
            password = ProxySecretBox.decrypt(prefs.getString(KEY_ENC_PASSWORD, null)),
            targetDomains = prefs.getString("targetDomains", "").orEmpty().trim()
        )
    }

    fun save(config: ProxyConfig) {
        prefs.edit()
            .putBoolean("enabled", config.enabled)
            .putString("type", config.normalizedType())
            .putString("host", config.host.trim())
            .putInt("port", config.port.coerceIn(1, 65535))
            .putString(KEY_ENC_USERNAME, ProxySecretBox.encrypt(config.username))
            .putString(KEY_ENC_PASSWORD, ProxySecretBox.encrypt(config.password))
            .remove("username")
            .remove("password")
            .putString("targetDomains", config.targetDomains.trim())
            .apply()
    }

    fun clearCredentials() {
        prefs.edit()
            .remove(KEY_ENC_USERNAME)
            .remove(KEY_ENC_PASSWORD)
            .remove("username")
            .remove("password")
            .apply()
    }

    private fun migrateLegacyPlaintextIfNeeded() {
        val legacyUser = prefs.getString("username", null)
        val legacyPass = prefs.getString("password", null)
        if (legacyUser != null || legacyPass != null) {
            val editor = prefs.edit()
            if (!legacyUser.isNullOrEmpty()) {
                editor.putString(KEY_ENC_USERNAME, ProxySecretBox.encrypt(legacyUser))
            }
            if (!legacyPass.isNullOrEmpty()) {
                editor.putString(KEY_ENC_PASSWORD, ProxySecretBox.encrypt(legacyPass))
            }
            editor.remove("username").remove("password").apply()
        }
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_proxy"
        private const val KEY_ENC_USERNAME = "enc_username_v7"
        private const val KEY_ENC_PASSWORD = "enc_password_v7"
    }
}
