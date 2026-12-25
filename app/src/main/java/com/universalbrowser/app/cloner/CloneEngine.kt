package com.universalbrowser.app.cloner

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.os.Build
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale

enum class CloneEngineType {
    ISOLATED_WEB,
    NATIVE_BLACKBOX
}

interface CloneEngine {
    val engineType: CloneEngineType
    fun isAvailable(): Boolean
    fun statusLabel(): String
}

data class InstalledPhoneApp(
    val appName: String,
    val packageName: String,
    val icon: Drawable?,
    val hasWebApp: Boolean = false
)

object IsolatedWebCloneEngine : CloneEngine {
    override val engineType: CloneEngineType = CloneEngineType.ISOLATED_WEB
    override fun isAvailable(): Boolean = true
    override fun statusLabel(): String = "Isolated Web Engine"

    val quickPresets: List<Pair<String, String>> = listOf(
        "WhatsApp" to "https://web.whatsapp.com",
        "Instagram" to "https://www.instagram.com",
        "Telegram" to "https://web.telegram.org",
        "YouTube" to "https://m.youtube.com",
        "Gmail" to "https://mail.google.com",
        "X" to "https://x.com",
        "Discord" to "https://discord.com/app",
        "Spotify" to "https://open.spotify.com"
    )

    private val packageToWebMap: Map<String, String> = mapOf(
        "com.whatsapp" to "https://web.whatsapp.com",
        "com.whatsapp.w4b" to "https://web.whatsapp.com",
        "com.instagram.android" to "https://www.instagram.com",
        "com.instagram.lite" to "https://www.instagram.com",
        "com.instagram.barcelona" to "https://www.threads.net",
        "org.telegram.messenger" to "https://web.telegram.org",
        "org.thunderdog.challegram" to "https://web.telegram.org",
        "com.google.android.youtube" to "https://m.youtube.com",
        "com.google.android.apps.youtube.music" to "https://music.youtube.com",
        "com.google.android.apps.youtube.creator" to "https://studio.youtube.com",
        "com.spotify.music" to "https://open.spotify.com",
        "com.facebook.katana" to "https://m.facebook.com",
        "com.facebook.lite" to "https://m.facebook.com",
        "com.facebook.orca" to "https://www.messenger.com",
        "com.facebook.mlite" to "https://www.messenger.com",
        "com.twitter.android" to "https://x.com",
        "com.reddit.frontpage" to "https://www.reddit.com",
        "com.discord" to "https://discord.com/app",
        "com.zhiliaoapp.musically" to "https://www.tiktok.com",
        "com.ss.android.ugc.trill" to "https://www.tiktok.com",
        "com.linkedin.android" to "https://www.linkedin.com",
        "com.google.android.gm" to "https://mail.google.com",
        "com.google.android.apps.docs" to "https://drive.google.com",
        "com.google.android.apps.docs.editors.docs" to "https://docs.google.com",
        "com.google.android.apps.docs.editors.sheets" to "https://sheets.google.com",
        "com.google.android.calendar" to "https://calendar.google.com",
        "com.google.android.apps.maps" to "https://maps.google.com",
        "com.google.android.apps.photos" to "https://photos.google.com",
        "notion.id" to "https://www.notion.so",
        "com.github.android" to "https://github.com",
        "com.pinterest" to "https://www.pinterest.com",
        "com.snapchat.android" to "https://web.snapchat.com",
        "tv.twitch.android.app" to "https://www.twitch.tv",
        "com.netflix.mediaclient" to "https://www.netflix.com",
        "com.amazon.avod.thirdpartyclient" to "https://www.primevideo.com",
        "in.startv.hotstar" to "https://www.hotstar.com",
        "com.openai.chatgpt" to "https://chatgpt.com",
        "com.anthropic.claude" to "https://claude.ai",
        "com.google.android.apps.bard" to "https://gemini.google.com",
        "ai.perplexity.app.android" to "https://www.perplexity.ai",
        "com.microsoft.teams" to "https://teams.microsoft.com",
        "com.microsoft.office.outlook" to "https://outlook.live.com",
        "com.Slack" to "https://app.slack.com",
        "com.slack" to "https://app.slack.com",
        "us.zoom.videomeetings" to "https://app.zoom.us",
        "com.canva.editor" to "https://www.canva.com",
        "com.figma.mirror" to "https://www.figma.com",
        "com.trello" to "https://trello.com",
        "com.paypal.android.p2pmobile" to "https://www.paypal.com",
        "com.amazon.mShop.android.shopping" to "https://www.amazon.com",
        "com.flipkart.android" to "https://www.flipkart.com"
    )

    fun hasDirectWebApp(packageName: String): Boolean = packageToWebMap.containsKey(packageName)

    fun resolveWebUrl(packageName: String, fallbackName: String): String {
        packageToWebMap[packageName]?.let { return it }
        val clean = fallbackName.lowercase(Locale.ROOT).replace(Regex("[^a-z0-9]"), "")
        return if (clean.isNotBlank()) "https://www.google.com/search?q=$clean" else "https://www.google.com"
    }

    suspend fun queryLaunchableApps(context: Context): List<InstalledPhoneApp> =
        withContext(Dispatchers.IO) {
            val pm = context.packageManager
            val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
            val resolved = runCatching {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    pm.queryIntentActivities(
                        intent,
                        PackageManager.ResolveInfoFlags.of(PackageManager.MATCH_ALL.toLong())
                    )
                } else {
                    @Suppress("DEPRECATION")
                    pm.queryIntentActivities(intent, PackageManager.MATCH_ALL)
                }
            }.getOrDefault(emptyList())

            resolved.mapNotNull { info ->
                val pkg = info.activityInfo?.packageName ?: return@mapNotNull null
                if (pkg == context.packageName) return@mapNotNull null
                val label = runCatching { info.loadLabel(pm).toString().trim() }
                    .getOrDefault(pkg)
                    .ifBlank { pkg }
                val icon = runCatching { info.loadIcon(pm) }.getOrNull()
                InstalledPhoneApp(
                    appName = label,
                    packageName = pkg,
                    icon = icon,
                    hasWebApp = hasDirectWebApp(pkg)
                )
            }
                .distinctBy { it.packageName }
                .sortedWith(
                    compareByDescending<InstalledPhoneApp> { it.hasWebApp }
                        .thenBy { it.appName.lowercase(Locale.ROOT) }
                )
        }
}

object NativeVirtualAppEngine : CloneEngine {
    override val engineType: CloneEngineType = CloneEngineType.NATIVE_BLACKBOX

    private val coreClass: Class<*>? by lazy {
        runCatching { Class.forName("top.niunaijun.blackbox.BlackBoxCore") }.getOrNull()
    }

    override fun isAvailable(): Boolean = coreClass != null

    override fun statusLabel(): String =
        if (isAvailable()) "Native + Web Engine" else "Isolated Web Engine"

    fun installAndLaunch(packageName: String, userId: Int): Boolean {
        val cls = coreClass ?: return false
        return runCatching {
            val instance = cls.getMethod("get").invoke(null) ?: return false
            cls.getMethod("installPackageAsUser", String::class.java, Int::class.javaPrimitiveType)
                .invoke(instance, packageName, userId)
            cls.getMethod("launchApk", String::class.java, Int::class.javaPrimitiveType)
                .invoke(instance, packageName, userId)
            true
        }.getOrDefault(false)
    }
}
