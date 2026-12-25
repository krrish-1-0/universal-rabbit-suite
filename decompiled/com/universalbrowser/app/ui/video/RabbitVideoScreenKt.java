package com.universalbrowser.app.ui.video;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.AudioManager;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FolderKt;
import androidx.compose.material.icons.filled.PauseKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.VideoLibraryKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.universalbrowser.app.media.VlcMediaPlayerEngine;
import com.universalbrowser.app.ui.theme.RabbitShapes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.videolan.libvlc.MediaPlayer;
import org.videolan.libvlc.util.VLCVideoLayout;

/* JADX INFO: compiled from: RabbitVideoScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0005\u001a1\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0007¢\u0006\u0002\u0010\r\u001a+\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0003¢\u0006\u0002\u0010\u0013\u001aU\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u00182\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0003¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0002X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\u0010\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u008a\u0084\u0002²\u0006\u001c\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020(0'0\u0001X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020(X\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002"}, d2 = {"scanDeviceVideos", "", "Lcom/universalbrowser/app/ui/video/LocalVideoItem;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitVideoScreen", "", "vlcEngine", "Lcom/universalbrowser/app/media/VlcMediaPlayerEngine;", "onEnterPipMode", "Lkotlin/Function0;", "onOpenSuiteSwitcher", "(Lcom/universalbrowser/app/media/VlcMediaPlayerEngine;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "VideoGridCard", "item", "resumeProgress", "", "onClick", "(Lcom/universalbrowser/app/ui/video/LocalVideoItem;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ProVideoPlayerView", "video", "initialProgress", "onSaveProgress", "Lkotlin/Function1;", "onBack", "(Lcom/universalbrowser/app/ui/video/LocalVideoItem;Lcom/universalbrowser/app/media/VlcMediaPlayerEngine;FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "videos", "searchQuery", "", "folderMode", "", "selectedFolder", "activeVideo", "showStreamDialog", "streamUrlInput", "filtered", "folders", "Lkotlin/Pair;", "", "controlsVisible", "screenLocked", "isPlaying", "position", "speed", "aspectIndex", "hudMessage"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitVideoScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$30(LocalVideoItem localVideoItem, VlcMediaPlayerEngine vlcMediaPlayerEngine, float f, Function1 function1, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        ProVideoPlayerView(localVideoItem, vlcMediaPlayerEngine, f, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$25(VlcMediaPlayerEngine vlcMediaPlayerEngine, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        RabbitVideoScreen(vlcMediaPlayerEngine, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$36(VlcMediaPlayerEngine vlcMediaPlayerEngine, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        RabbitVideoScreen(vlcMediaPlayerEngine, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoGridCard$lambda$2(LocalVideoItem localVideoItem, float f, Function0 function0, int i, Composer composer, int i2) {
        VideoGridCard(localVideoItem, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$scanDeviceVideos$2, reason: invalid class name */
    /* JADX INFO: compiled from: RabbitVideoScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/universalbrowser/app/ui/video/LocalVideoItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.ui.video.RabbitVideoScreenKt$scanDeviceVideos$2", f = "RabbitVideoScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<LocalVideoItem>>, Object> {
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

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<LocalVideoItem>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Unit unit;
            Throwable th;
            String str;
            CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    List list = new ArrayList();
                    String[] projection = {"_id", "_display_name", "bucket_display_name", "duration", "_size", "width", "height"};
                    Context context = this.$context;
                    try {
                        Result.Companion companion = Result.Companion;
                        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, projection, null, null, "date_added DESC");
                        try {
                            if (cursorQuery != null) {
                                Cursor cursor = cursorQuery;
                                try {
                                    Cursor cursor2 = cursor;
                                    int i = 0;
                                    int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
                                    int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("_display_name");
                                    int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("bucket_display_name");
                                    int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("duration");
                                    int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("_size");
                                    int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("width");
                                    int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("height");
                                    while (cursor2.moveToNext()) {
                                        CoroutineScope $this$withContext2 = $this$withContext;
                                        if (list.size() < 150) {
                                            try {
                                                long j = cursor2.getLong(columnIndexOrThrow);
                                                int i2 = cursor2.getInt(columnIndexOrThrow6);
                                                int i3 = cursor2.getInt(columnIndexOrThrow7);
                                                int i4 = columnIndexOrThrow7;
                                                String[] projection2 = projection;
                                                if (i3 >= 2160) {
                                                    str = "4K";
                                                } else if (i3 >= 1080) {
                                                    str = "1080p";
                                                } else {
                                                    str = i3 >= 720 ? "720p" : i2 + "x" + i3;
                                                }
                                                try {
                                                    String string = cursor2.getString(columnIndexOrThrow2);
                                                    if (string == null) {
                                                        string = "Video " + j;
                                                    }
                                                    String str2 = string;
                                                    String string2 = cursor2.getString(columnIndexOrThrow3);
                                                    if (string2 == null) {
                                                        string2 = "Videos";
                                                    }
                                                    String str3 = string2;
                                                    Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j);
                                                    Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                                                    list.add(new LocalVideoItem(j, str2, str3, uriWithAppendedId, cursor2.getLong(columnIndexOrThrow4), cursor2.getLong(columnIndexOrThrow5), str));
                                                    $this$withContext = $this$withContext2;
                                                    i = i;
                                                    columnIndexOrThrow7 = i4;
                                                    projection = projection2;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        } else {
                                            Unit unit2 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(cursor, (Throwable) null);
                                            unit = Unit.INSTANCE;
                                        }
                                        th = th2;
                                        try {
                                            throw th;
                                        } catch (Throwable th4) {
                                            CloseableKt.closeFinally(cursor, th);
                                            throw th4;
                                        }
                                    }
                                    Unit unit3 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(cursor, (Throwable) null);
                                    unit = Unit.INSTANCE;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } else {
                                unit = null;
                            }
                            Result.constructor-impl(unit);
                        } catch (Throwable th6) {
                            th = th6;
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    return list;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object scanDeviceVideos(Context context, Continuation<? super List<LocalVideoItem>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, null), continuation);
    }

    public static final void RabbitVideoScreen(final VlcMediaPlayerEngine vlcEngine, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState videos$delegate;
        MutableState activeVideo$delegate;
        final MutableState showStreamDialog$delegate;
        final MutableState streamUrlInput$delegate;
        Composer $composer3;
        final MutableState searchQuery$delegate;
        final VlcMediaPlayerEngine vlcMediaPlayerEngine = vlcEngine;
        final Function0<Unit> function2 = function0;
        Intrinsics.checkNotNullParameter(vlcMediaPlayerEngine, "vlcEngine");
        Intrinsics.checkNotNullParameter(function2, "onEnterPipMode");
        Intrinsics.checkNotNullParameter(function1, "onOpenSuiteSwitcher");
        Composer $composer4 = $composer.startRestartGroup(751788480);
        ComposerKt.sourceInformation($composer4, "C(RabbitVideoScreen)N(vlcEngine,onEnterPipMode,onOpenSuiteSwitcher)166@7288L7,167@7314L62,168@7400L31,169@7454L34,170@7515L42,171@7581L50,172@7660L34,173@7721L31,174@7773L45,176@7845L50,176@7824L71,221@9373L484,233@9878L232,242@10143L11,246@10231L1144,276@11382L5483,244@10160L6705:RabbitVideoScreen.kt#j2uf4e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(vlcMediaPlayerEngine) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changedInstance(function2) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (!$composer4.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
            $composer2 = $composer4;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(751788480, $dirty2, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen (RabbitVideoScreen.kt:165)");
            }
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer4, 914229662, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue = $composer4.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue = objMutableStateOf$default;
            }
            MutableState videos$delegate2 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 914232383, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue2 = $composer4.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue2 = objMutableStateOf$default2;
            }
            MutableState searchQuery$delegate2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 914234114, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue3 = $composer4.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue3 = objMutableStateOf$default3;
            }
            final MutableState folderMode$delegate = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 914236074, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue4 = $composer4.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default4);
                objRememberedValue4 = objMutableStateOf$default4;
            }
            MutableState selectedFolder$delegate = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 914238194, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue5 = $composer4.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default5 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default5);
                objRememberedValue5 = objMutableStateOf$default5;
            }
            final MutableState activeVideo$delegate2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 914240706, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue6 = $composer4.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default6 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default6);
                objRememberedValue6 = objMutableStateOf$default6;
            }
            final MutableState showStreamDialog$delegate2 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 914242655, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue7 = $composer4.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default7 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default7);
                objRememberedValue7 = objMutableStateOf$default7;
            }
            final MutableState streamUrlInput$delegate2 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 914244333, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue8 = $composer4.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                Object objMutableStateMapOf = SnapshotStateKt.mutableStateMapOf();
                $composer4.updateRememberedValue(objMutableStateMapOf);
                objRememberedValue8 = objMutableStateMapOf;
            }
            final SnapshotStateMap resumeMap = (SnapshotStateMap) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, 914246642, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            boolean zChangedInstance = $composer4.changedInstance(context);
            Object objRememberedValue9 = $composer4.rememberedValue();
            if (zChangedInstance || objRememberedValue9 == Composer.Companion.getEmpty()) {
                Object obj = (Function2) new RabbitVideoScreenKt$RabbitVideoScreen$1$1(context, videos$delegate2, null);
                $composer4.updateRememberedValue(obj);
                objRememberedValue9 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue9, $composer4, 6);
            if (RabbitVideoScreen$lambda$13(activeVideo$delegate2) != null) {
                $composer4.startReplaceGroup(-1723034927);
                ComposerKt.sourceInformation($composer4, "186@8138L36,188@8242L22,182@7970L304");
                final LocalVideoItem video = RabbitVideoScreen$lambda$13(activeVideo$delegate2);
                Intrinsics.checkNotNull(video);
                Float f = (Float) resumeMap.get(Long.valueOf(video.getId()));
                float fFloatValue = f != null ? f.floatValue() : 0.0f;
                ComposerKt.sourceInformationMarkerStart($composer4, 914256004, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                boolean zChangedInstance2 = $composer4.changedInstance(video);
                float f2 = fFloatValue;
                Object objRememberedValue10 = $composer4.rememberedValue();
                if (zChangedInstance2 || objRememberedValue10 == Composer.Companion.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda28
                        public final Object invoke(Object obj2) {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$23$0(resumeMap, video, ((Float) obj2).floatValue());
                        }
                    };
                    $composer4.updateRememberedValue(objRememberedValue10);
                }
                Function1 function3 = (Function1) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerStart($composer4, 914259318, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                Object objRememberedValue11 = $composer4.rememberedValue();
                if (objRememberedValue11 == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda31
                        public final Object invoke() {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$24$0(activeVideo$delegate2);
                        }
                    };
                    $composer4.updateRememberedValue(obj2);
                    objRememberedValue11 = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ProVideoPlayerView(video, vlcEngine, f2, function3, function0, (Function0) objRememberedValue11, $composer4, (($dirty2 << 3) & 112) | 196608 | (($dirty2 << 9) & 57344));
                $composer4.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda32
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$25(vlcEngine, function0, function1, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            vlcMediaPlayerEngine = vlcEngine;
            function2 = function0;
            $composer4.startReplaceGroup(-1722680318);
            $composer4.endReplaceGroup();
            if (RabbitVideoScreen$lambda$16(showStreamDialog$delegate2)) {
                $composer4.startReplaceGroup(-1722620674);
                ComposerKt.sourceInformation($composer4, "195@8377L28,206@8839L365,215@9234L101,197@8479L330,194@8333L1012");
                ComposerKt.sourceInformationMarkerStart($composer4, 914263644, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                Object objRememberedValue12 = $composer4.rememberedValue();
                if (objRememberedValue12 == Composer.Companion.getEmpty()) {
                    Object obj3 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda34
                        public final Object invoke() {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$26$0(showStreamDialog$delegate2);
                        }
                    };
                    $composer4.updateRememberedValue(obj3);
                    objRememberedValue12 = obj3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer4);
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1231086282, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda35
                    public final Object invoke(Object obj4, Object obj5) {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$27(streamUrlInput$delegate2, showStreamDialog$delegate2, activeVideo$delegate2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer4, 54);
                Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1801358088, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda36
                    public final Object invoke(Object obj4, Object obj5) {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$28(showStreamDialog$delegate2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer4, 54);
                Function2<Composer, Integer, Unit> function2M481getLambda$1923337402$app_debug = ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m481getLambda$1923337402$app_debug();
                Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1638201499, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda37
                    public final Object invoke(Object obj4, Object obj5) {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$29(streamUrlInput$delegate2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer4, 54);
                activeVideo$delegate = activeVideo$delegate2;
                showStreamDialog$delegate = showStreamDialog$delegate2;
                searchQuery$delegate = searchQuery$delegate2;
                videos$delegate = videos$delegate2;
                streamUrlInput$delegate = selectedFolder$delegate;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) objRememberedValue12, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, (Function2) null, function2M481getLambda$1923337402$app_debug, function2RememberComposableLambda3, (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer4, 1772598, 0, 16276);
                $composer3 = $composer4;
                $composer3.endReplaceGroup();
            } else {
                videos$delegate = videos$delegate2;
                activeVideo$delegate = activeVideo$delegate2;
                showStreamDialog$delegate = showStreamDialog$delegate2;
                streamUrlInput$delegate = selectedFolder$delegate;
                $composer3 = $composer4;
                searchQuery$delegate = searchQuery$delegate2;
                $composer3.startReplaceGroup(-1721632766);
                $composer3.endReplaceGroup();
            }
            List<LocalVideoItem> listRabbitVideoScreen$lambda$1 = RabbitVideoScreen$lambda$1(videos$delegate);
            String strRabbitVideoScreen$lambda$4 = RabbitVideoScreen$lambda$4(searchQuery$delegate);
            String strRabbitVideoScreen$lambda$10 = RabbitVideoScreen$lambda$10(streamUrlInput$delegate);
            ComposerKt.sourceInformationMarkerStart($composer3, 914295972, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            boolean zChanged = $composer3.changed(listRabbitVideoScreen$lambda$1) | $composer3.changed(strRabbitVideoScreen$lambda$4) | $composer3.changed(strRabbitVideoScreen$lambda$10);
            Composer composer = $composer3;
            Object objRememberedValue13 = composer.rememberedValue();
            if (zChanged || objRememberedValue13 == Composer.Companion.getEmpty()) {
                Object objDerivedStateOf = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda38
                    public final Object invoke() {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$30$0(videos$delegate, streamUrlInput$delegate, searchQuery$delegate);
                    }
                });
                composer.updateRememberedValue(objDerivedStateOf);
                objRememberedValue13 = objDerivedStateOf;
            }
            final State filtered$delegate = (State) objRememberedValue13;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            List<LocalVideoItem> listRabbitVideoScreen$lambda$31 = RabbitVideoScreen$lambda$31(filtered$delegate);
            ComposerKt.sourceInformationMarkerStart($composer3, 914311880, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            boolean zChanged2 = $composer3.changed(listRabbitVideoScreen$lambda$31);
            Composer composer2 = $composer3;
            Object objRememberedValue14 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue14 == Composer.Companion.getEmpty()) {
                Object objDerivedStateOf2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda39
                    public final Object invoke() {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$32$0(filtered$delegate);
                    }
                });
                composer2.updateRememberedValue(objDerivedStateOf2);
                objRememberedValue14 = objDerivedStateOf2;
            }
            final State folders$delegate = (State) objRememberedValue14;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final ColorScheme colors = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable);
            final MutableState videos$delegate3 = videos$delegate;
            final MutableState searchQuery$delegate3 = searchQuery$delegate;
            final MutableState selectedFolder$delegate2 = streamUrlInput$delegate;
            final MutableState activeVideo$delegate3 = activeVideo$delegate;
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(179803524, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda40
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitVideoScreenKt.RabbitVideoScreen$lambda$34(colors, function1, showStreamDialog$delegate, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, colors.getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(403041679, true, new Function3() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda29
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35(folders$delegate, colors, filtered$delegate, searchQuery$delegate3, folderMode$delegate, selectedFolder$delegate2, videos$delegate3, resumeMap, activeVideo$delegate3, (PaddingValues) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer3, 54), $composer2, 805306416, 445);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda30
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitVideoScreenKt.RabbitVideoScreen$lambda$36(vlcMediaPlayerEngine, function2, function1, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final List<LocalVideoItem> RabbitVideoScreen$lambda$1(MutableState<List<LocalVideoItem>> mutableState) {
        return (List) ((State) mutableState).getValue();
    }

    private static final String RabbitVideoScreen$lambda$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean RabbitVideoScreen$lambda$7(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RabbitVideoScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String RabbitVideoScreen$lambda$10(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final LocalVideoItem RabbitVideoScreen$lambda$13(MutableState<LocalVideoItem> mutableState) {
        return (LocalVideoItem) ((State) mutableState).getValue();
    }

    private static final boolean RabbitVideoScreen$lambda$16(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void RabbitVideoScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String RabbitVideoScreen$lambda$19(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$23$0(SnapshotStateMap $resumeMap, LocalVideoItem $video, float pos) {
        ((Map) $resumeMap).put(Long.valueOf($video.getId()), Float.valueOf(pos));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$24$0(MutableState $activeVideo$delegate) {
        $activeVideo$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$26$0(MutableState $showStreamDialog$delegate) {
        RabbitVideoScreen$lambda$17($showStreamDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$29(final MutableState $streamUrlInput$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C200@8596L23,198@8497L298:RabbitVideoScreen.kt#j2uf4e");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1638201499, $changed, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous> (RabbitVideoScreen.kt:198)");
            }
            String strRabbitVideoScreen$lambda$19 = RabbitVideoScreen$lambda$19($streamUrlInput$delegate);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1941360860, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda33
                    public final Object invoke(Object obj2) {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$29$0$0($streamUrlInput$delegate, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strRabbitVideoScreen$lambda$19, (Function1) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$1798313739$app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$29$0$0(MutableState $streamUrlInput$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $streamUrlInput$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$27(final MutableState $streamUrlInput$delegate, final MutableState $showStreamDialog$delegate, final MutableState $activeVideo$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C207@8874L298,207@8857L333:RabbitVideoScreen.kt#j2uf4e");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1231086282, $changed, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous> (RabbitVideoScreen.kt:207)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1957912020, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$27$0$0($streamUrlInput$delegate, $showStreamDialog$delegate, $activeVideo$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m482getLambda$235186982$app_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$27$0$0(MutableState $streamUrlInput$delegate, MutableState $showStreamDialog$delegate, MutableState $activeVideo$delegate) {
        String u = StringsKt.trim(RabbitVideoScreen$lambda$19($streamUrlInput$delegate)).toString();
        if (u.length() > 0) {
            RabbitVideoScreen$lambda$17($showStreamDialog$delegate, false);
            Uri uri = Uri.parse(u);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            $activeVideo$delegate.setValue(new LocalVideoItem(-1L, "Network Stream", "Stream", uri, 0L, 0L, "Live"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$28(final MutableState $showStreamDialog$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C216@9273L28,216@9252L69:RabbitVideoScreen.kt#j2uf4e");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1801358088, $changed, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous> (RabbitVideoScreen.kt:216)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 233303556, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda27
                    public final Object invoke() {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$28$0$0($showStreamDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$770829099$app_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$28$0$0(MutableState $showStreamDialog$delegate) {
        RabbitVideoScreen$lambda$17($showStreamDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final List<LocalVideoItem> RabbitVideoScreen$lambda$31(State<? extends List<LocalVideoItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List RabbitVideoScreen$lambda$30$0(MutableState $videos$delegate, MutableState $selectedFolder$delegate, MutableState $searchQuery$delegate) {
        Iterable iterableRabbitVideoScreen$lambda$1 = RabbitVideoScreen$lambda$1($videos$delegate);
        Collection arrayList = new ArrayList();
        for (Object obj : iterableRabbitVideoScreen$lambda$1) {
            LocalVideoItem localVideoItem = (LocalVideoItem) obj;
            boolean z = false;
            boolean z2 = RabbitVideoScreen$lambda$10($selectedFolder$delegate) == null || Intrinsics.areEqual(localVideoItem.getFolder(), RabbitVideoScreen$lambda$10($selectedFolder$delegate));
            boolean z3 = StringsKt.isBlank(RabbitVideoScreen$lambda$4($searchQuery$delegate)) || StringsKt.contains(localVideoItem.getTitle(), RabbitVideoScreen$lambda$4($searchQuery$delegate), true) || StringsKt.contains(localVideoItem.getFolder(), RabbitVideoScreen$lambda$4($searchQuery$delegate), true);
            if (z2 && z3) {
                z = true;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return (List) arrayList;
    }

    private static final List<Pair<String, Integer>> RabbitVideoScreen$lambda$33(State<? extends List<Pair<String, Integer>>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List RabbitVideoScreen$lambda$32$0(State $filtered$delegate) {
        ArrayList arrayList;
        Iterable iterableRabbitVideoScreen$lambda$31 = RabbitVideoScreen$lambda$31($filtered$delegate);
        Map linkedHashMap = new LinkedHashMap();
        for (Object obj : iterableRabbitVideoScreen$lambda$31) {
            String folder = ((LocalVideoItem) obj).getFolder();
            Object obj2 = linkedHashMap.get(folder);
            if (obj2 == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(folder, arrayList);
            } else {
                arrayList = obj2;
            }
            ((List) arrayList).add(obj);
        }
        Iterable<Map.Entry> iterableSortedWith = CollectionsKt.sortedWith(linkedHashMap.entrySet(), new Comparator() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$32$0$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((List) ((Map.Entry) t2).getValue()).size()), Integer.valueOf(((List) ((Map.Entry) t).getValue()).size()));
            }
        });
        Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableSortedWith, 10));
        for (Map.Entry entry : iterableSortedWith) {
            arrayList2.add(TuplesKt.to(entry.getKey(), Integer.valueOf(((List) entry.getValue()).size())));
        }
        return (List) arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:44:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0388  */
    public static final Unit RabbitVideoScreen$lambda$34(ColorScheme $colors, Function0 $onOpenSuiteSwitcher, final MutableState $showStreamDialog$delegate, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        Composer composer2;
        Object objRememberedValue;
        ComposerKt.sourceInformation($composer, "C247@10245L1120:RabbitVideoScreen.kt#j2uf4e");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(179803524, $changed, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous> (RabbitVideoScreen.kt:247)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(12));
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i3 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 429053124, "C257@10676L10,255@10592L172,260@10781L570:RabbitVideoScreen.kt#j2uf4e");
            TextKt.Text--4IGK_g("Video", (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), $composer, 6, 0, 65530);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1298438109, "C262@10909L27,261@10859L233,267@11113L220:RabbitVideoScreen.kt#j2uf4e");
                ComposerKt.sourceInformationMarkerStart(composer2, 1981548903, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$34$0$0$0$0($showStreamDialog$delegate);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m483getLambda$342708546$app_debug(), composer2, 805306422, 508);
                ButtonKt.OutlinedButton($onOpenSuiteSwitcher, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$35442933$app_debug(), composer2, 805306416, 508);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i7 = (i4 >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1298438109, "C262@10909L27,261@10859L233,267@11113L220:RabbitVideoScreen.kt#j2uf4e");
            ComposerKt.sourceInformationMarkerStart(composer2, 1981548903, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke() {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$34$0$0$0$0($showStreamDialog$delegate);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m483getLambda$342708546$app_debug(), composer2, 805306422, 508);
            ButtonKt.OutlinedButton($onOpenSuiteSwitcher, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$35442933$app_debug(), composer2, 805306416, 508);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$34$0$0$0$0(MutableState $showStreamDialog$delegate) {
        RabbitVideoScreen$lambda$17($showStreamDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:112:0x075a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0768  */
    /* JADX WARN: Code duplicated, block: B:120:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:36:0x01da  */
    /* JADX WARN: Code duplicated, block: B:39:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:57:0x0368  */
    /* JADX WARN: Code duplicated, block: B:60:0x0386  */
    /* JADX WARN: Code duplicated, block: B:61:0x0394  */
    /* JADX WARN: Code duplicated, block: B:67:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0449  */
    /* JADX WARN: Code duplicated, block: B:76:0x046e  */
    /* JADX WARN: Code duplicated, block: B:79:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x055f  */
    /* JADX WARN: Code duplicated, block: B:87:0x056b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0571  */
    /* JADX WARN: Code duplicated, block: B:91:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:94:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:95:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:98:0x0663  */
    public static final Unit RabbitVideoScreen$lambda$35(final State $folders$delegate, final ColorScheme $colors, final State $filtered$delegate, final MutableState $searchQuery$delegate, final MutableState $folderMode$delegate, final MutableState $selectedFolder$delegate, final MutableState $videos$delegate, final SnapshotStateMap $resumeMap, final MutableState $activeVideo$delegate, PaddingValues padding, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        Object objRememberedValue;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer;
        boolean z;
        Object objRememberedValue2;
        boolean z2;
        Object objRememberedValue3;
        boolean zChanged;
        Object objRememberedValue4;
        int iHashCode2;
        Function0 constructor2;
        Function0 function2;
        Composer composer2;
        int i2;
        Object objRememberedValue5;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation($composer, "CN(padding)277@11403L5456:RabbitVideoScreen.kt#j2uf4e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(403041679, $dirty, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous> (RabbitVideoScreen.kt:277)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding)), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor3;
                $composer.createNode(function0);
            } else {
                function0 = constructor3;
                $composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting()) {
                i = iHashCode3;
            } else {
                i = iHashCode3;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(i))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i4 = (i3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i5 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -589008230, "C287@11769L20,285@11681L408,295@12103L1097:RabbitVideoScreen.kt#j2uf4e");
                String strRabbitVideoScreen$lambda$4 = RabbitVideoScreen$lambda$4($searchQuery$delegate);
                Shape row = RabbitShapes.INSTANCE.getRow();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, -1543023251, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                objRememberedValue = $composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda10
                        public final Object invoke(Object obj) {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$0$0($searchQuery$delegate, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                OutlinedTextFieldKt.OutlinedTextField(strRabbitVideoScreen$lambda$4, (Function1) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$709316672$app_debug(), ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m478getLambda$1446810751$app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, row, (TextFieldColors) null, $composer, 113246640, 12582912, 48, 6159992);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier2 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i6 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                composer = Updater.constructor-impl($composer);
                Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                }
                Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i8 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1817729915, "C301@12383L112,305@12525L32,299@12271L304,309@12703L111,313@12844L37,307@12592L307:RabbitVideoScreen.kt#j2uf4e");
                if (RabbitVideoScreen$lambda$7($folderMode$delegate) && RabbitVideoScreen$lambda$10($selectedFolder$delegate) == null) {
                    z = true;
                } else {
                    z = false;
                }
                ComposerKt.sourceInformationMarkerStart($composer, -772644763, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                objRememberedValue2 = $composer.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$0$0($folderMode$delegate, $selectedFolder$delegate);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.FilterChip(z, (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(-822470302, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$1($videos$delegate, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 432, 0, 4088);
                if (RabbitVideoScreen$lambda$7($folderMode$delegate) || RabbitVideoScreen$lambda$10($selectedFolder$delegate) != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ComposerKt.sourceInformationMarkerStart($composer, -772634524, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                objRememberedValue3 = $composer.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object obj = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$2$0($folderMode$delegate, $selectedFolder$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue3 = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.FilterChip(z2, (Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(1905064459, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda15
                    public final Object invoke(Object obj2, Object obj3) {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$3($folders$delegate, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 432, 0, 4088);
                if (RabbitVideoScreen$lambda$10($selectedFolder$delegate) != null) {
                    $composer.startReplaceGroup(1818376667);
                    ComposerKt.sourceInformation($composer, "318@13053L25,319@13112L34,316@12966L202");
                    ComposerKt.sourceInformationMarkerStart($composer, -772623410, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                    objRememberedValue5 = $composer.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda16
                            public final Object invoke() {
                                return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$4$0($selectedFolder$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj2);
                        objRememberedValue5 = obj2;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ChipKt.FilterChip(true, (Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(1113384039, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda17
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$5($selectedFolder$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 438, 0, 4088);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1818609229);
                    $composer.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (RabbitVideoScreen$lambda$31($filtered$delegate).isEmpty()) {
                    $composer.startReplaceGroup(-587612518);
                    ComposerKt.sourceInformation($composer, "325@13256L335");
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Alignment center = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxSize$default);
                    constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i9 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function2 = constructor2;
                        $composer.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer.useNode();
                    }
                    composer2 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer2.getInserting()) {
                        i2 = 54;
                    } else {
                        i2 = 54;
                        if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                        int i10 = (i9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i11 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1044911184, "C328@13473L10,326@13354L219:RabbitVideoScreen.kt#j2uf4e");
                        TextKt.Text--4IGK_g("No local videos found on device.", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 6, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                    }
                    composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash3);
                    Updater.set-impl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i12 = (i9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i13 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1044911184, "C328@13473L10,326@13354L219:RabbitVideoScreen.kt#j2uf4e");
                    TextKt.Text--4IGK_g("No local videos found on device.", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                } else if (RabbitVideoScreen$lambda$7($folderMode$delegate) || RabbitVideoScreen$lambda$10($selectedFolder$delegate) != null) {
                    $composer.startReplaceGroup(-584669750);
                    ComposerKt.sourceInformation($composer, "386@16493L342,381@16196L639");
                    GridCells fixed = new GridCells.Fixed(2);
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                    Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                    PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(20), 7, (Object) null);
                    GridCells gridCells = fixed;
                    Arrangement.Vertical vertical3 = vertical2;
                    Arrangement.Horizontal horizontal3 = horizontal2;
                    ComposerKt.sourceInformationMarkerStart($composer, -1542871761, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                    zChanged = $composer.changed($filtered$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (!zChanged || objRememberedValue4 == Composer.Companion.getEmpty()) {
                        Object obj3 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda19
                            public final Object invoke(Object obj4) {
                                return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$4$0($filtered$delegate, $resumeMap, $activeVideo$delegate, (LazyGridScope) obj4);
                            }
                        };
                        $composer.updateRememberedValue(obj3);
                        objRememberedValue4 = obj3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    LazyGridDslKt.LazyVerticalGrid(gridCells, (Modifier) null, (LazyGridState) null, paddingValues, false, vertical3, horizontal3, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue4, $composer, 1772544, 0, 918);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-587117262);
                    ComposerKt.sourceInformation($composer, "336@13838L2320,333@13671L2487");
                    Arrangement.Vertical vertical4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    PaddingValues paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(18), 7, (Object) null);
                    Arrangement.Vertical vertical5 = vertical4;
                    ComposerKt.sourceInformationMarkerStart($composer, -1542954743, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                    boolean zChanged2 = $composer.changed($folders$delegate) | $composer.changed($colors);
                    Object objRememberedValue6 = $composer.rememberedValue();
                    if (zChanged2 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                        Object obj4 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda18
                            public final Object invoke(Object obj5) {
                                return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$3$0($folders$delegate, $colors, $selectedFolder$delegate, $folderMode$delegate, (LazyListScope) obj5);
                            }
                        };
                        $composer.updateRememberedValue(obj4);
                        objRememberedValue6 = obj4;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    LazyDslKt.LazyColumn((Modifier) null, (LazyListState) null, paddingValues2, false, vertical5, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue6, $composer, 24960, 491);
                    $composer.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer3.updateRememberedValue(Integer.valueOf(i));
            composer3.apply(Integer.valueOf(i), setCompositeKeyHash);
            Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i14 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i15 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -589008230, "C287@11769L20,285@11681L408,295@12103L1097:RabbitVideoScreen.kt#j2uf4e");
            String strRabbitVideoScreen$lambda$5 = RabbitVideoScreen$lambda$4($searchQuery$delegate);
            Shape row2 = RabbitShapes.INSTANCE.getRow();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, -1543023251, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj5) {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$0$0($searchQuery$delegate, (String) obj5);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strRabbitVideoScreen$lambda$5, (Function1) objRememberedValue, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$709316672$app_debug(), ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m478getLambda$1446810751$app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, row2, (TextFieldColors) null, $composer, 113246640, 12582912, 48, 6159992);
            Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier3 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal4, centerVertically2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifier3);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i16 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor;
                $composer.createNode(function1);
            } else {
                function1 = constructor;
                $composer.useNode();
            }
            composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer.getInserting()) {
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash4);
            Updater.set-impl(composer, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            int i17 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i18 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1817729915, "C301@12383L112,305@12525L32,299@12271L304,309@12703L111,313@12844L37,307@12592L307:RabbitVideoScreen.kt#j2uf4e");
            if (RabbitVideoScreen$lambda$7($folderMode$delegate)) {
                z = false;
            } else {
                z = false;
            }
            ComposerKt.sourceInformationMarkerStart($composer, -772644763, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$0$0($folderMode$delegate, $selectedFolder$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ChipKt.FilterChip(z, (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(-822470302, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj5, Object obj6) {
                    return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$1($videos$delegate, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 432, 0, 4088);
            if (RabbitVideoScreen$lambda$7($folderMode$delegate)) {
                z2 = false;
            } else {
                z2 = false;
            }
            ComposerKt.sourceInformationMarkerStart($composer, -772634524, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            objRememberedValue3 = $composer.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj5 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$2$0($folderMode$delegate, $selectedFolder$delegate);
                    }
                };
                $composer.updateRememberedValue(obj5);
                objRememberedValue3 = obj5;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ChipKt.FilterChip(z2, (Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(1905064459, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj6, Object obj7) {
                    return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$3($folders$delegate, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 432, 0, 4088);
            if (RabbitVideoScreen$lambda$10($selectedFolder$delegate) != null) {
                $composer.startReplaceGroup(1818376667);
                ComposerKt.sourceInformation($composer, "318@13053L25,319@13112L34,316@12966L202");
                ComposerKt.sourceInformationMarkerStart($composer, -772623410, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                objRememberedValue5 = $composer.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    Object obj6 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$4$0($selectedFolder$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj6);
                    objRememberedValue5 = obj6;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.FilterChip(true, (Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(1113384039, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda17
                    public final Object invoke(Object obj7, Object obj8) {
                        return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$1$5($selectedFolder$delegate, (Composer) obj7, ((Integer) obj8).intValue());
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 438, 0, 4088);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1818609229);
                $composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (RabbitVideoScreen$lambda$31($filtered$delegate).isEmpty()) {
                $composer.startReplaceGroup(-587612518);
                ComposerKt.sourceInformation($composer, "325@13256L335");
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment center2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxSize$default2);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i19 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor2;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer.useNode();
                }
                composer2 = Updater.constructor-impl($composer);
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer2.getInserting()) {
                    i2 = 54;
                    if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                    int i110 = (i19 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    int i111 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1044911184, "C328@13473L10,326@13354L219:RabbitVideoScreen.kt#j2uf4e");
                    TextKt.Text--4IGK_g("No local videos found on device.", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                } else {
                    i2 = 54;
                }
                composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash5);
                Updater.set-impl(composer2, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                int i112 = (i19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                int i113 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1044911184, "C328@13473L10,326@13354L219:RabbitVideoScreen.kt#j2uf4e");
                TextKt.Text--4IGK_g("No local videos found on device.", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else if (RabbitVideoScreen$lambda$7($folderMode$delegate)) {
                $composer.startReplaceGroup(-584669750);
                ComposerKt.sourceInformation($composer, "386@16493L342,381@16196L639");
                GridCells fixed2 = new GridCells.Fixed(2);
                Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                Arrangement.Vertical vertical6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                PaddingValues paddingValues3 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(20), 7, (Object) null);
                GridCells gridCells2 = fixed2;
                Arrangement.Vertical vertical7 = vertical6;
                Arrangement.Horizontal horizontal6 = horizontal5;
                ComposerKt.sourceInformationMarkerStart($composer, -1542871761, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                zChanged = $composer.changed($filtered$delegate);
                objRememberedValue4 = $composer.rememberedValue();
                if (!zChanged) {
                    Object obj7 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda19
                        public final Object invoke(Object obj8) {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$4$0($filtered$delegate, $resumeMap, $activeVideo$delegate, (LazyGridScope) obj8);
                        }
                    };
                    $composer.updateRememberedValue(obj7);
                    objRememberedValue4 = obj7;
                } else {
                    Object obj8 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda19
                        public final Object invoke(Object obj9) {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$4$0($filtered$delegate, $resumeMap, $activeVideo$delegate, (LazyGridScope) obj9);
                        }
                    };
                    $composer.updateRememberedValue(obj8);
                    objRememberedValue4 = obj8;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                LazyGridDslKt.LazyVerticalGrid(gridCells2, (Modifier) null, (LazyGridState) null, paddingValues3, false, vertical7, horizontal6, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue4, $composer, 1772544, 0, 918);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-584669750);
                ComposerKt.sourceInformation($composer, "386@16493L342,381@16196L639");
                GridCells fixed3 = new GridCells.Fixed(2);
                Arrangement.Horizontal horizontal7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                Arrangement.Vertical vertical8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                PaddingValues paddingValues4 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(20), 7, (Object) null);
                GridCells gridCells3 = fixed3;
                Arrangement.Vertical vertical9 = vertical8;
                Arrangement.Horizontal horizontal8 = horizontal7;
                ComposerKt.sourceInformationMarkerStart($composer, -1542871761, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                zChanged = $composer.changed($filtered$delegate);
                objRememberedValue4 = $composer.rememberedValue();
                if (!zChanged) {
                    Object obj9 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda19
                        public final Object invoke(Object obj10) {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$4$0($filtered$delegate, $resumeMap, $activeVideo$delegate, (LazyGridScope) obj10);
                        }
                    };
                    $composer.updateRememberedValue(obj9);
                    objRememberedValue4 = obj9;
                } else {
                    Object obj10 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda19
                        public final Object invoke(Object obj11) {
                            return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$4$0($filtered$delegate, $resumeMap, $activeVideo$delegate, (LazyGridScope) obj11);
                        }
                    };
                    $composer.updateRememberedValue(obj10);
                    objRememberedValue4 = obj10;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                LazyGridDslKt.LazyVerticalGrid(gridCells3, (Modifier) null, (LazyGridState) null, paddingValues4, false, vertical9, horizontal8, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue4, $composer, 1772544, 0, 918);
                $composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$0$0(MutableState $searchQuery$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $searchQuery$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$1$0$0(MutableState $folderMode$delegate, MutableState $selectedFolder$delegate) {
        RabbitVideoScreen$lambda$8($folderMode$delegate, false);
        $selectedFolder$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$1$1(MutableState $videos$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C305@12527L28:RabbitVideoScreen.kt#j2uf4e");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-822470302, $changed, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitVideoScreen.kt:305)");
            }
            TextKt.Text--4IGK_g("All (" + RabbitVideoScreen$lambda$1($videos$delegate).size() + ")", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$1$2$0(MutableState $folderMode$delegate, MutableState $selectedFolder$delegate) {
        RabbitVideoScreen$lambda$8($folderMode$delegate, true);
        $selectedFolder$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$1$3(State $folders$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C313@12846L33:RabbitVideoScreen.kt#j2uf4e");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1905064459, $changed, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitVideoScreen.kt:313)");
            }
            TextKt.Text--4IGK_g("Folders (" + RabbitVideoScreen$lambda$33($folders$delegate).size() + ")", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$1$4$0(MutableState $selectedFolder$delegate) {
        $selectedFolder$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$1$5(MutableState $selectedFolder$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C319@13114L30:RabbitVideoScreen.kt#j2uf4e");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1113384039, $changed, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitVideoScreen.kt:319)");
            }
            TextKt.Text--4IGK_g(RabbitVideoScreen$lambda$10($selectedFolder$delegate) + " ×", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$3$0(State $folders$delegate, final ColorScheme $colors, final MutableState $selectedFolder$delegate, final MutableState $folderMode$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List<Pair<String, Integer>> listRabbitVideoScreen$lambda$33 = RabbitVideoScreen$lambda$33($folders$delegate);
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda20
            public final Object invoke(Object obj) {
                return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$3$0$0((Pair) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$35$0$3$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m505invoke((Pair<? extends String, ? extends Integer>) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m505invoke(Pair<? extends String, ? extends Integer> pair) {
                return null;
            }
        };
        $this$LazyColumn.items(listRabbitVideoScreen$lambda$33.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$35$0$3$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(listRabbitVideoScreen$lambda$33.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$35$0$3$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke(listRabbitVideoScreen$lambda$33.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$35$0$3$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:36:0x0125  */
            /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Modifier modifier;
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int i = $dirty & 14;
                    Pair pair = (Pair) listRabbitVideoScreen$lambda$33.get(it);
                    $composer.startReplaceGroup(589941745);
                    ComposerKt.sourceInformation($composer, "C*339@13991L142,347@14410L1708,338@13944L2174:RabbitVideoScreen.kt#j2uf4e");
                    final String str = (String) pair.component1();
                    final int iIntValue = ((Number) pair.component2()).intValue();
                    Shape row = RabbitShapes.INSTANCE.getRow();
                    long j = $colors.getSurface-0d7_KjU();
                    BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), $colors.getOutlineVariant-0d7_KjU());
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -812254142, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                    boolean zChanged = $composer.changed(str);
                    Object objRememberedValue = $composer.rememberedValue();
                    if (zChanged) {
                        modifier = modifierFillMaxWidth$default;
                    } else {
                        modifier = modifierFillMaxWidth$default;
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        final ColorScheme colorScheme = $colors;
                        SurfaceKt.Surface-o_FOJdg((Function0) objRememberedValue, modifier, false, row, j, 0L, 0.0f, 0.0f, borderStroke, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1139595265, true, new Function2<Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$10$1$4$1$2$2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Code duplicated, block: B:28:0x0248  */
                            /* JADX WARN: Code duplicated, block: B:31:0x0254  */
                            /* JADX WARN: Code duplicated, block: B:32:0x025a  */
                            /* JADX WARN: Code duplicated, block: B:43:0x0371  */
                            /* JADX WARN: Code duplicated, block: B:44:0x0374  */
                            /* JADX WARN: Code duplicated, block: B:47:0x03fe  */
                            /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
                            public final void invoke(Composer $composer2, int $changed2) {
                                Function0 function0;
                                int i2;
                                int iHashCode;
                                Function0 constructor;
                                Function0 function3;
                                Composer composer;
                                String str2;
                                ComposerKt.sourceInformation($composer2, "C348@14440L1652:RabbitVideoScreen.kt#j2uf4e");
                                if (!$composer2.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1139595265, $changed2, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitVideoScreen.kt:348)");
                                }
                                Modifier modifier2 = PaddingKt.padding-VpY3zN4(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, 2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                                ColorScheme colorScheme2 = colorScheme;
                                String str3 = str;
                                int i3 = iIntValue;
                                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifier2);
                                Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                                int i4 = ((((390 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    function0 = constructor2;
                                    $composer2.createNode(function0);
                                } else {
                                    function0 = constructor2;
                                    $composer2.useNode();
                                }
                                Composer composer2 = Updater.constructor-impl($composer2);
                                Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!composer2.getInserting()) {
                                    i2 = i4;
                                    if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                                    }
                                    Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                                    int i5 = (i2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    int i6 = ((390 >> 6) & 112) | 6;
                                    RowScope rowScope = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -851894251, "C355@14835L301,361@15169L40,362@15242L820:RabbitVideoScreen.kt#j2uf4e");
                                    IconKt.Icon-ww6aTOc(FolderKt.getFolder(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), colorScheme2.getPrimary-0d7_KjU(), $composer2, 432, 0);
                                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                                    Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default);
                                    constructor = ComposeUiNode.Companion.getConstructor();
                                    int i7 = ((((0 << 3) & 112) << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function3 = constructor;
                                        $composer2.createNode(function3);
                                    } else {
                                        function3 = constructor;
                                        $composer2.useNode();
                                    }
                                    composer = Updater.constructor-impl($composer2);
                                    Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl(composer, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                                        composer.updateRememberedValue(Integer.valueOf(iHashCode));
                                        composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                                    }
                                    Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                                    int i8 = (i7 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                    int i9 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1604474021, "C365@15446L10,363@15319L379,372@15896L10,370@15735L293:RabbitVideoScreen.kt#j2uf4e");
                                    TextKt.Text--4IGK_g(str3, (Modifier) null, colorScheme2.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 0, 3120, 55290);
                                    if (i3 == 1) {
                                        str2 = "";
                                    } else {
                                        str2 = "s";
                                    }
                                    TextKt.Text--4IGK_g(i3 + " video" + str2, (Modifier) null, colorScheme2.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                i2 = i4;
                                composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                                composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
                                Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                                int i10 = (i2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i11 = ((390 >> 6) & 112) | 6;
                                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer2, -851894251, "C355@14835L301,361@15169L40,362@15242L820:RabbitVideoScreen.kt#j2uf4e");
                                IconKt.Icon-ww6aTOc(FolderKt.getFolder(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), colorScheme2.getPrimary-0d7_KjU(), $composer2, 432, 0);
                                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                                Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap currentCompositionLocalMap3 = $composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default2);
                                constructor = ComposeUiNode.Companion.getConstructor();
                                int i12 = ((((0 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    function3 = constructor;
                                    $composer2.createNode(function3);
                                } else {
                                    function3 = constructor;
                                    $composer2.useNode();
                                }
                                composer = Updater.constructor-impl($composer2);
                                Updater.set-impl(composer, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!composer.getInserting()) {
                                }
                                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
                                Updater.set-impl(composer, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                                int i13 = (i12 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                                int i14 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1604474021, "C365@15446L10,363@15319L379,372@15896L10,370@15735L293:RabbitVideoScreen.kt#j2uf4e");
                                TextKt.Text--4IGK_g(str3, (Modifier) null, colorScheme2.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 0, 3120, 55290);
                                if (i3 == 1) {
                                    str2 = "";
                                } else {
                                    str2 = "s";
                                }
                                TextKt.Text--4IGK_g(i3 + " video" + str2, (Modifier) null, colorScheme2.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), $composer, 3120, 6, 740);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    final MutableState mutableState = $selectedFolder$delegate;
                    final MutableState mutableState2 = $folderMode$delegate;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$10$1$4$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m503invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m503invoke() {
                            mutableState.setValue(str);
                            RabbitVideoScreenKt.RabbitVideoScreen$lambda$8(mutableState2, false);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    final ColorScheme colorScheme2 = $colors;
                    SurfaceKt.Surface-o_FOJdg((Function0) objRememberedValue, modifier, false, row, j, 0L, 0.0f, 0.0f, borderStroke, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1139595265, true, new Function2<Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$10$1$4$1$2$2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:28:0x0248  */
                        /* JADX WARN: Code duplicated, block: B:31:0x0254  */
                        /* JADX WARN: Code duplicated, block: B:32:0x025a  */
                        /* JADX WARN: Code duplicated, block: B:43:0x0371  */
                        /* JADX WARN: Code duplicated, block: B:44:0x0374  */
                        /* JADX WARN: Code duplicated, block: B:47:0x03fe  */
                        /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
                        public final void invoke(Composer $composer2, int $changed2) {
                            Function0 function0;
                            int i2;
                            int iHashCode;
                            Function0 constructor;
                            Function0 function3;
                            Composer composer;
                            String str2;
                            ComposerKt.sourceInformation($composer2, "C348@14440L1652:RabbitVideoScreen.kt#j2uf4e");
                            if (!$composer2.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1139595265, $changed2, -1, "com.universalbrowser.app.ui.video.RabbitVideoScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitVideoScreen.kt:348)");
                            }
                            Modifier modifier2 = PaddingKt.padding-VpY3zN4(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, 2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                            ColorScheme colorScheme3 = colorScheme2;
                            String str3 = str;
                            int i3 = iIntValue;
                            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifier2);
                            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                            int i4 = ((((390 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function0 = constructor2;
                                $composer2.createNode(function0);
                            } else {
                                function0 = constructor2;
                                $composer2.useNode();
                            }
                            Composer composer2 = Updater.constructor-impl($composer2);
                            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!composer2.getInserting()) {
                                i2 = i4;
                                if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                                }
                                Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                                int i10 = (i2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i11 = ((390 >> 6) & 112) | 6;
                                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer2, -851894251, "C355@14835L301,361@15169L40,362@15242L820:RabbitVideoScreen.kt#j2uf4e");
                                IconKt.Icon-ww6aTOc(FolderKt.getFolder(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), colorScheme3.getPrimary-0d7_KjU(), $composer2, 432, 0);
                                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                                Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap currentCompositionLocalMap3 = $composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default2);
                                constructor = ComposeUiNode.Companion.getConstructor();
                                int i12 = ((((0 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    function3 = constructor;
                                    $composer2.createNode(function3);
                                } else {
                                    function3 = constructor;
                                    $composer2.useNode();
                                }
                                composer = Updater.constructor-impl($composer2);
                                Updater.set-impl(composer, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
                                }
                                Updater.set-impl(composer, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                                int i13 = (i12 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                                int i14 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1604474021, "C365@15446L10,363@15319L379,372@15896L10,370@15735L293:RabbitVideoScreen.kt#j2uf4e");
                                TextKt.Text--4IGK_g(str3, (Modifier) null, colorScheme3.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 0, 3120, 55290);
                                if (i3 == 1) {
                                    str2 = "";
                                } else {
                                    str2 = "s";
                                }
                                TextKt.Text--4IGK_g(i3 + " video" + str2, (Modifier) null, colorScheme3.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            i2 = i4;
                            composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                            composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
                            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                            int i15 = (i2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i16 = ((390 >> 6) & 112) | 6;
                            RowScope rowScope3 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, -851894251, "C355@14835L301,361@15169L40,362@15242L820:RabbitVideoScreen.kt#j2uf4e");
                            IconKt.Icon-ww6aTOc(FolderKt.getFolder(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), colorScheme3.getPrimary-0d7_KjU(), $composer2, 432, 0);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                            Modifier modifierWeight$default3 = RowScope.weight$default(rowScope3, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap currentCompositionLocalMap4 = $composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default3);
                            constructor = ComposeUiNode.Companion.getConstructor();
                            int i17 = ((((0 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function3 = constructor;
                                $composer2.createNode(function3);
                            } else {
                                function3 = constructor;
                                $composer2.useNode();
                            }
                            composer = Updater.constructor-impl($composer2);
                            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!composer.getInserting()) {
                            }
                            composer.updateRememberedValue(Integer.valueOf(iHashCode));
                            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash4);
                            Updater.set-impl(composer, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                            int i18 = (i17 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                            int i19 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1604474021, "C365@15446L10,363@15319L379,372@15896L10,370@15735L293:RabbitVideoScreen.kt#j2uf4e");
                            TextKt.Text--4IGK_g(str3, (Modifier) null, colorScheme3.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 0, 3120, 55290);
                            if (i3 == 1) {
                                str2 = "";
                            } else {
                                str2 = "s";
                            }
                            TextKt.Text--4IGK_g(i3 + " video" + str2, (Modifier) null, colorScheme3.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), $composer, 3120, 6, 740);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RabbitVideoScreen$lambda$35$0$3$0$0(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitVideoScreen$lambda$35$0$4$0(State $filtered$delegate, final SnapshotStateMap $resumeMap, final MutableState $activeVideo$delegate, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final List<LocalVideoItem> listRabbitVideoScreen$lambda$31 = RabbitVideoScreen$lambda$31($filtered$delegate);
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return RabbitVideoScreenKt.RabbitVideoScreen$lambda$35$0$4$0$0((LocalVideoItem) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$35$0$4$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m506invoke((LocalVideoItem) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m506invoke(LocalVideoItem localVideoItem) {
                return null;
            }
        };
        $this$LazyVerticalGrid.items(listRabbitVideoScreen$lambda$31.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$35$0$4$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(listRabbitVideoScreen$lambda$31.get(index));
            }
        }, (Function2) null, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$35$0$4$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke(listRabbitVideoScreen$lambda$31.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$lambda$35$0$4$0$$inlined$items$default$5
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyGridItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "CN(it)539@23988L22:LazyGridDsl.kt#7791vq");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1117249557, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:539)");
                }
                int i = $dirty & 14;
                final LocalVideoItem localVideoItem = (LocalVideoItem) listRabbitVideoScreen$lambda$31.get(it);
                $composer.startReplaceGroup(178009382);
                ComposerKt.sourceInformation($composer, "CN(item)*391@16747L22,388@16582L213:RabbitVideoScreen.kt#j2uf4e");
                Float f = (Float) $resumeMap.get(Long.valueOf(localVideoItem.getId()));
                float fFloatValue = f != null ? f.floatValue() : 0.0f;
                ComposerKt.sourceInformationMarkerStart($composer, -1102631330, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                boolean zChangedInstance = $composer.changedInstance(localVideoItem);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    final MutableState mutableState = $activeVideo$delegate;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$10$1$5$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m504invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m504invoke() {
                            mutableState.setValue(localVideoItem);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                RabbitVideoScreenKt.VideoGridCard(localVideoItem, fFloatValue, (Function0) objRememberedValue, $composer, (i >> 3) & 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RabbitVideoScreen$lambda$35$0$4$0$0(LocalVideoItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VideoGridCard(final LocalVideoItem item, final float resumeProgress, Function0<Unit> function0, Composer $composer, final int $changed) {
        final Function0<Unit> function1 = function0;
        Composer $composer2 = $composer.startRestartGroup(169774583);
        ComposerKt.sourceInformation($composer2, "C(VideoGridCard)N(item,resumeProgress,onClick)406@17020L11,407@17056L237,419@17511L2339,413@17299L2551:RabbitVideoScreen.kt#j2uf4e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(resumeProgress) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(169774583, $dirty, -1, "com.universalbrowser.app.ui.video.VideoGridCard (RabbitVideoScreen.kt:405)");
            }
            final ColorScheme colors = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable);
            long durationMs = item.getDurationMs();
            ComposerKt.sourceInformationMarkerStart($composer2, -55377404, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            boolean zChanged = $composer2.changed(durationMs);
            Object objRememberedValue = $composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = RangesKt.coerceAtLeast((int) (item.getDurationMs() / 60000), 0) + ":" + StringsKt.padStart(String.valueOf(RangesKt.coerceAtLeast((int) ((item.getDurationMs() % 60000) / 1000), 0)), 2, '0');
                $composer2.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            final String durationLabel = (String) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            function1 = function0;
            SurfaceKt.Surface-o_FOJdg(function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, RabbitShapes.INSTANCE.getTile(), colors.getSurface-0d7_KjU(), 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), colors.getOutlineVariant-0d7_KjU()), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(207375938, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj2, Object obj3) {
                    return RabbitVideoScreenKt.VideoGridCard$lambda$1(colors, resumeProgress, item, durationLabel, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, (($dirty >> 6) & 14) | 3120, 6, 740);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda26
                public final Object invoke(Object obj2, Object obj3) {
                    return RabbitVideoScreenKt.VideoGridCard$lambda$2(item, resumeProgress, function1, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:31:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:32:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:43:0x033a  */
    /* JADX WARN: Code duplicated, block: B:45:0x035b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0366  */
    /* JADX WARN: Code duplicated, block: B:49:0x0369  */
    /* JADX WARN: Code duplicated, block: B:52:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x043d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0449  */
    /* JADX WARN: Code duplicated, block: B:59:0x044f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0480  */
    /* JADX WARN: Code duplicated, block: B:65:0x0493  */
    /* JADX WARN: Code duplicated, block: B:66:0x0496  */
    /* JADX WARN: Code duplicated, block: B:70:0x059e  */
    public static final Unit VideoGridCard$lambda$1(ColorScheme $colors, final float $resumeProgress, final LocalVideoItem $item, String $durationLabel, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer;
        int i2;
        int iHashCode2;
        Function0 constructor2;
        Function0 function2;
        Composer composer2;
        Composer composer3;
        boolean zChanged;
        Object objRememberedValue;
        ComposerKt.sourceInformation($composer, "C420@17521L2323:RabbitVideoScreen.kt#j2uf4e");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(207375938, $changed, -1, "com.universalbrowser.app.ui.video.VideoGridCard.<anonymous> (RabbitVideoScreen.kt:420)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i3 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor3;
                $composer.createNode(function0);
            } else {
                function0 = constructor3;
                $composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting()) {
                i = 0;
            } else {
                i = 0;
                if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode3))) {
                }
                Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i4 = (i3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i5 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 718252439, "C421@17542L1100,459@19039L795:RabbitVideoScreen.kt#j2uf4e");
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(96)), $colors.getSurfaceVariant-0d7_KjU(), (Shape) null, 2, (Object) null);
                Alignment center = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                composer = Updater.constructor-impl($composer);
                Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                }
                Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i8 = ((48 >> 6) & 112) | 6;
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1639614141, "C428@17794L227,440@18311L317,434@18038L590:RabbitVideoScreen.kt#j2uf4e");
                IconKt.Icon-ww6aTOc(VideoLibraryKt.getVideoLibrary(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), $colors.getPrimary-0d7_KjU(), $composer, 432, 0);
                SurfaceKt.Surface-T9BRK9s(PaddingKt.padding-3ABfNKs(boxScope.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(8)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(183120601, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda11
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitVideoScreenKt.VideoGridCard$lambda$1$0$0$0($item, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, $composer, 54), $composer, 12583296, 120);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if ($resumeProgress > 0.02f) {
                    $composer.startReplaceGroup(719323891);
                    ComposerKt.sourceInformation($composer, "451@18757L18,450@18701L311");
                    ComposerKt.sourceInformationMarkerStart($composer, -1500814614, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                    zChanged = $composer.changed($resumeProgress);
                    objRememberedValue = $composer.rememberedValue();
                    if (!zChanged) {
                        i2 = 54;
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) objRememberedValue, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(3)), $colors.getPrimary-0d7_KjU(), $colors.getSurfaceVariant-0d7_KjU(), 0, 0.0f, (Function1) null, $composer, 48, 112);
                        $composer.endReplaceGroup();
                    } else {
                        i2 = 54;
                    }
                    Object obj = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return Float.valueOf(RabbitVideoScreenKt.VideoGridCard$lambda$1$0$1$0($resumeProgress));
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) objRememberedValue, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(3)), $colors.getPrimary-0d7_KjU(), $colors.getSurfaceVariant-0d7_KjU(), 0, 0.0f, (Function1) null, $composer, 48, 112);
                    $composer.endReplaceGroup();
                } else {
                    i2 = 54;
                    $composer.startReplaceGroup(719653514);
                    $composer.endReplaceGroup();
                }
                Modifier modifier3 = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12));
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((i2 >> 3) & 14) | ((i2 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifier3);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i9 = ((((i2 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor2;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer.useNode();
                }
                composer2 = Updater.constructor-impl($composer);
                Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer3 = $composer;
                    if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i10 = (i9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i11 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1181865627, "C465@19283L10,463@19196L312,473@19640L10,471@19525L295:RabbitVideoScreen.kt#j2uf4e");
                    TextKt.Text--4IGK_g($item.getTitle(), (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 196608, 3120, 55258);
                    TextKt.Text--4IGK_g($item.getFolder() + " · " + $durationLabel, (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3 = $composer;
                }
                composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash3);
                Updater.set-impl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i12 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i13 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1181865627, "C465@19283L10,463@19196L312,473@19640L10,471@19525L295:RabbitVideoScreen.kt#j2uf4e");
                TextKt.Text--4IGK_g($item.getTitle(), (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 196608, 3120, 55258);
                TextKt.Text--4IGK_g($item.getFolder() + " · " + $durationLabel, (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer4.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash);
            Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i14 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i15 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 718252439, "C421@17542L1100,459@19039L795:RabbitVideoScreen.kt#j2uf4e");
            Modifier modifier4 = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(96)), $colors.getSurfaceVariant-0d7_KjU(), (Shape) null, 2, (Object) null);
            Alignment center2 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifier4);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i16 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor;
                $composer.createNode(function1);
            } else {
                function1 = constructor;
                $composer.useNode();
            }
            composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer.getInserting()) {
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash4);
            Updater.set-impl(composer, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            int i17 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i18 = ((48 >> 6) & 112) | 6;
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1639614141, "C428@17794L227,440@18311L317,434@18038L590:RabbitVideoScreen.kt#j2uf4e");
            IconKt.Icon-ww6aTOc(VideoLibraryKt.getVideoLibrary(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), $colors.getPrimary-0d7_KjU(), $composer, 432, 0);
            SurfaceKt.Surface-T9BRK9s(PaddingKt.padding-3ABfNKs(boxScope2.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(8)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(183120601, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj2, Object obj3) {
                    return RabbitVideoScreenKt.VideoGridCard$lambda$1$0$0$0($item, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 12583296, 120);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if ($resumeProgress > 0.02f) {
                $composer.startReplaceGroup(719323891);
                ComposerKt.sourceInformation($composer, "451@18757L18,450@18701L311");
                ComposerKt.sourceInformationMarkerStart($composer, -1500814614, "CC(remember):RabbitVideoScreen.kt#9igjgp");
                zChanged = $composer.changed($resumeProgress);
                objRememberedValue = $composer.rememberedValue();
                if (!zChanged) {
                    i2 = 54;
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) objRememberedValue, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(3)), $colors.getPrimary-0d7_KjU(), $colors.getSurfaceVariant-0d7_KjU(), 0, 0.0f, (Function1) null, $composer, 48, 112);
                    $composer.endReplaceGroup();
                } else {
                    i2 = 54;
                }
                Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda22
                    public final Object invoke() {
                        return Float.valueOf(RabbitVideoScreenKt.VideoGridCard$lambda$1$0$1$0($resumeProgress));
                    }
                };
                $composer.updateRememberedValue(obj2);
                objRememberedValue = obj2;
                ComposerKt.sourceInformationMarkerEnd($composer);
                ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) objRememberedValue, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(3)), $colors.getPrimary-0d7_KjU(), $colors.getSurfaceVariant-0d7_KjU(), 0, 0.0f, (Function1) null, $composer, 48, 112);
                $composer.endReplaceGroup();
            } else {
                i2 = 54;
                $composer.startReplaceGroup(719653514);
                $composer.endReplaceGroup();
            }
            Modifier modifier5 = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12));
            Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(vertical2, Alignment.Companion.getStart(), $composer, ((i2 >> 3) & 14) | ((i2 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifier5);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i19 = ((((i2 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor2;
                $composer.createNode(function2);
            } else {
                function2 = constructor2;
                $composer.useNode();
            }
            composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer2.getInserting()) {
                composer3 = $composer;
                if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer2, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                int i110 = (i19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                int i111 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1181865627, "C465@19283L10,463@19196L312,473@19640L10,471@19525L295:RabbitVideoScreen.kt#j2uf4e");
                TextKt.Text--4IGK_g($item.getTitle(), (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 196608, 3120, 55258);
                TextKt.Text--4IGK_g($item.getFolder() + " · " + $durationLabel, (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = $composer;
            }
            composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash5);
            Updater.set-impl(composer2, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
            int i112 = (i19 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
            int i113 = ((i2 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1181865627, "C465@19283L10,463@19196L312,473@19640L10,471@19525L295:RabbitVideoScreen.kt#j2uf4e");
            TextKt.Text--4IGK_g($item.getTitle(), (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 196608, 3120, 55258);
            TextKt.Text--4IGK_g($item.getFolder() + " · " + $durationLabel, (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoGridCard$lambda$1$0$0$0(LocalVideoItem $item, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C443@18433L10,441@18333L277:RabbitVideoScreen.kt#j2uf4e");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(183120601, $changed, -1, "com.universalbrowser.app.ui.video.VideoGridCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitVideoScreen.kt:441)");
            }
            TextKt.Text--4IGK_g($item.getResolution(), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(6), Dp.constructor-impl(2)), Color.Companion.getWhite-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 432, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float VideoGridCard$lambda$1$0$1$0(float $resumeProgress) {
        return $resumeProgress;
    }

    /* JADX WARN: Code duplicated, block: B:211:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:212:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:223:0x0942  */
    /* JADX WARN: Code duplicated, block: B:227:0x094e  */
    /* JADX WARN: Code duplicated, block: B:231:0x097e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0988  */
    private static final void ProVideoPlayerView(final LocalVideoItem video, final VlcMediaPlayerEngine vlcEngine, final float initialProgress, final Function1<? super Float, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2;
        int i;
        Uri uri;
        String str;
        MutableFloatState speed$delegate;
        MutableState hudMessage$delegate;
        RabbitVideoScreenKt$ProVideoPlayerView$3$1 rabbitVideoScreenKt$ProVideoPlayerView$3$1;
        final MutableState hudMessage$delegate2;
        final Function1<? super Float, Unit> function3;
        Composer $composer3;
        boolean z;
        Function0 function4;
        Composer composer;
        Composer composer2;
        boolean zChangedInstance;
        RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1 rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue;
        boolean zChangedInstance2;
        RabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1 rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue;
        RabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1 rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue;
        boolean zChangedInstance3;
        Object objRememberedValue;
        boolean zChangedInstance4;
        Object objRememberedValue2;
        boolean zChangedInstance5;
        Object objRememberedValue3;
        Composer $composer4 = $composer.startRestartGroup(-583591383);
        ComposerKt.sourceInformation($composer4, "C(ProVideoPlayerView)N(video,vlcEngine,initialProgress,onSaveProgress,onEnterPipMode,onBack)492@20117L7,494@20188L77,495@20293L33,496@20351L34,497@20407L33,498@20461L49,499@20528L36,500@20588L33,501@20644L42,503@20706L345,512@21069L56,514@21157L196,514@21131L222,522@21405L125,522@21359L171,529@21563L105,529@21536L132,536@21695L287,536@21674L308,546@22011L244,546@21988L267,555@22261L11414:RabbitVideoScreen.kt#j2uf4e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(video) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changedInstance(vlcEngine) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(initialProgress) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer4.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer4.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer4.changedInstance(function2) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ($composer4.shouldExecute((74899 & $dirty2) != 74898, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-583591383, $dirty2, -1, "com.universalbrowser.app.ui.video.ProVideoPlayerView (RabbitVideoScreen.kt:491)");
            }
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Context context = (Context) objConsume;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            ComposerKt.sourceInformationMarkerStart($composer4, 1809406838, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue4 = $composer4.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                Object systemService = context.getSystemService("audio");
                Object obj = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                $composer4.updateRememberedValue(obj);
                objRememberedValue4 = obj;
            }
            AudioManager audioManager = (AudioManager) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809410154, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue5 = $composer4.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue5 = objMutableStateOf$default;
            }
            final MutableState controlsVisible$delegate = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809412011, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue6 = $composer4.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue6 = objMutableStateOf$default2;
            }
            final MutableState screenLocked$delegate = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809413802, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue7 = $composer4.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue7 = objMutableStateOf$default3;
            }
            final MutableState isPlaying$delegate = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809415546, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue8 = $composer4.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                Object objMutableFloatStateOf = PrimitiveSnapshotStateKt.mutableFloatStateOf(initialProgress);
                $composer4.updateRememberedValue(objMutableFloatStateOf);
                objRememberedValue8 = objMutableFloatStateOf;
            }
            MutableFloatState position$delegate = (MutableFloatState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809417677, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue9 = $composer4.rememberedValue();
            if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                Object objMutableFloatStateOf2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                $composer4.updateRememberedValue(objMutableFloatStateOf2);
                objRememberedValue9 = objMutableFloatStateOf2;
            }
            MutableFloatState speed$delegate2 = (MutableFloatState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809419594, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue10 = $composer4.rememberedValue();
            if (objRememberedValue10 == Composer.Companion.getEmpty()) {
                Object objMutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer4.updateRememberedValue(objMutableIntStateOf);
                objRememberedValue10 = objMutableIntStateOf;
            }
            final MutableIntState aspectIndex$delegate = (MutableIntState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809421395, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue11 = $composer4.rememberedValue();
            if (objRememberedValue11 == Composer.Companion.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(objRememberedValue11);
            }
            MutableState hudMessage$delegate3 = (MutableState) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809423682, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue12 = $composer4.rememberedValue();
            if (objRememberedValue12 == Composer.Companion.getEmpty()) {
                i = 3;
                objRememberedValue12 = CollectionsKt.listOf(new Pair[]{TuplesKt.to(MediaPlayer.ScaleType.SURFACE_BEST_FIT, "Best Fit"), TuplesKt.to(MediaPlayer.ScaleType.SURFACE_FILL, "Fill"), TuplesKt.to(MediaPlayer.ScaleType.SURFACE_16_9, "16:9"), TuplesKt.to(MediaPlayer.ScaleType.SURFACE_4_3, "4:3"), TuplesKt.to(MediaPlayer.ScaleType.SURFACE_ORIGINAL, "Original")});
                $composer4.updateRememberedValue(objRememberedValue12);
            } else {
                i = 3;
            }
            final List aspects = (List) objRememberedValue12;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809435009, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            Object objRememberedValue13 = $composer4.rememberedValue();
            if (objRememberedValue13 == Composer.Companion.getEmpty()) {
                Object objListOf = CollectionsKt.listOf(new Float[]{Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f), Float.valueOf(3.0f)});
                $composer4.updateRememberedValue(objListOf);
                objRememberedValue13 = objListOf;
            }
            final List speeds = (List) objRememberedValue13;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Uri uri2 = video.getUri();
            ComposerKt.sourceInformationMarkerStart($composer4, 1809437965, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            boolean zChangedInstance6 = $composer4.changedInstance(vlcEngine) | $composer4.changedInstance(video) | (($dirty2 & 896) == 256);
            Object objRememberedValue14 = $composer4.rememberedValue();
            if (zChangedInstance6 || objRememberedValue14 == Composer.Companion.getEmpty()) {
                uri = uri2;
                str = "CC(remember):RabbitVideoScreen.kt#9igjgp";
                speed$delegate = speed$delegate2;
                objRememberedValue14 = new RabbitVideoScreenKt$ProVideoPlayerView$1$1(vlcEngine, video, initialProgress, speed$delegate2, null);
                $composer4.updateRememberedValue(objRememberedValue14);
            } else {
                uri = uri2;
                speed$delegate = speed$delegate2;
                str = "CC(remember):RabbitVideoScreen.kt#9igjgp";
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            EffectsKt.LaunchedEffect(uri, (Function2) objRememberedValue14, $composer4, 0);
            Boolean boolValueOf = Boolean.valueOf(ProVideoPlayerView$lambda$2(controlsVisible$delegate));
            Boolean boolValueOf2 = Boolean.valueOf(ProVideoPlayerView$lambda$5(screenLocked$delegate));
            ComposerKt.sourceInformationMarkerStart($composer4, 1809445830, str);
            Object objRememberedValue15 = $composer4.rememberedValue();
            if (objRememberedValue15 == Composer.Companion.getEmpty()) {
                Object obj2 = (Function2) new RabbitVideoScreenKt$ProVideoPlayerView$2$1(controlsVisible$delegate, screenLocked$delegate, null);
                $composer4.updateRememberedValue(obj2);
                objRememberedValue15 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) objRememberedValue15, $composer4, 0);
            String strProVideoPlayerView$lambda$20 = ProVideoPlayerView$lambda$20(hudMessage$delegate3);
            ComposerKt.sourceInformationMarkerStart($composer4, 1809450866, str);
            Object objRememberedValue16 = $composer4.rememberedValue();
            if (objRememberedValue16 == Composer.Companion.getEmpty()) {
                hudMessage$delegate = hudMessage$delegate3;
                rabbitVideoScreenKt$ProVideoPlayerView$3$1 = new RabbitVideoScreenKt$ProVideoPlayerView$3$1(hudMessage$delegate, null);
                $composer4.updateRememberedValue(rabbitVideoScreenKt$ProVideoPlayerView$3$1);
            } else {
                hudMessage$delegate = hudMessage$delegate3;
                rabbitVideoScreenKt$ProVideoPlayerView$3$1 = objRememberedValue16;
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            EffectsKt.LaunchedEffect(strProVideoPlayerView$lambda$20, (Function2) rabbitVideoScreenKt$ProVideoPlayerView$3$1, $composer4, 0);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, 1809455272, str);
            boolean zChangedInstance7 = $composer4.changedInstance(vlcEngine) | (($dirty2 & 7168) == 2048);
            RabbitVideoScreenKt$ProVideoPlayerView$4$1 rabbitVideoScreenKt$ProVideoPlayerView$4$1RememberedValue = $composer4.rememberedValue();
            if (zChangedInstance7 || rabbitVideoScreenKt$ProVideoPlayerView$4$1RememberedValue == Composer.Companion.getEmpty()) {
                hudMessage$delegate2 = hudMessage$delegate;
                function3 = function1;
                position$delegate = position$delegate;
                rabbitVideoScreenKt$ProVideoPlayerView$4$1RememberedValue = new RabbitVideoScreenKt$ProVideoPlayerView$4$1(vlcEngine, function1, position$delegate, isPlaying$delegate, null);
                $composer4.updateRememberedValue(rabbitVideoScreenKt$ProVideoPlayerView$4$1RememberedValue);
            } else {
                function3 = function1;
                hudMessage$delegate2 = hudMessage$delegate;
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            EffectsKt.LaunchedEffect(unit, (Function2) rabbitVideoScreenKt$ProVideoPlayerView$4$1RememberedValue, $composer4, 6);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, 1809465341, str);
            boolean zChangedInstance8 = $composer4.changedInstance(vlcEngine) | (($dirty2 & 7168) == 2048);
            Object objRememberedValue17 = $composer4.rememberedValue();
            if (zChangedInstance8 || objRememberedValue17 == Composer.Companion.getEmpty()) {
                Object obj3 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj4) {
                        return RabbitVideoScreenKt.ProVideoPlayerView$lambda$28$0(vlcEngine, function3, (DisposableEffectScope) obj4);
                    }
                };
                $composer4.updateRememberedValue(obj3);
                objRememberedValue17 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            EffectsKt.DisposableEffect(unit2, (Function1) objRememberedValue17, $composer4, 6);
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer4, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(constructor);
            } else {
                $composer4.useNode();
            }
            Composer composer3 = Updater.constructor-impl($composer4);
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i4 = ((6 >> 6) & 112) | 6;
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -1332259723, "C562@22456L99,565@22581L33,560@22374L250,662@27313L438,657@27125L626,681@27953L5716,676@27761L5908:RabbitVideoScreen.kt#j2uf4e");
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer4, -1982647342, str);
            boolean zChangedInstance9 = $composer4.changedInstance(vlcEngine);
            Object objRememberedValue18 = $composer4.rememberedValue();
            if (zChangedInstance9 || objRememberedValue18 == Composer.Companion.getEmpty()) {
                Object obj4 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj5) {
                        return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$0$0(vlcEngine, (Context) obj5);
                    }
                };
                $composer4.updateRememberedValue(obj4);
                objRememberedValue18 = obj4;
            }
            Function1 function5 = (Function1) objRememberedValue18;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1982643408, str);
            boolean zChangedInstance10 = $composer4.changedInstance(vlcEngine);
            Object objRememberedValue19 = $composer4.rememberedValue();
            if (zChangedInstance10 || objRememberedValue19 == Composer.Companion.getEmpty()) {
                Object obj5 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj6) {
                        return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$1$0(vlcEngine, (VLCVideoLayout) obj6);
                    }
                };
                $composer4.updateRememberedValue(obj5);
                objRememberedValue19 = obj5;
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            AndroidView_androidKt.AndroidView(function5, modifierFillMaxSize$default, (Function1) null, (Function1) objRememberedValue19, (Function1) null, $composer4, 48, 20);
            if (ProVideoPlayerView$lambda$5(screenLocked$delegate)) {
                $composer3 = $composer4;
                z = false;
                $composer4.startReplaceGroup(-1328367116);
                ComposerKt.sourceInformation($composer4, "643@26688L103,642@26650L455");
                ComposerKt.sourceInformationMarkerStart($composer4, -1982511914, str);
                Object objRememberedValue20 = $composer4.rememberedValue();
                if (objRememberedValue20 == Composer.Companion.getEmpty()) {
                    Object obj6 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$3$0(screenLocked$delegate, controlsVisible$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(obj6);
                    objRememberedValue20 = obj6;
                }
                ComposerKt.sourceInformationMarkerEnd($composer4);
                IconButtonKt.IconButton((Function0) objRememberedValue20, SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(boxScope.align(Modifier.Companion, Alignment.Companion.getTopEnd())), Dp.constructor-impl(16)), Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$515540912$app_debug(), $composer4, 196614, 28);
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-1332125246);
                ComposerKt.sourceInformation($composer4, "570@22755L3865");
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer4, modifierFillMaxSize$default2);
                Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                int i5 = ((((6 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function4 = constructor2;
                    $composer4.createNode(function4);
                } else {
                    function4 = constructor2;
                    $composer4.useNode();
                }
                Composer composer4 = Updater.constructor-impl($composer4);
                Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer4.getInserting()) {
                    composer = $composer4;
                } else {
                    composer = $composer4;
                    if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                    int i6 = (i5 >> 6) & 14;
                    composer2 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i7 = ((6 >> 6) & 112) | 6;
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1258870397, "C575@22978L502,585@23525L640,571@22812L1371,600@24366L121,603@24532L448,596@24200L798,616@25181L482,626@25708L880,612@25015L1591:RabbitVideoScreen.kt#j2uf4e");
                    Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                    Unit unit3 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1564627356, str);
                    zChangedInstance = $composer4.changedInstance(vlcEngine);
                    rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance || rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue == Composer.Companion.getEmpty()) {
                        rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue = new RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1(vlcEngine, hudMessage$delegate2, controlsVisible$delegate);
                        composer2.updateRememberedValue(rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default, unit3, (PointerInputEventHandler) rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue);
                    Unit unit4 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1564609714, str);
                    zChangedInstance2 = composer2.changedInstance(activity);
                    rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance2 || rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue == Composer.Companion.getEmpty()) {
                        rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue = new RabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1(activity, hudMessage$delegate2);
                        composer2.updateRememberedValue(rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, unit4, (PointerInputEventHandler) rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue), composer2, 0);
                    Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                    Unit unit5 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1564583321, str);
                    rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue = composer2.rememberedValue();
                    if (rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue == Composer.Companion.getEmpty()) {
                        rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue = new RabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1(controlsVisible$delegate);
                        composer2.updateRememberedValue(rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default2, unit5, (PointerInputEventHandler) rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue);
                    Unit unit6 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1564577682, str);
                    zChangedInstance3 = $composer4.changedInstance(vlcEngine);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance3 || objRememberedValue == Composer.Companion.getEmpty()) {
                        Object obj7 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$4$1(vlcEngine, hudMessage$delegate2);
                        composer2.updateRememberedValue(obj7);
                        objRememberedValue = obj7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput2, unit6, (PointerInputEventHandler) objRememberedValue), composer2, 0);
                    Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                    Unit unit7 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1564556880, str);
                    zChangedInstance4 = $composer4.changedInstance(vlcEngine);
                    objRememberedValue2 = composer2.rememberedValue();
                    if (zChangedInstance4) {
                        $composer3 = $composer4;
                    } else {
                        $composer3 = $composer4;
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierPointerInput3 = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default3, unit7, (PointerInputEventHandler) objRememberedValue2);
                        Unit unit8 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1564539618, str);
                        zChangedInstance5 = composer2.changedInstance(audioManager);
                        objRememberedValue3 = composer2.rememberedValue();
                        if (zChangedInstance5 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object obj8 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1(audioManager, hudMessage$delegate2);
                            composer2.updateRememberedValue(obj8);
                            objRememberedValue3 = obj8;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierPointerInput4 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput3, unit8, (PointerInputEventHandler) objRememberedValue3);
                        z = false;
                        BoxKt.Box(modifierPointerInput4, composer2, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        $composer4.endReplaceGroup();
                    }
                    Object obj9 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$5$1(vlcEngine, hudMessage$delegate2, controlsVisible$delegate);
                    composer2.updateRememberedValue(obj9);
                    objRememberedValue2 = obj9;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierPointerInput5 = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default3, unit7, (PointerInputEventHandler) objRememberedValue2);
                    Unit unit9 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1564539618, str);
                    zChangedInstance5 = composer2.changedInstance(audioManager);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (zChangedInstance5) {
                        Object obj10 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1(audioManager, hudMessage$delegate2);
                        composer2.updateRememberedValue(obj10);
                        objRememberedValue3 = obj10;
                    } else {
                        Object obj11 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1(audioManager, hudMessage$delegate2);
                        composer2.updateRememberedValue(obj11);
                        objRememberedValue3 = obj11;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierPointerInput6 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput5, unit9, (PointerInputEventHandler) objRememberedValue3);
                    z = false;
                    BoxKt.Box(modifierPointerInput6, composer2, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    $composer4.endReplaceGroup();
                }
                composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i8 = (i5 >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i9 = ((6 >> 6) & 112) | 6;
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1258870397, "C575@22978L502,585@23525L640,571@22812L1371,600@24366L121,603@24532L448,596@24200L798,616@25181L482,626@25708L880,612@25015L1591:RabbitVideoScreen.kt#j2uf4e");
                Modifier modifierFillMaxHeight$default4 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                Unit unit10 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1564627356, str);
                zChangedInstance = $composer4.changedInstance(vlcEngine);
                rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance) {
                }
                rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue = new RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1(vlcEngine, hudMessage$delegate2, controlsVisible$delegate);
                composer2.updateRememberedValue(rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierPointerInput7 = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default4, unit10, (PointerInputEventHandler) rabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1RememberedValue);
                Unit unit11 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1564609714, str);
                zChangedInstance2 = composer2.changedInstance(activity);
                rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance2) {
                }
                rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue = new RabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1(activity, hudMessage$delegate2);
                composer2.updateRememberedValue(rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput7, unit11, (PointerInputEventHandler) rabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1RememberedValue), composer2, 0);
                Modifier modifierFillMaxHeight$default5 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                Unit unit12 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1564583321, str);
                rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue = composer2.rememberedValue();
                if (rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue == Composer.Companion.getEmpty()) {
                    rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue = new RabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1(controlsVisible$delegate);
                    composer2.updateRememberedValue(rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierPointerInput8 = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default5, unit12, (PointerInputEventHandler) rabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1RememberedValue);
                Unit unit13 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1564577682, str);
                zChangedInstance3 = $composer4.changedInstance(vlcEngine);
                objRememberedValue = composer2.rememberedValue();
                if (!zChangedInstance3) {
                }
                Object obj12 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$4$1(vlcEngine, hudMessage$delegate2);
                composer2.updateRememberedValue(obj12);
                objRememberedValue = obj12;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput8, unit13, (PointerInputEventHandler) objRememberedValue), composer2, 0);
                Modifier modifierFillMaxHeight$default6 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                Unit unit14 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1564556880, str);
                zChangedInstance4 = $composer4.changedInstance(vlcEngine);
                objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance4) {
                    $composer3 = $composer4;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierPointerInput9 = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default6, unit14, (PointerInputEventHandler) objRememberedValue2);
                    Unit unit15 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1564539618, str);
                    zChangedInstance5 = composer2.changedInstance(audioManager);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (zChangedInstance5) {
                        Object obj13 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1(audioManager, hudMessage$delegate2);
                        composer2.updateRememberedValue(obj13);
                        objRememberedValue3 = obj13;
                    } else {
                        Object obj14 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1(audioManager, hudMessage$delegate2);
                        composer2.updateRememberedValue(obj14);
                        objRememberedValue3 = obj14;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierPointerInput10 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput9, unit15, (PointerInputEventHandler) objRememberedValue3);
                    z = false;
                    BoxKt.Box(modifierPointerInput10, composer2, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    $composer4.endReplaceGroup();
                } else {
                    $composer3 = $composer4;
                }
                Object obj15 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$5$1(vlcEngine, hudMessage$delegate2, controlsVisible$delegate);
                composer2.updateRememberedValue(obj15);
                objRememberedValue2 = obj15;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierPointerInput11 = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default6, unit14, (PointerInputEventHandler) objRememberedValue2);
                Unit unit16 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1564539618, str);
                zChangedInstance5 = composer2.changedInstance(audioManager);
                objRememberedValue3 = composer2.rememberedValue();
                if (zChangedInstance5) {
                    Object obj16 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1(audioManager, hudMessage$delegate2);
                    composer2.updateRememberedValue(obj16);
                    objRememberedValue3 = obj16;
                } else {
                    Object obj17 = (PointerInputEventHandler) new RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1(audioManager, hudMessage$delegate2);
                    composer2.updateRememberedValue(obj17);
                    objRememberedValue3 = obj17;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierPointerInput12 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput11, unit16, (PointerInputEventHandler) objRememberedValue3);
                z = false;
                BoxKt.Box(modifierPointerInput12, composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                $composer4.endReplaceGroup();
            }
            int i10 = i;
            AnimatedVisibilityKt.AnimatedVisibility(ProVideoPlayerView$lambda$20(hudMessage$delegate2) != null ? true : z, boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, i10, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, i10, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(1677724807, true, new Function3() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj18, Object obj19, Object obj20) {
                    return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$4(hudMessage$delegate2, (AnimatedVisibilityScope) obj18, (Composer) obj19, ((Integer) obj20).intValue());
                }
            }, $composer4, 54), $composer4, 200064, 16);
            final MutableState hudMessage$delegate4 = hudMessage$delegate2;
            final MutableFloatState position$delegate2 = position$delegate;
            final MutableFloatState speed$delegate3 = speed$delegate;
            final Activity activity2 = activity;
            $composer2 = $composer3;
            AnimatedVisibilityKt.AnimatedVisibility((!ProVideoPlayerView$lambda$2(controlsVisible$delegate) || ProVideoPlayerView$lambda$5(screenLocked$delegate)) ? z : true, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-1984692674, true, new Function3() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj18, Object obj19, Object obj20) {
                    return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5(function2, video, function0, screenLocked$delegate, controlsVisible$delegate, vlcEngine, position$delegate2, aspects, speeds, activity2, isPlaying$delegate, aspectIndex$delegate, hudMessage$delegate4, speed$delegate3, (AnimatedVisibilityScope) obj18, (Composer) obj19, ((Integer) obj20).intValue());
                }
            }, $composer4, 54), $composer4, 200112, 16);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer4;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj18, Object obj19) {
                    return RabbitVideoScreenKt.ProVideoPlayerView$lambda$30(video, vlcEngine, initialProgress, function1, function0, function2, $changed, (Composer) obj18, ((Integer) obj19).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProVideoPlayerView$lambda$2(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProVideoPlayerView$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProVideoPlayerView$lambda$5(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void ProVideoPlayerView$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProVideoPlayerView$lambda$8(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProVideoPlayerView$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ProVideoPlayerView$lambda$11(MutableFloatState $position$delegate) {
        return ((FloatState) $position$delegate).getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ProVideoPlayerView$lambda$14(MutableFloatState $speed$delegate) {
        return ((FloatState) $speed$delegate).getFloatValue();
    }

    private static final int ProVideoPlayerView$lambda$17(MutableIntState $aspectIndex$delegate) {
        return ((IntState) $aspectIndex$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProVideoPlayerView$lambda$20(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ProVideoPlayerView$lambda$28$0(final VlcMediaPlayerEngine $vlcEngine, final Function1 $onSaveProgress, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$lambda$28$0$$inlined$onDispose$1
            public void dispose() {
                float position = $vlcEngine.getMediaPlayer().getPosition();
                $onSaveProgress.invoke(Float.valueOf(Float.isNaN(position) ? 0.0f : RangesKt.coerceIn(position, 0.0f, 1.0f)));
                $vlcEngine.stop();
                $vlcEngine.detachVideoLayout();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VLCVideoLayout ProVideoPlayerView$lambda$29$0$0(VlcMediaPlayerEngine $vlcEngine, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        VLCVideoLayout vLCVideoLayout = new VLCVideoLayout(ctx);
        $vlcEngine.attachVideoLayout(vLCVideoLayout);
        return vLCVideoLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$1$0(VlcMediaPlayerEngine $vlcEngine, VLCVideoLayout it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $vlcEngine.detachVideoLayout();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$3$0(MutableState $screenLocked$delegate, MutableState $controlsVisible$delegate) {
        ProVideoPlayerView$lambda$6($screenLocked$delegate, false);
        ProVideoPlayerView$lambda$3($controlsVisible$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$4(final MutableState $hudMessage$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C666@27457L284,663@27327L414:RabbitVideoScreen.kt#j2uf4e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1677724807, $changed, -1, "com.universalbrowser.app.ui.video.ProVideoPlayerView.<anonymous>.<anonymous> (RabbitVideoScreen.kt:663)");
        }
        SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-473380830, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda23
            public final Object invoke(Object obj, Object obj2) {
                return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$4$0($hudMessage$delegate, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, $composer, 54), $composer, 12583296, 121);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$4$0(MutableState $hudMessage$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C667@27475L252:RabbitVideoScreen.kt#j2uf4e");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-473380830, $changed, -1, "com.universalbrowser.app.ui.video.ProVideoPlayerView.<anonymous>.<anonymous>.<anonymous> (RabbitVideoScreen.kt:667)");
            }
            String strProVideoPlayerView$lambda$20 = ProVideoPlayerView$lambda$20($hudMessage$delegate);
            if (strProVideoPlayerView$lambda$20 == null) {
                strProVideoPlayerView$lambda$20 = "";
            }
            TextKt.Text--4IGK_g(strProVideoPlayerView$lambda$20, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8)), Color.Companion.getWhite-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 197040, 0, 131032);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:116:0x085d  */
    /* JADX WARN: Code duplicated, block: B:119:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:65:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0604  */
    /* JADX WARN: Code duplicated, block: B:69:0x060a  */
    public static final Unit ProVideoPlayerView$lambda$29$5(Function0 $onBack, LocalVideoItem $video, Function0 $onEnterPipMode, final MutableState $screenLocked$delegate, final MutableState $controlsVisible$delegate, final VlcMediaPlayerEngine $vlcEngine, final MutableFloatState $position$delegate, final List $aspects, final List $speeds, final Activity $activity, final MutableState $isPlaying$delegate, final MutableIntState $aspectIndex$delegate, final MutableState $hudMessage$delegate, final MutableFloatState $speed$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Function0 function2;
        Composer composer;
        Composer composer2;
        int iHashCode;
        Function0 constructor;
        Function0 function3;
        Composer composer3;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        boolean zChangedInstance3;
        Object objRememberedValue3;
        boolean zChangedInstance4;
        Object objRememberedValue4;
        boolean zChangedInstance5;
        Object objRememberedValue5;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C682@27967L5692:RabbitVideoScreen.kt#j2uf4e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1984692674, $changed, -1, "com.universalbrowser.app.ui.video.ProVideoPlayerView.<anonymous>.<anonymous> (RabbitVideoScreen.kt:682)");
        }
        Modifier modifier = PaddingKt.padding-3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null))), Dp.constructor-impl(12));
        Arrangement.Vertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(spaceBetween, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
        Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
        int i = ((((48 << 3) & 112) << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor2;
            $composer.createNode(function0);
        } else {
            function0 = constructor2;
            $composer.useNode();
        }
        Composer composer4 = Updater.constructor-impl($composer);
        Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
            composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
        }
        Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
        int i2 = (i >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
        int i3 = ((48 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1650784821, "C691@28329L1391,720@29738L3907:RabbitVideoScreen.kt#j2uf4e");
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
        Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
        int i4 = ((((390 << 3) & 112) << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function1 = constructor3;
            $composer.createNode(function1);
        } else {
            function1 = constructor3;
            $composer.useNode();
        }
        Composer composer5 = Updater.constructor-impl($composer);
        Updater.set-impl(composer5, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer5, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode3))) {
            composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash2);
        }
        Updater.set-impl(composer5, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
        int i5 = (i4 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        int i6 = ((390 >> 6) & 112) | 6;
        RowScope rowScope = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer, 1468208534, "C695@28497L200,701@28859L10,698@28718L337,706@29076L220,710@29363L127,709@29317L385:RabbitVideoScreen.kt#j2uf4e");
        IconButtonKt.IconButton($onBack, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$1703768821$app_debug(), $composer, 196656, 28);
        TextKt.Text--4IGK_g($video.getTitle(), RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 384, 3120, 55288);
        IconButtonKt.IconButton($onEnterPipMode, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m479getLambda$1559544468$app_debug(), $composer, 196656, 28);
        ComposerKt.sourceInformationMarkerStart($composer, -506801129, "CC(remember):RabbitVideoScreen.kt#9igjgp");
        Object objRememberedValue6 = $composer.rememberedValue();
        if (objRememberedValue6 == Composer.Companion.getEmpty()) {
            objRememberedValue6 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda41
                public final Object invoke() {
                    return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$0$0$0($screenLocked$delegate, $controlsVisible$delegate);
                }
            };
            $composer.updateRememberedValue(objRememberedValue6);
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        IconButtonKt.IconButton((Function0) objRememberedValue6, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$357830957$app_debug(), $composer, 196662, 28);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Modifier modifier2 = Modifier.Companion;
        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifier2);
        Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
        int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function2 = constructor4;
            $composer.createNode(function2);
        } else {
            function2 = constructor4;
            $composer.useNode();
        }
        Composer composer6 = Updater.constructor-impl($composer);
        Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer6, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
            composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
            composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash3);
        }
        Updater.set-impl(composer6, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
        int i8 = (i7 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
        int i9 = ((48 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 1407908151, "C723@29907L123,721@29817L235,728@30073L3554:RabbitVideoScreen.kt#j2uf4e");
        float fProVideoPlayerView$lambda$11 = ProVideoPlayerView$lambda$11($position$delegate);
        ComposerKt.sourceInformationMarkerStart($composer, 183962917, "CC(remember):RabbitVideoScreen.kt#9igjgp");
        boolean zChangedInstance6 = $composer.changedInstance($vlcEngine);
        Object objRememberedValue7 = $composer.rememberedValue();
        if (!zChangedInstance6) {
            composer = $composer;
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(fProVideoPlayerView$lambda$11, (Function1) objRememberedValue7, (Modifier) null, false, (ClosedFloatingPointRange) null, 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, composer, 0, 508);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i10 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function3 = constructor;
                composer2.createNode(function3);
            } else {
                function3 = constructor;
                composer2.useNode();
            }
            composer3 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer3, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash4);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i12 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 160113643, "C734@30381L43,736@30512L309,733@30331L490,744@30896L290,743@30846L572,754@31493L295,753@31443L564,765@32082L598,764@32032L875,780@32982L394,779@32932L673:RabbitVideoScreen.kt#j2uf4e");
            ComposerKt.sourceInformationMarkerStart(composer2, -133384007, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            zChangedInstance = composer2.changedInstance($vlcEngine);
            objRememberedValue = composer2.rememberedValue();
            if (!zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda43
                    public final Object invoke() {
                        return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$0$0($vlcEngine, $isPlaying$delegate);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(900357739, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda44
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$1($isPlaying$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerStart(composer2, -133367280, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            zChangedInstance2 = composer2.changedInstance($aspects) | composer2.changedInstance($vlcEngine);
            objRememberedValue2 = composer2.rememberedValue();
            if (!zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda45
                    public final Object invoke() {
                        return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$2$0($aspects, $vlcEngine, $aspectIndex$delegate, $hudMessage$delegate);
                    }
                };
                composer2.updateRememberedValue(obj);
                objRememberedValue2 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue2, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m480getLambda$1795183774$app_debug(), composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerStart(composer2, -133348171, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            zChangedInstance3 = composer2.changedInstance($speeds) | composer2.changedInstance($vlcEngine);
            objRememberedValue3 = composer2.rememberedValue();
            if (!zChangedInstance3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda46
                    public final Object invoke() {
                        return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$3$0($speeds, $vlcEngine, $speed$delegate, $hudMessage$delegate);
                    }
                };
                composer2.updateRememberedValue(obj2);
                objRememberedValue3 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue3, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m484getLambda$858468189$app_debug(), composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerStart(composer2, -133329020, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            zChangedInstance4 = composer2.changedInstance($vlcEngine);
            objRememberedValue4 = composer2.rememberedValue();
            if (!zChangedInstance4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                Object obj3 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$4$0($vlcEngine, $hudMessage$delegate);
                    }
                };
                composer2.updateRememberedValue(obj3);
                objRememberedValue4 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue4, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$78247396$app_debug(), composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerStart(composer2, -133300424, "CC(remember):RabbitVideoScreen.kt#9igjgp");
            zChangedInstance5 = composer2.changedInstance($activity);
            objRememberedValue5 = composer2.rememberedValue();
            if (!zChangedInstance5 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                Object obj4 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$5$0($activity);
                    }
                };
                composer2.updateRememberedValue(obj4);
                objRememberedValue5 = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue5, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$1014962981$app_debug(), composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }
        composer = $composer;
        objRememberedValue7 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda42
            public final Object invoke(Object obj5) {
                return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$0$0($vlcEngine, $position$delegate, ((Float) obj5).floatValue());
            }
        };
        $composer.updateRememberedValue(objRememberedValue7);
        ComposerKt.sourceInformationMarkerEnd(composer);
        SliderKt.Slider(fProVideoPlayerView$lambda$11, (Function1) objRememberedValue7, (Modifier) null, false, (ClosedFloatingPointRange) null, 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, composer, 0, 508);
        Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
        Arrangement.Horizontal spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
        Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
        composer2 = composer;
        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically3, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
        constructor = ComposeUiNode.Companion.getConstructor();
        int i13 = ((((438 << 3) & 112) << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer2.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer2.startReusableNode();
        if (composer2.getInserting()) {
            function3 = constructor;
            composer2.createNode(function3);
        } else {
            function3 = constructor;
            composer2.useNode();
        }
        composer3 = Updater.constructor-impl(composer2);
        Updater.set-impl(composer3, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer3, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (!composer3.getInserting()) {
        }
        composer3.updateRememberedValue(Integer.valueOf(iHashCode));
        composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash5);
        Updater.set-impl(composer3, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
        int i14 = (i13 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScope rowScope3 = RowScopeInstance.INSTANCE;
        int i15 = ((438 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart(composer2, 160113643, "C734@30381L43,736@30512L309,733@30331L490,744@30896L290,743@30846L572,754@31493L295,753@31443L564,765@32082L598,764@32032L875,780@32982L394,779@32932L673:RabbitVideoScreen.kt#j2uf4e");
        ComposerKt.sourceInformationMarkerStart(composer2, -133384007, "CC(remember):RabbitVideoScreen.kt#9igjgp");
        zChangedInstance = composer2.changedInstance($vlcEngine);
        objRememberedValue = composer2.rememberedValue();
        if (!zChangedInstance) {
        }
        objRememberedValue = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda43
            public final Object invoke() {
                return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$0$0($vlcEngine, $isPlaying$delegate);
            }
        };
        composer2.updateRememberedValue(objRememberedValue);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        IconButtonKt.IconButton((Function0) objRememberedValue, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(900357739, true, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda44
            public final Object invoke(Object obj5, Object obj6) {
                return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$1($isPlaying$delegate, (Composer) obj5, ((Integer) obj6).intValue());
            }
        }, composer2, 54), composer2, 196656, 28);
        ComposerKt.sourceInformationMarkerStart(composer2, -133367280, "CC(remember):RabbitVideoScreen.kt#9igjgp");
        zChangedInstance2 = composer2.changedInstance($aspects) | composer2.changedInstance($vlcEngine);
        objRememberedValue2 = composer2.rememberedValue();
        if (!zChangedInstance2) {
        }
        Object obj5 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda45
            public final Object invoke() {
                return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$2$0($aspects, $vlcEngine, $aspectIndex$delegate, $hudMessage$delegate);
            }
        };
        composer2.updateRememberedValue(obj5);
        objRememberedValue2 = obj5;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        IconButtonKt.IconButton((Function0) objRememberedValue2, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m480getLambda$1795183774$app_debug(), composer2, 196656, 28);
        ComposerKt.sourceInformationMarkerStart(composer2, -133348171, "CC(remember):RabbitVideoScreen.kt#9igjgp");
        zChangedInstance3 = composer2.changedInstance($speeds) | composer2.changedInstance($vlcEngine);
        objRememberedValue3 = composer2.rememberedValue();
        if (!zChangedInstance3) {
        }
        Object obj6 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda46
            public final Object invoke() {
                return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$3$0($speeds, $vlcEngine, $speed$delegate, $hudMessage$delegate);
            }
        };
        composer2.updateRememberedValue(obj6);
        objRememberedValue3 = obj6;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        IconButtonKt.IconButton((Function0) objRememberedValue3, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.m484getLambda$858468189$app_debug(), composer2, 196656, 28);
        ComposerKt.sourceInformationMarkerStart(composer2, -133329020, "CC(remember):RabbitVideoScreen.kt#9igjgp");
        zChangedInstance4 = composer2.changedInstance($vlcEngine);
        objRememberedValue4 = composer2.rememberedValue();
        if (!zChangedInstance4) {
        }
        Object obj7 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda1
            public final Object invoke() {
                return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$4$0($vlcEngine, $hudMessage$delegate);
            }
        };
        composer2.updateRememberedValue(obj7);
        objRememberedValue4 = obj7;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        IconButtonKt.IconButton((Function0) objRememberedValue4, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$78247396$app_debug(), composer2, 196656, 28);
        ComposerKt.sourceInformationMarkerStart(composer2, -133300424, "CC(remember):RabbitVideoScreen.kt#9igjgp");
        zChangedInstance5 = composer2.changedInstance($activity);
        objRememberedValue5 = composer2.rememberedValue();
        if (!zChangedInstance5) {
            Object obj8 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$5$0($activity);
                }
            };
            composer2.updateRememberedValue(obj8);
            objRememberedValue5 = obj8;
        } else {
            Object obj9 = new Function0() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return RabbitVideoScreenKt.ProVideoPlayerView$lambda$29$5$0$1$1$5$0($activity);
                }
            };
            composer2.updateRememberedValue(obj9);
            objRememberedValue5 = obj9;
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        IconButtonKt.IconButton((Function0) objRememberedValue5, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitVideoScreenKt.INSTANCE.getLambda$1014962981$app_debug(), composer2, 196656, 28);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        composer2.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$5$0$0$0$0(MutableState $screenLocked$delegate, MutableState $controlsVisible$delegate) {
        ProVideoPlayerView$lambda$6($screenLocked$delegate, true);
        ProVideoPlayerView$lambda$3($controlsVisible$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$5$0$1$0$0(VlcMediaPlayerEngine $vlcEngine, MutableFloatState $position$delegate, float it) {
        $position$delegate.setFloatValue(it);
        $vlcEngine.seekPercent(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$5$0$1$1$0$0(VlcMediaPlayerEngine $vlcEngine, MutableState $isPlaying$delegate) {
        ProVideoPlayerView$lambda$9($isPlaying$delegate, $vlcEngine.togglePlayPause());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$5$0$1$1$1(MutableState $isPlaying$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C737@30542L253:RabbitVideoScreen.kt#j2uf4e");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(900357739, $changed, -1, "com.universalbrowser.app.ui.video.ProVideoPlayerView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitVideoScreen.kt:737)");
            }
            IconKt.Icon-ww6aTOc(ProVideoPlayerView$lambda$8($isPlaying$delegate) ? PauseKt.getPause(Icons.INSTANCE.getDefault()) : PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Play or Pause", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$5$0$1$1$2$0(List $aspects, VlcMediaPlayerEngine $vlcEngine, MutableIntState $aspectIndex$delegate, MutableState $hudMessage$delegate) {
        $aspectIndex$delegate.setIntValue((ProVideoPlayerView$lambda$17($aspectIndex$delegate) + 1) % $aspects.size());
        $vlcEngine.getMediaPlayer().setVideoScale((MediaPlayer.ScaleType) ((Pair) $aspects.get(ProVideoPlayerView$lambda$17($aspectIndex$delegate))).getFirst());
        $hudMessage$delegate.setValue("Aspect: " + ((Pair) $aspects.get(ProVideoPlayerView$lambda$17($aspectIndex$delegate))).getSecond());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$5$0$1$1$3$0(List $speeds, VlcMediaPlayerEngine $vlcEngine, MutableFloatState $speed$delegate, MutableState $hudMessage$delegate) {
        int nextIdx = ($speeds.indexOf(Float.valueOf(ProVideoPlayerView$lambda$14($speed$delegate))) + 1) % $speeds.size();
        $speed$delegate.setFloatValue(((Number) $speeds.get(nextIdx)).floatValue());
        $vlcEngine.setRate(ProVideoPlayerView$lambda$14($speed$delegate));
        $hudMessage$delegate.setValue("Speed " + ProVideoPlayerView$lambda$14($speed$delegate) + "x");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    public static final Unit ProVideoPlayerView$lambda$29$5$0$1$1$4$0(VlcMediaPlayerEngine $vlcEngine, MutableState $hudMessage$delegate) {
        boolean z;
        MediaPlayer.TrackDescription next;
        MediaPlayer.TrackDescription[] tracks = $vlcEngine.getMediaPlayer().getSpuTracks();
        if (tracks == null) {
            z = true;
        } else {
            if (tracks.length == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z) {
            int length = tracks.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    next = tracks[i];
                    if (next.id != $vlcEngine.getMediaPlayer().getSpuTrack()) {
                        break;
                    }
                    i++;
                } else {
                    next = null;
                    break;
                }
            }
            if (next == null) {
                next = (MediaPlayer.TrackDescription) ArraysKt.first(tracks);
            }
            $vlcEngine.getMediaPlayer().setSpuTrack(next.id);
            $hudMessage$delegate.setValue("Subtitle: " + next.name);
        } else {
            $hudMessage$delegate.setValue("No embedded subtitles");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProVideoPlayerView$lambda$29$5$0$1$1$5$0(Activity $activity) {
        if ($activity != null) {
            $activity.setRequestedOrientation($activity.getRequestedOrientation() == 6 ? -1 : 6);
        }
        return Unit.INSTANCE;
    }
}
