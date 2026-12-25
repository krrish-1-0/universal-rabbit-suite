package com.universalbrowser.app.ui.theme;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.universalbrowser.app.data.AccentPreset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&\u001a+\u0010'\u001a\u00020$2\b\b\u0002\u0010(\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010%\u001a\u00020&¢\u0006\u0004\b+\u0010,\u001a\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020/\u001a4\u00109\u001a\u00020:2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u0010;\u001a\u00020*2\u0011\u0010<\u001a\r\u0012\u0004\u0012\u00020:0=¢\u0006\u0002\b>H\u0007¢\u0006\u0002\u0010?\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0013\u0010\u0007\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0013\u0010\t\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0013\u0010\u000b\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0013\u0010\r\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u0013\u0010\u000f\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\u0003\"\u0013\u0010\u0011\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0012\u0010\u0003\"\u0013\u0010\u0013\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0014\u0010\u0003\"\u0013\u0010\u0015\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0016\u0010\u0003\"\u0013\u0010\u0017\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0018\u0010\u0003\"\u0013\u0010\u0019\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001a\u0010\u0003\"\u0013\u0010\u001b\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001c\u0010\u0003\"\u0013\u0010\u001d\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001e\u0010\u0003\"\u0013\u0010\u001f\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b \u0010\u0003\"\u0013\u0010!\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\"\u0010\u0003\"\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0011\u00103\u001a\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106\"\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"BraveOrange", "Landroidx/compose/ui/graphics/Color;", "getBraveOrange", "()J", "J", "BravePurple", "getBravePurple", "BravePrivateBar", "getBravePrivateBar", "BraveShieldGreen", "getBraveShieldGreen", "CardSurface", "getCardSurface", "CardSurfaceRaised", "getCardSurfaceRaised", "HairlineDark", "getHairlineDark", "TextMutedDark", "getTextMutedDark", "TextFaintDark", "getTextFaintDark", "NeonCyan", "getNeonCyan", "NeonViolet", "getNeonViolet", "NeonPink", "getNeonPink", "NeonDeepVoid", "getNeonDeepVoid", "NeonCardSurface", "getNeonCardSurface", "GlassSurface", "getGlassSurface", "GlassElevated", "getGlassElevated", "NeonAuroraBrush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "", "GlassBorderBrush", "accentColor", "isPrivate", "", "GlassBorderBrush-ek8zF_U", "(JZF)Landroidx/compose/ui/graphics/Brush;", "AccentGradientBrush", "accentPreset", "Lcom/universalbrowser/app/data/AccentPreset;", "BaseTypography", "Landroidx/compose/material3/Typography;", "RabbitTypography", "TabularNumbers", "Landroidx/compose/ui/text/TextStyle;", "getTabularNumbers", "()Landroidx/compose/ui/text/TextStyle;", "RabbitShapesScheme", "Landroidx/compose/material3/Shapes;", "UniversalBrowserTheme", "", "darkTheme", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/universalbrowser/app/data/AccentPreset;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_debug"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ThemeKt {
    private static final long BraveOrange = ColorKt.Color(4292434744L);
    private static final long BravePurple = ColorKt.Color(4286343910L);
    private static final long BravePrivateBar = ColorKt.Color(4280228652L);
    private static final long BraveShieldGreen = ColorKt.Color(4281245275L);
    private static final long CardSurface = ColorKt.Color(4279901476L);
    private static final long CardSurfaceRaised = ColorKt.Color(4280428080L);
    private static final long HairlineDark = ColorKt.Color(536870911);
    private static final long TextMutedDark = ColorKt.Color(4288324273L);
    private static final long TextFaintDark = ColorKt.Color(4285495173L);
    private static final long NeonCyan = ColorKt.Color(4283404272L);
    private static final long NeonViolet = ColorKt.Color(4286343910L);
    private static final long NeonPink = ColorKt.Color(4292242062L);
    private static final long NeonDeepVoid = ColorKt.Color(4279309080L);
    private static final long NeonCardSurface = CardSurface;
    private static final long GlassSurface = CardSurface;
    private static final long GlassElevated = CardSurfaceRaised;
    private static final Typography BaseTypography = new Typography((TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, 32767, (DefaultConstructorMarker) null);
    private static final Typography RabbitTypography = new Typography(BaseTypography.getDisplayLarge(), BaseTypography.getDisplayMedium(), BaseTypography.getDisplaySmall(), TextStyle.copy-p1EtxEg$default(BaseTypography.getHeadlineLarge(), 0, 0, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(-0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777083, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getHeadlineMedium(), 0, 0, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(-0.4d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777083, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getHeadlineSmall(), 0, 0, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(-0.25d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777083, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getTitleLarge(), 0, 0, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(-0.15d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777083, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getTitleMedium(), 0, 0, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getTitleSmall(), 0, 0, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getBodyLarge(), 0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(23), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646143, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getBodyMedium(), 0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(20), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646143, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getBodySmall(), 0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(17), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646143, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getLabelLarge(), 0, 0, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getLabelMedium(), 0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(0.15d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777087, (Object) null), TextStyle.copy-p1EtxEg$default(BaseTypography.getLabelSmall(), 0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(0.25d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777087, (Object) null));
    private static final Shapes RabbitShapesScheme = new Shapes(RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28)));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniversalBrowserTheme$lambda$1(AccentPreset accentPreset, boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        UniversalBrowserTheme(accentPreset, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final long getBraveOrange() {
        return BraveOrange;
    }

    public static final long getBravePurple() {
        return BravePurple;
    }

    public static final long getBravePrivateBar() {
        return BravePrivateBar;
    }

    public static final long getBraveShieldGreen() {
        return BraveShieldGreen;
    }

    public static final long getCardSurface() {
        return CardSurface;
    }

    public static final long getCardSurfaceRaised() {
        return CardSurfaceRaised;
    }

    public static final long getHairlineDark() {
        return HairlineDark;
    }

    public static final long getTextMutedDark() {
        return TextMutedDark;
    }

    public static final long getTextFaintDark() {
        return TextFaintDark;
    }

    public static final long getNeonCyan() {
        return NeonCyan;
    }

    public static final long getNeonViolet() {
        return NeonViolet;
    }

    public static final long getNeonPink() {
        return NeonPink;
    }

    public static final long getNeonDeepVoid() {
        return NeonDeepVoid;
    }

    public static final long getNeonCardSurface() {
        return NeonCardSurface;
    }

    public static final long getGlassSurface() {
        return GlassSurface;
    }

    public static final long getGlassElevated() {
        return GlassElevated;
    }

    public static /* synthetic */ Brush NeonAuroraBrush$default(float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return NeonAuroraBrush(f);
    }

    public static final Brush NeonAuroraBrush(float alpha) {
        return new SolidColor(Color.copy-wmQWz5c$default(ColorKt.Color(4283404272L), RangesKt.coerceIn(alpha, 0.0f, 1.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: GlassBorderBrush-ek8zF_U$default, reason: not valid java name */
    public static /* synthetic */ Brush m464GlassBorderBrushek8zF_U$default(long j, boolean z, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = BraveOrange;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            f = 0.22f;
        }
        return m463GlassBorderBrushek8zF_U(j, z, f);
    }

    /* JADX INFO: renamed from: GlassBorderBrush-ek8zF_U, reason: not valid java name */
    public static final Brush m463GlassBorderBrushek8zF_U(long accentColor, boolean isPrivate, float alpha) {
        long tone = isPrivate ? BravePurple : accentColor;
        return new SolidColor(Color.copy-wmQWz5c$default(tone, RangesKt.coerceIn(0.55f * alpha, 0.08f, 0.35f), 0.0f, 0.0f, 0.0f, 14, (Object) null), (DefaultConstructorMarker) null);
    }

    public static final Brush AccentGradientBrush(AccentPreset accentPreset) {
        Intrinsics.checkNotNullParameter(accentPreset, "accentPreset");
        return Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(accentPreset.getPrimary()), Color.box-impl(accentPreset.getSecondary())}), 0L, 0L, 0, 14, (Object) null);
    }

    public static final TextStyle getTabularNumbers() {
        return new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (DefaultConstructorMarker) null);
    }

    public static final void UniversalBrowserTheme(AccentPreset accentPreset, boolean darkTheme, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        boolean z;
        Composer $composer2;
        final boolean darkTheme2;
        final AccentPreset accentPreset2;
        int $dirty;
        boolean darkTheme3;
        AccentPreset accentPreset3;
        Object obj;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer3 = $composer.startRestartGroup(2123690431);
        ComposerKt.sourceInformation($composer3, "C(UniversalBrowserTheme)N(accentPreset,darkTheme,content)145@5683L2998,209@8687L157:Theme.kt#j3ymdc");
        int $dirty2 = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(accentPreset == null ? -1 : accentPreset.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            if ((i & 2) == 0) {
                z = darkTheme;
                int i3 = $composer3.changed(z) ? 32 : 16;
                $dirty2 |= i3;
            } else {
                z = darkTheme;
            }
            $dirty2 |= i3;
        } else {
            z = darkTheme;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        if ($composer3.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "142@5598L21");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                AccentPreset accentPreset4 = i2 != 0 ? AccentPreset.BRAVE_EMBER : accentPreset;
                if ((i & 2) != 0) {
                    $dirty = $dirty2 & (-113);
                    darkTheme3 = DarkThemeKt.isSystemInDarkTheme($composer3, 0);
                    accentPreset3 = accentPreset4;
                } else {
                    $dirty = $dirty2;
                    darkTheme3 = z;
                    accentPreset3 = accentPreset4;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 2) != 0) {
                    $dirty2 &= -113;
                }
                $dirty = $dirty2;
                darkTheme3 = z;
                accentPreset3 = accentPreset;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2123690431, $dirty, -1, "com.universalbrowser.app.ui.theme.UniversalBrowserTheme (Theme.kt:144)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 757047861, "CC(remember):Theme.kt#9igjgp");
            boolean z2 = (($dirty & 14) == 4) | (((($dirty & 112) ^ 48) > 32 && $composer3.changed(darkTheme3)) || ($dirty & 48) == 32);
            Object objRememberedValue = $composer3.rememberedValue();
            if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                if (darkTheme3) {
                    long primary = accentPreset3.getPrimary();
                    long j = Color.Companion.getWhite-0d7_KjU();
                    long j2 = Color.copy-wmQWz5c$default(accentPreset3.getPrimary(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long jColor = ColorKt.Color(4294178038L);
                    long jColor2 = ColorKt.Color(4288390580L);
                    long jColor3 = ColorKt.Color(4279506717L);
                    long jColor4 = ColorKt.Color(4280625717L);
                    long jColor5 = ColorKt.Color(4293257454L);
                    long j3 = BraveShieldGreen;
                    long j4 = Color.Companion.getWhite-0d7_KjU();
                    long j5 = Color.copy-wmQWz5c$default(BraveShieldGreen, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long jColor6 = ColorKt.Color(4292474853L);
                    long jColor7 = ColorKt.Color(4279309080L);
                    long jColor8 = ColorKt.Color(4293717746L);
                    long jColor9 = ColorKt.Color(4279638304L);
                    long jColor10 = ColorKt.Color(4293717746L);
                    long jColor11 = ColorKt.Color(4280428080L);
                    long j6 = TextMutedDark;
                    long jColor12 = ColorKt.Color(4279111701L);
                    obj = ColorSchemeKt.darkColorScheme-C-Xl9yA$default(primary, j, j2, jColor, 0L, jColor2, jColor3, jColor4, jColor5, j3, j4, j5, jColor6, jColor7, jColor8, jColor9, jColor10, jColor11, j6, 0L, 0L, 0L, ColorKt.Color(4293219155L), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, ColorKt.Color(788529151), ColorKt.Color(385875967), 0L, 0L, ColorKt.Color(4279967527L), ColorKt.Color(4280428080L), ColorKt.Color(4280954683L), ColorKt.Color(4279638304L), jColor12, 0L, 859308048, 8, (Object) null);
                } else {
                    long primary2 = accentPreset3.getPrimary();
                    long j7 = Color.Companion.getWhite-0d7_KjU();
                    long j8 = Color.copy-wmQWz5c$default(accentPreset3.getPrimary(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long jColor13 = ColorKt.Color(4279901214L);
                    long jColor14 = ColorKt.Color(4284113520L);
                    long j9 = Color.Companion.getWhite-0d7_KjU();
                    long jColor15 = ColorKt.Color(4293519071L);
                    long jColor16 = ColorKt.Color(4280164904L);
                    long j10 = BraveShieldGreen;
                    long j11 = Color.Companion.getWhite-0d7_KjU();
                    long j12 = Color.copy-wmQWz5c$default(BraveShieldGreen, 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long jColor17 = ColorKt.Color(4279516453L);
                    long jColor18 = ColorKt.Color(4294506484L);
                    long jColor19 = ColorKt.Color(4279901214L);
                    long jColor20 = ColorKt.Color(4294835451L);
                    long jColor21 = ColorKt.Color(4279901214L);
                    long jColor22 = ColorKt.Color(4293716450L);
                    long jColor23 = ColorKt.Color(4284112742L);
                    long jColor24 = ColorKt.Color(4294967295L);
                    obj = ColorSchemeKt.lightColorScheme-C-Xl9yA$default(primary2, j7, j8, jColor13, 0L, jColor14, j9, jColor15, jColor16, j10, j11, j12, jColor17, jColor18, jColor19, jColor20, jColor21, jColor22, jColor23, 0L, 0L, 0L, ColorKt.Color(4292621637L), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, ColorKt.Color(771751936), ColorKt.Color(335544320), 0L, 0L, ColorKt.Color(4293979623L), ColorKt.Color(4293519071L), ColorKt.Color(4293058262L), ColorKt.Color(4294374640L), jColor24, 0L, 859308048, 8, (Object) null);
                }
                $composer3.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ColorScheme colorScheme = (ColorScheme) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            MaterialThemeKt.MaterialTheme(colorScheme, RabbitShapesScheme, RabbitTypography, function2, $composer3, (($dirty << 3) & 7168) | 432, 0);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            accentPreset2 = accentPreset3;
            darkTheme2 = darkTheme3;
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
            darkTheme2 = z;
            accentPreset2 = accentPreset;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2, Object obj3) {
                    return ThemeKt.UniversalBrowserTheme$lambda$1(accentPreset2, darkTheme2, function2, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }
}
