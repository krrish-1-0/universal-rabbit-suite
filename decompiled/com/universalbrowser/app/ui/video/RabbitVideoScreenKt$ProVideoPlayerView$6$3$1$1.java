package com.universalbrowser.app.ui.video;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.universalbrowser.app.media.VlcMediaPlayerEngine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RabbitVideoScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Boolean> $controlsVisible$delegate;
    final /* synthetic */ MutableState<String> $hudMessage$delegate;
    final /* synthetic */ VlcMediaPlayerEngine $vlcEngine;

    RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1(VlcMediaPlayerEngine vlcMediaPlayerEngine, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
        this.$vlcEngine = vlcMediaPlayerEngine;
        this.$hudMessage$delegate = mutableState;
        this.$controlsVisible$delegate = mutableState2;
    }

    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final VlcMediaPlayerEngine vlcMediaPlayerEngine = this.$vlcEngine;
        final MutableState<String> mutableState = this.$hudMessage$delegate;
        Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1.invoke$lambda$0(vlcMediaPlayerEngine, mutableState, (Offset) obj);
            }
        };
        final MutableState<Boolean> mutableState2 = this.$controlsVisible$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$pointerInput, function1, (Function1) null, (Function3) null, new Function1() { // from class: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return RabbitVideoScreenKt$ProVideoPlayerView$6$3$1$1.invoke$lambda$1(mutableState2, (Offset) obj);
            }
        }, continuation, 6, (Object) null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(MutableState $controlsVisible$delegate, Offset it) {
        RabbitVideoScreenKt.ProVideoPlayerView$lambda$3($controlsVisible$delegate, !RabbitVideoScreenKt.ProVideoPlayerView$lambda$2($controlsVisible$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(VlcMediaPlayerEngine $vlcEngine, MutableState $hudMessage$delegate, Offset it) {
        long curTime = $vlcEngine.getMediaPlayer().getTime();
        $vlcEngine.getMediaPlayer().setTime(RangesKt.coerceAtLeast(curTime - 10000, 0L));
        $hudMessage$delegate.setValue("-10s");
        return Unit.INSTANCE;
    }
}
