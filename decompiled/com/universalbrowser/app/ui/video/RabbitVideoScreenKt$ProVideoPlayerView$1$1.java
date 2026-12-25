package com.universalbrowser.app.ui.video;

import androidx.compose.runtime.MutableFloatState;
import com.universalbrowser.app.media.VlcMediaPlayerEngine;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: RabbitVideoScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$1$1", f = "RabbitVideoScreen.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, nl = {519}, s = {}, v = 2)
final class RabbitVideoScreenKt$ProVideoPlayerView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $initialProgress;
    final /* synthetic */ MutableFloatState $speed$delegate;
    final /* synthetic */ LocalVideoItem $video;
    final /* synthetic */ VlcMediaPlayerEngine $vlcEngine;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RabbitVideoScreenKt$ProVideoPlayerView$1$1(VlcMediaPlayerEngine vlcMediaPlayerEngine, LocalVideoItem localVideoItem, float f, MutableFloatState mutableFloatState, Continuation<? super RabbitVideoScreenKt$ProVideoPlayerView$1$1> continuation) {
        super(2, continuation);
        this.$vlcEngine = vlcMediaPlayerEngine;
        this.$video = localVideoItem;
        this.$initialProgress = f;
        this.$speed$delegate = mutableFloatState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RabbitVideoScreenKt$ProVideoPlayerView$1$1(this.$vlcEngine, this.$video, this.$initialProgress, this.$speed$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.$vlcEngine.playUri(this.$video.getUri(), false, RabbitVideoScreenKt.ProVideoPlayerView$lambda$14(this.$speed$delegate));
                if (this.$initialProgress > 0.02f) {
                    this.label = 1;
                    if (DelayKt.delay(400L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.$vlcEngine.seekPercent(this.$initialProgress);
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.$vlcEngine.seekPercent(this.$initialProgress);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
