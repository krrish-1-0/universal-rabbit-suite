package com.universalbrowser.app.ui.music

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.core.permissions.PermissionManager
import com.universalbrowser.app.data.LocalAudioTrack
import com.universalbrowser.app.ui.designsystem.EmptyState
import com.universalbrowser.app.ui.designsystem.GlowingVinylDisc
import com.universalbrowser.app.ui.designsystem.PulsingEqualizerBars
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.theme.TabularNumbers
import java.util.Locale

private enum class MusicFilterTab(val label: String) {
    SONGS("Songs"),
    ARTISTS("Artists"),
    ALBUMS("Albums"),
    FAVORITES("Favorites")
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
    onSeekTo: (Long) -> Unit = {},
    onToggleShuffle: () -> Unit = {},
    onCycleRepeat: () -> Unit = {},
    onCycleSpeed: () -> Unit = {},
    onToggleFavorite: (Long) -> Unit = {},
    onOpenSuiteSwitcher: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val reduceMotion = uiState.appearanceConfig.reduceMotion
    var filterTab by remember { mutableStateOf(MusicFilterTab.SONGS) }
    var selectedGroup by remember { mutableStateOf<String?>(null) }
    var showSearch by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var hasAudioPermission by remember { mutableStateOf(PermissionManager.hasAudioReadAccess(context)) }
    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    androidx.compose.runtime.DisposableEffect(lifecycleOwner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                hasAudioPermission = PermissionManager.hasAudioReadAccess(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val audioPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) {
        PermissionManager.markRequested(context, PermissionManager.audioPermissions())
        hasAudioPermission = PermissionManager.hasAudioReadAccess(context)
        if (hasAudioPermission) onScanMusic()
    }
    var nowPlayingExpanded by remember { mutableStateOf(false) }
    var showTimerDialog by remember { mutableStateOf(false) }

    LaunchedEffect(hasAudioPermission) {
        if (hasAudioPermission && uiState.localAudioTracks.isEmpty()) onScanMusic()
    }

    val currentTrack = uiState.currentAudioIndex?.let { uiState.localAudioTracks.getOrNull(it) }
    val favorites = uiState.favoriteAudioIds

    val artistGroups by remember(uiState.localAudioTracks) {
        derivedStateOf {
            uiState.localAudioTracks
                .groupBy { it.artist }
                .map { (artist, list) -> artist to list.size }
                .sortedByDescending { it.second }
        }
    }

    val albumGroups by remember(uiState.localAudioTracks) {
        derivedStateOf {
            uiState.localAudioTracks
                .groupBy { it.album }
                .map { (album, list) -> album to list.size }
                .sortedByDescending { it.second }
        }
    }

    val displayTracks by remember(uiState.localAudioTracks, searchQuery, filterTab, selectedGroup, favorites) {
        derivedStateOf {
            val base = when {
                filterTab == MusicFilterTab.FAVORITES -> uiState.localAudioTracks.filter { it.id in favorites }
                filterTab == MusicFilterTab.ARTISTS && selectedGroup != null ->
                    uiState.localAudioTracks.filter { it.artist == selectedGroup }
                filterTab == MusicFilterTab.ALBUMS && selectedGroup != null ->
                    uiState.localAudioTracks.filter { it.album == selectedGroup }
                else -> uiState.localAudioTracks
            }
            val q = searchQuery.trim().lowercase(Locale.ROOT)
            if (q.isEmpty()) base
            else base.filter {
                it.title.lowercase(Locale.ROOT).contains(q) ||
                    it.artist.lowercase(Locale.ROOT).contains(q) ||
                    it.album.lowercase(Locale.ROOT).contains(q)
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            if (hasAudioPermission) {
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${uiState.localAudioTracks.size} local tracks • Offline Player",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        uiState.audioTimerSecondsRemaining?.let { sec ->
                            Text(
                                text = "Sleep timer: ${sec / 60}:${String.format(Locale.US, "%02d", sec % 60)}",
                                style = MaterialTheme.typography.labelSmall.merge(TabularNumbers),
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = {
                            showSearch = !showSearch
                            if (!showSearch) searchQuery = ""
                        }) {
                            Icon(if (showSearch) Icons.Default.Close else Icons.Default.Search, "Search music")
                        }
                        IconButton(onClick = { showTimerDialog = true }) {
                            Icon(
                                Icons.Default.Timer,
                                "Sleep Timer",
                                tint = if (uiState.audioTimerSecondsRemaining != null) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onScanMusic() }) {
                            Icon(Icons.Default.Refresh, "Rescan audio")
                        }
                    }
                }

                AnimatedVisibility(
                    visible = showSearch,
                    enter = fadeIn(tween(180)) + expandVertically(tween(200)),
                    exit = fadeOut(tween(150)) + shrinkVertically(tween(180))
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search songs, artists, or albums…") },
                        leadingIcon = { Icon(Icons.Default.Search, null) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MusicFilterTab.entries.forEach { tab ->
                        FilterChip(
                            selected = filterTab == tab,
                            onClick = {
                                filterTab = tab
                                selectedGroup = null
                            },
                            label = {
                                val countSuffix = when (tab) {
                                    MusicFilterTab.FAVORITES -> if (favorites.isNotEmpty()) " (${favorites.size})" else ""
                                    else -> ""
                                }
                                Text("${tab.label}$countSuffix")
                            }
                        )
                    }
                }
            }

            if (selectedGroup != null) {
                Spacer(Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { selectedGroup = null }
                        .padding(vertical = 4.dp, horizontal = 4.dp)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = selectedGroup.orEmpty(),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            val showGroupList = (filterTab == MusicFilterTab.ARTISTS || filterTab == MusicFilterTab.ALBUMS) &&
                selectedGroup == null && searchQuery.isBlank()

            val bottomPad = if (currentTrack != null) 92.dp else 16.dp

            AnimatedContent(
                targetState = Triple(hasAudioPermission, showGroupList, filterTab),
                transitionSpec = {
                    if (reduceMotion) fadeIn(tween(1)) togetherWith fadeOut(tween(1))
                    else fadeIn(tween(200)) togetherWith fadeOut(tween(150))
                },
                label = "musicContent",
                modifier = Modifier.weight(1f)
            ) { (permitted, grouping, tab) ->
                when {
                    !permitted -> {
                        EmptyState(
                            icon = Icons.Default.MusicNote,
                            title = "Audio access required",
                            message = PermissionManager.audioRationale(),
                            primaryLabel = "Allow audio access",
                            onPrimaryClick = { audioPermissionLauncher.launch(PermissionManager.audioPermissions()) },
                            secondaryLabel = "Open settings",
                            onSecondaryClick = { PermissionManager.openAppSettings(context) },
                            heroContent = {
                                GlowingVinylDisc(
                                    accentColor = MaterialTheme.colorScheme.primary,
                                    isSpinning = false,
                                    reduceMotion = reduceMotion,
                                    size = 186.dp
                                )
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    grouping && uiState.localAudioTracks.isNotEmpty() -> {
                        val groups = if (tab == MusicFilterTab.ARTISTS) artistGroups else albumGroups
                        val groupIcon = if (tab == MusicFilterTab.ARTISTS) Icons.Default.Person else Icons.Default.Album
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = bottomPad),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(groups, key = { it.first }) { (name, count) ->
                                RabbitPressCard(
                                    onClick = { selectedGroup = name },
                                    reduceMotion = reduceMotion,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(MaterialTheme.colorScheme.primaryContainer),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(groupIcon, null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                                        }
                                        Spacer(Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(name, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                            Text(
                                                "$count ${if (count == 1) "track" else "tracks"}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    displayTracks.isEmpty() -> {
                        EmptyState(
                            icon = Icons.Default.MusicNote,
                            title = when (tab) {
                                MusicFilterTab.FAVORITES -> "No favorite tracks yet"
                                else -> "No audio tracks found"
                            },
                            message = when (tab) {
                                MusicFilterTab.FAVORITES -> "Tap the heart icon on any song to pin it here."
                                else -> "Private on-device scanning only"
                            },
                            primaryLabel = if (tab == MusicFilterTab.FAVORITES) null else "Scan device audio",
                            onPrimaryClick = if (tab == MusicFilterTab.FAVORITES) null else onScanMusic,
                            heroContent = {
                                GlowingVinylDisc(
                                    accentColor = MaterialTheme.colorScheme.primary,
                                    isSpinning = false,
                                    reduceMotion = reduceMotion,
                                    size = 164.dp
                                )
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = bottomPad),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            itemsIndexed(displayTracks, key = { _, t -> t.id }) { _, track ->
                                val actualIdx = uiState.localAudioTracks.indexOfFirst { it.id == track.id }.coerceAtLeast(0)
                                TrackListRow(
                                    track = track,
                                    isCurrent = currentTrack?.id == track.id,
                                    isPlaying = currentTrack?.id == track.id && uiState.isLocalAudioPlaying,
                                    isFavorite = track.id in favorites,
                                    reduceMotion = reduceMotion,
                                    onClick = { onPlayTrack(actualIdx) },
                                    onToggleFavorite = { onToggleFavorite(track.id) }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Floating animated mini-player
        AnimatedVisibility(
            visible = currentTrack != null,
            enter = fadeIn(tween(220)) + slideInVertically(tween(260)) { it / 2 },
            exit = fadeOut(tween(180)) + slideOutVertically(tween(220)) { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            currentTrack?.let { track ->
                val progress = if (uiState.localAudioDurationMs > 0L) {
                    (uiState.localAudioPositionMs.toFloat() / uiState.localAudioDurationMs.toFloat()).coerceIn(0f, 1f)
                } else 0f

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { nowPlayingExpanded = true },
                    shape = RoundedCornerShape(18.dp),
                    tonalElevation = 6.dp,
                    shadowElevation = 8.dp,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                if (uiState.isLocalAudioPlaying) {
                                    PulsingEqualizerBars(
                                        isPlaying = true,
                                        color = MaterialTheme.colorScheme.primary,
                                        reduceMotion = reduceMotion
                                    )
                                } else {
                                    Icon(Icons.Default.MusicNote, null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                                }
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    track.title,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    track.artist,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            IconButton(onClick = onPrevTrack, modifier = Modifier.size(38.dp)) {
                                Icon(Icons.Default.SkipPrevious, "Previous")
                            }
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .clickable(onClick = onTogglePlayPause)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        if (uiState.isLocalAudioPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                        "Play or pause",
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            IconButton(onClick = onNextTrack, modifier = Modifier.size(38.dp)) {
                                Icon(Icons.Default.SkipNext, "Next")
                            }
                        }
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(3.dp)
                        )
                    }
                }
            }
        }
    }

    if (nowPlayingExpanded && currentTrack != null) {
        val artScale by animateFloatAsState(
            targetValue = if (uiState.isLocalAudioPlaying && !reduceMotion) 1.0f else 0.92f,
            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
            label = "nowPlayingArtScale"
        )
        val duration = uiState.localAudioDurationMs.coerceAtLeast(1L)
        val position = uiState.localAudioPositionMs.coerceIn(0L, duration)

        ModalBottomSheet(
            onDismissRequest = { nowPlayingExpanded = false },
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
            contentColor = MaterialTheme.colorScheme.onSurface,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(176.dp)
                        .graphicsLayer {
                            scaleX = artScale
                            scaleY = artScale
                        }
                        .clip(RoundedCornerShape(32.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primaryContainer,
                                    MaterialTheme.colorScheme.secondaryContainer
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (uiState.isLocalAudioPlaying) {
                        PulsingEqualizerBars(
                            isPlaying = true,
                            color = MaterialTheme.colorScheme.primary,
                            reduceMotion = reduceMotion,
                            modifier = Modifier.graphicsLayer {
                                scaleX = 2.4f
                                scaleY = 2.4f
                            }
                        )
                    } else {
                        Icon(
                            Icons.Default.MusicNote,
                            null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        currentTrack.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        "${currentTrack.artist} • ${currentTrack.album}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Column(modifier = Modifier.fillMaxWidth()) {
                    Slider(
                        value = (position.toFloat() / duration.toFloat()).coerceIn(0f, 1f),
                        onValueChange = { frac -> onSeekTo((frac * duration).toLong()) }
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            formatAudioDuration(position),
                            style = MaterialTheme.typography.labelSmall.merge(TabularNumbers),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            formatAudioDuration(duration),
                            style = MaterialTheme.typography.labelSmall.merge(TabularNumbers),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onToggleShuffle) {
                        Icon(
                            Icons.Default.Shuffle,
                            "Shuffle",
                            tint = if (uiState.audioShuffleEnabled) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onPrevTrack) {
                        Icon(Icons.Default.SkipPrevious, "Previous", modifier = Modifier.size(30.dp))
                    }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        shadowElevation = 4.dp,
                        modifier = Modifier
                            .size(62.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onTogglePlayPause)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                if (uiState.isLocalAudioPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                "Play or pause",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                    IconButton(onClick = onNextTrack) {
                        Icon(Icons.Default.SkipNext, "Next", modifier = Modifier.size(30.dp))
                    }
                    IconButton(onClick = onCycleRepeat) {
                        Icon(
                            imageVector = if (uiState.audioRepeatMode == 2) Icons.Default.RepeatOne else Icons.Default.Repeat,
                            contentDescription = "Repeat mode",
                            tint = if (uiState.audioRepeatMode > 0) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = uiState.audioPlaybackSpeed != 1.0f,
                        onClick = onCycleSpeed,
                        leadingIcon = { Icon(Icons.Default.Speed, null, modifier = Modifier.size(16.dp)) },
                        label = { Text("${uiState.audioPlaybackSpeed}x") }
                    )
                    FilterChip(
                        selected = currentTrack.id in favorites,
                        onClick = { onToggleFavorite(currentTrack.id) },
                        leadingIcon = {
                            Icon(
                                if (currentTrack.id in favorites) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = { Text(if (currentTrack.id in favorites) "Favorited" else "Favorite") }
                    )
                    FilterChip(
                        selected = uiState.audioTimerSecondsRemaining != null,
                        onClick = { showTimerDialog = true },
                        leadingIcon = { Icon(Icons.Default.Timer, null, modifier = Modifier.size(16.dp)) },
                        label = {
                            val sec = uiState.audioTimerSecondsRemaining
                            Text(if (sec != null) "${sec / 60}m" else "Timer")
                        }
                    )
                }

                Spacer(Modifier.height(14.dp))
            }
        }
    }

    if (showTimerDialog) {
        AlertDialog(
            onDismissRequest = { showTimerDialog = false },
            title = { Text("Sleep Timer") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    uiState.audioTimerSecondsRemaining?.let { sec ->
                        Text(
                            "Remaining: ${sec / 60}:${String.format(Locale.US, "%02d", sec % 60)}",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.bodyMedium.merge(TabularNumbers)
                        )
                    }
                    listOf(0 to "Off", 15 to "15 minutes", 30 to "30 minutes", 60 to "60 minutes").forEach { (mins, label) ->
                        Button(
                            onClick = {
                                onStartSleepTimer(mins)
                                showTimerDialog = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(label)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showTimerDialog = false }) { Text("Close") }
            }
        )
    }
}

@Composable
private fun TrackListRow(
    track: LocalAudioTrack,
    isCurrent: Boolean,
    isPlaying: Boolean,
    isFavorite: Boolean,
    reduceMotion: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    RabbitPressCard(
        onClick = onClick,
        selected = isCurrent,
        reduceMotion = reduceMotion,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (isCurrent) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                        else MaterialTheme.colorScheme.surfaceVariant
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isPlaying) {
                    PulsingEqualizerBars(
                        isPlaying = true,
                        color = MaterialTheme.colorScheme.primary,
                        reduceMotion = reduceMotion
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.MusicNote,
                        contentDescription = null,
                        tint = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = track.title,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                    color = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${track.artist} • ${formatAudioDuration(track.durationMs)}",
                    style = MaterialTheme.typography.bodySmall.merge(TabularNumbers),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Toggle favorite",
                    tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun formatAudioDuration(ms: Long): String {
    if (ms <= 0L) return "0:00"
    val totalSec = ms / 1000L
    return String.format(Locale.US, "%d:%02d", totalSec / 60L, totalSec % 60L)
}
