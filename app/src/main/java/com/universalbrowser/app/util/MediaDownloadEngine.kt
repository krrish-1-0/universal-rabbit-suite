package com.universalbrowser.app.util

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.universalbrowser.app.R
import com.universalbrowser.app.UniversalBrowserApp
import com.yausername.youtubedl_android.YoutubeDL
import com.yausername.youtubedl_android.YoutubeDLRequest
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.UUID

enum class MediaDownloadStatus {
    QUEUED,
    RUNNING,
    PAUSED,
    COMPLETED,
    FAILED,
    CANCELLED
}

data class MediaDownloadTask(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val url: String,
    val kind: RabbitMediaKind,
    val playlistName: String? = null,
    val progress: Int = 0,
    val speedText: String = "",
    val etaText: String = "",
    val status: MediaDownloadStatus = MediaDownloadStatus.QUEUED,
    val savedPath: String = "",
    val thumbnailUrl: String = "",
    val error: String? = null
)

data class PlaylistImportEntry(
    val title: String,
    val url: String,
    val durationSeconds: Long = 0L,
    val thumbnailUrl: String = ""
)

data class PlaylistImportResult(
    val title: String,
    val entries: List<PlaylistImportEntry>
)

class MediaDownloadEngine(private val context: Context) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val _tasks = MutableStateFlow<List<MediaDownloadTask>>(emptyList())
    val tasks: StateFlow<List<MediaDownloadTask>> = _tasks.asStateFlow()
    private val runningIds: MutableSet<String> = ConcurrentHashMap.newKeySet()

    fun start(
        url: String,
        title: String,
        kind: RabbitMediaKind,
        playlistName: String? = null,
        startAtSeconds: Long = 0L,
        thumbnailUrl: String = ""
    ): String {
        val task = MediaDownloadTask(
            title = title.ifBlank { url },
            url = url,
            kind = kind,
            playlistName = playlistName,
            status = MediaDownloadStatus.QUEUED,
            thumbnailUrl = thumbnailUrl
        )
        _tasks.value = listOf(task) + _tasks.value
        runTask(task, startAtSeconds)
        return task.id
    }

    fun startPlaylist(
        title: String,
        entries: List<PlaylistImportEntry>,
        kind: RabbitMediaKind
    ) {
        val cleanName = RabbitStorage.sanitize(title)
        scope.launch {
            for (entry in entries) {
                val task = MediaDownloadTask(
                    title = entry.title.ifBlank { entry.url },
                    url = entry.url,
                    kind = kind,
                    playlistName = cleanName,
                    status = MediaDownloadStatus.QUEUED,
                    thumbnailUrl = entry.thumbnailUrl
                )
                _tasks.value = listOf(task) + _tasks.value
                downloadBlocking(task, startAtSeconds = 0L)
            }
        }
    }

    fun pause(id: String) {
        runCatching { YoutubeDL.getInstance().destroyProcessById(id) }
        update(id) { it.copy(speedText = "", etaText = "", status = MediaDownloadStatus.PAUSED) }
    }

    fun resume(id: String) {
        val task = _tasks.value.firstOrNull { it.id == id } ?: return
        if (task.status == MediaDownloadStatus.RUNNING) return
        runTask(task.copy(status = MediaDownloadStatus.RUNNING), startAtSeconds = 0L, continuePartial = true)
    }

    fun cancel(id: String) {
        runCatching { YoutubeDL.getInstance().destroyProcessById(id) }
        update(id) { it.copy(speedText = "", etaText = "", status = MediaDownloadStatus.CANCELLED) }
    }

    fun retry(id: String) {
        val task = _tasks.value.firstOrNull { it.id == id } ?: return
        runTask(
            task.copy(progress = 0, speedText = "", etaText = "", status = MediaDownloadStatus.RUNNING, error = null),
            startAtSeconds = 0L,
            continuePartial = true
        )
    }

    fun remove(id: String) {
        runCatching { YoutubeDL.getInstance().destroyProcessById(id) }
        _tasks.value = _tasks.value.filterNot { it.id == id }
    }

    fun ytDlpVersion(): String {
        (context.applicationContext as? UniversalBrowserApp)?.awaitMediaToolsReady()
        return runCatching { YoutubeDL.getInstance().version(context) }.getOrNull() ?: "unavailable"
    }

    fun importPlaylist(url: String): PlaylistImportResult? = runCatching {
        val trimmed = url.trim()
        if (!trimmed.startsWith("http://", ignoreCase = true) && !trimmed.startsWith("https://", ignoreCase = true)) {
            return@runCatching null
        }
        (context.applicationContext as? UniversalBrowserApp)?.awaitMediaToolsReady()
        val request = YoutubeDLRequest(trimmed).apply {
            addOption("--flat-playlist")
            addOption("--dump-single-json")
            addOption("--no-warnings")
            addOption("--skip-download")
        }
        val out = YoutubeDL.getInstance().execute(request, "import_${UUID.randomUUID()}").out
        val root = JSONObject(out)
        val entriesJson = root.optJSONArray("entries") ?: JSONArray()
        val entries = buildList {
            for (i in 0 until entriesJson.length()) {
                val obj = entriesJson.optJSONObject(i) ?: continue
                val id = obj.optString("id")
                val entryTitle = obj.optString("title").ifBlank { id }
                val entryUrl = obj.optString("url").ifBlank {
                    if (id.isNotBlank()) "https://www.youtube.com/watch?v=$id" else ""
                }
                if (entryUrl.isBlank()) continue
                var thumb = obj.optString("thumbnail")
                if (thumb.isBlank()) {
                    val thumbs = obj.optJSONArray("thumbnails")
                    if (thumbs != null && thumbs.length() > 0) {
                        thumb = thumbs.optJSONObject(thumbs.length() - 1)?.optString("url").orEmpty()
                    }
                }
                add(
                    PlaylistImportEntry(
                        title = entryTitle,
                        url = entryUrl,
                        durationSeconds = obj.optLong("duration", 0L),
                        thumbnailUrl = thumb
                    )
                )
            }
        }
        if (entries.isEmpty()) null
        else PlaylistImportResult(
            title = root.optString("title").ifBlank { "Imported Playlist" },
            entries = entries
        )
    }.getOrNull()

    private fun runTask(
        task: MediaDownloadTask,
        startAtSeconds: Long,
        continuePartial: Boolean = false
    ) {
        scope.launch {
            downloadBlocking(task, startAtSeconds, continuePartial)
        }
    }

    private fun downloadBlocking(
        task: MediaDownloadTask,
        startAtSeconds: Long,
        continuePartial: Boolean = false
    ) {
        if (!runningIds.add(task.id)) return
        val cleanUrl = task.url.trim()
        if (!cleanUrl.startsWith("http://", ignoreCase = true) && !cleanUrl.startsWith("https://", ignoreCase = true)) {
            runningIds.remove(task.id)
            update(task.id) {
                it.copy(
                    speedText = "",
                    etaText = "",
                    status = MediaDownloadStatus.FAILED,
                    error = "Only http/https media URLs are supported"
                )
            }
            return
        }
        (context.applicationContext as? UniversalBrowserApp)?.awaitMediaToolsReady()
        update(task.id) {
            it.copy(
                speedText = "",
                etaText = if (it.status == MediaDownloadStatus.PAUSED) it.etaText else "",
                status = MediaDownloadStatus.RUNNING,
                error = null
            )
        }
        val workDir = RabbitStorage.workingDir(context, task.kind, task.playlistName)
        val baseTitle = RabbitStorage.sanitize(task.title).take(70)
            .ifBlank { "rabbit_${System.currentTimeMillis()}" }
        val existingNames = workDir.listFiles()?.map { it.name }?.toSet().orEmpty()

        try {
            val request = YoutubeDLRequest(cleanUrl).apply {
                if (task.kind == RabbitMediaKind.AUDIO) {
                    addOption("-x")
                    addOption("--audio-format", "mp3")
                    addOption("--audio-quality", "0")
                } else {
                    addOption("-f", "bestvideo[ext=mp4]+bestaudio[ext=m4a]/bestvideo+bestaudio/best[ext=mp4]/best")
                    addOption("--merge-output-format", "mp4")
                }
                addOption("-o", File(workDir, "$baseTitle.%(ext)s").absolutePath)
                addOption("--no-playlist")
                addOption("--no-warnings")
                addOption("--restrict-filenames")
                if (continuePartial) {
                    addOption("--continue")
                }
                if (startAtSeconds > 0L) {
                    addOption("--download-sections", "*$startAtSeconds-")
                }
            }

            YoutubeDL.getInstance().execute(request, task.id) { progress, etaSeconds, line ->
                val speed = SPEED_RE.find(line)?.groupValues?.getOrNull(1)?.trim().orEmpty()
                update(task.id) {
                    it.copy(
                        progress = progress.toInt().coerceIn(0, 100),
                        speedText = speed,
                        etaText = formatEta(etaSeconds),
                        status = MediaDownloadStatus.RUNNING
                    )
                }
            }

            val outputFile = workDir.listFiles()
                ?.filter { it.isFile && it.name !in existingNames && it.length() > 0L }
                ?.maxByOrNull { it.lastModified() }
                ?: workDir.listFiles()
                    ?.filter { it.isFile && it.name.startsWith(baseTitle.take(40)) }
                    ?.maxByOrNull { it.lastModified() }

            if (outputFile == null) {
                update(task.id) {
                    it.copy(
                        speedText = "",
                        etaText = "",
                        status = MediaDownloadStatus.FAILED,
                        error = "yt-dlp finished but no output file was produced"
                    )
                }
                return
            }

            val published = RabbitStorage.publish(context, outputFile, task.kind, task.playlistName)
            update(task.id) {
                it.copy(
                    progress = 100,
                    speedText = "",
                    etaText = "",
                    status = MediaDownloadStatus.COMPLETED,
                    savedPath = published
                )
            }
            notifyDone(task.title, task.kind)
        } catch (e: Exception) {
            val status = _tasks.value.firstOrNull { it.id == task.id }?.status
            if (status == MediaDownloadStatus.CANCELLED) return
            update(task.id) {
                it.copy(
                    speedText = "",
                    etaText = "",
                    status = MediaDownloadStatus.FAILED,
                    error = e.message ?: "Download failed"
                )
            }
        } finally {
            runningIds.remove(task.id)
        }
    }

    private fun update(id: String, transform: (MediaDownloadTask) -> MediaDownloadTask) {
        _tasks.value = _tasks.value.map { if (it.id == id) transform(it) else it }
    }

    private fun notifyDone(title: String, kind: RabbitMediaKind) {
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                return
            }
            val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            nm.createNotificationChannel(
                NotificationChannel(
                    "rabbit_media_downloads",
                    "Rabbit media downloads",
                    NotificationManager.IMPORTANCE_DEFAULT
                )
            )
            val notification = NotificationCompat.Builder(context, "rabbit_media_downloads")
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle(
                    if (kind == RabbitMediaKind.AUDIO) "Audio download complete" else "Video download complete"
                )
                .setContentText(title)
                .setAutoCancel(true)
                .build()
            nm.notify(title.hashCode(), notification)
        }
    }

    private fun formatEta(seconds: Long): String {
        if (seconds <= 0L) return ""
        val m = seconds / 60L
        val s = seconds % 60L
        return if (m > 0L) "${m}m ${s}s" else "${s}s"
    }

    companion object {
        private val SPEED_RE = Regex("at\\s+([0-9.]+\\s*[KMG]i?B/s)", RegexOption.IGNORE_CASE)
    }
}
