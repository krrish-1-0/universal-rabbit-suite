package com.universalbrowser.app.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StatsStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/universalbrowser/app/data/PrivacyStats;", "", "totalTrackersBlocked", "", "totalHttpsUpgrades", "<init>", "(JJ)V", "getTotalTrackersBlocked", "()J", "getTotalHttpsUpgrades", "estimatedDataSavedMb", "", "getEstimatedDataSavedMb", "()D", "estimatedTimeSavedSeconds", "getEstimatedTimeSavedSeconds", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PrivacyStats {
    public static final int $stable = 0;
    private final long totalHttpsUpgrades;
    private final long totalTrackersBlocked;

    public PrivacyStats() {
        this(0L, 0L, 3, null);
    }

    public static /* synthetic */ PrivacyStats copy$default(PrivacyStats privacyStats, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = privacyStats.totalTrackersBlocked;
        }
        if ((i & 2) != 0) {
            j2 = privacyStats.totalHttpsUpgrades;
        }
        return privacyStats.copy(j, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTotalTrackersBlocked() {
        return this.totalTrackersBlocked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTotalHttpsUpgrades() {
        return this.totalHttpsUpgrades;
    }

    public final PrivacyStats copy(long totalTrackersBlocked, long totalHttpsUpgrades) {
        return new PrivacyStats(totalTrackersBlocked, totalHttpsUpgrades);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyStats)) {
            return false;
        }
        PrivacyStats privacyStats = (PrivacyStats) other;
        return this.totalTrackersBlocked == privacyStats.totalTrackersBlocked && this.totalHttpsUpgrades == privacyStats.totalHttpsUpgrades;
    }

    public int hashCode() {
        return (Long.hashCode(this.totalTrackersBlocked) * 31) + Long.hashCode(this.totalHttpsUpgrades);
    }

    public String toString() {
        return "PrivacyStats(totalTrackersBlocked=" + this.totalTrackersBlocked + ", totalHttpsUpgrades=" + this.totalHttpsUpgrades + ")";
    }

    public PrivacyStats(long totalTrackersBlocked, long totalHttpsUpgrades) {
        this.totalTrackersBlocked = totalTrackersBlocked;
        this.totalHttpsUpgrades = totalHttpsUpgrades;
    }

    public /* synthetic */ PrivacyStats(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2);
    }

    public final long getTotalTrackersBlocked() {
        return this.totalTrackersBlocked;
    }

    public final long getTotalHttpsUpgrades() {
        return this.totalHttpsUpgrades;
    }

    public final double getEstimatedDataSavedMb() {
        return this.totalTrackersBlocked * 0.12d;
    }

    public final long getEstimatedTimeSavedSeconds() {
        return this.totalTrackersBlocked / 20;
    }
}
