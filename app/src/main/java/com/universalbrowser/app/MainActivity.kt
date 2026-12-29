package com.universalbrowser.app

import android.app.PictureInPictureParams
import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import android.util.Rational
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.universalbrowser.app.browser.ActiveWorkspace
import com.universalbrowser.app.browser.BrowserViewModel
import com.universalbrowser.app.data.ThemeMode
import com.universalbrowser.app.ui.BrowserScreen
import com.universalbrowser.app.ui.theme.UniversalBrowserTheme
import com.universalbrowser.app.util.ShortcutHelper

class MainActivity : ComponentActivity() {

    private val viewModel: BrowserViewModel by viewModels()
    private var inPipMode by mutableStateOf(false)
    private var pendingWidgetAction by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        handleLaunchIntent(intent, isInitial = true)

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val systemDark = isSystemInDarkTheme()
            val effectiveDarkTheme = when {
                uiState.isPrivateMode -> true
                uiState.appearanceConfig.themeMode == ThemeMode.LIGHT -> false
                uiState.appearanceConfig.themeMode == ThemeMode.DARK ||
                    uiState.appearanceConfig.themeMode == ThemeMode.AMOLED -> true
                else -> systemDark
            }

            LaunchedEffect(uiState.isPrivateMode) {
                if (uiState.isPrivateMode) {
                    window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
                } else {
                    window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
                }
            }

            LaunchedEffect(
                uiState.appThemeColor,
                uiState.workspace,
                uiState.appearanceConfig.autoAppMode,
                uiState.currentUrl,
                effectiveDarkTheme
            ) {
                val inAppMode = uiState.workspace == ActiveWorkspace.STANDALONE_PWA ||
                    (uiState.appearanceConfig.autoAppMode && uiState.currentUrl.startsWith("http"))
                val tint = runCatching { Color.parseColor(uiState.appThemeColor) }
                    .getOrDefault(-13058568)
                val barColor = if (inAppMode) tint else Color.TRANSPARENT
                @Suppress("DEPRECATION")
                window.statusBarColor = barColor
                @Suppress("DEPRECATION")
                window.navigationBarColor = barColor

                val controller = WindowCompat.getInsetsController(window, window.decorView)
                val lightBars = if (inAppMode) {
                    Color.luminance(tint) > 0.55f
                } else {
                    !effectiveDarkTheme
                }
                controller.isAppearanceLightStatusBars = lightBars
                controller.isAppearanceLightNavigationBars = lightBars
            }

            LaunchedEffect(uiState.isMediaPlaying) {
                updateAutoPipParams(uiState.isMediaPlaying)
            }

            LaunchedEffect(uiState.isFullscreenVideo) {
                val controller = WindowCompat.getInsetsController(window, window.decorView)
                if (uiState.isFullscreenVideo) {
                    controller.systemBarsBehavior =
                        WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                    controller.hide(WindowInsetsCompat.Type.systemBars())
                    requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
                } else {
                    controller.show(WindowInsetsCompat.Type.systemBars())
                    requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                }
            }

            UniversalBrowserTheme(
                accentPreset = uiState.appearanceConfig.accentPreset,
                themeMode = uiState.appearanceConfig.themeMode,
                darkTheme = effectiveDarkTheme
            ) {
                BrowserScreen(
                    viewModel = viewModel,
                    inPipMode = inPipMode,
                    onEnterPip = { triggerPictureInPicture() },
                    widgetAction = pendingWidgetAction,
                    onWidgetActionConsumed = { pendingWidgetAction = null }
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleLaunchIntent(intent, isInitial = false)
    }

    private fun handleLaunchIntent(intent: Intent?, isInitial: Boolean) {
        val widgetAction = intent?.getStringExtra("rabbit_widget_action")
        val widgetAppId = intent?.getStringExtra("rabbit_widget_app_id")
        if (!widgetAction.isNullOrBlank()) {
            when (widgetAction) {
                "new_private_tab" -> viewModel.newTab(isPrivate = true)
                "open_web_app" -> {
                    val app = widgetAppId?.let { id ->
                        viewModel.uiState.value.installedWebApps.firstOrNull { it.id == id }
                    }
                    if (app != null) {
                        viewModel.openWebApp(app)
                    } else {
                        viewModel.goHome()
                    }
                }
                else -> {
                    if (isInitial) viewModel.loadInitialUrlIfNeeded(null, false)
                    pendingWidgetAction = widgetAction
                }
            }
            return
        }

        val standalone = intent?.getBooleanExtra(ShortcutHelper.EXTRA_STANDALONE_PWA, false) == true
        val url = extractUrlFromIntent(intent)
        if (url != null) {
            viewModel.loadInitialUrlIfNeeded(url, standalone)
        } else if (isInitial) {
            viewModel.loadInitialUrlIfNeeded(null, false)
        }
    }

    override fun onUserLeaveHint() {
        super.onUserLeaveHint()
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S &&
            !inPipMode &&
            !isChangingConfigurations &&
            viewModel.uiState.value.isMediaPlaying
        ) {
            triggerPictureInPicture()
        }
    }

    override fun onPictureInPictureModeChanged(
        isInPictureInPictureMode: Boolean,
        newConfig: Configuration
    ) {
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig)
        inPipMode = isInPictureInPictureMode
    }

    private fun updateAutoPipParams(isMediaPlaying: Boolean) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
            isFinishing ||
            isDestroyed ||
            !packageManager.hasSystemFeature(PackageManager.FEATURE_PICTURE_IN_PICTURE)
        ) {
            return
        }
        val params = PictureInPictureParams.Builder()
            .setAspectRatio(Rational(16, 9))
            .setAutoEnterEnabled(isMediaPlaying)
            .build()
        runCatching { setPictureInPictureParams(params) }
    }

    private fun triggerPictureInPicture() {
        if (isFinishing || isDestroyed ||
            !packageManager.hasSystemFeature(PackageManager.FEATURE_PICTURE_IN_PICTURE)
        ) {
            return
        }
        val builder = PictureInPictureParams.Builder()
            .setAspectRatio(Rational(16, 9))
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            builder.setAutoEnterEnabled(viewModel.uiState.value.isMediaPlaying)
        }
        runCatching { enterPictureInPictureMode(builder.build()) }
    }

    private fun extractUrlFromIntent(intent: Intent?): String? {
        val raw = if (intent?.action == Intent.ACTION_VIEW) intent.dataString else null
        return raw?.takeIf {
            it.startsWith("http://", ignoreCase = true) ||
                it.startsWith("https://", ignoreCase = true)
        }
    }
}
