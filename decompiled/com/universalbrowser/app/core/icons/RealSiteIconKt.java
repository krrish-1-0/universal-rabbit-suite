package com.universalbrowser.app.core.icons;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil.compose.AsyncImagePainter;
import coil.compose.EqualityDelegate;
import coil.compose.SingletonSubcomposeAsyncImageKt;
import coil.compose.SubcomposeAsyncImageScope;
import coil.request.CachePolicy;
import coil.request.ImageRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RealSiteIcon.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"RealSiteIcon", "", "url", "", "customIconUrl", "label", "size", "Landroidx/compose/ui/unit/Dp;", "cornerRadius", "modifier", "Landroidx/compose/ui/Modifier;", "RealSiteIcon-nSlTg7c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_debug", "activeModel", "exhausted", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RealSiteIconKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealSiteIcon_nSlTg7c$lambda$12(String str, String str2, String str3, float f, float f2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m18RealSiteIconnSlTg7c(str, str2, str3, f, f2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealSiteIcon_nSlTg7c$lambda$16(String str, String str2, String str3, float f, float f2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m18RealSiteIconnSlTg7c(str, str2, str3, f, f2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: RealSiteIcon-nSlTg7c, reason: not valid java name */
    public static final void m18RealSiteIconnSlTg7c(final String str, String str2, String str3, float f, float f2, Modifier modifier, Composer composer, final int i, final int i2) {
        String str4;
        String str5;
        float f3;
        float f4;
        final Modifier modifier2;
        Composer composer2;
        final String str6;
        final float f5;
        final String str7;
        final float f6;
        char c;
        Object obj;
        String str8;
        String str9;
        String str10;
        Function0 function0;
        Intrinsics.checkNotNullParameter(str, "url");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1083912300);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RealSiteIcon)N(url,customIconUrl,label,size:c#ui.unit.Dp,cornerRadius:c#ui.unit.Dp,modifier)36@1238L113,39@1373L235,46@1631L106,49@1761L51,50@1834L61,52@1914L111,55@2044L264,82@2904L7,100@3530L521,93@3315L195,81@2832L1225:RealSiteIcon.kt#9xdzok");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
            str4 = str2;
        } else if ((i & 48) == 0) {
            str4 = str2;
            i3 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
            str5 = str3;
        } else if ((i & 384) == 0) {
            str5 = str3;
            i3 |= composerStartRestartGroup.changed(str5) ? 256 : 128;
        } else {
            str5 = str3;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
            f3 = f;
        } else if ((i & 3072) == 0) {
            f3 = f;
            i3 |= composerStartRestartGroup.changed(f3) ? 2048 : 1024;
        } else {
            f3 = f;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 |= 24576;
            f4 = f2;
        } else if ((i & 24576) == 0) {
            f4 = f2;
            i3 |= composerStartRestartGroup.changed(f4) ? 16384 : 8192;
        } else {
            f4 = f2;
        }
        int i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
            modifier2 = modifier;
        } else if ((i & 196608) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 131072 : 65536;
        } else {
            modifier2 = modifier;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
            String str11 = i4 != 0 ? null : str4;
            String str12 = i5 != 0 ? "" : str5;
            final float f7 = i6 != 0 ? Dp.constructor-impl(44) : f3;
            if (i7 != 0) {
                f4 = Dp.constructor-impl(12);
            }
            if (i8 != 0) {
                modifier2 = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1083912300, i3, -1, "com.universalbrowser.app.core.icons.RealSiteIcon (RealSiteIcon.kt:35)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2037339109, "CC(remember):RealSiteIcon.kt#9igjgp");
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            String str13 = "";
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                try {
                    Result.Companion companion = Result.Companion;
                    String host = Uri.parse(str).getHost();
                    c = 1;
                    try {
                        obj = Result.constructor-impl(StringsKt.removePrefix(host == null ? "" : host, "www."));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c = 1;
                }
                if (Result.isFailure-impl(obj)) {
                    obj = "";
                }
                String str14 = (String) obj;
                composerStartRestartGroup.updateRememberedValue(str14);
                objRememberedValue = str14;
            } else {
                c = 1;
            }
            String str15 = (String) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2037343551, "CC(remember):RealSiteIcon.kt#9igjgp");
            boolean z2 = ((i3 & 112) == 32 ? c : (char) 0) | (composerStartRestartGroup.changed(str15) ? 1 : 0);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 != 0 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                String str16 = str11;
                if (((str16 == null || StringsKt.isBlank(str16)) ? c : (char) 0) == 0) {
                    str9 = str11;
                    str8 = str9;
                } else if (StringsKt.isBlank(str15)) {
                    str8 = str11;
                    str9 = "";
                } else {
                    str8 = str11;
                    str9 = "https://www.google.com/s2/favicons?domain=" + str15 + "&sz=128";
                }
                composerStartRestartGroup.updateRememberedValue(str9);
                objRememberedValue2 = str9;
            } else {
                str8 = str11;
            }
            String str17 = (String) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2037351678, "CC(remember):RealSiteIcon.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(str15);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.Companion.getEmpty()) {
                if (!StringsKt.isBlank(str15)) {
                    str13 = "https://icons.duckduckgo.com/ip3/" + str15 + ".ico";
                }
                String str18 = str13;
                composerStartRestartGroup.updateRememberedValue(str18);
                objRememberedValue3 = str18;
            } else {
                str12 = str12;
            }
            final String str19 = (String) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2037355783, "CC(remember):RealSiteIcon.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(str17);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(str17, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue4 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2037358129, "CC(remember):RealSiteIcon.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(str17);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(StringsKt.isBlank(str17)), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue5 = mutableStateMutableStateOf$default2;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2037360739, "CC(remember):RealSiteIcon.kt#9igjgp");
            boolean z3 = ((i3 & 896) == 256 ? c : (char) 0) | (composerStartRestartGroup.changed(str15) ? 1 : 0);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z3 != 0 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                String str20 = str12;
                if (StringsKt.isBlank(str20)) {
                    str20 = str15;
                }
                Character chFirstOrNull = StringsKt.firstOrNull(str20);
                String strValueOf = String.valueOf(chFirstOrNull != null ? Character.toUpperCase(chFirstOrNull.charValue()) : 'W');
                composerStartRestartGroup.updateRememberedValue(strValueOf);
                objRememberedValue6 = strValueOf;
            }
            final String str21 = (String) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2037365052, "CC(remember):RealSiteIcon.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(str15);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue7 == Composer.Companion.getEmpty()) {
                str10 = str15;
                Color[] colorArr = new Color[6];
                colorArr[0] = Color.box-impl(ColorKt.Color(4282090230L));
                colorArr[c] = Color.box-impl(ColorKt.Color(4279286145L));
                colorArr[2] = Color.box-impl(ColorKt.Color(4294286859L));
                colorArr[3] = Color.box-impl(ColorKt.Color(4293675161L));
                colorArr[4] = Color.box-impl(ColorKt.Color(4287323382L));
                colorArr[5] = Color.box-impl(ColorKt.Color(4278630100L));
                List listListOf = CollectionsKt.listOf(colorArr);
                Color color = Color.box-impl(((Color) listListOf.get((str10.hashCode() & Integer.MAX_VALUE) % listListOf.size())).unbox-impl());
                composerStartRestartGroup.updateRememberedValue(color);
                objRememberedValue7 = color;
            } else {
                str10 = str15;
            }
            final long j = ((Color) objRememberedValue7).unbox-impl();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (RealSiteIcon_nSlTg7c$lambda$7(mutableState2) || StringsKt.isBlank(RealSiteIcon_nSlTg7c$lambda$4(mutableState))) {
                float f8 = f7;
                composerStartRestartGroup.startReplaceGroup(-1265878858);
                ComposerKt.sourceInformation(composerStartRestartGroup, "64@2364L441");
                Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(modifier2, f8), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(f4)), Color.copy-wmQWz5c$default(j, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Alignment center = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
                Function0 constructor = ComposeUiNode.Companion.getConstructor();
                final float f9 = f8;
                int i9 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function0 = constructor;
                    composerStartRestartGroup.createNode(function0);
                } else {
                    function0 = constructor;
                    composerStartRestartGroup.useNode();
                }
                Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i10 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i11 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1801309092, "C71@2615L180:RealSiteIcon.kt#9xdzok");
                TextKt.Text--4IGK_g(str21, (Modifier) null, j, TextUnitKt.getSp(0.42f * f9), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 196608, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str22 = str12;
                    final String str23 = str8;
                    final float f10 = f4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.core.icons.RealSiteIconKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj2, Object obj3) {
                            return RealSiteIconKt.RealSiteIcon_nSlTg7c$lambda$12(str, str23, str22, f9, f10, modifier2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-1265425266);
            composerStartRestartGroup.endReplaceGroup();
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ImageRequest imageRequestBuild = new ImageRequest.Builder((Context) objConsume).data(RealSiteIcon_nSlTg7c$lambda$4(mutableState)).crossfade(c).diskCachePolicy(CachePolicy.ENABLED).memoryCachePolicy(CachePolicy.ENABLED).build();
            String str24 = str12;
            if (StringsKt.isBlank(str24)) {
                str24 = str10;
            }
            String str25 = str24;
            Modifier modifierClip = ClipKt.clip(SizeKt.size-3ABfNKs(modifier2, f7), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(f4));
            ContentScale crop = ContentScale.Companion.getCrop();
            final float f11 = f4;
            Function4 function4RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1517814995, true, new Function4() { // from class: com.universalbrowser.app.core.icons.RealSiteIconKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    return RealSiteIconKt.RealSiteIcon_nSlTg7c$lambda$14(f7, f11, j, str21, (SubcomposeAsyncImageScope) obj2, (AsyncImagePainter.State.Loading) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2037405655, "CC(remember):RealSiteIcon.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(str19) | composerStartRestartGroup.changed(mutableState2);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue8 == Composer.Companion.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.universalbrowser.app.core.icons.RealSiteIconKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj2) {
                        return RealSiteIconKt.RealSiteIcon_nSlTg7c$lambda$15$0(str19, mutableState, mutableState2, (AsyncImagePainter.State.Error) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue8 = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float f12 = f7;
            SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-J-FEaFM(imageRequestBuild, str25, modifierClip, (Function1) null, function4RememberComposableLambda, (Function4) null, (Function4) null, (Function1) null, (Function1) null, (Function1) objRememberedValue8, (Alignment) null, crop, 0.0f, (ColorFilter) null, 0, false, (EqualityDelegate) null, composerStartRestartGroup, 24576, 48, 128488);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str7 = str12;
            f6 = f12;
            str6 = str8;
            f5 = f11;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            str6 = str4;
            f5 = f4;
            str7 = str5;
            f6 = f3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.universalbrowser.app.core.icons.RealSiteIconKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj2, Object obj3) {
                    return RealSiteIconKt.RealSiteIcon_nSlTg7c$lambda$16(str, str6, str7, f6, f5, modifier2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final String RealSiteIcon_nSlTg7c$lambda$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean RealSiteIcon_nSlTg7c$lambda$7(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void RealSiteIcon_nSlTg7c$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealSiteIcon_nSlTg7c$lambda$15$0(String $fallbackUrl, MutableState $activeModel$delegate, MutableState $exhausted$delegate, AsyncImagePainter.State.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(RealSiteIcon_nSlTg7c$lambda$4($activeModel$delegate), $fallbackUrl) || StringsKt.isBlank($fallbackUrl)) {
            RealSiteIcon_nSlTg7c$lambda$8($exhausted$delegate, true);
        } else {
            $activeModel$delegate.setValue($fallbackUrl);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealSiteIcon_nSlTg7c$lambda$14(float $size, float $cornerRadius, long $bgColor, String $letter, SubcomposeAsyncImageScope $this$SubcomposeAsyncImage, AsyncImagePainter.State.Loading it, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter($this$SubcomposeAsyncImage, "$this$SubcomposeAsyncImage");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "CN(it)101@3544L497:RealSiteIcon.kt#9xdzok");
        if (!$composer.shouldExecute(($changed & 129) != 128, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1517814995, $changed, -1, "com.universalbrowser.app.core.icons.RealSiteIcon.<anonymous> (RealSiteIcon.kt:101)");
            }
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, $size), RoundedCornerShapeKt.RoundedCornerShape-0680j_4($cornerRadius)), Color.copy-wmQWz5c$default($bgColor, 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i3 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 833027172, "C108@3823L204:RealSiteIcon.kt#9xdzok");
            TextKt.Text--4IGK_g($letter, (Modifier) null, $bgColor, TextUnitKt.getSp(0.38f * $size), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
