package com.universalbrowser.app.ui.tour;

import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureTourOverlay.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0083\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/universalbrowser/app/ui/tour/TourStep;", "", "title", "", "subtitle", "description", "tip", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDescription", "getTip", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class TourStep {
    private final String description;
    private final ImageVector icon;
    private final String subtitle;
    private final String tip;
    private final String title;

    public static /* synthetic */ TourStep copy$default(TourStep tourStep, String str, String str2, String str3, String str4, ImageVector imageVector, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tourStep.title;
        }
        if ((i & 2) != 0) {
            str2 = tourStep.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = tourStep.description;
        }
        if ((i & 8) != 0) {
            str4 = tourStep.tip;
        }
        if ((i & 16) != 0) {
            imageVector = tourStep.icon;
        }
        ImageVector imageVector2 = imageVector;
        String str5 = str3;
        return tourStep.copy(str, str2, str5, str4, imageVector2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTip() {
        return this.tip;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    public final TourStep copy(String title, String subtitle, String description, String tip, ImageVector icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(tip, "tip");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new TourStep(title, subtitle, description, tip, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TourStep)) {
            return false;
        }
        TourStep tourStep = (TourStep) other;
        return Intrinsics.areEqual(this.title, tourStep.title) && Intrinsics.areEqual(this.subtitle, tourStep.subtitle) && Intrinsics.areEqual(this.description, tourStep.description) && Intrinsics.areEqual(this.tip, tourStep.tip) && Intrinsics.areEqual(this.icon, tourStep.icon);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.description.hashCode()) * 31) + this.tip.hashCode()) * 31) + this.icon.hashCode();
    }

    public String toString() {
        return "TourStep(title=" + this.title + ", subtitle=" + this.subtitle + ", description=" + this.description + ", tip=" + this.tip + ", icon=" + this.icon + ")";
    }

    public TourStep(String title, String subtitle, String description, String tip, ImageVector icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(tip, "tip");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.title = title;
        this.subtitle = subtitle;
        this.description = description;
        this.tip = tip;
        this.icon = icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTip() {
        return this.tip;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }
}
