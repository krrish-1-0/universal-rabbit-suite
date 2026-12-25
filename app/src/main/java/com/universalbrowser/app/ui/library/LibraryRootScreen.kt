package com.universalbrowser.app.ui.library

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
    onEnterPipMode: () -> Unit,
    downloadsContent: @Composable () -> Unit,
    playlistsContent: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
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
                    text = { Text(seg.label) }
                )
            }
        }
        when (selectedSegment) {
            LibrarySegment.MUSIC -> RabbitMusicScreen(
                uiState = uiState,
                onScanMusic = onScanMusic,
                onPlayTrack = onPlayTrack,
                onTogglePlayPause = onTogglePlayPause,
                onNextTrack = onNextTrack,
                onPrevTrack = onPrevTrack,
                onStartSleepTimer = onStartSleepTimer,
                onOpenSuiteSwitcher = {}
            )
            LibrarySegment.VIDEO -> RabbitVideoScreen(
                vlcEngine = vlcEngine,
                onEnterPipMode = onEnterPipMode,
                onOpenSuiteSwitcher = {}
            )
            LibrarySegment.DOWNLOADS -> downloadsContent()
            LibrarySegment.PLAYLISTS -> playlistsContent()
        }
    }
}
