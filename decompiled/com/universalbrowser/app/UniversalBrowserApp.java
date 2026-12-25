package com.universalbrowser.app;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.universalbrowser.app.data.AppearanceConfig;
import com.universalbrowser.app.data.AppearanceStore;
import com.universalbrowser.app.data.ProxyConfig;
import com.universalbrowser.app.data.ProxyStore;
import com.universalbrowser.app.data.StatsStore;
import com.yausername.ffmpeg.FFmpeg;
import com.yausername.youtubedl_android.YoutubeDL;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.geckoview.ContentBlocking;
import org.mozilla.geckoview.GeckoResult;
import org.mozilla.geckoview.GeckoRuntime;
import org.mozilla.geckoview.GeckoRuntimeSettings;
import org.mozilla.geckoview.GeckoSession;
import org.mozilla.geckoview.WebExtension;

/* JADX INFO: compiled from: UniversalBrowserApp.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes11.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\nH\u0002J\u0006\u0010$\u001a\u00020\u0005J4\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u000f2\b\b\u0002\u0010(\u001a\u00020\n2\b\b\u0002\u0010)\u001a\u00020\n2\b\b\u0002\u0010*\u001a\u00020\nJ\u0016\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\nJ\u000e\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\nJ\b\u00101\u001a\u00020\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001c¨\u00063"}, d2 = {"Lcom/universalbrowser/app/UniversalBrowserApp;", "Landroid/app/Application;", "<init>", "()V", "runtime", "Lorg/mozilla/geckoview/GeckoRuntime;", "shieldPort", "Lorg/mozilla/geckoview/WebExtension$Port;", "rabbitProxyPort", "latestShieldEnabled", "", "latestFingerprintProtection", "latestBackgroundPlayEnabled", "latestBlockShorts", "latestProxyConfig", "Lcom/universalbrowser/app/data/ProxyConfig;", "backgroundPlayingSession", "Lorg/mozilla/geckoview/GeckoSession;", "getBackgroundPlayingSession", "()Lorg/mozilla/geckoview/GeckoSession;", "setBackgroundPlayingSession", "(Lorg/mozilla/geckoview/GeckoSession;)V", "_blockedEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "blockedEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getBlockedEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "_detectedMediaEvents", "Lcom/universalbrowser/app/DetectedMediaItem;", "detectedMediaEvents", "getDetectedMediaEvents", "onCreate", "", "isMainProcess", "getGeckoRuntime", "pushExtensionConfig", "shieldEnabled", "proxyConfig", "fingerprintProtection", "backgroundPlayEnabled", "blockShorts", "sendMediaControl", "playbackRate", "", "loop", "sendReaderMode", "enabled", "createRuntime", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UniversalBrowserApp extends Application {
    private static final String TAG = "UniversalBrowserApp";
    private volatile GeckoSession backgroundPlayingSession;
    private volatile WebExtension.Port rabbitProxyPort;
    private volatile GeckoRuntime runtime;
    private volatile WebExtension.Port shieldPort;
    public static final int $stable = 8;
    private volatile boolean latestShieldEnabled = true;
    private volatile boolean latestFingerprintProtection = true;
    private volatile boolean latestBackgroundPlayEnabled = true;
    private volatile boolean latestBlockShorts = true;
    private volatile ProxyConfig latestProxyConfig = new ProxyConfig(false, null, null, 0, null, null, null, 127, null);
    private final MutableSharedFlow<String> _blockedEvents = SharedFlowKt.MutableSharedFlow$default(0, 128, (BufferOverflow) null, 5, (Object) null);
    private final SharedFlow<String> blockedEvents = FlowKt.asSharedFlow(this._blockedEvents);
    private final MutableSharedFlow<DetectedMediaItem> _detectedMediaEvents = SharedFlowKt.MutableSharedFlow$default(0, 64, (BufferOverflow) null, 5, (Object) null);
    private final SharedFlow<DetectedMediaItem> detectedMediaEvents = FlowKt.asSharedFlow(this._detectedMediaEvents);

    public final GeckoSession getBackgroundPlayingSession() {
        return this.backgroundPlayingSession;
    }

    public final void setBackgroundPlayingSession(GeckoSession geckoSession) {
        this.backgroundPlayingSession = geckoSession;
    }

    public final SharedFlow<String> getBlockedEvents() {
        return this.blockedEvents;
    }

    public final SharedFlow<DetectedMediaItem> getDetectedMediaEvents() {
        return this.detectedMediaEvents;
    }

    @Override // android.app.Application
    public void onCreate() {
        Object obj;
        Object obj2;
        Object obj3;
        super.onCreate();
        if (isMainProcess()) {
            try {
                Result.Companion companion = Result.Companion;
                YoutubeDL.INSTANCE.init(this);
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                Log.w(TAG, "yt-dlp native engine unavailable", th2);
            }
            try {
                Result.Companion companion3 = Result.Companion;
                FFmpeg.INSTANCE.init(this);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            Throwable th4 = Result.exceptionOrNull-impl(obj2);
            if (th4 != null) {
                Log.w(TAG, "ffmpeg engine init skipped", th4);
            }
            try {
                Result.Companion companion5 = Result.Companion;
                obj3 = Result.constructor-impl(getGeckoRuntime());
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th5));
            }
            Throwable th6 = Result.exceptionOrNull-impl(obj3);
            if (th6 != null) {
                Log.e(TAG, "Failed to initialize GeckoRuntime on startup", th6);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    private final boolean isMainProcess() {
        String current;
        Iterable runningAppProcesses;
        Object next;
        if (Build.VERSION.SDK_INT >= 28) {
            current = Application.getProcessName();
        } else {
            int pid = Process.myPid();
            Object systemService = getSystemService("activity");
            ActivityManager am = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (am == null || (runningAppProcesses = am.getRunningAppProcesses()) == null) {
                current = null;
            } else {
                Iterator it = runningAppProcesses.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((ActivityManager.RunningAppProcessInfo) next).pid == pid));
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                if (runningAppProcessInfo != null) {
                    current = runningAppProcessInfo.processName;
                } else {
                    current = null;
                }
            }
        }
        return current == null || Intrinsics.areEqual(current, getPackageName());
    }

    public final GeckoRuntime getGeckoRuntime() {
        GeckoRuntime geckoRuntimeCreateRuntime;
        GeckoRuntime geckoRuntime = this.runtime;
        if (geckoRuntime != null) {
            return geckoRuntime;
        }
        synchronized (this) {
            geckoRuntimeCreateRuntime = this.runtime;
            if (geckoRuntimeCreateRuntime == null) {
                geckoRuntimeCreateRuntime = createRuntime();
                this.runtime = geckoRuntimeCreateRuntime;
            }
        }
        return geckoRuntimeCreateRuntime;
    }

    public final void pushExtensionConfig(boolean shieldEnabled, ProxyConfig proxyConfig, boolean fingerprintProtection, boolean backgroundPlayEnabled, boolean blockShorts) throws JSONException {
        Unit unit;
        Intrinsics.checkNotNullParameter(proxyConfig, "proxyConfig");
        this.latestShieldEnabled = shieldEnabled;
        this.latestProxyConfig = proxyConfig;
        this.latestFingerprintProtection = fingerprintProtection;
        this.latestBackgroundPlayEnabled = backgroundPlayEnabled;
        this.latestBlockShorts = blockShorts;
        JSONObject payload = new JSONObject().put("shieldEnabled", shieldEnabled).put("fingerprintProtection", fingerprintProtection).put("backgroundPlayEnabled", backgroundPlayEnabled).put("blockShorts", blockShorts).put("proxy", proxyConfig.toJson());
        Unit unit2 = null;
        try {
            Result.Companion companion = Result.Companion;
            WebExtension.Port port = this.shieldPort;
            if (port != null) {
                port.postMessage(payload);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        JSONObject proxyPayload = ProxyConfig.toGeckoProxyPayload$default(proxyConfig, null, 1, null);
        try {
            Result.Companion companion3 = Result.Companion;
            WebExtension.Port port2 = this.rabbitProxyPort;
            if (port2 != null) {
                port2.postMessage(proxyPayload);
                unit2 = Unit.INSTANCE;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    public final void sendMediaControl(float playbackRate, boolean loop) throws JSONException {
        Unit unit;
        JSONObject payload = new JSONObject().put("type", "media_control").put("playbackRate", playbackRate).put("loop", loop);
        try {
            Result.Companion companion = Result.Companion;
            WebExtension.Port port = this.shieldPort;
            if (port != null) {
                port.postMessage(payload);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void sendReaderMode(boolean enabled) throws JSONException {
        Unit unit;
        JSONObject payload = new JSONObject().put("type", "toggle_reader_mode").put("enabled", enabled);
        try {
            Result.Companion companion = Result.Companion;
            WebExtension.Port port = this.shieldPort;
            if (port != null) {
                port.postMessage(payload);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final GeckoRuntime createRuntime() {
        this.latestProxyConfig = new ProxyStore(this).load();
        this.latestFingerprintProtection = new StatsStore(this).getFingerprintProtection();
        AppearanceConfig appearance = new AppearanceStore(this).load();
        this.latestBackgroundPlayEnabled = appearance.getBackgroundPlayEnabled();
        this.latestBlockShorts = appearance.getBlockShorts();
        ContentBlocking.Settings settingsBuild = new ContentBlocking.Settings.Builder().antiTracking(766).enhancedTrackingProtectionLevel(2).strictSocialTrackingProtection(true).safeBrowsing(31744).cookieBehavior(4).cookiePurging(true).queryParameterStrippingEnabled(true).build();
        Intrinsics.checkNotNullExpressionValue(settingsBuild, "build(...)");
        ContentBlocking.Settings contentBlockingSettings = settingsBuild;
        GeckoRuntimeSettings geckoRuntimeSettingsBuild = new GeckoRuntimeSettings.Builder().contentBlocking(contentBlockingSettings).allowInsecureConnections(2).javaScriptEnabled(true).remoteDebuggingEnabled(false).consoleOutput(false).aboutConfigEnabled(false).build();
        Intrinsics.checkNotNullExpressionValue(geckoRuntimeSettingsBuild, "build(...)");
        GeckoRuntimeSettings runtimeSettings = geckoRuntimeSettingsBuild;
        GeckoRuntime createdRuntime = GeckoRuntime.create(this, runtimeSettings);
        Intrinsics.checkNotNullExpressionValue(createdRuntime, "create(...)");
        try {
            Result.Companion companion = Result.Companion;
            final UniversalBrowserApp universalBrowserApp = this;
            Result.constructor-impl(createdRuntime.getWebExtensionController().installBuiltIn("resource://android/assets/extensions/universal_shield/").accept(new GeckoResult.Consumer() { // from class: com.universalbrowser.app.UniversalBrowserApp$$ExternalSyntheticLambda0
                public final void accept(Object obj) {
                    UniversalBrowserApp.createRuntime$lambda$0$0(this.f$0, (WebExtension) obj);
                }
            }, new GeckoResult.Consumer() { // from class: com.universalbrowser.app.UniversalBrowserApp$$ExternalSyntheticLambda1
                public final void accept(Object obj) {
                    Log.w(UniversalBrowserApp.TAG, "Built-in shield extension install warning", (Throwable) obj);
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            final UniversalBrowserApp universalBrowserApp2 = this;
            Result.constructor-impl(createdRuntime.getWebExtensionController().ensureBuiltIn("resource://android/assets/extensions/rabbit_proxy/", "rabbit-proxy@universalbrowser").accept(new GeckoResult.Consumer() { // from class: com.universalbrowser.app.UniversalBrowserApp$$ExternalSyntheticLambda2
                public final void accept(Object obj) {
                    UniversalBrowserApp.createRuntime$lambda$1$0(this.f$0, (WebExtension) obj);
                }
            }, new GeckoResult.Consumer() { // from class: com.universalbrowser.app.UniversalBrowserApp$$ExternalSyntheticLambda3
                public final void accept(Object obj) {
                    Log.w(UniversalBrowserApp.TAG, "Built-in rabbit_proxy extension warning", (Throwable) obj);
                }
            }));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return createdRuntime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRuntime$lambda$0$0(final UniversalBrowserApp $this_runCatching, WebExtension extension) {
        if (extension != null) {
            extension.setMessageDelegate(new WebExtension.MessageDelegate() { // from class: com.universalbrowser.app.UniversalBrowserApp$createRuntime$1$1$1
                public void onConnect(WebExtension.Port port) throws JSONException {
                    Intrinsics.checkNotNullParameter(port, "port");
                    this.$this_runCatching.shieldPort = port;
                    final UniversalBrowserApp universalBrowserApp = this.$this_runCatching;
                    port.setDelegate(new WebExtension.PortDelegate() { // from class: com.universalbrowser.app.UniversalBrowserApp$createRuntime$1$1$1$onConnect$1
                        public void onPortMessage(Object message, WebExtension.Port port2) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            Intrinsics.checkNotNullParameter(port2, "port");
                            JSONObject obj = message instanceof JSONObject ? (JSONObject) message : null;
                            if (obj == null) {
                                return;
                            }
                            String strOptString = obj.optString("type");
                            if (Intrinsics.areEqual(strOptString, "blocked")) {
                                String strOptString2 = obj.optString("host");
                                if (StringsKt.isBlank(strOptString2)) {
                                    strOptString2 = "tracker";
                                }
                                String host = strOptString2;
                                MutableSharedFlow mutableSharedFlow = universalBrowserApp._blockedEvents;
                                Intrinsics.checkNotNull(host);
                                mutableSharedFlow.tryEmit(host);
                                return;
                            }
                            if (Intrinsics.areEqual(strOptString, "media_detected")) {
                                String url = obj.optString("url");
                                Intrinsics.checkNotNull(url);
                                if (!StringsKt.isBlank(url)) {
                                    MutableSharedFlow mutableSharedFlow2 = universalBrowserApp._detectedMediaEvents;
                                    String strOptString3 = obj.optString("mimeType", "video/mp4");
                                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                    String strOptString4 = obj.optString("title", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                    mutableSharedFlow2.tryEmit(new DetectedMediaItem(url, strOptString3, strOptString4));
                                }
                            }
                        }

                        public void onDisconnect(WebExtension.Port port2) {
                            Intrinsics.checkNotNullParameter(port2, "port");
                            if (Intrinsics.areEqual(universalBrowserApp.shieldPort, port2)) {
                                universalBrowserApp.shieldPort = null;
                            }
                        }
                    });
                    this.$this_runCatching.pushExtensionConfig(this.$this_runCatching.latestShieldEnabled, this.$this_runCatching.latestProxyConfig, this.$this_runCatching.latestFingerprintProtection, this.$this_runCatching.latestBackgroundPlayEnabled, this.$this_runCatching.latestBlockShorts);
                }
            }, "universal_shield_bridge");
        }
        Log.i(TAG, "Built-in shield & proxy extension installed: " + (extension != null ? extension.id : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRuntime$lambda$1$0(final UniversalBrowserApp $this_runCatching, WebExtension ext) {
        if (ext != null) {
            ext.setMessageDelegate(new WebExtension.MessageDelegate() { // from class: com.universalbrowser.app.UniversalBrowserApp$createRuntime$2$1$1
                public void onConnect(WebExtension.Port port) throws JSONException {
                    Intrinsics.checkNotNullParameter(port, "port");
                    this.$this_runCatching.rabbitProxyPort = port;
                    final UniversalBrowserApp universalBrowserApp = this.$this_runCatching;
                    port.setDelegate(new WebExtension.PortDelegate() { // from class: com.universalbrowser.app.UniversalBrowserApp$createRuntime$2$1$1$onConnect$1
                        public void onPortMessage(Object message, WebExtension.Port port2) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            Intrinsics.checkNotNullParameter(port2, "port");
                        }

                        public void onDisconnect(WebExtension.Port port2) {
                            Intrinsics.checkNotNullParameter(port2, "port");
                            if (Intrinsics.areEqual(universalBrowserApp.rabbitProxyPort, port2)) {
                                universalBrowserApp.rabbitProxyPort = null;
                            }
                        }
                    });
                    this.$this_runCatching.pushExtensionConfig(this.$this_runCatching.latestShieldEnabled, this.$this_runCatching.latestProxyConfig, this.$this_runCatching.latestFingerprintProtection, this.$this_runCatching.latestBackgroundPlayEnabled, this.$this_runCatching.latestBlockShorts);
                }
            }, "rabbitProxy");
        }
        Log.i(TAG, "Built-in rabbit_proxy WebExtension installed: " + (ext != null ? ext.id : null));
    }
}
