package com.universalbrowser.app.ui.video

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.universalbrowser.app.core.permissions.PermissionManager
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.AspectRatio
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PictureInPictureAlt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.universalbrowser.app.media.VlcMediaPlayerEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.videolan.libvlc.util.VLCVideoLayout
import java.util.Locale

data class LocalVideoItem(
    val id: Long,
    val title: String,
    val folder: String,
    val uri: Uri,
    val durationMs: Long,
    val sizeBytes: Long,
    val resolution: String
)

private suspend fun scanDeviceVideos(context: Context): List<LocalVideoItem> =
    withContext(Dispatchers.IO) {
        val result = mutableListOf<LocalVideoItem>()
        val projection = arrayOf(
            MediaStore.Video.Media._ID,
            MediaStore.Video.Media.DISPLAY_NAME,
            MediaStore.Video.Media.BUCKET_DISPLAY_NAME,
            MediaStore.Video.Media.DURATION,
            MediaStore.Video.Media.SIZE,
            MediaStore.Video.Media.WIDTH,
            MediaStore.Video.Media.HEIGHT
        )
        runCatching {
            context.contentResolver.query(
                MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
                projection,
                null,
                null,
                "${MediaStore.Video.Media.DATE_ADDED} DESC"
            )?.use { cursor ->
                val idCol = cursor.getColumnIndexOrThrow(MediaStore.Video.Media._ID)
                val nameCol = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DISPLAY_NAME)
                val folderCol = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.BUCKET_DISPLAY_NAME)
                val durCol = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DURATION)
                val sizeCol = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.SIZE)
                val wCol = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.WIDTH)
                val hCol = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.HEIGHT)
                while (cursor.moveToNext()) {
                    val id = cursor.getLong(idCol)
                    val title = cursor.getString(nameCol)?.ifBlank { "Video $id" } ?: "Video $id"
                    val folder = cursor.getString(folderCol)?.ifBlank { "Videos" } ?: "Videos"
                    val dur = cursor.getLong(durCol)
                    val size = cursor.getLong(sizeCol)
                    val w = cursor.getInt(wCol)
                    val h = cursor.getInt(hCol)
                    val res = if (w > 0 && h > 0) "${w}x${h}" else "HD"
                    val uri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id)
                    result.add(LocalVideoItem(id, title, folder, uri, dur, size, res))
                }
            }
        }
        result
    }

@Composable
fun RabbitVideoScreen(
    vlcEngine: VlcMediaPlayerEngine,
    onEnterPipMode: () -> Unit,
    onOpenSuiteSwitcher: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var videos by remember { mutableStateOf<List<LocalVideoItem>>(emptyList()) }
    var searchQuery by remember { mutableStateOf("") }
    var folderMode by remember { mutableStateOf(false) }
    var selectedFolder by remember { mutableStateOf<String?>(null) }
    var activeVideo by remember { mutableStateOf<LocalVideoItem?>(null) }
    var hasVideoPermission by remember { mutableStateOf(PermissionManager.hasMediaPermissions(context)) }
    val videoPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) {
        PermissionManager.markRequested(context, PermissionManager.mediaPermissions())
        hasVideoPermission = PermissionManager.hasMediaPermissions(context)
        if (hasVideoPermission) {
            scope.launch { videos = scanDeviceVideos(context) }
        }
    }
    var showStreamDialog by remember { mutableStateOf(false) }
    var streamUrlInput by remember { mutableStateOf("") }
    val progressMap = remember { mutableStateMapOf<Long, Float>() }

    LaunchedEffect(hasVideoPermission) {
        if (hasVideoPermission) {
            videos = scanDeviceVideos(context)
        }
    }

    val folders by remember(videos) {
        derivedStateOf {
            videos.groupBy { it.folder }.map { (name, list) -> name to list.size }.sortedByDescending { it.second }
        }
    }

    val filtered by remember(videos, searchQuery, selectedFolder) {
        derivedStateOf {
            val q = searchQuery.trim().lowercase(Locale.ROOT)
            videos.filter { item ->
                val folderOk = selectedFolder == null || item.folder == selectedFolder
                val queryOk = q.isEmpty() || item.title.lowercase(Locale.ROOT).contains(q) ||
                    item.folder.lowercase(Locale.ROOT).contains(q)
                folderOk && queryOk
            }
        }
    }

    activeVideo?.let { playing ->
        ProVideoPlayerView(
            video = playing,
            vlcEngine = vlcEngine,
            initialProgress = progressMap[playing.id] ?: 0f,
            onSaveProgress = { pos -> progressMap[playing.id] = pos },
            onEnterPipMode = onEnterPipMode,
            onBack = {
                vlcEngine.stop()
                activeVideo = null
            }
        )
        return
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = { showStreamDialog = true }) {
                Icon(Icons.Default.Link, contentDescription = "Open Stream URL")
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
                        text = "Rabbit Video",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${videos.size} local videos • VLC Engine",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row {
                    IconButton(onClick = {
                        scope.launch { videos = scanDeviceVideos(context) }
                    }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Rescan")
                    }
                    IconButton(onClick = onOpenSuiteSwitcher) {
                        Icon(Icons.Default.Apps, contentDescription = "Switch Suite App")
                    }
                }
            }

            if (!hasVideoPermission) {
                Spacer(Modifier.height(10.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Video access required for local library", fontWeight = FontWeight.SemiBold)
                        Text(
                            PermissionManager.rationale(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = { videoPermissionLauncher.launch(PermissionManager.mediaPermissions()) }) {
                                Text("Allow access")
                            }
                            TextButton(onClick = { PermissionManager.openAppSettings(context) }) {
                                Text("Open settings")
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search videos or folders…") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = !folderMode && selectedFolder == null,
                    onClick = {
                        folderMode = false
                        selectedFolder = null
                    },
                    label = { Text("All Videos") }
                )
                FilterChip(
                    selected = folderMode,
                    onClick = { folderMode = !folderMode },
                    label = { Text("Folders (${folders.size})") },
                    leadingIcon = { Icon(Icons.Default.Folder, null, modifier = Modifier.size(16.dp)) }
                )
                selectedFolder?.let { folder ->
                    FilterChip(
                        selected = true,
                        onClick = { selectedFolder = null },
                        label = { Text(folder) }
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            if (folderMode && selectedFolder == null) {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(folders, key = { it.first }) { (name, count) ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedFolder = name
                                    folderMode = false
                                },
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Folder, null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(name, fontWeight = FontWeight.SemiBold)
                                    Text("$count videos", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            } else if (filtered.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.VideoLibrary, null, modifier = Modifier.size(48.dp))
                        Spacer(Modifier.height(8.dp))
                        Text("No videos found", style = MaterialTheme.typography.titleMedium)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 84.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.id }) { item ->
                        VideoGridCard(
                            item = item,
                            resumeProgress = progressMap[item.id] ?: 0f,
                            onClick = { activeVideo = item }
                        )
                    }
                }
            }
        }
    }

    if (showStreamDialog) {
        AlertDialog(
            onDismissRequest = { showStreamDialog = false },
            title = { Text("Open Network Stream") },
            text = {
                OutlinedTextField(
                    value = streamUrlInput,
                    onValueChange = { streamUrlInput = it },
                    label = { Text("Stream URL (HTTP / HLS / RTSP)") },
                    placeholder = { Text("https://example.com/video.m3u8") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    val raw = streamUrlInput.trim()
                    if (raw.isNotBlank()) {
                        activeVideo = LocalVideoItem(
                            id = System.currentTimeMillis(),
                            title = raw.substringAfterLast('/').ifBlank { "Network Stream" },
                            folder = "Stream",
                            uri = Uri.parse(raw),
                            durationMs = 0L,
                            sizeBytes = 0L,
                            resolution = "LIVE"
                        )
                        showStreamDialog = false
                        streamUrlInput = ""
                    }
                }) { Text("Play") }
            },
            dismissButton = {
                TextButton(onClick = { showStreamDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun VideoGridCard(
    item: LocalVideoItem,
    resumeProgress: Float,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${item.folder} • ${item.resolution} • ${formatVideoDuration(item.durationMs)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (resumeProgress > 0.02f) {
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { resumeProgress.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp)
                        .clip(RoundedCornerShape(999.dp))
                )
            }
        }
    }
}

@Composable
private fun ProVideoPlayerView(
    video: LocalVideoItem,
    vlcEngine: VlcMediaPlayerEngine,
    initialProgress: Float,
    onSaveProgress: (Float) -> Unit,
    onEnterPipMode: () -> Unit,
    onBack: () -> Unit
) {
    var controlsVisible by remember { mutableStateOf(true) }
    var screenLocked by remember { mutableStateOf(false) }
    var isPlaying by remember { mutableStateOf(true) }
    var position by remember { mutableFloatStateOf(initialProgress) }
    var speed by remember { mutableFloatStateOf(1.0f) }
    var aspectIndex by remember { mutableIntStateOf(0) }
    var hudMessage by remember { mutableStateOf<String?>(null) }
    val speeds = remember { listOf(0.5f, 1.0f, 1.25f, 1.5f, 2.0f) }

    LaunchedEffect(video.uri) {
        if (video.uri.scheme == "http" || video.uri.scheme == "https" || video.uri.scheme == "rtsp") {
            vlcEngine.playUrl(video.uri.toString(), loop = false, speed = speed)
        } else {
            vlcEngine.playUri(video.uri, loop = false, speed = speed)
        }
        if (initialProgress > 0.02f) {
            delay(300L)
            vlcEngine.seekPercent(initialProgress)
        }
    }

    LaunchedEffect(hudMessage) {
        if (hudMessage != null) {
            delay(1400L)
            hudMessage = null
        }
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(500L)
            val p = vlcEngine.mediaPlayer.position
            if (p in 0f..1f) {
                position = p
                onSaveProgress(p)
            }
            isPlaying = vlcEngine.mediaPlayer.isPlaying
        }
    }

    DisposableEffect(Unit) {
        onDispose { vlcEngine.detachVideoLayout() }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(screenLocked) {
                detectTapGestures(
                    onTap = { controlsVisible = !controlsVisible },
                    onDoubleTap = {
                        if (!screenLocked) {
                            isPlaying = vlcEngine.togglePlayPause()
                            hudMessage = if (isPlaying) "Playing" else "Paused"
                        }
                    }
                )
            }
    ) {
        AndroidView(
            factory = { ctx ->
                VLCVideoLayout(ctx).also { layout ->
                    vlcEngine.attachVideoLayout(layout)
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        AnimatedVisibility(
            visible = hudMessage != null,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.Center)
        ) {
            Surface(
                color = Color.Black.copy(alpha = 0.72f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = hudMessage.orEmpty(),
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        AnimatedVisibility(
            visible = controlsVisible,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.35f))
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (!screenLocked) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                        }
                        Text(
                            text = video.title,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                            fontWeight = FontWeight.SemiBold
                        )
                    } else {
                        Spacer(Modifier.weight(1f))
                    }
                    IconButton(onClick = { screenLocked = !screenLocked }) {
                        Icon(
                            imageVector = if (screenLocked) Icons.Default.Lock else Icons.Default.LockOpen,
                            contentDescription = if (screenLocked) "Unlock controls" else "Lock controls",
                            tint = Color.White
                        )
                    }
                    if (!screenLocked) {
                        IconButton(onClick = onEnterPipMode) {
                            Icon(Icons.Default.PictureInPictureAlt, "Picture-in-Picture", tint = Color.White)
                        }
                    }
                }

                if (!screenLocked) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.BottomCenter)
                    ) {
                        Slider(
                            value = position.coerceIn(0f, 1f),
                            onValueChange = {
                                position = it
                                vlcEngine.seekPercent(it)
                            }
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = {
                                val nextIdx = (speeds.indexOfFirst { it == speed } + 1) % speeds.size
                                speed = speeds[nextIdx]
                                vlcEngine.setRate(speed)
                                hudMessage = "${speed}x"
                            }) {
                                Icon(Icons.Default.Speed, "Speed", tint = Color.White)
                            }
                            IconButton(onClick = {
                                isPlaying = vlcEngine.togglePlayPause()
                            }) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = "Play/Pause",
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                            IconButton(onClick = {
                                aspectIndex = (aspectIndex + 1) % 4
                                hudMessage = vlcEngine.setAspectMode(aspectIndex)
                            }) {
                                Icon(Icons.Default.AspectRatio, "Aspect ratio", tint = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatVideoDuration(ms: Long): String {
    if (ms <= 0L) return "--:--"
    val totalSec = ms / 1000L
    val mins = totalSec / 60L
    val secs = totalSec % 60L
    return String.format(Locale.US, "%d:%02d", mins, secs)
}
