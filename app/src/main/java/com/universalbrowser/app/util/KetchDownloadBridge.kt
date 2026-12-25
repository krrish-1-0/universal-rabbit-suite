package com.universalbrowser.app.util

import android.content.Context
import android.media.MediaScannerConnection
import android.os.Environment
import com.ketch.DownloadConfig
import com.ketch.Ketch
import com.ketch.NotificationConfig
import com.ketch.Status
import com.universalbrowser.app.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale

data class LiveDownloadTask(
    val id: Int,
    val fileName: String,
    val url: String,
    val path: String,
    val progress: Int,
    val totalBytes: Long,
    val downloadedBytes: Long = 0L,
    val speedBytesPerSec: Float,
    val etaSeconds: Long = 0L,
    val status: Status,
    val failureReason: String = ""
) {
    val kindFolder: String
        get() = when (fileName.substringAfterLast('.', "").lowercase(Locale.ROOT)) {
            "mp4", "mkv", "webm", "m4v", "mov" -> RabbitMediaKind.VIDEO.folder
            "mp3", "m4a", "aac", "ogg", "wav", "flac", "opus" -> RabbitMediaKind.AUDIO.folder
            else -> RabbitMediaKind.FILE.folder
        }
}

class KetchDownloadBridge(context: Context) {
    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val scanned = LinkedHashSet<Int>()

    private val ketch: Ketch = Ketch.builder()
        .setNotificationConfig(
            NotificationConfig(
                enabled = true,
                smallIcon = R.drawable.ic_launcher_foreground
            )
        )
        .setDownloadConfig(
            DownloadConfig(
                connectTimeOutInMs = 15_000L,
                readTimeOutInMs = 30_000L
            )
        )
        .build(appContext)

    private val _tasks = MutableStateFlow<List<LiveDownloadTask>>(emptyList())
    val tasks: StateFlow<List<LiveDownloadTask>> = _tasks.asStateFlow()

    init {
        scope.launch {
            ketch.observeDownloads().collect { list ->
                val mapped = list.map { model ->
                    val speedBps = model.speedInBytePerMs * 1000f
                    val downloaded = (model.total.coerceAtLeast(0L) * model.progress) / 100L
                    val remaining = (model.total - downloaded).coerceAtLeast(0L)
                    val eta = if (speedBps > 1f && remaining > 0L) (remaining / speedBps).toLong() else 0L
                    LiveDownloadTask(
                        id = model.id,
                        fileName = model.fileName,
                        url = model.url,
                        path = model.path,
                        progress = model.progress,
                        totalBytes = model.total,
                        downloadedBytes = downloaded,
                        speedBytesPerSec = speedBps,
                        etaSeconds = eta,
                        status = model.status,
                        failureReason = model.failureReason
                    )
                }.sortedByDescending { it.id }

                _tasks.value = mapped

                mapped.filter { it.status == Status.SUCCESS && !scanned.contains(it.id) }
                    .forEach { task ->
                        scanned.add(task.id)
                        val file = runCatching { File(task.path, task.fileName) }.getOrNull()
                        if (file != null && file.exists()) {
                            runCatching {
                                MediaScannerConnection.scanFile(
                                    appContext,
                                    arrayOf(file.absolutePath),
                                    arrayOf(RabbitStorage.guessMime(task.fileName)),
                                    null
                                )
                            }
                        }
                    }
            }
        }
    }

    fun getPublicDownloadDir(kind: RabbitMediaKind = RabbitMediaKind.FILE): String {
        val base = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val dir = File(base, "${RabbitStorage.ROOT_FOLDER}/${kind.folder}")
        if (!dir.exists()) dir.mkdirs()
        return dir.absolutePath
    }

    fun enqueue(url: String, fileName: String, kind: RabbitMediaKind? = null): Int {
        val safeName = fileName.replace(Regex("[\\\\/:*?\"<>|]"), "_")
            .ifBlank { "download_${System.currentTimeMillis()}" }
        val resolvedKind = kind ?: when (safeName.substringAfterLast('.', "").lowercase(Locale.ROOT)) {
            "mp4", "mkv", "webm", "m4v", "mov" -> RabbitMediaKind.VIDEO
            "mp3", "m4a", "aac", "ogg", "wav", "flac", "opus" -> RabbitMediaKind.AUDIO
            else -> RabbitMediaKind.FILE
        }
        return ketch.download(
            url = url,
            path = getPublicDownloadDir(resolvedKind),
            fileName = safeName
        )
    }

    fun pause(id: Int) = ketch.pause(id)
    fun resume(id: Int) = ketch.resume(id)
    fun cancel(id: Int) = ketch.cancel(id)
    fun retry(id: Int) = ketch.retry(id)
    fun clear(id: Int) = ketch.clearDb(id)
}
