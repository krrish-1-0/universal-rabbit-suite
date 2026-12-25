package com.universalbrowser.app.ui.video;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import com.universalbrowser.app.media.VlcMediaPlayerEngine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RabbitVideoScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$4$1", f = "RabbitVideoScreen.kt", i = {}, l = {539}, m = "invokeSuspend", n = {}, nl = {540}, s = {}, v = 2)
final class RabbitVideoScreenKt$ProVideoPlayerView$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $isPlaying$delegate;
    final /* synthetic */ Function1<Float, Unit> $onSaveProgress;
    final /* synthetic */ MutableFloatState $position$delegate;
    final /* synthetic */ VlcMediaPlayerEngine $vlcEngine;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RabbitVideoScreenKt$ProVideoPlayerView$4$1(VlcMediaPlayerEngine vlcMediaPlayerEngine, Function1<? super Float, Unit> function1, MutableFloatState mutableFloatState, MutableState<Boolean> mutableState, Continuation<? super RabbitVideoScreenKt$ProVideoPlayerView$4$1> continuation) {
        super(2, continuation);
        this.$vlcEngine = vlcMediaPlayerEngine;
        this.$onSaveProgress = function1;
        this.$position$delegate = mutableFloatState;
        this.$isPlaying$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RabbitVideoScreenKt$ProVideoPlayerView$4$1(this.$vlcEngine, this.$onSaveProgress, this.$position$delegate, this.$isPlaying$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0027 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:7:0x0016
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            switch(r1) {
                case 0: goto L16;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L11:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r6
            goto L2a
        L16:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r6
        L1a:
            r2 = r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 1
            r1.label = r3
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r2 != r0) goto L2a
            return r0
        L2a:
            com.universalbrowser.app.media.VlcMediaPlayerEngine r2 = r1.$vlcEngine
            org.videolan.libvlc.MediaPlayer r2 = r2.getMediaPlayer()
            float r2 = r2.getPosition()
            androidx.compose.runtime.MutableFloatState r3 = r1.$position$delegate
            boolean r4 = java.lang.Float.isNaN(r2)
            r5 = 0
            if (r4 == 0) goto L3e
            goto L44
        L3e:
            r4 = 1065353216(0x3f800000, float:1.0)
            float r5 = kotlin.ranges.RangesKt.coerceIn(r2, r5, r4)
        L44:
            com.universalbrowser.app.ui.video.RabbitVideoScreenKt.access$ProVideoPlayerView$lambda$12(r3, r5)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r3 = r1.$isPlaying$delegate
            com.universalbrowser.app.media.VlcMediaPlayerEngine r4 = r1.$vlcEngine
            org.videolan.libvlc.MediaPlayer r4 = r4.getMediaPlayer()
            boolean r4 = r4.isPlaying()
            com.universalbrowser.app.ui.video.RabbitVideoScreenKt.access$ProVideoPlayerView$lambda$9(r3, r4)
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r3 = r1.$onSaveProgress
            androidx.compose.runtime.MutableFloatState r4 = r1.$position$delegate
            float r4 = com.universalbrowser.app.ui.video.RabbitVideoScreenKt.access$ProVideoPlayerView$lambda$11(r4)
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r4)
            r3.invoke(r4)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.universalbrowser.app.ui.video.RabbitVideoScreenKt$ProVideoPlayerView$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
