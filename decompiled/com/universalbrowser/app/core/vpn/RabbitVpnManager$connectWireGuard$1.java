package com.universalbrowser.app.core.vpn;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RabbitVpnManager.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.core.vpn.RabbitVpnManager", f = "RabbitVpnManager.kt", i = {0}, l = {67}, m = "connectWireGuard-gIAlu-s", n = {"confText"}, nl = {95}, s = {"L$0"}, v = 2)
final class RabbitVpnManager$connectWireGuard$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RabbitVpnManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RabbitVpnManager$connectWireGuard$1(RabbitVpnManager rabbitVpnManager, Continuation<? super RabbitVpnManager$connectWireGuard$1> continuation) {
        super(continuation);
        this.this$0 = rabbitVpnManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM19connectWireGuardgIAlus = this.this$0.m19connectWireGuardgIAlus(null, (Continuation) this);
        return objM19connectWireGuardgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19connectWireGuardgIAlus : Result.box-impl(objM19connectWireGuardgIAlus);
    }
}
