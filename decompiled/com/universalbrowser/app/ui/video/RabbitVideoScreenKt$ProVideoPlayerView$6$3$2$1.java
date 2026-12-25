package com.universalbrowser.app.ui.video;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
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
final class RabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1 implements PointerInputEventHandler {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ MutableState<String> $hudMessage$delegate;

    RabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1(Activity activity, MutableState<String> mutableState) {
        this.$activity = activity;
        this.$hudMessage$delegate = mutableState;
    }

    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final Activity activity = this.$activity;
        final MutableState<String> mutableState = this.$hudMessage$delegate;
        Object objDetectVerticalDragGestures$default = DragGestureDetectorKt.detectVerticalDragGestures$default($this$pointerInput, (Function1) null, (Function0) null, (Function0) null, new Function2() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2) {
                return RabbitVideoScreenKt$ProVideoPlayerView$6$3$2$1.invoke$lambda$0(activity, mutableState, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation, 7, (Object) null);
        return objDetectVerticalDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectVerticalDragGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Activity $activity, MutableState $hudMessage$delegate, PointerInputChange pointerInputChange, float dragAmount) {
        Window window;
        WindowManager.LayoutParams lp;
        Intrinsics.checkNotNullParameter(pointerInputChange, "<unused var>");
        if ($activity == null || (window = $activity.getWindow()) == null || (lp = window.getAttributes()) == null) {
            return Unit.INSTANCE;
        }
        float cur = lp.screenBrightness < 0.0f ? 0.5f : lp.screenBrightness;
        float next = RangesKt.coerceIn(cur - (dragAmount / 600.0f), 0.05f, 1.0f);
        lp.screenBrightness = next;
        $activity.getWindow().setAttributes(lp);
        $hudMessage$delegate.setValue("Brightness " + MathKt.roundToInt(100 * next) + "%");
        return Unit.INSTANCE;
    }
}
