package com.universalbrowser.app.util;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Environment;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppUpdater.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002!\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0005J\u0018\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0016\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/universalbrowser/app/util/AppUpdater;", "", "<init>", "()V", "UPDATE_REPO", "", "RELEASE_API", "currentVersion", "context", "Landroid/content/Context;", "baseVersion", "version", "compareVersions", "", "a", "b", "check", "Lcom/universalbrowser/app/util/AppUpdater$CheckResult;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadAndInstall", "", "activity", "Landroid/app/Activity;", "release", "Lcom/universalbrowser/app/util/AppUpdater$Release;", "openReleasePage", "pageUrl", "installApk", "uri", "Landroid/net/Uri;", "fileProviderUri", "file", "Ljava/io/File;", "Release", "CheckResult", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppUpdater {
    public static final int $stable = 0;
    public static final AppUpdater INSTANCE = new AppUpdater();
    private static final String RELEASE_API = "https://api.github.com/repos/krrish-1-0/rabbit-browser-updates/releases/latest";
    private static final String UPDATE_REPO = "krrish-1-0/rabbit-browser-updates";

    private AppUpdater() {
    }

    /* JADX INFO: compiled from: AppUpdater.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/universalbrowser/app/util/AppUpdater$Release;", "", "version", "", "notes", "apkUrl", "pageUrl", "assetName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "getNotes", "getApkUrl", "getPageUrl", "getAssetName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Release {
        public static final int $stable = 0;
        private final String apkUrl;
        private final String assetName;
        private final String notes;
        private final String pageUrl;
        private final String version;

        public static /* synthetic */ Release copy$default(Release release, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = release.version;
            }
            if ((i & 2) != 0) {
                str2 = release.notes;
            }
            if ((i & 4) != 0) {
                str3 = release.apkUrl;
            }
            if ((i & 8) != 0) {
                str4 = release.pageUrl;
            }
            if ((i & 16) != 0) {
                str5 = release.assetName;
            }
            String str6 = str5;
            String str7 = str3;
            return release.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNotes() {
            return this.notes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getApkUrl() {
            return this.apkUrl;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPageUrl() {
            return this.pageUrl;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAssetName() {
            return this.assetName;
        }

        public final Release copy(String version, String notes, String apkUrl, String pageUrl, String assetName) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            return new Release(version, notes, apkUrl, pageUrl, assetName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Release)) {
                return false;
            }
            Release release = (Release) other;
            return Intrinsics.areEqual(this.version, release.version) && Intrinsics.areEqual(this.notes, release.notes) && Intrinsics.areEqual(this.apkUrl, release.apkUrl) && Intrinsics.areEqual(this.pageUrl, release.pageUrl) && Intrinsics.areEqual(this.assetName, release.assetName);
        }

        public int hashCode() {
            return (((((((this.version.hashCode() * 31) + this.notes.hashCode()) * 31) + (this.apkUrl == null ? 0 : this.apkUrl.hashCode())) * 31) + this.pageUrl.hashCode()) * 31) + this.assetName.hashCode();
        }

        public String toString() {
            return "Release(version=" + this.version + ", notes=" + this.notes + ", apkUrl=" + this.apkUrl + ", pageUrl=" + this.pageUrl + ", assetName=" + this.assetName + ")";
        }

        public Release(String version, String notes, String apkUrl, String pageUrl, String assetName) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            this.version = version;
            this.notes = notes;
            this.apkUrl = apkUrl;
            this.pageUrl = pageUrl;
            this.assetName = assetName;
        }

        public final String getVersion() {
            return this.version;
        }

        public final String getNotes() {
            return this.notes;
        }

        public final String getApkUrl() {
            return this.apkUrl;
        }

        public final String getPageUrl() {
            return this.pageUrl;
        }

        public final String getAssetName() {
            return this.assetName;
        }
    }

    /* JADX INFO: compiled from: AppUpdater.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/universalbrowser/app/util/AppUpdater$CheckResult;", "", "<init>", "()V", "Available", "UpToDate", "Failed", "Lcom/universalbrowser/app/util/AppUpdater$CheckResult$Available;", "Lcom/universalbrowser/app/util/AppUpdater$CheckResult$Failed;", "Lcom/universalbrowser/app/util/AppUpdater$CheckResult$UpToDate;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class CheckResult {
        public static final int $stable = 0;

        public /* synthetic */ CheckResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: AppUpdater.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/universalbrowser/app/util/AppUpdater$CheckResult$Available;", "Lcom/universalbrowser/app/util/AppUpdater$CheckResult;", "release", "Lcom/universalbrowser/app/util/AppUpdater$Release;", "<init>", "(Lcom/universalbrowser/app/util/AppUpdater$Release;)V", "getRelease", "()Lcom/universalbrowser/app/util/AppUpdater$Release;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Available extends CheckResult {
            public static final int $stable = 0;
            private final Release release;

            public static /* synthetic */ Available copy$default(Available available, Release release, int i, Object obj) {
                if ((i & 1) != 0) {
                    release = available.release;
                }
                return available.copy(release);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Release getRelease() {
                return this.release;
            }

            public final Available copy(Release release) {
                Intrinsics.checkNotNullParameter(release, "release");
                return new Available(release);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Available) && Intrinsics.areEqual(this.release, ((Available) other).release);
            }

            public int hashCode() {
                return this.release.hashCode();
            }

            public String toString() {
                return "Available(release=" + this.release + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Available(Release release) {
                super(null);
                Intrinsics.checkNotNullParameter(release, "release");
                this.release = release;
            }

            public final Release getRelease() {
                return this.release;
            }
        }

        private CheckResult() {
        }

        /* JADX INFO: compiled from: AppUpdater.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/universalbrowser/app/util/AppUpdater$CheckResult$UpToDate;", "Lcom/universalbrowser/app/util/AppUpdater$CheckResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class UpToDate extends CheckResult {
            public static final int $stable = 0;
            public static final UpToDate INSTANCE = new UpToDate();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpToDate)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1344777576;
            }

            public String toString() {
                return "UpToDate";
            }

            private UpToDate() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppUpdater.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/universalbrowser/app/util/AppUpdater$CheckResult$Failed;", "Lcom/universalbrowser/app/util/AppUpdater$CheckResult;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Failed extends CheckResult {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.message;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Failed copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Failed(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.message, ((Failed) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Failed(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    public final String currentVersion(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            AppUpdater appUpdater = this;
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str == null) {
                str = "1.0.0";
            }
            obj = Result.constructor-impl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? "1.0.0" : obj);
    }

    public final String baseVersion(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        String string = StringsKt.trim(StringsKt.substringBefore$default(StringsKt.substringBefore$default(version, "-", (String) null, 2, (Object) null), "+", (String) null, 2, (Object) null)).toString();
        if (StringsKt.isBlank(string)) {
            string = "0.0.0";
        }
        return string;
    }

    public final int compareVersions(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Iterable iterableSplit$default = StringsKt.split$default(baseVersion(a), new String[]{"."}, false, 0, 6, (Object) null);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableSplit$default, 10));
        Iterator it = iterableSplit$default.iterator();
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        List left = (List) arrayList;
        Iterable iterableSplit$default2 = StringsKt.split$default(baseVersion(b), new String[]{"."}, false, 0, 6, (Object) null);
        Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableSplit$default2, 10));
        Iterator it2 = iterableSplit$default2.iterator();
        while (it2.hasNext()) {
            Integer intOrNull2 = StringsKt.toIntOrNull((String) it2.next());
            arrayList2.add(Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 0));
        }
        List right = (List) arrayList2;
        int index = 0;
        int iMax = Math.max(left.size(), Math.max(right.size(), 3));
        while (index < iMax) {
            int l = ((Number) (index >= 0 && index < left.size() ? left.get(index) : 0)).intValue();
            int r = ((Number) (index >= 0 && index < right.size() ? right.get(index) : 0)).intValue();
            if (l != r) {
                return l - r;
            }
            index++;
        }
        return 0;
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.util.AppUpdater$check$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppUpdater.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/universalbrowser/app/util/AppUpdater$CheckResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.util.AppUpdater$check$2", f = "AppUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CheckResult>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CheckResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            CheckResult.Failed failed;
            String apkUrl;
            String assetName;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HttpURLConnection connection = null;
                    try {
                        try {
                            URLConnection uRLConnectionOpenConnection = new URL(AppUpdater.RELEASE_API).openConnection();
                            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                            Context context = this.$context;
                            httpURLConnection.setConnectTimeout(15000);
                            httpURLConnection.setReadTimeout(15000);
                            httpURLConnection.setRequestProperty("User-Agent", "RabbitBrowser/" + AppUpdater.INSTANCE.currentVersion(context));
                            httpURLConnection.setRequestProperty("Accept", "application/vnd.github+json");
                            connection = httpURLConnection;
                            if (connection.getResponseCode() != 200) {
                                CheckResult.Failed failed2 = new CheckResult.Failed("Update server returned " + connection.getResponseCode());
                                connection.disconnect();
                                return failed2;
                            }
                            InputStream inputStream = connection.getInputStream();
                            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            try {
                                String body = TextStreamsKt.readText(bufferedReader);
                                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                                JSONObject json = new JSONObject(body);
                                String strOptString = json.optString("tag_name");
                                if (StringsKt.isBlank(strOptString)) {
                                    strOptString = json.optString("name");
                                }
                                Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                                String latest = StringsKt.trim(StringsKt.removePrefix(StringsKt.removePrefix(strOptString, "v"), "V")).toString();
                                if (StringsKt.isBlank(latest)) {
                                    CheckResult.Failed failed3 = new CheckResult.Failed("Release has no version tag");
                                    connection.disconnect();
                                    return failed3;
                                }
                                if (AppUpdater.INSTANCE.compareVersions(latest, AppUpdater.INSTANCE.currentVersion(this.$context)) <= 0) {
                                    CheckResult.UpToDate upToDate = CheckResult.UpToDate.INSTANCE;
                                    connection.disconnect();
                                    return upToDate;
                                }
                                JSONArray assets = json.optJSONArray("assets");
                                if (assets != null) {
                                    int index = 0;
                                    int length = assets.length();
                                    while (true) {
                                        if (index < length) {
                                            JSONObject asset = assets.getJSONObject(index);
                                            String name = asset.optString("name");
                                            Intrinsics.checkNotNull(name);
                                            if (StringsKt.endsWith(name, ".apk", true)) {
                                                String apkUrl2 = asset.optString("browser_download_url");
                                                apkUrl = apkUrl2;
                                                assetName = name;
                                            } else {
                                                index++;
                                            }
                                        } else {
                                            apkUrl = null;
                                            assetName = "";
                                        }
                                    }
                                } else {
                                    apkUrl = null;
                                    assetName = "";
                                }
                                String strOptString2 = json.optString("body");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                String strOptString3 = json.optString("html_url");
                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                failed = new CheckResult.Available(new Release(latest, strOptString2, apkUrl, strOptString3, assetName));
                                connection.disconnect();
                                return failed;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            if (0 != 0) {
                                connection.disconnect();
                            }
                            throw th3;
                        }
                    } catch (Exception error) {
                        String message = error.getMessage();
                        if (message == null) {
                            message = "Could not reach the update server";
                        }
                        failed = new CheckResult.Failed(message);
                        if (0 != 0) {
                        }
                        return failed;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object check(Context context, Continuation<? super CheckResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, null), continuation);
    }

    public final void downloadAndInstall(final Activity activity, Release release) {
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(release, "release");
        String url = release.getApkUrl();
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            openReleasePage(activity, release.getPageUrl());
            return;
        }
        if (!activity.getPackageManager().canRequestPackageInstalls()) {
            Toast.makeText(activity, "Allow Rabbit to install updates, then tap Update again", 1).show();
            try {
                Result.Companion companion = Result.Companion;
                AppUpdater appUpdater = this;
                activity.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + activity.getPackageName())));
                Result.constructor-impl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                return;
            }
        }
        String assetName = release.getAssetName();
        if (StringsKt.isBlank(assetName)) {
            assetName = "Rabbit-" + release.getVersion() + "-Android.apk";
        }
        String fileName = assetName;
        Object systemService = activity.getSystemService("download");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        final DownloadManager manager = (DownloadManager) systemService;
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url)).setTitle("Rabbit " + release.getVersion()).setDescription("Downloading the update…").setNotificationVisibility(1).setDestinationInExternalFilesDir(activity, Environment.DIRECTORY_DOWNLOADS, "updates/" + fileName).setAllowedOverMetered(true).setAllowedOverRoaming(true);
        try {
            Result.Companion companion3 = Result.Companion;
            AppUpdater appUpdater2 = this;
            obj = Result.constructor-impl(Long.valueOf(manager.enqueue(request)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            Toast.makeText(activity, "Download failed: " + th3.getMessage(), 1).show();
            return;
        }
        final long downloadId = ((Number) obj).longValue();
        Toast.makeText(activity, "Downloading Rabbit " + release.getVersion() + "…", 0).show();
        ContextCompat.registerReceiver(activity, new BroadcastReceiver() { // from class: com.universalbrowser.app.util.AppUpdater$downloadAndInstall$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Object obj2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (intent.getLongExtra("extra_download_id", -1L) != downloadId) {
                    return;
                }
                try {
                    Result.Companion companion5 = Result.Companion;
                    context.unregisterReceiver(this);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion6 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th4));
                }
                DownloadManager downloadManager = manager;
                long j = downloadId;
                try {
                    Result.Companion companion7 = Result.Companion;
                    AppUpdater$downloadAndInstall$receiver$1 appUpdater$downloadAndInstall$receiver$1 = this;
                    obj2 = Result.constructor-impl(downloadManager.getUriForDownloadedFile(j));
                } catch (Throwable th5) {
                    Result.Companion companion8 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th5));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                Uri uri = (Uri) obj2;
                if (uri != null) {
                    AppUpdater.INSTANCE.installApk(activity, uri);
                } else {
                    Toast.makeText(context, "Update download failed", 1).show();
                }
            }
        }, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
    }

    public final void openReleasePage(Activity activity, String pageUrl) {
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        String str = pageUrl;
        if (StringsKt.isBlank(str)) {
            str = "https://github.com/krrish-1-0/rabbit-browser-updates/releases";
        }
        String target = str;
        try {
            Result.Companion companion = Result.Companion;
            AppUpdater appUpdater = this;
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(target)));
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            Toast.makeText(activity, "Could not open the update page", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installApk(Activity activity, Uri uri) {
        Object obj;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(268435457);
        try {
            Result.Companion companion = Result.Companion;
            AppUpdater appUpdater = this;
            activity.startActivity(intent);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            Toast.makeText(activity, "Allow Rabbit to install unknown apps, then tap Update again", 1).show();
        }
    }

    public final Uri fileProviderUri(Context context, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }
}
