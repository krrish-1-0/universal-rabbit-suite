package com.universalbrowser.app.util

import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale

data class ExtractedYouTubeStreams(
    val title: String,
    val videoUrl: String?,
    val audioUrl: String?
)

object YouTubeStreamExtractor {
    fun isYouTubeVideoUrl(url: String?): Boolean {
        if (url.isNullOrBlank()) return false
        val lower = url.lowercase(Locale.ROOT)
        return (lower.contains("youtube.com/watch") && lower.contains("v=")) ||
            lower.contains("youtu.be/") ||
            lower.contains("youtube.com/shorts/")
    }

    fun extractVideoId(url: String): String? = runCatching {
        val uri = Uri.parse(url)
        val host = uri.host
        when {
            host != null && host.contains("youtu.be", ignoreCase = true) ->
                uri.lastPathSegment?.takeIf { it.isNotBlank() }
            uri.path?.contains("/shorts/", ignoreCase = true) == true ->
                uri.pathSegments.getOrNull(uri.pathSegments.indexOf("shorts") + 1)
            else -> uri.getQueryParameter("v")
        }
    }.getOrNull()

    suspend fun extractStreams(pageUrl: String): ExtractedYouTubeStreams? =
        withContext(Dispatchers.IO) {
            val videoId = extractVideoId(pageUrl) ?: return@withContext null
            runCatching {
                val url = URL("https://www.youtube.com/youtubei/v1/player?prettyPrint=false")
                val body = JSONObject()
                    .put("videoId", videoId)
                    .put(
                        "context",
                        JSONObject().put(
                            "client",
                            JSONObject()
                                .put("clientName", "ANDROID")
                                .put("clientVersion", "19.09.37")
                                .put("androidSdkVersion", 30)
                                .put("hl", "en")
                                .put("gl", "US")
                        )
                    )
                val conn = (url.openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = 6000
                    readTimeout = 6000
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json")
                    setRequestProperty("User-Agent", "com.google.android.youtube/19.09.37 (Linux; U; Android 11) gzip")
                }
                conn.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
                val text = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                val root = JSONObject(text)
                val title = root.optJSONObject("videoDetails")?.optString("title")
                    ?.takeIf { it.isNotBlank() }
                    ?: "YouTube_$videoId"
                val streamingData = root.optJSONObject("streamingData") ?: return@runCatching null

                var videoUrl: String? = null
                val formats = streamingData.optJSONArray("formats")
                if (formats != null) {
                    for (i in 0 until formats.length()) {
                        val candidate = formats.optJSONObject(i)?.optString("url")
                        if (!candidate.isNullOrBlank()) videoUrl = candidate
                    }
                }

                var audioUrl: String? = null
                val adaptive = streamingData.optJSONArray("adaptiveFormats")
                if (adaptive != null) {
                    for (i in 0 until adaptive.length()) {
                        val item = adaptive.optJSONObject(i) ?: continue
                        val mime = item.optString("mimeType")
                        val candidate = item.optString("url")
                        if (mime.startsWith("audio/") && candidate.isNotBlank()) {
                            audioUrl = candidate
                        }
                    }
                }

                if (videoUrl == null && audioUrl == null) null
                else ExtractedYouTubeStreams(title, videoUrl, audioUrl)
            }.getOrNull()
        }
}
