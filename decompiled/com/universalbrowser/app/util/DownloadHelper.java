package com.universalbrowser.app.util;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.webkit.URLUtil;
import android.widget.Toast;
import com.universalbrowser.app.data.DownloadRecord;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.mozilla.geckoview.WebResponse;

/* JADX INFO: compiled from: DownloadHelper.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ:\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007J&\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0002¨\u0006\u0016"}, d2 = {"Lcom/universalbrowser/app/util/DownloadHelper;", "", "<init>", "()V", "enqueueDownload", "Lcom/universalbrowser/app/data/DownloadRecord;", "context", "Landroid/content/Context;", "response", "Lorg/mozilla/geckoview/WebResponse;", "enqueueDirectUrl", "url", "", "contentDisposition", "mimeType", "customFileName", "openSystemDownloads", "", "findHeaderIgnoreCase", "headers", "", "key", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DownloadHelper {
    public static final int $stable = 0;
    public static final DownloadHelper INSTANCE = new DownloadHelper();

    private DownloadHelper() {
    }

    public final DownloadRecord enqueueDownload(Context context, WebResponse response) {
        String strSubstringBefore$default;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        Map<String, String> map = response.headers;
        Intrinsics.checkNotNullExpressionValue(map, "headers");
        String contentDisposition = findHeaderIgnoreCase(map, "content-disposition");
        String strFindHeaderIgnoreCase = findHeaderIgnoreCase(map, "content-type");
        String mimeType = (strFindHeaderIgnoreCase == null || (strSubstringBefore$default = StringsKt.substringBefore$default(strFindHeaderIgnoreCase, ";", (String) null, 2, (Object) null)) == null || (string = StringsKt.trim(strSubstringBefore$default).toString()) == null) ? "*/*" : string;
        String str = response.uri;
        Intrinsics.checkNotNullExpressionValue(str, "uri");
        return enqueueDirectUrl$default(this, context, str, contentDisposition, mimeType, null, 16, null);
    }

    public static /* synthetic */ DownloadRecord enqueueDirectUrl$default(DownloadHelper downloadHelper, Context context, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = "*/*";
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        return downloadHelper.enqueueDirectUrl(context, str, str2, str3, str4);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008a A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b6 A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b9 A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c1 A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4 A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00eb A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ee A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0117 A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x011a A[Catch: Exception -> 0x01a2, TryCatch #4 {Exception -> 0x01a2, blocks: (B:11:0x0049, B:19:0x0062, B:21:0x008a, B:22:0x00a9, B:24:0x00b6, B:35:0x011c, B:25:0x00b9, B:27:0x00c1, B:28:0x00c4, B:30:0x00eb, B:31:0x00ee, B:33:0x0117, B:34:0x011a, B:18:0x005c), top: B:69:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01ac  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v6, types: [long] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r9v1, types: [long] */
    public final DownloadRecord enqueueDirectUrl(Context context, String url, String contentDisposition, String mimeType, String customFileName) {
        String strGuessFileName;
        int i;
        String localizedMessage;
        String string;
        String str;
        Set of;
        String lowerCase;
        Set of2;
        String lowerCase2;
        RabbitMediaKind rabbitMediaKind;
        String str2;
        DownloadManager downloadManager;
        ?? r14;
        ?? Enqueue = context;
        Intrinsics.checkNotNullParameter((Object) Enqueue, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        String string2 = StringsKt.trim(url).toString();
        if (!StringsKt.startsWith(string2, "http://", true) && !StringsKt.startsWith(string2, "https://", true)) {
            Toast.makeText((Context) Enqueue, "Enter a valid http:// or https:// direct file URL", 0).show();
            return null;
        }
        if (customFileName != null) {
            try {
                strGuessFileName = !StringsKt.isBlank(customFileName) ? customFileName : null;
                if (strGuessFileName == null) {
                    strGuessFileName = URLUtil.guessFileName(string2, contentDisposition, mimeType);
                }
                String str3 = strGuessFileName;
                Intrinsics.checkNotNull(str3);
                string = StringsKt.trim(new Regex("[\\\\/:*?\"<>|]").replace(str3, "_")).toString();
                if (StringsKt.isBlank(string)) {
                    string = "download_" + System.currentTimeMillis() + ".mp4";
                }
                str = string;
                if (StringsKt.startsWith$default(mimeType, "video/", false, 2, (Object) null)) {
                    rabbitMediaKind = RabbitMediaKind.VIDEO;
                } else if (StringsKt.startsWith$default(mimeType, "audio/", false, 2, (Object) null)) {
                    rabbitMediaKind = RabbitMediaKind.AUDIO;
                } else {
                    of = SetsKt.setOf(new String[]{"mp4", "m4v", "webm", "mkv", "mov"});
                    lowerCase = StringsKt.substringAfterLast(str, '.', "").toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (of.contains(lowerCase)) {
                        rabbitMediaKind = RabbitMediaKind.VIDEO;
                    } else {
                        of2 = SetsKt.setOf(new String[]{"mp3", "m4a", "opus", "ogg", "wav", "flac", "aac"});
                        lowerCase2 = StringsKt.substringAfterLast(str, '.', "").toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (of2.contains(lowerCase2)) {
                            rabbitMediaKind = RabbitMediaKind.AUDIO;
                        } else {
                            rabbitMediaKind = RabbitMediaKind.FILE;
                        }
                    }
                }
                str2 = "RabbitBrowser/" + rabbitMediaKind.getFolder();
                Object systemService = Enqueue.getSystemService("download");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                downloadManager = (DownloadManager) systemService;
                try {
                    try {
                        Enqueue = downloadManager.enqueue(enqueueDirectUrl$buildRequest(string2, mimeType, str, str2, Enqueue, true));
                        r14 = Enqueue;
                        Enqueue = context;
                    } catch (Exception e) {
                        e = e;
                        i = 1;
                        Enqueue = Enqueue;
                        localizedMessage = e.getLocalizedMessage();
                        if (localizedMessage == null) {
                            localizedMessage = "Unknown error";
                        }
                        Toast.makeText((Context) Enqueue, "Download failed: " + localizedMessage, i).show();
                        return null;
                    }
                } catch (Exception e2) {
                    Context context2 = context;
                    long jEnqueue = downloadManager.enqueue(enqueueDirectUrl$buildRequest(string2, mimeType, str, str2, context2, false));
                    Enqueue = context2;
                    r14 = jEnqueue;
                }
                Toast.makeText((Context) Enqueue, "Downloading " + str + "...", 0).show();
                i = 1;
                try {
                    try {
                        return new DownloadRecord(r14, str, string2, mimeType, 0L, 16, null);
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    Enqueue = Enqueue;
                }
            } catch (Exception e5) {
                e = e5;
                i = 1;
            }
        } else {
            strGuessFileName = URLUtil.guessFileName(string2, contentDisposition, mimeType);
            String str4 = strGuessFileName;
            Intrinsics.checkNotNull(str4);
            string = StringsKt.trim(new Regex("[\\\\/:*?\"<>|]").replace(str4, "_")).toString();
            if (StringsKt.isBlank(string)) {
                string = "download_" + System.currentTimeMillis() + ".mp4";
            }
            str = string;
            if (StringsKt.startsWith$default(mimeType, "video/", false, 2, (Object) null)) {
                rabbitMediaKind = RabbitMediaKind.VIDEO;
            } else if (StringsKt.startsWith$default(mimeType, "audio/", false, 2, (Object) null)) {
                rabbitMediaKind = RabbitMediaKind.AUDIO;
            } else {
                of = SetsKt.setOf(new String[]{"mp4", "m4v", "webm", "mkv", "mov"});
                lowerCase = StringsKt.substringAfterLast(str, '.', "").toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (of.contains(lowerCase)) {
                    rabbitMediaKind = RabbitMediaKind.VIDEO;
                } else {
                    of2 = SetsKt.setOf(new String[]{"mp3", "m4a", "opus", "ogg", "wav", "flac", "aac"});
                    lowerCase2 = StringsKt.substringAfterLast(str, '.', "").toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (of2.contains(lowerCase2)) {
                        rabbitMediaKind = RabbitMediaKind.AUDIO;
                    } else {
                        rabbitMediaKind = RabbitMediaKind.FILE;
                    }
                }
            }
            str2 = "RabbitBrowser/" + rabbitMediaKind.getFolder();
            Object systemService2 = Enqueue.getSystemService("download");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.DownloadManager");
            downloadManager = (DownloadManager) systemService2;
            Enqueue = downloadManager.enqueue(enqueueDirectUrl$buildRequest(string2, mimeType, str, str2, Enqueue, true));
            r14 = Enqueue;
            Enqueue = context;
            Toast.makeText((Context) Enqueue, "Downloading " + str + "...", 0).show();
            i = 1;
            return new DownloadRecord(r14, str, string2, mimeType, 0L, 16, null);
        }
        localizedMessage = e.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = "Unknown error";
        }
        Toast.makeText((Context) Enqueue, "Download failed: " + localizedMessage, i).show();
        return null;
    }

    private static final DownloadManager.Request enqueueDirectUrl$buildRequest(String trimmed, String $mimeType, String fileName, String relativeDir, Context $context, boolean usePublicDir) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(trimmed));
        request.addRequestHeader("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        if (!StringsKt.isBlank($mimeType) && !Intrinsics.areEqual($mimeType, "*/*")) {
            request.setMimeType($mimeType);
        }
        request.setTitle(fileName);
        request.setDescription("Downloading with Universal Rabbit");
        request.setNotificationVisibility(1);
        if (usePublicDir) {
            try {
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, relativeDir + "/" + fileName);
            } catch (Exception e) {
                request.setDestinationInExternalFilesDir($context, Environment.DIRECTORY_DOWNLOADS, fileName);
            }
        } else {
            request.setDestinationInExternalFilesDir($context, Environment.DIRECTORY_DOWNLOADS, fileName);
        }
        request.setAllowedOverMetered(true);
        request.setAllowedOverRoaming(true);
        return request;
    }

    public final void openSystemDownloads(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.VIEW_DOWNLOADS");
        intent.setFlags(268435456);
        try {
            Result.Companion companion = Result.Companion;
            DownloadHelper downloadHelper = this;
            context.startActivity(intent);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            Toast.makeText(context, "No Downloads viewer app found", 0).show();
        }
    }

    private final String findHeaderIgnoreCase(Map<String, String> headers, String key) {
        Object next;
        Iterator it = headers.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals((String) ((Map.Entry) next).getKey(), key, true));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (String) entry.getValue();
        }
        return null;
    }
}
