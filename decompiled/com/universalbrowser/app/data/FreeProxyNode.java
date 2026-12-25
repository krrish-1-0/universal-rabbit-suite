package com.universalbrowser.app.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FreeProxyFetcher.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006%"}, d2 = {"Lcom/universalbrowser/app/data/FreeProxyNode;", "", "type", "", "host", "port", "", "pingMs", "", "source", "exitIp", "country", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getHost", "getPort", "()I", "getPingMs", "()J", "getSource", "getExitIp", "getCountry", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FreeProxyNode {
    public static final int $stable = 0;
    private final String country;
    private final String exitIp;
    private final String host;
    private final long pingMs;
    private final int port;
    private final String source;
    private final String type;

    public static /* synthetic */ FreeProxyNode copy$default(FreeProxyNode freeProxyNode, String str, String str2, int i, long j, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = freeProxyNode.type;
        }
        if ((i2 & 2) != 0) {
            str2 = freeProxyNode.host;
        }
        if ((i2 & 4) != 0) {
            i = freeProxyNode.port;
        }
        if ((i2 & 8) != 0) {
            j = freeProxyNode.pingMs;
        }
        if ((i2 & 16) != 0) {
            str3 = freeProxyNode.source;
        }
        if ((i2 & 32) != 0) {
            str4 = freeProxyNode.exitIp;
        }
        if ((i2 & 64) != 0) {
            str5 = freeProxyNode.country;
        }
        String str6 = str5;
        String str7 = str3;
        long j2 = j;
        int i3 = i;
        return freeProxyNode.copy(str, str2, i3, j2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPingMs() {
        return this.pingMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExitIp() {
        return this.exitIp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    public final FreeProxyNode copy(String type, String host, int port, long pingMs, String source, String exitIp, String country) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(exitIp, "exitIp");
        Intrinsics.checkNotNullParameter(country, "country");
        return new FreeProxyNode(type, host, port, pingMs, source, exitIp, country);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeProxyNode)) {
            return false;
        }
        FreeProxyNode freeProxyNode = (FreeProxyNode) other;
        return Intrinsics.areEqual(this.type, freeProxyNode.type) && Intrinsics.areEqual(this.host, freeProxyNode.host) && this.port == freeProxyNode.port && this.pingMs == freeProxyNode.pingMs && Intrinsics.areEqual(this.source, freeProxyNode.source) && Intrinsics.areEqual(this.exitIp, freeProxyNode.exitIp) && Intrinsics.areEqual(this.country, freeProxyNode.country);
    }

    public int hashCode() {
        return (((((((((((this.type.hashCode() * 31) + this.host.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + Long.hashCode(this.pingMs)) * 31) + this.source.hashCode()) * 31) + this.exitIp.hashCode()) * 31) + this.country.hashCode();
    }

    public String toString() {
        return "FreeProxyNode(type=" + this.type + ", host=" + this.host + ", port=" + this.port + ", pingMs=" + this.pingMs + ", source=" + this.source + ", exitIp=" + this.exitIp + ", country=" + this.country + ")";
    }

    public FreeProxyNode(String type, String host, int port, long pingMs, String source, String exitIp, String country) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(exitIp, "exitIp");
        Intrinsics.checkNotNullParameter(country, "country");
        this.type = type;
        this.host = host;
        this.port = port;
        this.pingMs = pingMs;
        this.source = source;
        this.exitIp = exitIp;
        this.country = country;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FreeProxyNode(String str, String str2, int i, long j, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        str4 = (i2 & 32) != 0 ? "" : str4;
        if ((i2 & 64) == 0) {
            str6 = str5;
        } else {
            str6 = "";
        }
        this(str, str2, i, j, str3, str4, str6);
    }

    public final String getType() {
        return this.type;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final long getPingMs() {
        return this.pingMs;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getExitIp() {
        return this.exitIp;
    }

    public final String getCountry() {
        return this.country;
    }
}
