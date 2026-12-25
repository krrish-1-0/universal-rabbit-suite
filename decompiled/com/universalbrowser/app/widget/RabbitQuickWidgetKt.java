package com.universalbrowser.app.widget;

import android.content.Context;
import android.content.Intent;
import com.universalbrowser.app.MainActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitQuickWidget.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¨\u0006\u0007"}, d2 = {"launchActionIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "action", "", "appId", "app_debug"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitQuickWidgetKt {
    static /* synthetic */ Intent launchActionIntent$default(Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return launchActionIntent(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent launchActionIntent(Context context, String action, String appId) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("rabbit_widget_action", action);
        if (appId != null) {
            intent.putExtra("rabbit_widget_app_id", appId);
        }
        return intent;
    }
}
