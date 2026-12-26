package com.universalbrowser.app.ui.library

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.media.VlcMediaPlayerEngine
import com.universalbrowser.app.ui.designsystem.GlassSegmentedControl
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
    val totalMediaItems = uiState.localAudioTracks.size + uiState.downloads.size + uiState.mediaDownloads.size

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Media Studio",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Offline music, 4K VLC cinema & downloads",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = "$totalMediaItems items",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            GlassSegmentedControl(
                items = LibrarySegment.entries.map { it.label },
                selectedIndex = selectedSegment.ordinal,
                onSelect = { idx -> onSelectSegment(LibrarySegment.entries[idx]) },
                reduceMotion = reduceMotion
            )
        }

        Spacer(Modifier.height(2.dp))

        AnimatedContent(
            targetState = selectedSegment,
            transitionSpec = {
                if (reduceMotion) {
                    fadeIn(tween(1)) togetherWith fadeOut(tween(1))
                } else {
                    val forward = targetState.ordinal >= initialState.ordinal
                    (fadeIn(tween(200)) + slideInHorizontally(tween(220)) { if (forward) it / 10 else -it / 10 }) togetherWith
                        (fadeOut(tween(150)) + slideOutHorizontally(tween(180)) { if (forward) -it / 10 else it / 10 })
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
