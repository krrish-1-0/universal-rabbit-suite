package com.universalbrowser.app.util

import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.webkit.URLUtil
import android.widget.Toast
import com.universalbrowser.app.data.DownloadRecord
import org.mozilla.geckoview.WebResponse
import java.util.Locale

object DownloadHelper {
    private val VIDEO_EXTS = setOf("mp4", "m4v", "webm", "mkv", "mov")
    private val AUDIO_EXTS = setOf("mp3", "m4a", "opus", "ogg", "wav", "flac", "aac")

    fun enqueueDownload(context: Context, response: WebResponse): DownloadRecord? {
        val headers = response.headers
        val contentDisposition = findHeaderIgnoreCase(headers, "content-disposition")
        val mimeType = findHeaderIgnoreCase(headers, "content-type")
            ?.substringBefore(";")
            ?.trim()
            ?: "*/*"
        return enqueueDirectUrl(context, response.uri, contentDisposition, mimeType)
    }

    fun enqueueDirectUrl(
        context: Context,
        url: String,
        contentDisposition: String? = null,
        mimeType: String = "*/*",
        customFileName: String? = null
    ): DownloadRecord? {
        val trimmed = url.trim()
        if (!trimmed.startsWith("http://", ignoreCase = true) &&
            !trimmed.startsWith("https://", ignoreCase = true)
        ) {
            Toast.makeText(context, "Enter a valid http:// or https:// direct file URL", Toast.LENGTH_SHORT).show()
            return null
        }

        return try {
            val rawName = customFileName?.takeIf { it.isNotBlank() }
                ?: URLUtil.guessFileName(trimmed, contentDisposition, mimeType)
            val fileName = rawName.replace(Regex("[\\\\/:*?\"<>|]"), "_").trim()
                .ifBlank { "download_${System.currentTimeMillis()}.mp4" }

            val ext = fileName.substringAfterLast('.', "").lowercase(Locale.ROOT)
            val kind = when {
                mimeType.startsWith("video/") -> RabbitMediaKind.VIDEO
                mimeType.startsWith("audio/") -> RabbitMediaKind.AUDIO
                ext in VIDEO_EXTS -> RabbitMediaKind.VIDEO
                ext in AUDIO_EXTS -> RabbitMediaKind.AUDIO
                else -> RabbitMediaKind.FILE
            }
            val relativeDir = "${RabbitStorage.ROOT_FOLDER}/${kind.folder}"
            val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager

            fun buildRequest(usePublicDir: Boolean): DownloadManager.Request =
                DownloadManager.Request(Uri.parse(trimmed)).apply {
                    addRequestHeader(
                        "User-Agent",
                        "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36"
                    )
                    if (mimeType.isNotBlank() && mimeType != "*/*") {
                        setMimeType(mimeType)
                    }
                    setTitle(fileName)
                    setDescription("Downloading with Universal Rabbit")
                    setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    if (usePublicDir) {
                        try {
                            setDestinationInExternalPublicDir(
                                Environment.DIRECTORY_DOWNLOADS,
                                "$relativeDir/$fileName"
                            )
                        } catch (_: Exception) {
                            setDestinationInExternalFilesDir(context, Environment.DIRECTORY_DOWNLOADS, fileName)
                        }
                    } else {
                        setDestinationInExternalFilesDir(context, Environment.DIRECTORY_DOWNLOADS, fileName)
                    }
                    setAllowedOverMetered(true)
                    setAllowedOverRoaming(true)
                }

            val downloadId = try {
                dm.enqueue(buildRequest(usePublicDir = true))
            } catch (_: Exception) {
                dm.enqueue(buildRequest(usePublicDir = false))
            }

            Toast.makeText(context, "Downloading $fileName...", Toast.LENGTH_SHORT).show()
            DownloadRecord(downloadId, fileName, trimmed, mimeType)
        } catch (e: Exception) {
            Toast.makeText(context, "Download failed: ${e.localizedMessage ?: "Unknown error"}", Toast.LENGTH_LONG).show()
            null
        }
    }

    fun openSystemDownloads(context: Context) {
        val intent = Intent(DownloadManager.ACTION_VIEW_DOWNLOADS).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        runCatching { context.startActivity(intent) }.onFailure {
            Toast.makeText(context, "No Downloads viewer app found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun findHeaderIgnoreCase(headers: Map<String, String>, key: String): String? =
        headers.entries.firstOrNull { it.key.equals(key, ignoreCase = true) }?.value
}
