package com.universalbrowser.app.cloner;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CloneEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000bJ\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bJ\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/universalbrowser/app/cloner/IsolatedWebCloneEngine;", "Lcom/universalbrowser/app/cloner/CloneEngine;", "<init>", "()V", "engineType", "Lcom/universalbrowser/app/cloner/CloneEngineType;", "getEngineType", "()Lcom/universalbrowser/app/cloner/CloneEngineType;", "isAvailable", "", "statusLabel", "", "quickPresets", "", "Lkotlin/Pair;", "getQuickPresets", "()Ljava/util/List;", "packageToWebMap", "", "hasDirectWebApp", "packageName", "resolveWebUrl", "fallbackName", "queryLaunchableApps", "Lcom/universalbrowser/app/cloner/InstalledPhoneApp;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IsolatedWebCloneEngine implements CloneEngine {
    public static final IsolatedWebCloneEngine INSTANCE = new IsolatedWebCloneEngine();
    private static final CloneEngineType engineType = CloneEngineType.ISOLATED_WEB;
    private static final List<Pair<String, String>> quickPresets = CollectionsKt.listOf(new Pair[]{TuplesKt.to("WhatsApp", "https://web.whatsapp.com"), TuplesKt.to("Instagram", "https://www.instagram.com"), TuplesKt.to("Telegram", "https://web.telegram.org"), TuplesKt.to("YouTube", "https://m.youtube.com"), TuplesKt.to("Gmail", "https://mail.google.com"), TuplesKt.to("X", "https://x.com"), TuplesKt.to("Discord", "https://discord.com/app"), TuplesKt.to("Spotify", "https://open.spotify.com")});
    private static final Map<String, String> packageToWebMap = MapsKt.mapOf(new Pair[]{TuplesKt.to("com.whatsapp", "https://web.whatsapp.com"), TuplesKt.to("com.whatsapp.w4b", "https://web.whatsapp.com"), TuplesKt.to("com.instagram.android", "https://www.instagram.com"), TuplesKt.to("com.instagram.lite", "https://www.instagram.com"), TuplesKt.to("com.instagram.barcelona", "https://www.threads.net"), TuplesKt.to("org.telegram.messenger", "https://web.telegram.org"), TuplesKt.to("org.thunderdog.challegram", "https://web.telegram.org"), TuplesKt.to("com.google.android.youtube", "https://m.youtube.com"), TuplesKt.to("com.google.android.apps.youtube.music", "https://music.youtube.com"), TuplesKt.to("com.google.android.apps.youtube.creator", "https://studio.youtube.com"), TuplesKt.to("com.spotify.music", "https://open.spotify.com"), TuplesKt.to("com.facebook.katana", "https://m.facebook.com"), TuplesKt.to("com.facebook.lite", "https://m.facebook.com"), TuplesKt.to("com.facebook.orca", "https://www.messenger.com"), TuplesKt.to("com.facebook.mlite", "https://www.messenger.com"), TuplesKt.to("com.twitter.android", "https://x.com"), TuplesKt.to("com.reddit.frontpage", "https://www.reddit.com"), TuplesKt.to("com.discord", "https://discord.com/app"), TuplesKt.to("com.zhiliaoapp.musically", "https://www.tiktok.com"), TuplesKt.to("com.ss.android.ugc.trill", "https://www.tiktok.com"), TuplesKt.to("com.linkedin.android", "https://www.linkedin.com"), TuplesKt.to("com.google.android.gm", "https://mail.google.com"), TuplesKt.to("com.google.android.apps.docs", "https://drive.google.com"), TuplesKt.to("com.google.android.apps.docs.editors.docs", "https://docs.google.com"), TuplesKt.to("com.google.android.apps.docs.editors.sheets", "https://sheets.google.com"), TuplesKt.to("com.google.android.calendar", "https://calendar.google.com"), TuplesKt.to("com.google.android.apps.maps", "https://maps.google.com"), TuplesKt.to("com.google.android.apps.photos", "https://photos.google.com"), TuplesKt.to("notion.id", "https://www.notion.so"), TuplesKt.to("com.github.android", "https://github.com"), TuplesKt.to("com.pinterest", "https://www.pinterest.com"), TuplesKt.to("com.snapchat.android", "https://web.snapchat.com"), TuplesKt.to("tv.twitch.android.app", "https://www.twitch.tv"), TuplesKt.to("com.netflix.mediaclient", "https://www.netflix.com"), TuplesKt.to("com.amazon.avod.thirdpartyclient", "https://www.primevideo.com"), TuplesKt.to("in.startv.hotstar", "https://www.hotstar.com"), TuplesKt.to("com.openai.chatgpt", "https://chatgpt.com"), TuplesKt.to("com.anthropic.claude", "https://claude.ai"), TuplesKt.to("com.google.android.apps.bard", "https://gemini.google.com"), TuplesKt.to("ai.perplexity.app.android", "https://www.perplexity.ai"), TuplesKt.to("com.microsoft.teams", "https://teams.microsoft.com"), TuplesKt.to("com.microsoft.office.outlook", "https://outlook.live.com"), TuplesKt.to("com.Slack", "https://app.slack.com"), TuplesKt.to("com.slack", "https://app.slack.com"), TuplesKt.to("us.zoom.videomeetings", "https://app.zoom.us"), TuplesKt.to("com.canva.editor", "https://www.canva.com"), TuplesKt.to("com.figma.mirror", "https://www.figma.com"), TuplesKt.to("com.trello", "https://trello.com"), TuplesKt.to("com.paypal.android.p2pmobile", "https://www.paypal.com"), TuplesKt.to("com.amazon.mShop.android.shopping", "https://www.amazon.com"), TuplesKt.to("com.flipkart.android", "https://www.flipkart.com")});
    public static final int $stable = 8;

    private IsolatedWebCloneEngine() {
    }

    @Override // com.universalbrowser.app.cloner.CloneEngine
    public CloneEngineType getEngineType() {
        return engineType;
    }

    @Override // com.universalbrowser.app.cloner.CloneEngine
    public boolean isAvailable() {
        return true;
    }

    @Override // com.universalbrowser.app.cloner.CloneEngine
    public String statusLabel() {
        return "Isolated Web Engine";
    }

    public final List<Pair<String, String>> getQuickPresets() {
        return quickPresets;
    }

    public final boolean hasDirectWebApp(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return packageToWebMap.containsKey(packageName);
    }

    public final String resolveWebUrl(String packageName, String fallbackName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(fallbackName, "fallbackName");
        String str = packageToWebMap.get(packageName);
        if (str != null) {
            return str;
        }
        String lowerCase = fallbackName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String clean = new Regex("[^a-z0-9]").replace(lowerCase, "");
        return !StringsKt.isBlank(clean) ? "https://www.google.com/search?q=" + clean : "https://www.google.com";
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.cloner.IsolatedWebCloneEngine$queryLaunchableApps$2, reason: invalid class name */
    /* JADX INFO: compiled from: CloneEngine.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/universalbrowser/app/cloner/InstalledPhoneApp;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.cloner.IsolatedWebCloneEngine$queryLaunchableApps$2", f = "CloneEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends InstalledPhoneApp>>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<InstalledPhoneApp>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object obj;
            CoroutineScope $this$withContext;
            String str;
            Object obj2;
            Object obj3;
            CoroutineScope $this$withContext2 = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PackageManager pm = this.$context.getPackageManager();
                    Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
                    Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
                    Intent intent = intentAddCategory;
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.constructor-impl(Build.VERSION.SDK_INT >= 33 ? pm.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(131072L)) : pm.queryIntentActivities(intent, 131072));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    List listEmptyList = CollectionsKt.emptyList();
                    if (Result.isFailure-impl(obj)) {
                        obj = listEmptyList;
                    }
                    Iterable resolved = (List) obj;
                    Iterable<ResolveInfo> iterable = resolved;
                    Context context = this.$context;
                    Collection arrayList = new ArrayList();
                    for (ResolveInfo resolveInfo : iterable) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        Object installedPhoneApp = null;
                        if (activityInfo == null || (str = activityInfo.packageName) == null) {
                            $this$withContext = $this$withContext2;
                        } else {
                            $this$withContext = $this$withContext2;
                            if (!Intrinsics.areEqual(str, context.getPackageName())) {
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    obj2 = Result.constructor-impl(StringsKt.trim(resolveInfo.loadLabel(pm).toString()).toString());
                                } catch (Throwable th2) {
                                    Result.Companion companion4 = Result.Companion;
                                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                                }
                                Object obj4 = obj2;
                                if (Result.isFailure-impl(obj4)) {
                                    obj4 = str;
                                }
                                String str2 = (String) obj4;
                                try {
                                    Result.Companion companion5 = Result.Companion;
                                    obj3 = Result.constructor-impl(resolveInfo.loadIcon(pm));
                                } catch (Throwable th3) {
                                    Result.Companion companion6 = Result.Companion;
                                    obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                                }
                                Drawable drawable = (Drawable) (Result.isFailure-impl(obj3) ? null : obj3);
                                String str3 = str2;
                                if (StringsKt.isBlank(str3)) {
                                    str3 = str;
                                }
                                installedPhoneApp = new InstalledPhoneApp(str3, str, drawable, IsolatedWebCloneEngine.INSTANCE.hasDirectWebApp(str));
                                break;
                            }
                        }
                        if (installedPhoneApp != null) {
                            arrayList.add(installedPhoneApp);
                        }
                        $this$withContext2 = $this$withContext;
                        pm = pm;
                        intent = intent;
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : (List) arrayList) {
                        if (hashSet.add(((InstalledPhoneApp) obj5).getPackageName())) {
                            arrayList2.add(obj5);
                        }
                    }
                    final Comparator comparator = new Comparator() { // from class: com.universalbrowser.app.cloner.IsolatedWebCloneEngine$queryLaunchableApps$2$invokeSuspend$$inlined$compareByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Boolean.valueOf(((InstalledPhoneApp) t2).getHasWebApp()), Boolean.valueOf(((InstalledPhoneApp) t).getHasWebApp()));
                        }
                    };
                    return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.universalbrowser.app.cloner.IsolatedWebCloneEngine$queryLaunchableApps$2$invokeSuspend$$inlined$thenBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            int previousCompare = comparator.compare(t, t2);
                            if (previousCompare != 0) {
                                return previousCompare;
                            }
                            String lowerCase = ((InstalledPhoneApp) t).getAppName().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            String lowerCase2 = ((InstalledPhoneApp) t2).getAppName().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                        }
                    });
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object queryLaunchableApps(Context context, Continuation<? super List<InstalledPhoneApp>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, null), continuation);
    }
}
