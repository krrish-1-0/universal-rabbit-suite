package com.universalbrowser.app.ui.video;

import android.media.AudioManager;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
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
final class RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1 implements PointerInputEventHandler {
    final /* synthetic */ AudioManager $audioManager;
    final /* synthetic */ MutableState<String> $hudMessage$delegate;

    RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1(AudioManager audioManager, MutableState<String> mutableState) {
        this.$audioManager = audioManager;
        this.$hudMessage$delegate = mutableState;
    }

    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final AudioManager audioManager = this.$audioManager;
        final MutableState<String> mutableState = this.$hudMessage$delegate;
        Object objDetectVerticalDragGestures$default = DragGestureDetectorKt.detectVerticalDragGestures$default($this$pointerInput, (Function1) null, (Function0) null, (Function0) null, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2) {
                return RabbitVideoScreenKt$ProVideoPlayerView$6$3$6$1.invoke$lambda$0(audioManager, mutableState, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation, 7, (Object) null);
        return objDetectVerticalDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectVerticalDragGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(AudioManager $audioManager, MutableState $hudMessage$delegate, PointerInputChange pointerInputChange, float dragAmount) {
        int step;
        Intrinsics.checkNotNullParameter(pointerInputChange, "<unused var>");
        if ($audioManager == null) {
            return Unit.INSTANCE;
        }
        int max = $audioManager.getStreamMaxVolume(3);
        int cur = $audioManager.getStreamVolume(3);
        if (dragAmount < -15.0f) {
            step = 1;
        } else {
            step = dragAmount > 15.0f ? -1 : 0;
        }
        if (step != 0) {
            int next = RangesKt.coerceIn(cur + step, 0, max);
            $audioManager.setStreamVolume(3, next, 0);
            $hudMessage$delegate.setValue("Volume " + MathKt.roundToInt((next / RangesKt.coerceAtLeast(max, 1)) * 100) + "%");
        }
        return Unit.INSTANCE;
    }
}
