package com.universalbrowser.app.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RabbitStorage.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005J*\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005J2\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J2\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J \u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/universalbrowser/app/util/RabbitStorage;", "", "<init>", "()V", "ROOT_FOLDER", "", "workingDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "kind", "Lcom/universalbrowser/app/util/RabbitMediaKind;", "playlistName", "publicRelativeDir", "publish", "source", "publishViaMediaStore", "mime", "publishLegacy", "uniqueDisplayName", "relative", "name", "guessMime", "fileName", "sanitize", "raw", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitStorage {
    public static final int $stable = 0;
    public static final RabbitStorage INSTANCE = new RabbitStorage();
    public static final String ROOT_FOLDER = "RabbitBrowser";

    private RabbitStorage() {
    }

    public static /* synthetic */ File workingDir$default(RabbitStorage rabbitStorage, Context context, RabbitMediaKind rabbitMediaKind, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return rabbitStorage.workingDir(context, rabbitMediaKind, str);
    }

    public final File workingDir(Context context, RabbitMediaKind kind, String playlistName) {
        File dir;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kind, "kind");
        File base = context.getExternalFilesDir(null);
        if (base == null) {
            base = context.getFilesDir();
        }
        String str = playlistName;
        if (!(str == null || StringsKt.isBlank(str))) {
            dir = new File(base, "RabbitBrowser/Playlists/" + sanitize(playlistName));
        } else {
            dir = new File(base, "RabbitBrowser/" + kind.getFolder());
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    public static /* synthetic */ String publicRelativeDir$default(RabbitStorage rabbitStorage, RabbitMediaKind rabbitMediaKind, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return rabbitStorage.publicRelativeDir(rabbitMediaKind, str);
    }

    public final String publicRelativeDir(RabbitMediaKind kind, String playlistName) {
        String tail;
        Intrinsics.checkNotNullParameter(kind, "kind");
        String str = playlistName;
        if (str == null || StringsKt.isBlank(str)) {
            tail = kind.getFolder();
        } else {
            tail = "Playlists/" + sanitize(playlistName);
        }
        return Environment.DIRECTORY_DOWNLOADS + "/RabbitBrowser/" + tail;
    }

    public static /* synthetic */ String publish$default(RabbitStorage rabbitStorage, Context context, File file, RabbitMediaKind rabbitMediaKind, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        return rabbitStorage.publish(context, file, rabbitMediaKind, str);
    }

    public final String publish(Context context, File source, RabbitMediaKind kind, String playlistName) {
        File source2;
        Throwable th;
        Object obj;
        String strPublishLegacy;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (!source.exists()) {
            String absolutePath = source.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        String name = source.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String mime = guessMime(name);
        try {
            Result.Companion companion = Result.Companion;
            RabbitStorage rabbitStorage = this;
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    source2 = source;
                    strPublishLegacy = rabbitStorage.publishViaMediaStore(context, source2, kind, playlistName, mime);
                } else {
                    source2 = source;
                    strPublishLegacy = rabbitStorage.publishLegacy(context, source2, kind, playlistName, mime);
                }
                obj = Result.constructor-impl(strPublishLegacy);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th3) {
            source2 = source;
            th = th3;
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            String absolutePath2 = source2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            obj = absolutePath2;
        }
        return (String) obj;
    }

    private final String publishViaMediaStore(Context context, File source, RabbitMediaKind kind, String playlistName, String mime) throws FileNotFoundException {
        String folder;
        Throwable th;
        Throwable th2;
        ContentResolver resolver = context.getContentResolver();
        String relative = publicRelativeDir(kind, playlistName) + "/";
        String name = source.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String displayName = uniqueDisplayName(context, relative, name);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", displayName);
        contentValues.put("mime_type", mime);
        contentValues.put("relative_path", relative);
        contentValues.put("is_pending", (Integer) 1);
        Uri uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uri == null) {
            String absolutePath = source.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        OutputStream outputStreamOpenOutputStream = resolver.openOutputStream(uri);
        if (outputStreamOpenOutputStream != null) {
            OutputStream outputStream = outputStreamOpenOutputStream;
            try {
                OutputStream outputStream2 = outputStream;
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(source);
                        try {
                            try {
                                long jCopyTo$default = ByteStreamsKt.copyTo$default(fileInputStream, outputStream2, 0, 2, (Object) null);
                                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                                Long.valueOf(jCopyTo$default);
                                CloseableKt.closeFinally(outputStream, (Throwable) null);
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(fileInputStream, th2);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            throw th;
                        } catch (Throwable th7) {
                            CloseableKt.closeFinally(outputStream, th);
                            throw th7;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    th = th;
                    throw th;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        }
        contentValues.clear();
        contentValues.put("is_pending", (Integer) 0);
        resolver.update(uri, contentValues, null, null);
        String str = playlistName;
        if (str == null || StringsKt.isBlank(str)) {
            folder = kind.getFolder();
        } else {
            folder = "Playlists/" + sanitize(playlistName);
        }
        return "Downloads/RabbitBrowser/" + folder + "/" + displayName;
    }

    private final String publishLegacy(Context context, File source, RabbitMediaKind kind, String playlistName, String mime) {
        String folder;
        File publicRoot = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        String str = playlistName;
        if (str == null || StringsKt.isBlank(str)) {
            folder = kind.getFolder();
        } else {
            folder = "Playlists/" + sanitize(playlistName);
        }
        File dir = new File(publicRoot, "RabbitBrowser/" + folder);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, source.getName());
        int counter = 1;
        while (file.exists()) {
            String name = source.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String base = StringsKt.substringBeforeLast$default(name, '.', (String) null, 2, (Object) null);
            String name2 = source.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            String suffix = "";
            String ext = StringsKt.substringAfterLast(name2, '.', "");
            if (!StringsKt.isBlank(ext)) {
                suffix = "." + ext;
            }
            file = new File(dir, base + " (" + counter + ")" + suffix);
            counter++;
        }
        try {
            Result.Companion companion = Result.Companion;
            RabbitStorage rabbitStorage = this;
            Result.constructor-impl(FilesKt.copyTo$default(source, file, false, 0, 4, (Object) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, new String[]{mime}, null);
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    private final String uniqueDisplayName(Context context, String relative, String name) {
        Object obj;
        Object obj2;
        boolean zMoveToFirst;
        boolean zMoveToFirst2;
        String[] projection = {"_display_name"};
        try {
            Result.Companion companion = Result.Companion;
            RabbitStorage rabbitStorage = this;
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Downloads.EXTERNAL_CONTENT_URI, projection, "relative_path=? AND _display_name=?", new String[]{relative, name}, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    zMoveToFirst2 = cursor.moveToFirst();
                    CloseableKt.closeFinally(cursor, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            } else {
                zMoveToFirst2 = false;
            }
            obj = Result.constructor-impl(Boolean.valueOf(zMoveToFirst2));
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        boolean exists = ((Boolean) obj).booleanValue();
        if (!exists) {
            return name;
        }
        String base = StringsKt.substringBeforeLast$default(name, '.', (String) null, 2, (Object) null);
        String ext = StringsKt.substringAfterLast(name, '.', "");
        int counter = 1;
        while (true) {
            String candidate = (StringsKt.isBlank(ext) ? new StringBuilder().append(base).append(" (").append(counter).append(")") : new StringBuilder().append(base).append(" (").append(counter).append(").").append(ext)).toString();
            try {
                Result.Companion companion3 = Result.Companion;
                RabbitStorage rabbitStorage2 = this;
                Cursor cursorQuery2 = context.getContentResolver().query(MediaStore.Downloads.EXTERNAL_CONTENT_URI, projection, "relative_path=? AND _display_name=?", new String[]{relative, candidate}, null);
                if (cursorQuery2 != null) {
                    Cursor cursor2 = cursorQuery2;
                    try {
                        zMoveToFirst = cursor2.moveToFirst();
                        CloseableKt.closeFinally(cursor2, (Throwable) null);
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(cursor2, th4);
                            throw th5;
                        }
                    }
                } else {
                    zMoveToFirst = false;
                }
                obj2 = Result.constructor-impl(Boolean.valueOf(zMoveToFirst));
            } catch (Throwable th6) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th6));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            boolean taken = ((Boolean) obj2).booleanValue();
            if (!taken) {
                return candidate;
            }
            counter++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00be A[ORIG_RETURN, RETURN] */
    public final String guessMime(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String lowerCase = StringsKt.substringAfterLast(fileName, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "apk":
                return "application/vnd.android.package-archive";
            case "m4a":
                return "audio/mp4";
            case "m4v":
                return "video/mp4";
            case "mkv":
                return "video/x-matroska";
            case "mp3":
                return "audio/mpeg";
            case "mp4":
                return "video/mp4";
            case "ogg":
                return "audio/ogg";
            case "pdf":
                return "application/pdf";
            case "wav":
                return "audio/wav";
            case "zip":
                return "application/zip";
            case "flac":
                return "audio/flac";
            case "opus":
                return "audio/ogg";
            case "webm":
                return "video/webm";
            default:
                return "application/octet-stream";
        }
    }

    public final String sanitize(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strTake = StringsKt.take(StringsKt.trim(new Regex("[\\\\/:*?\"<>|]").replace(raw, "_")).toString(), 80);
        if (StringsKt.isBlank(strTake)) {
            strTake = "RabbitItem";
        }
        return strTake;
    }
}
