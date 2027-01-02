package com.universalbrowser.app.util

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.Settings
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.core.content.pm.PackageInfoCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.net.URL
import java.security.MessageDigest
import java.util.Locale

object AppUpdater {
    const val UPDATE_REPO = "krrish-1-0/universal-rabbit-suite"
    const val VERSION_JSON_URL =
        "https://raw.githubusercontent.com/$UPDATE_REPO/main/version.json"
    private const val RELEASE_API =
        "https://api.github.com/repos/$UPDATE_REPO/releases/latest"
    private const val MAX_REDIRECTS = 5
    private const val MAX_APK_BYTES = 350L * 1024L * 1024L
    private const val DOWNLOAD_BUFFER_BYTES = 64 * 1024
    private val TRUSTED_UPDATE_HOSTS = setOf(
        "github.com",
        "objects.githubusercontent.com",
        "release-assets.githubusercontent.com",
        "raw.githubusercontent.com"
    )

    @Volatile
    private var activeDownloadJob: Job? = null

    fun isTrustedUpdateUrl(rawUrl: String?): Boolean {
        if (rawUrl.isNullOrBlank()) return false
        return runCatching {
            val parsed = URL(rawUrl.trim())
            parsed.protocol.equals("https", ignoreCase = true) &&
                parsed.host.lowercase(Locale.US) in TRUSTED_UPDATE_HOSTS
        }.getOrDefault(false)
    }

    /**
     * Validates that a downloaded file starts with the ZIP/APK magic header (PK\x03\x04).
     */
    fun hasApkZipHeader(file: File): Boolean {
        if (!file.exists() || !file.isFile || file.length() < 4L) return false
        return runCatching {
            val header = ByteArray(4)
            val read = FileInputStream(file).use { it.read(header) }
            read == 4 &&
                header[0] == 0x50.toByte() &&
                header[1] == 0x4B.toByte() &&
                header[2] == 0x03.toByte() &&
                header[3] == 0x04.toByte()
        }.getOrDefault(false)
    }

    /**
     * Computes lowercase hex SHA-256 digest of a file.
     */
    fun sha256Hex(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val buffer = ByteArray(DOWNLOAD_BUFFER_BYTES)
        FileInputStream(file).use { input ->
            while (true) {
                val read = input.read(buffer)
                if (read == -1) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    fun sha256Hex(bytes: ByteArray): String =
        MessageDigest.getInstance("SHA-256")
            .digest(bytes)
            .joinToString("") { "%02x".format(it) }

    /**
     * Picks the best APK asset name/URL for the current device CPU ABI.
     * Never falls back to an arbitrary incompatible ABI asset.
     */
    fun selectBestAbiAsset(
        assets: List<Pair<String, String>>,
        supportedAbis: List<String> = Build.SUPPORTED_ABIS.toList()
    ): Pair<String, String>? {
        val apkAssets = assets.filter { it.first.endsWith(".apk", ignoreCase = true) }
        if (apkAssets.isEmpty()) return null
        for (abi in supportedAbis) {
            val match = apkAssets.firstOrNull { (name, _) ->
                name.contains(abi, ignoreCase = true)
            }
            if (match != null) return match
        }
        val knownAbis = listOf("arm64-v8a", "armeabi-v7a", "x86_64", "x86")
        return apkAssets.firstOrNull { (name, _) ->
            val lower = name.lowercase(Locale.US)
            val hasAbiTag = knownAbis.any { lower.contains(it) }
            !hasAbiTag && (lower.contains("-universal") || lower.contains("_universal") || lower.endsWith("universal.apk"))
        }
    }

    data class Release(
        val versionCode: Int,
        val version: String,
        val notes: String,
        val apkUrl: String?,
        val pageUrl: String,
        val assetName: String,
        val forceUpdate: Boolean = false,
        val sha256: String? = null,
        val expectedBytes: Long? = null,
        val expectedPackageName: String? = null
    )

    data class DownloadState(
        val isDownloading: Boolean = false,
        val progressPercent: Int = 0,
        val statusText: String = "",
        val errorMessage: String? = null,
        val needsInstallPermission: Boolean = false,
        val readyToInstallUri: Uri? = null,
        val cachedWithoutRedownload: Boolean = false
    )

    sealed class CheckResult {
        data class Available(val release: Release) : CheckResult()
        data object UpToDate : CheckResult()
        data class Failed(val message: String) : CheckResult()
    }

    fun currentVersionCode(context: Context): Int = runCatching {
        val info = context.packageManager.getPackageInfo(context.packageName, 0)
        PackageInfoCompat.getLongVersionCode(info).toInt()
    }.getOrDefault(0)

    fun currentVersion(context: Context): String = runCatching {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.0.0"
    }.getOrDefault("1.0.0")

    fun baseVersion(version: String): String =
        version.substringBefore("-").substringBefore("+").trim().ifBlank { "0.0.0" }

    fun compareVersions(a: String, b: String): Int {
        val left = baseVersion(a).split(".").map { it.toIntOrNull() ?: 0 }
        val right = baseVersion(b).split(".").map { it.toIntOrNull() ?: 0 }
        val maxLen = maxOf(left.size, right.size, 3)
        for (i in 0 until maxLen) {
            val l = left.getOrElse(i) { 0 }
            val r = right.getOrElse(i) { 0 }
            if (l != r) return l - r
        }
        return 0
    }

    suspend fun check(context: Context): CheckResult = withContext(Dispatchers.IO) {
        val fromJson = checkFromVersionJson(context)
        if (fromJson !is CheckResult.Failed) {
            return@withContext fromJson
        }
        val fromReleaseApi = checkFromGitHubReleases(context)
        if (fromReleaseApi !is CheckResult.Failed) {
            return@withContext fromReleaseApi
        }
        fromJson
    }

    private fun checkFromVersionJson(context: Context): CheckResult {
        var connection: HttpURLConnection? = null
        return try {
            val urlWithCacheBust = "$VERSION_JSON_URL?t=${System.currentTimeMillis()}"
            connection = (URL(urlWithCacheBust).openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000
                readTimeout = 15_000
                useCaches = false
                setRequestProperty("Cache-Control", "no-cache")
                setRequestProperty("User-Agent", "UniversalRabbitSuite/${currentVersion(context)}")
            }
            if (connection.responseCode != 200) {
                return CheckResult.Failed("version.json returned HTTP ${connection.responseCode}")
            }
            val rawBody = connection.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            val body = rawBody.trimStart('\uFEFF').trim()
            val json = JSONObject(body)

            val latestCode = json.optInt("latest_version", -1)
            val versionName = json.optString("version_name")
                .ifBlank { if (latestCode > 0) "Build $latestCode" else "" }

            // Support optional ABI-specific URL / SHA-256 / size maps
            val abiUrls = json.optJSONObject("apk_urls")
            val abiHashes = json.optJSONObject("apk_sha256")
            val abiSizes = json.optJSONObject("apk_sizes")
            var matchedAbi: String? = null
            var resolvedApkUrl: String? = null
            if (abiUrls != null) {
                for (abi in Build.SUPPORTED_ABIS) {
                    val candidate = abiUrls.optString(abi).takeIf { it.isNotBlank() }
                    if (candidate != null) {
                        matchedAbi = abi
                        resolvedApkUrl = candidate
                        break
                    }
                }
                if (resolvedApkUrl == null) {
                    val universal = abiUrls.optString("universal").takeIf { it.isNotBlank() }
                    if (universal != null) {
                        matchedAbi = "universal"
                        resolvedApkUrl = universal
                    }
                }
            }
            val apkUrl = resolvedApkUrl ?: if (abiUrls == null) {
                json.optString("apk_url").takeIf { it.isNotBlank() }
            } else {
                null
            }
            if (apkUrl == null) {
                return CheckResult.Failed("No compatible APK available for this device architecture.")
            }

            val sha256 = (matchedAbi?.let { abiHashes?.optString(it)?.takeIf(String::isNotBlank) })
                ?: json.optString("sha256").takeIf { it.isNotBlank() }
            val expectedBytes = (matchedAbi?.let { abiSizes?.optLong(it, -1L)?.takeIf { s -> s > 0L } })
                ?: json.optLong("expected_bytes", -1L).takeIf { it > 0L }
            val expectedPackageName = json.optString("package_name").takeIf { it.isNotBlank() }
            val notes = json.optString("release_notes").ifBlank { json.optString("notes") }
            val forceUpdate = json.optBoolean("force_update", false)
            val installedCode = currentVersionCode(context)

            val isNewer = when {
                latestCode > 0 -> latestCode > installedCode
                versionName.isNotBlank() -> compareVersions(versionName, currentVersion(context)) > 0
                else -> return CheckResult.Failed("version.json is missing latest_version")
            }

            if (!isNewer) {
                return CheckResult.UpToDate
            }

            val assetName = apkUrl
                .substringAfterLast("/")
                .substringBefore("?")
                .takeIf { it.endsWith(".apk", ignoreCase = true) }
                ?: "UniversalRabbitSuite-v$versionName.apk"

            CheckResult.Available(
                Release(
                    versionCode = latestCode,
                    version = versionName.ifBlank { latestCode.toString() },
                    notes = notes,
                    apkUrl = apkUrl,
                    pageUrl = "https://github.com/$UPDATE_REPO/releases/latest",
                    assetName = assetName,
                    forceUpdate = forceUpdate,
                    sha256 = sha256,
                    expectedBytes = expectedBytes,
                    expectedPackageName = expectedPackageName
                )
            )
        } catch (e: Exception) {
            CheckResult.Failed(e.message ?: "Could not check version.json")
        } finally {
            connection?.disconnect()
        }
    }

    private fun checkFromGitHubReleases(context: Context): CheckResult {
        var connection: HttpURLConnection? = null
        return try {
            connection = (URL(RELEASE_API).openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000
                readTimeout = 15_000
                setRequestProperty("User-Agent", "UniversalRabbitSuite/${currentVersion(context)}")
                setRequestProperty("Accept", "application/vnd.github+json")
            }
            if (connection.responseCode != 200) {
                return CheckResult.Failed("Update server returned ${connection.responseCode}")
            }
            val rawBody = connection.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            val json = JSONObject(rawBody.trimStart('\uFEFF').trim())
            val tag = json.optString("tag_name").ifBlank { json.optString("name") }
            val latest = tag.removePrefix("v").removePrefix("V").trim()
            if (latest.isBlank()) {
                return CheckResult.Failed("Release has no version tag")
            }
            if (compareVersions(latest, currentVersion(context)) <= 0) {
                return CheckResult.UpToDate
            }
            val assetPairs = mutableListOf<Pair<String, String>>()
            val assets = json.optJSONArray("assets")
            if (assets != null) {
                for (i in 0 until assets.length()) {
                    val asset = assets.getJSONObject(i)
                    val name = asset.optString("name")
                    val dlUrl = asset.optString("browser_download_url")
                    if (name.endsWith(".apk", ignoreCase = true) && dlUrl.isNotBlank()) {
                        assetPairs.add(name to dlUrl)
                    }
                }
            }
            val best = selectBestAbiAsset(assetPairs)
                ?: return CheckResult.Failed("No compatible APK found for this device architecture.")
            CheckResult.Available(
                Release(
                    versionCode = -1,
                    version = latest,
                    notes = json.optString("body"),
                    apkUrl = best.second,
                    pageUrl = json.optString("html_url"),
                    assetName = best.first,
                    forceUpdate = false
                )
            )
        } catch (e: Exception) {
            CheckResult.Failed(e.message ?: "Could not reach the update server")
        } finally {
            connection?.disconnect()
        }
    }

    fun canInstallPackages(context: Context): Boolean =
        runCatching { context.packageManager.canRequestPackageInstalls() }.getOrDefault(false)

    fun openInstallPermissionSettings(activity: Activity) {
        runCatching {
            activity.startActivity(
                Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:${activity.packageName}")
                )
            )
        }
    }

    private fun safeAssetFileName(release: Release): String =
        release.assetName
            .ifBlank { "UniversalRabbitSuite-${release.version}.apk" }
            .replace(Regex("[^a-zA-Z0-9._-]"), "_")

    private fun updatesDirectory(context: Context): File {
        val dir = File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "updates")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    @Suppress("DEPRECATION")
    private fun extractSignerDigests(info: PackageInfo): Set<String> {
        val digests = LinkedHashSet<String>()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val signingInfo = info.signingInfo
            if (signingInfo != null) {
                val signers = if (signingInfo.hasMultipleSigners()) {
                    signingInfo.apkContentsSigners
                } else {
                    signingInfo.signingCertificateHistory
                }
                signers?.forEach { sig -> digests.add(sha256Hex(sig.toByteArray())) }
            }
        }
        if (digests.isEmpty()) {
            info.signatures?.forEach { sig -> digests.add(sha256Hex(sig.toByteArray())) }
        }
        return digests
    }

    @Suppress("DEPRECATION")
    private fun installedSignerDigests(context: Context): Set<String> = runCatching {
        val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            PackageManager.GET_SIGNING_CERTIFICATES
        } else {
            PackageManager.GET_SIGNATURES
        }
        val info = context.packageManager.getPackageInfo(context.packageName, flags)
        extractSignerDigests(info)
    }.getOrDefault(emptySet())

    /**
     * Verifies APK structure, optional byte size, optional SHA-256 digest, package ID,
     * exact versionCode (when specified), and signing certificate match against the installed app.
     */
    @Suppress("DEPRECATION")
    fun verifyApkIntegrity(context: Context, file: File, release: Release): Result<Unit> {
        if (!hasApkZipHeader(file)) {
            return Result.failure(IllegalStateException("Downloaded update file is corrupted or incomplete."))
        }
        release.expectedBytes?.let { expected ->
            if (expected > 0L && file.length() != expected) {
                return Result.failure(IllegalStateException("Update file size does not match release metadata."))
            }
        }
        release.sha256?.trim()?.takeIf { it.isNotEmpty() }?.let { expectedHash ->
            val actualHash = runCatching { sha256Hex(file) }.getOrNull()
            if (actualHash == null || !actualHash.equals(expectedHash, ignoreCase = true)) {
                return Result.failure(SecurityException("Update SHA-256 verification failed."))
            }
        }
        val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            PackageManager.GET_SIGNING_CERTIFICATES
        } else {
            PackageManager.GET_SIGNATURES
        }
        val archiveInfo = runCatching {
            context.packageManager.getPackageArchiveInfo(file.absolutePath, flags)
        }.getOrNull() ?: return Result.failure(IllegalStateException("Could not parse downloaded APK package info."))

        val expectedPkg = release.expectedPackageName?.takeIf { it.isNotBlank() } ?: context.packageName
        if (archiveInfo.packageName != expectedPkg) {
            return Result.failure(
                SecurityException("Update package ID (${archiveInfo.packageName}) does not match $expectedPkg.")
            )
        }

        val archiveCode = PackageInfoCompat.getLongVersionCode(archiveInfo).toInt()
        val installedCode = currentVersionCode(context)
        if (release.versionCode > 0 && archiveCode != release.versionCode) {
            return Result.failure(
                SecurityException("Update versionCode ($archiveCode) does not match expected ${release.versionCode}.")
            )
        }
        if (archiveCode <= installedCode) {
            return Result.failure(
                SecurityException("Update versionCode ($archiveCode) is not newer than installed ($installedCode).")
            )
        }

        val installedSigners = installedSignerDigests(context)
        val archiveSigners = extractSignerDigests(archiveInfo)
        if (installedSigners.isNotEmpty()) {
            if (archiveSigners.isEmpty() || installedSigners.intersect(archiveSigners).isEmpty()) {
                return Result.failure(
                    SecurityException("Update signing certificate does not match the installed app.")
                )
            }
        }

        return Result.success(Unit)
    }

    /**
     * Checks whether the APK for this release is already downloaded and verified locally,
     * so we never force a duplicate re-download.
     */
    fun getCachedValidApk(context: Context, release: Release): File? {
        val targetFile = File(updatesDirectory(context), safeAssetFileName(release))
        if (!targetFile.exists()) return null
        val check = verifyApkIntegrity(context, targetFile, release)
        return if (check.isSuccess) {
            targetFile
        } else {
            runCatching { targetFile.delete() }
            null
        }
    }

    fun downloadAndInstall(
        activity: Activity,
        release: Release,
        scope: CoroutineScope? = null,
        onStateChange: ((DownloadState) -> Unit)? = null
    ) {
        if (activity.isFinishing || activity.isDestroyed) return

        val appContext = activity.applicationContext
        val safeName = safeAssetFileName(release)
        val updatesDir = updatesDirectory(appContext)
        val targetFile = File(updatesDir, safeName)

        // Reuse valid already-downloaded APK immediately â€” zero re-download!
        val cached = getCachedValidApk(appContext, release)
        if (cached != null) {
            if (!canInstallPackages(activity)) {
                onStateChange?.invoke(
                    DownloadState(
                        isDownloading = false,
                        progressPercent = 100,
                        needsInstallPermission = true,
                        cachedWithoutRedownload = true,
                        statusText = "Update is already downloaded and verified. Allow 'Install unknown apps' to continue."
                    )
                )
                openInstallPermissionSettings(activity)
                return
            }
            val apkUri = runCatching { fileProviderUri(appContext, cached) }.getOrNull()
            if (apkUri != null) {
                onStateChange?.invoke(
                    DownloadState(
                        isDownloading = false,
                        progressPercent = 100,
                        readyToInstallUri = apkUri,
                        cachedWithoutRedownload = true,
                        statusText = "Already downloaded & verified. Opening Android installerâ€¦"
                    )
                )
                installApk(appContext, apkUri)
                return
            }
        }

        val url = release.apkUrl
        if (url.isNullOrBlank()) {
            onStateChange?.invoke(
                DownloadState(
                    isDownloading = false,
                    errorMessage = "No compatible APK download URL found for this release."
                )
            )
            return
        }
        if (!isTrustedUpdateUrl(url)) {
            val msg = "Blocked untrusted update URL."
            onStateChange?.invoke(DownloadState(isDownloading = false, errorMessage = msg))
            Toast.makeText(activity, msg, Toast.LENGTH_LONG).show()
            return
        }

        // Remove only stale APKs from older releases; preserve current partial/target file cleanly.
        updatesDir.listFiles()
            ?.filter { it.isFile && it.name.endsWith(".apk", ignoreCase = true) && it.name != safeName }
            ?.forEach { stale -> runCatching { stale.delete() } }

        val tempFile = File(updatesDir, "$safeName.tmp")
        onStateChange?.invoke(
            DownloadState(
                isDownloading = true,
                progressPercent = 0,
                statusText = "Connecting to update serverâ€¦"
            )
        )

        activeDownloadJob?.cancel()
        val downloadScope = scope ?: CoroutineScope(Dispatchers.IO)
        activeDownloadJob = downloadScope.launch(Dispatchers.IO) {
            var connection: HttpURLConnection? = null
            try {
                // Follow HTTPS redirects manually, validating every hop against trusted GitHub hosts.
                var currentUrl = url
                var hops = 0
                while (true) {
                    if (!isActive) return@launch
                    if (!isTrustedUpdateUrl(currentUrl)) {
                        throw SecurityException("Blocked redirect to untrusted host.")
                    }
                    connection = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                        instanceFollowRedirects = false
                        connectTimeout = 20_000
                        readTimeout = 30_000
                        useCaches = false
                        setRequestProperty("User-Agent", "UniversalRabbitSuite/${currentVersion(appContext)}")
                    }
                    val code = connection.responseCode
                    if (code in listOf(301, 302, 303, 307, 308)) {
                        if (++hops > MAX_REDIRECTS) {
                            throw IllegalStateException("Too many redirects while downloading update.")
                        }
                        val location = connection.getHeaderField("Location")
                            ?: throw IllegalStateException("Redirect missing Location header.")
                        connection.disconnect()
                        connection = null
                        currentUrl = URL(URL(currentUrl), location).toString()
                        continue
                    }
                    if (code !in 200..299) {
                        throw IllegalStateException("Server returned HTTP $code")
                    }
                    break
                }

                val totalBytes = connection.contentLengthLong
                if (totalBytes > MAX_APK_BYTES) {
                    throw IllegalStateException("Update file exceeds maximum allowed size.")
                }

                var downloadedBytes = 0L
                var lastUiUpdateMs = 0L
                val buffer = ByteArray(DOWNLOAD_BUFFER_BYTES)

                connection.inputStream.use { input ->
                    FileOutputStream(tempFile).use { output ->
                        while (isActive) {
                            val read = input.read(buffer)
                            if (read == -1) break
                            downloadedBytes += read
                            if (downloadedBytes > MAX_APK_BYTES) {
                                throw IllegalStateException("Update file exceeds maximum allowed size.")
                            }
                            output.write(buffer, 0, read)

                            val now = System.currentTimeMillis()
                            if (now - lastUiUpdateMs >= 150L) {
                                lastUiUpdateMs = now
                                val pct = if (totalBytes > 0L) {
                                    ((downloadedBytes * 100L) / totalBytes).toInt().coerceIn(0, 100)
                                } else 0
                                val dlMb = downloadedBytes / (1024.0 * 1024.0)
                                val totMb = totalBytes / (1024.0 * 1024.0)
                                val text = if (totalBytes > 0L) {
                                    String.format(Locale.US, "Downloading in appâ€¦ %d%% (%.1f / %.1f MB)", pct, dlMb, totMb)
                                } else {
                                    String.format(Locale.US, "Downloading in appâ€¦ %.1f MB", dlMb)
                                }
                                withContext(Dispatchers.Main) {
                                    onStateChange?.invoke(
                                        DownloadState(
                                            isDownloading = true,
                                            progressPercent = pct,
                                            statusText = text
                                        )
                                    )
                                }
                            }
                        }
                        output.flush()
                    }
                }

                if (!isActive) return@launch

                withContext(Dispatchers.Main) {
                    onStateChange?.invoke(
                        DownloadState(
                            isDownloading = true,
                            progressPercent = 100,
                            statusText = "Verifying APK integrity and signatureâ€¦"
                        )
                    )
                }

                val verification = verifyApkIntegrity(appContext, tempFile, release)
                if (verification.isFailure) {
                    runCatching { tempFile.delete() }
                    throw verification.exceptionOrNull()
                        ?: SecurityException("APK integrity verification failed.")
                }

                if (targetFile.exists()) {
                    runCatching { targetFile.delete() }
                }
                if (!tempFile.renameTo(targetFile)) {
                    tempFile.copyTo(targetFile, overwrite = true)
                    runCatching { tempFile.delete() }
                }

                val apkUri = runCatching { fileProviderUri(appContext, targetFile) }.getOrNull()
                    ?: throw IllegalStateException("Could not prepare APK for installation.")

                val hasPerm = canInstallPackages(appContext)
                withContext(Dispatchers.Main) {
                    if (hasPerm) {
                        onStateChange?.invoke(
                            DownloadState(
                                isDownloading = false,
                                progressPercent = 100,
                                readyToInstallUri = apkUri,
                                needsInstallPermission = false,
                                statusText = "Verified & ready. Opening Android installerâ€¦"
                            )
                        )
                        installApk(appContext, apkUri)
                    } else {
                        onStateChange?.invoke(
                            DownloadState(
                                isDownloading = false,
                                progressPercent = 100,
                                readyToInstallUri = apkUri,
                                needsInstallPermission = true,
                                statusText = "Verified & ready! Tap 'Allow & Install' to open Android installer."
                            )
                        )
                    }
                }
            } catch (e: Exception) {
                runCatching { if (tempFile.exists()) tempFile.delete() }
                val msg = e.message?.ifBlank { null } ?: "In-app download failed. Please retry."
                withContext(Dispatchers.Main) {
                    onStateChange?.invoke(
                        DownloadState(
                            isDownloading = false,
                            errorMessage = msg
                        )
                    )
                }
            } finally {
                connection?.disconnect()
            }
        }
    }

    fun openReleasePage(activity: Activity, pageUrl: String) {
        val target = pageUrl.ifBlank { "https://github.com/$UPDATE_REPO/releases" }
        runCatching {
            activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(target)))
        }.onFailure {
            Toast.makeText(activity, "Could not open the update page", Toast.LENGTH_SHORT).show()
        }
    }

    fun installApk(context: Context, uri: Uri) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        runCatching { context.startActivity(intent) }.onFailure {
            Toast.makeText(
                context,
                "Allow Universal Rabbit Suite to install unknown apps, then tap Install Now",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun fileProviderUri(context: Context, file: File): Uri =
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)

    fun Context.findActivity(): Activity? {
        var ctx = this
        while (ctx is ContextWrapper) {
            if (ctx is Activity) return ctx
            ctx = ctx.baseContext
        }
        return null
    }
}
