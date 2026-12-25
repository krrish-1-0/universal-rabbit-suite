package com.universalbrowser.app.ui.theme;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/universalbrowser/app/ui/theme/RabbitShapes;", "", "<init>", "()V", "pill", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getPill", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "field", "getField", "card", "getCard", "tile", "getTile", "row", "getRow", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitShapes {
    public static final int $stable = 0;
    public static final RabbitShapes INSTANCE = new RabbitShapes();
    private static final RoundedCornerShape pill = RoundedCornerShapeKt.RoundedCornerShape(50);
    private static final RoundedCornerShape field = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(26));
    private static final RoundedCornerShape card = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20));
    private static final RoundedCornerShape tile = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16));
    private static final RoundedCornerShape row = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14));

    private RabbitShapes() {
    }

    public final RoundedCornerShape getPill() {
        return pill;
    }

    public final RoundedCornerShape getField() {
        return field;
    }

    public final RoundedCornerShape getCard() {
        return card;
    }

    public final RoundedCornerShape getTile() {
        return tile;
    }

    public final RoundedCornerShape getRow() {
        return row;
    }
}
