package com.universalbrowser.app.core.vpn

import android.content.Context
import android.content.Intent
import android.net.VpnService
import android.util.Base64
import com.universalbrowser.app.data.FreeProxyNode
import com.universalbrowser.app.data.ProxyConfig
import com.wireguard.android.backend.GoBackend
import com.wireguard.android.backend.Tunnel
import com.wireguard.config.Config
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedInputStream
import java.io.BufferedReader
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.StringReader
import java.net.HttpURLConnection
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Socket
import java.net.URL
import java.nio.charset.StandardCharsets
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory

data class VpnProbeResult(
    val ok: Boolean,
    val ip: String = "",
    val country: String = "",
    val latencyMs: Long = 0L,
    val error: String? = null
)

data class WireGuardStatus(
    val isUp: Boolean = false,
    val rxBytes: Long = 0L,
    val txBytes: Long = 0L,
    val verifiedIp: String = "",
    val verifiedCountry: String = "",
    val latencyMs: Long = 0L,
    val lastError: String? = null
)

class RabbitVpnManager(private val context: Context) {

    @Volatile
    private var goBackend: GoBackend? = null
    private val _status = MutableStateFlow(WireGuardStatus())
    val status: StateFlow<WireGuardStatus> = _status.asStateFlow()

    private fun getOrCreateBackend(): GoBackend {
        goBackend?.let { return it }
        return synchronized(this) {
            goBackend ?: GoBackend(context.applicationContext).also { goBackend = it }
        }
    }

    private val tunnel = object : Tunnel {
        override fun getName(): String = "RabbitWireGuard"
        override fun onStateChange(newState: Tunnel.State) {
            val isUp = newState == Tunnel.State.UP
            _status.update { it.copy(isUp = isUp) }
        }
    }

    fun prepareVpnIntent(): Intent? = VpnService.prepare(context)

    suspend fun connectWireGuard(confText: String): Result<VpnProbeResult> =
        withContext(Dispatchers.IO) {
            val result = runCatching {
                val backend = getOrCreateBackend()
                val config = Config.parse(BufferedReader(StringReader(confText)))
                backend.setState(tunnel, Tunnel.State.UP, config)

                val probe = probeDirectConnection(timeoutMs = 5000)
                if (!probe.ok) {
                    runCatching { backend.setState(tunnel, Tunnel.State.DOWN, null) }
                    val err = probe.error ?: "Tunnel handshake failed to reach verification endpoint"
                    _status.update { WireGuardStatus(isUp = false, lastError = err) }
                    throw IllegalStateException(err)
                }

                val stats = runCatching { backend.getStatistics(tunnel) }.getOrNull()
                _status.update {
                    WireGuardStatus(
                        isUp = true,
                        rxBytes = stats?.totalRx() ?: 0L,
                        txBytes = stats?.totalTx() ?: 0L,
                        verifiedIp = probe.ip,
                        verifiedCountry = probe.country,
                        latencyMs = probe.latencyMs,
                        lastError = null
                    )
                }
                probe
            }

            result.exceptionOrNull()?.let { th ->
                _status.update {
                    it.copy(
                        isUp = false,
                        lastError = th.message ?: "WireGuard error"
                    )
                }
            }
            result
        }

    suspend fun disconnectWireGuard() = withContext(Dispatchers.IO) {
        runCatching { goBackend?.setState(tunnel, Tunnel.State.DOWN, null) }
        _status.update { WireGuardStatus(isUp = false) }
    }

    suspend fun refreshStats() = withContext(Dispatchers.IO) {
        val backend = goBackend ?: return@withContext
        val isUp = runCatching { backend.getState(tunnel) == Tunnel.State.UP }.getOrDefault(false)
        val stats = if (isUp) runCatching { backend.getStatistics(tunnel) }.getOrNull() else null
        _status.update {
            it.copy(
                isUp = isUp,
                rxBytes = stats?.totalRx() ?: 0L,
                txBytes = stats?.totalTx() ?: 0L
            )
        }
    }

    suspend fun probeConnection(
        proxyHost: String? = null,
        proxyPort: Int = 0,
        proxyType: String = "http",
        username: String = "",
        password: String = "",
        timeoutMs: Int = 4500
    ): VpnProbeResult = withContext(Dispatchers.IO) {
        if (!proxyHost.isNullOrBlank() && proxyPort in 1..65535) {
            probeProxyDirect(
                proxyHost = proxyHost.trim(),
                proxyPort = proxyPort,
                proxyType = proxyType,
                username = username,
                password = password,
                timeoutMs = timeoutMs
            )
        } else {
            probeDirectConnection(timeoutMs)
        }
    }

    suspend fun probeFirstWorkingProxy(
        nodes: List<FreeProxyNode>,
        timeoutMs: Int = 4500
    ): Pair<FreeProxyNode, VpnProbeResult>? = withContext(Dispatchers.IO) {
        for (node in nodes) {
            if (!isActive) return@withContext null
            val probe = probeProxyDirect(
                proxyHost = node.host,
                proxyPort = node.port,
                proxyType = node.type,
                timeoutMs = timeoutMs
            )
            if (probe.ok) return@withContext node to probe
        }
        null
    }

    private fun probeDirectConnection(timeoutMs: Int): VpnProbeResult {
        val cf = fetchDirectUrl("https://1.1.1.1/cdn-cgi/trace", isTrace = true, timeoutMs = timeoutMs)
        if (cf.ok) return cf
        val ipify = fetchDirectUrl(
            "https://api.ipify.org?format=json",
            isTrace = false,
            timeoutMs = timeoutMs.coerceAtMost(3500)
        )
        return if (ipify.ok) ipify else cf
    }

    private fun fetchDirectUrl(urlStr: String, isTrace: Boolean, timeoutMs: Int): VpnProbeResult {
        val start = System.currentTimeMillis()
        var conn: HttpURLConnection? = null
        return try {
            conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
                connectTimeout = timeoutMs
                readTimeout = timeoutMs
                requestMethod = "GET"
                useCaches = false
                setRequestProperty("User-Agent", "UniversalRabbitBrowser/4.0")
            }
            val code = conn.responseCode
            if (code !in 200..299) {
                return VpnProbeResult(false, error = "HTTP $code from verification endpoint")
            }
            val body = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            val elapsed = (System.currentTimeMillis() - start).coerceAtLeast(1L)
            parseEndpointBody(body, isTrace, elapsed)
        } catch (e: Exception) {
            VpnProbeResult(false, error = e.message ?: "Verification timed out")
        } finally {
            conn?.disconnect()
        }
    }

    companion object {
        private data class ProbeTarget(
            val host: String,
            val port: Int,
            val path: String,
            val isTrace: Boolean
        )

        private val PROBE_TARGETS = listOf(
            ProbeTarget("1.1.1.1", 443, "/cdn-cgi/trace", true),
            ProbeTarget("api.ipify.org", 443, "/?format=json", false)
        )

        fun probeProxyDirect(
            proxyHost: String,
            proxyPort: Int,
            proxyType: String = "http",
            username: String = "",
            password: String = "",
            timeoutMs: Int = 4500
        ): VpnProbeResult {
            val host = proxyHost.trim()
            if (host.isEmpty() || proxyPort !in 1..65535) {
                return VpnProbeResult(false, error = "Invalid proxy host or port")
            }
            val normalizedType = ProxyConfig.normalizeType(proxyType)
            var lastError = "Proxy verification failed"
            PROBE_TARGETS.forEachIndexed { idx, target ->
                val attemptTimeout = if (idx == 0) timeoutMs else timeoutMs.coerceAtMost(3500)
                val res = probeSingleTarget(
                    proxyHost = host,
                    proxyPort = proxyPort,
                    proxyType = normalizedType,
                    username = username,
                    password = password,
                    target = target,
                    timeoutMs = attemptTimeout
                )
                if (res.ok) return res
                lastError = res.error ?: lastError
                if (
                    lastError.contains("timed out", ignoreCase = true) ||
                    lastError.contains("refused", ignoreCase = true) ||
                    lastError.contains("auth", ignoreCase = true) ||
                    lastError.contains("rejected", ignoreCase = true) ||
                    lastError.contains("Not a SOCKS5", ignoreCase = true)
                ) {
                    return VpnProbeResult(false, error = lastError)
                }
            }
            return VpnProbeResult(false, error = lastError)
        }

        private fun probeSingleTarget(
            proxyHost: String,
            proxyPort: Int,
            proxyType: String,
            username: String,
            password: String,
            target: ProbeTarget,
            timeoutMs: Int
        ): VpnProbeResult {
            val start = System.currentTimeMillis()
            var sock: Socket? = null
            var tls: SSLSocket? = null
            return try {
                sock = if (proxyType == "https") {
                    val base = Socket()
                    base.connect(InetSocketAddress(proxyHost, proxyPort), timeoutMs)
                    base.soTimeout = timeoutMs
                    val wrapped = (SSLSocketFactory.getDefault() as SSLSocketFactory)
                        .createSocket(base, proxyHost, proxyPort, true) as SSLSocket
                    wrapped.soTimeout = timeoutMs
                    wrapped.startHandshake()
                    wrapped
                } else {
                    Socket().apply {
                        connect(InetSocketAddress(proxyHost, proxyPort), timeoutMs)
                        soTimeout = timeoutMs
                    }
                }

                if (proxyType == "socks5") {
                    performSocks5Handshake(sock, target.host, target.port, username, password)
                } else {
                    performHttpConnectHandshake(sock, target.host, target.port, username, password)
                }

                val remaining = (timeoutMs - (System.currentTimeMillis() - start)).coerceAtLeast(1000L).toInt()
                tls = (SSLSocketFactory.getDefault() as SSLSocketFactory)
                    .createSocket(sock, target.host, target.port, true) as SSLSocket
                tls.soTimeout = remaining
                tls.startHandshake()

                if (!HttpsURLConnection.getDefaultHostnameVerifier().verify(target.host, tls.session)) {
                    return VpnProbeResult(false, error = "TLS hostname verification failed for ${target.host}")
                }

                val req = buildString {
                    append("GET ${target.path} HTTP/1.1\r\n")
                    append("Host: ${target.host}\r\n")
                    append("User-Agent: UniversalRabbitBrowser/4.0\r\n")
                    append("Accept: */*\r\n")
                    append("Connection: close\r\n\r\n")
                }
                tls.outputStream.write(req.toByteArray(StandardCharsets.US_ASCII))
                tls.outputStream.flush()

                val rawResp = readLimitedText(tls.inputStream, 16384)
                val elapsed = (System.currentTimeMillis() - start).coerceAtLeast(1L)
                val sepIdx = rawResp.indexOf("\r\n\r\n")
                if (sepIdx == -1) {
                    return VpnProbeResult(false, error = "Incomplete HTTP response over tunnel")
                }
                val statusLine = rawResp.substring(0, sepIdx).lineSequence().firstOrNull() ?: ""
                if (!Regex("^HTTP/\\d\\.\\d\\s+2\\d\\d").containsMatchIn(statusLine)) {
                    return VpnProbeResult(false, error = "Endpoint returned ${statusLine.trim()}")
                }
                val body = rawResp.substring(sepIdx + 4)
                parseEndpointBody(body, target.isTrace, elapsed)
            } catch (e: Exception) {
                VpnProbeResult(false, error = e.message ?: "Proxy tunnel verification failed")
            } finally {
                runCatching { tls?.close() }
                runCatching { sock?.close() }
            }
        }

        private fun performHttpConnectHandshake(
            sock: Socket,
            targetHost: String,
            targetPort: Int,
            username: String,
            password: String
        ) {
            val out = sock.outputStream
            val req = buildString {
                append("CONNECT $targetHost:$targetPort HTTP/1.1\r\n")
                append("Host: $targetHost:$targetPort\r\n")
                append("Proxy-Connection: Keep-Alive\r\n")
                if (username.isNotEmpty()) {
                    val creds = "$username:$password".toByteArray(StandardCharsets.UTF_8)
                    append("Proxy-Authorization: Basic ${Base64.encodeToString(creds, Base64.NO_WRAP)}\r\n")
                }
                append("\r\n")
            }
            out.write(req.toByteArray(StandardCharsets.US_ASCII))
            out.flush()

            val input = sock.inputStream
            val headerBytes = ByteArrayOutputStream()
            var state = 0
            while (headerBytes.size() < 8192) {
                val b = input.read()
                if (b == -1) throw IllegalStateException("Proxy closed connection during CONNECT")
                headerBytes.write(b)
                state = when {
                    state == 0 && b == '\r'.code -> 1
                    state == 1 && b == '\n'.code -> 2
                    state == 2 && b == '\r'.code -> 3
                    state == 3 && b == '\n'.code -> 4
                    b == '\r'.code -> 1
                    else -> 0
                }
                if (state == 4) break
            }
            if (state != 4) throw IllegalStateException("Invalid HTTP CONNECT header from proxy")
            val headerStr = headerBytes.toString(StandardCharsets.US_ASCII.name())
            val statusLine = headerStr.lineSequence().firstOrNull() ?: ""
            if (!Regex("^HTTP/\\d\\.\\d\\s+2\\d\\d").containsMatchIn(statusLine)) {
                throw IllegalStateException("Proxy rejected CONNECT (${statusLine.trim()})")
            }
        }

        private fun performSocks5Handshake(
            sock: Socket,
            targetHost: String,
            targetPort: Int,
            username: String,
            password: String
        ) {
            val out = sock.outputStream
            val input = sock.inputStream
            if (username.isNotEmpty()) {
                out.write(byteArrayOf(0x05, 0x02, 0x00, 0x02))
            } else {
                out.write(byteArrayOf(0x05, 0x01, 0x00))
            }
            out.flush()

            val greeting = readExactBytes(input, 2)
            if (greeting[0].toInt() != 5) throw IllegalStateException("Not a SOCKS5 server")
            when (greeting[1].toInt() and 0xFF) {
                0 -> Unit
                2 -> {
                    if (username.isEmpty()) throw IllegalStateException("SOCKS5 requires authentication")
                    val uBytes = username.toByteArray(StandardCharsets.UTF_8)
                    val pBytes = password.toByteArray(StandardCharsets.UTF_8)
                    val authPacket = ByteArray(uBytes.size + 3 + pBytes.size)
                    authPacket[0] = 0x01
                    authPacket[1] = uBytes.size.toByte()
                    System.arraycopy(uBytes, 0, authPacket, 2, uBytes.size)
                    authPacket[uBytes.size + 2] = pBytes.size.toByte()
                    System.arraycopy(pBytes, 0, authPacket, uBytes.size + 3, pBytes.size)
                    out.write(authPacket)
                    out.flush()
                    if (readExactBytes(input, 2)[1].toInt() != 0) {
                        throw IllegalStateException("SOCKS5 authentication failed")
                    }
                }
                else -> throw IllegalStateException("SOCKS5 auth method rejected")
            }

            val parts = targetHost.split('.')
            val isIpv4 = parts.size == 4 && parts.all { it.toIntOrNull() in 0..255 }
            val request = if (isIpv4) {
                val addr = InetAddress.getByName(targetHost).address
                byteArrayOf(
                    0x05, 0x01, 0x00, 0x01,
                    addr[0], addr[1], addr[2], addr[3],
                    ((targetPort shr 8) and 0xFF).toByte(),
                    (targetPort and 0xFF).toByte()
                )
            } else {
                val hostBytes = targetHost.toByteArray(StandardCharsets.US_ASCII)
                ByteArray(hostBytes.size + 7).also { packet ->
                    packet[0] = 0x05
                    packet[1] = 0x01
                    packet[2] = 0x00
                    packet[3] = 0x03
                    packet[4] = hostBytes.size.toByte()
                    System.arraycopy(hostBytes, 0, packet, 5, hostBytes.size)
                    packet[hostBytes.size + 5] = ((targetPort shr 8) and 0xFF).toByte()
                    packet[hostBytes.size + 6] = (targetPort and 0xFF).toByte()
                }
            }
            out.write(request)
            out.flush()

            val reply = readExactBytes(input, 4)
            if (reply[0].toInt() != 5 || reply[1].toInt() != 0) {
                throw IllegalStateException("SOCKS5 CONNECT failed (code ${reply[1].toInt() and 0xFF})")
            }
            when (reply[3].toInt() and 0xFF) {
                1 -> readExactBytes(input, 6)
                3 -> {
                    val domainLen = readExactBytes(input, 1)[0].toInt() and 0xFF
                    readExactBytes(input, domainLen + 2)
                }
                4 -> readExactBytes(input, 18)
                else -> throw IllegalStateException("SOCKS5 unsupported ATYP in reply")
            }
        }

        private fun readExactBytes(input: InputStream, count: Int): ByteArray {
            val buf = ByteArray(count)
            var offset = 0
            while (offset < count) {
                val read = input.read(buf, offset, count - offset)
                if (read == -1) throw IllegalStateException("Unexpected EOF during proxy handshake")
                offset += read
            }
            return buf
        }

        private fun readLimitedText(input: InputStream, maxBytes: Int): String {
            val bis = BufferedInputStream(input)
            val baos = ByteArrayOutputStream()
            val buf = ByteArray(2048)
            var total = 0
            while (total < maxBytes) {
                val n = bis.read(buf, 0, minOf(buf.size, maxBytes - total))
                if (n <= 0) break
                baos.write(buf, 0, n)
                total += n
            }
            return baos.toString(StandardCharsets.UTF_8.name())
        }

        private fun parseEndpointBody(body: String, isTrace: Boolean, latencyMs: Long): VpnProbeResult {
            if (!isTrace) {
                val startIdx = body.indexOf('{')
                val endIdx = body.lastIndexOf('}')
                if (startIdx >= 0 && endIdx > startIdx) {
                    val json = runCatching { JSONObject(body.substring(startIdx, endIdx + 1)) }.getOrNull()
                    val ip = json?.optString("ip", "")?.trim().orEmpty()
                    if (ip.isNotEmpty()) {
                        return VpnProbeResult(true, ip = ip, country = "", latencyMs = latencyMs)
                    }
                }
                return VpnProbeResult(false, error = "Invalid JSON from api.ipify.org")
            }
            var ip = ""
            var country = ""
            for (line in body.lineSequence()) {
                when {
                    line.startsWith("ip=") -> ip = line.removePrefix("ip=").trim()
                    line.startsWith("loc=") -> country = line.removePrefix("loc=").trim()
                }
            }
            return if (ip.isBlank()) {
                VpnProbeResult(false, error = "Empty IP from 1.1.1.1/cdn-cgi/trace")
            } else {
                VpnProbeResult(true, ip = ip, country = country, latencyMs = latencyMs)
            }
        }
    }
}
