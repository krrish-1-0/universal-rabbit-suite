package com.universalbrowser.app.ui.video;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RabbitVideoScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.ui.video.RabbitVideoScreenKt$RabbitVideoScreen$1$1", f = "RabbitVideoScreen.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, nl = {179}, s = {}, v = 2)
final class RabbitVideoScreenKt$RabbitVideoScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<List<LocalVideoItem>> $videos$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RabbitVideoScreenKt$RabbitVideoScreen$1$1(Context context, MutableState<List<LocalVideoItem>> mutableState, Continuation<? super RabbitVideoScreenKt$RabbitVideoScreen$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$videos$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RabbitVideoScreenKt$RabbitVideoScreen$1$1(this.$context, this.$videos$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objScanDeviceVideos;
        MutableState<List<LocalVideoItem>> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MutableState<List<LocalVideoItem>> mutableState2 = this.$videos$delegate;
                this.L$0 = mutableState2;
                this.label = 1;
                objScanDeviceVideos = RabbitVideoScreenKt.scanDeviceVideos(this.$context, (Continuation) this);
                if (objScanDeviceVideos == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState = mutableState2;
                break;
                break;
            case 1:
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                objScanDeviceVideos = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState.setValue((List) objScanDeviceVideos);
        return Unit.INSTANCE;
    }
}
