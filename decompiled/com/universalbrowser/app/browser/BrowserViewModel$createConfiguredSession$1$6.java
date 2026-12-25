package com.universalbrowser.app.browser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.mozilla.geckoview.GeckoResult;
import org.mozilla.geckoview.GeckoSession;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0016J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/universalbrowser/app/browser/BrowserViewModel$createConfiguredSession$1$6", "Lorg/mozilla/geckoview/GeckoSession$PromptDelegate;", "onAlertPrompt", "Lorg/mozilla/geckoview/GeckoResult;", "Lorg/mozilla/geckoview/GeckoSession$PromptDelegate$PromptResponse;", "session", "Lorg/mozilla/geckoview/GeckoSession;", "prompt", "Lorg/mozilla/geckoview/GeckoSession$PromptDelegate$AlertPrompt;", "onButtonPrompt", "Lorg/mozilla/geckoview/GeckoSession$PromptDelegate$ButtonPrompt;", "onTextPrompt", "Lorg/mozilla/geckoview/GeckoSession$PromptDelegate$TextPrompt;", "onChoicePrompt", "Lorg/mozilla/geckoview/GeckoSession$PromptDelegate$ChoicePrompt;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BrowserViewModel$createConfiguredSession$1$6 implements GeckoSession.PromptDelegate {
    final /* synthetic */ BrowserViewModel this$0;

    BrowserViewModel$createConfiguredSession$1$6(BrowserViewModel $receiver) {
        this.this$0 = $receiver;
    }

    public GeckoResult<GeckoSession.PromptDelegate.PromptResponse> onAlertPrompt(GeckoSession session, final GeckoSession.PromptDelegate.AlertPrompt prompt) {
        Object value;
        BrowserUiState browserUiState;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        final GeckoResult<GeckoSession.PromptDelegate.PromptResponse> geckoResult = new GeckoResult<>();
        MutableStateFlow mutableStateFlow = this.this$0._uiState;
        final BrowserViewModel browserViewModel = this.this$0;
        do {
            value = mutableStateFlow.getValue();
            browserUiState = (BrowserUiState) value;
            str = prompt.title;
            if (str == null) {
                str = "Page Alert";
            }
            str2 = prompt.message;
            if (str2 == null) {
                str2 = "";
            }
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, new PendingDialog.JsAlert(str, str2, new Function0() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$6$$ExternalSyntheticLambda1
            public final Object invoke() {
                return BrowserViewModel$createConfiguredSession$1$6.onAlertPrompt$lambda$0$0(browserViewModel, geckoResult, prompt);
            }
        }), null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        return geckoResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAlertPrompt$lambda$0$0(BrowserViewModel this$0, GeckoResult $result, GeckoSession.PromptDelegate.AlertPrompt $prompt) {
        Object value;
        MutableStateFlow mutableStateFlow = this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        $result.complete($prompt.dismiss());
        return Unit.INSTANCE;
    }

    public GeckoResult<GeckoSession.PromptDelegate.PromptResponse> onButtonPrompt(GeckoSession session, final GeckoSession.PromptDelegate.ButtonPrompt prompt) {
        Object value;
        BrowserUiState browserUiState;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        final GeckoResult<GeckoSession.PromptDelegate.PromptResponse> geckoResult = new GeckoResult<>();
        MutableStateFlow mutableStateFlow = this.this$0._uiState;
        final BrowserViewModel browserViewModel = this.this$0;
        do {
            value = mutableStateFlow.getValue();
            browserUiState = (BrowserUiState) value;
            str = prompt.title;
            if (str == null) {
                str = "Confirm";
            }
            str2 = prompt.message;
            if (str2 == null) {
                str2 = "";
            }
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, new PendingDialog.JsConfirm(str, str2, new Function1() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$6$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return BrowserViewModel$createConfiguredSession$1$6.onButtonPrompt$lambda$1$0(browserViewModel, geckoResult, prompt, ((Boolean) obj).booleanValue());
            }
        }), null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        return geckoResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onButtonPrompt$lambda$1$0(BrowserViewModel this$0, GeckoResult $result, GeckoSession.PromptDelegate.ButtonPrompt $prompt, boolean confirmed) {
        Object value;
        int i;
        MutableStateFlow mutableStateFlow = this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        if (confirmed) {
            i = 0;
        } else {
            i = 2;
        }
        $result.complete($prompt.confirm(i));
        return Unit.INSTANCE;
    }

    public GeckoResult<GeckoSession.PromptDelegate.PromptResponse> onTextPrompt(GeckoSession session, final GeckoSession.PromptDelegate.TextPrompt prompt) {
        Object value;
        BrowserUiState browserUiState;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        final GeckoResult<GeckoSession.PromptDelegate.PromptResponse> geckoResult = new GeckoResult<>();
        MutableStateFlow mutableStateFlow = this.this$0._uiState;
        final BrowserViewModel browserViewModel = this.this$0;
        do {
            value = mutableStateFlow.getValue();
            browserUiState = (BrowserUiState) value;
            str = prompt.title;
            if (str == null) {
                str = "Prompt";
            }
            str2 = prompt.message;
            if (str2 == null) {
                str2 = "";
            }
            str3 = prompt.defaultValue;
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, new PendingDialog.JsPrompt(str, str2, str3 != null ? str3 : "", new Function1() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$6$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return BrowserViewModel$createConfiguredSession$1$6.onTextPrompt$lambda$2$0(browserViewModel, geckoResult, prompt, (String) obj);
            }
        }), null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        return geckoResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTextPrompt$lambda$2$0(BrowserViewModel this$0, GeckoResult $result, GeckoSession.PromptDelegate.TextPrompt $prompt, String text) {
        Object value;
        MutableStateFlow mutableStateFlow = this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        $result.complete(text != null ? $prompt.confirm(text) : $prompt.dismiss());
        return Unit.INSTANCE;
    }

    public GeckoResult<GeckoSession.PromptDelegate.PromptResponse> onChoicePrompt(GeckoSession session, final GeckoSession.PromptDelegate.ChoicePrompt prompt) {
        Object value;
        BrowserUiState browserUiState;
        String str;
        Collection arrayList;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        final GeckoResult<GeckoSession.PromptDelegate.PromptResponse> geckoResult = new GeckoResult<>();
        GeckoSession.PromptDelegate.ChoicePrompt.Choice[] choiceArr = prompt.choices;
        Intrinsics.checkNotNullExpressionValue(choiceArr, "choices");
        final List choices = ArraysKt.toList(choiceArr);
        MutableStateFlow mutableStateFlow = this.this$0._uiState;
        final BrowserViewModel browserViewModel = this.this$0;
        do {
            value = mutableStateFlow.getValue();
            browserUiState = (BrowserUiState) value;
            str = prompt.title;
            if (str == null) {
                str = "Select Option";
            }
            List list = choices;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((GeckoSession.PromptDelegate.ChoicePrompt.Choice) it.next()).label);
            }
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, new PendingDialog.ChoiceDialog(str, (List) arrayList, new Function1() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$6$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return BrowserViewModel$createConfiguredSession$1$6.onChoicePrompt$lambda$3$1(browserViewModel, choices, geckoResult, prompt, ((Integer) obj).intValue());
            }
        }, new Function0() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$6$$ExternalSyntheticLambda4
            public final Object invoke() {
                return BrowserViewModel$createConfiguredSession$1$6.onChoicePrompt$lambda$3$2(browserViewModel, geckoResult, prompt);
            }
        }), null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        return geckoResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChoicePrompt$lambda$3$1(BrowserViewModel this$0, List $choices, GeckoResult $result, GeckoSession.PromptDelegate.ChoicePrompt $prompt, int index) {
        Object value;
        MutableStateFlow mutableStateFlow = this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        GeckoSession.PromptDelegate.ChoicePrompt.Choice chosen = (GeckoSession.PromptDelegate.ChoicePrompt.Choice) CollectionsKt.getOrNull($choices, index);
        if (chosen != null) {
            $result.complete($prompt.confirm(chosen));
        } else {
            $result.complete($prompt.dismiss());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChoicePrompt$lambda$3$2(BrowserViewModel this$0, GeckoResult $result, GeckoSession.PromptDelegate.ChoicePrompt $prompt) {
        Object value;
        MutableStateFlow mutableStateFlow = this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        $result.complete($prompt.dismiss());
        return Unit.INSTANCE;
    }
}
