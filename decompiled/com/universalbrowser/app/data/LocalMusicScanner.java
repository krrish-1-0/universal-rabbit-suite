package com.universalbrowser.app.data;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: LocalMusicScanner.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/universalbrowser/app/data/LocalMusicScanner;", "", "<init>", "()V", "scanPhoneAudio", "", "Lcom/universalbrowser/app/data/LocalAudioTrack;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalMusicScanner {
    public static final int $stable = 0;
    public static final LocalMusicScanner INSTANCE = new LocalMusicScanner();

    private LocalMusicScanner() {
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.data.LocalMusicScanner$scanPhoneAudio$2, reason: invalid class name */
    /* JADX INFO: compiled from: LocalMusicScanner.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/universalbrowser/app/data/LocalAudioTrack;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.data.LocalMusicScanner$scanPhoneAudio$2", f = "LocalMusicScanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<LocalAudioTrack>>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<LocalAudioTrack>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0091  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
        public final Object invokeSuspend(Object $result) {
            Unit unit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    List tracks = new ArrayList();
                    String[] projection = {"_id", "title", "artist", "duration", "mime_type"};
                    Context context = this.$context;
                    try {
                        Result.Companion companion = Result.Companion;
                        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, projection, "is_music != 0 OR mime_type LIKE 'audio/%'", null, "date_added DESC");
                        if (cursorQuery != null) {
                            Cursor cursor = cursorQuery;
                            try {
                                Cursor cursor2 = cursor;
                                int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
                                int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("title");
                                int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("artist");
                                int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("duration");
                                while (cursor2.moveToNext()) {
                                    long j = cursor2.getLong(columnIndexOrThrow);
                                    String string = cursor2.getString(columnIndexOrThrow2);
                                    if (string == null) {
                                        string = "Unknown Track";
                                    } else {
                                        if (StringsKt.isBlank(string)) {
                                            string = null;
                                        }
                                        if (string == null) {
                                            string = "Unknown Track";
                                        }
                                    }
                                    String str = string;
                                    String string2 = cursor2.getString(columnIndexOrThrow3);
                                    if (string2 == null) {
                                        string2 = "Phone Audio";
                                    } else {
                                        if (!((StringsKt.isBlank(string2) || Intrinsics.areEqual(string2, "<unknown>")) ? false : true)) {
                                            string2 = null;
                                        }
                                        if (string2 == null) {
                                            string2 = "Phone Audio";
                                        }
                                    }
                                    long j2 = cursor2.getLong(columnIndexOrThrow4);
                                    Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, j);
                                    Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                                    tracks.add(new LocalAudioTrack(j, str, string2, j2, uriWithAppendedId));
                                    columnIndexOrThrow = columnIndexOrThrow;
                                    columnIndexOrThrow2 = columnIndexOrThrow2;
                                    cursor2 = cursor2;
                                }
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(cursor, (Throwable) null);
                                unit = Unit.INSTANCE;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(cursor, th);
                                    throw th2;
                                }
                            }
                        } else {
                            unit = null;
                        }
                        Result.constructor-impl(unit);
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    return tracks;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object scanPhoneAudio(Context context, Continuation<? super List<LocalAudioTrack>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, null), continuation);
    }
}
