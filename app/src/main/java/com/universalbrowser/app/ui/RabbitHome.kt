package com.universalbrowser.app.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universalbrowser.app.R
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.core.icons.RealSiteIcon
import com.universalbrowser.app.data.SpeedDialStore
import com.universalbrowser.app.ui.designsystem.PulsingEqualizerBars
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.theme.BraveOrange
import com.universalbrowser.app.ui.theme.BravePurple
import com.universalbrowser.app.ui.theme.BraveShieldGreen
import com.universalbrowser.app.ui.theme.CarrotEmberDeep
import com.universalbrowser.app.ui.theme.NeonCyan
import com.universalbrowser.app.ui.theme.NeonViolet
import com.universalbrowser.app.ui.theme.ObsidianGlassBorderBrush
import com.universalbrowser.app.ui.theme.RabbitShapes
import com.universalbrowser.app.ui.theme.TabularNumbers
import java.util.Calendar
import java.util.Locale

private val QuickExploreChips = listOf(
    "YouTube" to "https://m.youtube.com",
    "GitHub" to "https://github.com",
    "Reddit" to "https://www.reddit.com",
    "Wikipedia" to "https://en.m.wikipedia.org",
    "Trending News" to "https://news.google.com"
)

@Composable
fun RabbitHomeDashboard(
    uiState: BrowserUiState,
    onSearchOrUrl: (String) -> Unit,
    onOpenSearchEnginePicker: () -> Unit,
    onOpenShields: () -> Unit,
    onNewPrivateTab: () -> Unit,
    onOpenAppearance: () -> Unit,
    onOpenDownloads: () -> Unit,
    onStartTour: () -> Unit = {},
    onOpenMusic: () -> Unit = {},
    onOpenVideo: () -> Unit = {},
    onOpenApps: () -> Unit = {},
    onSwitchTab: (String) -> Unit = {},
    onToggleMiniPlayPause: () -> Unit = {},
    onMiniNextTrack: () -> Unit = {}
) {
    val context = LocalContext.current
    val speedDialStore = remember { SpeedDialStore(context) }
    var speedDialItems by remember { mutableStateOf(speedDialStore.load()) }
    var editSpeedDial by remember { mutableStateOf(false) }
    var showAddShortcutDialog by remember { mutableStateOf(false) }
    var newShortcutName by remember { mutableStateOf("") }
    var newShortcutUrl by remember { mutableStateOf("") }
    var homeQuery by remember { mutableStateOf("") }
    val hasQuery = homeQuery.isNotBlank()
    val reduceMotion = uiState.appearanceConfig.reduceMotion
    val primary = MaterialTheme.colorScheme.primary
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f

    val greeting = remember(uiState.isPrivateMode) {
        if (uiState.isPrivateMode) {
            "Private Sanctuary"
        } else {
            val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
            when (hour) {
                in 5..11 -> "Good Morning"
                in 12..16 -> "Good Afternoon"
                in 17..21 -> "Good Evening"
                else -> "Good Evening"
            }
        }
    }

    val currentAudioTrack = uiState.currentAudioIndex?.let { uiState.localAudioTracks.getOrNull(it) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Flagship Greeting Row (Rabbit Emblem + Greeting + Subtle Quick Orbs)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(13.dp),
                            ambientColor = (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.45f),
                            spotColor = (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.50f)
                        )
                        .clip(RoundedCornerShape(13.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.95f),
                                    (if (uiState.isPrivateMode) Color(0xFF5B21B6) else primary.copy(alpha = 0.78f))
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_rabbit_mascot),
                        contentDescription = "Universal Rabbit",
                        modifier = Modifier.size(28.dp)
                    )
                }
                Column {
                    Text(
                        text = greeting,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (uiState.isPrivateMode) {
                        Text(
                            text = "Zero history • Zero cookies on close",
                            style = MaterialTheme.typography.labelSmall,
                            color = BravePurple,
                            maxLines = 1
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                HeaderOrbAction(
                    icon = Icons.Rounded.VisibilityOff,
                    contentDescription = "New Private Tab",
                    tint = if (uiState.isPrivateMode) BravePurple else MaterialTheme.colorScheme.onSurfaceVariant,
                    onClick = onNewPrivateTab
                )
                HeaderOrbAction(
                    icon = Icons.Rounded.Palette,
                    contentDescription = "Theme Studio",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    onClick = onOpenAppearance
                )
            }
        }

        // 1b. Reference Status Pill Strip (Profile / Private Session + Shield On / Screen Shield)
        val activeProfileName = remember(uiState.profiles, uiState.activeProfileId) {
            uiState.profiles.firstOrNull { it.id == uiState.activeProfileId }?.name ?: "Personal"
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RabbitShapes.pill,
                color = if (uiState.isPrivateMode) {
                    BravePurple.copy(alpha = 0.22f)
                } else if (isDark) {
                    Color(0xFF1C1F26)
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
                border = BorderStroke(
                    1.dp,
                    if (uiState.isPrivateMode) BravePurple.copy(alpha = 0.55f)
                    else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (uiState.isPrivateMode) Icons.Rounded.VisibilityOff else Icons.Rounded.Person,
                        contentDescription = null,
                        tint = if (uiState.isPrivateMode) BravePurple else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = if (uiState.isPrivateMode) "Private Session" else activeProfileName,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = if (uiState.isPrivateMode) Color(0xFFE9DDFF) else MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Surface(
                shape = RabbitShapes.pill,
                color = when {
                    uiState.isPrivateMode -> Color(0xFF202430)
                    uiState.shieldEnabled -> primary
                    else -> MaterialTheme.colorScheme.surfaceVariant
                },
                border = if (uiState.isPrivateMode) {
                    BorderStroke(1.dp, primary.copy(alpha = 0.50f))
                } else null,
                modifier = Modifier.clickable(onClick = onOpenShields)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = if (uiState.isPrivateMode) Icons.Rounded.Lock else Icons.Rounded.Shield,
                        contentDescription = null,
                        tint = when {
                            uiState.isPrivateMode -> primary
                            uiState.shieldEnabled -> MaterialTheme.colorScheme.onPrimary
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = when {
                            uiState.isPrivateMode -> "Screen Shield On"
                            uiState.shieldEnabled -> "Shield On"
                            else -> "Shield Off"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            uiState.isPrivateMode -> primary
                            uiState.shieldEnabled -> MaterialTheme.colorScheme.onPrimary
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
        }

        if (uiState.isPrivateMode) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RabbitShapes.card,
                color = Color(0xCC19152B),
                contentColor = Color(0xFFF3EEFF),
                border = BorderStroke(1.dp, BravePurple.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.VisibilityOff,
                        contentDescription = null,
                        tint = BravePurple,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = "Local session isolation active",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF6F2FF)
                    )
                    Text(
                        text = "Browsing history, cookies, and tracker data are cleared upon closing this session. Screenshots are blocked.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFC7BDE0)
                    )
                }
            }
        }

        // 2. Flagship Obsidian Omni-Search Capsule
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RabbitShapes.field,
            color = if (isDark) Color(0xCC18181D) else MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
            shadowElevation = 8.dp,
            border = BorderStroke(
                1.dp,
                if (isDark) ObsidianGlassBorderBrush(
                    tint = if (uiState.isPrivateMode) BravePurple else null,
                    strong = false
                ) else Brush.verticalGradient(
                    listOf(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                )
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, end = 6.dp, top = 3.dp, bottom = 3.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RabbitShapes.pill,
                    color = (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.14f),
                    modifier = Modifier.clickable(onClick = onOpenSearchEnginePicker)
                ) {
                    Text(
                        text = uiState.searchEngine.displayName.substringBefore(' '),
                        color = if (uiState.isPrivateMode) BravePurple else primary,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                    )
                }
                TextField(
                    value = homeQuery,
                    onValueChange = { homeQuery = it },
                    placeholder = {
                        Text(
                            if (uiState.isPrivateMode) "Search privately or enter URL" else "Ask, search, or enter URL",
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = MaterialTheme.colorScheme.onSurface,
                        unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                        cursorColor = primary,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                    keyboardActions = KeyboardActions(
                        onGo = {
                            if (hasQuery) {
                                onSearchOrUrl(homeQuery.trim())
                                homeQuery = ""
                            }
                        }
                    )
                )
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .shadow(
                            elevation = 8.dp,
                            shape = CircleShape,
                            ambientColor = (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.55f),
                            spotColor = (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.65f)
                        )
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    if (uiState.isPrivateMode) BravePurple else primary,
                                    if (uiState.isPrivateMode) Color(0xFF6D28D9) else primary.copy(alpha = 0.85f)
                                )
                            )
                        )
                        .clickable {
                            if (hasQuery) {
                                onSearchOrUrl(homeQuery.trim())
                                homeQuery = ""
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (hasQuery) Icons.AutoMirrored.Rounded.ArrowForward else Icons.Rounded.Search,
                        contentDescription = "Search or Go",
                        tint = if (uiState.isPrivateMode) Color.White else MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
        }

        // 3. 2x2 Flagship Spatial Bento Launcher Grid (Custom Canvas Hero Graphics)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FlagshipBentoCard(
                    title = "Music Studio",
                    subtitle = if (uiState.isLocalAudioPlaying) "Playing now"
                    else if (uiState.localAudioTracks.isNotEmpty()) "${uiState.localAudioTracks.size} offline tracks"
                    else "Scan & play offline",
                    accent = BraveOrange,
                    reduceMotion = reduceMotion,
                    onClick = onOpenMusic,
                    modifier = Modifier.weight(1f),
                    heroGraphic = {
                        MusicWaveformGraphic(
                            accent = BraveOrange,
                            isPlaying = uiState.isLocalAudioPlaying,
                            reduceMotion = reduceMotion
                        )
                    }
                )
                FlagshipBentoCard(
                    title = "Video Cinema",
                    subtitle = "VLC 4K • PiP • Gestures",
                    accent = NeonCyan,
                    reduceMotion = reduceMotion,
                    onClick = onOpenVideo,
                    modifier = Modifier.weight(1f),
                    heroGraphic = {
                        Cinema4KGraphic(accent = NeonCyan)
                    }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val totalDownloads = uiState.downloads.size + uiState.liveDownloads.size + uiState.mediaDownloads.size
                FlagshipBentoCard(
                    title = "Downloads",
                    subtitle = if (totalDownloads > 0) "$totalDownloads saved / active" else "Video & file catcher",
                    accent = BraveShieldGreen,
                    reduceMotion = reduceMotion,
                    onClick = onOpenDownloads,
                    modifier = Modifier.weight(1f),
                    heroGraphic = {
                        DownloadRingGraphic(
                            accent = BraveShieldGreen,
                            activeCount = uiState.liveDownloads.size + uiState.mediaDownloads.size
                        )
                    }
                )
                val totalApps = uiState.installedWebApps.size + uiState.clonedApps.size
                FlagshipBentoCard(
                    title = "App Spaces",
                    subtitle = if (totalApps > 0) "$totalApps web apps & spaces" else "Web apps & containers",
                    accent = NeonViolet,
                    reduceMotion = reduceMotion,
                    onClick = onOpenApps,
                    modifier = Modifier.weight(1f),
                    heroGraphic = {
                        AppSpacesStackGraphic(accent = NeonViolet)
                    }
                )
            }
        }

        // 4. Flagship Monospace Telemetry Pill Strip
        if (uiState.appearanceConfig.showPrivacyStats) {
            val routeLabel = when {
                uiState.wireGuardStatus.isUp -> "WIREGUARD"
                uiState.proxyConfig.enabled -> "PROXY"
                else -> "DIRECT"
            }
            val savedText = String.format(Locale.US, "%.1f MB SAVED", uiState.privacyStats.estimatedDataSavedMb)
            val blockedText = "${uiState.privacyStats.totalTrackersBlocked} BLOCKED"

            RabbitPressCard(
                onClick = onOpenShields,
                reduceMotion = reduceMotion,
                shape = RoundedCornerShape(16.dp),
                containerColor = if (isDark) Color(0xB8141418) else MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 11.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$blockedText  ·  $savedText  ·  $routeLabel",
                        style = MaterialTheme.typography.labelSmall.merge(TabularNumbers).copy(
                            fontFamily = FontFamily.Monospace,
                            letterSpacing = 0.9.sp,
                            fontSize = 10.5.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // 5. Live Now Playing Mini-Bar (when music is active/loaded)
        if (currentAudioTrack != null) {
            RabbitPressCard(
                onClick = onOpenMusic,
                reduceMotion = reduceMotion,
                selected = uiState.isLocalAudioPlaying,
                accentBorderColor = if (uiState.isLocalAudioPlaying) primary else null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 11.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(11.dp))
                            .background(primary.copy(alpha = 0.18f)),
                        contentAlignment = Alignment.Center
                    ) {
                        PulsingEqualizerBars(
                            isPlaying = uiState.isLocalAudioPlaying,
                            color = primary,
                            reduceMotion = reduceMotion
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = currentAudioTrack.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = currentAudioTrack.artist.ifBlank { "Rabbit Music" },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    IconButton(onClick = onToggleMiniPlayPause, modifier = Modifier.size(36.dp)) {
                        Icon(
                            imageVector = if (uiState.isLocalAudioPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = "Play/Pause",
                            tint = primary
                        )
                    }
                    IconButton(onClick = onMiniNextTrack, modifier = Modifier.size(36.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.SkipNext,
                            contentDescription = "Next Track",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // 6. Open Tabs Quick Switcher Strip (when 2+ tabs exist)
        if (uiState.tabs.size > 1) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "OPEN TABS (${uiState.tabs.size})",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 4.dp)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    uiState.tabs.forEach { tab ->
                        val isActive = tab.id == uiState.activeTabId
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isActive) primary.copy(alpha = 0.20f) else MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
                            border = BorderStroke(
                                1.dp,
                                if (isActive) primary.copy(alpha = 0.65f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.clickable { onSwitchTab(tab.id) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (tab.isPrivate) {
                                    Icon(
                                        imageVector = Icons.Rounded.VisibilityOff,
                                        contentDescription = null,
                                        tint = BravePurple,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = tab.title.ifBlank { "New Tab" }.take(20),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isActive) primary else MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }

        // 7. Quick Explore Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            QuickExploreChips.forEach { (label, url) ->
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.68f),
                    border = BorderStroke(1.dp, ObsidianGlassBorderBrush()),
                    modifier = Modifier.clickable { onSearchOrUrl(url) }
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // 8. Customizable Speed Dial Glass Grid
        if (uiState.appearanceConfig.showSpeedDial) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "SPEED DIAL",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        TextButton(onClick = { showAddShortcutDialog = true }) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(3.dp))
                            Text("Add", style = MaterialTheme.typography.labelMedium)
                        }
                        TextButton(onClick = { editSpeedDial = !editSpeedDial }) {
                            Icon(
                                if (editSpeedDial) Icons.Rounded.Close else Icons.Rounded.Edit,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(3.dp))
                            Text(if (editSpeedDial) "Done" else "Edit", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }

                speedDialItems.chunked(4).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowItems.forEach { item ->
                            Box(modifier = Modifier.weight(1f)) {
                                RabbitPressCard(
                                    onClick = {
                                        if (!editSpeedDial) onSearchOrUrl(item.url)
                                    },
                                    reduceMotion = reduceMotion,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 12.dp, horizontal = 4.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        RealSiteIcon(
                                            url = item.url,
                                            label = item.label,
                                            size = 38.dp,
                                            cornerRadius = 12.dp
                                        )
                                        Text(
                                            text = item.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                                if (editSpeedDial) {
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.error,
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(2.dp)
                                            .size(20.dp)
                                            .clickable {
                                                speedDialItems = speedDialStore.remove(item.id)
                                            }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Rounded.Close,
                                                contentDescription = "Remove",
                                                tint = Color.White,
                                                modifier = Modifier.size(12.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        repeat(4 - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // Subtle tour footer pill
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            TextButton(onClick = onStartTour) {
                Icon(Icons.AutoMirrored.Rounded.HelpOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Explore Rabbit OS v9.0 Features", style = MaterialTheme.typography.labelMedium)
            }
        }
    }

    if (showAddShortcutDialog) {
        AlertDialog(
            onDismissRequest = { showAddShortcutDialog = false },
            title = { Text("Add Speed Dial Shortcut", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = newShortcutName,
                        onValueChange = { newShortcutName = it },
                        label = { Text("Label") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newShortcutUrl,
                        onValueChange = { newShortcutUrl = it },
                        label = { Text("Website URL") },
                        placeholder = { Text("https://example.com") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val trimmedName = newShortcutName.trim()
                        val trimmedUrl = newShortcutUrl.trim()
                        if (trimmedName.isNotEmpty() && trimmedUrl.isNotEmpty()) {
                            val normalized = if (trimmedUrl.startsWith("http://") || trimmedUrl.startsWith("https://")) {
                                trimmedUrl
                            } else {
                                "https://$trimmedUrl"
                            }
                            val updated = speedDialStore.add(trimmedName, normalized)
                            speedDialItems = updated
                            newShortcutName = ""
                            newShortcutUrl = ""
                            showAddShortcutDialog = false
                        }
                    }
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddShortcutDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun HeaderOrbAction(
    icon: ImageVector,
    contentDescription: String,
    tint: Color,
    onClick: () -> Unit
) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, ObsidianGlassBorderBrush()),
        modifier = Modifier
            .size(36.dp)
            .clickable(onClick = onClick)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun FlagshipBentoCard(
    title: String,
    subtitle: String,
    accent: Color,
    reduceMotion: Boolean,
    onClick: () -> Unit,
    heroGraphic: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    RabbitPressCard(
        onClick = onClick,
        reduceMotion = reduceMotion,
        shape = RoundedCornerShape(22.dp),
        accentBorderColor = if (isDark) accent.copy(alpha = 0.65f) else null,
        containerColor = if (isDark) Color(0xCC141418) else MaterialTheme.colorScheme.surface,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(148.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            accent.copy(alpha = if (isDark) 0.16f else 0.10f),
                            Color.Transparent
                        ),
                        center = Offset(120f, 80f),
                        radius = 340f
                    )
                )
                .padding(14.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(66.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    heroGraphic()
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun MusicWaveformGraphic(
    accent: Color,
    isPlaying: Boolean,
    reduceMotion: Boolean
) {
    val baseHeights = remember {
        listOf(0.18f, 0.34f, 0.24f, 0.52f, 0.38f, 0.86f, 1.0f, 0.68f, 0.92f, 0.55f, 0.30f, 0.62f, 0.36f, 0.22f)
    }
    val waveShift = if (isPlaying && !reduceMotion) {
        val transition = rememberInfiniteTransition(label = "bentoWave")
        val v by transition.animateFloat(
            initialValue = 0.78f,
            targetValue = 1.08f,
            animationSpec = infiniteRepeatable(
                animation = tween(550, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "waveAmp"
        )
        v
    } else 1f

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        val count = baseHeights.size
        val barWidth = 3.2.dp.toPx()
        val totalBarSpace = size.width - 8.dp.toPx()
        val step = totalBarSpace / (count - 1).coerceAtLeast(1)
        val midY = size.height / 2f

        // Subtle warm glow behind waveform center
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accent.copy(alpha = 0.30f), Color.Transparent),
                center = Offset(size.width * 0.45f, midY),
                radius = size.height * 0.95f
            ),
            radius = size.height * 0.95f,
            center = Offset(size.width * 0.45f, midY)
        )

        baseHeights.forEachIndexed { idx, frac ->
            val mod = if (idx % 2 == 0) waveShift else (2f - waveShift)
            val barH = (size.height * 0.82f * frac * mod).coerceIn(5.dp.toPx(), size.height * 0.92f)
            val x = 4.dp.toPx() + idx * step
            val alpha = 0.50f + 0.50f * frac
            drawLine(
                color = accent.copy(alpha = alpha),
                start = Offset(x, midY - barH / 2f),
                end = Offset(x, midY + barH / 2f),
                strokeWidth = barWidth,
                cap = StrokeCap.Round
            )
        }
    }
}

@Composable
private fun Cinema4KGraphic(accent: Color) {
    Box(
        modifier = Modifier.size(width = 62.dp, height = 46.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cornerLen = 10.dp.toPx()
            val strokeW = 2.4.dp.toPx()

            // Soft cyan ambient glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(accent.copy(alpha = 0.32f), Color.Transparent),
                    center = Offset(w / 2f, h / 2f),
                    radius = w * 0.65f
                ),
                radius = w * 0.65f,
                center = Offset(w / 2f, h / 2f)
            )

            // 4 viewfinder corner brackets
            val c = accent.copy(alpha = 0.92f)
            // Top-left
            drawLine(c, Offset(2f, cornerLen), Offset(2f, 2f), strokeW, StrokeCap.Round)
            drawLine(c, Offset(2f, 2f), Offset(cornerLen, 2f), strokeW, StrokeCap.Round)
            // Top-right
            drawLine(c, Offset(w - cornerLen, 2f), Offset(w - 2f, 2f), strokeW, StrokeCap.Round)
            drawLine(c, Offset(w - 2f, 2f), Offset(w - 2f, cornerLen), strokeW, StrokeCap.Round)
            // Bottom-left
            drawLine(c, Offset(2f, h - cornerLen), Offset(2f, h - 2f), strokeW, StrokeCap.Round)
            drawLine(c, Offset(2f, h - 2f), Offset(cornerLen, h - 2f), strokeW, StrokeCap.Round)
            // Bottom-right
            drawLine(c, Offset(w - cornerLen, h - 2f), Offset(w - 2f, h - 2f), strokeW, StrokeCap.Round)
            drawLine(c, Offset(w - 2f, h - cornerLen), Offset(w - 2f, h - 2f), strokeW, StrokeCap.Round)
        }
        Text(
            text = "4K",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = accent,
            letterSpacing = 0.8.sp
        )
    }
}

@Composable
private fun DownloadRingGraphic(
    accent: Color,
    activeCount: Int
) {
    Canvas(modifier = Modifier.size(52.dp)) {
        val c = Offset(size.width / 2f, size.height / 2f)
        val r = size.minDimension * 0.40f
        val strokeW = 3.2.dp.toPx()

        // Emerald radial glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accent.copy(alpha = 0.34f), Color.Transparent),
                center = c,
                radius = size.minDimension * 0.60f
            ),
            radius = size.minDimension * 0.60f,
            center = c
        )

        // Subtle track ring
        drawCircle(
            color = accent.copy(alpha = 0.22f),
            radius = r,
            center = c,
            style = Stroke(width = strokeW)
        )

        // Glowing progress arc
        drawArc(
            color = accent,
            startAngle = -90f,
            sweepAngle = if (activeCount > 0) 265f else 220f,
            useCenter = false,
            topLeft = Offset(c.x - r, c.y - r),
            size = Size(r * 2f, r * 2f),
            style = Stroke(width = strokeW, cap = StrokeCap.Round)
        )

        // Center download arrow
        val arrowHalf = r * 0.36f
        drawLine(
            color = accent,
            start = Offset(c.x, c.y - arrowHalf),
            end = Offset(c.x, c.y + arrowHalf),
            strokeWidth = 2.6.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawLine(
            color = accent,
            start = Offset(c.x - arrowHalf * 0.72f, c.y + arrowHalf * 0.20f),
            end = Offset(c.x, c.y + arrowHalf),
            strokeWidth = 2.6.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawLine(
            color = accent,
            start = Offset(c.x + arrowHalf * 0.72f, c.y + arrowHalf * 0.20f),
            end = Offset(c.x, c.y + arrowHalf),
            strokeWidth = 2.6.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun AppSpacesStackGraphic(accent: Color) {
    Canvas(modifier = Modifier.size(54.dp)) {
        val c = Offset(size.width / 2f, size.height / 2f)
        // Amethyst radial glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accent.copy(alpha = 0.35f), Color.Transparent),
                center = c,
                radius = size.minDimension * 0.62f
            ),
            radius = size.minDimension * 0.62f,
            center = c
        )

        val cardSize = size.minDimension * 0.56f
        val radius = CornerRadius(9.dp.toPx(), 9.dp.toPx())

        // Back floating card
        drawRoundRect(
            color = accent.copy(alpha = 0.28f),
            topLeft = Offset(size.width * 0.34f, size.height * 0.14f),
            size = Size(cardSize, cardSize),
            cornerRadius = radius
        )
        // Middle floating card
        drawRoundRect(
            color = accent.copy(alpha = 0.52f),
            topLeft = Offset(size.width * 0.22f, size.height * 0.22f),
            size = Size(cardSize, cardSize),
            cornerRadius = radius
        )
        // Front glowing glass card
        drawRoundRect(
            brush = Brush.linearGradient(
                colors = listOf(accent.copy(alpha = 0.95f), Color(0xFF6D28D9).copy(alpha = 0.85f))
            ),
            topLeft = Offset(size.width * 0.10f, size.height * 0.30f),
            size = Size(cardSize, cardSize),
            cornerRadius = radius
        )
        drawRoundRect(
            color = Color.White.copy(alpha = 0.25f),
            topLeft = Offset(size.width * 0.10f, size.height * 0.30f),
            size = Size(cardSize, cardSize),
            cornerRadius = radius,
            style = Stroke(width = 1.dp.toPx())
        )
    }
}
