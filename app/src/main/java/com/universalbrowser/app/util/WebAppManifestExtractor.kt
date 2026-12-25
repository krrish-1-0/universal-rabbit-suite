package com.universalbrowser.app.util

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.Locale

data class ExtractedWebAppMetadata(
    val name: String,
    val url: String,
    val iconUrl: String,
    val themeColorHex: String
)

object WebAppManifestExtractor {
    private const val CHROME_MOBILE_UA =
        "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Mobile Safari/537.36"
    private const val MAX_HTML_BYTES = 160_000
    private const val MAX_MANIFEST_BYTES = 64_000
    private const val MAX_REDIRECTS = 5

    private val palette = listOf(
        "#38BDF8",
        "#818CF8",
        "#FB6A3D",
        "#34D399",
        "#FB7185",
        "#A78BFA",
        "#FBBF24"
    )

    private data class FetchResult(
        val finalUrl: String,
        val body: String
    )

    fun normalizeUrl(rawUrl: String): String {
        val trimmed = rawUrl.trim()
        if (trimmed.isEmpty()) return ""
        if (trimmed.startsWith("http://", ignoreCase = true) ||
            trimmed.startsWith("https://", ignoreCase = true)
        ) {
            return trimmed
        }
        val hasWhitespace = trimmed.any { it.isWhitespace() }
        if (!hasWhitespace && (trimmed.contains('.') || trimmed.startsWith("localhost", ignoreCase = true))) {
            return "https://$trimmed"
        }
        return trimmed
    }

    fun fallbackIconUrl(host: String): String {
        val clean = host.trim()
        if (clean.isBlank()) return ""
        val encoded = runCatching { URLEncoder.encode(clean, "UTF-8") }.getOrDefault(clean)
        return "https://www.google.com/s2/favicons?domain=$encoded&sz=128"
    }

    suspend fun extract(
        targetUrl: String,
        fallbackTitle: String = ""
    ): ExtractedWebAppMetadata = withContext(Dispatchers.IO) {
        val normalized = normalizeUrl(targetUrl)
        val parsed = runCatching { URL(normalized) }.getOrNull()
            ?: return@withContext ExtractedWebAppMetadata(
                name = fallbackTitle.trim().ifBlank { targetUrl }.take(48),
                url = normalized.ifBlank { targetUrl },
                iconUrl = "",
                themeColorHex = "#38BDF8"
            )

        var host = parsed.host.removePrefix("www.")
        val cleanFallback = fallbackTitle.trim()
        val hasExplicitFallback = cleanFallback.isNotBlank() &&
            !cleanFallback.startsWith("http://", ignoreCase = true) &&
            !cleanFallback.startsWith("https://", ignoreCase = true) &&
            !cleanFallback.equals(host, ignoreCase = true)

        var name = cleanFallback
        var themeColor = ""
        var bestIconUrl = ""
        var bestIconScore = -1

        fun considerIcon(
            rawHref: String,
            baseUrl: URL,
            sizes: String,
            sourceBonus: Int,
            type: String
        ) {
            if (rawHref.isBlank() || rawHref.startsWith("data:", ignoreCase = true)) return
            val resolved = runCatching { URL(baseUrl, rawHref).toString() }.getOrNull() ?: return
            if (!resolved.startsWith("http://", ignoreCase = true) &&
                !resolved.startsWith("https://", ignoreCase = true)
            ) {
                return
            }
            val score = scoreIcon(resolved, parseIconSize(sizes), sourceBonus, type)
            if (score > bestIconScore) {
                bestIconScore = score
                bestIconUrl = resolved
            }
        }

        runCatching {
            val fetch = fetchWithRedirects(
                urlStr = parsed.toString(),
                accept = "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8",
                timeoutMs = 5000,
                maxBytes = MAX_HTML_BYTES
            ) ?: return@runCatching

            var baseUrl = parsed
            runCatching {
                baseUrl = URL(fetch.finalUrl)
                host = baseUrl.host.removePrefix("www.")
            }

            val body = fetch.body
            val baseTag = Regex("<base\\b[^>]*>", RegexOption.IGNORE_CASE).find(body)?.value
            if (baseTag != null) {
                val href = attr(baseTag, "href")
                if (href.isNotBlank()) {
                    runCatching { baseUrl = URL(baseUrl, href) }
                }
            }

            var appName = ""
            var ogSiteName = ""
            for (match in Regex("<meta\\b[^>]*>", RegexOption.IGNORE_CASE).findAll(body)) {
                val tag = match.value
                val metaName = attr(tag, "name").lowercase(Locale.ROOT)
                val prop = attr(tag, "property").lowercase(Locale.ROOT)
                val content = decodeHtmlEntities(attr(tag, "content"))
                    .replace(Regex("\\s+"), " ")
                    .trim()
                if (content.isBlank()) continue
                when {
                    metaName == "theme-color" && themeColor.isBlank() -> {
                        normalizeHexColor(content)?.let { themeColor = it }
                    }
                    metaName == "application-name" && appName.isBlank() -> {
                        appName = content
                    }
                    prop == "og:site_name" && ogSiteName.isBlank() -> {
                        ogSiteName = content
                    }
                }
            }

            if (!hasExplicitFallback) {
                when {
                    appName.isNotBlank() -> name = appName
                    ogSiteName.isNotBlank() -> name = ogSiteName
                    name.isBlank() -> {
                        val titleMatch = Regex(
                            "<title[^>]*>([\\s\\S]{1,200}?)</title>",
                            RegexOption.IGNORE_CASE
                        ).find(body)
                        if (titleMatch != null) {
                            name = decodeHtmlEntities(titleMatch.groupValues[1])
                                .replace(Regex("\\s+"), " ")
                                .trim()
                        }
                    }
                }
            }

            var manifestHref = ""
            for (match in Regex("<link\\b[^>]*>", RegexOption.IGNORE_CASE).findAll(body)) {
                val tag = match.value
                val rel = attr(tag, "rel").lowercase(Locale.ROOT)
                val href = attr(tag, "href")
                if (rel.isBlank() || href.isBlank()) continue
                val relTokens = rel.split(Regex("\\s+"))
                when {
                    relTokens.contains("manifest") && manifestHref.isBlank() -> {
                        manifestHref = href
                    }
                    rel.contains("apple-touch-icon") -> {
                        considerIcon(href, baseUrl, attr(tag, "sizes"), 120, attr(tag, "type"))
                    }
                    relTokens.contains("icon") -> {
                        considerIcon(href, baseUrl, attr(tag, "sizes"), 60, attr(tag, "type"))
                    }
                }
            }

            if (manifestHref.isNotBlank()) {
                runCatching {
                    val manifestUrl = URL(baseUrl, manifestHref).toString()
                    val mFetch = fetchWithRedirects(
                        urlStr = manifestUrl,
                        accept = "application/manifest+json,application/json,*/*;q=0.8",
                        timeoutMs = 4000,
                        maxBytes = MAX_MANIFEST_BYTES
                    ) ?: return@runCatching

                    val json = JSONObject(mFetch.body.trimStart('\uFEFF').trim())
                    val mName = json.optString("short_name").ifBlank { json.optString("name") }.trim()
                    if (mName.isNotBlank() && !hasExplicitFallback) {
                        name = mName
                    }
                    val mTheme = normalizeHexColor(json.optString("theme_color"))
                        ?: normalizeHexColor(json.optString("background_color"))
                    if (mTheme != null) {
                        themeColor = mTheme
                    }

                    val icons = json.optJSONArray("icons")
                    if (icons != null && icons.length() > 0) {
                        val mBase = runCatching { URL(mFetch.finalUrl) }.getOrElse { URL(manifestUrl) }
                        for (i in 0 until icons.length()) {
                            val obj = icons.optJSONObject(i) ?: continue
                            val src = obj.optString("src")
                            if (src.isBlank()) continue
                            val purpose = obj.optString("purpose").lowercase(Locale.ROOT)
                            val bonus = if (purpose.contains("monochrome")) 80 else 180
                            considerIcon(src, mBase, obj.optString("sizes"), bonus, obj.optString("type"))
                        }
                    }
                }
            }
        }

        if (name.isBlank()) {
            val base = host.substringBefore('.')
            val capitalized = if (base.isNotEmpty()) {
                base.first().toString().uppercase(Locale.ROOT) + base.substring(1)
            } else {
                base
            }
            name = capitalized.ifBlank { "App" }
        }

        if (themeColor.isBlank()) {
            themeColor = palette[(host.hashCode() and Int.MAX_VALUE) % palette.size]
        }

        val iconUrl = bestIconUrl.ifBlank { fallbackIconUrl(host) }
        ExtractedWebAppMetadata(
            name = name.take(48),
            url = parsed.toString(),
            iconUrl = iconUrl,
            themeColorHex = themeColor
        )
    }

    private fun parseIconSize(sizes: String): Int {
        val raw = sizes.trim().lowercase(Locale.ROOT)
        if (raw.isBlank()) return 0
        if (raw == "any") return 512
        var best = 0
        for (part in raw.split(Regex("\\s+"))) {
            val w = part.substringBefore('x').toIntOrNull() ?: 0
            if (w > best) best = w
        }
        return best
    }

    private fun scoreIcon(url: String, size: Int, sourceBonus: Int, type: String): Int {
        val sizeScore = when {
            size in 128..512 -> (size / 4) + 200
            size > 512 -> 180
            size >= 64 -> size + 120
            size > 0 -> size
            else -> 0
        }
        val lower = "$url $type".lowercase(Locale.ROOT)
        val typeScore = when {
            lower.contains(".png") || lower.contains("image/png") -> 40
            lower.contains(".webp") || lower.contains("image/webp") -> 35
            lower.contains(".svg") || lower.contains("image/svg") -> 30
            lower.contains(".ico") || lower.contains("x-icon") -> -20
            else -> 0
        }
        return sourceBonus + sizeScore + typeScore
    }

    private fun normalizeHexColor(value: String): String? {
        val raw = value.trim()
        if (raw.isEmpty()) return null
        return when {
            Regex("^#[0-9a-fA-F]{6}$").matches(raw) -> raw
            Regex("^#[0-9a-fA-F]{3}$").matches(raw) ->
                "#${raw[1]}${raw[1]}${raw[2]}${raw[2]}${raw[3]}${raw[3]}"
            Regex("^#[0-9a-fA-F]{8}$").matches(raw) -> raw.take(7)
            else -> null
        }
    }

    private fun decodeHtmlEntities(input: String): String {
        if (!input.contains('&')) return input
        return input
            .replace("&amp;", "&", ignoreCase = true)
            .replace("&lt;", "<", ignoreCase = true)
            .replace("&gt;", ">", ignoreCase = true)
            .replace("&quot;", "\"", ignoreCase = true)
            .replace("&#39;", "'", ignoreCase = true)
            .replace("&apos;", "'", ignoreCase = true)
            .replace("&nbsp;", " ", ignoreCase = true)
            .replace("&mdash;", "—", ignoreCase = true)
            .replace("&ndash;", "–", ignoreCase = true)
    }

    private fun attr(tag: String, name: String): String {
        val regex = Regex(
            "(?:^|\\s)$name\\s*=\\s*(?:\"([^\"]*)\"|'([^']*)'|([^\\s>]+))",
            RegexOption.IGNORE_CASE
        )
        val m = regex.find(tag) ?: return ""
        return m.groupValues.drop(1).firstOrNull { it.isNotEmpty() }.orEmpty().trim()
    }

    private fun fetchWithRedirects(
        urlStr: String,
        accept: String,
        timeoutMs: Int,
        maxBytes: Int
    ): FetchResult? {
        var currentUrl = urlStr
        for (hop in 0..MAX_REDIRECTS) {
            val conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = timeoutMs
                readTimeout = timeoutMs
                instanceFollowRedirects = false
                setRequestProperty("User-Agent", CHROME_MOBILE_UA)
                setRequestProperty("Accept", accept)
            }
            try {
                val code = conn.responseCode
                if (code in 300..399) {
                    val location = conn.getHeaderField("Location")?.trim()
                    if (location.isNullOrBlank()) return null
                    currentUrl = URL(URL(currentUrl), location).toString()
                    continue
                }
                if (code !in 200..299) return null
                val body = conn.inputStream.use { input ->
                    val baos = ByteArrayOutputStream()
                    val buf = ByteArray(8192)
                    var total = 0
                    while (total < maxBytes) {
                        val n = input.read(buf, 0, minOf(buf.size, maxBytes - total))
                        if (n <= 0) break
                        baos.write(buf, 0, n)
                        total += n
                    }
                    baos.toString(Charsets.UTF_8.name())
                }
                return FetchResult(currentUrl, body)
            } finally {
                conn.disconnect()
            }
        }
        return null
    }
}
