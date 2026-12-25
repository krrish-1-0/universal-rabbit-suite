package com.universalbrowser.app.cloner;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CloneEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R!\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/universalbrowser/app/cloner/NativeVirtualAppEngine;", "Lcom/universalbrowser/app/cloner/CloneEngine;", "<init>", "()V", "engineType", "Lcom/universalbrowser/app/cloner/CloneEngineType;", "getEngineType", "()Lcom/universalbrowser/app/cloner/CloneEngineType;", "coreClass", "Ljava/lang/Class;", "getCoreClass", "()Ljava/lang/Class;", "coreClass$delegate", "Lkotlin/Lazy;", "isAvailable", "", "statusLabel", "", "installAndLaunch", "packageName", "userId", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeVirtualAppEngine implements CloneEngine {
    public static final NativeVirtualAppEngine INSTANCE = new NativeVirtualAppEngine();
    private static final CloneEngineType engineType = CloneEngineType.NATIVE_BLACKBOX;

    /* JADX INFO: renamed from: coreClass$delegate, reason: from kotlin metadata */
    private static final Lazy coreClass = LazyKt.lazy(new Function0() { // from class: com.universalbrowser.app.cloner.NativeVirtualAppEngine$$ExternalSyntheticLambda0
        public final Object invoke() {
            return NativeVirtualAppEngine.coreClass_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    private NativeVirtualAppEngine() {
    }

    @Override // com.universalbrowser.app.cloner.CloneEngine
    public CloneEngineType getEngineType() {
        return engineType;
    }

    private final Class<?> getCoreClass() {
        return (Class) coreClass.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class coreClass_delegate$lambda$0() {
        Object obj;
        NativeVirtualAppEngine nativeVirtualAppEngine = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Class.forName("top.niunaijun.blackbox.BlackBoxCore"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Class) obj;
    }

    @Override // com.universalbrowser.app.cloner.CloneEngine
    public boolean isAvailable() {
        return getCoreClass() != null;
    }

    @Override // com.universalbrowser.app.cloner.CloneEngine
    public String statusLabel() {
        return isAvailable() ? "Native + Web Engine" : "Isolated Web Engine";
    }

    public final boolean installAndLaunch(String packageName, int userId) {
        Object obj;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Class<?> coreClass2 = getCoreClass();
        if (coreClass2 == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            NativeVirtualAppEngine nativeVirtualAppEngine = this;
            Object objInvoke = coreClass2.getMethod("get", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke == null) {
                return false;
            }
            coreClass2.getMethod("installPackageAsUser", String.class, Integer.TYPE).invoke(objInvoke, packageName, Integer.valueOf(userId));
            coreClass2.getMethod("launchApk", String.class, Integer.TYPE).invoke(objInvoke, packageName, Integer.valueOf(userId));
            obj = Result.constructor-impl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }
}
