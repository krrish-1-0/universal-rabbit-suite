package com.universalbrowser.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProxyConfig.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/universalbrowser/app/data/ProxyStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "load", "Lcom/universalbrowser/app/data/ProxyConfig;", "save", "", "config", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProxyStore {
    private static final String PREFS_NAME = "universal_browser_proxy";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public ProxyStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    public final ProxyConfig load() {
        boolean z = this.prefs.getBoolean("enabled", false);
        String strNormalizeType = ProxyConfig.INSTANCE.normalizeType(this.prefs.getString("type", "http"));
        String string = this.prefs.getString("host", "");
        if (string == null) {
            string = "";
        }
        String string2 = StringsKt.trim(string).toString();
        int iCoerceIn = RangesKt.coerceIn(this.prefs.getInt("port", 8080), 1, 65535);
        String string3 = this.prefs.getString("username", "");
        if (string3 == null) {
            string3 = "";
        }
        String string4 = this.prefs.getString("password", "");
        if (string4 == null) {
            string4 = "";
        }
        String string5 = this.prefs.getString("targetDomains", "");
        return new ProxyConfig(z, strNormalizeType, string2, iCoerceIn, string3, string4, StringsKt.trim(string5 != null ? string5 : "").toString());
    }

    public final void save(ProxyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.prefs.edit().putBoolean("enabled", config.getEnabled()).putString("type", config.normalizedType()).putString("host", StringsKt.trim(config.getHost()).toString()).putInt("port", RangesKt.coerceIn(config.getPort(), 1, 65535)).putString("username", config.getUsername()).putString("password", config.getPassword()).putString("targetDomains", StringsKt.trim(config.getTargetDomains()).toString()).apply();
    }
}
