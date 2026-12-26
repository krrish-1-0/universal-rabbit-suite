package com.universalbrowser.app.ui

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.VideoLibrary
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.R
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.core.icons.RealSiteIcon
import com.universalbrowser.app.data.SpeedDialStore
import com.universalbrowser.app.ui.designsystem.BentoIconBadge
import com.universalbrowser.app.ui.designsystem.PulsingEqualizerBars
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.theme.BravePurple
import com.universalbrowser.app.ui.theme.BraveShieldGreen
import com.universalbrowser.app.ui.theme.NeonCyan
import com.universalbrowser.app.ui.theme.NeonPink
import com.universalbrowser.app.ui.theme.NeonViolet
import com.universalbrowser.app.ui.theme.RabbitShapes
import com.universalbrowser.app.ui.theme.TabularNumbers
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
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
    val secondary = MaterialTheme.colorScheme.secondary

    val greeting = remember(uiState.isPrivateMode) {
        if (uiState.isPrivateMode) {
            "Private Sanctuary"
        } else {
            val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
            when (hour) {
                in 5..11 -> "Good Morning"
                in 12..16 -> "Good Afternoon"
                in 17..21 -> "Good Evening"
                else -> "Night Owl Mode"
            }
        }
    }
    val dateBadge = remember {
        SimpleDateFormat("EEE, MMM d", Locale.getDefault()).format(Date())
    }

    val currentAudioTrack = uiState.currentAudioIndex?.let { uiState.localAudioTracks.getOrNull(it) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Spatial OS Hero Header
        Row(
            modifier = Modifier.fillMaxWidth(),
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
                        .size(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.28f),
                                    secondary.copy(alpha = 0.16f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_rabbit_mascot),
                        contentDescription = "Universal Rabbit",
                        modifier = Modifier.size(34.dp)
                    )
                }
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = greeting,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = if (uiState.isPrivateMode) "INCOGNITO" else dateBadge,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (uiState.isPrivateMode) BravePurple else primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(
                        text = if (uiState.isPrivateMode) {
                            "Zero history • Zero cookies on close"
                        } else {
                            "Rabbit OS • Private Browser & Media Suite"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                HeaderOrbAction(
                    icon = Icons.Rounded.VisibilityOff,
                    contentDescription = "New Private Tab",
                    tint = BravePurple,
                    onClick = onNewPrivateTab
                )
                HeaderOrbAction(
                    icon = Icons.Rounded.Palette,
                    contentDescription = "Theme Studio",
                    tint = primary,
                    onClick = onOpenAppearance
                )
            }
        }

        // 2. Glowing Omni-Command Search Capsule
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RabbitShapes.field,
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                shadowElevation = 8.dp,
                border = BorderStroke(
                    1.25.dp,
                    Brush.linearGradient(
                        listOf(
                            (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.65f),
                            secondary.copy(alpha = 0.35f),
                            Color.White.copy(alpha = 0.14f)
                        )
                    )
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RabbitShapes.pill,
                        color = (if (uiState.isPrivateMode) BravePurple else primary).copy(alpha = 0.18f),
                        modifier = Modifier.clickable(onClick = onOpenSearchEnginePicker)
                    ) {
                        Text(
                            text = uiState.searchEngine.displayName.substringBefore(' '),
                            color = if (uiState.isPrivateMode) BravePurple else primary,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp)
                        )
                    }
                    TextField(
                        value = homeQuery,
                        onValueChange = { homeQuery = it },
                        placeholder = {
                            Text(
                                if (uiState.isPrivateMode) "Search privately or paste URL…" else "Ask, search, or enter any URL…",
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
                        keyboardActions = KeyboardActions(
                            onGo = {
                                if (hasQuery) {
                                    onSearchOrUrl(homeQuery.trim())
                                    homeQuery = ""
                                }
                            }
                        )
                    )
                    Surface(
                        shape = CircleShape,
                        color = if (hasQuery) primary else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier
                            .size(38.dp)
                            .clickable {
                                if (hasQuery) {
                                    onSearchOrUrl(homeQuery.trim())
                                    homeQuery = ""
                                }
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (hasQuery) Icons.AutoMirrored.Rounded.ArrowForward else Icons.Rounded.Search,
                                contentDescription = "Go",
                                tint = if (hasQuery) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            // Quick explore pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickExploreChips.forEach { (label, url) ->
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                        modifier = Modifier.clickable { onSearchOrUrl(url) }
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // 3. Live Now Playing Mini-Bar (when music is active/loaded)
        if (currentAudioTrack != null) {
            RabbitPressCard(
                onClick = onOpenMusic,
                reduceMotion = reduceMotion,
                selected = uiState.isLocalAudioPlaying,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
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

        // 4. Open Tabs Quick Switcher Strip (when 2+ tabs exist)
        if (uiState.tabs.size > 1) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "OPEN TABS (${uiState.tabs.size})",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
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
                            color = if (isActive) primary.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
                            border = BorderStroke(
                                1.dp,
                                if (isActive) primary.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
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

        // 5. 2x2 Spatial Suite Bento Launcher Grid
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SuiteBentoTile(
                    title = "Music Studio",
                    subtitle = if (uiState.isLocalAudioPlaying) "Playing now"
                    else if (uiState.localAudioTracks.isNotEmpty()) "${uiState.localAudioTracks.size} tracks"
                    else "Scan & play offline",
                    icon = Icons.Rounded.MusicNote,
                    accent = NeonPink,
                    reduceMotion = reduceMotion,
                    onClick = onOpenMusic,
                    modifier = Modifier.weight(1f)
                )
                SuiteBentoTile(
                    title = "Video Cinema",
                    subtitle = "VLC 4K • PiP • Gestures",
                    icon = Icons.Rounded.VideoLibrary,
                    accent = NeonCyan,
                    reduceMotion = reduceMotion,
                    onClick = onOpenVideo,
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val totalDownloads = uiState.downloads.size + uiState.liveDownloads.size + uiState.mediaDownloads.size
                SuiteBentoTile(
                    title = "Downloads",
                    subtitle = if (totalDownloads > 0) "$totalDownloads saved / active" else "Video & file catcher",
                    icon = Icons.Rounded.Download,
                    accent = BraveShieldGreen,
                    reduceMotion = reduceMotion,
                    onClick = onOpenDownloads,
                    modifier = Modifier.weight(1f)
                )
                val totalApps = uiState.installedWebApps.size + uiState.clonedApps.size
                SuiteBentoTile(
                    title = "Apps & Clones",
                    subtitle = if (totalApps > 0) "$totalApps web apps & spaces" else "Isolated accounts",
                    icon = Icons.Rounded.Apps,
                    accent = NeonViolet,
                    reduceMotion = reduceMotion,
                    onClick = onOpenApps,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // 6. Privacy & Shields Telemetry Bento Card
        if (uiState.appearanceConfig.showPrivacyStats) {
            RabbitPressCard(
                onClick = onOpenShields,
                reduceMotion = reduceMotion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shield,
                                contentDescription = null,
                                tint = if (uiState.shieldEnabled) BraveShieldGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (uiState.shieldEnabled) "Rabbit Shields Active" else "Shields Paused",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = (if (uiState.httpsOnlyEnabled) BraveShieldGreen else MaterialTheme.colorScheme.outline).copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = if (uiState.httpsOnlyEnabled) "HTTPS-ONLY" else "HTTP ALLOWED",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (uiState.httpsOnlyEnabled) BraveShieldGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HomeMetric(
                            value = uiState.privacyStats.totalTrackersBlocked.toString(),
                            label = "Trackers Blocked",
                            valueColor = primary,
                            modifier = Modifier.weight(1f)
                        )
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(28.dp)
                                .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        )
                        HomeMetric(
                            value = String.format(Locale.US, "%.1f MB", uiState.privacyStats.estimatedDataSavedMb),
                            label = "Data Saved",
                            valueColor = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(28.dp)
                                .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        )
                        HomeMetric(
                            value = if (uiState.wireGuardStatus.isUp) "WG On" else if (uiState.proxyConfig.enabled) "Proxy" else "Direct",
                            label = "Route",
                            valueColor = if (uiState.wireGuardStatus.isUp || uiState.proxyConfig.enabled) BraveShieldGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // 7. Customizable Speed Dial Glass Grid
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
                        color = primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        TextButton(
                            onClick = { showAddShortcutDialog = true }
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(3.dp))
                            Text("Add", style = MaterialTheme.typography.labelMedium)
                        }
                        TextButton(
                            onClick = { editSpeedDial = !editSpeedDial }
                        ) {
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
                Text("Explore Rabbit OS v8.0 Features", style = MaterialTheme.typography.labelMedium)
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
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
        modifier = Modifier
            .size(38.dp)
            .clickable(onClick = onClick)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = tint,
                modifier = Modifier.size(19.dp)
            )
        }
    }
}

@Composable
private fun SuiteBentoTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    reduceMotion: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    RabbitPressCard(
        onClick = onClick,
        reduceMotion = reduceMotion,
        shape = RoundedCornerShape(22.dp),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(
                            accent.copy(alpha = 0.14f),
                            Color.Transparent
                        )
                    )
                )
                .padding(14.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                BentoIconBadge(icon = icon, tint = accent, size = 40.dp)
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
                        style = MaterialTheme.typography.bodySmall,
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
private fun HomeMetric(
    value: String,
    label: String,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.merge(TabularNumbers),
            fontWeight = FontWeight.ExtraBold,
            color = valueColor,
            maxLines = 1
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
    }
}
