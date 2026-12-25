package com.universalbrowser.app.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.universalbrowser.app.browser.BrowserUiState;
import com.universalbrowser.app.util.UrlUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.ui.BrowserScreenKt$BrowserScreen$1$1", f = "BrowserScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class BrowserScreenKt$BrowserScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $addressInput$delegate;
    final /* synthetic */ State<BrowserUiState> $uiState$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserScreenKt$BrowserScreen$1$1(State<BrowserUiState> state, MutableState<String> mutableState, Continuation<? super BrowserScreenKt$BrowserScreen$1$1> continuation) {
        super(2, continuation);
        this.$uiState$delegate = state;
        this.$addressInput$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserScreenKt$BrowserScreen$1$1(this.$uiState$delegate, this.$addressInput$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.$addressInput$delegate.setValue(UrlUtils.INSTANCE.isHomeUrl(BrowserScreenKt.BrowserScreen$lambda$0(this.$uiState$delegate).getCurrentUrl()) ? "" : BrowserScreenKt.BrowserScreen$lambda$0(this.$uiState$delegate).getCurrentUrl());
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
