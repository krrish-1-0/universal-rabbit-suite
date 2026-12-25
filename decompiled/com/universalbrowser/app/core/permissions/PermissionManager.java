package com.universalbrowser.app.core.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PermissionManager.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0005J!\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\u0010\u0016J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eJ\u0019\u0010\u001d\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/universalbrowser/app/core/permissions/PermissionManager;", "", "<init>", "()V", "PREFS", "", "KEY_MEDIA_REQUESTED", "KEY_NOTIFICATIONS_REQUESTED", "mediaPermissions", "", "()[Ljava/lang/String;", "hasMediaPermissions", "", "context", "Landroid/content/Context;", "notificationPermission", "hasNotificationPermission", "isGranted", "permission", "markRequested", "", "permissions", "(Landroid/content/Context;[Ljava/lang/String;)V", "isPermanentlyDenied", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;[Ljava/lang/String;)Z", "rationale", "openAppSettings", "describe", "([Ljava/lang/String;)Ljava/lang/String;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PermissionManager {
    public static final int $stable = 0;
    public static final PermissionManager INSTANCE = new PermissionManager();
    private static final String KEY_MEDIA_REQUESTED = "media_requested";
    private static final String KEY_NOTIFICATIONS_REQUESTED = "notifications_requested";
    private static final String PREFS = "rabbit_permissions";

    private PermissionManager() {
    }

    public final String[] mediaPermissions() {
        if (Build.VERSION.SDK_INT >= 33) {
            return new String[]{"android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    public final boolean hasMediaPermissions(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        for (String str : mediaPermissions()) {
            if (!INSTANCE.isGranted(context, str)) {
                return false;
            }
        }
        return true;
    }

    public final String notificationPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            return "android.permission.POST_NOTIFICATIONS";
        }
        return null;
    }

    public final boolean hasNotificationPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strNotificationPermission = notificationPermission();
        if (strNotificationPermission != null) {
            return INSTANCE.isGranted(context, strNotificationPermission);
        }
        return true;
    }

    public final boolean isGranted(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return ContextCompat.checkSelfPermission(context, permission) == 0;
    }

    public final void markRequested(Context context, String[] permissions) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        boolean z2 = false;
        SharedPreferences.Editor prefs = context.getSharedPreferences(PREFS, 0).edit();
        int length = permissions.length;
        int i = 0;
        while (true) {
            if (i < length) {
                String str = permissions[i];
                if (Intrinsics.areEqual(str, "android.permission.READ_MEDIA_AUDIO") || Intrinsics.areEqual(str, "android.permission.READ_EXTERNAL_STORAGE") || Intrinsics.areEqual(str, "android.permission.READ_MEDIA_VIDEO")) {
                    z = true;
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            prefs.putBoolean(KEY_MEDIA_REQUESTED, true);
        }
        for (String str2 : permissions) {
            if (Intrinsics.areEqual(str2, "android.permission.POST_NOTIFICATIONS")) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            prefs.putBoolean(KEY_NOTIFICATIONS_REQUESTED, true);
        }
        prefs.apply();
    }

    public final boolean isPermanentlyDenied(Activity activity, String[] permissions) {
        boolean denied;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        boolean requested = activity.getSharedPreferences(PREFS, 0).getBoolean(KEY_MEDIA_REQUESTED, false);
        if (!requested) {
            return false;
        }
        int length = permissions.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (!INSTANCE.isGranted(activity, permissions[i])) {
                    denied = true;
                    break;
                }
                i++;
            } else {
                denied = false;
                break;
            }
        }
        if (!denied) {
            return false;
        }
        for (String str : permissions) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                return false;
            }
        }
        return true;
    }

    public final String rationale() {
        return "Rabbit Music and Rabbit Video need read access to play your local audio and video files. Nothing is uploaded — scanning happens entirely on this device.";
    }

    public final void openAppSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        intent.addFlags(268435456);
        try {
            Result.Companion companion = Result.Companion;
            PermissionManager permissionManager = this;
            context.startActivity(intent);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence describe$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.substringAfterLast$default(it, '.', (String) null, 2, (Object) null);
    }

    public final String describe(String[] permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return ArraysKt.joinToString$default(permissions, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.universalbrowser.app.core.permissions.PermissionManager$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return PermissionManager.describe$lambda$0((String) obj);
            }
        }, 30, (Object) null);
    }
}
