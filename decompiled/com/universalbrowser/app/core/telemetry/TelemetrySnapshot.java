package com.universalbrowser.app.core.telemetry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealTelemetryStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/universalbrowser/app/core/telemetry/TelemetrySnapshot;", "", "trackersBlocked", "", "bytesSaved", "activeProfileId", "", "activeProfileName", "vpnConnected", "", "vpnIp", "vpnCountry", "vpnLatencyMs", "activeDownloadsCount", "", "<init>", "(JJLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JI)V", "getTrackersBlocked", "()J", "getBytesSaved", "getActiveProfileId", "()Ljava/lang/String;", "getActiveProfileName", "getVpnConnected", "()Z", "getVpnIp", "getVpnCountry", "getVpnLatencyMs", "getActiveDownloadsCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TelemetrySnapshot {
    public static final int $stable = 0;
    private final int activeDownloadsCount;
    private final String activeProfileId;
    private final String activeProfileName;
    private final long bytesSaved;
    private final long trackersBlocked;
    private final boolean vpnConnected;
    private final String vpnCountry;
    private final String vpnIp;
    private final long vpnLatencyMs;

    public TelemetrySnapshot() {
        this(0L, 0L, null, null, false, null, null, 0L, 0, 511, null);
    }

    public static /* synthetic */ TelemetrySnapshot copy$default(TelemetrySnapshot telemetrySnapshot, long j, long j2, String str, String str2, boolean z, String str3, String str4, long j3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = telemetrySnapshot.trackersBlocked;
        }
        return telemetrySnapshot.copy(j, (i2 & 2) != 0 ? telemetrySnapshot.bytesSaved : j2, (i2 & 4) != 0 ? telemetrySnapshot.activeProfileId : str, (i2 & 8) != 0 ? telemetrySnapshot.activeProfileName : str2, (i2 & 16) != 0 ? telemetrySnapshot.vpnConnected : z, (i2 & 32) != 0 ? telemetrySnapshot.vpnIp : str3, (i2 & 64) != 0 ? telemetrySnapshot.vpnCountry : str4, (i2 & 128) != 0 ? telemetrySnapshot.vpnLatencyMs : j3, (i2 & 256) != 0 ? telemetrySnapshot.activeDownloadsCount : i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTrackersBlocked() {
        return this.trackersBlocked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getBytesSaved() {
        return this.bytesSaved;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActiveProfileId() {
        return this.activeProfileId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getActiveProfileName() {
        return this.activeProfileName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getVpnConnected() {
        return this.vpnConnected;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVpnIp() {
        return this.vpnIp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVpnCountry() {
        return this.vpnCountry;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getVpnLatencyMs() {
        return this.vpnLatencyMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getActiveDownloadsCount() {
        return this.activeDownloadsCount;
    }

    public final TelemetrySnapshot copy(long trackersBlocked, long bytesSaved, String activeProfileId, String activeProfileName, boolean vpnConnected, String vpnIp, String vpnCountry, long vpnLatencyMs, int activeDownloadsCount) {
        Intrinsics.checkNotNullParameter(activeProfileId, "activeProfileId");
        Intrinsics.checkNotNullParameter(activeProfileName, "activeProfileName");
        Intrinsics.checkNotNullParameter(vpnIp, "vpnIp");
        Intrinsics.checkNotNullParameter(vpnCountry, "vpnCountry");
        return new TelemetrySnapshot(trackersBlocked, bytesSaved, activeProfileId, activeProfileName, vpnConnected, vpnIp, vpnCountry, vpnLatencyMs, activeDownloadsCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetrySnapshot)) {
            return false;
        }
        TelemetrySnapshot telemetrySnapshot = (TelemetrySnapshot) other;
        return this.trackersBlocked == telemetrySnapshot.trackersBlocked && this.bytesSaved == telemetrySnapshot.bytesSaved && Intrinsics.areEqual(this.activeProfileId, telemetrySnapshot.activeProfileId) && Intrinsics.areEqual(this.activeProfileName, telemetrySnapshot.activeProfileName) && this.vpnConnected == telemetrySnapshot.vpnConnected && Intrinsics.areEqual(this.vpnIp, telemetrySnapshot.vpnIp) && Intrinsics.areEqual(this.vpnCountry, telemetrySnapshot.vpnCountry) && this.vpnLatencyMs == telemetrySnapshot.vpnLatencyMs && this.activeDownloadsCount == telemetrySnapshot.activeDownloadsCount;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.trackersBlocked) * 31) + Long.hashCode(this.bytesSaved)) * 31) + this.activeProfileId.hashCode()) * 31) + this.activeProfileName.hashCode()) * 31) + Boolean.hashCode(this.vpnConnected)) * 31) + this.vpnIp.hashCode()) * 31) + this.vpnCountry.hashCode()) * 31) + Long.hashCode(this.vpnLatencyMs)) * 31) + Integer.hashCode(this.activeDownloadsCount);
    }

    public String toString() {
        return "TelemetrySnapshot(trackersBlocked=" + this.trackersBlocked + ", bytesSaved=" + this.bytesSaved + ", activeProfileId=" + this.activeProfileId + ", activeProfileName=" + this.activeProfileName + ", vpnConnected=" + this.vpnConnected + ", vpnIp=" + this.vpnIp + ", vpnCountry=" + this.vpnCountry + ", vpnLatencyMs=" + this.vpnLatencyMs + ", activeDownloadsCount=" + this.activeDownloadsCount + ")";
    }

    public TelemetrySnapshot(long trackersBlocked, long bytesSaved, String activeProfileId, String activeProfileName, boolean vpnConnected, String vpnIp, String vpnCountry, long vpnLatencyMs, int activeDownloadsCount) {
        Intrinsics.checkNotNullParameter(activeProfileId, "activeProfileId");
        Intrinsics.checkNotNullParameter(activeProfileName, "activeProfileName");
        Intrinsics.checkNotNullParameter(vpnIp, "vpnIp");
        Intrinsics.checkNotNullParameter(vpnCountry, "vpnCountry");
        this.trackersBlocked = trackersBlocked;
        this.bytesSaved = bytesSaved;
        this.activeProfileId = activeProfileId;
        this.activeProfileName = activeProfileName;
        this.vpnConnected = vpnConnected;
        this.vpnIp = vpnIp;
        this.vpnCountry = vpnCountry;
        this.vpnLatencyMs = vpnLatencyMs;
        this.activeDownloadsCount = activeDownloadsCount;
    }

    public /* synthetic */ TelemetrySnapshot(long j, long j2, String str, String str2, boolean z, String str3, String str4, long j3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? "profile_main" : str, (i2 & 8) != 0 ? "Main Profile" : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? "" : str3, (i2 & 64) == 0 ? str4 : "", (i2 & 128) == 0 ? j3 : 0L, (i2 & 256) == 0 ? i : 0);
    }

    public final long getTrackersBlocked() {
        return this.trackersBlocked;
    }

    public final long getBytesSaved() {
        return this.bytesSaved;
    }

    public final String getActiveProfileId() {
        return this.activeProfileId;
    }

    public final String getActiveProfileName() {
        return this.activeProfileName;
    }

    public final boolean getVpnConnected() {
        return this.vpnConnected;
    }

    public final String getVpnIp() {
        return this.vpnIp;
    }

    public final String getVpnCountry() {
        return this.vpnCountry;
    }

    public final long getVpnLatencyMs() {
        return this.vpnLatencyMs;
    }

    public final int getActiveDownloadsCount() {
        return this.activeDownloadsCount;
    }
}
