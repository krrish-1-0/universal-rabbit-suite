package com.universalbrowser.app

import android.Manifest
import com.universalbrowser.app.core.permissions.PermissionManager
import com.universalbrowser.app.core.profile.ProfileSessionFactory
import com.universalbrowser.app.data.AccentPreset
import com.universalbrowser.app.data.ProxyConfig
import com.universalbrowser.app.data.ThemeMode
import com.universalbrowser.app.util.AppUpdater
import com.universalbrowser.app.util.UrlUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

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
    fun selectBestAbiAssetMatchesExactOrUniversalAndRejectsIncompatibleAbi() {
        val base = AppUpdater.VERSION_JSON_URL.substringBefore("/main/")
        val assets = listOf(
            "UniversalRabbitSuite-v9.2.0-armeabi-v7a-debug.apk" to "$base/v7a.apk",
            "UniversalRabbitSuite-v9.2.0-arm64-v8a-debug.apk" to "$base/arm64.apk"
        )
        val pickedArm64 = AppUpdater.selectBestAbiAsset(assets, listOf("arm64-v8a", "armeabi-v7a"))
        assertEquals("$base/arm64.apk", pickedArm64?.second)

        val pickedV7 = AppUpdater.selectBestAbiAsset(assets, listOf("armeabi-v7a"))
        assertEquals("$base/v7a.apk", pickedV7?.second)

        // Never pick an arbitrary incompatible ABI
        val incompatible = AppUpdater.selectBestAbiAsset(assets, listOf("x86_64"))
        assertNull(incompatible)

        // Universal APK is accepted when no ABI-specific match exists
        val withUniversal = assets + ("UniversalRabbitSuite-v9.2.0-universal.apk" to "$base/universal.apk")
        val pickedUniversal = AppUpdater.selectBestAbiAsset(withUniversal, listOf("x86_64"))
        assertEquals("$base/universal.apk", pickedUniversal?.second)
    }

    @Test
    fun sha256AndZipHeaderValidationWorkOnFiles() {
        val tmp = File.createTempFile("rabbit_test_", ".apk")
        try {
            tmp.writeBytes(byteArrayOf(0x50, 0x4B, 0x03, 0x04, 0x00, 0x01))
            assertTrue(AppUpdater.hasApkZipHeader(tmp))
            assertEquals(
                AppUpdater.sha256Hex(byteArrayOf(0x50, 0x4B, 0x03, 0x04, 0x00, 0x01)),
                AppUpdater.sha256Hex(tmp)
            )

            tmp.writeBytes(byteArrayOf(0x00, 0x00, 0x00, 0x00))
            assertFalse(AppUpdater.hasApkZipHeader(tmp))
        } finally {
            tmp.delete()
        }
    }

    @Test
    fun permissionManagerSeparatesAudioAndVideoByApiLevel() {
        // Android 13 (API 33)
        val audio33 = PermissionManager.audioPermissions(sdkInt = 33).toSet()
        val video33 = PermissionManager.videoPermissions(sdkInt = 33).toSet()
        assertEquals(setOf(Manifest.permission.READ_MEDIA_AUDIO), audio33)
        assertEquals(setOf(Manifest.permission.READ_MEDIA_VIDEO), video33)
        assertFalse(audio33.contains(Manifest.permission.READ_MEDIA_VIDEO))
        assertFalse(video33.contains(Manifest.permission.READ_MEDIA_AUDIO))

        // Android 14+ (API 34) adds partial visual media access for video only
        val audio34 = PermissionManager.audioPermissions(sdkInt = 34).toSet()
        val video34 = PermissionManager.videoPermissions(sdkInt = 34).toSet()
        assertEquals(setOf(Manifest.permission.READ_MEDIA_AUDIO), audio34)
        assertEquals(
            setOf(
                Manifest.permission.READ_MEDIA_VIDEO,
                Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED
            ),
            video34
        )

        // Legacy Android 12 (API 32)
        assertEquals(
            setOf(Manifest.permission.READ_EXTERNAL_STORAGE),
            PermissionManager.audioPermissions(sdkInt = 32).toSet()
        )
        assertEquals(
            setOf(Manifest.permission.READ_EXTERNAL_STORAGE),
            PermissionManager.videoPermissions(sdkInt = 32).toSet()
        )
    }

    @Test
    fun profileSessionFactoryBuildsDistinctContextIds() {
        assertEquals("profile_main", ProfileSessionFactory.normalizeProfileId(""))
        assertEquals("profile_main", ProfileSessionFactory.normalizeProfileId("default"))
        assertEquals("work", ProfileSessionFactory.normalizeProfileId("work"))
        assertEquals("profile_main", ProfileSessionFactory.buildContextId("profile_main", null))
        assertEquals("work__app_mail", ProfileSessionFactory.buildContextId("work", "mail"))
    }
}
