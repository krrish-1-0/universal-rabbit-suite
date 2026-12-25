package com.universalbrowser.app.ui.music

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.ui.platform.LocalContext
import com.universalbrowser.app.core.permissions.PermissionManager
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Equalizer
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.data.LocalAudioTrack
import java.util.Locale

private enum class MusicNavTab {
    HOME,
    LIBRARY,
    PLAYLISTS,
    SEARCH
}

private enum class LibrarySubTab {
    SONGS,
    ALBUMS,
    ARTISTS,
    FOLDERS
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RabbitMusicScreen(
    uiState: BrowserUiState,
    onScanMusic: () -> Unit,
    onPlayTrack: (Int) -> Unit,
    onTogglePlayPause: () -> Unit,
    onNextTrack: () -> Unit,
    onPrevTrack: () -> Unit,
    onStartSleepTimer: (Int) -> Unit,
    onOpenSuiteSwitcher: () -> Unit
) {
    var navTab by remember { mutableStateOf(MusicNavTab.HOME) }
    var libTab by remember { mutableStateOf(LibrarySubTab.SONGS) }
    var searchQuery by remember { mutableStateOf("") }
    val context = LocalContext.current
    var hasAudioPermission by remember { mutableStateOf(PermissionManager.hasMediaPermissions(context)) }
    val audioPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) {
        PermissionManager.markRequested(context, PermissionManager.mediaPermissions())
        hasAudioPermission = PermissionManager.hasMediaPermissions(context)
        if (hasAudioPermission) onScanMusic()
    }
    var nowPlayingExpanded by remember { mutableStateOf(false) }
    var showTimerSpeedSheet by remember { mutableStateOf(false) }
    var favorites by remember { mutableStateOf(setOf<Long>()) }

    LaunchedEffect(hasAudioPermission) {
        if (hasAudioPermission && uiState.localAudioTracks.isEmpty()) onScanMusic()
    }

    val currentTrack = uiState.currentAudioIndex?.let { uiState.localAudioTracks.getOrNull(it) }

    val displayTracks by remember(uiState.localAudioTracks, searchQuery, navTab, favorites) {
        derivedStateOf {
            val base = if (navTab == MusicNavTab.PLAYLISTS) {
                uiState.localAudioTracks.filter { it.id in favorites }
            } else {
                uiState.localAudioTracks
            }
            val q = searchQuery.trim().lowercase(Locale.ROOT)
            if (q.isEmpty()) base
            else base.filter {
                it.title.lowercase(Locale.ROOT).contains(q) ||
                    it.artist.lowercase(Locale.ROOT).contains(q)
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            Column {
                currentTrack?.let { track ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { nowPlayingExpanded = true },
                        tonalElevation = 4.dp,
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.MusicNote, null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.SemiBold)
                                Text(
                                    track.artist,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                            IconButton(onClick = onPrevTrack) { Icon(Icons.Default.SkipPrevious, "Previous") }
                            IconButton(onClick = onTogglePlayPause) {
                                Icon(
                                    if (uiState.isLocalAudioPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    "Play/Pause"
                                )
                            }
                            IconButton(onClick = onNextTrack) { Icon(Icons.Default.SkipNext, "Next") }
                        }
                    }
                }
                NavigationBar {
                    NavigationBarItem(
                        selected = navTab == MusicNavTab.HOME,
                        onClick = { navTab = MusicNavTab.HOME },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("Home") }
                    )
                    NavigationBarItem(
                        selected = navTab == MusicNavTab.LIBRARY,
                        onClick = { navTab = MusicNavTab.LIBRARY },
                        icon = { Icon(Icons.Default.LibraryMusic, null) },
                        label = { Text("Library") }
                    )
                    NavigationBarItem(
                        selected = navTab == MusicNavTab.PLAYLISTS,
                        onClick = { navTab = MusicNavTab.PLAYLISTS },
                        icon = { Icon(Icons.AutoMirrored.Filled.QueueMusic, null) },
                        label = { Text("Favorites") }
                    )
                    NavigationBarItem(
                        selected = navTab == MusicNavTab.SEARCH,
                        onClick = { navTab = MusicNavTab.SEARCH },
                        icon = { Icon(Icons.Default.Search, null) },
                        label = { Text("Search") }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Rabbit Music",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${uiState.localAudioTracks.size} local tracks • Offline Player",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row {
                    IconButton(onClick = { showTimerSpeedSheet = true }) {
                        Icon(Icons.Default.Timer, "Sleep Timer")
                    }
                    IconButton(onClick = {
                        if (hasAudioPermission) onScanMusic()
                        else audioPermissionLauncher.launch(PermissionManager.mediaPermissions())
                    }) {
                        Icon(Icons.Default.Refresh, "Rescan")
                    }
                    IconButton(onClick = onOpenSuiteSwitcher) {
                        Icon(Icons.Default.Apps, "Suite navigation")
                    }
                }
            }

            if (navTab == MusicNavTab.LIBRARY) {
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LibrarySubTab.entries.forEach { sub ->
                        FilterChip(
                            selected = libTab == sub,
                            onClick = { libTab = sub },
                            label = { Text(sub.name.lowercase().replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }
            }

            if (navTab == MusicNavTab.SEARCH) {
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search songs or artists…") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(Modifier.height(10.dp))
            if (displayTracks.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Icon(Icons.Default.MusicNote, null, modifier = Modifier.size(48.dp))
                        Text(
                            when {
                                !hasAudioPermission -> "Audio permission required"
                                navTab == MusicNavTab.PLAYLISTS -> "No liked tracks this session"
                                else -> "No audio tracks found on device"
                            },
                            fontWeight = FontWeight.SemiBold
                        )
                        if (!hasAudioPermission) {
                            Text(
                                PermissionManager.rationale(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = { audioPermissionLauncher.launch(PermissionManager.mediaPermissions()) }) {
                                    Text("Allow access")
                                }
                                TextButton(onClick = { PermissionManager.openAppSettings(context) }) {
                                    Text("Open settings")
                                }
                            }
                        } else {
                            Button(onClick = onScanMusic) { Text("Scan Device Audio") }
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(displayTracks, key = { _, t -> t.id }) { _, track ->
                        val actualIdx = uiState.localAudioTracks.indexOfFirst { it.id == track.id }.coerceAtLeast(0)
                        TrackListRow(
                            track = track,
                            isCurrent = currentTrack?.id == track.id,
                            isFavorite = track.id in favorites,
                            onClick = { onPlayTrack(actualIdx) },
                            onToggleFavorite = {
                                favorites = if (track.id in favorites) favorites - track.id else favorites + track.id
                            }
                        )
                    }
                }
            }
        }
    }

    if (nowPlayingExpanded && currentTrack != null) {
        ModalBottomSheet(onDismissRequest = { nowPlayingExpanded = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.MusicNote,
                        null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(currentTrack.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(currentTrack.artist, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onPrevTrack) { Icon(Icons.Default.SkipPrevious, "Previous") }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(56.dp).clickable { onTogglePlayPause() }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                if (uiState.isLocalAudioPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                "Play/Pause",
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                    IconButton(onClick = onNextTrack) { Icon(Icons.Default.SkipNext, "Next") }
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }



    if (showTimerSpeedSheet) {
        AlertDialog(
            onDismissRequest = { showTimerSpeedSheet = false },
            title = { Text("Sleep Timer") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    uiState.audioTimerSecondsRemaining?.let { sec ->
                        Text(
                            "Remaining: ${sec / 60}:${String.format(Locale.US, "%02d", sec % 60)}",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    listOf(0 to "Off", 15 to "15 minutes", 30 to "30 minutes", 60 to "60 minutes").forEach { (mins, label) ->
                        Button(
                            onClick = {
                                onStartSleepTimer(mins)
                                showTimerSpeedSheet = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(label)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showTimerSpeedSheet = false }) { Text("Close") }
            }
        )
    }
}

@Composable
private fun TrackListRow(
    track: LocalAudioTrack,
    isCurrent: Boolean,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCurrent) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.MusicNote,
                contentDescription = null,
                tint = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = track.title,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium
                )
                Text(
                    text = "${track.artist} • ${formatAudioDuration(track.durationMs)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun formatAudioDuration(ms: Long): String {
    if (ms <= 0L) return "--:--"
    val totalSec = ms / 1000L
    return String.format(Locale.US, "%d:%02d", totalSec / 60L, totalSec % 60L)
}
