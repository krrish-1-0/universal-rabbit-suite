package com.universalbrowser.app.core.vpn;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitVpnManager.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006$"}, d2 = {"Lcom/universalbrowser/app/core/vpn/WireGuardStatus;", "", "isUp", "", "rxBytes", "", "txBytes", "verifiedIp", "", "verifiedCountry", "latencyMs", "lastError", "<init>", "(ZJJLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "()Z", "getRxBytes", "()J", "getTxBytes", "getVerifiedIp", "()Ljava/lang/String;", "getVerifiedCountry", "getLatencyMs", "getLastError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WireGuardStatus {
    public static final int $stable = 0;
    private final boolean isUp;
    private final String lastError;
    private final long latencyMs;
    private final long rxBytes;
    private final long txBytes;
    private final String verifiedCountry;
    private final String verifiedIp;

    public WireGuardStatus() {
        this(false, 0L, 0L, null, null, 0L, null, 127, null);
    }

    public static /* synthetic */ WireGuardStatus copy$default(WireGuardStatus wireGuardStatus, boolean z, long j, long j2, String str, String str2, long j3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = wireGuardStatus.isUp;
        }
        if ((i & 2) != 0) {
            j = wireGuardStatus.rxBytes;
        }
        if ((i & 4) != 0) {
            j2 = wireGuardStatus.txBytes;
        }
        if ((i & 8) != 0) {
            str = wireGuardStatus.verifiedIp;
        }
        if ((i & 16) != 0) {
            str2 = wireGuardStatus.verifiedCountry;
        }
        if ((i & 32) != 0) {
            j3 = wireGuardStatus.latencyMs;
        }
        if ((i & 64) != 0) {
            str3 = wireGuardStatus.lastError;
        }
        String str4 = str3;
        long j4 = j2;
        return wireGuardStatus.copy(z, j, j4, str, str2, j3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsUp() {
        return this.isUp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRxBytes() {
        return this.rxBytes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTxBytes() {
        return this.txBytes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVerifiedIp() {
        return this.verifiedIp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVerifiedCountry() {
        return this.verifiedCountry;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getLatencyMs() {
        return this.latencyMs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastError() {
        return this.lastError;
    }

    public final WireGuardStatus copy(boolean isUp, long rxBytes, long txBytes, String verifiedIp, String verifiedCountry, long latencyMs, String lastError) {
        Intrinsics.checkNotNullParameter(verifiedIp, "verifiedIp");
        Intrinsics.checkNotNullParameter(verifiedCountry, "verifiedCountry");
        return new WireGuardStatus(isUp, rxBytes, txBytes, verifiedIp, verifiedCountry, latencyMs, lastError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WireGuardStatus)) {
            return false;
        }
        WireGuardStatus wireGuardStatus = (WireGuardStatus) other;
        return this.isUp == wireGuardStatus.isUp && this.rxBytes == wireGuardStatus.rxBytes && this.txBytes == wireGuardStatus.txBytes && Intrinsics.areEqual(this.verifiedIp, wireGuardStatus.verifiedIp) && Intrinsics.areEqual(this.verifiedCountry, wireGuardStatus.verifiedCountry) && this.latencyMs == wireGuardStatus.latencyMs && Intrinsics.areEqual(this.lastError, wireGuardStatus.lastError);
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.isUp) * 31) + Long.hashCode(this.rxBytes)) * 31) + Long.hashCode(this.txBytes)) * 31) + this.verifiedIp.hashCode()) * 31) + this.verifiedCountry.hashCode()) * 31) + Long.hashCode(this.latencyMs)) * 31) + (this.lastError == null ? 0 : this.lastError.hashCode());
    }

    public String toString() {
        return "WireGuardStatus(isUp=" + this.isUp + ", rxBytes=" + this.rxBytes + ", txBytes=" + this.txBytes + ", verifiedIp=" + this.verifiedIp + ", verifiedCountry=" + this.verifiedCountry + ", latencyMs=" + this.latencyMs + ", lastError=" + this.lastError + ")";
    }

    public WireGuardStatus(boolean isUp, long rxBytes, long txBytes, String verifiedIp, String verifiedCountry, long latencyMs, String lastError) {
        Intrinsics.checkNotNullParameter(verifiedIp, "verifiedIp");
        Intrinsics.checkNotNullParameter(verifiedCountry, "verifiedCountry");
        this.isUp = isUp;
        this.rxBytes = rxBytes;
        this.txBytes = txBytes;
        this.verifiedIp = verifiedIp;
        this.verifiedCountry = verifiedCountry;
        this.latencyMs = latencyMs;
        this.lastError = lastError;
    }

    public /* synthetic */ WireGuardStatus(boolean z, long j, long j2, String str, String str2, long j3, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? "" : str2, (i & 32) != 0 ? 0L : j3, (i & 64) != 0 ? null : str3);
    }

    public final boolean isUp() {
        return this.isUp;
    }

    public final long getRxBytes() {
        return this.rxBytes;
    }

    public final long getTxBytes() {
        return this.txBytes;
    }

    public final String getVerifiedIp() {
        return this.verifiedIp;
    }

    public final String getVerifiedCountry() {
        return this.verifiedCountry;
    }

    public final long getLatencyMs() {
        return this.latencyMs;
    }

    public final String getLastError() {
        return this.lastError;
    }
}
