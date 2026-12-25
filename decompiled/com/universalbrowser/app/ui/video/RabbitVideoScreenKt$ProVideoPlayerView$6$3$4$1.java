package com.universalbrowser.app.ui.video;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.universalbrowser.app.media.VlcMediaPlayerEngine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RabbitVideoScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class RabbitVideoScreenKt$ProVideoPlayerView$6$3$4$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<String> $hudMessage$delegate;
    final /* synthetic */ VlcMediaPlayerEngine $vlcEngine;

    RabbitVideoScreenKt$ProVideoPlayerView$6$3$4$1(VlcMediaPlayerEngine vlcMediaPlayerEngine, MutableState<String> mutableState) {
        this.$vlcEngine = vlcMediaPlayerEngine;
        this.$hudMessage$delegate = mutableState;
    }

    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final VlcMediaPlayerEngine vlcMediaPlayerEngine = this.$vlcEngine;
        final MutableState<String> mutableState = this.$hudMessage$delegate;
        Object objDetectHorizontalDragGestures$default = DragGestureDetectorKt.detectHorizontalDragGestures$default($this$pointerInput, (Function1) null, (Function0) null, (Function0) null, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$6$3$4$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2) {
                return RabbitVideoScreenKt$ProVideoPlayerView$6$3$4$1.invoke$lambda$0(vlcMediaPlayerEngine, mutableState, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation, 7, (Object) null);
        return objDetectHorizontalDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(VlcMediaPlayerEngine $vlcEngine, MutableState $hudMessage$delegate, PointerInputChange pointerInputChange, float dragAmount) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<unused var>");
        float delta = dragAmount / 1200.0f;
        float nextPos = RangesKt.coerceIn($vlcEngine.getMediaPlayer().getPosition() + delta, 0.0f, 1.0f);
        $vlcEngine.seekPercent(nextPos);
        $hudMessage$delegate.setValue("Seek " + MathKt.roundToInt(100 * nextPos) + "%");
        return Unit.INSTANCE;
    }
}
