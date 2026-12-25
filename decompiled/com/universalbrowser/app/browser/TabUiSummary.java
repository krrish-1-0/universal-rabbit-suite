package com.universalbrowser.app.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\nHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006\""}, d2 = {"Lcom/universalbrowser/app/browser/TabUiSummary;", "", "id", "", "title", "url", "isPrivate", "", "isLoading", "blockedCount", "", "cloneId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUrl", "()Z", "getBlockedCount", "()I", "getCloneId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TabUiSummary {
    public static final int $stable = 0;
    private final int blockedCount;
    private final String cloneId;
    private final String id;
    private final boolean isLoading;
    private final boolean isPrivate;
    private final String title;
    private final String url;

    public static /* synthetic */ TabUiSummary copy$default(TabUiSummary tabUiSummary, String str, String str2, String str3, boolean z, boolean z2, int i, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tabUiSummary.id;
        }
        if ((i2 & 2) != 0) {
            str2 = tabUiSummary.title;
        }
        if ((i2 & 4) != 0) {
            str3 = tabUiSummary.url;
        }
        if ((i2 & 8) != 0) {
            z = tabUiSummary.isPrivate;
        }
        if ((i2 & 16) != 0) {
            z2 = tabUiSummary.isLoading;
        }
        if ((i2 & 32) != 0) {
            i = tabUiSummary.blockedCount;
        }
        if ((i2 & 64) != 0) {
            str4 = tabUiSummary.cloneId;
        }
        int i3 = i;
        String str5 = str4;
        boolean z3 = z2;
        String str6 = str3;
        return tabUiSummary.copy(str, str2, str6, z, z3, i3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsPrivate() {
        return this.isPrivate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBlockedCount() {
        return this.blockedCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCloneId() {
        return this.cloneId;
    }

    public final TabUiSummary copy(String id, String title, String url, boolean isPrivate, boolean isLoading, int blockedCount, String cloneId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        return new TabUiSummary(id, title, url, isPrivate, isLoading, blockedCount, cloneId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabUiSummary)) {
            return false;
        }
        TabUiSummary tabUiSummary = (TabUiSummary) other;
        return Intrinsics.areEqual(this.id, tabUiSummary.id) && Intrinsics.areEqual(this.title, tabUiSummary.title) && Intrinsics.areEqual(this.url, tabUiSummary.url) && this.isPrivate == tabUiSummary.isPrivate && this.isLoading == tabUiSummary.isLoading && this.blockedCount == tabUiSummary.blockedCount && Intrinsics.areEqual(this.cloneId, tabUiSummary.cloneId);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31) + Boolean.hashCode(this.isPrivate)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Integer.hashCode(this.blockedCount)) * 31) + (this.cloneId == null ? 0 : this.cloneId.hashCode());
    }

    public String toString() {
        return "TabUiSummary(id=" + this.id + ", title=" + this.title + ", url=" + this.url + ", isPrivate=" + this.isPrivate + ", isLoading=" + this.isLoading + ", blockedCount=" + this.blockedCount + ", cloneId=" + this.cloneId + ")";
    }

    public TabUiSummary(String id, String title, String url, boolean isPrivate, boolean isLoading, int blockedCount, String cloneId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        this.id = id;
        this.title = title;
        this.url = url;
        this.isPrivate = isPrivate;
        this.isLoading = isLoading;
        this.blockedCount = blockedCount;
        this.cloneId = cloneId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TabUiSummary(String str, String str2, String str3, boolean z, boolean z2, int i, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        if ((i2 & 64) == 0) {
            str5 = str4;
        } else {
            str5 = null;
        }
        this(str, str2, str3, z, z2, i, str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final int getBlockedCount() {
        return this.blockedCount;
    }

    public final String getCloneId() {
        return this.cloneId;
    }
}
