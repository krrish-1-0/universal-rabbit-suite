package com.universalbrowser.app.util

import android.content.ContentValues
import android.content.Context
import android.media.MediaScannerConnection
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import java.io.File
import java.io.FileInputStream
import java.util.Locale

enum class RabbitMediaKind(val folder: String) {
    VIDEO("Videos"),
    AUDIO("Audio"),
    FILE("Files")
}

object RabbitStorage {
    const val ROOT_FOLDER = "RabbitBrowser"

    fun workingDir(
        context: Context,
        kind: RabbitMediaKind,
        playlistName: String? = null
    ): File {
        val base = context.getExternalFilesDir(null) ?: context.filesDir
        val dir = if (!playlistName.isNullOrBlank()) {
            File(base, "$ROOT_FOLDER/Playlists/${sanitize(playlistName)}")
        } else {
            File(base, "$ROOT_FOLDER/${kind.folder}")
        }
        if (!dir.exists()) {
            dir.mkdirs()
        }
        return dir
    }

    fun publicRelativeDir(kind: RabbitMediaKind, playlistName: String? = null): String {
        val tail = if (playlistName.isNullOrBlank()) {
            kind.folder
        } else {
            "Playlists/${sanitize(playlistName)}"
        }
        return "${Environment.DIRECTORY_DOWNLOADS}/$ROOT_FOLDER/$tail"
    }

    fun publish(
        context: Context,
        source: File,
        kind: RabbitMediaKind,
        playlistName: String? = null
    ): String {
        if (!source.exists()) return source.absolutePath
        val mime = guessMime(source.name)
        return runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                publishViaMediaStore(context, source, kind, playlistName, mime)
            } else {
                publishLegacy(context, source, kind, playlistName, mime)
            }
        }.getOrElse { source.absolutePath }
    }

    private fun publishViaMediaStore(
        context: Context,
        source: File,
        kind: RabbitMediaKind,
        playlistName: String?,
        mime: String
    ): String {
        val resolver = context.contentResolver
        val relative = "${publicRelativeDir(kind, playlistName)}/"
        val displayName = uniqueDisplayName(context, relative, source.name)
        val values = ContentValues().apply {
            put(MediaStore.Downloads.DISPLAY_NAME, displayName)
            put(MediaStore.Downloads.MIME_TYPE, mime)
            put(MediaStore.Downloads.RELATIVE_PATH, relative)
            put(MediaStore.Downloads.IS_PENDING, 1)
        }
        val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
            ?: return source.absolutePath

        resolver.openOutputStream(uri)?.use { out ->
            FileInputStream(source).use { input ->
                input.copyTo(out)
            }
        }
        values.clear()
        values.put(MediaStore.Downloads.IS_PENDING, 0)
        resolver.update(uri, values, null, null)

        val folder = if (playlistName.isNullOrBlank()) {
            kind.folder
        } else {
            "Playlists/${sanitize(playlistName)}"
        }
        return "Downloads/$ROOT_FOLDER/$folder/$displayName"
    }

    @Suppress("DEPRECATION")
    private fun publishLegacy(
        context: Context,
        source: File,
        kind: RabbitMediaKind,
        playlistName: String?,
        mime: String
    ): String {
        val publicRoot = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val folder = if (playlistName.isNullOrBlank()) {
            kind.folder
        } else {
            "Playlists/${sanitize(playlistName)}"
        }
        val dir = File(publicRoot, "$ROOT_FOLDER/$folder")
        if (!dir.exists()) dir.mkdirs()

        var target = File(dir, source.name)
        var counter = 1
        while (target.exists()) {
            val base = source.name.substringBeforeLast('.')
            val ext = source.name.substringAfterLast('.', "")
            val suffix = if (ext.isNotBlank()) ".$ext" else ""
            target = File(dir, "$base ($counter)$suffix")
            counter++
        }
        runCatching { source.copyTo(target, overwrite = false) }
        MediaScannerConnection.scanFile(context, arrayOf(target.absolutePath), arrayOf(mime), null)
        return target.absolutePath
    }

    private fun uniqueDisplayName(context: Context, relative: String, name: String): String {
        val projection = arrayOf(MediaStore.Downloads.DISPLAY_NAME)
        fun exists(candidate: String): Boolean = runCatching {
            context.contentResolver.query(
                MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                projection,
                "${MediaStore.Downloads.RELATIVE_PATH}=? AND ${MediaStore.Downloads.DISPLAY_NAME}=?",
                arrayOf(relative, candidate),
                null
            )?.use { it.moveToFirst() } ?: false
        }.getOrDefault(false)

        if (!exists(name)) return name
        val base = name.substringBeforeLast('.')
        val ext = name.substringAfterLast('.', "")
        var counter = 1
        while (true) {
            val candidate = if (ext.isBlank()) "$base ($counter)" else "$base ($counter).$ext"
            if (!exists(candidate)) return candidate
            counter++
        }
    }

    fun guessMime(fileName: String): String =
        when (fileName.substringAfterLast('.', "").lowercase(Locale.ROOT)) {
            "apk" -> "application/vnd.android.package-archive"
            "m4a" -> "audio/mp4"
            "m4v", "mp4" -> "video/mp4"
            "mkv" -> "video/x-matroska"
            "mp3" -> "audio/mpeg"
            "ogg", "opus" -> "audio/ogg"
            "pdf" -> "application/pdf"
            "wav" -> "audio/wav"
            "zip" -> "application/zip"
            "flac" -> "audio/flac"
            "webm" -> "video/webm"
            else -> "application/octet-stream"
        }

    fun sanitize(raw: String): String =
        raw.replace(Regex("[\\\\/:*?\"<>|]"), "_")
            .trim()
            .take(80)
            .ifBlank { "RabbitItem" }
}
