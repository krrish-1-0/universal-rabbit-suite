package com.universalbrowser.app.browser

import android.app.Application
import android.content.ContentValues
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.glance.appwidget.updateAll
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ketch.Status
import com.universalbrowser.app.DetectedMediaItem
import com.universalbrowser.app.UniversalBrowserApp
import com.universalbrowser.app.core.profile.ProfileSessionFactory
import com.universalbrowser.app.core.telemetry.RealTelemetryStore
import com.universalbrowser.app.core.vpn.RabbitVpnManager
import com.universalbrowser.app.core.vpn.WireGuardStatus
import com.universalbrowser.app.data.AppearanceConfig
import com.universalbrowser.app.data.AppearanceStore
import com.universalbrowser.app.data.Bookmark
import com.universalbrowser.app.data.BookmarkStore
import com.universalbrowser.app.data.BrowserProfile
import com.universalbrowser.app.data.ClonedApp
import com.universalbrowser.app.data.ClonedAppStore
import com.universalbrowser.app.data.CustomPlatformRule
import com.universalbrowser.app.data.DownloadHistoryStore
import com.universalbrowser.app.data.DownloadRecord
import com.universalbrowser.app.data.FreeProxyFetcher
import com.universalbrowser.app.data.FreeProxyNode
import com.universalbrowser.app.data.HistoryItem
import com.universalbrowser.app.data.HistoryStore
import com.universalbrowser.app.data.InstalledWebApp
import com.universalbrowser.app.data.LocalAudioTrack
import com.universalbrowser.app.data.LocalMusicScanner
import com.universalbrowser.app.data.MusicFavoritesStore
import com.universalbrowser.app.data.MusicPlayCountStore
import com.universalbrowser.app.data.PlaylistCsvParser
import com.universalbrowser.app.data.PlaylistStore
import com.universalbrowser.app.data.PlaylistTrack
import com.universalbrowser.app.data.PrivacyStats
import com.universalbrowser.app.data.ProfileStore
import com.universalbrowser.app.data.ProxyConfig
import com.universalbrowser.app.data.ProxyStore
import com.universalbrowser.app.data.SearchEngine
import com.universalbrowser.app.data.SmartPlaylist
import com.universalbrowser.app.data.SocialPlatform
import com.universalbrowser.app.data.StatsStore
import com.universalbrowser.app.data.WebAppStore
import com.universalbrowser.app.media.MediaPlaybackService
import com.universalbrowser.app.media.MediaSessionBridge
import com.universalbrowser.app.media.VlcMediaPlayerEngine
import com.universalbrowser.app.util.DownloadHelper
import com.universalbrowser.app.util.KetchDownloadBridge
import com.universalbrowser.app.util.LiveDownloadTask
import com.universalbrowser.app.util.MediaDownloadEngine
import com.universalbrowser.app.util.MediaDownloadTask
import com.universalbrowser.app.util.PlaylistImportEntry
import com.universalbrowser.app.util.RabbitMediaKind
import com.universalbrowser.app.util.UrlUtils
import com.universalbrowser.app.util.WebAppManifestExtractor
import com.universalbrowser.app.util.YouTubeStreamExtractor
import com.universalbrowser.app.widget.RabbitAppsVpnWidget
import com.universalbrowser.app.widget.RabbitQuickWidget
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.mozilla.geckoview.ContentBlocking
import org.mozilla.geckoview.GeckoResult
import org.mozilla.geckoview.GeckoRuntimeSettings
import org.mozilla.geckoview.GeckoSession
import org.mozilla.geckoview.GeckoSessionSettings
import org.mozilla.geckoview.MediaSession
import org.mozilla.geckoview.StorageController
import org.mozilla.geckoview.WebResponse
import java.io.File
import java.util.Locale
import java.util.UUID
import kotlin.math.abs

enum class ActiveWorkspace {
    BROWSER,
    STANDALONE_PWA,
    EMBEDDED_NATIVE_APP,
    VLC_PLAYER
}

enum class SuiteApp {
    BROWSER,
    MUSIC,
    VIDEO,
    CLONER
}

sealed interface PendingDialog {
    data class SitePermission(
        val title: String,
        val message: String,
        val onResolve: (Boolean) -> Unit
    ) : PendingDialog

    data class JsAlert(
        val title: String,
        val message: String,
        val onDismiss: () -> Unit
    ) : PendingDialog

    data class JsConfirm(
        val title: String,
        val message: String,
        val onResult: (Boolean) -> Unit
    ) : PendingDialog

    data class JsPrompt(
        val title: String,
        val message: String,
        val defaultValue: String,
        val onResult: (String?) -> Unit
    ) : PendingDialog

    data class ChoiceDialog(
        val title: String,
        val items: List<String>,
        val onSelect: (Int) -> Unit,
        val onCancel: () -> Unit
    ) : PendingDialog
}

data class TabUiSummary(
    val id: String,
    val title: String,
    val url: String,
    val isPrivate: Boolean,
    val isLoading: Boolean,
    val blockedCount: Int,
    val cloneId: String? = null
)

data class CloneTabSummary(
    val tabId: String,
    val cloneId: String,
    val name: String,
    val themeColor: String,
    val iconUrl: String,
    val isActive: Boolean
)

private class ManagedTab(
    val id: String = UUID.randomUUID().toString(),
    val isPrivate: Boolean = false,
    val profileId: String = "profile_main",
    val contextId: String? = null,
    var url: String = "universal://home",
    var title: String = "New Tab",
    var progress: Int = 0,
    var isLoading: Boolean = false,
    var canGoBack: Boolean = false,
    var canGoForward: Boolean = false,
    var isSecure: Boolean = true,
    var blockedCount: Int = 0,
    var desktopMode: Boolean = false,
    var scriptsBlocked: Boolean = false,
    var cloneId: String? = null,
    var cloneName: String? = null,
    var themeColor: String? = null,
    var iconUrl: String? = null,
    val session: GeckoSession
)

data class BrowserUiState(
    val currentUrl: String = "universal://home",
    val pageTitle: String = "New Tab",
    val progress: Int = 0,
    val isLoading: Boolean = false,
    val canGoBack: Boolean = false,
    val canGoForward: Boolean = false,
    val isSecure: Boolean = true,
    val isFullscreenVideo: Boolean = false,
    val isMediaPlaying: Boolean = false,
    val sleepTimerMinutesRemaining: Int? = null,
    val shieldEnabled: Boolean = true,
    val httpsOnlyEnabled: Boolean = true,
    val fingerprintProtection: Boolean = true,
    val scriptsBlocked: Boolean = false,
    val isPrivateMode: Boolean = false,
    val proxyConfig: ProxyConfig = ProxyConfig(),
    val blockedTrackersCount: Int = 0,
    val recentBlockedHosts: List<String> = emptyList(),
    val privacyStats: PrivacyStats = PrivacyStats(),
    val searchEngine: SearchEngine = SearchEngine.GOOGLE,
    val desktopMode: Boolean = false,
    val bookmarks: List<Bookmark> = emptyList(),
    val isCurrentPageBookmarked: Boolean = false,
    val history: List<HistoryItem> = emptyList(),
    val installedWebApps: List<InstalledWebApp> = emptyList(),
    val downloads: List<DownloadRecord> = emptyList(),
    val liveDownloads: List<LiveDownloadTask> = emptyList(),
    val tabs: List<TabUiSummary> = emptyList(),
    val activeTabId: String = "",
    val sessionVersion: Int = 0,
    val workspace: ActiveWorkspace = ActiveWorkspace.BROWSER,
    val activeSuiteApp: SuiteApp = SuiteApp.BROWSER,
    val findInPageQuery: String? = null,
    val findMatchesCount: Int = 0,
    val pendingDialog: PendingDialog? = null,
    val appearanceConfig: AppearanceConfig = AppearanceConfig(),
    val detectedMedia: List<DetectedMediaItem> = emptyList(),
    val playlistTracks: List<PlaylistTrack> = emptyList(),
    val customPlatforms: List<CustomPlatformRule> = emptyList(),
    val selectedTargetPlatform: SocialPlatform = SocialPlatform.AUTO,
    val selectedCustomPlatformId: String? = null,
    val activePlaylistIndex: Int? = null,
    val autoAddMode: Boolean = true,
    val smartPlaylists: List<SmartPlaylist> = emptyList(),
    val currentVideoLikes: Int = 0,
    val showQuickPlaylistDock: Boolean = false,
    val playbackSpeed: Float = 1.0f,
    val isMediaLooping: Boolean = false,
    val isReaderMode: Boolean = false,
    val freeProxyNodes: List<FreeProxyNode> = emptyList(),
    val isFetchingFreeProxies: Boolean = false,
    val proxyStatusMessage: String? = null,
    val isSplitScreen: Boolean = false,
    val localAudioTracks: List<LocalAudioTrack> = emptyList(),
    val currentAudioIndex: Int? = null,
    val isLocalAudioPlaying: Boolean = false,
    val localAudioPositionMs: Long = 0L,
    val localAudioDurationMs: Long = 0L,
    val audioShuffleEnabled: Boolean = false,
    val audioRepeatMode: Int = 0,
    val audioPlaybackSpeed: Float = 1.0f,
    val favoriteAudioIds: Set<Long> = emptySet(),
    val audioTimerTargetMinutes: Int? = null,
    val audioTimerSecondsRemaining: Int? = null,
    val audioPlayCounts: Map<Long, Int> = emptyMap(),
    val clonedApps: List<ClonedApp> = emptyList(),
    val cloneTabs: List<CloneTabSummary> = emptyList(),
    val profiles: List<BrowserProfile> = emptyList(),
    val activeProfileId: String = "profile_main",
    val appThemeColor: String = "#38BDF8",
    val mediaDownloads: List<MediaDownloadTask> = emptyList(),
    val isImportingPlaylist: Boolean = false,
    val playlistImportMessage: String? = null,
    val wireGuardStatus: WireGuardStatus = WireGuardStatus(),
    val vpnVerifiedIp: String = "",
    val vpnVerifiedCountry: String = "",
    val vpnLatencyMs: Long = 0L,
    val vlcCurrentUrl: String? = null,
    val vlcCurrentTitle: String = "VLC Media Player",
    val vlcIsPlaying: Boolean = false,
    val vlcSpeed: Float = 1.0f,
    val vlcLoop: Boolean = false,
    val isExtractingYouTube: Boolean = false
)

class BrowserViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as UniversalBrowserApp
    private val bookmarkStore = BookmarkStore(application)
    private val historyStore = HistoryStore(application)
    private val webAppStore = WebAppStore(application)
    private val downloadStore = DownloadHistoryStore(application)
    private val proxyStore = ProxyStore(application)
    private val statsStore = StatsStore(application)
    private val appearanceStore = AppearanceStore(application)
    private val playlistStore = PlaylistStore(application)
    private val musicCountStore = MusicPlayCountStore(application)
    private val musicFavoritesStore = MusicFavoritesStore(application)
    private val clonedAppStore = ClonedAppStore(application)
    private val profileStore = ProfileStore(application)

    val vpnManager = RabbitVpnManager(application)

    private val managedTabs = mutableListOf<ManagedTab>()
    private var activeTabIndex = 0

    private val _uiState: MutableStateFlow<BrowserUiState>
    val uiState: StateFlow<BrowserUiState>

    private var hasLoadedInitialPage = false
    private var sleepTimerJob: Job? = null
    private var audioTimerJob: Job? = null
    private var audioProgressJob: Job? = null
    private var vpnJob: Job? = null
    private var blockedFlushJob: Job? = null
    private val pendingBlockedHosts = mutableListOf<String>()
    private var localMediaPlayer: MediaPlayer? = null

    private val vlcEngineLazy = lazy {
        VlcMediaPlayerEngine(
            context = app,
            onPlaybackStateChanged = { playing ->
                _uiState.update { it.copy(vlcIsPlaying = playing, isMediaPlaying = playing || it.isLocalAudioPlaying) }
            }
        )
    }
    val vlcEngine: VlcMediaPlayerEngine get() = vlcEngineLazy.value

    val ketchBridge: KetchDownloadBridge by lazy { KetchDownloadBridge(app) }
    val mediaDownloadEngine: MediaDownloadEngine by lazy { MediaDownloadEngine(app) }

    val geckoSession: GeckoSession get() = managedTabs[activeTabIndex].session

    init {
        val activeProfId = runCatching { profileStore.getActiveId() }.getOrDefault("profile_main")
        _uiState = MutableStateFlow(
            BrowserUiState(
                bookmarks = runCatching { bookmarkStore.getAll() }.getOrDefault(emptyList()),
                history = runCatching { historyStore.getAll() }.getOrDefault(emptyList()),
                installedWebApps = runCatching { webAppStore.getAll(activeProfId) }.getOrDefault(emptyList()),
                downloads = runCatching { downloadStore.getAll() }.getOrDefault(emptyList()),
                proxyConfig = runCatching { proxyStore.load() }.getOrDefault(ProxyConfig()),
                privacyStats = runCatching { statsStore.loadStats() }.getOrDefault(PrivacyStats()),
                searchEngine = runCatching { statsStore.getSearchEngine() }.getOrDefault(SearchEngine.GOOGLE),
                fingerprintProtection = runCatching { statsStore.getFingerprintProtection() }.getOrDefault(true),
                appearanceConfig = runCatching { appearanceStore.load() }.getOrDefault(AppearanceConfig()),
                playlistTracks = runCatching { playlistStore.loadTracks() }.getOrDefault(emptyList()),
                customPlatforms = runCatching { playlistStore.loadCustomPlatforms() }.getOrDefault(emptyList()),
                selectedTargetPlatform = runCatching { playlistStore.getTargetPlatform() }.getOrDefault(SocialPlatform.AUTO),
                autoAddMode = runCatching { playlistStore.getAutoAddMode() }.getOrDefault(true),
                smartPlaylists = runCatching { playlistStore.loadSmartPlaylists() }.getOrDefault(emptyList()),
                audioPlayCounts = runCatching { musicCountStore.getAll() }.getOrDefault(emptyMap()),
                favoriteAudioIds = runCatching { musicFavoritesStore.load() }.getOrDefault(emptySet()),
                clonedApps = runCatching { clonedAppStore.getAll(activeProfId) }.getOrDefault(emptyList()),
                profiles = runCatching { profileStore.getAll() }.getOrDefault(emptyList()),
                activeProfileId = activeProfId
            )
        )
        uiState = _uiState.asStateFlow()
        MediaSessionBridge.onLocalPlay = { if (!_uiState.value.isLocalAudioPlaying) togglePlayPauseLocalAudio() }
        MediaSessionBridge.onLocalPause = { if (_uiState.value.isLocalAudioPlaying) togglePlayPauseLocalAudio() }
        MediaSessionBridge.onLocalNext = { playNextLocalAudio() }
        MediaSessionBridge.onLocalPrev = { playPrevLocalAudio() }
        MediaSessionBridge.onLocalStop = { stopLocalAudio() }

        val resumed = app.backgroundPlayingSession?.also { app.backgroundPlayingSession = null }
        val activeProfCtx = resolveActiveProfileContextId()
        val initialTab = if (resumed != null && resumed.isOpen) {
            hasLoadedInitialPage = true
            ManagedTab(
                isPrivate = resumed.settings.usePrivateMode,
                profileId = activeProfId,
                contextId = resumed.settings.contextId ?: activeProfCtx,
                url = "https://",
                title = MediaSessionBridge.currentTitle,
                session = resumed
            )
        } else {
            createManagedTab(
                isPrivate = false,
                initialUrl = "universal://home",
                profileId = activeProfId,
                contextId = activeProfCtx
            )
        }
        managedTabs.add(initialTab)
        activeTabIndex = 0
        syncActiveTabToUi(bumpSessionVersion = true)
        pushCurrentExtensionConfig()

        // Observe WireGuard status
        viewModelScope.launch {
            vpnManager.status.collect { wg ->
                _uiState.update { it.copy(wireGuardStatus = wg) }
            }
        }
        // Observe Ketch downloads
        viewModelScope.launch {
            runCatching {
                ketchBridge.tasks.collect { list ->
                    _uiState.update { it.copy(liveDownloads = list) }
                }
            }
        }
        // Observe MediaDownloadEngine (yt-dlp) tasks
        viewModelScope.launch {
            runCatching {
                mediaDownloadEngine.tasks.collect { list ->
                    _uiState.update { it.copy(mediaDownloads = list) }
                }
            }
        }
        // Observe detected media items from Universal Shield extension
        viewModelScope.launch {
            app.detectedMediaEvents.collect { item ->
                _uiState.update { state ->
                    val merged = (listOf(item) + state.detectedMedia.filterNot { it.url == item.url }).take(25)
                    state.copy(detectedMedia = merged)
                }
            }
        }
        // Observe blocked tracker hosts from Universal Shield extension
        viewModelScope.launch {
            app.blockedEvents.collect { host ->
                enqueueBlockedHost(host)
            }
        }
    }

    private fun resolveProfileContextId(profileId: String): String =
        _uiState.value.profiles.firstOrNull { it.id == profileId }?.contextId ?: profileId

    private fun resolveActiveProfileContextId(): String =
        resolveProfileContextId(_uiState.value.activeProfileId)

    private fun pushCurrentExtensionConfig(
        shieldEnabled: Boolean = _uiState.value.shieldEnabled,
        proxyConfig: ProxyConfig = _uiState.value.proxyConfig,
        fingerprintProtection: Boolean = _uiState.value.fingerprintProtection,
        backgroundPlayEnabled: Boolean = _uiState.value.appearanceConfig.backgroundPlayEnabled,
        blockShorts: Boolean = _uiState.value.appearanceConfig.blockShorts
    ) {
        app.pushExtensionConfig(
            shieldEnabled = shieldEnabled,
            proxyConfig = proxyConfig,
            fingerprintProtection = fingerprintProtection,
            backgroundPlayEnabled = backgroundPlayEnabled,
            blockShorts = blockShorts
        )
    }

    private fun enqueueBlockedHost(host: String) {
        synchronized(pendingBlockedHosts) {
            pendingBlockedHosts.add(host)
        }
        if (blockedFlushJob?.isActive != true) {
            blockedFlushJob = viewModelScope.launch {
                delay(250L)
                val batch = synchronized(pendingBlockedHosts) {
                    val copy = pendingBlockedHosts.toList()
                    pendingBlockedHosts.clear()
                    copy
                }
                if (batch.isEmpty()) return@launch
                val tab = managedTabs.getOrNull(activeTabIndex) ?: return@launch
                tab.blockedCount += batch.size
                val updatedStats = withContext(Dispatchers.IO) {
                    statsStore.incrementTrackersBlocked(batch.size.toLong())
                }
                _uiState.update { state ->
                    state.copy(
                        blockedTrackersCount = tab.blockedCount,
                        recentBlockedHosts = (batch.asReversed() + state.recentBlockedHosts).distinct().take(12),
                        privacyStats = updatedStats
                    )
                }
            }
        }
    }

    private fun createManagedTab(
        isPrivate: Boolean,
        initialUrl: String = "universal://home",
        profileId: String = _uiState.value.activeProfileId,
        contextId: String? = null,
        cloneId: String? = null,
        cloneName: String? = null,
        themeColor: String? = null,
        iconUrl: String? = null
    ): ManagedTab {
        val tabId = UUID.randomUUID().toString()
        val effectiveContext = if (isPrivate) null else (contextId ?: resolveProfileContextId(profileId))
        val session = createConfiguredSession(tabId, isPrivate, effectiveContext)
        openSession(session)
        val initialTitle = cloneName
            ?: if (UrlUtils.isHomeUrl(initialUrl)) "New Tab" else UrlUtils.displayHost(initialUrl)
        return ManagedTab(
            id = tabId,
            isPrivate = isPrivate,
            profileId = profileId,
            contextId = effectiveContext,
            url = initialUrl,
            title = initialTitle,
            cloneId = cloneId,
            cloneName = cloneName,
            themeColor = themeColor,
            iconUrl = iconUrl,
            session = session
        )
    }

    private fun openSession(session: GeckoSession) {
        if (!session.isOpen) {
            session.open(app.getGeckoRuntime())
        }
    }

    private fun findTab(tabId: String): ManagedTab? = managedTabs.firstOrNull { it.id == tabId }

    private fun isActiveTab(tabId: String): Boolean =
        managedTabs.getOrNull(activeTabIndex)?.id == tabId

    private fun buildTabSummaries(): List<TabUiSummary> = managedTabs.map { tab ->
        TabUiSummary(
            id = tab.id,
            title = tab.cloneName ?: tab.title,
            url = tab.url,
            isPrivate = tab.isPrivate,
            isLoading = tab.isLoading,
            blockedCount = tab.blockedCount,
            cloneId = tab.cloneId
        )
    }

    private fun buildCloneTabSummaries(): List<CloneTabSummary> {
        val activeId = managedTabs.getOrNull(activeTabIndex)?.id
        return managedTabs.mapNotNull { tab ->
            val cid = tab.cloneId ?: return@mapNotNull null
            CloneTabSummary(
                tabId = tab.id,
                cloneId = cid,
                name = tab.cloneName ?: tab.title,
                themeColor = tab.themeColor ?: "#38BDF8",
                iconUrl = tab.iconUrl ?: "",
                isActive = tab.id == activeId
            )
        }
    }

    private fun syncActiveTabToUi(bumpSessionVersion: Boolean = false) {
        val tab = managedTabs[activeTabIndex]
        managedTabs.forEachIndexed { idx, t ->
            runCatching { t.session.setActive(idx == activeTabIndex) }
        }
        _uiState.update { state ->
            state.copy(
                currentUrl = tab.url,
                pageTitle = tab.title,
                progress = tab.progress,
                isLoading = tab.isLoading,
                canGoBack = tab.canGoBack,
                canGoForward = tab.canGoForward,
                isSecure = tab.isSecure,
                isPrivateMode = tab.isPrivate,
                blockedTrackersCount = tab.blockedCount,
                desktopMode = tab.desktopMode,
                scriptsBlocked = tab.scriptsBlocked,
                isCurrentPageBookmarked = bookmarkStore.isBookmarked(tab.url),
                tabs = buildTabSummaries(),
                cloneTabs = buildCloneTabSummaries(),
                appThemeColor = tab.themeColor ?: "#38BDF8",
                activeTabId = tab.id,
                sessionVersion = if (bumpSessionVersion) state.sessionVersion + 1 else state.sessionVersion
            )
        }
    }

    private fun createConfiguredSession(
        tabId: String,
        privateMode: Boolean,
        contextId: String? = null
    ): GeckoSession {
        val settings = ProfileSessionFactory.buildSessionSettings(
            profileId = contextId ?: ProfileSessionFactory.MAIN_PROFILE_ID,
            isPrivate = privateMode,
            suspendMediaWhenInactive = !_uiState.value.appearanceConfig.backgroundPlayEnabled,
            useTrackingProtection = _uiState.value.shieldEnabled
        )
        return GeckoSession(settings).apply {
            navigationDelegate = object : GeckoSession.NavigationDelegate {
                override fun onLocationChange(
                    session: GeckoSession,
                    url: String?,
                    perms: MutableList<GeckoSession.PermissionDelegate.ContentPermission>,
                    hasUserGesture: Boolean
                ) {
                    if (url == null) return
                    val tab = findTab(tabId) ?: return
                    if (url == "about:blank" && UrlUtils.isHomeUrl(tab.url)) return
                    tab.url = url
                    tab.blockedCount = 0
                    if (isActiveTab(tabId)) {
                        _uiState.update {
                            it.copy(
                                currentUrl = url,
                                blockedTrackersCount = 0,
                                recentBlockedHosts = emptyList(),
                                isCurrentPageBookmarked = bookmarkStore.isBookmarked(url),
                                tabs = buildTabSummaries(),
                                detectedMedia = emptyList()
                            )
                        }
                    } else {
                        _uiState.update { it.copy(tabs = buildTabSummaries()) }
                    }
                }

                override fun onCanGoBack(session: GeckoSession, canGoBack: Boolean) {
                    val tab = findTab(tabId) ?: return
                    tab.canGoBack = canGoBack
                    if (isActiveTab(tabId)) _uiState.update { it.copy(canGoBack = canGoBack) }
                }

                override fun onCanGoForward(session: GeckoSession, canGoForward: Boolean) {
                    val tab = findTab(tabId) ?: return
                    tab.canGoForward = canGoForward
                    if (isActiveTab(tabId)) _uiState.update { it.copy(canGoForward = canGoForward) }
                }

                override fun onNewSession(session: GeckoSession, uri: String): GeckoResult<GeckoSession> {
                    val parent = findTab(tabId)
                    val parentPrivate = parent?.isPrivate ?: false
                    val created = createManagedTab(
                        isPrivate = parentPrivate,
                        initialUrl = uri,
                        profileId = parent?.profileId ?: _uiState.value.activeProfileId,
                        contextId = if (!parentPrivate) parent?.contextId else null
                    )
                    managedTabs.add(created)
                    activeTabIndex = managedTabs.lastIndex
                    syncActiveTabToUi(bumpSessionVersion = true)
                    return GeckoResult.fromValue(created.session)
                }
            }

            progressDelegate = object : GeckoSession.ProgressDelegate {
                override fun onPageStart(session: GeckoSession, url: String) {
                    val tab = findTab(tabId) ?: return
                    if (url == "about:blank" && UrlUtils.isHomeUrl(tab.url)) return
                    tab.isLoading = true
                    tab.progress = 12
                    if (isActiveTab(tabId)) {
                        _uiState.update { it.copy(isLoading = true, progress = 12, tabs = buildTabSummaries()) }
                    }
                }

                override fun onProgressChange(session: GeckoSession, progress: Int) {
                    val tab = findTab(tabId) ?: return
                    tab.progress = progress
                    tab.isLoading = progress in 1 until 100
                    if (isActiveTab(tabId)) {
                        _uiState.update { it.copy(progress = progress, isLoading = progress in 1 until 100) }
                    }
                }

                override fun onPageStop(session: GeckoSession, success: Boolean) {
                    val tab = findTab(tabId) ?: return
                    tab.isLoading = false
                    tab.progress = 100
                    if (!tab.isPrivate && !UrlUtils.isHomeUrl(tab.url)) {
                        val tSnap = tab.title
                        val uSnap = tab.url
                        viewModelScope.launch(Dispatchers.IO) {
                            val updated = historyStore.record(tSnap, uSnap)
                            _uiState.update { it.copy(history = updated) }
                        }
                    }
                    if (isActiveTab(tabId)) {
                        _uiState.update { it.copy(isLoading = false, progress = 100, tabs = buildTabSummaries()) }
                    } else {
                        _uiState.update { it.copy(tabs = buildTabSummaries()) }
                    }
                }

                override fun onSecurityChange(
                    session: GeckoSession,
                    securityInfo: GeckoSession.ProgressDelegate.SecurityInformation
                ) {
                    val tab = findTab(tabId) ?: return
                    tab.isSecure = securityInfo.isSecure
                    if (isActiveTab(tabId)) _uiState.update { it.copy(isSecure = securityInfo.isSecure) }
                }
            }

            contentDelegate = object : GeckoSession.ContentDelegate {
                override fun onTitleChange(session: GeckoSession, title: String?) {
                    val tab = findTab(tabId) ?: return
                    if (title.isNullOrBlank() || UrlUtils.isHomeUrl(tab.url)) return
                    tab.title = title
                    if (!tab.isPrivate) {
                        val uSnap = tab.url
                        viewModelScope.launch(Dispatchers.IO) {
                            val updated = historyStore.record(title, uSnap)
                            _uiState.update { it.copy(history = updated) }
                        }
                    }
                    if (isActiveTab(tabId)) {
                        _uiState.update { it.copy(pageTitle = title, tabs = buildTabSummaries()) }
                    } else {
                        _uiState.update { it.copy(tabs = buildTabSummaries()) }
                    }
                }

                override fun onFullScreen(session: GeckoSession, fullScreen: Boolean) {
                    if (isActiveTab(tabId)) {
                        _uiState.update { it.copy(isFullscreenVideo = fullScreen) }
                    }
                }

                override fun onExternalResponse(session: GeckoSession, response: WebResponse) {
                    val fileName = response.uri
                        .substringAfterLast('/')
                        .substringBefore('?')
                        .ifBlank { "download_${System.currentTimeMillis()}" }
                    val ketchResult = runCatching {
                        ketchBridge.enqueue(response.uri, fileName)
                        Toast.makeText(app, "Downloading $fileName", Toast.LENGTH_SHORT).show()
                    }
                    if (ketchResult.isFailure) {
                        DownloadHelper.enqueueDownload(app, response)?.let { record ->
                            val updated = downloadStore.add(record)
                            _uiState.update { it.copy(downloads = updated) }
                        }
                    }
                }

                override fun onCrash(session: GeckoSession) {
                    val tab = findTab(tabId) ?: return
                    if (!session.isOpen) session.open(app.getGeckoRuntime())
                    if (!UrlUtils.isHomeUrl(tab.url)) session.loadUri(tab.url)
                }
            }

            contentBlockingDelegate = object : ContentBlocking.Delegate {
                override fun onContentBlocked(session: GeckoSession, event: ContentBlocking.BlockEvent) {
                    val host = UrlUtils.displayHost(event.uri)
                    if (isActiveTab(tabId)) {
                        enqueueBlockedHost(host)
                    } else {
                        findTab(tabId)?.let { it.blockedCount++ }
                        viewModelScope.launch(Dispatchers.IO) {
                            val updatedStats = statsStore.incrementTrackersBlocked(1L)
                            _uiState.update { it.copy(privacyStats = updatedStats, tabs = buildTabSummaries()) }
                        }
                    }
                }
            }

            permissionDelegate = object : GeckoSession.PermissionDelegate {
                override fun onContentPermissionRequest(
                    session: GeckoSession,
                    perm: GeckoSession.PermissionDelegate.ContentPermission
                ): GeckoResult<Int> {
                    val result = GeckoResult<Int>()
                    val permLabel = when (perm.permission) {
                        GeckoSession.PermissionDelegate.PERMISSION_GEOLOCATION -> "location"
                        GeckoSession.PermissionDelegate.PERMISSION_DESKTOP_NOTIFICATION -> "notifications"
                        GeckoSession.PermissionDelegate.PERMISSION_PERSISTENT_STORAGE -> "persistent storage"
                        GeckoSession.PermissionDelegate.PERMISSION_AUTOPLAY_INAUDIBLE,
                        GeckoSession.PermissionDelegate.PERMISSION_AUTOPLAY_AUDIBLE -> {
                            result.complete(GeckoSession.PermissionDelegate.ContentPermission.VALUE_ALLOW)
                            return result
                        }
                        else -> "device access"
                    }
                    val host = UrlUtils.displayHost(perm.uri)
                    _uiState.update { state ->
                        state.copy(
                            pendingDialog = PendingDialog.SitePermission(
                                title = "Site Permission Request",
                                message = "$host wants to access $permLabel.",
                                onResolve = { allowed ->
                                    _uiState.update { it.copy(pendingDialog = null) }
                                    result.complete(
                                        if (allowed) GeckoSession.PermissionDelegate.ContentPermission.VALUE_ALLOW
                                        else GeckoSession.PermissionDelegate.ContentPermission.VALUE_DENY
                                    )
                                }
                            )
                        )
                    }
                    return result
                }

                override fun onMediaPermissionRequest(
                    session: GeckoSession,
                    uri: String,
                    video: Array<out GeckoSession.PermissionDelegate.MediaSource>?,
                    audio: Array<out GeckoSession.PermissionDelegate.MediaSource>?,
                    callback: GeckoSession.PermissionDelegate.MediaCallback
                ) {
                    val host = UrlUtils.displayHost(uri)
                    val kinds = buildList {
                        if (!video.isNullOrEmpty()) add("camera")
                        if (!audio.isNullOrEmpty()) add("microphone")
                    }.joinToString(" and ").ifBlank { "media" }
                    _uiState.update { state ->
                        state.copy(
                            pendingDialog = PendingDialog.SitePermission(
                                title = "Camera / Mic Request",
                                message = "$host is requesting access to your $kinds.",
                                onResolve = { allowed ->
                                    _uiState.update { it.copy(pendingDialog = null) }
                                    if (allowed) {
                                        callback.grant(video?.firstOrNull(), audio?.firstOrNull())
                                    } else {
                                        callback.reject()
                                    }
                                }
                            )
                        )
                    }
                }
            }

            promptDelegate = object : GeckoSession.PromptDelegate {
                override fun onAlertPrompt(
                    session: GeckoSession,
                    prompt: GeckoSession.PromptDelegate.AlertPrompt
                ): GeckoResult<GeckoSession.PromptDelegate.PromptResponse> {
                    val result = GeckoResult<GeckoSession.PromptDelegate.PromptResponse>()
                    _uiState.update {
                        it.copy(
                            pendingDialog = PendingDialog.JsAlert(
                                title = prompt.title ?: "Page Alert",
                                message = prompt.message ?: "",
                                onDismiss = {
                                    _uiState.update { s -> s.copy(pendingDialog = null) }
                                    result.complete(prompt.dismiss())
                                }
                            )
                        )
                    }
                    return result
                }

                override fun onButtonPrompt(
                    session: GeckoSession,
                    prompt: GeckoSession.PromptDelegate.ButtonPrompt
                ): GeckoResult<GeckoSession.PromptDelegate.PromptResponse> {
                    val result = GeckoResult<GeckoSession.PromptDelegate.PromptResponse>()
                    _uiState.update {
                        it.copy(
                            pendingDialog = PendingDialog.JsConfirm(
                                title = prompt.title ?: "Confirm",
                                message = prompt.message ?: "",
                                onResult = { confirmed ->
                                    _uiState.update { s -> s.copy(pendingDialog = null) }
                                    val btn = if (confirmed) {
                                        GeckoSession.PromptDelegate.ButtonPrompt.Type.POSITIVE
                                    } else {
                                        GeckoSession.PromptDelegate.ButtonPrompt.Type.NEGATIVE
                                    }
                                    result.complete(prompt.confirm(btn))
                                }
                            )
                        )
                    }
                    return result
                }

                override fun onTextPrompt(
                    session: GeckoSession,
                    prompt: GeckoSession.PromptDelegate.TextPrompt
                ): GeckoResult<GeckoSession.PromptDelegate.PromptResponse> {
                    val result = GeckoResult<GeckoSession.PromptDelegate.PromptResponse>()
                    _uiState.update {
                        it.copy(
                            pendingDialog = PendingDialog.JsPrompt(
                                title = prompt.title ?: "Prompt",
                                message = prompt.message ?: "",
                                defaultValue = prompt.defaultValue ?: "",
                                onResult = { text ->
                                    _uiState.update { s -> s.copy(pendingDialog = null) }
                                    result.complete(if (text != null) prompt.confirm(text) else prompt.dismiss())
                                }
                            )
                        )
                    }
                    return result
                }

                override fun onChoicePrompt(
                    session: GeckoSession,
                    prompt: GeckoSession.PromptDelegate.ChoicePrompt
                ): GeckoResult<GeckoSession.PromptDelegate.PromptResponse> {
                    val result = GeckoResult<GeckoSession.PromptDelegate.PromptResponse>()
                    val choices = prompt.choices.toList()
                    _uiState.update {
                        it.copy(
                            pendingDialog = PendingDialog.ChoiceDialog(
                                title = prompt.title ?: "Select Option",
                                items = choices.map { c -> c.label },
                                onSelect = { idx ->
                                    _uiState.update { s -> s.copy(pendingDialog = null) }
                                    val chosen = choices.getOrNull(idx)
                                    result.complete(if (chosen != null) prompt.confirm(chosen) else prompt.dismiss())
                                },
                                onCancel = {
                                    _uiState.update { s -> s.copy(pendingDialog = null) }
                                    result.complete(prompt.dismiss())
                                }
                            )
                        )
                    }
                    return result
                }
            }

            mediaSessionDelegate = object : MediaSession.Delegate {
                override fun onActivated(session: GeckoSession, mediaSession: MediaSession) {
                    MediaSessionBridge.activeMediaSession = mediaSession
                }

                override fun onDeactivated(session: GeckoSession, mediaSession: MediaSession) {
                    if (MediaSessionBridge.activeMediaSession === mediaSession) {
                        MediaSessionBridge.activeMediaSession = null
                        MediaSessionBridge.isPlaying = false
                        _uiState.update { it.copy(isMediaPlaying = false) }
                        MediaPlaybackService.notifyStop(app)
                    }
                }

                override fun onMetadata(
                    session: GeckoSession,
                    mediaSession: MediaSession,
                    meta: MediaSession.Metadata
                ) {
                    val title = meta.title?.takeIf { it.isNotBlank() } ?: _uiState.value.pageTitle
                    MediaSessionBridge.currentTitle = title
                    if (_uiState.value.isMediaPlaying) {
                        MediaPlaybackService.notifyUpdate(app)
                    }
                }

                override fun onPlay(session: GeckoSession, mediaSession: MediaSession) {
                    MediaSessionBridge.activeMediaSession = mediaSession
                    MediaSessionBridge.isPlaying = true
                    if (MediaSessionBridge.currentTitle.isBlank()) {
                        MediaSessionBridge.currentTitle = _uiState.value.pageTitle
                    }
                    _uiState.update { it.copy(isMediaPlaying = true) }
                    MediaPlaybackService.notifyUpdate(app)
                }

                override fun onPause(session: GeckoSession, mediaSession: MediaSession) {
                    MediaSessionBridge.isPlaying = false
                    _uiState.update { it.copy(isMediaPlaying = false) }
                    MediaPlaybackService.notifyUpdate(app)
                }

                override fun onStop(session: GeckoSession, mediaSession: MediaSession) {
                    MediaSessionBridge.isPlaying = false
                    _uiState.update { it.copy(isMediaPlaying = false) }
                    MediaPlaybackService.notifyStop(app)
                }
            }
        }
    }

    fun setSuiteApp(app: SuiteApp) {
        _uiState.update { it.copy(workspace = ActiveWorkspace.BROWSER, activeSuiteApp = app) }
    }

    fun newTab(url: String = "universal://home", isPrivate: Boolean = false) {
        val activeProfCtx = if (isPrivate) null else resolveActiveProfileContextId()
        val created = createManagedTab(isPrivate = isPrivate, initialUrl = url, contextId = activeProfCtx)
        managedTabs.add(created)
        activeTabIndex = managedTabs.lastIndex
        _uiState.update { it.copy(workspace = ActiveWorkspace.BROWSER) }
        syncActiveTabToUi(bumpSessionVersion = true)
        if (!UrlUtils.isHomeUrl(url)) loadInput(url)
    }

    fun switchTab(tabId: String) {
        val idx = managedTabs.indexOfFirst { it.id == tabId }
        if (idx >= 0 && idx != activeTabIndex) {
            activeTabIndex = idx
            syncActiveTabToUi(bumpSessionVersion = true)
        }
    }

    fun closeTab(tabId: String) {
        val idx = managedTabs.indexOfFirst { it.id == tabId }
        if (idx < 0) return
        val removed = managedTabs.removeAt(idx)
        if (removed.session.isOpen) removed.session.close()
        if (managedTabs.isEmpty()) {
            managedTabs.add(
                createManagedTab(
                    isPrivate = false,
                    initialUrl = "universal://home",
                    profileId = _uiState.value.activeProfileId,
                    contextId = resolveActiveProfileContextId()
                )
            )
            activeTabIndex = 0
        } else if (activeTabIndex >= managedTabs.size) {
            activeTabIndex = managedTabs.lastIndex
        } else if (idx < activeTabIndex) {
            activeTabIndex--
        }
        syncActiveTabToUi(bumpSessionVersion = true)
    }

    fun toggleShield(enabled: Boolean) {
        managedTabs.forEach { tab ->
            runCatching { tab.session.settings.useTrackingProtection = enabled }
        }
        _uiState.update { it.copy(shieldEnabled = enabled) }
        pushCurrentExtensionConfig(shieldEnabled = enabled)
        if (!UrlUtils.isHomeUrl(_uiState.value.currentUrl)) geckoSession.reload()
    }

    fun toggleHttpsOnly(enabled: Boolean) {
        app.getGeckoRuntime().settings.allowInsecureConnections = if (enabled) {
            GeckoRuntimeSettings.HTTPS_ONLY
        } else {
            GeckoRuntimeSettings.ALLOW_ALL
        }
        _uiState.update { it.copy(httpsOnlyEnabled = enabled) }
    }

    fun clearProxyCredentials() {
        viewModelScope.launch(Dispatchers.IO) { runCatching { proxyStore.clearCredentials() } }
        val cleared = _uiState.value.proxyConfig.copy(username = "", password = "")
        _uiState.update { it.copy(proxyConfig = cleared, proxyStatusMessage = "Proxy credentials cleared") }
    }

    fun resetAppearance() {
        val reset = appearanceStore.resetAppearance(_uiState.value.appearanceConfig)
        _uiState.update { it.copy(appearanceConfig = reset) }
    }

    fun resetPrivacyStats() {
        val fresh = statsStore.resetStats()
        _uiState.update { it.copy(privacyStats = fresh, blockedTrackersCount = 0, recentBlockedHosts = emptyList()) }
    }

    fun toggleFingerprintProtection(enabled: Boolean) {
        statsStore.setFingerprintProtection(enabled)
        _uiState.update { it.copy(fingerprintProtection = enabled) }
        pushCurrentExtensionConfig(fingerprintProtection = enabled)
    }

    fun toggleBlockScripts(blocked: Boolean) {
        val tab = managedTabs[activeTabIndex]
        tab.scriptsBlocked = blocked
        tab.session.settings.allowJavascript = !blocked
        _uiState.update { it.copy(scriptsBlocked = blocked) }
        if (!UrlUtils.isHomeUrl(tab.url)) tab.session.reload()
    }

    fun togglePrivateMode(privateMode: Boolean) {
        val existingIdx = managedTabs.indexOfFirst { it.isPrivate == privateMode }
        when {
            existingIdx >= 0 && managedTabs[activeTabIndex].isPrivate != privateMode ->
                switchTab(managedTabs[existingIdx].id)
            managedTabs[activeTabIndex].isPrivate == privateMode -> Unit
            else -> newTab(_uiState.value.currentUrl, isPrivate = privateMode)
        }
    }

    fun updateProxyConfig(newConfig: ProxyConfig) {
        vpnJob?.cancel()
        viewModelScope.launch(Dispatchers.IO) { runCatching { proxyStore.save(newConfig) } }
        val statusMsg = if (newConfig.enabled && newConfig.host.isNotBlank()) {
            "Proxy active: ${newConfig.type.uppercase(Locale.ROOT)} ${newConfig.host}:${newConfig.port}"
        } else {
            "Proxy disabled"
        }
        _uiState.update {
            it.copy(
                proxyConfig = newConfig,
                proxyStatusMessage = statusMsg,
                vpnVerifiedIp = if (!newConfig.enabled) "" else it.vpnVerifiedIp,
                vpnVerifiedCountry = if (!newConfig.enabled) "" else it.vpnVerifiedCountry,
                vpnLatencyMs = if (!newConfig.enabled) 0L else it.vpnLatencyMs
            )
        }
        pushCurrentExtensionConfig(proxyConfig = newConfig)
        if (newConfig.enabled && newConfig.host.isNotBlank()) {
            vpnJob = viewModelScope.launch {
                val probe = vpnManager.probeConnection(
                    proxyHost = newConfig.host,
                    proxyPort = newConfig.port,
                    proxyType = newConfig.type,
                    username = newConfig.username,
                    password = newConfig.password
                )
                if (probe.ok) {
                    _uiState.update {
                        it.copy(
                            vpnVerifiedIp = probe.ip,
                            vpnVerifiedCountry = probe.country,
                            vpnLatencyMs = probe.latencyMs,
                            proxyStatusMessage = "Connected: ${probe.ip} (${probe.latencyMs}ms)"
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(proxyStatusMessage = "Proxy check failed: ${probe.error ?: "Unreachable"}")
                    }
                }
                syncTelemetryAndWidgets()
            }
        } else {
            syncTelemetryAndWidgets()
        }
    }

    fun autoConnectFreeProxy() {
        vpnJob?.cancel()
        _uiState.update {
            it.copy(isFetchingFreeProxies = true, proxyStatusMessage = "Scanning & testing live proxy nodes…")
        }
        vpnJob = viewModelScope.launch {
            val nodes = withContext(Dispatchers.IO) { FreeProxyFetcher.fetchAndTestFastest() }
            if (nodes.isEmpty()) {
                _uiState.update {
                    it.copy(
                        isFetchingFreeProxies = false,
                        freeProxyNodes = emptyList(),
                        proxyStatusMessage = "No reachable free proxies found right now"
                    )
                }
                return@launch
            }
            val best = nodes.first()
            val cfg = ProxyConfig(
                enabled = true,
                type = best.type,
                host = best.host,
                port = best.port
            )
            withContext(Dispatchers.IO) { runCatching { proxyStore.save(cfg) } }
            _uiState.update {
                it.copy(
                    isFetchingFreeProxies = false,
                    freeProxyNodes = nodes,
                    proxyConfig = cfg,
                    vpnVerifiedIp = best.exitIp,
                    vpnVerifiedCountry = best.country,
                    vpnLatencyMs = best.pingMs,
                    proxyStatusMessage = "Connected: ${best.exitIp.ifBlank { best.host }} (${best.pingMs}ms)"
                )
            }
            pushCurrentExtensionConfig(proxyConfig = cfg)
            syncTelemetryAndWidgets()
        }
    }

    fun connectToFreeProxy(node: FreeProxyNode) {
        vpnJob?.cancel()
        _uiState.update { it.copy(proxyStatusMessage = "Testing ${node.host}:${node.port}…") }
        vpnJob = viewModelScope.launch {
            val probe = vpnManager.probeConnection(
                proxyHost = node.host,
                proxyPort = node.port,
                proxyType = node.type
            )
            if (probe.ok) {
                val cfg = ProxyConfig(enabled = true, type = node.type, host = node.host, port = node.port)
                withContext(Dispatchers.IO) { runCatching { proxyStore.save(cfg) } }
                _uiState.update {
                    it.copy(
                        proxyConfig = cfg,
                        vpnVerifiedIp = probe.ip,
                        vpnVerifiedCountry = probe.country,
                        vpnLatencyMs = probe.latencyMs,
                        proxyStatusMessage = "Connected: ${probe.ip} (${probe.latencyMs}ms)"
                    )
                }
                pushCurrentExtensionConfig(proxyConfig = cfg)
            } else {
                _uiState.update {
                    it.copy(proxyStatusMessage = "Node failed: ${probe.error ?: "Unreachable"}")
                }
            }
            syncTelemetryAndWidgets()
        }
    }

    fun disconnectProxy() {
        vpnJob?.cancel()
        vpnJob = viewModelScope.launch {
            vpnManager.disconnectWireGuard()
            val disabled = _uiState.value.proxyConfig.copy(enabled = false)
            withContext(Dispatchers.IO) { runCatching { proxyStore.save(disabled) } }
            _uiState.update {
                it.copy(
                    proxyConfig = disabled,
                    vpnVerifiedIp = "",
                    vpnVerifiedCountry = "",
                    vpnLatencyMs = 0L,
                    proxyStatusMessage = "Disconnected"
                )
            }
            pushCurrentExtensionConfig(proxyConfig = disabled)
            syncTelemetryAndWidgets()
        }
    }

    fun connectWireGuard(confText: String) {
        vpnJob?.cancel()
        _uiState.update { it.copy(proxyStatusMessage = "Starting WireGuard tunnel…") }
        vpnJob = viewModelScope.launch {
            val result = vpnManager.connectWireGuard(confText)
            result.onSuccess { probe ->
                _uiState.update {
                    it.copy(
                        vpnVerifiedIp = probe.ip,
                        vpnVerifiedCountry = probe.country,
                        vpnLatencyMs = probe.latencyMs,
                        proxyStatusMessage = "WireGuard ON: ${probe.ip} (${probe.latencyMs}ms)"
                    )
                }
            }.onFailure { err ->
                _uiState.update {
                    it.copy(proxyStatusMessage = "WireGuard failed: ${err.message ?: "Error"}")
                }
            }
            syncTelemetryAndWidgets()
        }
    }

    fun setSearchEngine(engine: SearchEngine) {
        statsStore.setSearchEngine(engine)
        _uiState.update { it.copy(searchEngine = engine) }
    }

    fun updateAppearanceConfig(config: AppearanceConfig) {
        appearanceStore.save(config)
        _uiState.update { it.copy(appearanceConfig = config) }
    }

    fun clearAllBrowsingData() {
        // Close all active GeckoSessions before clearData() so open sessions cannot re-accumulate cleared cookies/storage.
        managedTabs.forEach { tab ->
            runCatching { if (tab.session.isOpen) tab.session.close() }
        }
        managedTabs.clear()
        synchronized(pendingBlockedHosts) { pendingBlockedHosts.clear() }
        runCatching {
            app.getGeckoRuntime().storageController.clearData(StorageController.ClearFlags.ALL)
        }
        val cleanTab = createManagedTab(
            isPrivate = false,
            initialUrl = "universal://home",
            profileId = _uiState.value.activeProfileId,
            contextId = resolveActiveProfileContextId()
        )
        managedTabs.add(cleanTab)
        activeTabIndex = 0
        _uiState.update {
            it.copy(
                history = historyStore.clearAll(),
                recentBlockedHosts = emptyList(),
                findInPageQuery = null,
                findMatchesCount = 0
            )
        }
        syncActiveTabToUi(bumpSessionVersion = true)
    }

    fun openFindInPage() {
        _uiState.update { it.copy(findInPageQuery = "", findMatchesCount = 0) }
    }

    fun updateFindInPage(query: String) {
        _uiState.update { it.copy(findInPageQuery = query) }
        if (query.isBlank()) {
            geckoSession.finder.clear()
            _uiState.update { it.copy(findMatchesCount = 0) }
            return
        }
        geckoSession.finder.find(query, 0).accept { res ->
            _uiState.update { it.copy(findMatchesCount = res?.total ?: 0) }
        }
    }

    fun findNext() {
        val query = _uiState.value.findInPageQuery.orEmpty()
        if (query.isNotBlank()) geckoSession.finder.find(query, 0)
    }

    fun findPrevious() {
        val query = _uiState.value.findInPageQuery.orEmpty()
        if (query.isNotBlank()) geckoSession.finder.find(query, GeckoSession.FINDER_FIND_BACKWARDS)
    }

    fun closeFindInPage() {
        geckoSession.finder.clear()
        _uiState.update { it.copy(findInPageQuery = null, findMatchesCount = 0) }
    }

    fun enqueueDirectDownload(url: String) {
        DownloadHelper.enqueueDirectUrl(app, url)?.let { record ->
            _uiState.update { it.copy(downloads = downloadStore.add(record)) }
        }
    }

    fun downloadCurrentYouTube(audioOnly: Boolean) {
        val state = _uiState.value
        val url = state.currentUrl
        if (!url.startsWith("http")) {
            Toast.makeText(app, "Open a video page first", Toast.LENGTH_SHORT).show()
            return
        }
        val title = state.pageTitle.ifBlank { UrlUtils.displayHost(url) }
        mediaDownloadEngine.start(url, title, if (audioOnly) RabbitMediaKind.AUDIO else RabbitMediaKind.VIDEO)
        Toast.makeText(
            app,
            if (audioOnly) "Downloading MP3 to Downloads/RabbitBrowser/Audio…"
            else "Downloading merged MP4 to Downloads/RabbitBrowser/Videos…",
            Toast.LENGTH_SHORT
        ).show()
    }

    fun playCurrentYouTubeAdFreeInVlc() {
        val url = _uiState.value.currentUrl
        if (!YouTubeStreamExtractor.isYouTubeVideoUrl(url)) return
        _uiState.update { it.copy(isExtractingYouTube = true) }
        viewModelScope.launch {
            val streams = withContext(Dispatchers.IO) { YouTubeStreamExtractor.extractStreams(url) }
            _uiState.update { it.copy(isExtractingYouTube = false) }
            val playUrl = streams?.videoUrl ?: streams?.audioUrl
            if (playUrl != null && streams != null) {
                openVlcWorkspace(playUrl, streams.title)
            } else {
                Toast.makeText(app, "Could not open stream in VLC", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun startSleepTimer(minutes: Int) {
        sleepTimerJob?.cancel()
        if (minutes <= 0) {
            _uiState.update { it.copy(sleepTimerMinutesRemaining = null) }
            return
        }
        sleepTimerJob = viewModelScope.launch {
            var remaining = minutes
            while (remaining > 0) {
                _uiState.update { it.copy(sleepTimerMinutesRemaining = remaining) }
                delay(60_000L)
                remaining--
            }
            _uiState.update { it.copy(sleepTimerMinutesRemaining = null, isMediaPlaying = false) }
            MediaSessionBridge.activeMediaSession?.pause()
            MediaPlaybackService.notifyStop(app)
            Toast.makeText(app, "Sleep timer ended — playback paused", Toast.LENGTH_SHORT).show()
        }
    }

    fun loadInitialUrlIfNeeded(intentUrl: String?, standalonePwa: Boolean = false) {
        val target = intentUrl?.takeIf { it.isNotBlank() }
        if (target != null) {
            hasLoadedInitialPage = true
            _uiState.update {
                it.copy(workspace = if (standalonePwa) ActiveWorkspace.STANDALONE_PWA else ActiveWorkspace.BROWSER)
            }
            loadInput(target)
        } else if (!hasLoadedInitialPage) {
            hasLoadedInitialPage = true
            goHome()
        }
    }

    fun loadInput(rawInput: String) {
        val url = UrlUtils.toNavigableUrl(rawInput, _uiState.value.searchEngine)
        val tab = managedTabs[activeTabIndex]
        tab.url = url
        if (UrlUtils.isHomeUrl(url)) {
            tab.title = "New Tab"
            tab.isLoading = false
            tab.progress = 100
            syncActiveTabToUi()
            return
        }
        _uiState.update {
            it.copy(
                currentUrl = url,
                isCurrentPageBookmarked = bookmarkStore.isBookmarked(url),
                tabs = buildTabSummaries()
            )
        }
        geckoSession.loadUri(url)
    }

    fun openWebApp(webApp: InstalledWebApp) {
        _uiState.update { it.copy(workspace = ActiveWorkspace.STANDALONE_PWA) }
        loadInput(webApp.url)
    }

    fun installCurrentPageAsWebApp() {
        val state = _uiState.value
        installWebApp(state.pageTitle, state.currentUrl)
    }

    fun installWebApp(name: String, url: String) {
        val state = _uiState.value
        val normalized = UrlUtils.toNavigableUrl(url)
        val updated = webAppStore.install(
            name = name.trim().ifBlank { UrlUtils.displayHost(normalized) },
            url = normalized,
            profileId = state.activeProfileId
        )
        _uiState.update { it.copy(installedWebApps = updated) }
    }

    fun uninstallWebApp(id: String) {
        val updated = webAppStore.uninstall(id, _uiState.value.activeProfileId)
        _uiState.update { it.copy(installedWebApps = updated) }
    }

    fun removeDownloadRecord(downloadId: Long) {
        _uiState.update { it.copy(downloads = downloadStore.remove(downloadId)) }
    }

    fun removeHistoryItem(id: String) {
        _uiState.update { it.copy(history = historyStore.remove(id)) }
    }

    fun clearHistory() {
        _uiState.update { it.copy(history = historyStore.clearAll()) }
    }

    fun cloneApp(name: String, url: String, useProfileLogin: Boolean = true) {
        val state = _uiState.value
        val profile = state.profiles.firstOrNull { it.id == state.activeProfileId }
        val updated = clonedAppStore.cloneApp(
            name = name,
            url = UrlUtils.toNavigableUrl(url),
            profileId = state.activeProfileId,
            profileContextId = profile?.contextId ?: state.activeProfileId,
            useProfileLogin = useProfileLogin
        )
        _uiState.update { s -> s.copy(clonedApps = updated.filter { it.profileId == s.activeProfileId }) }
    }

    fun renameClonedApp(id: String, newName: String) {
        val updated = clonedAppStore.rename(id, newName)
        managedTabs.filter { it.cloneId == id }.forEach { it.cloneName = newName.trim().take(60) }
        _uiState.update { s ->
            s.copy(
                clonedApps = updated.filter { it.profileId == s.activeProfileId },
                cloneTabs = buildCloneTabSummaries(),
                tabs = buildTabSummaries()
            )
        }
    }

    fun pauseKetchDownload(id: Int): Result<Unit> = runCatching { ketchBridge.pause(id) }
    fun resumeKetchDownload(id: Int): Result<Unit> = runCatching { ketchBridge.resume(id) }
    fun cancelKetchDownload(id: Int): Result<Unit> = runCatching { ketchBridge.cancel(id) }
    fun retryKetchDownload(id: Int): Result<Unit> = runCatching { ketchBridge.retry(id) }
    fun deleteKetchDownload(id: Int): Result<Unit> = runCatching { ketchBridge.clear(id) }

    fun pauseMediaDownload(id: String) = mediaDownloadEngine.pause(id)
    fun resumeMediaDownload(id: String) = mediaDownloadEngine.resume(id)
    fun cancelMediaDownload(id: String) = mediaDownloadEngine.cancel(id)
    fun retryMediaDownload(id: String) = mediaDownloadEngine.retry(id)
    fun removeMediaDownload(id: String) = mediaDownloadEngine.remove(id)

    fun downloadCurrentPageMedia(kind: RabbitMediaKind) {
        val state = _uiState.value
        val url = state.currentUrl
        if (UrlUtils.isHomeUrl(url) || !url.startsWith("http")) {
            Toast.makeText(app, "Open a video or audio page first", Toast.LENGTH_SHORT).show()
            return
        }
        val title = state.pageTitle.ifBlank { UrlUtils.displayHost(url) }
        mediaDownloadEngine.start(url, title, kind)
        Toast.makeText(
            app,
            if (kind == RabbitMediaKind.AUDIO) "Downloading audio (MP3)…" else "Downloading video + audio (MP4)…",
            Toast.LENGTH_SHORT
        ).show()
    }

    fun downloadDetectedMedia(url: String, kind: RabbitMediaKind, title: String = "") {
        if (url.isBlank()) return
        val resolvedTitle = title.ifBlank { _uiState.value.pageTitle.ifBlank { "Media" } }
        mediaDownloadEngine.start(url, resolvedTitle, kind)
    }

    fun importPlaylistFromUrl(rawUrl: String) {
        val url = UrlUtils.toNavigableUrl(rawUrl)
        if (!url.startsWith("http")) {
            _uiState.update { it.copy(playlistImportMessage = "Enter a valid playlist URL") }
            return
        }
        if (_uiState.value.isImportingPlaylist) return
        _uiState.update { it.copy(isImportingPlaylist = true, playlistImportMessage = null) }
        viewModelScope.launch {
            val imported = withContext(Dispatchers.IO) { mediaDownloadEngine.importPlaylist(url) }
            if (imported == null) {
                _uiState.update {
                    it.copy(
                        isImportingPlaylist = false,
                        playlistImportMessage = "Could not read this playlist (is yt-dlp available?)"
                    )
                }
                return@launch
            }
            val tracks = imported.entries.map { entry ->
                PlaylistTrack(
                    title = entry.title.ifBlank { entry.url },
                    url = entry.url,
                    detectedPlatform = PlaylistCsvParser.detectPlatform(entry.url, _uiState.value.customPlatforms),
                    durationSeconds = entry.durationSeconds,
                    thumbnailUrl = entry.thumbnailUrl
                )
            }
            val merged = (tracks + _uiState.value.playlistTracks).distinctBy { it.url }.take(400)
            playlistStore.saveTracks(merged)
            _uiState.update {
                it.copy(
                    isImportingPlaylist = false,
                    playlistTracks = merged,
                    playlistImportMessage = "Imported ${tracks.size} tracks from \"${imported.title}\""
                )
            }
        }
    }

    fun downloadWholePlaylist(audioOnly: Boolean, playlistName: String? = null) {
        val state = _uiState.value
        if (state.playlistTracks.isEmpty()) {
            Toast.makeText(app, "Import or add playlist tracks first", Toast.LENGTH_SHORT).show()
            return
        }
        val kind = if (audioOnly) RabbitMediaKind.AUDIO else RabbitMediaKind.VIDEO
        val name = playlistName?.takeIf { it.isNotBlank() } ?: "Rabbit Playlist"
        val entries = state.playlistTracks.map {
            PlaylistImportEntry(
                title = it.title,
                url = it.url,
                durationSeconds = it.durationSeconds,
                thumbnailUrl = it.thumbnailUrl
            )
        }
        mediaDownloadEngine.startPlaylist(name, entries, kind)
        Toast.makeText(app, "Queued ${entries.size} items into Downloads/RabbitBrowser/$name", Toast.LENGTH_SHORT).show()
    }

    fun convertAndLaunchApp(name: String, url: String, isolated: Boolean) {
        val cleanUrl = UrlUtils.toNavigableUrl(url)
        viewModelScope.launch {
            val extracted = withContext(Dispatchers.IO) {
                WebAppManifestExtractor.extract(cleanUrl, name)
            }
            val state = _uiState.value
            val profile = state.profiles.firstOrNull { it.id == state.activeProfileId }
            val updated = clonedAppStore.cloneApp(
                name = name.ifBlank { extracted.name },
                url = extracted.url,
                profileId = state.activeProfileId,
                profileContextId = profile?.contextId ?: state.activeProfileId,
                useProfileLogin = !isolated,
                themeColor = extracted.themeColorHex,
                iconUrl = extracted.iconUrl
            )
            val filtered = updated.filter { it.profileId == state.activeProfileId }
            _uiState.update { it.copy(clonedApps = filtered) }
            val created = filtered.firstOrNull()
            if (created != null) {
                launchClonedApp(created)
            }
        }
    }

    fun launchClonedApp(clone: ClonedApp) {
        val existing = managedTabs.firstOrNull { it.cloneId == clone.id }
        if (existing != null) {
            val idx = managedTabs.indexOf(existing)
            if (idx != activeTabIndex) {
                activeTabIndex = idx
                syncActiveTabToUi(bumpSessionVersion = true)
            }
            _uiState.update { it.copy(workspace = ActiveWorkspace.STANDALONE_PWA, appThemeColor = clone.themeColor) }
            if (UrlUtils.isHomeUrl(existing.url) && !UrlUtils.isHomeUrl(clone.url)) {
                existing.session.loadUri(clone.url)
            }
            return
        }
        val resolvedContext = clone.contextId.ifBlank {
            if (clone.usesProfileLogin) resolveProfileContextId(clone.profileId)
            else ProfileSessionFactory.buildContextId(clone.profileId, clone.id.take(8))
        }
        val created = createManagedTab(
            isPrivate = false,
            initialUrl = clone.url,
            profileId = clone.profileId,
            contextId = resolvedContext,
            cloneId = clone.id,
            cloneName = clone.name,
            themeColor = clone.themeColor,
            iconUrl = clone.iconUrl
        )
        managedTabs.add(created)
        activeTabIndex = managedTabs.lastIndex
        _uiState.update { it.copy(workspace = ActiveWorkspace.STANDALONE_PWA, appThemeColor = clone.themeColor) }
        syncActiveTabToUi(bumpSessionVersion = true)
        created.session.loadUri(clone.url)
    }

    fun removeClonedApp(id: String) {
        val removedClone = _uiState.value.clonedApps.firstOrNull { it.id == id }
        val updatedAll = clonedAppStore.remove(id)
        managedTabs.filter { it.cloneId == id }.forEach { tab ->
            managedTabs.remove(tab)
            runCatching { tab.session.close() }
        }
        if (removedClone != null && !removedClone.usesProfileLogin && removedClone.contextId.isNotBlank()) {
            runCatching { app.getGeckoRuntime().storageController.clearDataForSessionContext(removedClone.contextId) }
        }
        if (managedTabs.isEmpty()) {
            managedTabs.add(
                createManagedTab(
                    isPrivate = false,
                    initialUrl = "universal://home",
                    profileId = _uiState.value.activeProfileId,
                    contextId = resolveActiveProfileContextId()
                )
            )
        }
        activeTabIndex = activeTabIndex.coerceIn(0, managedTabs.lastIndex)
        _uiState.update { s -> s.copy(clonedApps = updatedAll.filter { it.profileId == s.activeProfileId }) }
        syncActiveTabToUi(bumpSessionVersion = true)
    }

    fun createProfile(name: String, emoji: String = "👤") {
        val updated = profileStore.create(name, emoji)
        val created = updated.lastOrNull() ?: return
        _uiState.update { it.copy(profiles = updated) }
        switchProfile(created.id)
    }

    fun switchProfile(profileId: String) {
        val profile = _uiState.value.profiles.firstOrNull { it.id == profileId } ?: return
        profileStore.setActiveId(profile.id)
        val existingIdx = managedTabs.indexOfFirst { !it.isPrivate && it.profileId == profile.id && it.cloneId == null }
        if (existingIdx >= 0) {
            activeTabIndex = existingIdx
        } else {
            val tab = createManagedTab(
                isPrivate = false,
                initialUrl = "universal://home",
                profileId = profile.id,
                contextId = profile.contextId
            )
            managedTabs.add(tab)
            activeTabIndex = managedTabs.lastIndex
        }
        val profileApps = runCatching { webAppStore.getAll(profile.id) }.getOrDefault(emptyList())
        val profileClones = runCatching { clonedAppStore.getAll(profile.id) }.getOrDefault(emptyList())
        _uiState.update {
            it.copy(
                activeProfileId = profile.id,
                installedWebApps = profileApps,
                clonedApps = profileClones,
                workspace = ActiveWorkspace.BROWSER
            )
        }
        syncActiveTabToUi(bumpSessionVersion = true)
        syncTelemetryAndWidgets()
    }

    fun deleteProfile(profileId: String) {
        if (profileId == "profile_main" || _uiState.value.profiles.size <= 1) return
        val targetContext = _uiState.value.profiles.firstOrNull { it.id == profileId }?.contextId ?: profileId
        managedTabs.filter { !it.isPrivate && it.profileId == profileId }.forEach { tab ->
            managedTabs.remove(tab)
            runCatching { tab.session.close() }
        }
        runCatching {
            val sc = app.getGeckoRuntime().storageController
            sc.clearDataForSessionContext(targetContext)
            webAppStore.getAll(profileId).forEach {
                sc.clearDataForSessionContext(ProfileSessionFactory.buildContextId(profileId, it.id))
            }
            clonedAppStore.getAll(profileId).forEach {
                if (!it.usesProfileLogin && it.contextId.isNotBlank()) sc.clearDataForSessionContext(it.contextId)
            }
        }
        webAppStore.clearProfile(profileId)
        clonedAppStore.clearProfile(profileId)
        val remainingProfiles = profileStore.remove(profileId)
        val nextActive = profileStore.getActiveId()
        if (managedTabs.isEmpty()) {
            managedTabs.add(
                createManagedTab(
                    isPrivate = false,
                    initialUrl = "universal://home",
                    profileId = nextActive,
                    contextId = resolveProfileContextId(nextActive)
                )
            )
        }
        activeTabIndex = activeTabIndex.coerceIn(0, managedTabs.lastIndex)
        _uiState.update {
            it.copy(
                profiles = remainingProfiles,
                activeProfileId = nextActive,
                installedWebApps = webAppStore.getAll(nextActive),
                clonedApps = clonedAppStore.getAll(nextActive)
            )
        }
        syncActiveTabToUi(bumpSessionVersion = true)
        syncTelemetryAndWidgets()
    }

    fun syncTelemetryAndWidgets() {
        val s = _uiState.value
        val activeProf = s.profiles.firstOrNull { it.id == s.activeProfileId }
        val vpnUp = s.wireGuardStatus.isUp || (s.proxyConfig.enabled && s.vpnVerifiedIp.isNotBlank())
        viewModelScope.launch(Dispatchers.IO) {
            RealTelemetryStore.writeSnapshot(app) { cur ->
                cur.copy(
                    trackersBlocked = s.privacyStats.totalTrackersBlocked,
                    activeProfileId = s.activeProfileId,
                    activeProfileName = activeProf?.name ?: "Main Profile",
                    vpnConnected = vpnUp,
                    vpnIp = s.vpnVerifiedIp,
                    vpnCountry = s.vpnVerifiedCountry,
                    vpnLatencyMs = s.vpnLatencyMs,
                    activeDownloadsCount = s.liveDownloads.count { it.status == Status.PROGRESS || it.status == Status.QUEUED }
                )
            }
            runCatching { RabbitQuickWidget().updateAll(app) }
            runCatching { RabbitAppsVpnWidget().updateAll(app) }
        }
    }

    fun openEmbeddedNativeApp() {
        _uiState.update { it.copy(workspace = ActiveWorkspace.EMBEDDED_NATIVE_APP) }
    }

    fun returnToBrowser(optionalUrl: String? = null) {
        _uiState.update { it.copy(workspace = ActiveWorkspace.BROWSER) }
        if (!optionalUrl.isNullOrBlank()) loadInput(optionalUrl)
    }

    fun goBack() {
        if (_uiState.value.canGoBack) geckoSession.goBack()
    }

    fun goForward() {
        if (_uiState.value.canGoForward) geckoSession.goForward()
    }

    fun reloadOrStop() {
        if (UrlUtils.isHomeUrl(_uiState.value.currentUrl)) return
        if (_uiState.value.isLoading) geckoSession.stop() else geckoSession.reload()
    }

    fun goHome() {
        val tab = managedTabs[activeTabIndex]
        tab.url = "universal://home"
        tab.title = "New Tab"
        tab.isLoading = false
        tab.progress = 100
        tab.session.stop()
        tab.session.loadUri("about:blank")
        _uiState.update { it.copy(workspace = ActiveWorkspace.BROWSER) }
        syncActiveTabToUi()
    }

    fun toggleDesktopMode() {
        val tab = managedTabs[activeTabIndex]
        val next = !tab.desktopMode
        tab.desktopMode = next
        tab.session.settings.userAgentMode = if (next) {
            GeckoSessionSettings.USER_AGENT_MODE_DESKTOP
        } else {
            GeckoSessionSettings.USER_AGENT_MODE_MOBILE
        }
        _uiState.update { it.copy(desktopMode = next) }
        if (!UrlUtils.isHomeUrl(tab.url)) tab.session.reload()
    }

    fun toggleBookmark() {
        val state = _uiState.value
        val updated = if (state.isCurrentPageBookmarked) {
            bookmarkStore.remove(state.currentUrl)
        } else {
            bookmarkStore.add(state.pageTitle, state.currentUrl)
        }
        _uiState.update { it.copy(bookmarks = updated, isCurrentPageBookmarked = !state.isCurrentPageBookmarked) }
    }

    fun removeBookmark(url: String) {
        val updated = bookmarkStore.remove(url)
        _uiState.update { it.copy(bookmarks = updated, isCurrentPageBookmarked = bookmarkStore.isBookmarked(it.currentUrl)) }
    }

    fun toggleBackgroundPlay(enabled: Boolean) {
        val next = _uiState.value.appearanceConfig.copy(backgroundPlayEnabled = enabled)
        appearanceStore.save(next)
        managedTabs.forEach { runCatching { it.session.settings.suspendMediaWhenInactive = !enabled } }
        _uiState.update { it.copy(appearanceConfig = next) }
        pushCurrentExtensionConfig(backgroundPlayEnabled = enabled, blockShorts = next.blockShorts)
    }

    fun toggleBlockShorts(enabled: Boolean) {
        val next = _uiState.value.appearanceConfig.copy(blockShorts = enabled)
        appearanceStore.save(next)
        _uiState.update { it.copy(appearanceConfig = next) }
        pushCurrentExtensionConfig(backgroundPlayEnabled = next.backgroundPlayEnabled, blockShorts = enabled)
        if (!UrlUtils.isHomeUrl(_uiState.value.currentUrl)) geckoSession.reload()
    }

    fun cyclePlaybackSpeed() {
        val speeds = listOf(1.0f, 1.25f, 1.5f, 2.0f, 3.0f)
        val cur = _uiState.value.playbackSpeed
        val idx = speeds.indexOfFirst { abs(it - cur) < 0.05f }
        val next = speeds[(idx + 1) % speeds.size]
        _uiState.update { it.copy(playbackSpeed = next) }
        app.sendMediaControl(next, _uiState.value.isMediaLooping)
    }

    fun toggleMediaLoop() {
        val next = !_uiState.value.isMediaLooping
        _uiState.update { it.copy(isMediaLooping = next) }
        app.sendMediaControl(_uiState.value.playbackSpeed, next)
    }

    fun toggleReaderMode() {
        val next = !_uiState.value.isReaderMode
        _uiState.update { it.copy(isReaderMode = next) }
        app.sendReaderMode(next)
    }

    fun toggleSplitScreen() {
        _uiState.update { it.copy(isSplitScreen = !it.isSplitScreen) }
    }

    fun importCsvFromUri(uri: Uri): Int {
        val text = runCatching {
            app.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
        }.getOrNull() ?: return 0
        return importCsvText(text)
    }

    fun importCsvText(rawText: String, autoPlayFirst: Boolean = false): Int {
        val state = _uiState.value
        val activeCustom = state.customPlatforms.firstOrNull { it.id == state.selectedCustomPlatformId }
        val parsed = PlaylistCsvParser.parseCsvOrLinks(
            rawText,
            state.selectedTargetPlatform,
            activeCustom,
            state.customPlatforms
        )
        if (parsed.isEmpty()) return 0
        val merged = parsed + state.playlistTracks
        playlistStore.saveTracks(merged)
        _uiState.update { it.copy(playlistTracks = merged) }
        if (autoPlayFirst) playPlaylistTrack(0)
        return parsed.size
    }

    fun playPlaylistTrack(index: Int) {
        val track = _uiState.value.playlistTracks.getOrNull(index) ?: return
        _uiState.update { it.copy(workspace = ActiveWorkspace.BROWSER, activePlaylistIndex = index) }
        loadInput(track.url)
    }

    fun playNextPlaylistTrack() {
        val tracks = _uiState.value.playlistTracks
        if (tracks.isEmpty()) return
        val next = ((_uiState.value.activePlaylistIndex ?: -1) + 1) % tracks.size
        playPlaylistTrack(next)
    }

    fun playPrevPlaylistTrack() {
        val tracks = _uiState.value.playlistTracks
        if (tracks.isEmpty()) return
        val cur = _uiState.value.activePlaylistIndex ?: 0
        val prev = if (cur <= 0) tracks.lastIndex else cur - 1
        playPlaylistTrack(prev)
    }

    fun removePlaylistTrack(id: String) {
        val updated = _uiState.value.playlistTracks.filterNot { it.id == id }
        playlistStore.saveTracks(updated)
        _uiState.update { it.copy(playlistTracks = updated) }
    }

    fun clearPlaylist() {
        playlistStore.saveTracks(emptyList())
        _uiState.update { it.copy(playlistTracks = emptyList(), activePlaylistIndex = null) }
    }

    fun setPlaylistTargetPlatform(platform: SocialPlatform, customId: String? = null) {
        playlistStore.setTargetPlatform(platform)
        _uiState.update { it.copy(selectedTargetPlatform = platform, selectedCustomPlatformId = customId) }
    }

    fun toggleAutoAddMode(enabled: Boolean) {
        playlistStore.setAutoAddMode(enabled)
        _uiState.update { it.copy(autoAddMode = enabled) }
    }

    fun addCustomPlatform(name: String, domainsCsv: String, searchTemplate: String) {
        val cleanName = name.trim()
        val cleanTemplate = searchTemplate.trim()
        if (cleanName.isBlank() || cleanTemplate.isBlank()) return
        val domains = domainsCsv.split(',').map { it.trim() }.filter { it.isNotEmpty() }
        val rule = CustomPlatformRule(name = cleanName, domains = domains, searchTemplate = cleanTemplate)
        val updated = listOf(rule) + _uiState.value.customPlatforms
        playlistStore.saveCustomPlatforms(updated)
        _uiState.update { it.copy(customPlatforms = updated, selectedCustomPlatformId = rule.id) }
    }

    fun removeCustomPlatform(id: String) {
        val updated = _uiState.value.customPlatforms.filterNot { it.id == id }
        playlistStore.saveCustomPlatforms(updated)
        _uiState.update {
            it.copy(
                customPlatforms = updated,
                selectedCustomPlatformId = if (it.selectedCustomPlatformId == id) null else it.selectedCustomPlatformId
            )
        }
    }

    fun toggleQuickPlaylistDock(show: Boolean) {
        _uiState.update { it.copy(showQuickPlaylistDock = show) }
    }

    fun tapLikeAndAutoSort(): String? {
        val state = _uiState.value
        if (UrlUtils.isHomeUrl(state.currentUrl)) return null
        val nextLikes = state.currentVideoLikes + 1
        val matched = state.smartPlaylists.firstOrNull { it.triggerLikes == nextLikes }
        if (matched == null) {
            _uiState.update { it.copy(currentVideoLikes = nextLikes) }
            return null
        }
        val title = state.pageTitle.ifBlank { UrlUtils.displayHost(state.currentUrl) }
        val track = PlaylistTrack(
            title = title,
            url = state.currentUrl,
            detectedPlatform = PlaylistCsvParser.detectPlatform(state.currentUrl, state.customPlatforms)
        )
        val updated = state.smartPlaylists.map { pl ->
            if (pl.id == matched.id) {
                pl.copy(tracks = listOf(track) + pl.tracks.filterNot { it.url == track.url })
            } else pl
        }
        playlistStore.saveSmartPlaylists(updated)
        _uiState.update { it.copy(smartPlaylists = updated, currentVideoLikes = nextLikes) }
        return "$nextLikes Likes! Auto-added to ${matched.name}"
    }

    fun addCurrentVideoToSmartPlaylist(playlistId: String): String? {
        val state = _uiState.value
        if (UrlUtils.isHomeUrl(state.currentUrl)) return null
        val target = state.smartPlaylists.firstOrNull { it.id == playlistId } ?: return null
        val title = state.pageTitle.ifBlank { UrlUtils.displayHost(state.currentUrl) }
        val track = PlaylistTrack(
            title = title,
            url = state.currentUrl,
            detectedPlatform = PlaylistCsvParser.detectPlatform(state.currentUrl, state.customPlatforms)
        )
        val updated = state.smartPlaylists.map { pl ->
            if (pl.id == playlistId) {
                pl.copy(tracks = listOf(track) + pl.tracks.filterNot { it.url == track.url })
            } else pl
        }
        playlistStore.saveSmartPlaylists(updated)
        _uiState.update { it.copy(smartPlaylists = updated) }
        return "Added to ${target.name}"
    }

    fun createSmartPlaylist(name: String, triggerLikes: Int?) {
        val clean = name.trim()
        if (clean.isBlank()) return
        val updated = _uiState.value.smartPlaylists + SmartPlaylist(name = clean, triggerLikes = triggerLikes)
        playlistStore.saveSmartPlaylists(updated)
        _uiState.update { it.copy(smartPlaylists = updated) }
    }

    fun deleteSmartPlaylist(playlistId: String) {
        val updated = _uiState.value.smartPlaylists.filterNot { it.id == playlistId }
        playlistStore.saveSmartPlaylists(updated)
        _uiState.update { it.copy(smartPlaylists = updated) }
    }

    fun playSmartPlaylist(playlistId: String) {
        val pl = _uiState.value.smartPlaylists.firstOrNull { it.id == playlistId } ?: return
        if (pl.tracks.isEmpty()) return
        playlistStore.saveTracks(pl.tracks)
        _uiState.update { it.copy(playlistTracks = pl.tracks, activePlaylistIndex = 0) }
        loadInput(pl.tracks.first().url)
    }

    fun exportSmartPlaylistCsv(playlistId: String) {
        val pl = _uiState.value.smartPlaylists.firstOrNull { it.id == playlistId } ?: return
        if (pl.tracks.isEmpty()) {
            Toast.makeText(app, "${pl.name} has no tracks to export", Toast.LENGTH_SHORT).show()
            return
        }
        val safeName = pl.name.replace(Regex("[^a-zA-Z0-9._-]"), "_").trim('_').ifBlank { "smart_playlist" }
        val fileName = "$safeName.csv"
        fun cell(v: String) = "\"${v.replace("\"", "\"\"")}\""
        val csv = buildString {
            append("Title,Platform,URL\n")
            pl.tracks.forEach { t ->
                append(cell(t.title)).append(',')
                append(cell(t.detectedPlatform)).append(',')
                append(cell(t.url)).append('\n')
            }
        }
        viewModelScope.launch(Dispatchers.IO) {
            val result = runCatching {
                if (Build.VERSION.SDK_INT >= 29) {
                    val values = ContentValues().apply {
                        put(MediaStore.Downloads.DISPLAY_NAME, fileName)
                        put(MediaStore.Downloads.MIME_TYPE, "text/csv")
                        put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                    }
                    val uri = app.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                        ?: error("MediaStore insert returned null")
                    app.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(csv.toByteArray(Charsets.UTF_8))
                    } ?: error("Unable to open output stream")
                    "Exported to Downloads/$fileName"
                } else {
                    val dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        ?: app.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)
                        ?: app.filesDir
                    if (!dir.exists()) dir.mkdirs()
                    val file = File(dir, fileName)
                    file.writeText(csv, Charsets.UTF_8)
                    "Exported to ${file.absolutePath}"
                }
            }
            withContext(Dispatchers.Main) {
                val msg = result.getOrElse { "Export failed: ${it.localizedMessage ?: "Unknown error"}" }
                Toast.makeText(app, msg, Toast.LENGTH_LONG).show()
            }
        }
    }

    fun scanLocalMusic() {
        viewModelScope.launch {
            val found = withContext(Dispatchers.IO) { LocalMusicScanner.scanPhoneAudio(app) }
            _uiState.update { it.copy(localAudioTracks = found) }
        }
    }

    fun playLocalAudio(index: Int) {
        val track = _uiState.value.localAudioTracks.getOrNull(index) ?: return
        runCatching {
            audioProgressJob?.cancel()
            localMediaPlayer?.release()
            val speed = _uiState.value.audioPlaybackSpeed
            val mp = MediaPlayer().apply {
                setDataSource(app, track.contentUri)
                setOnPreparedListener { player ->
                    runCatching {
                        if (speed != 1.0f) {
                            player.playbackParams = player.playbackParams.setSpeed(speed)
                        }
                    }
                    player.start()
                    val counts = musicCountStore.increment(track.id)
                    val duration = player.duration.toLong().coerceAtLeast(track.durationMs)
                    MediaSessionBridge.isLocalAudioActive = true
                    MediaSessionBridge.currentTitle = track.title
                    MediaSessionBridge.currentArtist = track.artist
                    MediaSessionBridge.isPlaying = true
                    MediaPlaybackService.notifyUpdate(app)
                    _uiState.update {
                        it.copy(
                            currentAudioIndex = index,
                            isLocalAudioPlaying = true,
                            isMediaPlaying = true,
                            localAudioPositionMs = 0L,
                            localAudioDurationMs = duration,
                            audioPlayCounts = counts
                        )
                    }
                    startAudioProgressPolling()
                }
                setOnCompletionListener {
                    val repeat = _uiState.value.audioRepeatMode
                    if (repeat == 2) {
                        playLocalAudio(index)
                    } else {
                        playNextLocalAudio(fromCompletion = true)
                    }
                }
                setOnErrorListener { player, _, _ ->
                    runCatching { player.reset() }
                    audioProgressJob?.cancel()
                    MediaSessionBridge.isPlaying = false
                    _uiState.update { it.copy(isLocalAudioPlaying = false, isMediaPlaying = it.vlcIsPlaying) }
                    true
                }
                prepareAsync()
            }
            localMediaPlayer = mp
        }
    }

    private fun startAudioProgressPolling() {
        audioProgressJob?.cancel()
        audioProgressJob = viewModelScope.launch {
            while (true) {
                delay(400L)
                val mp = localMediaPlayer ?: break
                val playing = runCatching { mp.isPlaying }.getOrDefault(false)
                if (!playing) break
                val pos = runCatching { mp.currentPosition.toLong() }.getOrDefault(0L)
                val dur = runCatching { mp.duration.toLong() }.getOrDefault(_uiState.value.localAudioDurationMs)
                _uiState.update { it.copy(localAudioPositionMs = pos, localAudioDurationMs = dur.coerceAtLeast(1L)) }
            }
        }
    }

    fun seekLocalAudio(positionMs: Long) {
        val mp = localMediaPlayer ?: return
        val clamped = positionMs.coerceIn(0L, _uiState.value.localAudioDurationMs.coerceAtLeast(1L))
        runCatching { mp.seekTo(clamped.toInt()) }
        _uiState.update { it.copy(localAudioPositionMs = clamped) }
    }

    fun togglePlayPauseLocalAudio() {
        val mp = localMediaPlayer ?: run {
            if (_uiState.value.localAudioTracks.isNotEmpty()) playLocalAudio(0)
            return
        }
        if (mp.isPlaying) {
            mp.pause()
            audioProgressJob?.cancel()
            MediaSessionBridge.isPlaying = false
            MediaPlaybackService.notifyUpdate(app)
            _uiState.update { it.copy(isLocalAudioPlaying = false, isMediaPlaying = it.vlcIsPlaying) }
        } else {
            mp.start()
            MediaSessionBridge.isLocalAudioActive = true
            MediaSessionBridge.isPlaying = true
            MediaPlaybackService.notifyUpdate(app)
            _uiState.update { it.copy(isLocalAudioPlaying = true, isMediaPlaying = true) }
            startAudioProgressPolling()
        }
    }

    fun stopLocalAudio() {
        audioProgressJob?.cancel()
        runCatching { localMediaPlayer?.stop() }
        runCatching { localMediaPlayer?.release() }
        localMediaPlayer = null
        MediaSessionBridge.isPlaying = false
        MediaSessionBridge.isLocalAudioActive = false
        MediaPlaybackService.notifyStop(app)
        _uiState.update {
            it.copy(
                isLocalAudioPlaying = false,
                isMediaPlaying = it.vlcIsPlaying,
                localAudioPositionMs = 0L
            )
        }
    }

    fun playNextLocalAudio(fromCompletion: Boolean = false) {
        val tracks = _uiState.value.localAudioTracks
        if (tracks.isEmpty()) return
        val cur = _uiState.value.currentAudioIndex ?: -1
        val next = when {
            _uiState.value.audioShuffleEnabled && tracks.size > 1 -> {
                var candidate = (tracks.indices).random()
                if (candidate == cur) candidate = (cur + 1) % tracks.size
                candidate
            }
            cur + 1 < tracks.size -> cur + 1
            _uiState.value.audioRepeatMode == 1 || !fromCompletion -> 0
            else -> {
                stopLocalAudio()
                return
            }
        }
        playLocalAudio(next)
    }

    fun playPrevLocalAudio() {
        val tracks = _uiState.value.localAudioTracks
        if (tracks.isEmpty()) return
        val curPos = _uiState.value.localAudioPositionMs
        if (curPos > 3_500L && localMediaPlayer != null) {
            seekLocalAudio(0L)
            return
        }
        val cur = _uiState.value.currentAudioIndex ?: 0
        val prev = if (cur <= 0) tracks.lastIndex else cur - 1
        playLocalAudio(prev)
    }

    fun toggleAudioShuffle() {
        _uiState.update { it.copy(audioShuffleEnabled = !it.audioShuffleEnabled) }
    }

    fun cycleAudioRepeatMode() {
        _uiState.update { it.copy(audioRepeatMode = (it.audioRepeatMode + 1) % 3) }
    }

    fun cycleAudioPlaybackSpeed() {
        val speeds = listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f)
        val cur = _uiState.value.audioPlaybackSpeed
        val next = speeds[(speeds.indexOfFirst { it == cur } + 1) % speeds.size]
        runCatching {
            localMediaPlayer?.let { mp ->
                mp.playbackParams = mp.playbackParams.setSpeed(next)
            }
        }
        _uiState.update { it.copy(audioPlaybackSpeed = next) }
    }

    fun toggleFavoriteAudio(trackId: Long) {
        val updated = musicFavoritesStore.toggle(trackId)
        _uiState.update { it.copy(favoriteAudioIds = updated) }
    }

    fun setAudioTickTimer(minutes: Int?) {
        audioTimerJob?.cancel()
        audioProgressJob?.cancel()
        if (minutes == null || minutes <= 0) {
            _uiState.update { it.copy(audioTimerTargetMinutes = null, audioTimerSecondsRemaining = null) }
            return
        }
        audioTimerJob = viewModelScope.launch {
            var remaining = minutes * 60
            _uiState.update { it.copy(audioTimerTargetMinutes = minutes, audioTimerSecondsRemaining = remaining) }
            while (remaining > 0) {
                delay(1_000L)
                remaining--
                _uiState.update { it.copy(audioTimerSecondsRemaining = remaining) }
            }
            runCatching { localMediaPlayer?.pause() }
            _uiState.update {
                it.copy(
                    isLocalAudioPlaying = false,
                    audioTimerTargetMinutes = null,
                    audioTimerSecondsRemaining = null
                )
            }
            Toast.makeText(app, "Audio sleep timer ended", Toast.LENGTH_SHORT).show()
        }
    }

    fun openVlcWorkspace(url: String? = null, title: String = "VLC Media Player") {
        _uiState.update {
            it.copy(
                workspace = ActiveWorkspace.VLC_PLAYER,
                vlcCurrentUrl = url ?: it.vlcCurrentUrl,
                vlcCurrentTitle = title
            )
        }
        if (!url.isNullOrBlank()) {
            vlcEngine.playUrl(url, _uiState.value.vlcLoop, _uiState.value.vlcSpeed)
            _uiState.update { it.copy(vlcIsPlaying = true) }
        }
    }

    fun playVlcUri(uri: Uri, title: String) {
        _uiState.update {
            it.copy(
                workspace = ActiveWorkspace.VLC_PLAYER,
                vlcCurrentUrl = uri.toString(),
                vlcCurrentTitle = title,
                vlcIsPlaying = true
            )
        }
        vlcEngine.playUri(uri, _uiState.value.vlcLoop, _uiState.value.vlcSpeed)
    }

    fun toggleVlcPlayPause() {
        val playing = vlcEngine.togglePlayPause()
        _uiState.update { it.copy(vlcIsPlaying = playing) }
    }

    fun stopVlc() {
        vlcEngine.stop()
        _uiState.update { it.copy(vlcIsPlaying = false) }
    }

    fun cycleVlcSpeed() {
        val speeds = listOf(1.0f, 1.25f, 1.5f, 2.0f, 3.0f)
        val cur = _uiState.value.vlcSpeed
        val idx = speeds.indexOfFirst { it == cur }
        val next = speeds[(idx + 1) % speeds.size]
        vlcEngine.setRate(next)
        _uiState.update { it.copy(vlcSpeed = next) }
    }

    fun toggleVlcLoop() {
        val next = !_uiState.value.vlcLoop
        _uiState.update { it.copy(vlcLoop = next) }
        val curUrl = _uiState.value.vlcCurrentUrl
        if (!curUrl.isNullOrBlank() && _uiState.value.vlcIsPlaying) {
            vlcEngine.playUrl(curUrl, next, _uiState.value.vlcSpeed)
        }
    }

    fun seekVlc(percent: Float) {
        vlcEngine.seekPercent(percent)
    }

    override fun onCleared() {
        super.onCleared()
        MediaSessionBridge.onLocalPlay = null
        MediaSessionBridge.onLocalPause = null
        MediaSessionBridge.onLocalNext = null
        MediaSessionBridge.onLocalPrev = null
        MediaSessionBridge.onLocalStop = null

        sleepTimerJob?.cancel()
        audioTimerJob?.cancel()
        audioProgressJob?.cancel()
        vpnJob?.cancel()
        blockedFlushJob?.cancel()
        runCatching { localMediaPlayer?.release() }
        localMediaPlayer = null
        if (vlcEngineLazy.isInitialized()) {
            runCatching { vlcEngineLazy.value.release() }
        }

        val keepPlaying = _uiState.value.isMediaPlaying && _uiState.value.appearanceConfig.backgroundPlayEnabled
        val activeSession = managedTabs.getOrNull(activeTabIndex)?.session
        if (keepPlaying && activeSession != null && activeSession.isOpen) {
            app.backgroundPlayingSession = activeSession
            managedTabs.forEach { tab ->
                runCatching { if (tab.session !== activeSession && tab.session.isOpen) tab.session.close() }
            }
        } else {
            MediaPlaybackService.notifyStop(app)
            managedTabs.forEach { tab ->
                runCatching { if (tab.session.isOpen) tab.session.close() }
            }
        }
        managedTabs.clear()
    }
}
