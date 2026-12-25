package com.universalbrowser.app.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.universalbrowser.app.R;
import com.yausername.youtubedl_android.YoutubeDL;
import com.yausername.youtubedl_android.YoutubeDLRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MediaDownloadEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0012J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0012J\u000e\u0010\"\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0012J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0012J\u000e\u0010$\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0012J\u000e\u0010%\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0012J\u0006\u0010&\u001a\u00020\u0012J\u0010\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010\u0014\u001a\u00020\u0012J\"\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010+\u001a\u00020,H\u0002J\"\u0010-\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010+\u001a\u00020,H\u0002J$\u0010.\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00122\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b00H\u0002J\u0018\u00101\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/universalbrowser/app/util/MediaDownloadEngine;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "_tasks", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/universalbrowser/app/util/MediaDownloadTask;", "tasks", "Lkotlinx/coroutines/flow/StateFlow;", "getTasks", "()Lkotlinx/coroutines/flow/StateFlow;", "runningIds", "", "", "start", "url", "title", "kind", "Lcom/universalbrowser/app/util/RabbitMediaKind;", "playlistName", "startAtSeconds", "", "thumbnailUrl", "startPlaylist", "", "entries", "Lcom/universalbrowser/app/util/PlaylistImportEntry;", "pause", "id", "resume", "cancel", "retry", "remove", "ytDlpVersion", "importPlaylist", "Lcom/universalbrowser/app/util/PlaylistImportResult;", "runTask", "task", "continuePartial", "", "downloadBlocking", "update", "transform", "Lkotlin/Function1;", "notifyDone", "formatEta", "seconds", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MediaDownloadEngine {
    private final MutableStateFlow<List<MediaDownloadTask>> _tasks;
    private final Context context;
    private final Set<String> runningIds;
    private final CoroutineScope scope;
    private final StateFlow<List<MediaDownloadTask>> tasks;
    public static final int $stable = 8;
    private static final Regex SPEED_RE = new Regex("at\\s+([0-9.]+\\s*[KMG]i?B/s)", RegexOption.IGNORE_CASE);

    public MediaDownloadEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this._tasks = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.tasks = FlowKt.asStateFlow(this._tasks);
        this.runningIds = new LinkedHashSet();
    }

    public final StateFlow<List<MediaDownloadTask>> getTasks() {
        return this.tasks;
    }

    public final String start(String url, String title, RabbitMediaKind kind, String playlistName, long startAtSeconds, String thumbnailUrl) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        String str = title;
        if (StringsKt.isBlank(str)) {
            str = url;
        }
        MediaDownloadTask task = new MediaDownloadTask(null, str, url, kind, playlistName, 0, null, null, MediaDownloadStatus.QUEUED, null, thumbnailUrl, null, 2785, null);
        this._tasks.setValue(CollectionsKt.plus(CollectionsKt.listOf(task), (Iterable) this._tasks.getValue()));
        runTask$default(this, task, startAtSeconds, false, 4, null);
        return task.getId();
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.util.MediaDownloadEngine$startPlaylist$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaDownloadEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.util.MediaDownloadEngine$startPlaylist$1", f = "MediaDownloadEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C00211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cleanName;
        final /* synthetic */ List<PlaylistImportEntry> $entries;
        final /* synthetic */ RabbitMediaKind $kind;
        int label;
        final /* synthetic */ MediaDownloadEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00211(List<PlaylistImportEntry> list, RabbitMediaKind rabbitMediaKind, String str, MediaDownloadEngine mediaDownloadEngine, Continuation<? super C00211> continuation) {
            super(2, continuation);
            this.$entries = list;
            this.$kind = rabbitMediaKind;
            this.$cleanName = str;
            this.this$0 = mediaDownloadEngine;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00211(this.$entries, this.$kind, this.$cleanName, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Iterable<PlaylistImportEntry> iterable = this.$entries;
                    RabbitMediaKind rabbitMediaKind = this.$kind;
                    String str = this.$cleanName;
                    MediaDownloadEngine mediaDownloadEngine = this.this$0;
                    for (PlaylistImportEntry playlistImportEntry : iterable) {
                        String title = playlistImportEntry.getTitle();
                        if (StringsKt.isBlank(title)) {
                            title = playlistImportEntry.getUrl();
                        }
                        MediaDownloadEngine mediaDownloadEngine2 = mediaDownloadEngine;
                        MediaDownloadTask mediaDownloadTask = new MediaDownloadTask(null, title, playlistImportEntry.getUrl(), rabbitMediaKind, str, 0, null, null, MediaDownloadStatus.QUEUED, null, playlistImportEntry.getThumbnailUrl(), null, 2785, null);
                        mediaDownloadEngine2._tasks.setValue(CollectionsKt.plus(CollectionsKt.listOf(mediaDownloadTask), (Iterable) mediaDownloadEngine2._tasks.getValue()));
                        MediaDownloadEngine.downloadBlocking$default(mediaDownloadEngine2, mediaDownloadTask, 0L, false, 4, null);
                        mediaDownloadEngine = mediaDownloadEngine2;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void startPlaylist(String title, List<PlaylistImportEntry> entries, RabbitMediaKind kind) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(kind, "kind");
        String cleanName = RabbitStorage.INSTANCE.sanitize(title);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C00211(entries, kind, cleanName, this, null), 3, (Object) null);
    }

    public final void pause(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            Result.Companion companion = Result.Companion;
            MediaDownloadEngine mediaDownloadEngine = this;
            Result.constructor-impl(Boolean.valueOf(YoutubeDL.getInstance().destroyProcessById(id)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        update(id, new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MediaDownloadEngine.pause$lambda$1((MediaDownloadTask) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaDownloadTask pause$lambda$1(MediaDownloadTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MediaDownloadTask.copy$default(it, null, null, null, null, null, 0, "", "", MediaDownloadStatus.PAUSED, null, null, null, 3647, null);
    }

    public final void resume(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator it = ((Iterable) this._tasks.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((MediaDownloadTask) next).getId(), id));
        MediaDownloadTask task = (MediaDownloadTask) next;
        if (task == null || task.getStatus() == MediaDownloadStatus.RUNNING) {
            return;
        }
        runTask(MediaDownloadTask.copy$default(task, null, null, null, null, null, 0, null, null, MediaDownloadStatus.RUNNING, null, null, null, 3839, null), 0L, true);
    }

    public final void cancel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            Result.Companion companion = Result.Companion;
            MediaDownloadEngine mediaDownloadEngine = this;
            Result.constructor-impl(Boolean.valueOf(YoutubeDL.getInstance().destroyProcessById(id)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        update(id, new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return MediaDownloadEngine.cancel$lambda$1((MediaDownloadTask) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaDownloadTask cancel$lambda$1(MediaDownloadTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MediaDownloadTask.copy$default(it, null, null, null, null, null, 0, "", "", MediaDownloadStatus.CANCELLED, null, null, null, 3647, null);
    }

    public final void retry(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator it = ((Iterable) this._tasks.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((MediaDownloadTask) next).getId(), id));
        MediaDownloadTask task = (MediaDownloadTask) next;
        if (task == null) {
            return;
        }
        runTask(MediaDownloadTask.copy$default(task, null, null, null, null, null, 0, null, null, MediaDownloadStatus.RUNNING, null, null, null, 1759, null), 0L, true);
    }

    public final void remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            Result.Companion companion = Result.Companion;
            MediaDownloadEngine mediaDownloadEngine = this;
            Result.constructor-impl(Boolean.valueOf(YoutubeDL.getInstance().destroyProcessById(id)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        MutableStateFlow<List<MediaDownloadTask>> mutableStateFlow = this._tasks;
        Iterable iterable = (Iterable) this._tasks.getValue();
        Collection arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!Intrinsics.areEqual(((MediaDownloadTask) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        mutableStateFlow.setValue((List) arrayList);
    }

    public final String ytDlpVersion() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(YoutubeDL.getInstance().version(this.context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        return str == null ? "unavailable" : str;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0116  */
    public final PlaylistImportResult importPlaylist(String url) {
        Object obj;
        PlaylistImportResult playlistImportResult;
        String strOptString;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.Companion;
            MediaDownloadEngine mediaDownloadEngine = this;
            YoutubeDLRequest youtubeDLRequest = new YoutubeDLRequest(url);
            youtubeDLRequest.addOption("--flat-playlist");
            youtubeDLRequest.addOption("--dump-single-json");
            youtubeDLRequest.addOption("--no-warnings");
            youtubeDLRequest.addOption("--skip-download");
            JSONObject jSONObject = new JSONObject(YoutubeDL.execute$default(YoutubeDL.getInstance(), youtubeDLRequest, "import_" + UUID.randomUUID(), (Function3) null, 4, (Object) null).getOut());
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("entries");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            int i = 0;
            int length = jSONArrayOptJSONArray.length();
            while (i < length) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject == null) {
                    mediaDownloadEngine = mediaDownloadEngine;
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("title");
                    if (StringsKt.isBlank(strOptString2)) {
                        strOptString2 = jSONObjectOptJSONObject.optString("id");
                    }
                    String str = strOptString2;
                    String strOptString3 = jSONObjectOptJSONObject.optString("url");
                    String str2 = "";
                    if (StringsKt.isBlank(strOptString3)) {
                        String strOptString4 = jSONObjectOptJSONObject.optString("id");
                        Intrinsics.checkNotNull(strOptString4);
                        strOptString3 = !StringsKt.isBlank(strOptString4) ? "https://www.youtube.com/watch?v=" + strOptString4 : "";
                    }
                    String str3 = strOptString3;
                    Intrinsics.checkNotNull(str3);
                    if (!StringsKt.isBlank(str3)) {
                        String strOptString5 = jSONObjectOptJSONObject.optString("thumbnail");
                        if (StringsKt.isBlank(strOptString5)) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("thumbnails");
                            if (jSONArrayOptJSONArray2 != null) {
                                if (jSONArrayOptJSONArray2.length() <= 0) {
                                    strOptString = "";
                                } else {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(jSONArrayOptJSONArray2.length() - 1);
                                    strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("url") : null;
                                    if (strOptString == null) {
                                        strOptString = "";
                                    }
                                }
                                if (strOptString != null) {
                                    str2 = strOptString;
                                }
                            }
                            strOptString5 = str2;
                        }
                        String str4 = strOptString5;
                        Intrinsics.checkNotNull(str);
                        long jOptLong = jSONObjectOptJSONObject.optLong("duration", 0L);
                        Intrinsics.checkNotNull(str4);
                        listCreateListBuilder.add(new PlaylistImportEntry(str, str3, jOptLong, str4));
                    }
                }
                i++;
                mediaDownloadEngine = mediaDownloadEngine;
            }
            List listBuild = CollectionsKt.build(listCreateListBuilder);
            if (listBuild.isEmpty()) {
                playlistImportResult = null;
            } else {
                String strOptString6 = jSONObject.optString("title");
                if (StringsKt.isBlank(strOptString6)) {
                    strOptString6 = "Imported Playlist";
                }
                Intrinsics.checkNotNullExpressionValue(strOptString6, "ifBlank(...)");
                playlistImportResult = new PlaylistImportResult(strOptString6, listBuild);
            }
            obj = Result.constructor-impl(playlistImportResult);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (PlaylistImportResult) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.util.MediaDownloadEngine$runTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: MediaDownloadEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.util.MediaDownloadEngine$runTask$1", f = "MediaDownloadEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $continuePartial;
        final /* synthetic */ long $startAtSeconds;
        final /* synthetic */ MediaDownloadTask $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MediaDownloadTask mediaDownloadTask, long j, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$task = mediaDownloadTask;
            this.$startAtSeconds = j;
            this.$continuePartial = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaDownloadEngine.this.new AnonymousClass1(this.$task, this.$startAtSeconds, this.$continuePartial, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MediaDownloadEngine.this.downloadBlocking(this.$task, this.$startAtSeconds, this.$continuePartial);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    static /* synthetic */ void runTask$default(MediaDownloadEngine mediaDownloadEngine, MediaDownloadTask mediaDownloadTask, long j, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        mediaDownloadEngine.runTask(mediaDownloadTask, j, z);
    }

    private final void runTask(MediaDownloadTask task, long startAtSeconds, boolean continuePartial) {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(task, startAtSeconds, continuePartial, null), 3, (Object) null);
    }

    static /* synthetic */ void downloadBlocking$default(MediaDownloadEngine mediaDownloadEngine, MediaDownloadTask mediaDownloadTask, long j, boolean z, int i, Object obj) throws Throwable {
        if ((i & 4) != 0) {
            z = false;
        }
        mediaDownloadEngine.downloadBlocking(mediaDownloadTask, j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x028c  */
    /* JADX WARN: Code duplicated, block: B:105:0x029a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0307 A[Catch: all -> 0x034e, TryCatch #8 {all -> 0x034e, blocks: (B:108:0x02a3, B:111:0x02ba, B:125:0x02f4, B:126:0x0301, B:128:0x0307, B:132:0x031f, B:134:0x0323, B:136:0x0329, B:140:0x0337, B:83:0x022a, B:89:0x023b, B:91:0x0243, B:92:0x024c, B:104:0x0296, B:95:0x0267, B:98:0x0272, B:99:0x027b, B:102:0x028f), top: B:146:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0323 A[Catch: all -> 0x034e, TryCatch #8 {all -> 0x034e, blocks: (B:108:0x02a3, B:111:0x02ba, B:125:0x02f4, B:126:0x0301, B:128:0x0307, B:132:0x031f, B:134:0x0323, B:136:0x0329, B:140:0x0337, B:83:0x022a, B:89:0x023b, B:91:0x0243, B:92:0x024c, B:104:0x0296, B:95:0x0267, B:98:0x0272, B:99:0x027b, B:102:0x028f), top: B:146:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0328  */
    /* JADX WARN: Code duplicated, block: B:138:0x032d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0337 A[Catch: all -> 0x034e, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x034e, blocks: (B:108:0x02a3, B:111:0x02ba, B:125:0x02f4, B:126:0x0301, B:128:0x0307, B:132:0x031f, B:134:0x0323, B:136:0x0329, B:140:0x0337, B:83:0x022a, B:89:0x023b, B:91:0x0243, B:92:0x024c, B:104:0x0296, B:95:0x0267, B:98:0x0272, B:99:0x027b, B:102:0x028f), top: B:146:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f2 A[Catch: all -> 0x02e4, Exception -> 0x02e6, TRY_ENTER, TryCatch #8 {Exception -> 0x02e6, all -> 0x02e4, blocks: (B:38:0x0147, B:75:0x01f2, B:77:0x01fa, B:79:0x0208, B:81:0x0214), top: B:151:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01fa A[Catch: all -> 0x02e4, Exception -> 0x02e6, TryCatch #8 {Exception -> 0x02e6, all -> 0x02e4, blocks: (B:38:0x0147, B:75:0x01f2, B:77:0x01fa, B:79:0x0208, B:81:0x0214), top: B:151:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0208 A[Catch: all -> 0x02e4, Exception -> 0x02e6, TryCatch #8 {Exception -> 0x02e6, all -> 0x02e4, blocks: (B:38:0x0147, B:75:0x01f2, B:77:0x01fa, B:79:0x0208, B:81:0x0214), top: B:151:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0214 A[Catch: all -> 0x02e4, Exception -> 0x02e6, TRY_LEAVE, TryCatch #8 {Exception -> 0x02e6, all -> 0x02e4, blocks: (B:38:0x0147, B:75:0x01f2, B:77:0x01fa, B:79:0x0208, B:81:0x0214), top: B:151:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0230  */
    /* JADX WARN: Code duplicated, block: B:86:0x0232  */
    /* JADX WARN: Code duplicated, block: B:89:0x023b A[Catch: Exception -> 0x02e2, all -> 0x034e, TryCatch #8 {all -> 0x034e, blocks: (B:108:0x02a3, B:111:0x02ba, B:125:0x02f4, B:126:0x0301, B:128:0x0307, B:132:0x031f, B:134:0x0323, B:136:0x0329, B:140:0x0337, B:83:0x022a, B:89:0x023b, B:91:0x0243, B:92:0x024c, B:104:0x0296, B:95:0x0267, B:98:0x0272, B:99:0x027b, B:102:0x028f), top: B:146:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0241  */
    /* JADX WARN: Code duplicated, block: B:94:0x0265  */
    /* JADX WARN: Code duplicated, block: B:95:0x0267 A[Catch: Exception -> 0x02e2, all -> 0x034e, TryCatch #8 {all -> 0x034e, blocks: (B:108:0x02a3, B:111:0x02ba, B:125:0x02f4, B:126:0x0301, B:128:0x0307, B:132:0x031f, B:134:0x0323, B:136:0x0329, B:140:0x0337, B:83:0x022a, B:89:0x023b, B:91:0x0243, B:92:0x024c, B:104:0x0296, B:95:0x0267, B:98:0x0272, B:99:0x027b, B:102:0x028f), top: B:146:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0271  */
    /* JADX WARN: Code duplicated, block: B:98:0x0272 A[Catch: Exception -> 0x02e2, all -> 0x034e, TryCatch #8 {all -> 0x034e, blocks: (B:108:0x02a3, B:111:0x02ba, B:125:0x02f4, B:126:0x0301, B:128:0x0307, B:132:0x031f, B:134:0x0323, B:136:0x0329, B:140:0x0337, B:83:0x022a, B:89:0x023b, B:91:0x0243, B:92:0x024c, B:104:0x0296, B:95:0x0267, B:98:0x0272, B:99:0x027b, B:102:0x028f), top: B:146:0x0098 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v12, types: [com.universalbrowser.app.util.MediaDownloadTask] */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    public final void downloadBlocking(MediaDownloadTask task, long startAtSeconds, boolean continuePartial) throws Throwable {
        Set setEmptySet;
        final MediaDownloadTask mediaDownloadTask;
        MediaDownloadStatus mediaDownloadStatus;
        MediaDownloadTask mediaDownloadTask2;
        Iterator it;
        Object next;
        MediaDownloadTask mediaDownloadTask3;
        MediaDownloadStatus status;
        File[] fileArrListFiles;
        File file;
        ArrayList arrayList;
        int length;
        int i;
        Iterator it2;
        Object next2;
        long jLastModified;
        Object next3;
        long jLastModified2;
        File file2;
        YoutubeDLRequest youtubeDLRequest;
        File file3;
        boolean z;
        boolean z2;
        String name;
        Object next4;
        if (!this.runningIds.add(task.getId())) {
            return;
        }
        update(task.getId(), new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return MediaDownloadEngine.downloadBlocking$lambda$0((MediaDownloadTask) obj);
            }
        });
        File fileWorkingDir = RabbitStorage.INSTANCE.workingDir(this.context, task.getKind(), task.getPlaylistName());
        String strTake = StringsKt.take(RabbitStorage.INSTANCE.sanitize(task.getTitle()), 70);
        if (StringsKt.isBlank(strTake)) {
            strTake = "rabbit_" + System.currentTimeMillis();
        }
        String str = strTake;
        File[] fileArrListFiles2 = fileWorkingDir.listFiles();
        if (fileArrListFiles2 != 0) {
            ArrayList arrayList2 = new ArrayList(fileArrListFiles2.length);
            int length2 = fileArrListFiles2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                mediaDownloadTask = fileArrListFiles2[i2];
                arrayList2.add(mediaDownloadTask.getName());
            }
            setEmptySet = CollectionsKt.toSet(arrayList2);
        } else {
            setEmptySet = null;
        }
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        Set set = setEmptySet;
        try {
            try {
                YoutubeDLRequest youtubeDLRequest2 = new YoutubeDLRequest(task.getUrl());
                if (task.getKind() == RabbitMediaKind.AUDIO) {
                    try {
                        youtubeDLRequest2.addOption("-x");
                        youtubeDLRequest2.addOption("--audio-format", "mp3");
                        youtubeDLRequest2.addOption("--audio-quality", "0");
                    } catch (Exception e) {
                        e = e;
                        mediaDownloadTask = task;
                        mediaDownloadStatus = null;
                        it = ((Iterable) this._tasks.getValue()).iterator();
                        do {
                            if (it.hasNext()) {
                                next = mediaDownloadStatus;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((MediaDownloadTask) next).getId(), mediaDownloadTask.getId()));
                        mediaDownloadTask3 = (MediaDownloadTask) next;
                        if (mediaDownloadTask3 != null) {
                            status = mediaDownloadTask3.getStatus();
                        } else {
                            status = mediaDownloadStatus;
                        }
                        if (status == MediaDownloadStatus.CANCELLED) {
                            this.runningIds.remove(mediaDownloadTask.getId());
                            return;
                        }
                        update(mediaDownloadTask.getId(), new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj) {
                                return MediaDownloadEngine.downloadBlocking$lambda$11(e, (MediaDownloadTask) obj);
                            }
                        });
                        mediaDownloadTask2 = mediaDownloadTask;
                        this.runningIds.remove(mediaDownloadTask2.getId());
                    } catch (Throwable th) {
                        th = th;
                        mediaDownloadTask = task;
                        this.runningIds.remove(mediaDownloadTask.getId());
                        throw th;
                    }
                } else {
                    youtubeDLRequest2.addOption("-f", "bestvideo[ext=mp4]+bestaudio[ext=m4a]/bestvideo+bestaudio/best[ext=mp4]/best");
                    youtubeDLRequest2.addOption("--merge-output-format", "mp4");
                }
                String absolutePath = new File(fileWorkingDir, str + ".%(ext)s").getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                youtubeDLRequest2.addOption("-o", absolutePath);
                youtubeDLRequest2.addOption("--no-playlist");
                youtubeDLRequest2.addOption("--no-warnings");
                youtubeDLRequest2.addOption("--restrict-filenames");
                if (continuePartial) {
                    youtubeDLRequest2.addOption("--continue");
                }
                if (startAtSeconds > 0) {
                    youtubeDLRequest2.addOption("--download-sections", "*" + startAtSeconds + "-");
                }
                mediaDownloadTask = task;
                try {
                    YoutubeDL.getInstance().execute(youtubeDLRequest2, task.getId(), new Function3() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MediaDownloadEngine.downloadBlocking$lambda$3(this.f$0, mediaDownloadTask, ((Float) obj).floatValue(), ((Long) obj2).longValue(), (String) obj3);
                        }
                    });
                    File[] fileArrListFiles3 = fileWorkingDir.listFiles();
                    if (fileArrListFiles3 != null) {
                        try {
                            ArrayList arrayList3 = new ArrayList();
                            for (File file4 : fileArrListFiles3) {
                                if (file4.isFile() && !set.contains(file4.getName()) && file4.length() > 0) {
                                    arrayList3.add(file4);
                                }
                            }
                            Iterator it3 = arrayList3.iterator();
                            if (it3.hasNext()) {
                                next4 = it3.next();
                                if (it3.hasNext()) {
                                    long jLastModified3 = ((File) next4).lastModified();
                                    do {
                                        Object next5 = it3.next();
                                        long jLastModified4 = ((File) next5).lastModified();
                                        if (jLastModified3 < jLastModified4) {
                                            next4 = next5;
                                            jLastModified3 = jLastModified4;
                                        }
                                    } while (it3.hasNext());
                                }
                            } else {
                                next4 = null;
                            }
                            file = (File) next4;
                            if (file == null) {
                                fileArrListFiles = fileWorkingDir.listFiles();
                                if (fileArrListFiles != null) {
                                    arrayList = new ArrayList();
                                    length = fileArrListFiles.length;
                                    i = 0;
                                    while (i < length) {
                                        file2 = fileArrListFiles[i];
                                        if (file2.isFile()) {
                                            name = file2.getName();
                                            youtubeDLRequest = youtubeDLRequest2;
                                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                            file3 = fileWorkingDir;
                                            z = false;
                                            mediaDownloadStatus = null;
                                            try {
                                                if (StringsKt.startsWith$default(name, StringsKt.take(str, 40), false, 2, (Object) null)) {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    arrayList.add(file2);
                                                }
                                                i++;
                                                fileWorkingDir = file3;
                                                youtubeDLRequest2 = youtubeDLRequest;
                                            } catch (Exception e2) {
                                                e = e2;
                                                it = ((Iterable) this._tasks.getValue()).iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        next = mediaDownloadStatus;
                                                        break;
                                                    }
                                                    next = it.next();
                                                } while (!Intrinsics.areEqual(((MediaDownloadTask) next).getId(), mediaDownloadTask.getId()));
                                                mediaDownloadTask3 = (MediaDownloadTask) next;
                                                if (mediaDownloadTask3 != null) {
                                                    status = mediaDownloadTask3.getStatus();
                                                } else {
                                                    status = mediaDownloadStatus;
                                                }
                                                if (status == MediaDownloadStatus.CANCELLED) {
                                                    this.runningIds.remove(mediaDownloadTask.getId());
                                                    return;
                                                }
                                                update(mediaDownloadTask.getId(), new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda6
                                                    public final Object invoke(Object obj) {
                                                        return MediaDownloadEngine.downloadBlocking$lambda$11(e, (MediaDownloadTask) obj);
                                                    }
                                                });
                                                mediaDownloadTask2 = mediaDownloadTask;
                                                this.runningIds.remove(mediaDownloadTask2.getId());
                                            }
                                        } else {
                                            youtubeDLRequest = youtubeDLRequest2;
                                            file3 = fileWorkingDir;
                                            z = false;
                                        }
                                        z2 = z;
                                        if (z2) {
                                            arrayList.add(file2);
                                        }
                                        i++;
                                        fileWorkingDir = file3;
                                        youtubeDLRequest2 = youtubeDLRequest;
                                    }
                                    it2 = arrayList.iterator();
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        if (!it2.hasNext()) {
                                            jLastModified = ((File) next2).lastModified();
                                            do {
                                                next3 = it2.next();
                                                jLastModified2 = ((File) next3).lastModified();
                                                if (jLastModified < jLastModified2) {
                                                    next2 = next3;
                                                    jLastModified = jLastModified2;
                                                }
                                            } while (it2.hasNext());
                                        }
                                    } else {
                                        next2 = null;
                                    }
                                    file = (File) next2;
                                } else {
                                    file = null;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            mediaDownloadStatus = null;
                            it = ((Iterable) this._tasks.getValue()).iterator();
                            do {
                                if (it.hasNext()) {
                                    next = mediaDownloadStatus;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.areEqual(((MediaDownloadTask) next).getId(), mediaDownloadTask.getId()));
                            mediaDownloadTask3 = (MediaDownloadTask) next;
                            if (mediaDownloadTask3 != null) {
                                status = mediaDownloadTask3.getStatus();
                            } else {
                                status = mediaDownloadStatus;
                            }
                            if (status == MediaDownloadStatus.CANCELLED) {
                                this.runningIds.remove(mediaDownloadTask.getId());
                                return;
                            }
                            update(mediaDownloadTask.getId(), new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj) {
                                    return MediaDownloadEngine.downloadBlocking$lambda$11(e, (MediaDownloadTask) obj);
                                }
                            });
                            mediaDownloadTask2 = mediaDownloadTask;
                            this.runningIds.remove(mediaDownloadTask2.getId());
                        } catch (Throwable th2) {
                            th = th2;
                            this.runningIds.remove(mediaDownloadTask.getId());
                            throw th;
                        }
                    } else {
                        fileArrListFiles = fileWorkingDir.listFiles();
                        if (fileArrListFiles != null) {
                            arrayList = new ArrayList();
                            length = fileArrListFiles.length;
                            i = 0;
                            while (i < length) {
                                file2 = fileArrListFiles[i];
                                if (file2.isFile()) {
                                    name = file2.getName();
                                    youtubeDLRequest = youtubeDLRequest2;
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    file3 = fileWorkingDir;
                                    z = false;
                                    mediaDownloadStatus = null;
                                    if (StringsKt.startsWith$default(name, StringsKt.take(str, 40), false, 2, (Object) null)) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        arrayList.add(file2);
                                    }
                                    i++;
                                    fileWorkingDir = file3;
                                    youtubeDLRequest2 = youtubeDLRequest;
                                } else {
                                    youtubeDLRequest = youtubeDLRequest2;
                                    file3 = fileWorkingDir;
                                    z = false;
                                }
                                z2 = z;
                                if (z2) {
                                    arrayList.add(file2);
                                }
                                i++;
                                fileWorkingDir = file3;
                                youtubeDLRequest2 = youtubeDLRequest;
                            }
                            it2 = arrayList.iterator();
                            if (it2.hasNext()) {
                                next2 = null;
                            } else {
                                next2 = it2.next();
                                if (!it2.hasNext()) {
                                    jLastModified = ((File) next2).lastModified();
                                    do {
                                        next3 = it2.next();
                                        jLastModified2 = ((File) next3).lastModified();
                                        if (jLastModified < jLastModified2) {
                                            next2 = next3;
                                            jLastModified = jLastModified2;
                                        }
                                    } while (it2.hasNext());
                                }
                            }
                            file = (File) next2;
                        } else {
                            file = null;
                        }
                    }
                    if (file == null) {
                        update(mediaDownloadTask.getId(), new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return MediaDownloadEngine.downloadBlocking$lambda$8((MediaDownloadTask) obj);
                            }
                        });
                        this.runningIds.remove(mediaDownloadTask.getId());
                        return;
                    }
                    final String strPublish = RabbitStorage.INSTANCE.publish(this.context, file, mediaDownloadTask.getKind(), mediaDownloadTask.getPlaylistName());
                    update(mediaDownloadTask.getId(), new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj) {
                            return MediaDownloadEngine.downloadBlocking$lambda$9(strPublish, (MediaDownloadTask) obj);
                        }
                    });
                    notifyDone(mediaDownloadTask.getTitle(), mediaDownloadTask.getKind());
                    mediaDownloadTask2 = mediaDownloadTask;
                    this.runningIds.remove(mediaDownloadTask2.getId());
                } catch (Exception e4) {
                    e = e4;
                    mediaDownloadStatus = null;
                    it = ((Iterable) this._tasks.getValue()).iterator();
                    do {
                        if (it.hasNext()) {
                            next = mediaDownloadStatus;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((MediaDownloadTask) next).getId(), mediaDownloadTask.getId()));
                    mediaDownloadTask3 = (MediaDownloadTask) next;
                    if (mediaDownloadTask3 != null) {
                        status = mediaDownloadTask3.getStatus();
                    } else {
                        status = mediaDownloadStatus;
                    }
                    if (status == MediaDownloadStatus.CANCELLED) {
                        this.runningIds.remove(mediaDownloadTask.getId());
                        return;
                    }
                    update(mediaDownloadTask.getId(), new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj) {
                            return MediaDownloadEngine.downloadBlocking$lambda$11(e, (MediaDownloadTask) obj);
                        }
                    });
                    mediaDownloadTask2 = mediaDownloadTask;
                    this.runningIds.remove(mediaDownloadTask2.getId());
                } catch (Throwable th3) {
                    th = th3;
                    this.runningIds.remove(mediaDownloadTask.getId());
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e5) {
            e = e5;
            mediaDownloadTask = task;
        } catch (Throwable th5) {
            th = th5;
            mediaDownloadTask = task;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaDownloadTask downloadBlocking$lambda$0(MediaDownloadTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MediaDownloadTask.copy$default(it, null, null, null, null, null, 0, "", it.getStatus() == MediaDownloadStatus.PAUSED ? it.getEtaText() : "", MediaDownloadStatus.RUNNING, null, null, null, 1599, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadBlocking$lambda$3(final MediaDownloadEngine this$0, MediaDownloadTask $task, final float progress, final long etaSeconds, String line) {
        List groupValues;
        String str;
        Intrinsics.checkNotNullParameter(line, "line");
        String string = null;
        MatchResult matchResultFind$default = Regex.find$default(SPEED_RE, line, 0, 2, (Object) null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = (String) CollectionsKt.getOrNull(groupValues, 1)) != null) {
            string = StringsKt.trim(str).toString();
        }
        if (string == null) {
            string = "";
        }
        final String speed = string;
        this$0.update($task.getId(), new Function1() { // from class: com.universalbrowser.app.util.MediaDownloadEngine$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return MediaDownloadEngine.downloadBlocking$lambda$3$0(progress, this$0, etaSeconds, speed, (MediaDownloadTask) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaDownloadTask downloadBlocking$lambda$3$0(float $progress, MediaDownloadEngine this$0, long $etaSeconds, String $speed, MediaDownloadTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MediaDownloadTask.copy$default(it, null, null, null, null, null, RangesKt.coerceIn((int) $progress, 0, 100), $speed, this$0.formatEta($etaSeconds), MediaDownloadStatus.RUNNING, null, null, null, 3615, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaDownloadTask downloadBlocking$lambda$8(MediaDownloadTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MediaDownloadTask.copy$default(it, null, null, null, null, null, 0, "", "", MediaDownloadStatus.FAILED, null, null, "yt-dlp finished but no output file was produced", 1599, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaDownloadTask downloadBlocking$lambda$9(String $published, MediaDownloadTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MediaDownloadTask.copy$default(it, null, null, null, null, null, 100, "", "", MediaDownloadStatus.COMPLETED, $published, null, null, 3103, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaDownloadTask downloadBlocking$lambda$11(Exception $e, MediaDownloadTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MediaDownloadStatus mediaDownloadStatus = MediaDownloadStatus.FAILED;
        String message = $e.getMessage();
        if (message == null) {
            message = "Download failed";
        }
        return MediaDownloadTask.copy$default(it, null, null, null, null, null, 0, "", "", mediaDownloadStatus, null, null, message, 1599, null);
    }

    private final void update(String id, Function1<? super MediaDownloadTask, MediaDownloadTask> transform) {
        MutableStateFlow<List<MediaDownloadTask>> mutableStateFlow = this._tasks;
        Iterable<MediaDownloadTask> iterable = (Iterable) this._tasks.getValue();
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (MediaDownloadTask mediaDownloadTask : iterable) {
            if (Intrinsics.areEqual(mediaDownloadTask.getId(), id)) {
                mediaDownloadTask = (MediaDownloadTask) transform.invoke(mediaDownloadTask);
            }
            arrayList.add(mediaDownloadTask);
        }
        mutableStateFlow.setValue((List) arrayList);
    }

    private final void notifyDone(String title, RabbitMediaKind kind) {
        try {
            Result.Companion companion = Result.Companion;
            MediaDownloadEngine mediaDownloadEngine = this;
            if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(mediaDownloadEngine.context, "android.permission.POST_NOTIFICATIONS") != 0) {
                return;
            }
            Object systemService = mediaDownloadEngine.context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            notificationManager.createNotificationChannel(new NotificationChannel("rabbit_media_downloads", "Rabbit media downloads", 3));
            Notification notificationBuild = new NotificationCompat.Builder(mediaDownloadEngine.context, "rabbit_media_downloads").setSmallIcon(R.drawable.ic_launcher_foreground).setContentTitle(kind == RabbitMediaKind.AUDIO ? "Audio download complete" : "Video download complete").setContentText(title).setAutoCancel(true).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            notificationManager.notify(title.hashCode(), notificationBuild);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final String formatEta(long seconds) {
        if (seconds <= 0) {
            return "";
        }
        long j = 60;
        long m = seconds / j;
        long s = seconds % j;
        return (m > 0 ? new StringBuilder().append(m).append("m ") : new StringBuilder()).append(s).append("s").toString();
    }
}
