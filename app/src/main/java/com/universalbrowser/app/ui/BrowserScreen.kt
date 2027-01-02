package com.universalbrowser.app.ui

import android.app.Activity
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import com.universalbrowser.app.core.icons.RealSiteIcon
import com.universalbrowser.app.ui.designsystem.AnimatedLoadingBar
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import androidx.compose.foundation.background
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import kotlinx.coroutines.delay
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ketch.Status
import com.universalbrowser.app.browser.ActiveWorkspace
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.browser.BrowserViewModel
import com.universalbrowser.app.browser.CloneTabSummary
import com.universalbrowser.app.browser.PendingDialog
import com.universalbrowser.app.browser.SuiteApp
import com.universalbrowser.app.browser.TabUiSummary
import com.universalbrowser.app.data.AccentPreset
import com.universalbrowser.app.data.AppearanceConfig
import com.universalbrowser.app.data.Bookmark
import com.universalbrowser.app.data.ClonedApp
import com.universalbrowser.app.data.DownloadRecord
import com.universalbrowser.app.data.FreeProxyNode
import com.universalbrowser.app.data.HistoryItem
import com.universalbrowser.app.data.InstalledWebApp
import com.universalbrowser.app.data.ProxyConfig
import com.universalbrowser.app.data.SearchEngine
import com.universalbrowser.app.data.SocialPlatform
import com.universalbrowser.app.data.ThemeMode
import com.universalbrowser.app.data.UrlBarStyle
import com.universalbrowser.app.data.WallpaperPreset
import com.universalbrowser.app.ui.apps.AppsRootScreen
import com.universalbrowser.app.ui.cloner.RabbitClonerScreen
import com.universalbrowser.app.ui.library.LibraryRootScreen
import com.universalbrowser.app.ui.more.MoreRootScreen
import com.universalbrowser.app.ui.shell.AppsSegment
import com.universalbrowser.app.ui.shell.LibrarySegment
import com.universalbrowser.app.ui.shell.SuiteBottomNavBar
import com.universalbrowser.app.ui.shell.SuiteDestination
import com.universalbrowser.app.ui.music.RabbitMusicScreen
import com.universalbrowser.app.ui.theme.RabbitShapes
import com.universalbrowser.app.ui.tour.FeatureTourOverlay
import com.universalbrowser.app.ui.tour.FeatureTourPrefs
import com.universalbrowser.app.ui.video.RabbitVideoScreen
import com.universalbrowser.app.util.AppUpdater
import com.universalbrowser.app.util.LiveDownloadTask
import com.universalbrowser.app.util.MediaDownloadTask
import com.universalbrowser.app.util.RabbitMediaKind
import com.universalbrowser.app.util.ShareHelper
import com.universalbrowser.app.util.ShortcutHelper
import com.universalbrowser.app.util.UrlUtils
import com.universalbrowser.app.util.YouTubeStreamExtractor
import com.universalbrowser.embedded.EmbeddedAppRoot
import kotlinx.coroutines.launch
import org.mozilla.geckoview.GeckoView
import org.videolan.libvlc.util.VLCVideoLayout
import java.util.Locale

private enum class ActiveSheet {
    NONE,
    TABS,
    SHIELDS,
    PROXY,
    HISTORY,
    BOOKMARKS,
    SEARCH_ENGINE,
    DOWNLOADS,
    SLEEP_TIMER,
    APPS_HUB,
    APPEARANCE,
    PLAYLIST_HUB,
    LOCAL_MUSIC,
    MENU,
    SUITE_SWITCHER
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowserScreen(
    viewModel: BrowserViewModel,
    inPipMode: Boolean,
    onEnterPip: () -> Unit,
    widgetAction: String? = null,
    onWidgetActionConsumed: () -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var activeSheet by remember { mutableStateOf(ActiveSheet.NONE) }
    var activeDestination by remember { mutableStateOf(SuiteDestination.BROWSE) }
    var librarySegment by remember { mutableStateOf(LibrarySegment.MUSIC) }
    var appsSegment by remember { mutableStateOf(AppsSegment.WEB_APPS) }
    var addressInput by remember { mutableStateOf("") }
    var showTour by remember { mutableStateOf(!FeatureTourPrefs.isCompleted(context)) }
    var pendingWgConf by remember { mutableStateOf<String?>(null) }
    val lifecycleOwner = LocalLifecycleOwner.current
    var availableUpdate by remember { mutableStateOf<AppUpdater.Release?>(null) }
    var updateDownloadState by remember { mutableStateOf(AppUpdater.DownloadState()) }
    var autoStartedVersionCode by remember { mutableStateOf<Int?>(null) }

    val startForceDownload: (AppUpdater.Release) -> Unit = { rel ->
        val act = with(AppUpdater) { context.findActivity() }
        if (act != null) {
            AppUpdater.downloadAndInstall(act, rel, scope) { state ->
                updateDownloadState = state
            }
        } else {
            Toast.makeText(context, "Unable to launch updater", Toast.LENGTH_SHORT).show()
        }
    }

    val triggerManualUpdateCheck: () -> Unit = {
        scope.launch {
            Toast.makeText(context, "Checking for updates…", Toast.LENGTH_SHORT).show()
            when (val res = AppUpdater.check(context)) {
                is AppUpdater.CheckResult.Available -> {
                    availableUpdate = res.release
                }
                is AppUpdater.CheckResult.UpToDate -> {
                    Toast.makeText(context, "You are on the latest version", Toast.LENGTH_SHORT).show()
                }
                is AppUpdater.CheckResult.Failed -> {
                    Toast.makeText(context, "Update check failed: ${res.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // Immediate check on launch + periodic background check every 5 minutes anywhere in the app
    LaunchedEffect(Unit) {
        while (true) {
            if (availableUpdate == null) {
                when (val res = AppUpdater.check(context)) {
                    is AppUpdater.CheckResult.Available -> availableUpdate = res.release
                    else -> Unit
                }
            }
            delay(5 * 60_000L)
        }
    }

    // Re-check every time app returns to foreground, and auto-resume download after permission grant
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val currentRel = availableUpdate
                val readyUri = updateDownloadState.readyToInstallUri
                if (currentRel != null && updateDownloadState.needsInstallPermission && AppUpdater.canInstallPackages(context)) {
                    if (readyUri != null) {
                        updateDownloadState = updateDownloadState.copy(
                            needsInstallPermission = false,
                            statusText = "Launching installer…"
                        )
                        AppUpdater.installApk(context, readyUri)
                    } else {
                        startForceDownload(currentRel)
                    }
                } else if (currentRel == null) {
                    scope.launch {
                        when (val res = AppUpdater.check(context)) {
                            is AppUpdater.CheckResult.Available -> availableUpdate = res.release
                            else -> Unit
                        }
                    }
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // Automatically download forced updates in the background immediately upon detection
    LaunchedEffect(availableUpdate?.versionCode) {
        val rel = availableUpdate ?: return@LaunchedEffect
        if (rel.forceUpdate && autoStartedVersionCode != rel.versionCode) {
            autoStartedVersionCode = rel.versionCode
            startForceDownload(rel)
        }
    }

    val vpnPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { res ->
        val conf = pendingWgConf
        pendingWgConf = null
        if (res.resultCode == Activity.RESULT_OK && !conf.isNullOrBlank()) {
            viewModel.connectWireGuard(conf)
        }
    }

    val csvPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            val count = viewModel.importCsvFromUri(uri)
            Toast.makeText(context, "Imported $count playlist items", Toast.LENGTH_SHORT).show()
        }
    }

    val localVideoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.playVlcUri(uri, uri.lastPathSegment ?: "Local Media")
        }
    }

    val isHome = UrlUtils.isHomeUrl(uiState.currentUrl)
    LaunchedEffect(uiState.currentUrl) {
        addressInput = if (isHome) "" else uiState.currentUrl
    }

    LaunchedEffect(widgetAction) {
        when (widgetAction) {
            "open_proxy", "open_vpn", "toggle_vpn" -> {
                activeDestination = SuiteDestination.MORE
                activeSheet = ActiveSheet.PROXY
                onWidgetActionConsumed()
            }
            "open_downloads" -> {
                activeDestination = SuiteDestination.LIBRARY
                librarySegment = LibrarySegment.DOWNLOADS
                onWidgetActionConsumed()
            }
            "focus_search" -> {
                activeDestination = SuiteDestination.BROWSE
                viewModel.setSuiteApp(SuiteApp.BROWSER)
                viewModel.goHome()
                onWidgetActionConsumed()
            }
            null -> Unit
            else -> onWidgetActionConsumed()
        }
    }

    val hasInAppBackAction = activeSheet != ActiveSheet.NONE ||
        uiState.findInPageQuery != null ||
        uiState.workspace != ActiveWorkspace.BROWSER ||
        activeDestination != SuiteDestination.BROWSE ||
        uiState.activeSuiteApp != SuiteApp.BROWSER ||
        uiState.canGoBack ||
        !isHome

    BackHandler(enabled = !inPipMode && hasInAppBackAction) {
        when {
            activeSheet != ActiveSheet.NONE -> activeSheet = ActiveSheet.NONE
            uiState.findInPageQuery != null -> viewModel.closeFindInPage()
            uiState.workspace == ActiveWorkspace.VLC_PLAYER -> {
                viewModel.stopVlc()
                viewModel.returnToBrowser()
            }
            uiState.workspace == ActiveWorkspace.EMBEDDED_NATIVE_APP -> viewModel.returnToBrowser()
            uiState.workspace == ActiveWorkspace.STANDALONE_PWA -> viewModel.returnToBrowser()
            activeDestination != SuiteDestination.BROWSE -> {
                activeDestination = SuiteDestination.BROWSE
                viewModel.setSuiteApp(SuiteApp.BROWSER)
            }
            uiState.activeSuiteApp != SuiteApp.BROWSER -> viewModel.setSuiteApp(SuiteApp.BROWSER)
            uiState.canGoBack -> viewModel.goBack()
            !isHome -> viewModel.goHome()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AuroraBackground(
            wallpaperPreset = uiState.appearanceConfig.wallpaperPreset,
            accentPreset = uiState.appearanceConfig.accentPreset,
            isPrivateMode = uiState.isPrivateMode,
            reduceMotion = uiState.appearanceConfig.reduceMotion
        )

        when {
            uiState.workspace == ActiveWorkspace.EMBEDDED_NATIVE_APP -> {
                EmbeddedAppRoot(
                    onExitToBrowser = { viewModel.returnToBrowser() },
                    onOpenUrlInBrowser = { url -> viewModel.returnToBrowser(url) }
                )
            }
            uiState.workspace == ActiveWorkspace.VLC_PLAYER -> {
                VlcPlayerWorkspace(
                    uiState = uiState,
                    viewModel = viewModel,
                    onExit = {
                        viewModel.stopVlc()
                        viewModel.returnToBrowser()
                    }
                )
            }
            else -> {
                // Unified v7 4-Destination Shell (Browse, Library, Apps, More) + Standalone PWA
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .then(if (inPipMode || uiState.isFullscreenVideo) Modifier else Modifier.statusBarsPadding().navigationBarsPadding())
                ) {
                    val isStandalone = uiState.workspace == ActiveWorkspace.STANDALONE_PWA
                    val navTarget = if (isStandalone) SuiteDestination.BROWSE else activeDestination
                    AnimatedContent(
                        targetState = navTarget,
                        transitionSpec = {
                            if (uiState.appearanceConfig.reduceMotion) {
                                fadeIn(tween(1)) togetherWith fadeOut(tween(1))
                            } else {
                                fadeIn(tween(210)) togetherWith fadeOut(tween(150))
                            }
                        },
                        label = "suiteDestinationTransition",
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    ) { dest ->
                        when {
                            isStandalone || dest == SuiteDestination.BROWSE -> {
                                Column(modifier = Modifier.fillMaxSize()) {
                                    if (!inPipMode && !uiState.isFullscreenVideo) {
                                        if (isStandalone) {
                                            NativeAppTopBar(
                                                uiState = uiState,
                                                onBackToBrowser = { viewModel.returnToBrowser() },
                                                onReload = { viewModel.reloadOrStop() },
                                                onOpenMenu = { activeSheet = ActiveSheet.MENU }
                                            )
                                        } else {
                                            BrowserTopBar(
                                                uiState = uiState,
                                                isHome = isHome,
                                                addressInput = addressInput,
                                                onAddressChange = { addressInput = it },
                                                onSubmitAddress = { viewModel.loadInput(addressInput) },
                                                onBack = { viewModel.goBack() },
                                                onForward = { viewModel.goForward() },
                                                onReloadOrStop = { viewModel.reloadOrStop() },
                                                onOpenTabs = { activeSheet = ActiveSheet.TABS },
                                                onOpenShields = { activeSheet = ActiveSheet.SHIELDS },
                                                onOpenMenu = { activeSheet = ActiveSheet.MENU }
                                            )
                                        }

                                        if (uiState.isLoading && !isHome) {
                                            AnimatedLoadingBar(
                                                progress = (uiState.progress / 100f).coerceIn(0f, 1f),
                                                accentColor = uiState.appearanceConfig.accentPreset.primary,
                                                height = 3.dp
                                            )
                                        }

                                        if (uiState.cloneTabs.isNotEmpty() && isStandalone) {
                                            CloneTabsBar(
                                                tabs = uiState.cloneTabs,
                                                onSelectTab = { viewModel.switchTab(it) },
                                                onCloseTab = { viewModel.closeTab(it) }
                                            )
                                        }

                                        uiState.findInPageQuery?.let { query ->
                                            FindInPageBar(
                                                query = query,
                                                matchesCount = uiState.findMatchesCount,
                                                onQueryChange = { viewModel.updateFindInPage(it) },
                                                onPrev = { viewModel.findPrevious() },
                                                onNext = { viewModel.findNext() },
                                                onClose = { viewModel.closeFindInPage() }
                                            )
                                        }
                                    }

                                    Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                                        if (isHome && !isStandalone) {
                                            RabbitHomeDashboard(
                                                uiState = uiState,
                                                onSearchOrUrl = { viewModel.loadInput(it) },
                                                onOpenSearchEnginePicker = { activeSheet = ActiveSheet.SEARCH_ENGINE },
                                                onOpenShields = { activeSheet = ActiveSheet.SHIELDS },
                                                onNewPrivateTab = { viewModel.newTab(isPrivate = true) },
                                                onOpenAppearance = { activeSheet = ActiveSheet.APPEARANCE },
                                                onOpenDownloads = {
                                                    activeDestination = SuiteDestination.LIBRARY
                                                    librarySegment = LibrarySegment.DOWNLOADS
                                                },
                                                onStartTour = { showTour = true },
                                                onOpenMusic = {
                                                    activeDestination = SuiteDestination.LIBRARY
                                                    librarySegment = LibrarySegment.MUSIC
                                                },
                                                onOpenVideo = {
                                                    activeDestination = SuiteDestination.LIBRARY
                                                    librarySegment = LibrarySegment.VIDEO
                                                },
                                                onOpenApps = {
                                                    activeDestination = SuiteDestination.APPS
                                                },
                                                onSwitchTab = { tabId -> viewModel.switchTab(tabId) },
                                                onToggleMiniPlayPause = { viewModel.togglePlayPauseLocalAudio() },
                                                onMiniNextTrack = { viewModel.playNextLocalAudio() }
                                            )
                                        } else {
                                            key(uiState.sessionVersion) {
                                                AndroidView(
                                                    factory = { ctx ->
                                                        GeckoView(ctx).apply {
                                                            setSession(viewModel.geckoSession)
                                                        }
                                                    },
                                                    update = { gv ->
                                                        if (gv.session !== viewModel.geckoSession) {
                                                            runCatching { gv.releaseSession() }
                                                            gv.setSession(viewModel.geckoSession)
                                                        }
                                                    },
                                                    onRelease = { gv ->
                                                        runCatching { gv.releaseSession() }
                                                    },
                                                    modifier = Modifier.fillMaxSize()
                                                )
                                            }
                                        }

                                        if (uiState.showQuickPlaylistDock && !isHome && !inPipMode && !uiState.isFullscreenVideo) {
                                            QuickSortPlaylistDock(
                                                uiState = uiState,
                                                onTapLike = {
                                                    viewModel.tapLikeAndAutoSort()?.let { msg ->
                                                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                                    }
                                                },
                                                onAddToPlaylist = { id ->
                                                    viewModel.addCurrentVideoToSmartPlaylist(id)?.let { msg ->
                                                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                                    }
                                                },
                                                onCycleSpeed = { viewModel.cyclePlaybackSpeed() },
                                                onToggleLoop = { viewModel.toggleMediaLoop() },
                                                onClose = { viewModel.toggleQuickPlaylistDock(false) },
                                                modifier = Modifier
                                                    .align(Alignment.BottomCenter)
                                                    .padding(10.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            dest == SuiteDestination.LIBRARY -> {
                                LibraryRootScreen(
                                    uiState = uiState,
                                    vlcEngine = viewModel.vlcEngine,
                                    selectedSegment = librarySegment,
                                    onSelectSegment = { librarySegment = it },
                                    onScanMusic = { viewModel.scanLocalMusic() },
                                    onPlayTrack = { viewModel.playLocalAudio(it) },
                                    onTogglePlayPause = { viewModel.togglePlayPauseLocalAudio() },
                                    onNextTrack = { viewModel.playNextLocalAudio() },
                                    onPrevTrack = { viewModel.playPrevLocalAudio() },
                                    onStartSleepTimer = { viewModel.setAudioTickTimer(if (it <= 0) null else it) },
                                    onSeekAudio = { viewModel.seekLocalAudio(it) },
                                    onToggleShuffle = { viewModel.toggleAudioShuffle() },
                                    onCycleRepeat = { viewModel.cycleAudioRepeatMode() },
                                    onCycleAudioSpeed = { viewModel.cycleAudioPlaybackSpeed() },
                                    onToggleFavoriteAudio = { viewModel.toggleFavoriteAudio(it) },
                                    onEnterPipMode = onEnterPip,
                                    downloadsContent = {
                                        DownloadsSheetContent(
                                            downloads = uiState.downloads,
                                            liveDownloads = uiState.liveDownloads,
                                            mediaDownloads = uiState.mediaDownloads,
                                            onRemoveRecord = { viewModel.removeDownloadRecord(it.downloadId) },
                                            onPauseKetch = { viewModel.pauseKetchDownload(it) },
                                            onResumeKetch = { viewModel.resumeKetchDownload(it) },
                                            onCancelKetch = { viewModel.cancelKetchDownload(it) },
                                            onRetryKetch = { viewModel.retryKetchDownload(it) },
                                            onDeleteKetch = { viewModel.deleteKetchDownload(it) },
                                            onPauseMedia = { viewModel.pauseMediaDownload(it) },
                                            onResumeMedia = { viewModel.resumeMediaDownload(it) },
                                            onCancelMedia = { viewModel.cancelMediaDownload(it) },
                                            onRetryMedia = { viewModel.retryMediaDownload(it) },
                                            onRemoveMedia = { viewModel.removeMediaDownload(it) },
                                            onDownloadCurrentVideo = { viewModel.downloadCurrentPageMedia(RabbitMediaKind.VIDEO) },
                                            onDownloadCurrentAudio = { viewModel.downloadCurrentPageMedia(RabbitMediaKind.AUDIO) }
                                        )
                                    },
                                    playlistsContent = {
                                        PlaylistHubSheetContent(
                                            uiState = uiState,
                                            onPickCsv = { csvPickerLauncher.launch(arrayOf("text/*", "*/*")) },
                                            onImportUrl = { url -> viewModel.importPlaylistFromUrl(url) },
                                            onDownloadWholePlaylist = { audioOnly, name ->
                                                viewModel.downloadWholePlaylist(audioOnly, name)
                                            },
                                            onSelectPlatform = { p, customId -> viewModel.setPlaylistTargetPlatform(p, customId) },
                                            onPlayTrack = {
                                                viewModel.playPlaylistTrack(it)
                                                activeDestination = SuiteDestination.BROWSE
                                            },
                                            onRemoveTrack = { viewModel.removePlaylistTrack(it) },
                                            onClearAll = { viewModel.clearPlaylist() },
                                            onToggleQuickDock = {
                                                viewModel.toggleQuickPlaylistDock(it)
                                                activeDestination = SuiteDestination.BROWSE
                                            }
                                        )
                                    }
                                )
                            }

                            dest == SuiteDestination.APPS -> {
                                AppsRootScreen(
                                    uiState = uiState,
                                    selectedSegment = appsSegment,
                                    onSelectSegment = { appsSegment = it },
                                    onInstallCurrentPwa = { viewModel.installCurrentPageAsWebApp() },
                                    onAddWebApp = { name, url -> viewModel.installWebApp(name, url) },
                                    onOpenWebApp = { viewModel.openWebApp(it) },
                                    onUninstallWebApp = { viewModel.uninstallWebApp(it) },
                                    onCreateContainer = { name, url, separate ->
                                        viewModel.convertAndLaunchApp(name, url, separate)
                                    },
                                    onLaunchContainer = { viewModel.launchClonedApp(it) },
                                    onRemoveContainer = { viewModel.removeClonedApp(it) },
                                    onRenameContainer = { id, newName -> viewModel.renameClonedApp(id, newName) },
                                    onSwitchRunningTab = {
                                        viewModel.switchTab(it)
                                        activeDestination = SuiteDestination.BROWSE
                                    },
                                    onOpenUrlInBrowser = { url ->
                                        activeDestination = SuiteDestination.BROWSE
                                        viewModel.loadInput(url)
                                    }
                                )
                            }

                            dest == SuiteDestination.MORE -> {
                                MoreRootScreen(
                                    uiState = uiState,
                                    onOpenProxySheet = { activeSheet = ActiveSheet.PROXY },
                                    onOpenQuickNotes = { viewModel.openEmbeddedNativeApp() },
                                    onOpenAppearanceSheet = { activeSheet = ActiveSheet.APPEARANCE },
                                    onOpenSearchEngineSheet = { activeSheet = ActiveSheet.SEARCH_ENGINE },
                                    onToggleShield = { viewModel.toggleShield(it) },
                                    onToggleHttpsOnly = { viewModel.toggleHttpsOnly(it) },
                                    onResetPrivacyStats = { viewModel.resetPrivacyStats() },
                                    onClearBrowsingData = { viewModel.clearAllBrowsingData() },
                                    onReplayOnboarding = { showTour = true },
                                    onCheckUpdates = triggerManualUpdateCheck
                                )
                            }
                        }
                    }

                    if (!inPipMode && !uiState.isFullscreenVideo && !isStandalone) {
                        val activeDlCount = uiState.liveDownloads.count { it.status == Status.PROGRESS || it.status == Status.QUEUED } +
                            uiState.mediaDownloads.count { it.progress in 1..99 }
                        SuiteBottomNavBar(
                            selected = activeDestination,
                            activeDownloadCount = activeDlCount,
                            reduceMotion = uiState.appearanceConfig.reduceMotion,
                            onSelect = { dest ->
                                activeDestination = dest
                                viewModel.setSuiteApp(SuiteApp.BROWSER)
                            }
                        )
                    }
                }
            }
        }

        // Pending GeckoView dialogs (JS alert/confirm/prompt, site permissions, choice picker)
        uiState.pendingDialog?.let { dialog ->
            PendingBrowserDialog(dialog = dialog)
        }

        // Forceful in-app auto-update dialog (non-dismissible when forceUpdate = true)
        availableUpdate?.let { release ->
            AlertDialog(
                onDismissRequest = {
                    if (!release.forceUpdate && !updateDownloadState.isDownloading) {
                        availableUpdate = null
                    }
                },
                properties = DialogProperties(
                    dismissOnBackPress = !release.forceUpdate,
                    dismissOnClickOutside = !release.forceUpdate
                ),
                icon = {
                    Icon(
                        imageVector = Icons.Default.SystemUpdate,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = {
                    Text(if (release.forceUpdate) "Update Required" else "Update Available")
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            if (release.forceUpdate) {
                                "A new version of Universal Rabbit Suite is required and will install automatically."
                            } else {
                                "A new version of Universal Rabbit Suite is ready to install."
                            },
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            "Current: v${AppUpdater.currentVersion(context)} (build ${AppUpdater.currentVersionCode(context)})\n" +
                                "Latest: v${release.version} (build ${release.versionCode})",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (release.notes.isNotBlank()) {
                            Text(
                                release.notes,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        if (updateDownloadState.isDownloading) {
                            LinearProgressIndicator(
                                progress = { updateDownloadState.progressPercent / 100f },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                updateDownloadState.statusText.ifBlank { "Downloading update…" },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        } else if (updateDownloadState.readyToInstallUri != null) {
                            LinearProgressIndicator(
                                progress = { 1f },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                updateDownloadState.statusText.ifBlank { "Download complete. Tap Install Now." },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        } else if (updateDownloadState.errorMessage != null) {
                            Text(
                                updateDownloadState.errorMessage ?: "Download failed",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.error
                            )
                        } else if (updateDownloadState.needsInstallPermission) {
                            Text(
                                updateDownloadState.statusText,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                },
                confirmButton = {
                    val readyUri = updateDownloadState.readyToInstallUri
                    when {
                        readyUri != null && updateDownloadState.needsInstallPermission -> {
                            Button(onClick = {
                                val act = with(AppUpdater) { context.findActivity() }
                                if (act != null && !AppUpdater.canInstallPackages(context)) {
                                    AppUpdater.openInstallPermissionSettings(act)
                                } else {
                                    AppUpdater.installApk(context, readyUri)
                                }
                            }) {
                                Text("Allow & Install")
                            }
                        }
                        readyUri != null -> {
                            Button(onClick = { AppUpdater.installApk(context, readyUri) }) {
                                Text("Install Now")
                            }
                        }
                        updateDownloadState.isDownloading -> {
                            Button(onClick = {}, enabled = false) {
                                Text("Downloading ${updateDownloadState.progressPercent}%")
                            }
                        }
                        updateDownloadState.needsInstallPermission -> {
                            Button(onClick = { startForceDownload(release) }) {
                                Text("Allow & Install")
                            }
                        }
                        updateDownloadState.errorMessage != null -> {
                            Button(onClick = { startForceDownload(release) }) {
                                Text("Retry Update")
                            }
                        }
                        else -> {
                            Button(onClick = { startForceDownload(release) }) {
                                Text("Update Now")
                            }
                        }
                    }
                },
                dismissButton = {
                    if (!release.forceUpdate && !updateDownloadState.isDownloading) {
                        TextButton(onClick = { availableUpdate = null }) {
                            Text("Later")
                        }
                    } else if (updateDownloadState.readyToInstallUri != null) {
                        TextButton(onClick = { availableUpdate = null }) {
                            Text("Close")
                        }
                    }
                }
            )
        }

        // First-launch / replayable feature tour
        FeatureTourOverlay(
            visible = showTour,
            onDismiss = {
                FeatureTourPrefs.markCompleted(context)
                showTour = false
            },
            onFinish = {
                FeatureTourPrefs.markCompleted(context)
                showTour = false
            }
        )
    }

    if (activeSheet != ActiveSheet.NONE) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { activeSheet = ActiveSheet.NONE },
            sheetState = sheetState,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
            contentColor = MaterialTheme.colorScheme.onSurface,
            tonalElevation = 8.dp
        ) {
            when (activeSheet) {
                ActiveSheet.TABS -> TabsSheetContent(
                    tabs = uiState.tabs,
                    activeTabId = uiState.activeTabId,
                    onSelectTab = {
                        viewModel.switchTab(it)
                        activeSheet = ActiveSheet.NONE
                    },
                    onCloseTab = { viewModel.closeTab(it) },
                    onNewTab = { isPrivate ->
                        viewModel.newTab(isPrivate = isPrivate)
                        activeSheet = ActiveSheet.NONE
                    }
                )
                ActiveSheet.SHIELDS -> ShieldsSheetContent(
                    uiState = uiState,
                    onToggleShield = { viewModel.toggleShield(it) },
                    onToggleHttpsOnly = { viewModel.toggleHttpsOnly(it) },
                    onToggleFingerprint = { viewModel.toggleFingerprintProtection(it) },
                    onToggleScripts = { viewModel.toggleBlockScripts(it) },
                    onOpenProxy = { activeSheet = ActiveSheet.PROXY }
                )
                ActiveSheet.PROXY -> ProxySheetContent(
                    initialConfig = uiState.proxyConfig,
                    freeNodes = uiState.freeProxyNodes,
                    isFetchingFree = uiState.isFetchingFreeProxies,
                    statusMessage = uiState.proxyStatusMessage,
                    verifiedIp = uiState.vpnVerifiedIp,
                    verifiedCountry = uiState.vpnVerifiedCountry,
                    latencyMs = uiState.vpnLatencyMs,
                    wireGuardUp = uiState.wireGuardStatus.isUp,
                    onSaveProxy = { viewModel.updateProxyConfig(it) },
                    onClearCredentials = { viewModel.clearProxyCredentials() },
                    onAutoConnectFree = { viewModel.autoConnectFreeProxy() },
                    onConnectFreeNode = { viewModel.connectToFreeProxy(it) },
                    onDisconnect = { viewModel.disconnectProxy() },
                    onConnectWireGuard = { conf ->
                        val intent = viewModel.vpnManager.prepareVpnIntent()
                        if (intent != null) {
                            pendingWgConf = conf
                            vpnPermissionLauncher.launch(intent)
                        } else {
                            viewModel.connectWireGuard(conf)
                        }
                    }
                )
                ActiveSheet.HISTORY -> HistorySheetContent(
                    history = uiState.history,
                    onOpen = {
                        viewModel.loadInput(it.url)
                        activeSheet = ActiveSheet.NONE
                    },
                    onDelete = { viewModel.removeHistoryItem(it.id) },
                    onClearAll = { viewModel.clearHistory() }
                )
                ActiveSheet.BOOKMARKS -> BookmarksSheetContent(
                    bookmarks = uiState.bookmarks,
                    onOpen = {
                        viewModel.loadInput(it.url)
                        activeSheet = ActiveSheet.NONE
                    },
                    onDelete = { viewModel.removeBookmark(it.url) }
                )
                ActiveSheet.SEARCH_ENGINE -> SearchEngineSheetContent(
                    selected = uiState.searchEngine,
                    onSelect = {
                        viewModel.setSearchEngine(it)
                        activeSheet = ActiveSheet.NONE
                    }
                )
                ActiveSheet.DOWNLOADS -> DownloadsSheetContent(
                    downloads = uiState.downloads,
                    liveDownloads = uiState.liveDownloads,
                    mediaDownloads = uiState.mediaDownloads,
                    onRemoveRecord = { viewModel.removeDownloadRecord(it.downloadId) },
                    onPauseKetch = { viewModel.pauseKetchDownload(it) },
                    onResumeKetch = { viewModel.resumeKetchDownload(it) },
                    onCancelKetch = { viewModel.cancelKetchDownload(it) },
                    onRetryKetch = { viewModel.retryKetchDownload(it) },
                    onDeleteKetch = { viewModel.deleteKetchDownload(it) },
                    onPauseMedia = { viewModel.pauseMediaDownload(it) },
                    onResumeMedia = { viewModel.resumeMediaDownload(it) },
                    onCancelMedia = { viewModel.cancelMediaDownload(it) },
                    onRetryMedia = { viewModel.retryMediaDownload(it) },
                    onRemoveMedia = { viewModel.removeMediaDownload(it) },
                    onDownloadCurrentVideo = { viewModel.downloadCurrentPageMedia(RabbitMediaKind.VIDEO) },
                    onDownloadCurrentAudio = { viewModel.downloadCurrentPageMedia(RabbitMediaKind.AUDIO) }
                )
                ActiveSheet.SLEEP_TIMER -> SleepTimerSheetContent(
                    remainingMinutes = uiState.sleepTimerMinutesRemaining,
                    onSelectMinutes = {
                        viewModel.startSleepTimer(it)
                        activeSheet = ActiveSheet.NONE
                    }
                )
                ActiveSheet.APPS_HUB -> AppsHubSheetContent(
                    webApps = uiState.installedWebApps,
                    clonedApps = uiState.clonedApps,
                    currentUrl = uiState.currentUrl,
                    currentTitle = uiState.pageTitle,
                    isSplitScreen = uiState.isSplitScreen,
                    onInstallCurrentPwa = { viewModel.installCurrentPageAsWebApp() },
                    onOpenWebApp = {
                        viewModel.openWebApp(it)
                        activeSheet = ActiveSheet.NONE
                    },
                    onUninstallWebApp = { viewModel.uninstallWebApp(it) },
                    onLaunchClone = {
                        viewModel.launchClonedApp(it)
                        activeSheet = ActiveSheet.NONE
                    },
                    onOpenCloner = {
                        viewModel.setSuiteApp(SuiteApp.CLONER)
                        activeSheet = ActiveSheet.NONE
                    },
                    onOpenEmbeddedApp = {
                        viewModel.openEmbeddedNativeApp()
                        activeSheet = ActiveSheet.NONE
                    },
                    onOpenVlc = {
                        viewModel.openVlcWorkspace()
                        activeSheet = ActiveSheet.NONE
                    },
                    onPickLocalVideo = {
                        localVideoPickerLauncher.launch(arrayOf("video/*", "audio/*"))
                        activeSheet = ActiveSheet.NONE
                    },
                    onToggleSplitScreen = { viewModel.toggleSplitScreen() }
                )
                ActiveSheet.APPEARANCE -> AppearanceSheetContent(
                    config = uiState.appearanceConfig,
                    onUpdate = { viewModel.updateAppearanceConfig(it) },
                    onReset = { viewModel.resetAppearance() }
                )
                ActiveSheet.PLAYLIST_HUB -> PlaylistHubSheetContent(
                    uiState = uiState,
                    onPickCsv = { csvPickerLauncher.launch(arrayOf("text/*", "*/*")) },
                    onImportUrl = { url -> viewModel.importPlaylistFromUrl(url) },
                    onDownloadWholePlaylist = { audioOnly, name ->
                        viewModel.downloadWholePlaylist(audioOnly, name)
                    },
                    onSelectPlatform = { p, customId -> viewModel.setPlaylistTargetPlatform(p, customId) },
                    onPlayTrack = {
                        viewModel.playPlaylistTrack(it)
                        activeSheet = ActiveSheet.NONE
                    },
                    onRemoveTrack = { viewModel.removePlaylistTrack(it) },
                    onClearAll = { viewModel.clearPlaylist() },
                    onToggleQuickDock = {
                        viewModel.toggleQuickPlaylistDock(it)
                        activeSheet = ActiveSheet.NONE
                    }
                )
                ActiveSheet.LOCAL_MUSIC -> LocalMusicSheetContent(
                    uiState = uiState,
                    onScan = { viewModel.scanLocalMusic() },
                    onPlayIndex = { viewModel.playLocalAudio(it) },
                    onPrev = { viewModel.playPrevLocalAudio() },
                    onNext = { viewModel.playNextLocalAudio() },
                    onTogglePlayPause = { viewModel.togglePlayPauseLocalAudio() },
                    onSelectTickTimer = { viewModel.setAudioTickTimer(if (it <= 0) null else it) }
                )
                ActiveSheet.MENU -> BrowserMenuSheetContent(
                    uiState = uiState,
                    onToggleBookmark = { viewModel.toggleBookmark() },
                    onOpenBookmarks = { activeSheet = ActiveSheet.BOOKMARKS },
                    onOpenHistory = { activeSheet = ActiveSheet.HISTORY },
                    onOpenDownloads = { activeSheet = ActiveSheet.DOWNLOADS },
                    onOpenAppsHub = { activeSheet = ActiveSheet.APPS_HUB },
                    onOpenAppearance = { activeSheet = ActiveSheet.APPEARANCE },
                    onOpenPlaylistHub = { activeSheet = ActiveSheet.PLAYLIST_HUB },
                    onOpenLocalMusic = { activeSheet = ActiveSheet.LOCAL_MUSIC },
                    onOpenSleepTimer = { activeSheet = ActiveSheet.SLEEP_TIMER },
                    onOpenFindInPage = {
                        viewModel.openFindInPage()
                        activeSheet = ActiveSheet.NONE
                    },
                    onToggleDesktopMode = {
                        viewModel.toggleDesktopMode()
                        activeSheet = ActiveSheet.NONE
                    },
                    onToggleReaderMode = {
                        viewModel.toggleReaderMode()
                        activeSheet = ActiveSheet.NONE
                    },
                    onToggleBackgroundPlay = { viewModel.toggleBackgroundPlay(it) },
                    onToggleBlockShorts = { viewModel.toggleBlockShorts(it) },
                    onPlayYouTubeInVlc = {
                        viewModel.playCurrentYouTubeAdFreeInVlc()
                        activeSheet = ActiveSheet.NONE
                    },
                    onDownloadYouTube = { audioOnly ->
                        viewModel.downloadCurrentYouTube(audioOnly)
                        activeSheet = ActiveSheet.NONE
                    },
                    onShare = {
                        ShareHelper.sharePage(context, uiState.pageTitle, uiState.currentUrl)
                        activeSheet = ActiveSheet.NONE
                    },
                    onPinToHome = {
                        ShortcutHelper.addToHomeScreen(context, uiState.pageTitle, uiState.currentUrl)
                        activeSheet = ActiveSheet.NONE
                    },
                    onCheckUpdates = {
                        activeSheet = ActiveSheet.NONE
                        triggerManualUpdateCheck()
                    },
                    onReplayTour = {
                        activeSheet = ActiveSheet.NONE
                        showTour = true
                    },
                    onClearData = {
                        viewModel.clearAllBrowsingData()
                        Toast.makeText(context, "Browsing data cleared", Toast.LENGTH_SHORT).show()
                        activeSheet = ActiveSheet.NONE
                    }
                )
                ActiveSheet.SUITE_SWITCHER -> SuiteSwitcherSheetContent(
                    active = uiState.activeSuiteApp,
                    onSelect = { app ->
                        viewModel.setSuiteApp(app)
                        activeSheet = ActiveSheet.NONE
                    },
                    onOpenVlc = {
                        viewModel.openVlcWorkspace()
                        activeSheet = ActiveSheet.NONE
                    },
                    onOpenEmbedded = {
                        viewModel.openEmbeddedNativeApp()
                        activeSheet = ActiveSheet.NONE
                    }
                )
                ActiveSheet.NONE -> Unit
            }
        }
    }
}

@Composable
fun AuroraBackground(
    wallpaperPreset: WallpaperPreset,
    accentPreset: AccentPreset,
    isPrivateMode: Boolean,
    reduceMotion: Boolean,
    modifier: Modifier = Modifier
) {
    val baseBg = MaterialTheme.colorScheme.background
    val pulse = if (!reduceMotion) {
        val transition = rememberInfiniteTransition(label = "spatialAurora")
        val a by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 6500, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "auroraShift"
        )
        a
    } else {
        0.5f
    }

    val orb1Color = when {
        isPrivateMode -> Color(0xFF7C3AED)
        wallpaperPreset == WallpaperPreset.MIDNIGHT_OLED -> Color(0xFF271810)
        wallpaperPreset == WallpaperPreset.NEBULA_GLOW -> Color(0xFF6366F1)
        wallpaperPreset == WallpaperPreset.MINIMAL_SLATE -> accentPreset.primary.copy(alpha = 0.45f)
        else -> Color(0xFFE56724)
    }
    val orb2Color = when {
        isPrivateMode -> Color(0xFF9333EA)
        wallpaperPreset == WallpaperPreset.MIDNIGHT_OLED -> Color(0xFF1F140E)
        wallpaperPreset == WallpaperPreset.NEBULA_GLOW -> Color(0xFF0EA5E9)
        wallpaperPreset == WallpaperPreset.MINIMAL_SLATE -> accentPreset.secondary.copy(alpha = 0.30f)
        else -> Color(0xFFC9551B)
    }
    val topAlpha = if (wallpaperPreset == WallpaperPreset.MIDNIGHT_OLED) 0.14f else 0.28f + (pulse * 0.08f)
    val botAlpha = if (wallpaperPreset == WallpaperPreset.MIDNIGHT_OLED) 0.12f else 0.22f + ((1f - pulse) * 0.06f)

    Box(modifier = modifier.fillMaxSize().background(baseBg)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            // Warm flagship atmospheric glow at top edge
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(orb1Color.copy(alpha = topAlpha), Color.Transparent),
                    center = Offset(w * (0.36f + pulse * 0.10f), h * 0.04f),
                    radius = w * 0.92f
                ),
                radius = w * 0.92f,
                center = Offset(w * (0.36f + pulse * 0.10f), h * 0.04f)
            )
            // Soft warm ember glow behind bottom floating dock
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(orb2Color.copy(alpha = botAlpha), Color.Transparent),
                    center = Offset(w * (0.52f - pulse * 0.06f), h * 0.96f),
                    radius = w * 0.88f
                ),
                radius = w * 0.88f,
                center = Offset(w * (0.52f - pulse * 0.06f), h * 0.96f)
            )
        }
    }
}

@Composable
private fun BrowserTopBar(
    uiState: BrowserUiState,
    isHome: Boolean,
    addressInput: String,
    onAddressChange: (String) -> Unit,
    onSubmitAddress: () -> Unit,
    onBack: () -> Unit,
    onForward: () -> Unit,
    onReloadOrStop: () -> Unit,
    onOpenTabs: () -> Unit,
    onOpenShields: () -> Unit,
    onOpenMenu: () -> Unit
) {
    val accent = MaterialTheme.colorScheme.primary
    val compact = uiState.appearanceConfig.urlBarStyle == UrlBarStyle.COMPACT

    if (isHome) {
        // Flagship Obsidian Status Bar on Home (Shields pill + compact Tabs & Menu orb)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.80f),
                border = BorderStroke(
                    1.dp,
                    Brush.verticalGradient(
                        listOf(Color.White.copy(alpha = 0.14f), Color.White.copy(alpha = 0.04f))
                    )
                ),
                modifier = Modifier.clickable(onClick = onOpenShields)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = "Shields",
                        tint = if (uiState.shieldEnabled) Color(0xFF22C55E) else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = if (uiState.shieldEnabled) "Shields · ${uiState.privacyStats.totalTrackersBlocked}" else "Shields Off",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (uiState.tabs.size > 1) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.80f),
                        border = BorderStroke(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = 0.14f), Color.White.copy(alpha = 0.04f))
                            )
                        ),
                        modifier = Modifier.clickable(onClick = onOpenTabs)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "${uiState.tabs.size.coerceAtMost(99)}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = accent
                            )
                            Text(
                                text = "Tabs",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.80f),
                    border = BorderStroke(
                        1.dp,
                        Brush.verticalGradient(
                            listOf(Color.White.copy(alpha = 0.14f), Color.White.copy(alpha = 0.04f))
                        )
                    ),
                    modifier = Modifier
                        .size(34.dp)
                        .clickable(onClick = onOpenMenu)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu",
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
        return
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = if (compact) 4.dp else 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (uiState.canGoBack) {
            IconButton(onClick = onBack, modifier = Modifier.size(48.dp)) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(20.dp))
            }
        }
        if (uiState.canGoForward) {
            IconButton(onClick = onForward, modifier = Modifier.size(48.dp)) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Forward", modifier = Modifier.size(20.dp))
            }
        }
        Surface(
            modifier = Modifier.weight(1f),
            shape = if (compact) RoundedCornerShape(16.dp) else RabbitShapes.field,
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
            border = BorderStroke(
                1.dp,
                Brush.linearGradient(
                    listOf(
                        (if (uiState.isPrivateMode) Color(0xFF8B5CF6) else accent).copy(alpha = 0.55f),
                        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )
                )
            )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (uiState.isPrivateMode) Icons.Default.VisibilityOff
                    else if (uiState.isSecure) Icons.Default.Lock
                    else Icons.Default.Search,
                    contentDescription = null,
                    tint = if (uiState.isPrivateMode) Color(0xFFA78BFA)
                    else if (uiState.isSecure) Color(0xFF10B981)
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(17.dp)
                )
                TextField(
                    value = addressInput,
                    onValueChange = onAddressChange,
                    placeholder = {
                        Text(
                            if (uiState.isPrivateMode) "Search privately…" else "Search or enter URL",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                    keyboardActions = KeyboardActions(onGo = { onSubmitAddress() })
                )
                IconButton(onClick = onReloadOrStop, modifier = Modifier.size(48.dp)) {
                    Icon(
                        imageVector = if (uiState.isLoading) Icons.Default.Close else Icons.Default.Refresh,
                        contentDescription = "Reload",
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
        Spacer(Modifier.width(4.dp))
        IconButton(onClick = onOpenShields, modifier = Modifier.size(48.dp)) {
            Icon(
                imageVector = Icons.Default.Shield,
                contentDescription = "Shields",
                tint = if (uiState.shieldEnabled) Color(0xFF10B981) else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.55f)),
            modifier = Modifier
                .padding(horizontal = 2.dp)
                .size(30.dp)
                .clickable(onClick = onOpenTabs)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = uiState.tabs.size.coerceAtMost(99).toString(),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = accent
                )
            }
        }
        IconButton(onClick = onOpenMenu, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", modifier = Modifier.size(20.dp))
        }
    }
}

@Composable
private fun NativeAppTopBar(
    uiState: BrowserUiState,
    onBackToBrowser: () -> Unit,
    onReload: () -> Unit,
    onOpenMenu: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackToBrowser) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back to Browser")
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(uiState.pageTitle, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.SemiBold)
            Text(
                UrlUtils.displayHost(uiState.currentUrl),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        IconButton(onClick = onReload) { Icon(Icons.Default.Refresh, "Reload") }
        IconButton(onClick = onOpenMenu) { Icon(Icons.Default.Menu, "Menu") }
    }
}

@Composable
private fun CloneTabsBar(
    tabs: List<CloneTabSummary>,
    onSelectTab: (String) -> Unit,
    onCloseTab: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 10.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        tabs.forEach { tab ->
            FilterChip(
                selected = tab.isActive,
                onClick = { onSelectTab(tab.tabId) },
                label = { Text(tab.name, maxLines = 1) },
                trailingIcon = {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Close",
                        modifier = Modifier.size(14.dp).clickable { onCloseTab(tab.tabId) }
                    )
                }
            )
        }
    }
}

@Composable
private fun FindInPageBar(
    query: String,
    matchesCount: Int,
    onQueryChange: (String) -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onClose: () -> Unit
) {
    Surface(tonalElevation = 4.dp, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = { Text("Find in page…") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(6.dp))
            Text("$matchesCount", style = MaterialTheme.typography.labelMedium)
            IconButton(onClick = onPrev) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Previous") }
            IconButton(onClick = onNext) { Icon(Icons.AutoMirrored.Filled.ArrowForward, "Next") }
            IconButton(onClick = onClose) { Icon(Icons.Default.Close, "Close") }
        }
    }
}

@Composable
private fun BrowserBottomBar(
    isHome: Boolean,
    isProxyEnabled: Boolean,
    canGoBack: Boolean,
    canGoForward: Boolean,
    tabCount: Int,
    onBack: () -> Unit,
    onForward: () -> Unit,
    onHome: () -> Unit,
    onOpenProxy: () -> Unit,
    onOpenTabs: () -> Unit,
    onOpenSuiteSwitcher: () -> Unit
) {
    Surface(
        tonalElevation = 3.dp,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, enabled = canGoBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
            }
            IconButton(onClick = onForward, enabled = canGoForward) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, "Forward")
            }
            IconButton(onClick = onHome) {
                Icon(
                    Icons.Default.Home,
                    "Home",
                    tint = if (isHome) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
            }
            IconButton(onClick = onOpenProxy) {
                Icon(
                    Icons.Default.VpnKey,
                    "VPN / Proxy",
                    tint = if (isProxyEnabled) Color(0xFF10B981) else MaterialTheme.colorScheme.onSurface
                )
            }
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onOpenTabs)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tabCount.coerceAtMost(99).toString(),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            IconButton(onClick = onOpenSuiteSwitcher) {
                Icon(Icons.Default.Apps, "Suite Apps")
            }
        }
    }
}

@Composable
private fun PendingBrowserDialog(dialog: PendingDialog) {
    when (dialog) {
        is PendingDialog.SitePermission -> AlertDialog(
            onDismissRequest = { dialog.onResolve(false) },
            title = { Text(dialog.title) },
            text = { Text(dialog.message) },
            confirmButton = { Button(onClick = { dialog.onResolve(true) }) { Text("Allow") } },
            dismissButton = { TextButton(onClick = { dialog.onResolve(false) }) { Text("Block") } }
        )
        is PendingDialog.JsAlert -> AlertDialog(
            onDismissRequest = dialog.onDismiss,
            title = { Text(dialog.title) },
            text = { Text(dialog.message) },
            confirmButton = { Button(onClick = dialog.onDismiss) { Text("OK") } }
        )
        is PendingDialog.JsConfirm -> AlertDialog(
            onDismissRequest = { dialog.onResult(false) },
            title = { Text(dialog.title) },
            text = { Text(dialog.message) },
            confirmButton = { Button(onClick = { dialog.onResult(true) }) { Text("OK") } },
            dismissButton = { TextButton(onClick = { dialog.onResult(false) }) { Text("Cancel") } }
        )
        is PendingDialog.JsPrompt -> {
            var input by remember(dialog) { mutableStateOf(dialog.defaultValue) }
            AlertDialog(
                onDismissRequest = { dialog.onResult(null) },
                title = { Text(dialog.title) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(dialog.message)
                        OutlinedTextField(value = input, onValueChange = { input = it }, singleLine = true)
                    }
                },
                confirmButton = { Button(onClick = { dialog.onResult(input) }) { Text("OK") } },
                dismissButton = { TextButton(onClick = { dialog.onResult(null) }) { Text("Cancel") } }
            )
        }
        is PendingDialog.ChoiceDialog -> AlertDialog(
            onDismissRequest = dialog.onCancel,
            title = { Text(dialog.title) },
            text = {
                LazyColumn(modifier = Modifier.height(220.dp)) {
                    itemsIndexed(dialog.items) { idx, label ->
                        Text(
                            text = label,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { dialog.onSelect(idx) }
                                .padding(vertical = 12.dp, horizontal = 8.dp)
                        )
                    }
                }
            },
            confirmButton = { TextButton(onClick = dialog.onCancel) { Text("Cancel") } }
        )
    }
}

@Composable
private fun TabsSheetContent(
    tabs: List<TabUiSummary>,
    activeTabId: String,
    onSelectTab: (String) -> Unit,
    onCloseTab: (String) -> Unit,
    onNewTab: (Boolean) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("Open Tabs", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                Text("${tabs.size} active", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { onNewTab(true) }, shape = RoundedCornerShape(14.dp)) {
                    Icon(Icons.Default.VisibilityOff, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Private")
                }
                Button(onClick = { onNewTab(false) }, shape = RoundedCornerShape(14.dp)) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("New Tab")
                }
            }
        }
        val regularTabs = tabs.filterNot { it.isPrivate }
        val privateTabs = tabs.filter { it.isPrivate }
        LazyColumn(modifier = Modifier.height(340.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (privateTabs.isNotEmpty()) {
                item {
                    Text(
                        "PRIVATE TABS (${privateTabs.size})",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFA78BFA)
                    )
                }
                items(privateTabs, key = { it.id }) { tab ->
                    RabbitPressCard(
                        onClick = { onSelectTab(tab.id) },
                        selected = tab.id == activeTabId,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.VisibilityOff, "Private tab", modifier = Modifier.size(22.dp), tint = Color(0xFFA78BFA))
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(tab.title.ifBlank { "Private Tab" }, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Bold)
                                Text(UrlUtils.displayHost(tab.url).ifBlank { "New Private Tab" }, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { onCloseTab(tab.id) }) { Icon(Icons.Default.Close, "Close tab") }
                        }
                    }
                }
            }
            if (regularTabs.isNotEmpty()) {
                item {
                    Text(
                        "REGULAR TABS (${regularTabs.size})",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            items(regularTabs, key = { it.id }) { tab ->
                RabbitPressCard(
                    onClick = { onSelectTab(tab.id) },
                    selected = tab.id == activeTabId,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        if (tab.url.startsWith("http")) {
                            RealSiteIcon(url = tab.url, label = tab.title, size = 34.dp, cornerRadius = 10.dp)
                        } else {
                            Icon(Icons.Default.Public, contentDescription = null, modifier = Modifier.size(24.dp), tint = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(tab.title.ifBlank { "Home" }, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Bold)
                            Text(
                                UrlUtils.displayHost(tab.url).ifBlank { "Rabbit Home" },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                        IconButton(onClick = { onCloseTab(tab.id) }) { Icon(Icons.Default.Close, "Close") }
                    }
                }
            }
        }
    }
}

@Composable
private fun ShieldsSheetContent(
    uiState: BrowserUiState,
    onToggleShield: (Boolean) -> Unit,
    onToggleHttpsOnly: (Boolean) -> Unit,
    onToggleFingerprint: (Boolean) -> Unit,
    onToggleScripts: (Boolean) -> Unit,
    onOpenProxy: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Privacy Controls", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            "${uiState.blockedTrackersCount} blocked on this page • ${uiState.privacyStats.totalTrackersBlocked} total (local count)",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ShieldToggleRow("Tracking Protection & Ad Cleanup (Beta)", "Uses Gecko tracking protection and a limited static ad list. Not a complete ad blocker.", uiState.shieldEnabled, onToggleShield)
        ShieldToggleRow("HTTPS-Only Mode (Beta)", "Prefers encrypted HTTPS connections; some HTTP sites may fail to load.", uiState.httpsOnlyEnabled, onToggleHttpsOnly)
        ShieldToggleRow("Block JavaScript", "Disable JavaScript on the current tab.", uiState.scriptsBlocked, onToggleScripts)
        Button(onClick = onOpenProxy, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.VpnKey, null)
            Spacer(Modifier.width(8.dp))
            Text("Network & Proxy Settings (Experimental)")
        }
        if (uiState.recentBlockedHosts.isNotEmpty()) {
            Text("Recently Blocked", style = MaterialTheme.typography.labelLarge)
            uiState.recentBlockedHosts.take(6).forEach { host ->
                Text("• $host", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun ShieldToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Medium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun ProxySheetContent(
    initialConfig: ProxyConfig,
    freeNodes: List<FreeProxyNode>,
    isFetchingFree: Boolean,
    statusMessage: String?,
    verifiedIp: String,
    verifiedCountry: String,
    latencyMs: Long,
    wireGuardUp: Boolean,
    onSaveProxy: (ProxyConfig) -> Unit,
    onClearCredentials: () -> Unit,
    onAutoConnectFree: () -> Unit,
    onConnectFreeNode: (FreeProxyNode) -> Unit,
    onDisconnect: () -> Unit,
    onConnectWireGuard: (String) -> Unit
) {
    var host by remember(initialConfig) { mutableStateOf(initialConfig.host) }
    var port by remember(initialConfig) { mutableStateOf(initialConfig.port.toString()) }
    var type by remember(initialConfig) { mutableStateOf(initialConfig.type) }
    var username by remember(initialConfig) { mutableStateOf(initialConfig.username) }
    var password by remember(initialConfig) { mutableStateOf(initialConfig.password) }
    var wgConf by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Proxy (Experimental)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            "A proxy is not a VPN and may observe or modify traffic. Only use proxy servers you trust.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        statusMessage?.let {
            Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
        }
        if (verifiedIp.isNotBlank()) {
            Text(
                "Observed Exit IP: $verifiedIp ${if (verifiedCountry.isNotBlank()) "($verifiedCountry)" else ""} • ${latencyMs}ms",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
        Text("Custom Proxy", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("http", "https", "socks5").forEach { t ->
                FilterChip(selected = type == t, onClick = { type = t }, label = { Text(t.uppercase(Locale.ROOT)) })
            }
        }
        OutlinedTextField(value = host, onValueChange = { host = it }, label = { Text("Host") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = port, onValueChange = { port = it }, label = { Text("Port (1-65535)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = username, onValueChange = { username = it }, label = { Text("Username (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password (optional, stored encrypted)") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = {
                    val p = port.toIntOrNull()?.coerceIn(1, 65535) ?: 8080
                    onSaveProxy(
                        initialConfig.copy(
                            enabled = host.isNotBlank(),
                            type = type,
                            host = host.trim(),
                            port = p,
                            username = username.trim(),
                            password = password
                        )
                    )
                },
                modifier = Modifier.weight(1f)
            ) { Text("Apply Proxy") }
            OutlinedButton(onClick = onDisconnect, enabled = initialConfig.enabled || wireGuardUp) {
                Text("Turn Off")
            }
        }
        if (initialConfig.username.isNotEmpty() || initialConfig.password.isNotEmpty()) {
            TextButton(onClick = {
                username = ""
                password = ""
                onClearCredentials()
            }) { Text("Clear saved credentials") }
        }
        HorizontalDivider()
        Text("Public Proxy List (Untrusted)", style = MaterialTheme.typography.labelLarge)
        Text(
            "Public proxies are unverified and often unreliable. Do not send passwords or sensitive data through them.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedButton(onClick = onAutoConnectFree, enabled = !isFetchingFree, modifier = Modifier.fillMaxWidth()) {
            if (isFetchingFree) CircularProgressIndicator(Modifier.size(16.dp), strokeWidth = 2.dp)
            else Text("Fetch Public Proxy List")
        }
        if (freeNodes.isNotEmpty()) {
            freeNodes.take(6).forEach { node ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onConnectFreeNode(node) },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${node.type.uppercase(Locale.ROOT)} ${node.host}:${node.port}", fontWeight = FontWeight.Medium)
                            Text("Public • ${node.source} ${node.country} • ${node.pingMs}ms", style = MaterialTheme.typography.bodySmall)
                        }
                        Text("Use", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
        HorizontalDivider()
        Text("WireGuard VPN (Bring Your Own .conf)", style = MaterialTheme.typography.labelLarge)
        OutlinedTextField(
            value = wgConf,
            onValueChange = { wgConf = it },
            placeholder = { Text("[Interface]\nPrivateKey = ...\n[Peer]\n...") },
            modifier = Modifier.fillMaxWidth().height(100.dp)
        )
        FilledTonalButton(
            onClick = { if (wgConf.isNotBlank()) onConnectWireGuard(wgConf) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Connect WireGuard") }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun HistorySheetContent(
    history: List<HistoryItem>,
    onOpen: (HistoryItem) -> Unit,
    onDelete: (HistoryItem) -> Unit,
    onClearAll: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("History", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            TextButton(onClick = onClearAll) { Text("Clear All") }
        }
        LazyColumn(modifier = Modifier.height(320.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(history, key = { it.id }) { item ->
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { onOpen(item) }.padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Medium)
                        Text(UrlUtils.displayHost(item.url), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    IconButton(onClick = { onDelete(item) }) { Icon(Icons.Default.Delete, "Delete") }
                }
            }
        }
    }
}

@Composable
private fun BookmarksSheetContent(
    bookmarks: List<Bookmark>,
    onOpen: (Bookmark) -> Unit,
    onDelete: (Bookmark) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Bookmarks", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        LazyColumn(modifier = Modifier.height(320.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(bookmarks, key = { it.url }) { bm ->
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { onOpen(bm) }.padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Bookmark, null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(bm.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Medium)
                        Text(UrlUtils.displayHost(bm.url), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    IconButton(onClick = { onDelete(bm) }) { Icon(Icons.Default.Delete, "Remove") }
                }
            }
        }
    }
}

@Composable
private fun SearchEngineSheetContent(
    selected: SearchEngine,
    onSelect: (SearchEngine) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("Search Engine", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        SearchEngine.entries.forEach { engine ->
            Row(
                modifier = Modifier.fillMaxWidth().clickable { onSelect(engine) }.padding(vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = engine == selected, onClick = { onSelect(engine) })
                Spacer(Modifier.width(8.dp))
                Text(engine.displayName)
            }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun DownloadsSheetContent(
    downloads: List<DownloadRecord>,
    liveDownloads: List<LiveDownloadTask>,
    mediaDownloads: List<MediaDownloadTask>,
    onRemoveRecord: (DownloadRecord) -> Unit,
    onPauseKetch: (Int) -> Unit,
    onResumeKetch: (Int) -> Unit,
    onCancelKetch: (Int) -> Unit,
    onRetryKetch: (Int) -> Unit,
    onDeleteKetch: (Int) -> Unit,
    onPauseMedia: (String) -> Unit,
    onResumeMedia: (String) -> Unit,
    onCancelMedia: (String) -> Unit,
    onRetryMedia: (String) -> Unit,
    onRemoveMedia: (String) -> Unit,
    onDownloadCurrentVideo: () -> Unit,
    onDownloadCurrentAudio: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Downloads", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            "Only download media you have the right to save. Some sites restrict downloads. Removing a record keeps saved files in Downloads/RabbitBrowser.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onDownloadCurrentVideo, modifier = Modifier.weight(1f)) { Text("Save Video") }
            FilledTonalButton(onClick = onDownloadCurrentAudio, modifier = Modifier.weight(1f)) { Text("Save MP3") }
        }
        if (mediaDownloads.isNotEmpty()) {
            Text("Media Downloads (yt-dlp)", style = MaterialTheme.typography.labelLarge)
            mediaDownloads.forEach { task ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(task.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Medium)
                        LinearProgressIndicator(progress = { (task.progress / 100f).coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth())
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("${task.status.name} • ${task.progress}%", style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(1f))
                            TextButton(onClick = { onPauseMedia(task.id) }) { Text("Pause") }
                            TextButton(onClick = { onResumeMedia(task.id) }) { Text("Resume") }
                            TextButton(onClick = { onRemoveMedia(task.id) }) { Text("Remove") }
                        }
                    }
                }
            }
        }
        if (liveDownloads.isNotEmpty()) {
            Text("File Downloads (Ketch)", style = MaterialTheme.typography.labelLarge)
            liveDownloads.forEach { task ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(task.fileName, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Medium)
                        LinearProgressIndicator(progress = { (task.progress / 100f).coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth())
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("${task.status.name} • ${task.progress}%", style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(1f))
                            when (task.status) {
                                Status.PROGRESS -> TextButton(onClick = { onPauseKetch(task.id) }) { Text("Pause") }
                                Status.PAUSED -> TextButton(onClick = { onResumeKetch(task.id) }) { Text("Resume") }
                                Status.FAILED -> TextButton(onClick = { onRetryKetch(task.id) }) { Text("Retry") }
                                else -> TextButton(onClick = { onCancelKetch(task.id) }) { Text("Cancel") }
                            }
                            TextButton(onClick = { onDeleteKetch(task.id) }) { Text("Delete") }
                        }
                    }
                }
            }
        }
        if (downloads.isNotEmpty()) {
            Text("Completed / History", style = MaterialTheme.typography.labelLarge)
            downloads.forEach { rec ->
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(rec.fileName, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    IconButton(onClick = { onRemoveRecord(rec) }) { Icon(Icons.Default.Delete, "Remove") }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun SleepTimerSheetContent(
    remainingMinutes: Int?,
    onSelectMinutes: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Sleep Timer", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        remainingMinutes?.let {
            Text("$it min remaining", color = MaterialTheme.colorScheme.primary)
        }
        listOf(0 to "Off", 15 to "15 minutes", 30 to "30 minutes", 45 to "45 minutes", 60 to "60 minutes").forEach { (m, label) ->
            Button(onClick = { onSelectMinutes(m) }, modifier = Modifier.fillMaxWidth()) { Text(label) }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun AppsHubSheetContent(
    webApps: List<InstalledWebApp>,
    clonedApps: List<ClonedApp>,
    currentUrl: String,
    currentTitle: String,
    isSplitScreen: Boolean,
    onInstallCurrentPwa: () -> Unit,
    onOpenWebApp: (InstalledWebApp) -> Unit,
    onUninstallWebApp: (String) -> Unit,
    onLaunchClone: (ClonedApp) -> Unit,
    onOpenCloner: () -> Unit,
    onOpenEmbeddedApp: () -> Unit,
    onOpenVlc: () -> Unit,
    onPickLocalVideo: () -> Unit,
    onToggleSplitScreen: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Apps & Tools Hub", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onOpenCloner, modifier = Modifier.weight(1f)) { Text("App Cloner") }
            FilledTonalButton(onClick = onOpenEmbeddedApp, modifier = Modifier.weight(1f)) { Text("Notes App") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = onOpenVlc, modifier = Modifier.weight(1f)) { Text("VLC Player") }
            FilledTonalButton(onClick = onPickLocalVideo, modifier = Modifier.weight(1f)) { Text("Open Video File") }
        }
        if (currentUrl.startsWith("http")) {
            OutlinedButton(onClick = onInstallCurrentPwa, modifier = Modifier.fillMaxWidth()) {
                Text("Install \"$currentTitle\" as Web App")
            }
        }

        if (webApps.isNotEmpty()) {
            Text("Installed Web Apps", style = MaterialTheme.typography.labelLarge)
            webApps.forEach { app ->
                Row(modifier = Modifier.fillMaxWidth().clickable { onOpenWebApp(app) }.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(app.name, modifier = Modifier.weight(1f))
                    IconButton(onClick = { onUninstallWebApp(app.id) }) { Icon(Icons.Default.Delete, "Remove") }
                }
            }
        }
        if (clonedApps.isNotEmpty()) {
            Text("Cloned Apps", style = MaterialTheme.typography.labelLarge)
            clonedApps.forEach { clone ->
                Text(clone.name, modifier = Modifier.fillMaxWidth().clickable { onLaunchClone(clone) }.padding(vertical = 8.dp))
            }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AppearanceSheetContent(
    config: AppearanceConfig,
    onUpdate: (AppearanceConfig) -> Unit,
    onReset: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Appearance", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("Theme", style = MaterialTheme.typography.labelLarge)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeMode.entries.forEach { mode ->
                FilterChip(
                    selected = config.themeMode == mode,
                    onClick = { onUpdate(config.copy(themeMode = mode)) },
                    label = { Text(mode.displayName) }
                )
            }
        }
        Text("Accent Color", style = MaterialTheme.typography.labelLarge)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AccentPreset.entries.forEach { preset ->
                FilterChip(
                    selected = config.accentPreset == preset,
                    onClick = { onUpdate(config.copy(accentPreset = preset)) },
                    label = { Text(preset.displayName) }
                )
            }
        }
        Text("Wallpaper", style = MaterialTheme.typography.labelLarge)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            WallpaperPreset.entries.forEach { preset ->
                FilterChip(
                    selected = config.wallpaperPreset == preset,
                    onClick = { onUpdate(config.copy(wallpaperPreset = preset)) },
                    label = { Text(preset.displayName) }
                )
            }
        }
        Text("Toolbar Style", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            UrlBarStyle.entries.forEach { style ->
                FilterChip(
                    selected = config.urlBarStyle == style,
                    onClick = { onUpdate(config.copy(urlBarStyle = style)) },
                    label = { Text(style.displayName) }
                )
            }
        }
        ShieldToggleRow("Show Privacy Stats", "Display tracker counters on Home", config.showPrivacyStats) {
            onUpdate(config.copy(showPrivacyStats = it))
        }
        ShieldToggleRow("Show Speed Dial", "Display quick site shortcuts on Home", config.showSpeedDial) {
            onUpdate(config.copy(showSpeedDial = it))
        }
        ShieldToggleRow("Reduce Motion", "Tone down background gradients and animations", config.reduceMotion) {
            onUpdate(config.copy(reduceMotion = it))
        }
        OutlinedButton(onClick = onReset, modifier = Modifier.fillMaxWidth()) {
            Text("Reset Appearance")
        }
        Spacer(Modifier.height(10.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PlaylistHubSheetContent(
    uiState: BrowserUiState,
    onPickCsv: () -> Unit,
    onImportUrl: (String) -> Unit,
    onDownloadWholePlaylist: (Boolean, String?) -> Unit,
    onSelectPlatform: (SocialPlatform, String?) -> Unit,
    onPlayTrack: (Int) -> Unit,
    onRemoveTrack: (String) -> Unit,
    onClearAll: () -> Unit,
    onToggleQuickDock: (Boolean) -> Unit
) {
    var playlistUrl by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Smart Playlist Hub", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = playlistUrl,
            onValueChange = { playlistUrl = it },
            label = { Text("Playlist URL") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { if (playlistUrl.isNotBlank()) onImportUrl(playlistUrl) },
                enabled = !uiState.isImportingPlaylist,
                modifier = Modifier.weight(1f)
            ) {
                Text(if (uiState.isImportingPlaylist) "Importing…" else "Import URL")
            }
            OutlinedButton(onClick = onPickCsv) { Text("CSV") }
        }
        uiState.playlistImportMessage?.let {
            Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = { onDownloadWholePlaylist(true, null) }, modifier = Modifier.weight(1f)) { Text("DL All MP3") }
            FilledTonalButton(onClick = { onDownloadWholePlaylist(false, null) }, modifier = Modifier.weight(1f)) { Text("DL All MP4") }
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            SocialPlatform.entries.forEach { platform ->
                FilterChip(
                    selected = uiState.selectedTargetPlatform == platform,
                    onClick = { onSelectPlatform(platform, null) },
                    label = { Text(platform.name) }
                )
            }
        }
        ShieldToggleRow("Floating Quick-Sort Dock", "Show quick like & playlist dock while browsing", uiState.showQuickPlaylistDock, onToggleQuickDock)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Queue (${uiState.playlistTracks.size})", style = MaterialTheme.typography.labelLarge)
            if (uiState.playlistTracks.isNotEmpty()) TextButton(onClick = onClearAll) { Text("Clear") }
        }
        uiState.playlistTracks.forEachIndexed { idx, track ->
            Row(modifier = Modifier.fillMaxWidth().clickable { onPlayTrack(idx) }.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(track.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(track.detectedPlatform, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = { onRemoveTrack(track.id) }) { Icon(Icons.Default.Delete, "Remove") }
            }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun QuickSortPlaylistDock(
    uiState: BrowserUiState,
    onTapLike: () -> Unit,
    onAddToPlaylist: (String) -> Unit,
    onCycleSpeed: () -> Unit,
    onToggleLoop: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        tonalElevation = 6.dp,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilledTonalButton(onClick = onTapLike) {
                Icon(Icons.Default.ThumbUp, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("${uiState.currentVideoLikes}")
            }
            uiState.smartPlaylists.take(3).forEach { pl ->
                FilterChip(selected = false, onClick = { onAddToPlaylist(pl.id) }, label = { Text(pl.name) })
            }
            FilterChip(selected = false, onClick = onCycleSpeed, label = { Text("${uiState.playbackSpeed}x") })
            FilterChip(selected = uiState.isMediaLooping, onClick = onToggleLoop, label = { Text("Loop") })
            IconButton(onClick = onClose, modifier = Modifier.size(48.dp)) { Icon(Icons.Default.Close, "Close") }
        }
    }
}

@Composable
private fun LocalMusicSheetContent(
    uiState: BrowserUiState,
    onScan: () -> Unit,
    onPlayIndex: (Int) -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onTogglePlayPause: () -> Unit,
    onSelectTickTimer: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Local Music (${uiState.localAudioTracks.size})", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            TextButton(onClick = onScan) { Text("Scan") }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            IconButton(onClick = onPrev) { Icon(Icons.Default.SkipPrevious, "Previous") }
            IconButton(onClick = onTogglePlayPause) {
                Icon(if (uiState.isLocalAudioPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, "Play/Pause")
            }
            IconButton(onClick = onNext) { Icon(Icons.Default.SkipNext, "Next") }
            listOf(0, 15, 30).forEach { mins ->
                FilterChip(
                    selected = uiState.audioTimerTargetMinutes == mins,
                    onClick = { onSelectTickTimer(mins) },
                    label = { Text(if (mins == 0) "Off" else "${mins}m") }
                )
            }
        }
        LazyColumn(modifier = Modifier.height(260.dp)) {
            itemsIndexed(uiState.localAudioTracks, key = { _, t -> t.id }) { idx, track ->
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { onPlayIndex(idx) }.padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.MusicNote, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(track.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(track.artist, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text("${uiState.audioPlayCounts[track.id] ?: 0}x", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
private fun BrowserMenuSheetContent(
    uiState: BrowserUiState,
    onToggleBookmark: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenDownloads: () -> Unit,
    onOpenAppsHub: () -> Unit,
    onOpenAppearance: () -> Unit,
    onOpenPlaylistHub: () -> Unit,
    onOpenLocalMusic: () -> Unit,
    onOpenSleepTimer: () -> Unit,
    onOpenFindInPage: () -> Unit,
    onToggleDesktopMode: () -> Unit,
    onToggleReaderMode: () -> Unit,
    onToggleBackgroundPlay: (Boolean) -> Unit,
    onToggleBlockShorts: (Boolean) -> Unit,
    onPlayYouTubeInVlc: () -> Unit,
    onDownloadYouTube: (Boolean) -> Unit,
    onShare: () -> Unit,
    onPinToHome: () -> Unit,
    onCheckUpdates: () -> Unit,
    onReplayTour: () -> Unit,
    onClearData: () -> Unit
) {
    val isYt = YouTubeStreamExtractor.isYouTubeVideoUrl(uiState.currentUrl)
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("Universal Rabbit Menu", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            IconButton(onClick = onToggleBookmark) {
                Icon(if (uiState.isCurrentPageBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, "Bookmark")
            }
            IconButton(onClick = onShare) { Icon(Icons.Default.Share, "Share") }
            IconButton(onClick = onOpenFindInPage) { Icon(Icons.Default.Search, "Find") }
            IconButton(onClick = onPinToHome) { Icon(Icons.Default.Add, "Pin") }
        }
        if (isYt) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onPlayYouTubeInVlc, modifier = Modifier.weight(1f)) { Text("Play Ad-Free in VLC") }
                FilledTonalButton(onClick = { onDownloadYouTube(true) }) { Text("MP3") }
                FilledTonalButton(onClick = { onDownloadYouTube(false) }) { Text("MP4") }
            }
        }
        HorizontalDivider()
        TextButton(onClick = onOpenBookmarks, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Bookmark, null); Spacer(Modifier.width(8.dp)); Text("Bookmarks", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onOpenHistory, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.History, null); Spacer(Modifier.width(8.dp)); Text("History", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onOpenDownloads, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Download, null); Spacer(Modifier.width(8.dp)); Text("Downloads", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onOpenAppsHub, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Apps, null); Spacer(Modifier.width(8.dp)); Text("Web Apps & Containers", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onOpenPlaylistHub, modifier = Modifier.fillMaxWidth()) { Icon(Icons.AutoMirrored.Filled.QueueMusic, null); Spacer(Modifier.width(8.dp)); Text("Smart Playlists", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onOpenLocalMusic, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.MusicNote, null); Spacer(Modifier.width(8.dp)); Text("Local Music Dock", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onOpenSleepTimer, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Timer, null); Spacer(Modifier.width(8.dp)); Text("Sleep Timer", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onOpenAppearance, modifier = Modifier.fillMaxWidth()) { Text("Appearance & Theme", modifier = Modifier.weight(1f)) }
        HorizontalDivider()
        ShieldToggleRow("Desktop Site", "Request desktop layout", uiState.desktopMode) { onToggleDesktopMode() }
        ShieldToggleRow("Reader View (Beta)", "Reformats supported articles; site-dependent", uiState.isReaderMode) { onToggleReaderMode() }
        ShieldToggleRow("Background Media (Experimental)", "May keep web audio playing in background; site-dependent", uiState.appearanceConfig.backgroundPlayEnabled, onToggleBackgroundPlay)
        ShieldToggleRow("Hide YouTube Shorts (Beta)", "Hides Shorts shelves on YouTube", uiState.appearanceConfig.blockShorts, onToggleBlockShorts)
        HorizontalDivider()
        TextButton(onClick = onCheckUpdates, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.SystemUpdate, null); Spacer(Modifier.width(8.dp)); Text("Check for Updates", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onReplayTour, modifier = Modifier.fillMaxWidth()) { Text("How Rabbit Works (v7.0.0)", modifier = Modifier.weight(1f)) }
        TextButton(onClick = onClearData, modifier = Modifier.fillMaxWidth()) { Text("Clear Browsing Data", color = MaterialTheme.colorScheme.error, modifier = Modifier.weight(1f)) }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun SuiteSwitcherSheetContent(
    active: SuiteApp,
    onSelect: (SuiteApp) -> Unit,
    onOpenVlc: () -> Unit,
    onOpenEmbedded: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Universal Rabbit Suite", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        listOf(
            Triple(SuiteApp.BROWSER, "Browser", Icons.Default.Public),
            Triple(SuiteApp.MUSIC, "Rabbit Music", Icons.Default.MusicNote),
            Triple(SuiteApp.VIDEO, "Rabbit Video", Icons.Default.VideoLibrary),
            Triple(SuiteApp.CLONER, "Web Containers & Apps", Icons.Default.Apps)
        ).forEach { (app, label, icon) ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onSelect(app) },
                colors = CardDefaults.cardColors(
                    containerColor = if (active == app) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                )
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(icon, null)
                    Spacer(Modifier.width(12.dp))
                    Text(label, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = onOpenVlc, modifier = Modifier.weight(1f)) { Text("VLC Workspace") }
            FilledTonalButton(onClick = onOpenEmbedded, modifier = Modifier.weight(1f)) { Text("Quick Notes") }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun VlcPlayerWorkspace(
    uiState: BrowserUiState,
    viewModel: BrowserViewModel,
    onExit: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onExit) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White) }
            Text(uiState.vlcCurrentTitle, color = Color.White, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
        }
        AndroidView(
            factory = { ctx ->
                VLCVideoLayout(ctx).also { layout ->
                    viewModel.vlcEngine.attachVideoLayout(layout)
                }
            },
            modifier = Modifier.weight(1f).fillMaxWidth()
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledTonalButton(onClick = { viewModel.cycleVlcSpeed() }) { Text("${uiState.vlcSpeed}x") }
            IconButton(onClick = { viewModel.toggleVlcPlayPause() }) {
                Icon(
                    if (uiState.vlcIsPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    "Play/Pause",
                    tint = Color.White,
                    modifier = Modifier.size(34.dp)
                )
            }
            IconButton(onClick = { viewModel.stopVlc() }) {
                Icon(Icons.Default.Stop, "Stop", tint = Color.White)
            }
            FilledTonalButton(onClick = { viewModel.toggleVlcLoop() }) {
                Text(if (uiState.vlcLoop) "Loop ON" else "Loop OFF")
            }
        }
    }
}
