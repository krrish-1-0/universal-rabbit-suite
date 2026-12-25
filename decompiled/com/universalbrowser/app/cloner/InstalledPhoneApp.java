package com.universalbrowser.app.cloner;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CloneEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/universalbrowser/app/cloner/InstalledPhoneApp;", "", "appName", "", "packageName", "icon", "Landroid/graphics/drawable/Drawable;", "hasWebApp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Z)V", "getAppName", "()Ljava/lang/String;", "getPackageName", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getHasWebApp", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InstalledPhoneApp {
    public static final int $stable = 8;
    private final String appName;
    private final boolean hasWebApp;
    private final Drawable icon;
    private final String packageName;

    public static /* synthetic */ InstalledPhoneApp copy$default(InstalledPhoneApp installedPhoneApp, String str, String str2, Drawable drawable, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = installedPhoneApp.appName;
        }
        if ((i & 2) != 0) {
            str2 = installedPhoneApp.packageName;
        }
        if ((i & 4) != 0) {
            drawable = installedPhoneApp.icon;
        }
        if ((i & 8) != 0) {
            z = installedPhoneApp.hasWebApp;
        }
        return installedPhoneApp.copy(str, str2, drawable, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasWebApp() {
        return this.hasWebApp;
    }

    public final InstalledPhoneApp copy(String appName, String packageName, Drawable icon, boolean hasWebApp) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new InstalledPhoneApp(appName, packageName, icon, hasWebApp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstalledPhoneApp)) {
            return false;
        }
        InstalledPhoneApp installedPhoneApp = (InstalledPhoneApp) other;
        return Intrinsics.areEqual(this.appName, installedPhoneApp.appName) && Intrinsics.areEqual(this.packageName, installedPhoneApp.packageName) && Intrinsics.areEqual(this.icon, installedPhoneApp.icon) && this.hasWebApp == installedPhoneApp.hasWebApp;
    }

    public int hashCode() {
        return (((((this.appName.hashCode() * 31) + this.packageName.hashCode()) * 31) + (this.icon == null ? 0 : this.icon.hashCode())) * 31) + Boolean.hashCode(this.hasWebApp);
    }

    public String toString() {
        return "InstalledPhoneApp(appName=" + this.appName + ", packageName=" + this.packageName + ", icon=" + this.icon + ", hasWebApp=" + this.hasWebApp + ")";
    }

    public InstalledPhoneApp(String appName, String packageName, Drawable icon, boolean hasWebApp) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.appName = appName;
        this.packageName = packageName;
        this.icon = icon;
        this.hasWebApp = hasWebApp;
    }

    public /* synthetic */ InstalledPhoneApp(String str, String str2, Drawable drawable, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, drawable, (i & 8) != 0 ? false : z);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final boolean getHasWebApp() {
        return this.hasWebApp;
    }
}
