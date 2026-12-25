package com.universalbrowser.app.util;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.os.Environment;
import com.ketch.DownloadConfig;
import com.ketch.DownloadModel;
import com.ketch.Ketch;
import com.ketch.NotificationConfig;
import com.ketch.Status;
import com.universalbrowser.app.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: KetchDownloadBridge.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\"\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\fJ\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\fJ\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\fJ\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\fJ\u000e\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\fR\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/universalbrowser/app/util/KetchDownloadBridge;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "scope", "Lkotlinx/coroutines/CoroutineScope;", "scanned", "", "", "ketch", "Lcom/ketch/Ketch;", "_tasks", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/universalbrowser/app/util/LiveDownloadTask;", "tasks", "Lkotlinx/coroutines/flow/StateFlow;", "getTasks", "()Lkotlinx/coroutines/flow/StateFlow;", "getPublicDownloadDir", "", "kind", "Lcom/universalbrowser/app/util/RabbitMediaKind;", "enqueue", "url", "fileName", "pause", "", "id", "resume", "cancel", "retry", "clear", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KetchDownloadBridge {
    public static final int $stable = 8;
    private final MutableStateFlow<List<LiveDownloadTask>> _tasks;
    private final Context appContext;
    private final Ketch ketch;
    private final Set<Integer> scanned;
    private final CoroutineScope scope;
    private final StateFlow<List<LiveDownloadTask>> tasks;

    public KetchDownloadBridge(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.scanned = new LinkedHashSet();
        Ketch.Companion.Builder downloadConfig = Ketch.Companion.builder().setNotificationConfig(new NotificationConfig(true, (String) null, (String) null, 0, false, false, false, R.drawable.ic_launcher_foreground, 126, (DefaultConstructorMarker) null)).setDownloadConfig(new DownloadConfig(15000L, 30000L));
        Context context2 = this.appContext;
        Intrinsics.checkNotNullExpressionValue(context2, "appContext");
        this.ketch = downloadConfig.build(context2);
        this._tasks = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.tasks = FlowKt.asStateFlow(this._tasks);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final StateFlow<List<LiveDownloadTask>> getTasks() {
        return this.tasks;
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.util.KetchDownloadBridge$1, reason: invalid class name */
    /* JADX INFO: compiled from: KetchDownloadBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.util.KetchDownloadBridge$1", f = "KetchDownloadBridge.kt", i = {0}, l = {67}, m = "invokeSuspend", n = {"$this$launch"}, nl = {104}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = KetchDownloadBridge.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            final CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowObserveDownloads = KetchDownloadBridge.this.ketch.observeDownloads();
                    final KetchDownloadBridge ketchDownloadBridge = KetchDownloadBridge.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.label = 1;
                    if (flowObserveDownloads.collect(new FlowCollector() { // from class: com.universalbrowser.app.util.KetchDownloadBridge.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((List<DownloadModel>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(List<DownloadModel> list, Continuation<? super Unit> continuation) {
                            Object obj;
                            MutableStateFlow mutableStateFlow = ketchDownloadBridge._tasks;
                            List<DownloadModel> list2 = list;
                            int i = 0;
                            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            for (DownloadModel downloadModel : list2) {
                                float speedInBytePerMs = downloadModel.getSpeedInBytePerMs() * 1000.0f;
                                long jCoerceAtLeast = (RangesKt.coerceAtLeast(downloadModel.getTotal(), 0L) * ((long) downloadModel.getProgress())) / 100;
                                long jCoerceAtLeast2 = RangesKt.coerceAtLeast(downloadModel.getTotal() - jCoerceAtLeast, 0L);
                                int id = downloadModel.getId();
                                String fileName = downloadModel.getFileName();
                                String url = downloadModel.getUrl();
                                String path = downloadModel.getPath();
                                int progress = downloadModel.getProgress();
                                long j = 0;
                                long total = downloadModel.getTotal();
                                if (speedInBytePerMs > 1.0f && jCoerceAtLeast2 > 0) {
                                    j = (long) (jCoerceAtLeast2 / speedInBytePerMs);
                                }
                                arrayList.add(new LiveDownloadTask(id, fileName, url, path, progress, total, jCoerceAtLeast, speedInBytePerMs, j, downloadModel.getStatus(), downloadModel.getFailureReason()));
                                list2 = list2;
                                i = i;
                            }
                            mutableStateFlow.setValue(CollectionsKt.sortedWith((List) arrayList, new Comparator() { // from class: com.universalbrowser.app.util.KetchDownloadBridge$1$1$emit$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return ComparisonsKt.compareValues(Integer.valueOf(((LiveDownloadTask) t2).getId()), Integer.valueOf(((LiveDownloadTask) t).getId()));
                                }
                            }));
                            Iterable iterable = (Iterable) ketchDownloadBridge._tasks.getValue();
                            KetchDownloadBridge ketchDownloadBridge2 = ketchDownloadBridge;
                            Collection arrayList2 = new ArrayList();
                            for (Object obj2 : iterable) {
                                LiveDownloadTask liveDownloadTask = (LiveDownloadTask) obj2;
                                if (liveDownloadTask.getStatus() == Status.SUCCESS && !ketchDownloadBridge2.scanned.contains(Boxing.boxInt(liveDownloadTask.getId()))) {
                                    arrayList2.add(obj2);
                                }
                            }
                            Iterable<LiveDownloadTask> iterable2 = (List) arrayList2;
                            KetchDownloadBridge ketchDownloadBridge3 = ketchDownloadBridge;
                            CoroutineScope coroutineScope = $this$launch;
                            for (LiveDownloadTask liveDownloadTask2 : iterable2) {
                                ketchDownloadBridge3.scanned.add(Boxing.boxInt(liveDownloadTask2.getId()));
                                try {
                                    Result.Companion companion = Result.Companion;
                                    obj = Result.constructor-impl(new File(liveDownloadTask2.getPath(), liveDownloadTask2.getFileName()));
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                if (Result.isFailure-impl(obj)) {
                                    obj = null;
                                }
                                File file = (File) obj;
                                if (file != null && file.exists()) {
                                    try {
                                        Result.Companion companion3 = Result.Companion;
                                        MediaScannerConnection.scanFile(ketchDownloadBridge3.appContext, new String[]{file.getAbsolutePath()}, new String[]{RabbitStorage.INSTANCE.guessMime(liveDownloadTask2.getFileName())}, null);
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } catch (Throwable th2) {
                                        Result.Companion companion4 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th2));
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ String getPublicDownloadDir$default(KetchDownloadBridge ketchDownloadBridge, RabbitMediaKind rabbitMediaKind, int i, Object obj) {
        if ((i & 1) != 0) {
            rabbitMediaKind = RabbitMediaKind.FILE;
        }
        return ketchDownloadBridge.getPublicDownloadDir(rabbitMediaKind);
    }

    public final String getPublicDownloadDir(RabbitMediaKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        File base = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        File dir = new File(base, "RabbitBrowser/" + kind.getFolder());
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String absolutePath = dir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static /* synthetic */ int enqueue$default(KetchDownloadBridge ketchDownloadBridge, String str, String str2, RabbitMediaKind rabbitMediaKind, int i, Object obj) {
        if ((i & 4) != 0) {
            rabbitMediaKind = null;
        }
        return ketchDownloadBridge.enqueue(str, str2, rabbitMediaKind);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    public final int enqueue(String url, String fileName, RabbitMediaKind kind) {
        RabbitMediaKind resolvedKind;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String strReplace = new Regex("[\\\\/:*?\"<>|]").replace(fileName, "_");
        if (StringsKt.isBlank(strReplace)) {
            strReplace = "download_" + System.currentTimeMillis();
        }
        String safeName = strReplace;
        if (kind == null) {
            String lowerCase = StringsKt.substringAfterLast(safeName, '.', "").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase) {
                case "aac":
                case "m4a":
                    resolvedKind = RabbitMediaKind.AUDIO;
                    break;
                case "m4v":
                case "mkv":
                    resolvedKind = RabbitMediaKind.VIDEO;
                    break;
                case "mp3":
                    resolvedKind = RabbitMediaKind.AUDIO;
                    break;
                case "mp4":
                case "mov":
                    resolvedKind = RabbitMediaKind.VIDEO;
                    break;
                case "ogg":
                case "wav":
                case "flac":
                case "opus":
                    resolvedKind = RabbitMediaKind.AUDIO;
                    break;
                case "webm":
                    resolvedKind = RabbitMediaKind.VIDEO;
                    break;
                default:
                    resolvedKind = RabbitMediaKind.FILE;
                    break;
            }
        } else {
            resolvedKind = kind;
        }
        return Ketch.download$default(this.ketch, url, getPublicDownloadDir(resolvedKind), safeName, (String) null, (String) null, (HashMap) null, false, 120, (Object) null);
    }

    public final void pause(int id) {
        this.ketch.pause(id);
    }

    public final void resume(int id) {
        this.ketch.resume(id);
    }

    public final void cancel(int id) {
        this.ketch.cancel(id);
    }

    public final void retry(int id) {
        this.ketch.retry(id);
    }

    public final void clear(int id) {
        Ketch.clearDb$default(this.ketch, id, false, 2, (Object) null);
    }
}
