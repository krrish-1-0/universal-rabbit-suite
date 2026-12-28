package com.universalbrowser.app

import com.universalbrowser.app.util.AppUpdater
import com.universalbrowser.app.util.UrlUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppUpdaterAndSecurityTest {

    @Test
    fun compareVersionsHandlesSemverAndSuffixes() {
        assertTrue(AppUpdater.compareVersions("9.1.0", "9.0.1") > 0)
        assertTrue(AppUpdater.compareVersions("10.0.0", "9.9.9") > 0)
        assertEquals(0, AppUpdater.compareVersions("9.1.0-debug", "9.1.0+15"))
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
}
