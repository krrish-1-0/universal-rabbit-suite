package com.universalbrowser.app.util

import android.net.Uri
import android.util.Patterns
import com.universalbrowser.app.data.SearchEngine

object UrlUtils {
    const val HOME_URL = "universal://home"
    const val DEFAULT_HOME_URL = "universal://home"

    fun isHomeUrl(url: String?): Boolean {
        return url.isNullOrBlank() ||
            url.equals(HOME_URL, ignoreCase = true) ||
            url.equals("about:blank", ignoreCase = true)
    }

    fun isBlockedScheme(rawInput: String): Boolean {
        val lower = rawInput.trim().lowercase()
        return lower.startsWith("javascript:") ||
            lower.startsWith("file:") ||
            lower.startsWith("data:") ||
            lower.startsWith("content:")
    }

    fun toNavigableUrl(rawInput: String, searchEngine: SearchEngine = SearchEngine.GOOGLE): String {
        val trimmed = rawInput.trim()
        if (trimmed.isEmpty() || trimmed.equals(HOME_URL, ignoreCase = true)) {
            return HOME_URL
        }
        if (isBlockedScheme(trimmed)) {
            return String.format(searchEngine.searchUrlTemplate, Uri.encode(trimmed))
        }
        if (trimmed.startsWith("http://", ignoreCase = true) ||
            trimmed.startsWith("https://", ignoreCase = true) ||
            trimmed.startsWith("about:", ignoreCase = true)
        ) {
            return trimmed
        }
        val hasSpace = trimmed.any { it.isWhitespace() }
        if (!hasSpace) {
            if (trimmed.startsWith("localhost", ignoreCase = true) ||
                trimmed.startsWith("127.0.0.1")
            ) {
                return "http://$trimmed"
            }
            if (Patterns.WEB_URL.matcher(trimmed).matches()) {
                return "https://$trimmed"
            }
        }
        return String.format(searchEngine.searchUrlTemplate, Uri.encode(trimmed))
    }

    fun displayHost(url: String): String {
        if (isHomeUrl(url)) return "New Tab"
        return runCatching {
            val host = Uri.parse(url).host
            if (!host.isNullOrBlank()) host.removePrefix("www.") else url
        }.getOrDefault(url)
    }
}
