package com.universalbrowser.app.core.telemetry;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealTelemetryStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/universalbrowser/app/core/telemetry/RealTelemetryStore;", "", "<init>", "()V", "PREFS_NAME", "", "readSnapshot", "Lcom/universalbrowser/app/core/telemetry/TelemetrySnapshot;", "context", "Landroid/content/Context;", "writeSnapshot", "", "update", "Lkotlin/Function1;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RealTelemetryStore {
    public static final int $stable = 0;
    public static final RealTelemetryStore INSTANCE = new RealTelemetryStore();
    private static final String PREFS_NAME = "rabbit_real_telemetry";

    private RealTelemetryStore() {
    }

    public final TelemetrySnapshot readSnapshot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        long j = prefs.getLong("trackers_blocked", 0L);
        long j2 = prefs.getLong("bytes_saved", 0L);
        String string = prefs.getString("active_profile_id", "profile_main");
        String str = string != null ? string : "profile_main";
        String string2 = prefs.getString("active_profile_name", "Main Profile");
        String str2 = string2 != null ? string2 : "Main Profile";
        boolean z = prefs.getBoolean("vpn_connected", false);
        String string3 = prefs.getString("vpn_ip", "");
        if (string3 == null) {
            string3 = "";
        }
        String string4 = prefs.getString("vpn_country", "");
        return new TelemetrySnapshot(j, j2, str, str2, z, string3, string4 != null ? string4 : "", prefs.getLong("vpn_latency_ms", 0L), prefs.getInt("active_downloads_count", 0));
    }

    public final void writeSnapshot(Context context, Function1<? super TelemetrySnapshot, TelemetrySnapshot> update) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(update, "update");
        TelemetrySnapshot current = readSnapshot(context);
        TelemetrySnapshot next = (TelemetrySnapshot) update.invoke(current);
        context.getSharedPreferences(PREFS_NAME, 0).edit().putLong("trackers_blocked", next.getTrackersBlocked()).putLong("bytes_saved", next.getBytesSaved()).putString("active_profile_id", next.getActiveProfileId()).putString("active_profile_name", next.getActiveProfileName()).putBoolean("vpn_connected", next.getVpnConnected()).putString("vpn_ip", next.getVpnIp()).putString("vpn_country", next.getVpnCountry()).putLong("vpn_latency_ms", next.getVpnLatencyMs()).putInt("active_downloads_count", next.getActiveDownloadsCount()).apply();
    }
}
