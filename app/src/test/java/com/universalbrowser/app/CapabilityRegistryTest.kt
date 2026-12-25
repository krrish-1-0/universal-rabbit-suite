package com.universalbrowser.app

import com.universalbrowser.app.core.capability.CapabilityRegistry
import com.universalbrowser.app.core.capability.CapabilityStatus
import com.universalbrowser.app.data.ProxyConfig
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CapabilityRegistryTest {

    @Test
    fun unimplementedFeaturesRemainUnavailable() {
        assertFalse(CapabilityRegistry.isAvailable("shield.fingerprint"))
        assertFalse(CapabilityRegistry.isAvailable("browse.split_screen"))
        assertFalse(CapabilityRegistry.isAvailable("music.equalizer"))
    }

    @Test
    fun proxyIsMarkedExperimentalNotStableVpn() {
        val proxy = CapabilityRegistry.byId("network.proxy")
        assertEquals(CapabilityStatus.EXPERIMENTAL, proxy?.status)
        assertTrue(proxy?.limitation?.contains("not a VPN", ignoreCase = true) == true)
    }

    @Test
    fun proxyConfigNormalizesTypesCorrectly() {
        assertEquals("socks5", ProxyConfig.normalizeType("socks5h"))
        assertEquals("socks", ProxyConfig(type = "socks5").geckoProxyType())
        assertEquals("http", ProxyConfig(type = "invalid").normalizedType())
    }
}
