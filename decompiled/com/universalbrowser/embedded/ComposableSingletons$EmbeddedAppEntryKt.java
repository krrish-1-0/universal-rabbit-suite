package com.universalbrowser.embedded;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.OpenInBrowserKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: EmbeddedAppEntry.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$EmbeddedAppEntryKt {
    public static final ComposableSingletons$EmbeddedAppEntryKt INSTANCE = new ComposableSingletons$EmbeddedAppEntryKt();

    /* JADX INFO: renamed from: lambda$-255721449, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f106lambda$255721449 = ComposableLambdaKt.composableLambdaInstance(-255721449, false, new Function2() { // from class: com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$EmbeddedAppEntryKt.lambda__255721449$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1531502120, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f105lambda$1531502120 = ComposableLambdaKt.composableLambdaInstance(-1531502120, false, new Function2() { // from class: com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$EmbeddedAppEntryKt.lambda__1531502120$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$98124530 = ComposableLambdaKt.composableLambdaInstance(98124530, false, new Function2() { // from class: com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$EmbeddedAppEntryKt.lambda_98124530$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$557846095 = ComposableLambdaKt.composableLambdaInstance(557846095, false, new Function2() { // from class: com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt$$ExternalSyntheticLambda3
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$EmbeddedAppEntryKt.lambda_557846095$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$77512155 = ComposableLambdaKt.composableLambdaInstance(77512155, false, new Function2() { // from class: com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt$$ExternalSyntheticLambda4
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$EmbeddedAppEntryKt.lambda_77512155$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$279050944 = ComposableLambdaKt.composableLambdaInstance(279050944, false, new Function2() { // from class: com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt$$ExternalSyntheticLambda5
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$EmbeddedAppEntryKt.lambda_279050944$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1531502120$embedded_app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m513getLambda$1531502120$embedded_app_debug() {
        return f105lambda$1531502120;
    }

    /* JADX INFO: renamed from: getLambda$-255721449$embedded_app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m514getLambda$255721449$embedded_app_debug() {
        return f106lambda$255721449;
    }

    public final Function2<Composer, Integer, Unit> getLambda$279050944$embedded_app_debug() {
        return lambda$279050944;
    }

    public final Function2<Composer, Integer, Unit> getLambda$557846095$embedded_app_debug() {
        return lambda$557846095;
    }

    public final Function2<Composer, Integer, Unit> getLambda$77512155$embedded_app_debug() {
        return lambda$77512155;
    }

    public final Function2<Composer, Integer, Unit> getLambda$98124530$embedded_app_debug() {
        return lambda$98124530;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__255721449$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C55@2199L35:EmbeddedAppEntry.kt#inc2we");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-255721449, $changed, -1, "com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt.lambda$-255721449.<anonymous> (EmbeddedAppEntry.kt:55)");
            }
            TextKt.Text--4IGK_g("Embedded App Module (App B)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1531502120$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C58@2357L81:EmbeddedAppEntry.kt#inc2we");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1531502120, $changed, -1, "com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt.lambda$-1531502120.<anonymous> (EmbeddedAppEntry.kt:58)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back to Browser", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_98124530$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C84@3437L23:EmbeddedAppEntry.kt#inc2we");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(98124530, $changed, -1, "com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt.lambda$98124530.<anonymous> (EmbeddedAppEntry.kt:84)");
            }
            TextKt.Text--4IGK_g("Add note or URL", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_557846095$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C97@3920L57:EmbeddedAppEntry.kt#inc2we");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(557846095, $changed, -1, "com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt.lambda$557846095.<anonymous> (EmbeddedAppEntry.kt:97)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Save note", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_77512155$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C124@5326L73:EmbeddedAppEntry.kt#inc2we");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(77512155, $changed, -1, "com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt.lambda$77512155.<anonymous> (EmbeddedAppEntry.kt:124)");
            }
            IconKt.Icon-ww6aTOc(OpenInBrowserKt.getOpenInBrowser(Icons.INSTANCE.getDefault()), "Open in Browser", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_279050944$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C128@5586L62:EmbeddedAppEntry.kt#inc2we");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(279050944, $changed, -1, "com.universalbrowser.embedded.ComposableSingletons$EmbeddedAppEntryKt.lambda$279050944.<anonymous> (EmbeddedAppEntry.kt:128)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete note", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
