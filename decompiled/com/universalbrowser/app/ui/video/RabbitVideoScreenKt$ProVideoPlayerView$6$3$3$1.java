package com.universalbrowser.app.ui.video;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: RabbitVideoScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class RabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Boolean> $controlsVisible$delegate;

    RabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1(MutableState<Boolean> mutableState) {
        this.$controlsVisible$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(MutableState $controlsVisible$delegate, Offset it) {
        RabbitVideoScreenKt.ProVideoPlayerView$lambda$3($controlsVisible$delegate, !RabbitVideoScreenKt.ProVideoPlayerView$lambda$2($controlsVisible$delegate));
        return Unit.INSTANCE;
    }

    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final MutableState<Boolean> mutableState = this.$controlsVisible$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$pointerInput, (Function1) null, (Function1) null, (Function3) null, new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return RabbitVideoScreenKt$ProVideoPlayerView$6$3$3$1.invoke$lambda$0(mutableState, (Offset) obj);
            }
        }, continuation, 7, (Object) null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
