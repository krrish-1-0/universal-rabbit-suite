package com.universalbrowser.app.data

import com.universalbrowser.app.core.vpn.RabbitVpnManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale
import java.util.concurrent.atomic.AtomicInteger

data class FreeProxyNode(
    val type: String,
    val host: String,
    val port: Int,
    val pingMs: Long,
    val source: String,
    val exitIp: String = "",
    val country: String = ""
)

object FreeProxyFetcher {
    private const val PROBE_CONCURRENCY = 16
    private const val MAX_CANDIDATES_TO_PROBE = 64
    private const val TARGET_VERIFIED_NODES = 8
    private const val SOURCE_FETCH_TIMEOUT_MS = 4500
    private const val PROXY_PROBE_TIMEOUT_MS = 4000

    private data class ProxySource(
        val defaultType: String,
        val name: String,
        val format: String,
        val url: String
    )

    private data class Candidate(
        val type: String,
        val source: String,
        val host: String,
        val port: Int,
        val hintCountry: String = ""
    )

    private val SOURCES = listOf(
        ProxySource("socks5", "Monosans", "text", "https://raw.githubusercontent.com/monosans/proxy-list/main/proxies/socks5.txt"),
        ProxySource("http", "Monosans", "text", "https://raw.githubusercontent.com/monosans/proxy-list/main/proxies/http.txt"),
        ProxySource("socks5", "ProxyScrape", "text", "https://api.proxyscrape.com/v4/free-proxy-list/get?request=display_proxies&protocol=socks5&timeout=5000&country=all&anonymity=all&proxy_format=ipport&format=text"),
        ProxySource("http", "ProxyScrape", "text", "https://api.proxyscrape.com/v4/free-proxy-list/get?request=display_proxies&protocol=http&timeout=5000&country=all&ssl=yes&anonymity=all&proxy_format=ipport&format=text"),
        ProxySource("mixed", "GeoNode", "geonode", "https://proxylist.geonode.com/api/proxy-list?limit=50&page=1&sort_by=lastChecked&sort_type=desc&protocols=socks5%2Chttp"),
        ProxySource("socks5", "Proxifly", "text", "https://cdn.jsdelivr.net/gh/proxifly/free-proxy-list@main/proxies/protocols/socks5/data.txt"),
        ProxySource("http", "Proxifly", "text", "https://cdn.jsdelivr.net/gh/proxifly/free-proxy-list@main/proxies/protocols/http/data.txt"),
        ProxySource("socks5", "TheSpeedX", "text", "https://raw.githubusercontent.com/TheSpeedX/PROXY-List/master/socks5.txt"),
        ProxySource("http", "TheSpeedX", "text", "https://raw.githubusercontent.com/TheSpeedX/PROXY-List/master/http.txt")
    )

    suspend fun fetchAndTestFastest(maxCandidatesPerSource: Int = 18): List<FreeProxyNode> =
        withContext(Dispatchers.IO) {
            val perSourceLimit = maxCandidatesPerSource.coerceIn(6, 40)
            val buckets = coroutineScope {
                SOURCES.map { src -> async { fetchSourceCandidates(src, perSourceLimit) } }.awaitAll()
            }
            val uniqueCandidates = interleaveAndDedupe(buckets).take(MAX_CANDIDATES_TO_PROBE)
            if (uniqueCandidates.isEmpty()) return@withContext emptyList()

            val semaphore = Semaphore(PROBE_CONCURRENCY)
            val verifiedCount = AtomicInteger(0)

            val verified = coroutineScope {
                uniqueCandidates.map { c ->
                    async {
                        if (verifiedCount.get() >= TARGET_VERIFIED_NODES) return@async null
                        semaphore.withPermit {
                            if (verifiedCount.get() >= TARGET_VERIFIED_NODES) return@withPermit null
                            val probe = RabbitVpnManager.probeProxyDirect(
                                proxyHost = c.host,
                                proxyPort = c.port,
                                proxyType = c.type,
                                timeoutMs = PROXY_PROBE_TIMEOUT_MS
                            )
                            if (probe.ok) {
                                verifiedCount.incrementAndGet()
                                FreeProxyNode(
                                    type = c.type,
                                    host = c.host,
                                    port = c.port,
                                    pingMs = probe.latencyMs,
                                    source = c.source,
                                    exitIp = probe.ip,
                                    country = probe.country.ifBlank { c.hintCountry }
                                )
                            } else {
                                null
                            }
                        }
                    }
                }.awaitAll().filterNotNull()
            }
            verified.sortedBy { it.pingMs }.take(TARGET_VERIFIED_NODES)
        }

    private fun fetchSourceCandidates(src: ProxySource, limit: Int): List<Candidate> {
        return runCatching {
            val conn = (URL(src.url).openConnection() as HttpURLConnection).apply {
                connectTimeout = SOURCE_FETCH_TIMEOUT_MS
                readTimeout = SOURCE_FETCH_TIMEOUT_MS
                requestMethod = "GET"
                useCaches = false
                setRequestProperty("User-Agent", "UniversalRabbitBrowser/4.0")
            }
            try {
                if (conn.responseCode !in 200..299) return emptyList()
                val text = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                if (src.format == "geonode") {
                    parseGeoNodeJson(text, src.name, limit)
                } else {
                    parseTextList(text, src.defaultType, src.name, limit)
                }
            } finally {
                conn.disconnect()
            }
        }.getOrDefault(emptyList())
    }

    private fun parseGeoNodeJson(body: String, sourceName: String, limit: Int): List<Candidate> {
        val out = mutableListOf<Candidate>()
        val root = runCatching { JSONObject(body) }.getOrNull() ?: return out
        val data = root.optJSONArray("data") ?: return out
        for (i in 0 until data.length()) {
            val row = data.optJSONObject(i) ?: continue
            val host = row.optString("ip", "").trim()
            val port = row.optInt("port", -1)
            val protos = row.optJSONArray("protocols") ?: continue
            var proto = ""
            for (p in 0 until protos.length()) {
                val v = protos.optString(p, "").lowercase(Locale.ROOT)
                if (v == "socks5") {
                    proto = "socks5"
                    break
                }
                if (v == "http") proto = "http"
            }
            if (proto.isNotEmpty() && host.isNotEmpty() && port in 1..65535 && !isDisallowedHost(host)) {
                out.add(Candidate(proto, sourceName, host, port, row.optString("country", "").uppercase(Locale.ROOT)))
                if (out.size >= limit) break
            }
        }
        return out
    }

    private fun parseTextList(body: String, defaultType: String, sourceName: String, limit: Int): List<Candidate> {
        val out = mutableListOf<Candidate>()
        for (rawLine in body.lineSequence()) {
            val line = rawLine.trim()
            if (line.isEmpty() || line.startsWith("#")) continue
            var proto = defaultType
            var rest = line
            when {
                rest.startsWith("socks5h://", ignoreCase = true) -> { rest = rest.substring(10); proto = "socks5" }
                rest.startsWith("socks5://", ignoreCase = true) -> { rest = rest.substring(9); proto = "socks5" }
                rest.startsWith("socks4://", ignoreCase = true) -> continue
                rest.startsWith("https://", ignoreCase = true) -> { rest = rest.substring(8); proto = "http" }
                rest.startsWith("http://", ignoreCase = true) -> { rest = rest.substring(7); proto = "http" }
            }
            if (rest.contains("@")) continue
            val hostPort = rest.substringBefore("/").trim()
            val colonIdx = hostPort.lastIndexOf(':')
            if (colonIdx <= 0) continue
            val host = hostPort.substring(0, colonIdx).trim()
            val port = hostPort.substring(colonIdx + 1).trim().toIntOrNull() ?: continue
            if (host.isNotEmpty() && port in 1..65535 && !isDisallowedHost(host)) {
                out.add(Candidate(proto, sourceName, host, port))
                if (out.size >= limit) break
            }
        }
        return out
    }

    private fun interleaveAndDedupe(buckets: List<List<Candidate>>): List<Candidate> {
        val out = mutableListOf<Candidate>()
        val seen = HashSet<String>()
        val maxLen = buckets.maxOfOrNull { it.size } ?: 0
        for (i in 0 until maxLen) {
            for (list in buckets) {
                if (i < list.size) {
                    val c = list[i]
                    if (seen.add("${c.type}:${c.host}:${c.port}")) {
                        out.add(c)
                    }
                }
            }
        }
        return out
    }

    private fun isDisallowedHost(host: String): Boolean {
        val h = host.lowercase(Locale.ROOT)
        if (h == "localhost" || h == "::1" || h.endsWith(".local") ||
            h.startsWith("127.") || h.startsWith("10.") || h.startsWith("0.") ||
            h.startsWith("169.254.") || h.startsWith("192.168.")
        ) {
            return true
        }
        if (h.startsWith("172.")) {
            val second = h.split('.').getOrNull(1)?.toIntOrNull() ?: return false
            return second in 16..31
        }
        return false
    }
}
