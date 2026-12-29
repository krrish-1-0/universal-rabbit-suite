package com.universalbrowser.app.core.permissions

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

enum class MediaAccessLevel {
    FULL,
    PARTIAL,
    DENIED
}

object PermissionManager {
    private const val PREFS = "rabbit_permissions"
    private const val KEY_MEDIA_REQUESTED = "media_requested"
    private const val KEY_AUDIO_REQUESTED = "audio_requested"
    private const val KEY_VIDEO_REQUESTED = "video_requested"
    private const val KEY_NOTIFICATIONS_REQUESTED = "notifications_requested"

    fun audioPermissions(sdkInt: Int = Build.VERSION.SDK_INT): Array<String> =
        if (sdkInt >= Build.VERSION_CODES.TIRAMISU) {
            arrayOf(Manifest.permission.READ_MEDIA_AUDIO)
        } else {
            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        }

    fun videoPermissions(sdkInt: Int = Build.VERSION.SDK_INT): Array<String> =
        when {
            sdkInt >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE -> arrayOf(
                Manifest.permission.READ_MEDIA_VIDEO,
                Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED
            )
            sdkInt >= Build.VERSION_CODES.TIRAMISU -> arrayOf(
                Manifest.permission.READ_MEDIA_VIDEO
            )
            else -> arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        }

    fun mediaPermissions(sdkInt: Int = Build.VERSION.SDK_INT): Array<String> {
        return if (sdkInt >= Build.VERSION_CODES.TIRAMISU) {
            (audioPermissions(sdkInt).toList() + videoPermissions(sdkInt).toList()).distinct().toTypedArray()
        } else {
            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }

    fun hasAudioReadAccess(context: Context): Boolean =
        audioPermissions().all { isGranted(context, it) }

    fun videoAccessLevel(context: Context): MediaAccessLevel {
        return when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                isGranted(context, Manifest.permission.READ_MEDIA_VIDEO) -> MediaAccessLevel.FULL
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE &&
                isGranted(context, Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED) -> MediaAccessLevel.PARTIAL
            Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU &&
                isGranted(context, Manifest.permission.READ_EXTERNAL_STORAGE) -> MediaAccessLevel.FULL
            else -> MediaAccessLevel.DENIED
        }
    }

    fun hasVideoReadAccess(context: Context): Boolean =
        videoAccessLevel(context) != MediaAccessLevel.DENIED

    fun hasMediaPermissions(context: Context): Boolean =
        hasAudioReadAccess(context) && hasVideoReadAccess(context)

    fun notificationPermission(sdkInt: Int = Build.VERSION.SDK_INT): String? =
        if (sdkInt >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.POST_NOTIFICATIONS
        } else {
            null
        }

    fun hasNotificationPermission(context: Context): Boolean =
        notificationPermission()?.let { isGranted(context, it) } ?: true

    fun isGranted(context: Context, permission: String): Boolean =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

    fun markRequested(context: Context, permissions: Array<String>) {
        val editor = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
        val hasAudio = permissions.any {
            it == Manifest.permission.READ_MEDIA_AUDIO || it == Manifest.permission.READ_EXTERNAL_STORAGE
        }
        val hasVideo = permissions.any {
            it == Manifest.permission.READ_MEDIA_VIDEO ||
                it == Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED ||
                it == Manifest.permission.READ_EXTERNAL_STORAGE
        }
        if (hasAudio) editor.putBoolean(KEY_AUDIO_REQUESTED, true)
        if (hasVideo) editor.putBoolean(KEY_VIDEO_REQUESTED, true)
        if (hasAudio || hasVideo) editor.putBoolean(KEY_MEDIA_REQUESTED, true)
        if (permissions.any { it == Manifest.permission.POST_NOTIFICATIONS }) {
            editor.putBoolean(KEY_NOTIFICATIONS_REQUESTED, true)
        }
        editor.apply()
    }

    fun isPermanentlyDenied(activity: Activity, permissions: Array<String>): Boolean {
        val prefs = activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val requested = when {
            permissions.contains(Manifest.permission.READ_MEDIA_AUDIO) ->
                prefs.getBoolean(KEY_AUDIO_REQUESTED, false)
            permissions.contains(Manifest.permission.READ_MEDIA_VIDEO) ->
                prefs.getBoolean(KEY_VIDEO_REQUESTED, false)
            else -> prefs.getBoolean(KEY_MEDIA_REQUESTED, false)
        }
        if (!requested) return false
        if (permissions.all { isGranted(activity, it) }) return false
        return permissions.none { ActivityCompat.shouldShowRequestPermissionRationale(activity, it) }
    }

    fun audioRationale(): String =
        "Rabbit Music needs local audio access to scan and play songs stored on your device. Scanning stays on-device."

    fun videoRationale(): String =
        "Rabbit Video needs local video access (full or selected videos on Android 14+) to scan and play videos stored on your device. Scanning stays on-device."

    fun rationale(): String =
        "Media Studio needs read access to scan and play local files stored on your device. Scanning happens entirely on-device."

    fun openAppSettings(context: Context) {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", context.packageName, null)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(intent) }
    }

    fun describe(permissions: Array<String>): String =
        permissions.joinToString(", ") { it.substringAfterLast('.') }
}
