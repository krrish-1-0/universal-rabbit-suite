package com.universalbrowser.app.browser;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/universalbrowser/app/browser/PendingDialog;", "", "SitePermission", "JsAlert", "JsConfirm", "JsPrompt", "ChoiceDialog", "Lcom/universalbrowser/app/browser/PendingDialog$ChoiceDialog;", "Lcom/universalbrowser/app/browser/PendingDialog$JsAlert;", "Lcom/universalbrowser/app/browser/PendingDialog$JsConfirm;", "Lcom/universalbrowser/app/browser/PendingDialog$JsPrompt;", "Lcom/universalbrowser/app/browser/PendingDialog$SitePermission;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PendingDialog {

    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/universalbrowser/app/browser/PendingDialog$SitePermission;", "Lcom/universalbrowser/app/browser/PendingDialog;", "title", "", "message", "onResolve", "Lkotlin/Function1;", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getOnResolve", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SitePermission implements PendingDialog {
        public static final int $stable = 0;
        private final String message;
        private final Function1<Boolean, Unit> onResolve;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SitePermission copy$default(SitePermission sitePermission, String str, String str2, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sitePermission.title;
            }
            if ((i & 2) != 0) {
                str2 = sitePermission.message;
            }
            if ((i & 4) != 0) {
                function1 = sitePermission.onResolve;
            }
            return sitePermission.copy(str, str2, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Function1<Boolean, Unit> component3() {
            return this.onResolve;
        }

        public final SitePermission copy(String title, String message, Function1<? super Boolean, Unit> onResolve) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(onResolve, "onResolve");
            return new SitePermission(title, message, onResolve);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SitePermission)) {
                return false;
            }
            SitePermission sitePermission = (SitePermission) other;
            return Intrinsics.areEqual(this.title, sitePermission.title) && Intrinsics.areEqual(this.message, sitePermission.message) && Intrinsics.areEqual(this.onResolve, sitePermission.onResolve);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.onResolve.hashCode();
        }

        public String toString() {
            return "SitePermission(title=" + this.title + ", message=" + this.message + ", onResolve=" + this.onResolve + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SitePermission(String title, String message, Function1<? super Boolean, Unit> function1) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(function1, "onResolve");
            this.title = title;
            this.message = message;
            this.onResolve = function1;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getMessage() {
            return this.message;
        }

        public final Function1<Boolean, Unit> getOnResolve() {
            return this.onResolve;
        }
    }

    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/universalbrowser/app/browser/PendingDialog$JsAlert;", "Lcom/universalbrowser/app/browser/PendingDialog;", "title", "", "message", "onDismiss", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class JsAlert implements PendingDialog {
        public static final int $stable = 0;
        private final String message;
        private final Function0<Unit> onDismiss;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JsAlert copy$default(JsAlert jsAlert, String str, String str2, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jsAlert.title;
            }
            if ((i & 2) != 0) {
                str2 = jsAlert.message;
            }
            if ((i & 4) != 0) {
                function0 = jsAlert.onDismiss;
            }
            return jsAlert.copy(str, str2, function0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Function0<Unit> component3() {
            return this.onDismiss;
        }

        public final JsAlert copy(String title, String message, Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            return new JsAlert(title, message, onDismiss);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsAlert)) {
                return false;
            }
            JsAlert jsAlert = (JsAlert) other;
            return Intrinsics.areEqual(this.title, jsAlert.title) && Intrinsics.areEqual(this.message, jsAlert.message) && Intrinsics.areEqual(this.onDismiss, jsAlert.onDismiss);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.onDismiss.hashCode();
        }

        public String toString() {
            return "JsAlert(title=" + this.title + ", message=" + this.message + ", onDismiss=" + this.onDismiss + ")";
        }

        public JsAlert(String title, String message, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(function0, "onDismiss");
            this.title = title;
            this.message = message;
            this.onDismiss = function0;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getMessage() {
            return this.message;
        }

        public final Function0<Unit> getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/universalbrowser/app/browser/PendingDialog$JsConfirm;", "Lcom/universalbrowser/app/browser/PendingDialog;", "title", "", "message", "onResult", "Lkotlin/Function1;", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getOnResult", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class JsConfirm implements PendingDialog {
        public static final int $stable = 0;
        private final String message;
        private final Function1<Boolean, Unit> onResult;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JsConfirm copy$default(JsConfirm jsConfirm, String str, String str2, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jsConfirm.title;
            }
            if ((i & 2) != 0) {
                str2 = jsConfirm.message;
            }
            if ((i & 4) != 0) {
                function1 = jsConfirm.onResult;
            }
            return jsConfirm.copy(str, str2, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Function1<Boolean, Unit> component3() {
            return this.onResult;
        }

        public final JsConfirm copy(String title, String message, Function1<? super Boolean, Unit> onResult) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(onResult, "onResult");
            return new JsConfirm(title, message, onResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsConfirm)) {
                return false;
            }
            JsConfirm jsConfirm = (JsConfirm) other;
            return Intrinsics.areEqual(this.title, jsConfirm.title) && Intrinsics.areEqual(this.message, jsConfirm.message) && Intrinsics.areEqual(this.onResult, jsConfirm.onResult);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.onResult.hashCode();
        }

        public String toString() {
            return "JsConfirm(title=" + this.title + ", message=" + this.message + ", onResult=" + this.onResult + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public JsConfirm(String title, String message, Function1<? super Boolean, Unit> function1) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(function1, "onResult");
            this.title = title;
            this.message = message;
            this.onResult = function1;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getMessage() {
            return this.message;
        }

        public final Function1<Boolean, Unit> getOnResult() {
            return this.onResult;
        }
    }

    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001f\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/universalbrowser/app/browser/PendingDialog$JsPrompt;", "Lcom/universalbrowser/app/browser/PendingDialog;", "title", "", "message", "defaultValue", "onResult", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getDefaultValue", "getOnResult", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class JsPrompt implements PendingDialog {
        public static final int $stable = 0;
        private final String defaultValue;
        private final String message;
        private final Function1<String, Unit> onResult;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JsPrompt copy$default(JsPrompt jsPrompt, String str, String str2, String str3, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jsPrompt.title;
            }
            if ((i & 2) != 0) {
                str2 = jsPrompt.message;
            }
            if ((i & 4) != 0) {
                str3 = jsPrompt.defaultValue;
            }
            if ((i & 8) != 0) {
                function1 = jsPrompt.onResult;
            }
            return jsPrompt.copy(str, str2, str3, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDefaultValue() {
            return this.defaultValue;
        }

        public final Function1<String, Unit> component4() {
            return this.onResult;
        }

        public final JsPrompt copy(String title, String message, String defaultValue, Function1<? super String, Unit> onResult) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            Intrinsics.checkNotNullParameter(onResult, "onResult");
            return new JsPrompt(title, message, defaultValue, onResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsPrompt)) {
                return false;
            }
            JsPrompt jsPrompt = (JsPrompt) other;
            return Intrinsics.areEqual(this.title, jsPrompt.title) && Intrinsics.areEqual(this.message, jsPrompt.message) && Intrinsics.areEqual(this.defaultValue, jsPrompt.defaultValue) && Intrinsics.areEqual(this.onResult, jsPrompt.onResult);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.defaultValue.hashCode()) * 31) + this.onResult.hashCode();
        }

        public String toString() {
            return "JsPrompt(title=" + this.title + ", message=" + this.message + ", defaultValue=" + this.defaultValue + ", onResult=" + this.onResult + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public JsPrompt(String title, String message, String defaultValue, Function1<? super String, Unit> function1) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            Intrinsics.checkNotNullParameter(function1, "onResult");
            this.title = title;
            this.message = message;
            this.defaultValue = defaultValue;
            this.onResult = function1;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getDefaultValue() {
            return this.defaultValue;
        }

        public final Function1<String, Unit> getOnResult() {
            return this.onResult;
        }
    }

    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/universalbrowser/app/browser/PendingDialog$ChoiceDialog;", "Lcom/universalbrowser/app/browser/PendingDialog;", "title", "", "items", "", "onSelect", "Lkotlin/Function1;", "", "", "onCancel", "Lkotlin/Function0;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getOnSelect", "()Lkotlin/jvm/functions/Function1;", "getOnCancel", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ChoiceDialog implements PendingDialog {
        public static final int $stable = 8;
        private final List<String> items;
        private final Function0<Unit> onCancel;
        private final Function1<Integer, Unit> onSelect;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChoiceDialog copy$default(ChoiceDialog choiceDialog, String str, List list, Function1 function1, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = choiceDialog.title;
            }
            if ((i & 2) != 0) {
                list = choiceDialog.items;
            }
            if ((i & 4) != 0) {
                function1 = choiceDialog.onSelect;
            }
            if ((i & 8) != 0) {
                function0 = choiceDialog.onCancel;
            }
            return choiceDialog.copy(str, list, function1, function0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<String> component2() {
            return this.items;
        }

        public final Function1<Integer, Unit> component3() {
            return this.onSelect;
        }

        public final Function0<Unit> component4() {
            return this.onCancel;
        }

        public final ChoiceDialog copy(String title, List<String> items, Function1<? super Integer, Unit> onSelect, Function0<Unit> onCancel) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(onSelect, "onSelect");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            return new ChoiceDialog(title, items, onSelect, onCancel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChoiceDialog)) {
                return false;
            }
            ChoiceDialog choiceDialog = (ChoiceDialog) other;
            return Intrinsics.areEqual(this.title, choiceDialog.title) && Intrinsics.areEqual(this.items, choiceDialog.items) && Intrinsics.areEqual(this.onSelect, choiceDialog.onSelect) && Intrinsics.areEqual(this.onCancel, choiceDialog.onCancel);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.items.hashCode()) * 31) + this.onSelect.hashCode()) * 31) + this.onCancel.hashCode();
        }

        public String toString() {
            return "ChoiceDialog(title=" + this.title + ", items=" + this.items + ", onSelect=" + this.onSelect + ", onCancel=" + this.onCancel + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ChoiceDialog(String title, List<String> list, Function1<? super Integer, Unit> function1, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(function1, "onSelect");
            Intrinsics.checkNotNullParameter(function0, "onCancel");
            this.title = title;
            this.items = list;
            this.onSelect = function1;
            this.onCancel = function0;
        }

        public final String getTitle() {
            return this.title;
        }

        public final List<String> getItems() {
            return this.items;
        }

        public final Function1<Integer, Unit> getOnSelect() {
            return this.onSelect;
        }

        public final Function0<Unit> getOnCancel() {
            return this.onCancel;
        }
    }
}
