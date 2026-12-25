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

object PermissionManager {
    private const val PREFS = "rabbit_permissions"
    private const val KEY_MEDIA_REQUESTED = "media_requested"
    private const val KEY_NOTIFICATIONS_REQUESTED = "notifications_requested"

    fun mediaPermissions(): Array<String> {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arrayOf(
                Manifest.permission.READ_MEDIA_AUDIO,
                Manifest.permission.READ_MEDIA_VIDEO
            )
        } else {
            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }

    fun hasMediaPermissions(context: Context): Boolean =
        mediaPermissions().all { isGranted(context, it) }

    fun notificationPermission(): String? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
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
        if (permissions.any {
                it == Manifest.permission.READ_MEDIA_AUDIO ||
                    it == Manifest.permission.READ_EXTERNAL_STORAGE ||
                    it == Manifest.permission.READ_MEDIA_VIDEO
            }
        ) {
            editor.putBoolean(KEY_MEDIA_REQUESTED, true)
        }
        if (permissions.any { it == Manifest.permission.POST_NOTIFICATIONS }) {
            editor.putBoolean(KEY_NOTIFICATIONS_REQUESTED, true)
        }
        editor.apply()
    }

    fun isPermanentlyDenied(activity: Activity, permissions: Array<String>): Boolean {
        val requested = activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(KEY_MEDIA_REQUESTED, false)
        if (!requested) return false
        if (permissions.all { isGranted(activity, it) }) return false
        return permissions.none { ActivityCompat.shouldShowRequestPermissionRationale(activity, it) }
    }

    fun rationale(): String =
        "Rabbit Music and Rabbit Video need read access to play your local audio and video files. Nothing is uploaded — scanning happens entirely on this device."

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
