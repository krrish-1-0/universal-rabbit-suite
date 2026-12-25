package com.universalbrowser.app.ui.cloner;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.universalbrowser.app.cloner.InstalledPhoneApp;
import com.universalbrowser.app.cloner.IsolatedWebCloneEngine;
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

/* JADX INFO: compiled from: RabbitClonerScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes12.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$1$1", f = "RabbitClonerScreen.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, nl = {105}, s = {}, v = 2)
final class RabbitClonerScreenKt$RabbitClonerScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<List<InstalledPhoneApp>> $phoneApps$delegate;
    final /* synthetic */ MutableState<Boolean> $showPickerDialog$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RabbitClonerScreenKt$RabbitClonerScreen$1$1(Context context, MutableState<Boolean> mutableState, MutableState<List<InstalledPhoneApp>> mutableState2, Continuation<? super RabbitClonerScreenKt$RabbitClonerScreen$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$showPickerDialog$delegate = mutableState;
        this.$phoneApps$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RabbitClonerScreenKt$RabbitClonerScreen$1$1(this.$context, this.$showPickerDialog$delegate, this.$phoneApps$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objQueryLaunchableApps;
        MutableState<List<InstalledPhoneApp>> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (RabbitClonerScreenKt.RabbitClonerScreen$lambda$1(this.$showPickerDialog$delegate) && RabbitClonerScreenKt.RabbitClonerScreen$lambda$13(this.$phoneApps$delegate).isEmpty()) {
                    MutableState<List<InstalledPhoneApp>> mutableState2 = this.$phoneApps$delegate;
                    this.L$0 = mutableState2;
                    this.label = 1;
                    objQueryLaunchableApps = IsolatedWebCloneEngine.INSTANCE.queryLaunchableApps(this.$context, (Continuation) this);
                    if (objQueryLaunchableApps == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState = mutableState2;
                    mutableState.setValue((List) objQueryLaunchableApps);
                }
                return Unit.INSTANCE;
            case 1:
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                objQueryLaunchableApps = $result;
                mutableState.setValue((List) objQueryLaunchableApps);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
