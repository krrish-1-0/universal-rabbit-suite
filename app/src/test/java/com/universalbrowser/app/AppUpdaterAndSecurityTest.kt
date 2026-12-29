package com.universalbrowser.app

import com.universalbrowser.app.data.AccentPreset
import com.universalbrowser.app.data.ProxyConfig
import com.universalbrowser.app.data.ThemeMode
import com.universalbrowser.app.util.AppUpdater
import com.universalbrowser.app.util.UrlUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppUpdaterAndSecurityTest {

    @Test
    fun compareVersionsHandlesSemverAndSuffixes() {
        assertTrue(AppUpdater.compareVersions("9.2.0", "9.1.0") > 0)
        assertTrue(AppUpdater.compareVersions("10.0.0", "9.9.9") > 0)
        assertEquals(0, AppUpdater.compareVersions("9.2.0-debug", "9.2.0+16"))
        assertTrue(AppUpdater.compareVersions("8.9.9", "9.0.0") < 0)
    }

    @Test
    fun trustedUpdateUrlEnforcesHttpsAndOfficialHosts() {
        assertTrue(AppUpdater.isTrustedUpdateUrl(AppUpdater.VERSION_JSON_URL))
        val httpDowngrade = AppUpdater.VERSION_JSON_URL.replaceFirst("https://", "http://")
        assertFalse(AppUpdater.isTrustedUpdateUrl(httpDowngrade))
        val untrustedHost = AppUpdater.VERSION_JSON_URL.replace("raw.githubusercontent.com", "untrusted.invalid")
        assertFalse(AppUpdater.isTrustedUpdateUrl(untrustedHost))
        assertFalse(AppUpdater.isTrustedUpdateUrl("javascript:alert(1)"))
        assertFalse(AppUpdater.isTrustedUpdateUrl(""))
        assertFalse(AppUpdater.isTrustedUpdateUrl(null))
    }

    @Test
    fun urlUtilsBlocksDangerousSchemesAndIdentifiesHomeUrls() {
        assertTrue(UrlUtils.isBlockedScheme("javascript:alert(1)"))
        assertTrue(UrlUtils.isBlockedScheme("  JAVASCRIPT:void(0)"))
        assertTrue(UrlUtils.isBlockedScheme("file:///etc/passwd"))
        assertTrue(UrlUtils.isBlockedScheme("data:text/html,<h1>x</h1>"))
        assertTrue(UrlUtils.isBlockedScheme("content://com.android.contacts/data"))

        assertFalse(UrlUtils.isBlockedScheme(AppUpdater.VERSION_JSON_URL))
        assertFalse(UrlUtils.isBlockedScheme("universal://home"))

        assertTrue(UrlUtils.isHomeUrl(null))
        assertTrue(UrlUtils.isHomeUrl(""))
        assertTrue(UrlUtils.isHomeUrl("universal://home"))
        assertTrue(UrlUtils.isHomeUrl("about:blank"))
        assertFalse(UrlUtils.isHomeUrl(AppUpdater.VERSION_JSON_URL))
    }

    @Test
    fun appearancePresetsDefaultToRabbitVoltAndResolveThemeModes() {
        assertEquals(AccentPreset.RABBIT_VOLT, AccentPreset.fromId(null))
        assertEquals(AccentPreset.RABBIT_VOLT, AccentPreset.fromId("unknown_preset"))
        assertEquals(AccentPreset.BRAVE_EMBER, AccentPreset.fromId("brave_ember"))
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromId(null))
        assertEquals(ThemeMode.LIGHT, ThemeMode.fromId("light"))
        assertEquals(ThemeMode.AMOLED, ThemeMode.fromId("amoled"))
    }

    @Test
    fun proxyConfigNormalizesTypesAndParsesTargetDomains() {
        assertEquals("socks5", ProxyConfig.normalizeType("SOCKS5H"))
        assertEquals("socks4", ProxyConfig.normalizeType("socks4a"))
        assertEquals("https", ProxyConfig.normalizeType("HTTPS"))
        assertEquals("http", ProxyConfig.normalizeType("invalid"))

        val cfg = ProxyConfig(
            enabled = true,
            type = "socks5h",
            host = "127.0.0.1",
            port = 1080,
            targetDomains = " Example.COM , , github.com "
        )
        assertEquals("socks", cfg.geckoProxyType())
        assertEquals(listOf("example.com", "github.com"), cfg.parsedTargetDomains())
    }

    @Test
    fun selectBestAbiAssetPrefersMatchingDeviceAbi() {
        val base = AppUpdater.VERSION_JSON_URL.substringBefore("/main/")
        val assets = listOf(
            "UniversalRabbitSuite-v9.2.0-armeabi-v7a-debug.apk" to "$base/v7a.apk",
            "UniversalRabbitSuite-v9.2.0-arm64-v8a-debug.apk" to "$base/arm64.apk"
        )
        val pickedArm64 = AppUpdater.selectBestAbiAsset(assets, listOf("arm64-v8a", "armeabi-v7a"))
        assertEquals("$base/arm64.apk", pickedArm64?.second)

        val pickedV7 = AppUpdater.selectBestAbiAsset(assets, listOf("armeabi-v7a"))
        assertEquals("$base/v7a.apk", pickedV7?.second)

        val fallback = AppUpdater.selectBestAbiAsset(assets, listOf("x86_64"))
        assertEquals("$base/v7a.apk", fallback?.second)
    }
}
