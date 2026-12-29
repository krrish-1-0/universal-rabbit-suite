package com.universalbrowser.app.ui.video

import android.app.Activity
import android.content.ContentUris
import android.content.Context
import android.content.ContextWrapper
import android.media.AudioManager
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AspectRatio
import androidx.compose.material.icons.filled.BrightnessHigh
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PictureInPictureAlt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.universalbrowser.app.core.permissions.MediaAccessLevel
import com.universalbrowser.app.core.permissions.PermissionManager
import com.universalbrowser.app.media.VlcMediaPlayerEngine
import com.universalbrowser.app.ui.designsystem.EmptyState
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.theme.TabularNumbers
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

private data class VideoHudOverlay(
    val label: String,
    val icon: ImageVector? = null,
    val progress: Float? = null
)

private tailrec fun Context.findActivityOrNull(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivityOrNull()
    else -> null
}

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
    onOpenSuiteSwitcher: (() -> Unit)? = null,
    reduceMotion: Boolean = false
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var videos by remember { mutableStateOf<List<LocalVideoItem>>(emptyList()) }
    var searchQuery by remember { mutableStateOf("") }
    var folderMode by remember { mutableStateOf(false) }
    var selectedFolder by remember { mutableStateOf<String?>(null) }
    var activeVideo by remember { mutableStateOf<LocalVideoItem?>(null) }
    var videoAccessLevel by remember { mutableStateOf(PermissionManager.videoAccessLevel(context)) }
    val hasVideoPermission = videoAccessLevel != MediaAccessLevel.DENIED
    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    androidx.compose.runtime.DisposableEffect(lifecycleOwner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                videoAccessLevel = PermissionManager.videoAccessLevel(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val videoPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) {
        PermissionManager.markRequested(context, PermissionManager.videoPermissions())
        videoAccessLevel = PermissionManager.videoAccessLevel(context)
        if (videoAccessLevel != MediaAccessLevel.DENIED) {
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
        containerColor = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onBackground,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showStreamDialog = true },
                shape = RoundedCornerShape(18.dp),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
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
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (videoAccessLevel == MediaAccessLevel.PARTIAL) "${videos.size} selected videos • Partial access" else "${videos.size} local videos • VLC Engine",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                IconButton(onClick = {
                    if (hasVideoPermission) {
                        scope.launch { videos = scanDeviceVideos(context) }
                    } else {
                        videoPermissionLauncher.launch(PermissionManager.videoPermissions())
                    }
                }) {
                    Icon(Icons.Default.Refresh, contentDescription = "Rescan videos")
                }
            }

            if (!hasVideoPermission) {
                EmptyState(
                    icon = Icons.Default.VideoLibrary,
                    title = "Video access required",
                    message = PermissionManager.videoRationale(),
                    primaryLabel = "Allow video access",
                    onPrimaryClick = { videoPermissionLauncher.launch(PermissionManager.videoPermissions()) },
                    secondaryLabel = "Open settings",
                    onSecondaryClick = { PermissionManager.openAppSettings(context) },
                    modifier = Modifier.weight(1f)
                )
            } else {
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
                        contentPadding = PaddingValues(bottom = 84.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(folders, key = { it.first }) { (name, count) ->
                            RabbitPressCard(
                                onClick = {
                                    selectedFolder = name
                                    folderMode = false
                                },
                                reduceMotion = reduceMotion,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.Folder, null, tint = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(name, fontWeight = FontWeight.SemiBold)
                                        Text("$count videos", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                } else if (filtered.isEmpty()) {
                    EmptyState(
                        icon = Icons.Default.VideoLibrary,
                        title = "No videos found",
                        message = "Tap the link button below to stream a network URL, or rescan local storage.",
                        primaryLabel = "Rescan videos",
                        onPrimaryClick = { scope.launch { videos = scanDeviceVideos(context) } },
                        modifier = Modifier.weight(1f)
                    )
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
                                reduceMotion = reduceMotion,
                                onClick = { activeVideo = item }
                            )
                        }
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
    reduceMotion: Boolean,
    onClick: () -> Unit
) {
    RabbitPressCard(
        onClick = onClick,
        reduceMotion = reduceMotion,
        modifier = Modifier.fillMaxWidth()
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
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "${item.folder} • ${item.resolution} • ${formatVideoDuration(item.durationMs)}",
                        style = MaterialTheme.typography.bodySmall.merge(TabularNumbers),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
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
    val context = LocalContext.current
    val activity = remember(context) { context.findActivityOrNull() }
    val audioManager = remember(context) { context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager }

    var controlsVisible by remember { mutableStateOf(true) }
    var screenLocked by remember { mutableStateOf(false) }
    var isPlaying by remember { mutableStateOf(true) }
    var position by remember { mutableFloatStateOf(initialProgress) }
    var currentTimeMs by remember { mutableLongStateOf(0L) }
    var totalDurationMs by remember { mutableLongStateOf(video.durationMs) }
    var speed by remember { mutableFloatStateOf(1.0f) }
    var aspectIndex by remember { mutableIntStateOf(0) }
    var hudOverlay by remember { mutableStateOf<VideoHudOverlay?>(null) }
    val speeds = remember { listOf(0.5f, 1.0f, 1.25f, 1.5f, 2.0f) }

    fun seekByDeltaMs(deltaMs: Long) {
        val len = vlcEngine.mediaPlayer.length.takeIf { it > 0L } ?: totalDurationMs
        if (len > 0L) {
            val target = (vlcEngine.mediaPlayer.time + deltaMs).coerceIn(0L, len)
            val frac = target.toFloat() / len.toFloat()
            vlcEngine.seekPercent(frac)
            position = frac
            currentTimeMs = target
            hudOverlay = VideoHudOverlay(
                label = if (deltaMs > 0) "+10s" else "-10s",
                icon = if (deltaMs > 0) Icons.Default.Forward10 else Icons.Default.Replay10
            )
        }
    }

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

    LaunchedEffect(controlsVisible, isPlaying, screenLocked) {
        if (controlsVisible && isPlaying && !screenLocked) {
            delay(3600L)
            controlsVisible = false
        }
    }

    LaunchedEffect(hudOverlay) {
        if (hudOverlay != null) {
            delay(1300L)
            hudOverlay = null
        }
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(450L)
            val p = vlcEngine.mediaPlayer.position
            if (p in 0f..1f) {
                position = p
                onSaveProgress(p)
            }
            val len = vlcEngine.mediaPlayer.length
            if (len > 0L) totalDurationMs = len
            val t = vlcEngine.mediaPlayer.time
            if (t >= 0L) currentTimeMs = t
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
                    onDoubleTap = { offset ->
                        if (!screenLocked) {
                            val w = size.width.toFloat().coerceAtLeast(1f)
                            when {
                                offset.x < w * 0.33f -> seekByDeltaMs(-10_000L)
                                offset.x > w * 0.67f -> seekByDeltaMs(10_000L)
                                else -> {
                                    isPlaying = vlcEngine.togglePlayPause()
                                    hudOverlay = VideoHudOverlay(
                                        label = if (isPlaying) "Playing" else "Paused",
                                        icon = if (isPlaying) Icons.Default.PlayArrow else Icons.Default.Pause
                                    )
                                }
                            }
                        }
                    }
                )
            }
            .pointerInput(screenLocked) {
                var dragSideLeft = true
                detectVerticalDragGestures(
                    onDragStart = { startOffset ->
                        dragSideLeft = startOffset.x < size.width / 2f
                    },
                    onVerticalDrag = { change, dragAmount ->
                        if (screenLocked) return@detectVerticalDragGestures
                        change.consume()
                        val delta = -dragAmount / (size.height.toFloat().coerceAtLeast(400f))
                        if (dragSideLeft) {
                            val win = activity?.window ?: return@detectVerticalDragGestures
                            val lp = win.attributes
                            val cur = if (lp.screenBrightness < 0f) 0.5f else lp.screenBrightness
                            val next = (cur + delta * 1.4f).coerceIn(0.05f, 1.0f)
                            lp.screenBrightness = next
                            win.attributes = lp
                            hudOverlay = VideoHudOverlay(
                                label = "Brightness ${(next * 100).toInt()}%",
                                icon = Icons.Default.BrightnessHigh,
                                progress = next
                            )
                        } else {
                            val am = audioManager ?: return@detectVerticalDragGestures
                            val maxVol = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC).coerceAtLeast(1)
                            val curVol = am.getStreamVolume(AudioManager.STREAM_MUSIC)
                            val nextFloat = ((curVol.toFloat() / maxVol) + delta * 1.4f).coerceIn(0f, 1f)
                            val nextVol = (nextFloat * maxVol).toInt().coerceIn(0, maxVol)
                            if (nextVol != curVol) {
                                am.setStreamVolume(AudioManager.STREAM_MUSIC, nextVol, 0)
                            }
                            hudOverlay = VideoHudOverlay(
                                label = "Volume ${(nextFloat * 100).toInt()}%",
                                icon = Icons.AutoMirrored.Filled.VolumeUp,
                                progress = nextFloat
                            )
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
            visible = hudOverlay != null,
            enter = fadeIn(tween(140)) + scaleIn(tween(140), initialScale = 0.92f),
            exit = fadeOut(tween(160)) + scaleOut(tween(160), targetScale = 0.92f),
            modifier = Modifier.align(Alignment.Center)
        ) {
            hudOverlay?.let { hud ->
                Surface(
                    color = Color.Black.copy(alpha = 0.78f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            hud.icon?.let {
                                Icon(it, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                            }
                            Text(
                                text = hud.label,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                                style = MaterialTheme.typography.bodyMedium.merge(TabularNumbers)
                            )
                        }
                        hud.progress?.let { frac ->
                            LinearProgressIndicator(
                                progress = { frac.coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .width(120.dp)
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(999.dp)),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = Color.White.copy(alpha = 0.25f)
                            )
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = controlsVisible,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(180)),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.Black.copy(alpha = 0.65f),
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.72f)
                            )
                        )
                    )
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
                    IconButton(onClick = {
                        screenLocked = !screenLocked
                        hudOverlay = VideoHudOverlay(
                            label = if (screenLocked) "Controls locked" else "Controls unlocked",
                            icon = if (screenLocked) Icons.Default.Lock else Icons.Default.LockOpen
                        )
                    }) {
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
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = formatVideoDuration(currentTimeMs),
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall.merge(TabularNumbers)
                            )
                            Text(
                                text = formatVideoDuration(totalDurationMs),
                                color = Color.White.copy(alpha = 0.8f),
                                style = MaterialTheme.typography.labelSmall.merge(TabularNumbers)
                            )
                        }
                        Slider(
                            value = position.coerceIn(0f, 1f),
                            onValueChange = {
                                position = it
                                vlcEngine.seekPercent(it)
                            },
                            colors = SliderDefaults.colors(
                                thumbColor = MaterialTheme.colorScheme.primary,
                                activeTrackColor = MaterialTheme.colorScheme.primary,
                                inactiveTrackColor = Color.White.copy(alpha = 0.3f)
                            )
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(onClick = {
                                val nextIdx = (speeds.indexOfFirst { it == speed } + 1) % speeds.size
                                speed = speeds[nextIdx]
                                vlcEngine.setRate(speed)
                                hudOverlay = VideoHudOverlay("Speed ${speed}x", Icons.Default.Speed)
                            }) {
                                Text("${speed}x", color = Color.White, fontWeight = FontWeight.SemiBold)
                            }
                            IconButton(onClick = { seekByDeltaMs(-10_000L) }) {
                                Icon(Icons.Default.Replay10, "Rewind 10s", tint = Color.White, modifier = Modifier.size(28.dp))
                            }
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(52.dp)
                            ) {
                                IconButton(onClick = { isPlaying = vlcEngine.togglePlayPause() }) {
                                    Icon(
                                        imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                        contentDescription = "Play or pause",
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(30.dp)
                                    )
                                }
                            }
                            IconButton(onClick = { seekByDeltaMs(10_000L) }) {
                                Icon(Icons.Default.Forward10, "Forward 10s", tint = Color.White, modifier = Modifier.size(28.dp))
                            }
                            IconButton(onClick = {
                                aspectIndex = (aspectIndex + 1) % 4
                                val label = vlcEngine.setAspectMode(aspectIndex)
                                hudOverlay = VideoHudOverlay("Aspect: $label", Icons.Default.AspectRatio)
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
    if (ms <= 0L) return "0:00"
    val totalSec = ms / 1000L
    val hours = totalSec / 3600L
    val mins = (totalSec % 3600L) / 60L
    val secs = totalSec % 60L
    return if (hours > 0L) {
        String.format(Locale.US, "%d:%02d:%02d", hours, mins, secs)
    } else {
        String.format(Locale.US, "%d:%02d", mins, secs)
    }
}
