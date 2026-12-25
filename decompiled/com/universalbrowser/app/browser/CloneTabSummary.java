package com.universalbrowser.app.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/universalbrowser/app/browser/CloneTabSummary;", "", "tabId", "", "cloneId", "name", "themeColor", "iconUrl", "isActive", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getTabId", "()Ljava/lang/String;", "getCloneId", "getName", "getThemeColor", "getIconUrl", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CloneTabSummary {
    public static final int $stable = 0;
    private final String cloneId;
    private final String iconUrl;
    private final boolean isActive;
    private final String name;
    private final String tabId;
    private final String themeColor;

    public static /* synthetic */ CloneTabSummary copy$default(CloneTabSummary cloneTabSummary, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloneTabSummary.tabId;
        }
        if ((i & 2) != 0) {
            str2 = cloneTabSummary.cloneId;
        }
        if ((i & 4) != 0) {
            str3 = cloneTabSummary.name;
        }
        if ((i & 8) != 0) {
            str4 = cloneTabSummary.themeColor;
        }
        if ((i & 16) != 0) {
            str5 = cloneTabSummary.iconUrl;
        }
        if ((i & 32) != 0) {
            z = cloneTabSummary.isActive;
        }
        String str6 = str5;
        boolean z2 = z;
        return cloneTabSummary.copy(str, str2, str3, str4, str6, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTabId() {
        return this.tabId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCloneId() {
        return this.cloneId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThemeColor() {
        return this.themeColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final CloneTabSummary copy(String tabId, String cloneId, String name, String themeColor, String iconUrl, boolean isActive) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(cloneId, "cloneId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        return new CloneTabSummary(tabId, cloneId, name, themeColor, iconUrl, isActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloneTabSummary)) {
            return false;
        }
        CloneTabSummary cloneTabSummary = (CloneTabSummary) other;
        return Intrinsics.areEqual(this.tabId, cloneTabSummary.tabId) && Intrinsics.areEqual(this.cloneId, cloneTabSummary.cloneId) && Intrinsics.areEqual(this.name, cloneTabSummary.name) && Intrinsics.areEqual(this.themeColor, cloneTabSummary.themeColor) && Intrinsics.areEqual(this.iconUrl, cloneTabSummary.iconUrl) && this.isActive == cloneTabSummary.isActive;
    }

    public int hashCode() {
        return (((((((((this.tabId.hashCode() * 31) + this.cloneId.hashCode()) * 31) + this.name.hashCode()) * 31) + this.themeColor.hashCode()) * 31) + this.iconUrl.hashCode()) * 31) + Boolean.hashCode(this.isActive);
    }

    public String toString() {
        return "CloneTabSummary(tabId=" + this.tabId + ", cloneId=" + this.cloneId + ", name=" + this.name + ", themeColor=" + this.themeColor + ", iconUrl=" + this.iconUrl + ", isActive=" + this.isActive + ")";
    }

    public CloneTabSummary(String tabId, String cloneId, String name, String themeColor, String iconUrl, boolean isActive) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(cloneId, "cloneId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.tabId = tabId;
        this.cloneId = cloneId;
        this.name = name;
        this.themeColor = themeColor;
        this.iconUrl = iconUrl;
        this.isActive = isActive;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getCloneId() {
        return this.cloneId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getThemeColor() {
        return this.themeColor;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final boolean isActive() {
        return this.isActive;
    }
}
