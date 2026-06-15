/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.font;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a4\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\f"}, d2={"drawCenteredString", "", "Lnet/minecraft/client/gui/FontRenderer;", "text", "", "x", "", "y", "color", "", "shadow", "", "Avocado"})
public final class GameFontRendererKt {
    public static final void drawCenteredString(@NotNull FontRenderer $this$drawCenteredString, @Nullable String text, float x, float y, int color, boolean shadow) {
        Intrinsics.checkNotNullParameter($this$drawCenteredString, "<this>");
        float drawX = x - (float)$this$drawCenteredString.getStringWidth(text) / 2.0f;
        int n = shadow ? $this$drawCenteredString.drawStringWithShadow(text, drawX, y, color) : $this$drawCenteredString.drawString(text, (int)drawX, (int)y, color);
    }

    public static final void drawCenteredString(@NotNull FontRenderer $this$drawCenteredString, @Nullable String text, float x, float y, int color) {
        Intrinsics.checkNotNullParameter($this$drawCenteredString, "<this>");
        float drawX = x - (float)$this$drawCenteredString.getStringWidth(text) / 2.0f;
        $this$drawCenteredString.drawString(text, (int)drawX, (int)y, color);
    }
}

