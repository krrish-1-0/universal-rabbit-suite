package com.universalbrowser.app.util

import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.provider.Settings
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.core.content.pm.PackageInfoCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale

object AppUpdater {
    const val UPDATE_REPO = "krrish-1-0/universal-rabbit-suite"
    const val VERSION_JSON_URL =
        "https://raw.githubusercontent.com/$UPDATE_REPO/main/version.json"
    private const val RELEASE_API =
        "https://api.github.com/repos/$UPDATE_REPO/releases/latest"
    private val TRUSTED_UPDATE_HOSTS = setOf(
        "github.com",
        "objects.githubusercontent.com",
        "release-assets.githubusercontent.com",
        "raw.githubusercontent.com"
    )

    private var activePollJob: Job? = null

    fun isTrustedUpdateUrl(rawUrl: String?): Boolean {
        if (rawUrl.isNullOrBlank()) return false
        return runCatching {
            val parsed = URL(rawUrl.trim())
            parsed.protocol.equals("https", ignoreCase = true) &&
                parsed.host.lowercase(Locale.US) in TRUSTED_UPDATE_HOSTS
        }.getOrDefault(false)
    }

    data class Release(
        val versionCode: Int,
        val version: String,
        val notes: String,
        val apkUrl: String?,
        val pageUrl: String,
        val assetName: String,
        val forceUpdate: Boolean = true
    )

    data class DownloadState(
        val isDownloading: Boolean = false,
        val progressPercent: Int = 0,
        val statusText: String = "",
        val errorMessage: String? = null,
        val needsInstallPermission: Boolean = false,
        val readyToInstallUri: Uri? = null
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
            // Strip UTF-8 BOM if present so org.json.JSONObject never fails
            val body = rawBody.trimStart('\uFEFF').trim()
            val json = JSONObject(body)

            val latestCode = json.optInt("latest_version", -1)
            val versionName = json.optString("version_name")
                .ifBlank { if (latestCode > 0) "Build $latestCode" else "" }
            val apkUrl = json.optString("apk_url").takeIf { it.isNotBlank() }
            val notes = json.optString("release_notes").ifBlank { json.optString("notes") }
            val forceUpdate = json.optBoolean("force_update", true)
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
                ?.substringAfterLast("/")
                ?.substringBefore("?")
                ?.takeIf { it.endsWith(".apk", ignoreCase = true) }
                ?: "UniversalRabbitSuite-v$versionName.apk"

            CheckResult.Available(
                Release(
                    versionCode = if (latestCode > 0) latestCode else installedCode + 1,
                    version = versionName.ifBlank { latestCode.toString() },
                    notes = notes,
                    apkUrl = apkUrl,
                    pageUrl = "https://github.com/$UPDATE_REPO/releases/latest",
                    assetName = assetName,
                    forceUpdate = forceUpdate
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
            var apkUrl: String? = null
            var assetName = ""
            val assets = json.optJSONArray("assets")
            if (assets != null) {
                for (i in 0 until assets.length()) {
                    val asset = assets.getJSONObject(i)
                    val name = asset.optString("name")
                    if (name.endsWith(".apk", ignoreCase = true)) {
                        apkUrl = asset.optString("browser_download_url")
                        assetName = name
                        break
                    }
                }
            }
            CheckResult.Available(
                Release(
                    versionCode = currentVersionCode(context) + 1,
                    version = latest,
                    notes = json.optString("body"),
                    apkUrl = apkUrl,
                    pageUrl = json.optString("html_url"),
                    assetName = assetName,
                    forceUpdate = true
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

    fun downloadAndInstall(
        activity: Activity,
        release: Release,
        scope: CoroutineScope? = null,
        onStateChange: ((DownloadState) -> Unit)? = null
    ) {
        if (activity.isFinishing || activity.isDestroyed) return
        val url = release.apkUrl
        if (url.isNullOrBlank()) {
            openReleasePage(activity, release.pageUrl)
            return
        }
        if (!isTrustedUpdateUrl(url)) {
            val msg = "Blocked untrusted update URL. Please update from the official GitHub Releases page."
            onStateChange?.invoke(DownloadState(isDownloading = false, errorMessage = msg))
            Toast.makeText(activity, msg, Toast.LENGTH_LONG).show()
            return
        }
        if (!canInstallPackages(activity)) {
            onStateChange?.invoke(
                DownloadState(
                    isDownloading = false,
                    needsInstallPermission = true,
                    statusText = "Allow 'Install unknown apps' for Universal Rabbit Suite, then return here."
                )
            )
            Toast.makeText(
                activity,
                "Allow Universal Rabbit Suite to install updates, then return to app",
                Toast.LENGTH_LONG
            ).show()
            openInstallPermissionSettings(activity)
            return
        }

        val safeName = release.assetName
            .ifBlank { "UniversalRabbitSuite-${release.version}.apk" }
            .replace(Regex("[^a-zA-Z0-9._-]"), "_")

        val updatesDir = File(activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "updates")
        if (!updatesDir.exists()) {
            updatesDir.mkdirs()
        } else {
            // Remove stale APKs from prior updates so storage doesn't bloat.
            updatesDir.listFiles()
                ?.filter { it.isFile && it.name.endsWith(".apk", ignoreCase = true) }
                ?.forEach { stale -> runCatching { stale.delete() } }
        }
        val targetFile = File(updatesDir, safeName)

        val manager = activity.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        val request = DownloadManager.Request(Uri.parse(url))
            .setTitle("Universal Rabbit Suite v${release.version}")
            .setDescription("Downloading required update…")
            .setMimeType("application/vnd.android.package-archive")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setDestinationInExternalFilesDir(
                activity,
                Environment.DIRECTORY_DOWNLOADS,
                "updates/$safeName"
            )
            .setAllowedOverMetered(true)
            .setAllowedOverRoaming(true)

        val downloadId = runCatching { manager.enqueue(request) }.getOrElse { err ->
            val msg = "Download failed: ${err.message}"
            onStateChange?.invoke(DownloadState(isDownloading = false, errorMessage = msg))
            Toast.makeText(activity, msg, Toast.LENGTH_LONG).show()
            return
        }

        val appContext = activity.applicationContext
        onStateChange?.invoke(
            DownloadState(
                isDownloading = true,
                progressPercent = 0,
                statusText = "Starting download…"
            )
        )

        activePollJob?.cancel()
        val pollScope = scope ?: CoroutineScope(Dispatchers.IO)
        activePollJob = pollScope.launch(Dispatchers.IO) {
            while (isActive) {
                val query = DownloadManager.Query().setFilterById(downloadId)
                var done = false
                runCatching {
                    manager.query(query)?.use { cursor ->
                        if (!cursor.moveToFirst()) {
                            done = true
                            withContext(Dispatchers.Main) {
                                onStateChange?.invoke(
                                    DownloadState(
                                        isDownloading = false,
                                        errorMessage = "Download was canceled."
                                    )
                                )
                            }
                            return@use
                        }
                        val status = cursor.getInt(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_STATUS))
                        val bytesSoFar = cursor.getLong(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR))
                        val totalBytes = cursor.getLong(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_TOTAL_SIZE_BYTES))
                        val pct = if (totalBytes > 0L) ((bytesSoFar * 100L) / totalBytes).toInt().coerceIn(0, 100) else 0
                        val dlMb = bytesSoFar / (1024.0 * 1024.0)
                        val totMb = totalBytes / (1024.0 * 1024.0)

                        when (status) {
                            DownloadManager.STATUS_RUNNING, DownloadManager.STATUS_PENDING, DownloadManager.STATUS_PAUSED -> {
                                val text = if (totalBytes > 0L) {
                                    String.format(Locale.US, "Downloading… %d%% (%.1f / %.1f MB)", pct, dlMb, totMb)
                                } else {
                                    "Connecting to GitHub…"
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
                            DownloadManager.STATUS_SUCCESSFUL -> {
                                done = true
                                val apkUri = if (targetFile.exists() && targetFile.length() > 0L) {
                                    runCatching { fileProviderUri(appContext, targetFile) }.getOrNull()
                                } else {
                                    null
                                } ?: runCatching { manager.getUriForDownloadedFile(downloadId) }.getOrNull()

                                withContext(Dispatchers.Main) {
                                    if (apkUri != null) {
                                        onStateChange?.invoke(
                                            DownloadState(
                                                isDownloading = false,
                                                progressPercent = 100,
                                                statusText = "Download complete. Launching installer…",
                                                readyToInstallUri = apkUri
                                            )
                                        )
                                        installApk(appContext, apkUri)
                                    } else {
                                        onStateChange?.invoke(
                                            DownloadState(
                                                isDownloading = false,
                                                errorMessage = "Could not open downloaded APK file."
                                            )
                                        )
                                    }
                                }
                            }
                            DownloadManager.STATUS_FAILED -> {
                                done = true
                                withContext(Dispatchers.Main) {
                                    onStateChange?.invoke(
                                        DownloadState(
                                            isDownloading = false,
                                            errorMessage = "Download failed. Check your connection and retry."
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
                if (done) break
                delay(400L)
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
                "Allow Universal Rabbit Suite to install unknown apps, then tap Install again",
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
