package com.universalbrowser.app.core.vpn;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitVpnManager.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/universalbrowser/app/core/vpn/VpnProbeResult;", "", "ok", "", "ip", "", "country", "latencyMs", "", "error", "<init>", "(ZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getOk", "()Z", "getIp", "()Ljava/lang/String;", "getCountry", "getLatencyMs", "()J", "getError", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VpnProbeResult {
    public static final int $stable = 0;
    private final String country;
    private final String error;
    private final String ip;
    private final long latencyMs;
    private final boolean ok;

    public static /* synthetic */ VpnProbeResult copy$default(VpnProbeResult vpnProbeResult, boolean z, String str, String str2, long j, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = vpnProbeResult.ok;
        }
        if ((i & 2) != 0) {
            str = vpnProbeResult.ip;
        }
        if ((i & 4) != 0) {
            str2 = vpnProbeResult.country;
        }
        if ((i & 8) != 0) {
            j = vpnProbeResult.latencyMs;
        }
        if ((i & 16) != 0) {
            str3 = vpnProbeResult.error;
        }
        String str4 = str3;
        String str5 = str2;
        return vpnProbeResult.copy(z, str, str5, j, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIp() {
        return this.ip;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getLatencyMs() {
        return this.latencyMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final VpnProbeResult copy(boolean ok, String ip, String country, long latencyMs, String error) {
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(country, "country");
        return new VpnProbeResult(ok, ip, country, latencyMs, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VpnProbeResult)) {
            return false;
        }
        VpnProbeResult vpnProbeResult = (VpnProbeResult) other;
        return this.ok == vpnProbeResult.ok && Intrinsics.areEqual(this.ip, vpnProbeResult.ip) && Intrinsics.areEqual(this.country, vpnProbeResult.country) && this.latencyMs == vpnProbeResult.latencyMs && Intrinsics.areEqual(this.error, vpnProbeResult.error);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.ok) * 31) + this.ip.hashCode()) * 31) + this.country.hashCode()) * 31) + Long.hashCode(this.latencyMs)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public String toString() {
        return "VpnProbeResult(ok=" + this.ok + ", ip=" + this.ip + ", country=" + this.country + ", latencyMs=" + this.latencyMs + ", error=" + this.error + ")";
    }

    public VpnProbeResult(boolean ok, String ip, String country, long latencyMs, String error) {
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(country, "country");
        this.ok = ok;
        this.ip = ip;
        this.country = country;
        this.latencyMs = latencyMs;
        this.error = error;
    }

    public /* synthetic */ VpnProbeResult(boolean z, String str, String str2, long j, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? null : str3);
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final String getIp() {
        return this.ip;
    }

    public final String getCountry() {
        return this.country;
    }

    public final long getLatencyMs() {
        return this.latencyMs;
    }

    public final String getError() {
        return this.error;
    }
}
