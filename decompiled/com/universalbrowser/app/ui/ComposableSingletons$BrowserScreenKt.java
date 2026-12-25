package com.universalbrowser.app.ui;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.AddToHomeScreenKt;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.AddBoxKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.AppsKt;
import androidx.compose.material.icons.filled.BookmarksKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.ComputerKt;
import androidx.compose.material.icons.filled.DeleteForeverKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.ExtensionKt;
import androidx.compose.material.icons.filled.FindInPageKt;
import androidx.compose.material.icons.filled.HistoryKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material.icons.filled.KeyboardArrowUpKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.PictureInPictureAltKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.PublicKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material.icons.filled.ShieldKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material.icons.filled.VpnKeyKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.universalbrowser.app.R;
import com.universalbrowser.app.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$BrowserScreenKt {
    public static final ComposableSingletons$BrowserScreenKt INSTANCE = new ComposableSingletons$BrowserScreenKt();

    /* JADX INFO: renamed from: lambda$-699300696, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f65lambda$699300696 = ComposableLambdaKt.composableLambdaInstance(-699300696, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__699300696$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1361973841 = ComposableLambdaKt.composableLambdaInstance(1361973841, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda126
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1361973841$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1413017456 = ComposableLambdaKt.composableLambdaInstance(1413017456, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda138
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1413017456$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1435345692, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f17lambda$1435345692 = ComposableLambdaKt.composableLambdaInstance(-1435345692, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda150
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1435345692$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-485195335, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f56lambda$485195335 = ComposableLambdaKt.composableLambdaInstance(-485195335, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda4
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__485195335$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1822389000 = ComposableLambdaKt.composableLambdaInstance(1822389000, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda16
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1822389000$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$243712717 = ComposableLambdaKt.composableLambdaInstance(243712717, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda28
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_243712717$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1452806952 = ComposableLambdaKt.composableLambdaInstance(1452806952, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda40
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1452806952$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1769106502, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f29lambda$1769106502 = ComposableLambdaKt.composableLambdaInstance(-1769106502, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda52
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1769106502$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$538477833 = ComposableLambdaKt.composableLambdaInstance(538477833, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda64
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_538477833$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1040198450, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f0lambda$1040198450 = ComposableLambdaKt.composableLambdaInstance(-1040198450, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda22
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1040198450$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$168895785 = ComposableLambdaKt.composableLambdaInstance(168895785, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda73
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_168895785$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1241949627 = ComposableLambdaKt.composableLambdaInstance(1241949627, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda85
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1241949627$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-745433334, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f67lambda$745433334 = ComposableLambdaKt.composableLambdaInstance(-745433334, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda97
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__745433334$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1970857679 = ComposableLambdaKt.composableLambdaInstance(1970857679, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda109
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1970857679$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1359844448, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f15lambda$1359844448 = ComposableLambdaKt.composableLambdaInstance(-1359844448, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda120
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1359844448$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-655590825, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f63lambda$655590825 = ComposableLambdaKt.composableLambdaInstance(-655590825, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda121
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__655590825$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1961553272, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f39lambda$1961553272 = ComposableLambdaKt.composableLambdaInstance(-1961553272, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda122
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1961553272$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1098417654, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f1lambda$1098417654 = ComposableLambdaKt.composableLambdaInstance(-1098417654, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda123
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1098417654$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$803089644 = ComposableLambdaKt.composableLambdaInstance(803089644, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda124
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_803089644$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1746385621 = ComposableLambdaKt.composableLambdaInstance(1746385621, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda127
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1746385621$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-429530700, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f54lambda$429530700 = ComposableLambdaKt.composableLambdaInstance(-429530700, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda128
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__429530700$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$276614419 = ComposableLambdaKt.composableLambdaInstance(276614419, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda129
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_276614419$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1742330801 = ComposableLambdaKt.composableLambdaInstance(1742330801, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda130
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1742330801$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-862239638, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f74lambda$862239638 = ComposableLambdaKt.composableLambdaInstance(-862239638, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda131
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__862239638$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$891469525 = ComposableLambdaKt.composableLambdaInstance(891469525, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda132
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_891469525$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1180981072, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f7lambda$1180981072 = ComposableLambdaKt.composableLambdaInstance(-1180981072, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda133
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1180981072$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-832732391, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f72lambda$832732391 = ComposableLambdaKt.composableLambdaInstance(-832732391, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda134
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__832732391$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1608250801, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f25lambda$1608250801 = ComposableLambdaKt.composableLambdaInstance(-1608250801, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda135
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1608250801$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1260002120, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f12lambda$1260002120 = ComposableLambdaKt.composableLambdaInstance(-1260002120, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda137
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1260002120$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-632431860, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f61lambda$632431860 = ComposableLambdaKt.composableLambdaInstance(-632431860, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda139
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__632431860$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$920655501 = ComposableLambdaKt.composableLambdaInstance(920655501, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda140
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_920655501$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-110810762, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2lambda$110810762 = ComposableLambdaKt.composableLambdaInstance(-110810762, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda141
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__110810762$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-431417846, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f55lambda$431417846 = ComposableLambdaKt.composableLambdaInstance(-431417846, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda142
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__431417846$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-524188633, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f58lambda$524188633 = ComposableLambdaKt.composableLambdaInstance(-524188633, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda143
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__524188633$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1754305779 = ComposableLambdaKt.composableLambdaInstance(1754305779, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda144
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1754305779$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1499074608, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f20lambda$1499074608 = ComposableLambdaKt.composableLambdaInstance(-1499074608, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda145
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1499074608$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-775080558, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f68lambda$775080558 = ComposableLambdaKt.composableLambdaInstance(-775080558, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda146
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__775080558$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$266506351 = ComposableLambdaKt.composableLambdaInstance(266506351, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda148
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_266506351$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$990500401 = ComposableLambdaKt.composableLambdaInstance(990500401, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda149
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_990500401$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2032087310 = ComposableLambdaKt.composableLambdaInstance(2032087310, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda151
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_2032087310$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1538885936, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f22lambda$1538885936 = ComposableLambdaKt.composableLambdaInstance(-1538885936, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda152
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1538885936$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-497299027, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f57lambda$497299027 = ComposableLambdaKt.composableLambdaInstance(-497299027, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda153
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__497299027$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$35504207 = ComposableLambdaKt.composableLambdaInstance(35504207, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda154
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_35504207$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1766649388 = ComposableLambdaKt.composableLambdaInstance(1766649388, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda155
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1766649388$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$226695023 = ComposableLambdaKt.composableLambdaInstance(226695023, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda156
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_226695023$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1268281932 = ComposableLambdaKt.composableLambdaInstance(1268281932, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda157
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1268281932$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-537110355, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f59lambda$537110355 = ComposableLambdaKt.composableLambdaInstance(-537110355, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__537110355$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$504476554 = ComposableLambdaKt.composableLambdaInstance(504476554, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_504476554$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1228470604 = ComposableLambdaKt.composableLambdaInstance(1228470604, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda3
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1228470604$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2024909783, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f42lambda$2024909783 = ComposableLambdaKt.composableLambdaInstance(-2024909783, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda5
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__2024909783$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-259328824, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f50lambda$259328824 = ComposableLambdaKt.composableLambdaInstance(-259328824, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda6
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__259328824$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1590982642 = ComposableLambdaKt.composableLambdaInstance(1590982642, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda7
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1590982642$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-938403695, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f77lambda$938403695 = ComposableLambdaKt.composableLambdaInstance(-938403695, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda8
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__938403695$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1397245843, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f16lambda$1397245843 = ComposableLambdaKt.composableLambdaInstance(-1397245843, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda9
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1397245843$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$827177264 = ComposableLambdaKt.composableLambdaInstance(827177264, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda10
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_827177264$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$368335116 = ComposableLambdaKt.composableLambdaInstance(368335116, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda12
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_368335116$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2133916075 = ComposableLambdaKt.composableLambdaInstance(2133916075, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda13
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_2133916075$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-395470262, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f52lambda$395470262 = ComposableLambdaKt.composableLambdaInstance(-395470262, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda14
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__395470262$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1828952845 = ComposableLambdaKt.composableLambdaInstance(1828952845, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda15
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1828952845$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1357077323, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f14lambda$1357077323 = ComposableLambdaKt.composableLambdaInstance(-1357077323, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda17
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1357077323$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$242348460 = ComposableLambdaKt.composableLambdaInstance(242348460, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda18
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_242348460$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1242472081, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f11lambda$1242472081 = ComposableLambdaKt.composableLambdaInstance(-1242472081, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda19
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1242472081$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-118242803, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f8lambda$118242803 = ComposableLambdaKt.composableLambdaInstance(-118242803, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda20
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__118242803$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1531757740 = ComposableLambdaKt.composableLambdaInstance(1531757740, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda21
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1531757740$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$804388009 = ComposableLambdaKt.composableLambdaInstance(804388009, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda23
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_804388009$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-742230214, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f66lambda$742230214 = ComposableLambdaKt.composableLambdaInstance(-742230214, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda24
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__742230214$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1926294546 = ComposableLambdaKt.composableLambdaInstance(1926294546, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda25
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1926294546$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1674025743, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f26lambda$1674025743 = ComposableLambdaKt.composableLambdaInstance(-1674025743, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda26
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1674025743$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1915453630, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f37lambda$1915453630 = ComposableLambdaKt.composableLambdaInstance(-1915453630, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda27
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1915453630$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-979378736, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f78lambda$979378736 = ComposableLambdaKt.composableLambdaInstance(-979378736, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda29
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__979378736$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1220806623, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f10lambda$1220806623 = ComposableLambdaKt.composableLambdaInstance(-1220806623, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda30
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1220806623$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1201319742, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f9lambda$1201319742 = ComposableLambdaKt.composableLambdaInstance(-1201319742, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda31
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1201319742$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1158978026, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f4lambda$1158978026 = ComposableLambdaKt.composableLambdaInstance(-1158978026, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda32
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1158978026$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2072955589, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f46lambda$2072955589 = ComposableLambdaKt.composableLambdaInstance(-2072955589, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda34
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__2072955589$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$14380595 = ComposableLambdaKt.composableLambdaInstance(14380595, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda35
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_14380595$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$841791097 = ComposableLambdaKt.composableLambdaInstance(841791097, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda36
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_841791097$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1114266141 = ComposableLambdaKt.composableLambdaInstance(1114266141, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda37
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1114266141$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$308790598 = ComposableLambdaKt.composableLambdaInstance(308790598, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda38
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_308790598$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1641523990 = ComposableLambdaKt.composableLambdaInstance(1641523990, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda39
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1641523990$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1770742956, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f30lambda$1770742956 = ComposableLambdaKt.composableLambdaInstance(-1770742956, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda41
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1770742956$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-404945641, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f53lambda$404945641 = ComposableLambdaKt.composableLambdaInstance(-404945641, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda42
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__404945641$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$535545133 = ComposableLambdaKt.composableLambdaInstance(535545133, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda43
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_535545133$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1865885649 = ComposableLambdaKt.composableLambdaInstance(1865885649, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda45
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1865885649$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1649598003 = ComposableLambdaKt.composableLambdaInstance(1649598003, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda46
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1649598003$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-254316323, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f49lambda$254316323 = ComposableLambdaKt.composableLambdaInstance(-254316323, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda47
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__254316323$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1527502228 = ComposableLambdaKt.composableLambdaInstance(1527502228, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda48
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1527502228$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1960101316 = ComposableLambdaKt.composableLambdaInstance(1960101316, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda49
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1960101316$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1532146630 = ComposableLambdaKt.composableLambdaInstance(1532146630, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda50
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1532146630$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1596499805, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f24lambda$1596499805 = ComposableLambdaKt.composableLambdaInstance(-1596499805, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda51
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1596499805$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1787601845, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f31lambda$1787601845 = ComposableLambdaKt.composableLambdaInstance(-1787601845, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda53
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1787601845$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1408305747 = ComposableLambdaKt.composableLambdaInstance(1408305747, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda54
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1408305747$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1192018101 = ComposableLambdaKt.composableLambdaInstance(1192018101, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda56
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1192018101$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1793199212 = ComposableLambdaKt.composableLambdaInstance(1793199212, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda57
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1793199212$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1323462136 = ComposableLambdaKt.composableLambdaInstance(1323462136, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda58
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1323462136$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$406786766 = ComposableLambdaKt.composableLambdaInstance(406786766, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda59
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_406786766$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-808835284, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f71lambda$808835284 = ComposableLambdaKt.composableLambdaInstance(-808835284, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda60
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__808835284$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-917460637, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f76lambda$917460637 = ComposableLambdaKt.composableLambdaInstance(-917460637, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda61
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__917460637$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1750639839, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f28lambda$1750639839 = ComposableLambdaKt.composableLambdaInstance(-1750639839, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda62
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1750639839$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$482484862 = ComposableLambdaKt.composableLambdaInstance(482484862, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda63
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_482484862$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-237527969, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f47lambda$237527969 = ComposableLambdaKt.composableLambdaInstance(-237527969, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda70
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__237527969$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1816202972 = ComposableLambdaKt.composableLambdaInstance(1816202972, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda81
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1816202972$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1144690139, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f3lambda$1144690139 = ComposableLambdaKt.composableLambdaInstance(-1144690139, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda92
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1144690139$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1618818917 = ComposableLambdaKt.composableLambdaInstance(1618818917, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda103
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1618818917$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1169331442, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f5lambda$1169331442 = ComposableLambdaKt.composableLambdaInstance(-1169331442, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda114
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1169331442$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$317360719 = ComposableLambdaKt.composableLambdaInstance(317360719, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda125
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_317360719$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1887486253 = ComposableLambdaKt.composableLambdaInstance(1887486253, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda136
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1887486253$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1792132046 = ComposableLambdaKt.composableLambdaInstance(1792132046, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda147
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1792132046$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$926286904 = ComposableLambdaKt.composableLambdaInstance(926286904, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda158
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_926286904$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$931639986 = ComposableLambdaKt.composableLambdaInstance(931639986, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda11
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_931639986$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$1535664987 = ComposableLambdaKt.composableLambdaInstance(1535664987, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda33
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1535664987$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-610276951, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f60lambda$610276951 = ComposableLambdaKt.composableLambdaInstance(-610276951, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda44
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__610276951$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1174817369 = ComposableLambdaKt.composableLambdaInstance(1174817369, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda55
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1174817369$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1446813731, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f19lambda$1446813731 = ComposableLambdaKt.composableLambdaInstance(-1446813731, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda65
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1446813731$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-635442380, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f62lambda$635442380 = ComposableLambdaKt.composableLambdaInstance(-635442380, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda66
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__635442380$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-805058926, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f70lambda$805058926 = ComposableLambdaKt.composableLambdaInstance(-805058926, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda67
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__805058926$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-858546081, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f73lambda$858546081 = ComposableLambdaKt.composableLambdaInstance(-858546081, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda68
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__858546081$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2035793306, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f43lambda$2035793306 = ComposableLambdaKt.composableLambdaInstance(-2035793306, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda69
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__2035793306$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1983121058 = ComposableLambdaKt.composableLambdaInstance(1983121058, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda71
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1983121058$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1825449493, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f32lambda$1825449493 = ComposableLambdaKt.composableLambdaInstance(-1825449493, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda72
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1825449493$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1374041641 = ComposableLambdaKt.composableLambdaInstance(1374041641, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda74
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1374041641$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1176518170, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f6lambda$1176518170 = ComposableLambdaKt.composableLambdaInstance(-1176518170, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda75
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1176518170$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1852150840 = ComposableLambdaKt.composableLambdaInstance(1852150840, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda76
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1852150840$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1531265972, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f21lambda$1531265972 = ComposableLambdaKt.composableLambdaInstance(-1531265972, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda77
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1531265972$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1476518634 = ComposableLambdaKt.composableLambdaInstance(1476518634, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda78
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1476518634$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-904178656, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f75lambda$904178656 = ComposableLambdaKt.composableLambdaInstance(-904178656, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda79
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__904178656$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-985767108, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f79lambda$985767108 = ComposableLambdaKt.composableLambdaInstance(-985767108, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda80
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__985767108$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$305902936 = ComposableLambdaKt.composableLambdaInstance(305902936, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda82
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_305902936$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$505033226 = ComposableLambdaKt.composableLambdaInstance(505033226, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda83
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_505033226$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1727251905 = ComposableLambdaKt.composableLambdaInstance(1727251905, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda84
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1727251905$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-172664574, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f27lambda$172664574 = ComposableLambdaKt.composableLambdaInstance(-172664574, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda86
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__172664574$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2046261536, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f44lambda$2046261536 = ComposableLambdaKt.composableLambdaInstance(-2046261536, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda87
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__2046261536$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1267018057 = ComposableLambdaKt.composableLambdaInstance(1267018057, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda88
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1267018057$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2006261482, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f41lambda$2006261482 = ComposableLambdaKt.composableLambdaInstance(-2006261482, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda89
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__2006261482$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2058704755, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f45lambda$2058704755 = ComposableLambdaKt.composableLambdaInstance(-2058704755, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda90
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__2058704755$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$398780238 = ComposableLambdaKt.composableLambdaInstance(398780238, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda91
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_398780238$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$202554643 = ComposableLambdaKt.composableLambdaInstance(202554643, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda93
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_202554643$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$599902888 = ComposableLambdaKt.composableLambdaInstance(599902888, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda94
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_599902888$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-690652911, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f64lambda$690652911 = ComposableLambdaKt.composableLambdaInstance(-690652911, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda95
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__690652911$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$268988211 = ComposableLambdaKt.composableLambdaInstance(268988211, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda96
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_268988211$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-242023948, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f48lambda$242023948 = ComposableLambdaKt.composableLambdaInstance(-242023948, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda98
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__242023948$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$402817907 = ComposableLambdaKt.composableLambdaInstance(402817907, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda99
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_402817907$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1885635390, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f35lambda$1885635390 = ComposableLambdaKt.composableLambdaInstance(-1885635390, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda100
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1885635390$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1675764871 = ComposableLambdaKt.composableLambdaInstance(1675764871, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda101
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1675764871$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2004049576, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f40lambda$2004049576 = ComposableLambdaKt.composableLambdaInstance(-2004049576, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda102
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__2004049576$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-285902833, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f51lambda$285902833 = ComposableLambdaKt.composableLambdaInstance(-285902833, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda104
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__285902833$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1849776296, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f33lambda$1849776296 = ComposableLambdaKt.composableLambdaInstance(-1849776296, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda105
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1849776296$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1551543776, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f23lambda$1551543776 = ComposableLambdaKt.composableLambdaInstance(-1551543776, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda106
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1551543776$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1894427585, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f36lambda$1894427585 = ComposableLambdaKt.composableLambdaInstance(-1894427585, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda107
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1894427585$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1438838282, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f18lambda$1438838282 = ComposableLambdaKt.composableLambdaInstance(-1438838282, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda108
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1438838282$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1348561655 = ComposableLambdaKt.composableLambdaInstance(1348561655, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda110
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1348561655$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1852137255, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f34lambda$1852137255 = ComposableLambdaKt.composableLambdaInstance(-1852137255, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda111
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1852137255$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1324986058, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f13lambda$1324986058 = ComposableLambdaKt.composableLambdaInstance(-1324986058, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda112
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda__1324986058$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1227315616 = ComposableLambdaKt.composableLambdaInstance(1227315616, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda113
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda_1227315616$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1774879929 = ComposableLambdaKt.composableLambdaInstance(1774879929, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda115
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_1774879929$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1924836802, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f38lambda$1924836802 = ComposableLambdaKt.composableLambdaInstance(-1924836802, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda116
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__1924836802$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$957396573 = ComposableLambdaKt.composableLambdaInstance(957396573, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda117
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_957396573$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$580746943 = ComposableLambdaKt.composableLambdaInstance(580746943, false, new Function2() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda118
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BrowserScreenKt.lambda_580746943$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-803667799, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f69lambda$803667799 = ComposableLambdaKt.composableLambdaInstance(-803667799, false, new Function3() { // from class: com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt$$ExternalSyntheticLambda119
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BrowserScreenKt.lambda__803667799$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1040198450$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m272getLambda$1040198450$app_debug() {
        return f0lambda$1040198450;
    }

    /* JADX INFO: renamed from: getLambda$-1098417654$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m273getLambda$1098417654$app_debug() {
        return f1lambda$1098417654;
    }

    /* JADX INFO: renamed from: getLambda$-110810762$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m274getLambda$110810762$app_debug() {
        return f2lambda$110810762;
    }

    /* JADX INFO: renamed from: getLambda$-1144690139$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m275getLambda$1144690139$app_debug() {
        return f3lambda$1144690139;
    }

    /* JADX INFO: renamed from: getLambda$-1158978026$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m276getLambda$1158978026$app_debug() {
        return f4lambda$1158978026;
    }

    /* JADX INFO: renamed from: getLambda$-1169331442$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m277getLambda$1169331442$app_debug() {
        return f5lambda$1169331442;
    }

    /* JADX INFO: renamed from: getLambda$-1176518170$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m278getLambda$1176518170$app_debug() {
        return f6lambda$1176518170;
    }

    /* JADX INFO: renamed from: getLambda$-1180981072$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m279getLambda$1180981072$app_debug() {
        return f7lambda$1180981072;
    }

    /* JADX INFO: renamed from: getLambda$-118242803$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m280getLambda$118242803$app_debug() {
        return f8lambda$118242803;
    }

    /* JADX INFO: renamed from: getLambda$-1201319742$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m281getLambda$1201319742$app_debug() {
        return f9lambda$1201319742;
    }

    /* JADX INFO: renamed from: getLambda$-1220806623$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m282getLambda$1220806623$app_debug() {
        return f10lambda$1220806623;
    }

    /* JADX INFO: renamed from: getLambda$-1242472081$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m283getLambda$1242472081$app_debug() {
        return f11lambda$1242472081;
    }

    /* JADX INFO: renamed from: getLambda$-1260002120$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m284getLambda$1260002120$app_debug() {
        return f12lambda$1260002120;
    }

    /* JADX INFO: renamed from: getLambda$-1324986058$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m285getLambda$1324986058$app_debug() {
        return f13lambda$1324986058;
    }

    /* JADX INFO: renamed from: getLambda$-1357077323$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m286getLambda$1357077323$app_debug() {
        return f14lambda$1357077323;
    }

    /* JADX INFO: renamed from: getLambda$-1359844448$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m287getLambda$1359844448$app_debug() {
        return f15lambda$1359844448;
    }

    /* JADX INFO: renamed from: getLambda$-1397245843$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m288getLambda$1397245843$app_debug() {
        return f16lambda$1397245843;
    }

    /* JADX INFO: renamed from: getLambda$-1435345692$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m289getLambda$1435345692$app_debug() {
        return f17lambda$1435345692;
    }

    /* JADX INFO: renamed from: getLambda$-1438838282$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m290getLambda$1438838282$app_debug() {
        return f18lambda$1438838282;
    }

    /* JADX INFO: renamed from: getLambda$-1446813731$app_debug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m291getLambda$1446813731$app_debug() {
        return f19lambda$1446813731;
    }

    /* JADX INFO: renamed from: getLambda$-1499074608$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m292getLambda$1499074608$app_debug() {
        return f20lambda$1499074608;
    }

    /* JADX INFO: renamed from: getLambda$-1531265972$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m293getLambda$1531265972$app_debug() {
        return f21lambda$1531265972;
    }

    /* JADX INFO: renamed from: getLambda$-1538885936$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m294getLambda$1538885936$app_debug() {
        return f22lambda$1538885936;
    }

    /* JADX INFO: renamed from: getLambda$-1551543776$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m295getLambda$1551543776$app_debug() {
        return f23lambda$1551543776;
    }

    /* JADX INFO: renamed from: getLambda$-1596499805$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m296getLambda$1596499805$app_debug() {
        return f24lambda$1596499805;
    }

    /* JADX INFO: renamed from: getLambda$-1608250801$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m297getLambda$1608250801$app_debug() {
        return f25lambda$1608250801;
    }

    /* JADX INFO: renamed from: getLambda$-1674025743$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m298getLambda$1674025743$app_debug() {
        return f26lambda$1674025743;
    }

    /* JADX INFO: renamed from: getLambda$-172664574$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m299getLambda$172664574$app_debug() {
        return f27lambda$172664574;
    }

    /* JADX INFO: renamed from: getLambda$-1750639839$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m300getLambda$1750639839$app_debug() {
        return f28lambda$1750639839;
    }

    /* JADX INFO: renamed from: getLambda$-1769106502$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m301getLambda$1769106502$app_debug() {
        return f29lambda$1769106502;
    }

    /* JADX INFO: renamed from: getLambda$-1770742956$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m302getLambda$1770742956$app_debug() {
        return f30lambda$1770742956;
    }

    /* JADX INFO: renamed from: getLambda$-1787601845$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m303getLambda$1787601845$app_debug() {
        return f31lambda$1787601845;
    }

    /* JADX INFO: renamed from: getLambda$-1825449493$app_debug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m304getLambda$1825449493$app_debug() {
        return f32lambda$1825449493;
    }

    /* JADX INFO: renamed from: getLambda$-1849776296$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m305getLambda$1849776296$app_debug() {
        return f33lambda$1849776296;
    }

    /* JADX INFO: renamed from: getLambda$-1852137255$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m306getLambda$1852137255$app_debug() {
        return f34lambda$1852137255;
    }

    /* JADX INFO: renamed from: getLambda$-1885635390$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m307getLambda$1885635390$app_debug() {
        return f35lambda$1885635390;
    }

    /* JADX INFO: renamed from: getLambda$-1894427585$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m308getLambda$1894427585$app_debug() {
        return f36lambda$1894427585;
    }

    /* JADX INFO: renamed from: getLambda$-1915453630$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m309getLambda$1915453630$app_debug() {
        return f37lambda$1915453630;
    }

    /* JADX INFO: renamed from: getLambda$-1924836802$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m310getLambda$1924836802$app_debug() {
        return f38lambda$1924836802;
    }

    /* JADX INFO: renamed from: getLambda$-1961553272$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m311getLambda$1961553272$app_debug() {
        return f39lambda$1961553272;
    }

    /* JADX INFO: renamed from: getLambda$-2004049576$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m312getLambda$2004049576$app_debug() {
        return f40lambda$2004049576;
    }

    /* JADX INFO: renamed from: getLambda$-2006261482$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m313getLambda$2006261482$app_debug() {
        return f41lambda$2006261482;
    }

    /* JADX INFO: renamed from: getLambda$-2024909783$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m314getLambda$2024909783$app_debug() {
        return f42lambda$2024909783;
    }

    /* JADX INFO: renamed from: getLambda$-2035793306$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m315getLambda$2035793306$app_debug() {
        return f43lambda$2035793306;
    }

    /* JADX INFO: renamed from: getLambda$-2046261536$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m316getLambda$2046261536$app_debug() {
        return f44lambda$2046261536;
    }

    /* JADX INFO: renamed from: getLambda$-2058704755$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m317getLambda$2058704755$app_debug() {
        return f45lambda$2058704755;
    }

    /* JADX INFO: renamed from: getLambda$-2072955589$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m318getLambda$2072955589$app_debug() {
        return f46lambda$2072955589;
    }

    /* JADX INFO: renamed from: getLambda$-237527969$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m319getLambda$237527969$app_debug() {
        return f47lambda$237527969;
    }

    /* JADX INFO: renamed from: getLambda$-242023948$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m320getLambda$242023948$app_debug() {
        return f48lambda$242023948;
    }

    /* JADX INFO: renamed from: getLambda$-254316323$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m321getLambda$254316323$app_debug() {
        return f49lambda$254316323;
    }

    /* JADX INFO: renamed from: getLambda$-259328824$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m322getLambda$259328824$app_debug() {
        return f50lambda$259328824;
    }

    /* JADX INFO: renamed from: getLambda$-285902833$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m323getLambda$285902833$app_debug() {
        return f51lambda$285902833;
    }

    /* JADX INFO: renamed from: getLambda$-395470262$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m324getLambda$395470262$app_debug() {
        return f52lambda$395470262;
    }

    /* JADX INFO: renamed from: getLambda$-404945641$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m325getLambda$404945641$app_debug() {
        return f53lambda$404945641;
    }

    /* JADX INFO: renamed from: getLambda$-429530700$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m326getLambda$429530700$app_debug() {
        return f54lambda$429530700;
    }

    /* JADX INFO: renamed from: getLambda$-431417846$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m327getLambda$431417846$app_debug() {
        return f55lambda$431417846;
    }

    /* JADX INFO: renamed from: getLambda$-485195335$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m328getLambda$485195335$app_debug() {
        return f56lambda$485195335;
    }

    /* JADX INFO: renamed from: getLambda$-497299027$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m329getLambda$497299027$app_debug() {
        return f57lambda$497299027;
    }

    /* JADX INFO: renamed from: getLambda$-524188633$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m330getLambda$524188633$app_debug() {
        return f58lambda$524188633;
    }

    /* JADX INFO: renamed from: getLambda$-537110355$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m331getLambda$537110355$app_debug() {
        return f59lambda$537110355;
    }

    /* JADX INFO: renamed from: getLambda$-610276951$app_debug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m332getLambda$610276951$app_debug() {
        return f60lambda$610276951;
    }

    /* JADX INFO: renamed from: getLambda$-632431860$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m333getLambda$632431860$app_debug() {
        return f61lambda$632431860;
    }

    /* JADX INFO: renamed from: getLambda$-635442380$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m334getLambda$635442380$app_debug() {
        return f62lambda$635442380;
    }

    /* JADX INFO: renamed from: getLambda$-655590825$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m335getLambda$655590825$app_debug() {
        return f63lambda$655590825;
    }

    /* JADX INFO: renamed from: getLambda$-690652911$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m336getLambda$690652911$app_debug() {
        return f64lambda$690652911;
    }

    /* JADX INFO: renamed from: getLambda$-699300696$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m337getLambda$699300696$app_debug() {
        return f65lambda$699300696;
    }

    /* JADX INFO: renamed from: getLambda$-742230214$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m338getLambda$742230214$app_debug() {
        return f66lambda$742230214;
    }

    /* JADX INFO: renamed from: getLambda$-745433334$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m339getLambda$745433334$app_debug() {
        return f67lambda$745433334;
    }

    /* JADX INFO: renamed from: getLambda$-775080558$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m340getLambda$775080558$app_debug() {
        return f68lambda$775080558;
    }

    /* JADX INFO: renamed from: getLambda$-803667799$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m341getLambda$803667799$app_debug() {
        return f69lambda$803667799;
    }

    /* JADX INFO: renamed from: getLambda$-805058926$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m342getLambda$805058926$app_debug() {
        return f70lambda$805058926;
    }

    /* JADX INFO: renamed from: getLambda$-808835284$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m343getLambda$808835284$app_debug() {
        return f71lambda$808835284;
    }

    /* JADX INFO: renamed from: getLambda$-832732391$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m344getLambda$832732391$app_debug() {
        return f72lambda$832732391;
    }

    /* JADX INFO: renamed from: getLambda$-858546081$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m345getLambda$858546081$app_debug() {
        return f73lambda$858546081;
    }

    /* JADX INFO: renamed from: getLambda$-862239638$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m346getLambda$862239638$app_debug() {
        return f74lambda$862239638;
    }

    /* JADX INFO: renamed from: getLambda$-904178656$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m347getLambda$904178656$app_debug() {
        return f75lambda$904178656;
    }

    /* JADX INFO: renamed from: getLambda$-917460637$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m348getLambda$917460637$app_debug() {
        return f76lambda$917460637;
    }

    /* JADX INFO: renamed from: getLambda$-938403695$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m349getLambda$938403695$app_debug() {
        return f77lambda$938403695;
    }

    /* JADX INFO: renamed from: getLambda$-979378736$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m350getLambda$979378736$app_debug() {
        return f78lambda$979378736;
    }

    /* JADX INFO: renamed from: getLambda$-985767108$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m351getLambda$985767108$app_debug() {
        return f79lambda$985767108;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1114266141$app_debug() {
        return lambda$1114266141;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1174817369$app_debug() {
        return lambda$1174817369;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1192018101$app_debug() {
        return lambda$1192018101;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1227315616$app_debug() {
        return lambda$1227315616;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1228470604$app_debug() {
        return lambda$1228470604;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1241949627$app_debug() {
        return lambda$1241949627;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1267018057$app_debug() {
        return lambda$1267018057;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1268281932$app_debug() {
        return lambda$1268281932;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1323462136$app_debug() {
        return lambda$1323462136;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1348561655$app_debug() {
        return lambda$1348561655;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1361973841$app_debug() {
        return lambda$1361973841;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1374041641$app_debug() {
        return lambda$1374041641;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1408305747$app_debug() {
        return lambda$1408305747;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1413017456$app_debug() {
        return lambda$1413017456;
    }

    public final Function2<Composer, Integer, Unit> getLambda$14380595$app_debug() {
        return lambda$14380595;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1452806952$app_debug() {
        return lambda$1452806952;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1476518634$app_debug() {
        return lambda$1476518634;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1527502228$app_debug() {
        return lambda$1527502228;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1531757740$app_debug() {
        return lambda$1531757740;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1532146630$app_debug() {
        return lambda$1532146630;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$1535664987$app_debug() {
        return lambda$1535664987;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1590982642$app_debug() {
        return lambda$1590982642;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1618818917$app_debug() {
        return lambda$1618818917;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1641523990$app_debug() {
        return lambda$1641523990;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1649598003$app_debug() {
        return lambda$1649598003;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1675764871$app_debug() {
        return lambda$1675764871;
    }

    public final Function2<Composer, Integer, Unit> getLambda$168895785$app_debug() {
        return lambda$168895785;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1727251905$app_debug() {
        return lambda$1727251905;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1742330801$app_debug() {
        return lambda$1742330801;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1746385621$app_debug() {
        return lambda$1746385621;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1754305779$app_debug() {
        return lambda$1754305779;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1766649388$app_debug() {
        return lambda$1766649388;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1774879929$app_debug() {
        return lambda$1774879929;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1792132046$app_debug() {
        return lambda$1792132046;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1793199212$app_debug() {
        return lambda$1793199212;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1816202972$app_debug() {
        return lambda$1816202972;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1822389000$app_debug() {
        return lambda$1822389000;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1828952845$app_debug() {
        return lambda$1828952845;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1852150840$app_debug() {
        return lambda$1852150840;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1865885649$app_debug() {
        return lambda$1865885649;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1887486253$app_debug() {
        return lambda$1887486253;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1926294546$app_debug() {
        return lambda$1926294546;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1960101316$app_debug() {
        return lambda$1960101316;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1970857679$app_debug() {
        return lambda$1970857679;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1983121058$app_debug() {
        return lambda$1983121058;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$202554643$app_debug() {
        return lambda$202554643;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2032087310$app_debug() {
        return lambda$2032087310;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2133916075$app_debug() {
        return lambda$2133916075;
    }

    public final Function2<Composer, Integer, Unit> getLambda$226695023$app_debug() {
        return lambda$226695023;
    }

    public final Function2<Composer, Integer, Unit> getLambda$242348460$app_debug() {
        return lambda$242348460;
    }

    public final Function2<Composer, Integer, Unit> getLambda$243712717$app_debug() {
        return lambda$243712717;
    }

    public final Function2<Composer, Integer, Unit> getLambda$266506351$app_debug() {
        return lambda$266506351;
    }

    public final Function2<Composer, Integer, Unit> getLambda$268988211$app_debug() {
        return lambda$268988211;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$276614419$app_debug() {
        return lambda$276614419;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$305902936$app_debug() {
        return lambda$305902936;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$308790598$app_debug() {
        return lambda$308790598;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$317360719$app_debug() {
        return lambda$317360719;
    }

    public final Function2<Composer, Integer, Unit> getLambda$35504207$app_debug() {
        return lambda$35504207;
    }

    public final Function2<Composer, Integer, Unit> getLambda$368335116$app_debug() {
        return lambda$368335116;
    }

    public final Function2<Composer, Integer, Unit> getLambda$398780238$app_debug() {
        return lambda$398780238;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$402817907$app_debug() {
        return lambda$402817907;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$406786766$app_debug() {
        return lambda$406786766;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$482484862$app_debug() {
        return lambda$482484862;
    }

    public final Function2<Composer, Integer, Unit> getLambda$504476554$app_debug() {
        return lambda$504476554;
    }

    public final Function2<Composer, Integer, Unit> getLambda$505033226$app_debug() {
        return lambda$505033226;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$535545133$app_debug() {
        return lambda$535545133;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$538477833$app_debug() {
        return lambda$538477833;
    }

    public final Function2<Composer, Integer, Unit> getLambda$580746943$app_debug() {
        return lambda$580746943;
    }

    public final Function2<Composer, Integer, Unit> getLambda$599902888$app_debug() {
        return lambda$599902888;
    }

    public final Function2<Composer, Integer, Unit> getLambda$803089644$app_debug() {
        return lambda$803089644;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$804388009$app_debug() {
        return lambda$804388009;
    }

    public final Function2<Composer, Integer, Unit> getLambda$827177264$app_debug() {
        return lambda$827177264;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$841791097$app_debug() {
        return lambda$841791097;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$891469525$app_debug() {
        return lambda$891469525;
    }

    public final Function2<Composer, Integer, Unit> getLambda$920655501$app_debug() {
        return lambda$920655501;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$926286904$app_debug() {
        return lambda$926286904;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$931639986$app_debug() {
        return lambda$931639986;
    }

    public final Function2<Composer, Integer, Unit> getLambda$957396573$app_debug() {
        return lambda$957396573;
    }

    public final Function2<Composer, Integer, Unit> getLambda$990500401$app_debug() {
        return lambda$990500401;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__699300696$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C550@26683L86,551@26806L39,552@26959L10,552@26882L99:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-699300696, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-699300696.<anonymous> (BrowserScreen.kt:550)");
            }
            IconKt.Icon-ww6aTOc(PublicKt.getPublic(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            TextKt.Text--4IGK_g("Change Website", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 6, 3456, 53246);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1361973841$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C558@27390L10,558@27316L96:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1361973841, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1361973841.<anonymous> (BrowserScreen.kt:558)");
            }
            TextKt.Text--4IGK_g("Save as App", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 6, 3456, 53246);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1413017456$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C567@28018L10,567@27946L94:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1413017456, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1413017456.<anonymous> (BrowserScreen.kt:567)");
            }
            TextKt.Text--4IGK_g("App ↔ Web", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 6, 3456, 53246);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1435345692$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C791@40299L80:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1435345692, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1435345692.<anonymous> (BrowserScreen.kt:791)");
            }
            IconKt.Icon-ww6aTOc(AppsKt.getApps(Icons.INSTANCE.getDefault()), "Switch app or return to browser", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_243712717$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1047@50477L52:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(243712717, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$243712717.<anonymous> (BrowserScreen.kt:1047)");
            }
            TextKt.Text--4IGK_g("Change Website", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196614, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1452806952$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1052@50710L27:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1452806952, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1452806952.<anonymous> (BrowserScreen.kt:1052)");
            }
            TextKt.Text--4IGK_g("Enter URL or search", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__485195335$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C1064@51193L10:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-485195335, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-485195335.<anonymous> (BrowserScreen.kt:1064)");
            }
            TextKt.Text--4IGK_g("Go", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1822389000$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C1067@51327L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1822389000, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1822389000.<anonymous> (BrowserScreen.kt:1067)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1040198450$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1076@51625L55:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1040198450, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1040198450.<anonymous> (BrowserScreen.kt:1076)");
            }
            TextKt.Text--4IGK_g("Rename Cloned App", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196614, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_168895785$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1081@51869L16:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(168895785, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$168895785.<anonymous> (BrowserScreen.kt:1081)");
            }
            TextKt.Text--4IGK_g("App name", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1769106502$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C1093@52369L12:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1769106502, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1769106502.<anonymous> (BrowserScreen.kt:1093)");
            }
            TextKt.Text--4IGK_g("Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_538477833$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C1096@52498L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(538477833, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$538477833.<anonymous> (BrowserScreen.kt:1096)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1970857679$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1112@53180L52:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1970857679, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1970857679.<anonymous> (BrowserScreen.kt:1112)");
            }
            TextKt.Text--4IGK_g("Convert to App", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196614, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1359844448$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1118@53515L16:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1359844448, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1359844448.<anonymous> (BrowserScreen.kt:1118)");
            }
            TextKt.Text--4IGK_g("App Name", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__655590825$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1125@53853L11:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-655590825, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-655590825.<anonymous> (BrowserScreen.kt:1125)");
            }
            TextKt.Text--4IGK_g("URL", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1241949627$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C1170@56489L26:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1241949627, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1241949627.<anonymous> (BrowserScreen.kt:1170)");
            }
            TextKt.Text--4IGK_g("Save & Open as App", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__745433334$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C1174@56654L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745433334, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-745433334.<anonymous> (BrowserScreen.kt:1174)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1961553272$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C1223@58944L34:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1961553272, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1961553272.<anonymous> (BrowserScreen.kt:1223)");
            }
            TextKt.Text--4IGK_g("Allow Music & Video Access", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1098417654$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C1235@59551L25:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1098417654, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1098417654.<anonymous> (BrowserScreen.kt:1235)");
            }
            TextKt.Text--4IGK_g("Open App Settings", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_803089644$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1429@68039L74:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(803089644, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$803089644.<anonymous> (BrowserScreen.kt:1429)");
            }
            IconKt.Icon-ww6aTOc(KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault()), "Previous match", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1746385621$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1432@68220L72:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1746385621, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1746385621.<anonymous> (BrowserScreen.kt:1432)");
            }
            IconKt.Icon-ww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), "Next match", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__429530700$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1435@68400L60:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-429530700, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-429530700.<anonymous> (BrowserScreen.kt:1435)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Close find", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_276614419$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C1473@69640L93,1474@69754L39,1475@69814L47:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(276614419, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$276614419.<anonymous> (BrowserScreen.kt:1473)");
            }
            IconKt.Icon-ww6aTOc(VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            TextKt.Text--4IGK_g("Private", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer, 6, 3456, 118782);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1742330801$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C1478@69956L83,1479@70060L39,1480@70120L47:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1742330801, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1742330801.<anonymous> (BrowserScreen.kt:1478)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            TextKt.Text--4IGK_g("New Tab", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer, 6, 3456, 118782);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__862239638$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1544@73406L59:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-862239638, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-862239638.<anonymous> (BrowserScreen.kt:1544)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Close tab", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_891469525$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C1674@78356L60,1675@78429L39,1676@78481L53:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(891469525, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$891469525.<anonymous> (BrowserScreen.kt:1674)");
            }
            IconKt.Icon-ww6aTOc(DeleteForeverKt.getDeleteForever(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            TextKt.Text--4IGK_g("Shred All Cookies, Cache, History & Site Data", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1180981072$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1946@90643L23:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1180981072, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1180981072.<anonymous> (BrowserScreen.kt:1946)");
            }
            TextKt.Text--4IGK_g("Proxy Host / IP", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__832732391$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1953@90938L12:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-832732391, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-832732391.<anonymous> (BrowserScreen.kt:1953)");
            }
            TextKt.Text--4IGK_g("Port", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1608250801$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1968@91475L27:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1608250801, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1608250801.<anonymous> (BrowserScreen.kt:1968)");
            }
            TextKt.Text--4IGK_g("Username (optional)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1260002120$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1975@91744L27:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1260002120, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1260002120.<anonymous> (BrowserScreen.kt:1975)");
            }
            TextKt.Text--4IGK_g("Password (optional)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__632431860$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1986@92138L62:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-632431860, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-632431860.<anonymous> (BrowserScreen.kt:1986)");
            }
            TextKt.Text--4IGK_g("Only proxy these domains (optional, blank = all sites)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_920655501$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1987@92232L36:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(920655501, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$920655501.<anonymous> (BrowserScreen.kt:1987)");
            }
            TextKt.Text--4IGK_g("e.g. youtube.com, reddit.com", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__110810762$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C2010@93044L26:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-110810762, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-110810762.<anonymous> (BrowserScreen.kt:2010)");
            }
            TextKt.Text--4IGK_g("Save & Apply Proxy", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__431417846$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2237@102554L15:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-431417846, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-431417846.<anonymous> (BrowserScreen.kt:2237)");
            }
            TextKt.Text--4IGK_g("New Tab", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__524188633$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2238@102617L50:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-524188633, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-524188633.<anonymous> (BrowserScreen.kt:2238)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1754305779$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2242@102858L23:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1754305779, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1754305779.<anonymous> (BrowserScreen.kt:2242)");
            }
            TextKt.Text--4IGK_g("New Private Tab", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1499074608$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2243@102929L60:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1499074608, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1499074608.<anonymous> (BrowserScreen.kt:2243)");
            }
            IconKt.Icon-ww6aTOc(VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__775080558$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2248@103249L25:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-775080558, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-775080558.<anonymous> (BrowserScreen.kt:2248)");
            }
            TextKt.Text--4IGK_g("Shields & Privacy", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_266506351$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2249@103322L53:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(266506351, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$266506351.<anonymous> (BrowserScreen.kt:2249)");
            }
            IconKt.Icon-ww6aTOc(ShieldKt.getShield(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_990500401$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2253@103571L28:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(990500401, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$990500401.<anonymous> (BrowserScreen.kt:2253)");
            }
            TextKt.Text--4IGK_g("VPN & Proxy Settings", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2032087310$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2254@103647L53:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2032087310, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$2032087310.<anonymous> (BrowserScreen.kt:2254)");
            }
            IconKt.Icon-ww6aTOc(VpnKeyKt.getVpnKey(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1538885936$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2258@103894L20:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1538885936, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1538885936.<anonymous> (BrowserScreen.kt:2258)");
            }
            TextKt.Text--4IGK_g("Find in Page", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__497299027$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2259@103962L57:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-497299027, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-497299027.<anonymous> (BrowserScreen.kt:2259)");
            }
            IconKt.Icon-ww6aTOc(FindInPageKt.getFindInPage(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_35504207$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2264@104306L19:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(35504207, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$35504207.<anonymous> (BrowserScreen.kt:2264)");
            }
            TextKt.Text--4IGK_g("Save as App", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1766649388$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2265@104377L53:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1766649388, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1766649388.<anonymous> (BrowserScreen.kt:2265)");
            }
            IconKt.Icon-ww6aTOc(AddBoxKt.getAddBox(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_226695023$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2271@104723L17:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(226695023, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$226695023.<anonymous> (BrowserScreen.kt:2271)");
            }
            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1268281932$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2272@104788L56:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1268281932, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1268281932.<anonymous> (BrowserScreen.kt:2272)");
            }
            IconKt.Icon-ww6aTOc(BookmarksKt.getBookmarks(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__537110355$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2286@105662L15:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-537110355, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-537110355.<anonymous> (BrowserScreen.kt:2286)");
            }
            TextKt.Text--4IGK_g("History", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_504476554$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2287@105725L54:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(504476554, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$504476554.<anonymous> (BrowserScreen.kt:2287)");
            }
            IconKt.Icon-ww6aTOc(HistoryKt.getHistory(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1228470604$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2291@105975L17:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1228470604, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1228470604.<anonymous> (BrowserScreen.kt:2291)");
            }
            TextKt.Text--4IGK_g("Downloads", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2024909783$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2292@106040L55:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2024909783, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-2024909783.<anonymous> (BrowserScreen.kt:2292)");
            }
            IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__259328824$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2298@106462L53:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-259328824, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-259328824.<anonymous> (BrowserScreen.kt:2298)");
            }
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1590982642$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2303@106828L55:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1590982642, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1590982642.<anonymous> (BrowserScreen.kt:2303)");
            }
            IconKt.Icon-ww6aTOc(ComputerKt.getComputer(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__938403695$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2308@107202L58:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-938403695, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-938403695.<anonymous> (BrowserScreen.kt:2308)");
            }
            IconKt.Icon-ww6aTOc(DescriptionKt.getDescription(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1397245843$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2312@107461L26:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1397245843, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1397245843.<anonymous> (BrowserScreen.kt:2312)");
            }
            TextKt.Text--4IGK_g("Picture-in-Picture", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_827177264$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2313@107535L66:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(827177264, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$827177264.<anonymous> (BrowserScreen.kt:2313)");
            }
            IconKt.Icon-ww6aTOc(PictureInPictureAltKt.getPictureInPictureAlt(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_368335116$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2317@107794L26:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(368335116, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$368335116.<anonymous> (BrowserScreen.kt:2317)");
            }
            TextKt.Text--4IGK_g("Appearance & Theme", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2133916075$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2322@108142L21:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2133916075, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$2133916075.<anonymous> (BrowserScreen.kt:2322)");
            }
            TextKt.Text--4IGK_g("Take App Tour", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__395470262$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2327@108480L21:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-395470262, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-395470262.<anonymous> (BrowserScreen.kt:2327)");
            }
            TextKt.Text--4IGK_g("Share webpage", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1828952845$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2328@108549L52:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1828952845, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1828952845.<anonymous> (BrowserScreen.kt:2328)");
            }
            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1357077323$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2466@114284L70:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1357077323, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1357077323.<anonymous> (BrowserScreen.kt:2466)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_242348460$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2469@114524L76:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(242348460, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$242348460.<anonymous> (BrowserScreen.kt:2469)");
            }
            IconKt.Icon-ww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), "Forward", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1242472081$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2517@117176L53:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1242472081, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1242472081.<anonymous> (BrowserScreen.kt:2517)");
            }
            IconKt.Icon-ww6aTOc(HomeKt.getHome(Icons.INSTANCE.getDefault()), "Home", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__118242803$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C2551@118163L38:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-118242803, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-118242803.<anonymous> (BrowserScreen.kt:2551)");
            }
            TextKt.Text--4IGK_g("Clear All", (Modifier) null, ThemeKt.getBraveOrange(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1531757740$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2594@120140L62:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1531757740, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1531757740.<anonymous> (BrowserScreen.kt:2594)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete item", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_804388009$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C2655@122216L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(804388009, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$804388009.<anonymous> (BrowserScreen.kt:2655)");
            }
            TextKt.Text--4IGK_g("Allow", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__742230214$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C2658@122357L12:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-742230214, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-742230214.<anonymous> (BrowserScreen.kt:2658)");
            }
            TextKt.Text--4IGK_g("Deny", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1926294546$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C2668@122718L10:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1926294546, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1926294546.<anonymous> (BrowserScreen.kt:2668)");
            }
            TextKt.Text--4IGK_g("OK", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1674025743$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C2678@123098L10:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1674025743, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1674025743.<anonymous> (BrowserScreen.kt:2678)");
            }
            TextKt.Text--4IGK_g("OK", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1915453630$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C2681@123235L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1915453630, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1915453630.<anonymous> (BrowserScreen.kt:2681)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__979378736$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C2705@124223L10:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-979378736, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-979378736.<anonymous> (BrowserScreen.kt:2705)");
            }
            TextKt.Text--4IGK_g("OK", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1220806623$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C2708@124359L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1220806623, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1220806623.<anonymous> (BrowserScreen.kt:2708)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1201319742$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C2731@125372L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1201319742, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1201319742.<anonymous> (BrowserScreen.kt:2731)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1158978026$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2798@128271L94:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1158978026, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1158978026.<anonymous> (BrowserScreen.kt:2798)");
            }
            IconKt.Icon-ww6aTOc(EditKt.getEdit(Icons.INSTANCE.getDefault()), "Rename clone", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2072955589$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2802@128554L94:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2072955589, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-2072955589.<anonymous> (BrowserScreen.kt:2802)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Close clone", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_14380595$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C2809@128822L101:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(14380595, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$14380595.<anonymous> (BrowserScreen.kt:2809)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Launch another clone", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_841791097$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C2860@130606L19:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(841791097, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$841791097.<anonymous> (BrowserScreen.kt:2860)");
            }
            TextKt.Text--4IGK_g("Open Folder", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1114266141$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C2901@133405L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1114266141, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1114266141.<anonymous> (BrowserScreen.kt:2901)");
            }
            TextKt.Text--4IGK_g("Pause", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_308790598$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C2902@133508L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(308790598, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$308790598.<anonymous> (BrowserScreen.kt:2902)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1641523990$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C2904@133675L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1641523990, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1641523990.<anonymous> (BrowserScreen.kt:2904)");
            }
            TextKt.Text--4IGK_g("Resume", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1770742956$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C2905@133779L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1770742956, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1770742956.<anonymous> (BrowserScreen.kt:2905)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__404945641$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C2907@133980L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-404945641, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-404945641.<anonymous> (BrowserScreen.kt:2907)");
            }
            TextKt.Text--4IGK_g("Retry", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_535545133$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C2909@134105L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(535545133, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$535545133.<anonymous> (BrowserScreen.kt:2909)");
            }
            TextKt.Text--4IGK_g("Delete", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1865885649$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C2934@135368L88,2935@135485L39,2936@135553L17:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1865885649, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1865885649.<anonymous> (BrowserScreen.kt:2934)");
            }
            IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            TextKt.Text--4IGK_g("Video MP4", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1649598003$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C2939@135759L89,2940@135877L39,2941@135945L17:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1649598003, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1649598003.<anonymous> (BrowserScreen.kt:2939)");
            }
            IconKt.Icon-ww6aTOc(MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            TextKt.Text--4IGK_g("Audio MP3", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__254316323$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C3025@140672L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-254316323, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-254316323.<anonymous> (BrowserScreen.kt:3025)");
            }
            TextKt.Text--4IGK_g("Pause", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1527502228$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C3026@140779L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1527502228, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1527502228.<anonymous> (BrowserScreen.kt:3026)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1960101316$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C3029@140977L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1960101316, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1960101316.<anonymous> (BrowserScreen.kt:3029)");
            }
            TextKt.Text--4IGK_g("Resume", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1532146630$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C3030@141085L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1532146630, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1532146630.<anonymous> (BrowserScreen.kt:3030)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1596499805$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C3033@141313L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1596499805, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1596499805.<anonymous> (BrowserScreen.kt:3033)");
            }
            TextKt.Text--4IGK_g("Retry", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1787601845$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C3041@141787L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1787601845, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1787601845.<anonymous> (BrowserScreen.kt:3041)");
            }
            TextKt.Text--4IGK_g("Remove", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1408305747$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C3072@143191L11:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1408305747, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1408305747.<anonymous> (BrowserScreen.kt:3072)");
            }
            TextKt.Text--4IGK_g("MP4", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1192018101$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C3077@143462L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1192018101, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1192018101.<anonymous> (BrowserScreen.kt:3077)");
            }
            TextKt.Text--4IGK_g("Audio", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1793199212$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C3082@143726L11:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1793199212, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1793199212.<anonymous> (BrowserScreen.kt:3082)");
            }
            TextKt.Text--4IGK_g("VLC", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1323462136$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3097@144198L51:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1323462136, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1323462136.<anonymous> (BrowserScreen.kt:3097)");
            }
            TextKt.Text--4IGK_g("Direct file/media URL (.mp4, .mp3, .pdf...)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_406786766$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C3109@144613L12:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(406786766, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$406786766.<anonymous> (BrowserScreen.kt:3109)");
            }
            TextKt.Text--4IGK_g("Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__808835284$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C3153@146630L11:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-808835284, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-808835284.<anonymous> (BrowserScreen.kt:3153)");
            }
            TextKt.Text--4IGK_g("VLC", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__917460637$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C3157@146834L12:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-917460637, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-917460637.<anonymous> (BrowserScreen.kt:3157)");
            }
            TextKt.Text--4IGK_g("Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1750639839$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3199@148782L67:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1750639839, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1750639839.<anonymous> (BrowserScreen.kt:3199)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Remove from list", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_482484862$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C3252@150554L26:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(482484862, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$482484862.<anonymous> (BrowserScreen.kt:3252)");
            }
            TextKt.Text--4IGK_g("Cancel Sleep Timer", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0174  */
    public static final Unit lambda__237527969$lambda$0(Composer $composer, int $changed) {
        Function0 function0;
        int i;
        ComposerKt.sourceInformation($composer, "C3328@153006L331:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-237527969, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-237527969.<anonymous> (BrowserScreen.kt:3328)");
            }
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            if (composer.getInserting()) {
                i = 48;
            } else {
                i = 48;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -503644968, "C3330@153118L49,3329@153073L242:BrowserScreen.kt#pw7u79");
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_rabbit_mascot, $composer, 0), "Apps Hub", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer, 432, 120);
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
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i5 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i6 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -503644968, "C3330@153118L49,3329@153073L242:BrowserScreen.kt#pw7u79");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_rabbit_mascot, $composer, 0), "Apps Hub", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer, 432, 120);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1816202972$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3357@154187L37:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1816202972, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1816202972.<anonymous> (BrowserScreen.kt:3357)");
            }
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), 0L, $composer, 48, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1144690139$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3492@161880L28:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1144690139, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1144690139.<anonymous> (BrowserScreen.kt:3492)");
            }
            TextKt.Text--4IGK_g("+ Clone Current Page", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1618818917$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3505@162421L12:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1618818917, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1618818917.<anonymous> (BrowserScreen.kt:3505)");
            }
            TextKt.Text--4IGK_g("Name", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1169331442$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3512@162745L24:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1169331442, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1169331442.<anonymous> (BrowserScreen.kt:3512)");
            }
            TextKt.Text--4IGK_g("URL (e.g. x.com)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_317360719$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C3524@163288L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(317360719, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$317360719.<anonymous> (BrowserScreen.kt:3524)");
            }
            TextKt.Text--4IGK_g("Clone", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1887486253$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3551@164882L63:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1887486253, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1887486253.<anonymous> (BrowserScreen.kt:3551)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete clone", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1792132046$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3573@165822L44:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1792132046, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1792132046.<anonymous> (BrowserScreen.kt:3573)");
            }
            TextKt.Text--4IGK_g("New Profile Name (e.g. Work, Gaming)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_926286904$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C3584@166313L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(926286904, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$926286904.<anonymous> (BrowserScreen.kt:3584)");
            }
            TextKt.Text--4IGK_g("+ Add", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x038d  */
    public static final Unit lambda_931639986$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C3626@168241L1468:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(931639986, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$931639986.<anonymous> (BrowserScreen.kt:3626)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Composer composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((390 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1203147190, "C3633@168645L11,3630@168456L303,3636@168788L40,3637@168857L726,3649@169612L71:BrowserScreen.kt#pw7u79");
            IconKt.Icon-ww6aTOc(MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
                composer = $composer;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                Composer composer4 = composer;
                ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -1377177828, "C3640@169064L10,3638@168930L260,3645@169411L10,3646@169491L11,3643@169223L330:BrowserScreen.kt#pw7u79");
                TextKt.Text--4IGK_g("Phone MP3 Music & Timer", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getTitleMedium(), composer4, 196614, 0, 65502);
                TextKt.Text--4IGK_g("Scan & play offline MP3/audio tracks with lock-screen controls and tick timer", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), composer4, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Launch MP3 Player", (Modifier) null, 0L, $composer, 48, 12);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i7 = (i4 >> 6) & 14;
            Composer composer5 = composer;
            ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, -1377177828, "C3640@169064L10,3638@168930L260,3645@169411L10,3646@169491L11,3643@169223L330:BrowserScreen.kt#pw7u79");
            TextKt.Text--4IGK_g("Phone MP3 Music & Timer", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), composer5, 196614, 0, 65502);
            TextKt.Text--4IGK_g("Scan & play offline MP3/audio tracks with lock-screen controls and tick timer", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), composer5, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Launch MP3 Player", (Modifier) null, 0L, $composer, 48, 12);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x0385  */
    public static final Unit lambda_1535664987$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C3661@170141L1446:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1535664987, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1535664987.<anonymous> (BrowserScreen.kt:3661)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Composer composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((390 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 959563095, "C3665@170356L286,3671@170671L40,3672@170740L721,3684@171490L71:BrowserScreen.kt#pw7u79");
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), ThemeKt.getBraveShieldGreen(), $composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
                composer = $composer;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                Composer composer4 = composer;
                ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 1234010808, "C3675@170949L10,3673@170813L262,3680@171289L10,3681@171369L11,3678@171108L323:BrowserScreen.kt#pw7u79");
                TextKt.Text--4IGK_g("In-Built VLC Media Player", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getTitleMedium(), composer4, 196614, 0, 65502);
                TextKt.Text--4IGK_g("Stream MKV, MP4, M3U8, or play local videos with speed & loop controls", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), composer4, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Launch VLC Player", (Modifier) null, 0L, $composer, 48, 12);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i7 = (i4 >> 6) & 14;
            Composer composer5 = composer;
            ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, 1234010808, "C3675@170949L10,3673@170813L262,3680@171289L10,3681@171369L11,3678@171108L323:BrowserScreen.kt#pw7u79");
            TextKt.Text--4IGK_g("In-Built VLC Media Player", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), composer5, 196614, 0, 65502);
            TextKt.Text--4IGK_g("Stream MKV, MP4, M3U8, or play local videos with speed & loop controls", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), composer5, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Launch VLC Player", (Modifier) null, 0L, $composer, 48, 12);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x038d  */
    public static final Unit lambda__610276951$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C3736@174032L1392:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-610276951, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-610276951.<anonymous> (BrowserScreen.kt:3736)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Composer composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((390 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1903307861, "C3743@174408L11,3740@174231L283,3746@174539L40,3747@174604L702,3759@175331L71:BrowserScreen.kt#pw7u79");
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
                composer = $composer;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                Composer composer4 = composer;
                ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -2133653419, "C3750@174811L10,3748@174673L256,3755@175146L10,3756@175222L11,3753@174958L322:BrowserScreen.kt#pw7u79");
                TextKt.Text--4IGK_g("Playlist CSV & 1/3/5-Like Auto-Sort", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getTitleMedium(), composer4, 196614, 0, 65502);
                TextKt.Text--4IGK_g("Import/export CSV playlists, auto-sort videos by 1/3/5 likes, and launch social links", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), composer4, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Open Playlist Hub", (Modifier) null, 0L, $composer, 48, 12);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i7 = (i4 >> 6) & 14;
            Composer composer5 = composer;
            ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, -2133653419, "C3750@174811L10,3748@174673L256,3755@175146L10,3756@175222L11,3753@174958L322:BrowserScreen.kt#pw7u79");
            TextKt.Text--4IGK_g("Playlist CSV & 1/3/5-Like Auto-Sort", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), composer5, 196614, 0, 65502);
            TextKt.Text--4IGK_g("Import/export CSV playlists, auto-sort videos by 1/3/5 likes, and launch social links", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), composer5, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Open Playlist Hub", (Modifier) null, 0L, $composer, 48, 12);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174817369$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C3772@175854L53,3773@175936L39,3774@176004L35:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1174817369, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1174817369.<anonymous> (BrowserScreen.kt:3772)");
            }
            IconKt.Icon-ww6aTOc(PublicKt.getPublic(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            TextKt.Text--4IGK_g("Return to Full Browser Mode", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x0362  */
    public static final Unit lambda__1446813731$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C3813@177891L1265:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1446813731, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1446813731.<anonymous> (BrowserScreen.kt:3813)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Composer composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((390 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -75478102, "C3820@178295L11,3817@178106L238,3822@178373L40,3823@178442L688:BrowserScreen.kt#pw7u79");
            IconKt.Icon-ww6aTOc(ExtensionKt.getExtension(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer, 48, 4);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
                composer = $composer;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                Composer composer4 = composer;
                ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 198974199, "C3826@178645L10,3824@178515L256,3831@178958L10,3832@179038L11,3829@178804L296:BrowserScreen.kt#pw7u79");
                TextKt.Text--4IGK_g("Quick Notes & Links", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getTitleMedium(), composer4, 196614, 0, 65502);
                TextKt.Text--4IGK_g("Built-in notes and link saver inside Rabbit", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), composer4, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i7 = (i4 >> 6) & 14;
            Composer composer5 = composer;
            ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, 198974199, "C3826@178645L10,3824@178515L256,3831@178958L10,3832@179038L11,3829@178804L296:BrowserScreen.kt#pw7u79");
            TextKt.Text--4IGK_g("Quick Notes & Links", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), composer5, 196614, 0, 65502);
            TextKt.Text--4IGK_g("Built-in notes and link saver inside Rabbit", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), composer5, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__635442380$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C3842@179372L74,3843@179471L39,3844@179535L39:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-635442380, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-635442380.<anonymous> (BrowserScreen.kt:3842)");
            }
            IconKt.Icon-ww6aTOc(AddToHomeScreenKt.getAddToHomeScreen(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            TextKt.Text--4IGK_g("Add Current Page to Home Screen", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__805058926$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C3860@180261L21:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-805058926, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-805058926.<anonymous> (BrowserScreen.kt:3860)");
            }
            TextKt.Text--4IGK_g("+ Add Current", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__858546081$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3896@182295L11,3893@182077L284:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-858546081, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-858546081.<anonymous> (BrowserScreen.kt:3893)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Remove app", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2035793306$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C3968@185199L11,3965@185000L257:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2035793306, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-2035793306.<anonymous> (BrowserScreen.kt:3965)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete bookmark", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1983121058$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4167@194261L85:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1983121058, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1983121058.<anonymous> (BrowserScreen.kt:4167)");
            }
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1825449493$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C4307@199561L1604:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1825449493, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1825449493.<anonymous> (BrowserScreen.kt:4307)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1989208419, "C4310@199799L10,4312@199922L11,4308@199676L287,4316@200176L10,4314@199984L234,4320@200460L10,4318@200239L263,4324@200854L10,4322@200523L373,4328@201105L10,4326@200917L230:BrowserScreen.kt#pw7u79");
            TextKt.Text--4IGK_g("Guide: Customize Any Social Platform", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 196614, 0, 65498);
            TextKt.Text--4IGK_g("1. CSV Format: Paste or upload a .csv with columns like Title,URL (or just 1 link or song name per line).", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65534);
            TextKt.Text--4IGK_g("2. Auto-Detect: Links containing youtube.com, youtu.be, open.spotify.com, soundcloud.com, instagram.com, tiktok.com are auto-detected.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65534);
            TextKt.Text--4IGK_g("3. Add Custom Platform: Tap '+ Custom Platform' and enter:\n   • Name: e.g. JioSaavn or TikTok\n   • Domains: e.g. jiosaavn.com,saavn.com\n   • Search/Play URL Template: use %s where the song/query goes (e.g. https://www.jiosaavn.com/search/%s)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65534);
            TextKt.Text--4IGK_g("4. Auto-Add & Play: When enabled, opening tracks plays them right in the browser and queues the rest.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65534);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1374041641$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C4344@201518L24:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1374041641, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1374041641.<anonymous> (BrowserScreen.kt:4344)");
            }
            TextKt.Text--4IGK_g("Upload .CSV File", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1176518170$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C4351@201780L89,4352@201890L39,4353@201950L17:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1176518170, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1176518170.<anonymous> (BrowserScreen.kt:4351)");
            }
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            TextKt.Text--4IGK_g("Play Next", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1852150840$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4363@202192L54:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1852150840, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1852150840.<anonymous> (BrowserScreen.kt:4363)");
            }
            TextKt.Text--4IGK_g("Paste CSV rows or YouTube/Spotify/Social links", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1531265972$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C4380@202789L20:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1531265972, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1531265972.<anonymous> (BrowserScreen.kt:4380)");
            }
            TextKt.Text--4IGK_g("Add to Queue", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1476518634$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C4389@203057L23:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1476518634, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1476518634.<anonymous> (BrowserScreen.kt:4389)");
            }
            TextKt.Text--4IGK_g("Add & Auto-Play", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__904178656$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4409@204010L50:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-904178656, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-904178656.<anonymous> (BrowserScreen.kt:4409)");
            }
            TextKt.Text--4IGK_g("Paste a YouTube playlist or media page URL", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__985767108$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C4425@204948L20:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-985767108, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-985767108.<anonymous> (BrowserScreen.kt:4425)");
            }
            TextKt.Text--4IGK_g("Download MP4", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_305902936$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C4431@205231L46:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(305902936, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$305902936.<anonymous> (BrowserScreen.kt:4431)");
            }
            TextKt.Text--4IGK_g("Download Whole Playlist as MP3 (audio)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_505033226$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4495@207893L45:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(505033226, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$505033226.<anonymous> (BrowserScreen.kt:4495)");
            }
            TextKt.Text--4IGK_g("Platform Name (e.g. TikTok, JioSaavn)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1727251905$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4503@208247L58:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1727251905, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1727251905.<anonymous> (BrowserScreen.kt:4503)");
            }
            TextKt.Text--4IGK_g("Domain Matchers (comma-separated, e.g. tiktok.com)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__172664574$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4511@208616L82:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-172664574, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-172664574.<anonymous> (BrowserScreen.kt:4511)");
            }
            TextKt.Text--4IGK_g("Search/Play URL Template (use %s, e.g. https://www.tiktok.com/search?q=%s)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2046261536$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C4526@209246L28:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2046261536, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-2046261536.<anonymous> (BrowserScreen.kt:4526)");
            }
            TextKt.Text--4IGK_g("Save Custom Platform", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1267018057$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4538@209943L73:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1267018057, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1267018057.<anonymous> (BrowserScreen.kt:4538)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Remove custom platform", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2006261482$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4581@212093L67:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2006261482, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-2006261482.<anonymous> (BrowserScreen.kt:4581)");
            }
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Play playlist", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2058704755$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4584@212284L63:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2058704755, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-2058704755.<anonymous> (BrowserScreen.kt:4584)");
            }
            IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), "Export CSV", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_398780238$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4587@212471L66:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(398780238, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$398780238.<anonymous> (BrowserScreen.kt:4587)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete playlist", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_202554643$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C4605@213170L13:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(202554643, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$202554643.<anonymous> (BrowserScreen.kt:4605)");
            }
            TextKt.Text--4IGK_g("Clear", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_599902888$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4652@215414L58:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(599902888, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$599902888.<anonymous> (BrowserScreen.kt:4652)");
            }
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Play", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__690652911$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4655@215591L57:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-690652911, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-690652911.<anonymous> (BrowserScreen.kt:4655)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_268988211$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4749@219095L71:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(268988211, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$268988211.<anonymous> (BrowserScreen.kt:4749)");
            }
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Open Playlist Hub", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__242023948$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4752@219277L92:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242023948, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-242023948.<anonymous> (BrowserScreen.kt:4752)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Hide dock", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1675764871$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4760@219527L31:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1675764871, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1675764871.<anonymous> (BrowserScreen.kt:4760)");
            }
            TextKt.Text--4IGK_g("Add Quick-Sort Playlist", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2004049576$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4766@219830L43:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2004049576, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-2004049576.<anonymous> (BrowserScreen.kt:4766)");
            }
            TextKt.Text--4IGK_g("Playlist Name (e.g. Workout, Chill)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__285902833$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4773@220203L57:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-285902833, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-285902833.<anonymous> (BrowserScreen.kt:4773)");
            }
            TextKt.Text--4IGK_g("Auto-Add on Like Count (e.g. 2, 7, 10 - optional)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_402817907$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C4788@220839L11:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(402817907, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$402817907.<anonymous> (BrowserScreen.kt:4788)");
            }
            TextKt.Text--4IGK_g("Add", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1885635390$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C4791@220964L14:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1885635390, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1885635390.<anonymous> (BrowserScreen.kt:4791)");
            }
            TextKt.Text--4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1849776296$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4824@222039L154:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1849776296, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1849776296.<anonymous> (BrowserScreen.kt:4824)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1551543776$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4850@223324L104:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1551543776, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1551543776.<anonymous> (BrowserScreen.kt:4850)");
            }
            IconKt.Icon-ww6aTOc(PublicKt.getPublic(Icons.INSTANCE.getDefault()), "Show Browser URL Bar", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(19)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1894427585$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4853@223547L86:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1894427585, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1894427585.<anonymous> (BrowserScreen.kt:4853)");
            }
            IconKt.Icon-ww6aTOc(HomeKt.getHome(Icons.INSTANCE.getDefault()), "Home", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1438838282$lambda$0(RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C4917@225915L14:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1438838282, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1438838282.<anonymous> (BrowserScreen.kt:4917)");
            }
            TextKt.Text--4IGK_g("Rescan", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1348561655$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C5104@233954L85:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1348561655, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1348561655.<anonymous> (BrowserScreen.kt:5104)");
            }
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1852137255$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C5113@234345L11:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1852137255, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1852137255.<anonymous> (BrowserScreen.kt:5113)");
            }
            TextKt.Text--4IGK_g("Off", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1324986058$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C5126@234828L32:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1324986058, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1324986058.<anonymous> (BrowserScreen.kt:5126)");
            }
            TextKt.Text--4IGK_g("Custom minutes (e.g. 20)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1227315616$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C5140@235400L11:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1227315616, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1227315616.<anonymous> (BrowserScreen.kt:5140)");
            }
            TextKt.Text--4IGK_g("Set", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1774879929$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C5244@239957L81:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1774879929, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$1774879929.<anonymous> (BrowserScreen.kt:5244)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back to Browser", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1924836802$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C5307@242577L12:BrowserScreen.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1924836802, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-1924836802.<anonymous> (BrowserScreen.kt:5307)");
            }
            TextKt.Text--4IGK_g("Stop", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_957396573$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C5315@242919L12:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(957396573, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$957396573.<anonymous> (BrowserScreen.kt:5315)");
            }
            TextKt.Text--4IGK_g("Loop", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_580746943$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C5327@243343L69:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(580746943, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$580746943.<anonymous> (BrowserScreen.kt:5327)");
            }
            TextKt.Text--4IGK_g("Play any Stream / Video / Audio URL (.mp4, .mkv, .m3u8, .mp3)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__803667799$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C5337@243789L12:BrowserScreen.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-803667799, $changed, -1, "com.universalbrowser.app.ui.ComposableSingletons$BrowserScreenKt.lambda$-803667799.<anonymous> (BrowserScreen.kt:5337)");
            }
            TextKt.Text--4IGK_g("Play", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
