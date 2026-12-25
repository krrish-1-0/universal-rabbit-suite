package com.universalbrowser.app.util;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.widget.Toast;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.universalbrowser.app.MainActivity;
import com.universalbrowser.app.R;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShortcutHelper.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/universalbrowser/app/util/ShortcutHelper;", "", "<init>", "()V", "EXTRA_STANDALONE_PWA", "", "addToHomeScreen", "", "context", "Landroid/content/Context;", "title", "url", "standalonePwa", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShortcutHelper {
    public static final int $stable = 0;
    public static final String EXTRA_STANDALONE_PWA = "extra_standalone_pwa";
    public static final ShortcutHelper INSTANCE = new ShortcutHelper();

    private ShortcutHelper() {
    }

    public static /* synthetic */ void addToHomeScreen$default(ShortcutHelper shortcutHelper, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        shortcutHelper.addToHomeScreen(context, str, str2, z);
    }

    public final void addToHomeScreen(Context context, String title, String url, boolean standalonePwa) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt.startsWith(url, "http://", true) && !StringsKt.startsWith(url, "https://", true)) {
            Toast.makeText(context, "Open a website first to create a shortcut.", 0).show();
            return;
        }
        if (!ShortcutManagerCompat.isRequestPinShortcutSupported(context)) {
            Toast.makeText(context, "Your launcher does not support pinned shortcuts.", 1).show();
            return;
        }
        String string = StringsKt.trim(title).toString();
        if (StringsKt.isBlank(string)) {
            string = UrlUtils.INSTANCE.displayHost(url);
        }
        String label = StringsKt.take(string, 30);
        Intent launchIntent = new Intent(context, (Class<?>) MainActivity.class);
        launchIntent.setAction("android.intent.action.VIEW");
        launchIntent.setData(Uri.parse(url));
        launchIntent.putExtra(EXTRA_STANDALONE_PWA, standalonePwa);
        launchIntent.setFlags(335544320);
        ShortcutInfoCompat shortcut = new ShortcutInfoCompat.Builder(context, "site_" + UUID.randomUUID()).setShortLabel(label).setLongLabel(label).setIcon(IconCompat.createWithResource(context, R.drawable.ic_launcher_foreground)).setIntent(launchIntent).build();
        Intrinsics.checkNotNullExpressionValue(shortcut, "build(...)");
        boolean requested = ShortcutManagerCompat.requestPinShortcut(context, shortcut, (IntentSender) null);
        Toast.makeText(context, requested ? "Shortcut requested for " + label : "Could not create Home Screen shortcut", 0).show();
    }
}
