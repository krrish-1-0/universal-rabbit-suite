package com.universalbrowser.app.ui.library

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.media.VlcMediaPlayerEngine
import com.universalbrowser.app.ui.music.RabbitMusicScreen
import com.universalbrowser.app.ui.shell.LibrarySegment
import com.universalbrowser.app.ui.video.RabbitVideoScreen

@Composable
fun LibraryRootScreen(
    uiState: BrowserUiState,
    vlcEngine: VlcMediaPlayerEngine,
    selectedSegment: LibrarySegment,
    onSelectSegment: (LibrarySegment) -> Unit,
    onScanMusic: () -> Unit,
    onPlayTrack: (Int) -> Unit,
    onTogglePlayPause: () -> Unit,
    onNextTrack: () -> Unit,
    onPrevTrack: () -> Unit,
    onStartSleepTimer: (Int) -> Unit,
    onSeekAudio: (Long) -> Unit = {},
    onToggleShuffle: () -> Unit = {},
    onCycleRepeat: () -> Unit = {},
    onCycleAudioSpeed: () -> Unit = {},
    onToggleFavoriteAudio: (Long) -> Unit = {},
    onEnterPipMode: () -> Unit,
    downloadsContent: @Composable () -> Unit,
    playlistsContent: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    val reduceMotion = uiState.appearanceConfig.reduceMotion

    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Library",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )
        ScrollableTabRow(
            selectedTabIndex = selectedSegment.ordinal,
            edgePadding = 12.dp
        ) {
            LibrarySegment.entries.forEach { seg ->
                Tab(
                    selected = selectedSegment == seg,
                    onClick = { onSelectSegment(seg) },
                    text = { Text(seg.label, fontWeight = if (selectedSegment == seg) FontWeight.SemiBold else FontWeight.Normal) }
                )
            }
        }
        AnimatedContent(
            targetState = selectedSegment,
            transitionSpec = {
                if (reduceMotion) {
                    fadeIn(tween(1)) togetherWith fadeOut(tween(1))
                } else {
                    val forward = targetState.ordinal >= initialState.ordinal
                    (fadeIn(tween(200)) + slideInHorizontally(tween(220)) { if (forward) it / 12 else -it / 12 }) togetherWith
                        (fadeOut(tween(150)) + slideOutHorizontally(tween(180)) { if (forward) -it / 12 else it / 12 })
                }
            },
            label = "librarySegmentTransition",
            modifier = Modifier.weight(1f)
        ) { seg ->
            when (seg) {
                LibrarySegment.MUSIC -> RabbitMusicScreen(
                    uiState = uiState,
                    onScanMusic = onScanMusic,
                    onPlayTrack = onPlayTrack,
                    onTogglePlayPause = onTogglePlayPause,
                    onNextTrack = onNextTrack,
                    onPrevTrack = onPrevTrack,
                    onStartSleepTimer = onStartSleepTimer,
                    onSeekTo = onSeekAudio,
                    onToggleShuffle = onToggleShuffle,
                    onCycleRepeat = onCycleRepeat,
                    onCycleSpeed = onCycleAudioSpeed,
                    onToggleFavorite = onToggleFavoriteAudio
                )
                LibrarySegment.VIDEO -> RabbitVideoScreen(
                    vlcEngine = vlcEngine,
                    onEnterPipMode = onEnterPipMode,
                    reduceMotion = reduceMotion
                )
                LibrarySegment.DOWNLOADS -> downloadsContent()
                LibrarySegment.PLAYLISTS -> playlistsContent()
            }
        }
    }
}
