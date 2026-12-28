package com.universalbrowser.app

import android.app.ActivityManager
import android.app.Application
import android.os.Build
import android.os.Process
import android.util.Log
import com.universalbrowser.app.data.AppearanceStore
import com.universalbrowser.app.data.ProxyConfig
import com.universalbrowser.app.data.ProxyStore
import com.universalbrowser.app.data.StatsStore
import com.yausername.ffmpeg.FFmpeg
import com.yausername.youtubedl_android.YoutubeDL
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import org.json.JSONObject
import org.mozilla.geckoview.ContentBlocking
import org.mozilla.geckoview.GeckoRuntime
import org.mozilla.geckoview.GeckoRuntimeSettings
import org.mozilla.geckoview.GeckoSession
import org.mozilla.geckoview.WebExtension

data class DetectedMediaItem(
    val url: String,
    val mimeType: String,
    val title: String
)

class UniversalBrowserApp : Application() {

    @Volatile
    private var runtime: GeckoRuntime? = null

    @Volatile
    private var shieldPort: WebExtension.Port? = null

    @Volatile
    private var rabbitProxyPort: WebExtension.Port? = null

    @Volatile
    private var latestShieldEnabled: Boolean = true

    @Volatile
    private var latestFingerprintProtection: Boolean = true

    @Volatile
    private var latestBackgroundPlayEnabled: Boolean = true

    @Volatile
    private var latestBlockShorts: Boolean = true

    @Volatile
    private var latestProxyConfig: ProxyConfig = ProxyConfig()

    @Volatile
    var backgroundPlayingSession: GeckoSession? = null

    private val appIoScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val mediaToolsLatch = CountDownLatch(1)

    private val _blockedEvents = MutableSharedFlow<String>(extraBufferCapacity = 128)
    val blockedEvents: SharedFlow<String> = _blockedEvents.asSharedFlow()

    private val _detectedMediaEvents = MutableSharedFlow<DetectedMediaItem>(extraBufferCapacity = 64)
    val detectedMediaEvents: SharedFlow<DetectedMediaItem> = _detectedMediaEvents.asSharedFlow()

    override fun onCreate() {
        super.onCreate()
        if (isMainProcess()) {
            // Offload heavy native binary extraction/init off the main thread to prevent cold-start ANRs.
            appIoScope.launch {
                try {
                    runCatching { YoutubeDL.getInstance().init(this@UniversalBrowserApp) }
                        .onFailure { Log.w(TAG, "yt-dlp native engine unavailable", it) }

                    runCatching { FFmpeg.getInstance().init(this@UniversalBrowserApp) }
                        .onFailure { Log.w(TAG, "ffmpeg engine init skipped", it) }
                } finally {
                    mediaToolsLatch.countDown()
                }
            }

            runCatching { getGeckoRuntime() }
                .onFailure { Log.e(TAG, "Failed to initialize GeckoRuntime on startup", it) }
        } else {
            mediaToolsLatch.countDown()
        }
    }

    fun awaitMediaToolsReady(timeoutSeconds: Long = 15L) {
        runCatching { mediaToolsLatch.await(timeoutSeconds, TimeUnit.SECONDS) }
    }

    private fun isMainProcess(): Boolean {
        val current = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            getProcessName()
        } else {
            val pid = Process.myPid()
            val am = getSystemService(ACTIVITY_SERVICE) as? ActivityManager
            am?.runningAppProcesses?.firstOrNull { it.pid == pid }?.processName
        }
        return current == null || current == packageName
    }

    fun getGeckoRuntime(): GeckoRuntime {
        runtime?.let { return it }
        synchronized(this) {
            return runtime ?: createRuntime().also { runtime = it }
        }
    }

    fun pushExtensionConfig(
        shieldEnabled: Boolean,
        proxyConfig: ProxyConfig,
        fingerprintProtection: Boolean = latestFingerprintProtection,
        backgroundPlayEnabled: Boolean = latestBackgroundPlayEnabled,
        blockShorts: Boolean = latestBlockShorts
    ) {
        latestShieldEnabled = shieldEnabled
        latestProxyConfig = proxyConfig
        latestFingerprintProtection = fingerprintProtection
        latestBackgroundPlayEnabled = backgroundPlayEnabled
        latestBlockShorts = blockShorts

        val payload = JSONObject()
            .put("shieldEnabled", shieldEnabled)
            .put("fingerprintProtection", fingerprintProtection)
            .put("backgroundPlayEnabled", backgroundPlayEnabled)
            .put("blockShorts", blockShorts)
            .put("proxy", proxyConfig.toJson())

        runCatching { shieldPort?.postMessage(payload) }

        val proxyPayload = proxyConfig.toGeckoProxyPayload()
        runCatching { rabbitProxyPort?.postMessage(proxyPayload) }
    }

    fun sendMediaControl(playbackRate: Float, loop: Boolean) {
        val payload = JSONObject()
            .put("type", "media_control")
            .put("playbackRate", playbackRate)
            .put("loop", loop)
        runCatching { shieldPort?.postMessage(payload) }
    }

    fun sendReaderMode(enabled: Boolean) {
        val payload = JSONObject()
            .put("type", "toggle_reader_mode")
            .put("enabled", enabled)
        runCatching { shieldPort?.postMessage(payload) }
    }

    private fun createRuntime(): GeckoRuntime {
        latestProxyConfig = ProxyStore(this).load()
        latestFingerprintProtection = StatsStore(this).getFingerprintProtection()
        val appearance = AppearanceStore(this).load()
        latestBackgroundPlayEnabled = appearance.backgroundPlayEnabled
        latestBlockShorts = appearance.blockShorts

        val contentBlockingSettings = ContentBlocking.Settings.Builder()
            .antiTracking(766)
            .enhancedTrackingProtectionLevel(ContentBlocking.EtpLevel.STRICT)
            .strictSocialTrackingProtection(true)
            .safeBrowsing(31744)
            .cookieBehavior(ContentBlocking.CookieBehavior.ACCEPT_NON_TRACKERS)
            .cookiePurging(true)
            .queryParameterStrippingEnabled(true)
            .build()

        val runtimeSettings = GeckoRuntimeSettings.Builder()
            .contentBlocking(contentBlockingSettings)
            .allowInsecureConnections(GeckoRuntimeSettings.HTTPS_ONLY)
            .javaScriptEnabled(true)
            .remoteDebuggingEnabled(false)
            .consoleOutput(false)
            .aboutConfigEnabled(false)
            .build()

        val createdRuntime = GeckoRuntime.create(this, runtimeSettings)

        runCatching {
            createdRuntime.webExtensionController
                .installBuiltIn("resource://android/assets/extensions/universal_shield/")
                .accept(
                    { extension ->
                        extension?.setMessageDelegate(
                            object : WebExtension.MessageDelegate {
                                override fun onConnect(port: WebExtension.Port) {
                                    shieldPort = port
                                    port.setDelegate(object : WebExtension.PortDelegate {
                                        override fun onPortMessage(
                                            message: Any,
                                            port: WebExtension.Port
                                        ) {
                                            val obj = message as? JSONObject ?: return
                                            when (obj.optString("type")) {
                                                "blocked" -> {
                                                    val host = obj.optString("host")
                                                        .ifBlank { "tracker" }
                                                    _blockedEvents.tryEmit(host)
                                                }
                                                "media_detected" -> {
                                                    val url = obj.optString("url")
                                                    if (url.isNotBlank()) {
                                                        _detectedMediaEvents.tryEmit(
                                                            DetectedMediaItem(
                                                                url = url,
                                                                mimeType = obj.optString("mimeType", "video/mp4"),
                                                                title = obj.optString("title", "")
                                                            )
                                                        )
                                                    }
                                                }
                                            }
                                        }

                                        override fun onDisconnect(port: WebExtension.Port) {
                                            if (shieldPort == port) {
                                                shieldPort = null
                                            }
                                        }
                                    })
                                    pushExtensionConfig(
                                        latestShieldEnabled,
                                        latestProxyConfig,
                                        latestFingerprintProtection,
                                        latestBackgroundPlayEnabled,
                                        latestBlockShorts
                                    )
                                }
                            },
                            "universal_shield_bridge"
                        )
                        Log.i(TAG, "Built-in shield & proxy extension installed: ${extension?.id}")
                    },
                    { err ->
                        Log.w(TAG, "Built-in shield extension install warning", err)
                    }
                )
        }

        runCatching {
            createdRuntime.webExtensionController
                .ensureBuiltIn(
                    "resource://android/assets/extensions/rabbit_proxy/",
                    "rabbit-proxy@universalbrowser"
                )
                .accept(
                    { ext ->
                        ext?.setMessageDelegate(
                            object : WebExtension.MessageDelegate {
                                override fun onConnect(port: WebExtension.Port) {
                                    rabbitProxyPort = port
                                    port.setDelegate(object : WebExtension.PortDelegate {
                                        override fun onPortMessage(
                                            message: Any,
                                            port: WebExtension.Port
                                        ) = Unit

                                        override fun onDisconnect(port: WebExtension.Port) {
                                            if (rabbitProxyPort == port) {
                                                rabbitProxyPort = null
                                            }
                                        }
                                    })
                                    pushExtensionConfig(
                                        latestShieldEnabled,
                                        latestProxyConfig,
                                        latestFingerprintProtection,
                                        latestBackgroundPlayEnabled,
                                        latestBlockShorts
                                    )
                                }
                            },
                            "rabbitProxy"
                        )
                        Log.i(TAG, "Built-in rabbit_proxy WebExtension installed: ${ext?.id}")
                    },
                    { err ->
                        Log.w(TAG, "Built-in rabbit_proxy extension warning", err)
                    }
                )
        }

        return createdRuntime
    }

    companion object {
        private const val TAG = "UniversalBrowserApp"
    }
}
