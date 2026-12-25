package com.universalbrowser.app.browser;

import com.universalbrowser.app.util.UrlUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.mozilla.geckoview.GeckoResult;
import org.mozilla.geckoview.GeckoSession;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016JI\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"com/universalbrowser/app/browser/BrowserViewModel$createConfiguredSession$1$5", "Lorg/mozilla/geckoview/GeckoSession$PermissionDelegate;", "onContentPermissionRequest", "Lorg/mozilla/geckoview/GeckoResult;", "", "session", "Lorg/mozilla/geckoview/GeckoSession;", "perm", "Lorg/mozilla/geckoview/GeckoSession$PermissionDelegate$ContentPermission;", "onMediaPermissionRequest", "", "uri", "", "video", "", "Lorg/mozilla/geckoview/GeckoSession$PermissionDelegate$MediaSource;", "audio", "callback", "Lorg/mozilla/geckoview/GeckoSession$PermissionDelegate$MediaCallback;", "(Lorg/mozilla/geckoview/GeckoSession;Ljava/lang/String;[Lorg/mozilla/geckoview/GeckoSession$PermissionDelegate$MediaSource;[Lorg/mozilla/geckoview/GeckoSession$PermissionDelegate$MediaSource;Lorg/mozilla/geckoview/GeckoSession$PermissionDelegate$MediaCallback;)V", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BrowserViewModel$createConfiguredSession$1$5 implements GeckoSession.PermissionDelegate {
    final /* synthetic */ BrowserViewModel this$0;

    BrowserViewModel$createConfiguredSession$1$5(BrowserViewModel $receiver) {
        this.this$0 = $receiver;
    }

    public GeckoResult<Integer> onContentPermissionRequest(GeckoSession session, GeckoSession.PermissionDelegate.ContentPermission perm) {
        String permLabel;
        Object value;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(perm, "perm");
        final GeckoResult<Integer> geckoResult = new GeckoResult<>();
        switch (perm.permission) {
            case 0:
                permLabel = "location";
                break;
            case 1:
                permLabel = "notifications";
                break;
            case 2:
                permLabel = "persistent storage";
                break;
            case 3:
            default:
                permLabel = "device access";
                break;
            case 4:
            case 5:
                geckoResult.complete(1);
                return geckoResult;
        }
        UrlUtils urlUtils = UrlUtils.INSTANCE;
        String str = perm.uri;
        Intrinsics.checkNotNullExpressionValue(str, "uri");
        String host = urlUtils.displayHost(str);
        MutableStateFlow mutableStateFlow = this.this$0._uiState;
        final BrowserViewModel browserViewModel = this.this$0;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, new PendingDialog.SitePermission("Site Permission Request", host + " wants to access " + permLabel + ".", new Function1() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$5$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return BrowserViewModel$createConfiguredSession$1$5.onContentPermissionRequest$lambda$0$0(browserViewModel, geckoResult, ((Boolean) obj).booleanValue());
            }
        }), null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        return geckoResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onContentPermissionRequest$lambda$0$0(BrowserViewModel this$0, GeckoResult $result, boolean allowed) {
        Object value;
        int i;
        MutableStateFlow mutableStateFlow = this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        if (allowed) {
            i = 1;
        } else {
            i = 2;
        }
        $result.complete(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    public void onMediaPermissionRequest(GeckoSession session, String uri, final GeckoSession.PermissionDelegate.MediaSource[] video, final GeckoSession.PermissionDelegate.MediaSource[] audio, final GeckoSession.PermissionDelegate.MediaCallback callback) {
        boolean z;
        boolean z2;
        Object value;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String host = UrlUtils.INSTANCE.displayHost(uri);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (video == null) {
            z = true;
        } else {
            if (video.length == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z) {
            listCreateListBuilder.add("camera");
        }
        if (audio != null) {
            z2 = audio.length == 0;
        }
        if (!z2) {
            listCreateListBuilder.add("microphone");
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), " and ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "media";
        }
        String kind = strJoinToString$default;
        MutableStateFlow mutableStateFlow = this.this$0._uiState;
        final BrowserViewModel browserViewModel = this.this$0;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, new PendingDialog.SitePermission("Camera / Mic Request", host + " is requesting access to your " + kind + ".", new Function1() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$5$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return BrowserViewModel$createConfiguredSession$1$5.onMediaPermissionRequest$lambda$3$0(browserViewModel, callback, video, audio, ((Boolean) obj).booleanValue());
            }
        }), null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMediaPermissionRequest$lambda$3$0(BrowserViewModel this$0, GeckoSession.PermissionDelegate.MediaCallback $callback, GeckoSession.PermissionDelegate.MediaSource[] $video, GeckoSession.PermissionDelegate.MediaSource[] $audio, boolean allowed) {
        Object value;
        MutableStateFlow mutableStateFlow = this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -5, 8191, null)));
        if (allowed) {
            $callback.grant($video != null ? (GeckoSession.PermissionDelegate.MediaSource) ArraysKt.firstOrNull($video) : null, $audio != null ? (GeckoSession.PermissionDelegate.MediaSource) ArraysKt.firstOrNull($audio) : null);
        } else {
            $callback.reject();
        }
        return Unit.INSTANCE;
    }
}
