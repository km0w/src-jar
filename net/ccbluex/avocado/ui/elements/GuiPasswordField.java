/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.elements;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/avocado/ui/elements/GuiPasswordField;", "Lnet/minecraft/client/gui/GuiTextField;", "componentId", "", "fontrendererObj", "Lnet/minecraft/client/gui/FontRenderer;", "x", "y", "width", "height", "<init>", "(ILnet/minecraft/client/gui/FontRenderer;IIII)V", "drawTextBox", "", "Avocado"})
public final class GuiPasswordField
extends GuiTextField {
    public GuiPasswordField(int componentId, @NotNull FontRenderer fontrendererObj, int x, int y, int width, int height) {
        Intrinsics.checkNotNullParameter(fontrendererObj, "fontrendererObj");
        super(componentId, fontrendererObj, x, y, width, height);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawTextBox() {
        StringBuilder stringBuilder;
        String realText = this.getText();
        int n = realText.length();
        StringBuilder stringBuilder2 = stringBuilder = new StringBuilder(n);
        GuiPasswordField guiPasswordField = this;
        boolean bl = false;
        int n2 = realText.length();
        int n3 = 0;
        while (n3 < n2) {
            void $this$drawTextBox_u24lambda_u241;
            int it = n3++;
            boolean bl2 = false;
            $this$drawTextBox_u24lambda_u241.append('*');
        }
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        guiPasswordField.setText(string);
        super.drawTextBox();
        this.setText(realText);
    }
}

