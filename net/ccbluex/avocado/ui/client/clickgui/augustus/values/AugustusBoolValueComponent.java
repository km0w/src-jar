/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.augustus.values;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AbstractAugustusValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusUtilsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016JH\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J@\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\tH\u0016\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AugustusBoolValueComponent;", "Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AbstractAugustusValueComponent;", "Lnet/ccbluex/avocado/config/BoolValue;", "value", "<init>", "(Lnet/ccbluex/avocado/config/BoolValue;)V", "drawValue", "", "mouseX", "", "mouseY", "x", "y", "x2", "y2", "mouseClickMove", "clickedMouseButton", "timeSinceLastClick", "", "mouseClicked", "mouseButton", "Avocado"})
public final class AugustusBoolValueComponent
extends AbstractAugustusValueComponent<BoolValue> {
    public AugustusBoolValueComponent(@NotNull BoolValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super((Value)value);
    }

    @Override
    public float drawValue(int mouseX, int mouseY, float x, float y, float x2, float y2) {
        String stringState = (Boolean)((BoolValue)this.getValue()).get() != false ? "true" : "false";
        float stringStateX = x + (float)this.getValueNameStringWidth();
        Color stringColor = (Boolean)((BoolValue)this.getValue()).get() != false ? new Color(0, 255, 0, 200) : new Color(255, 0, 0, 200);
        this.getFont().drawString(stringState, stringStateX, y, stringColor.getRGB());
        return (float)this.getFont().getFontHeight() + 5.0f;
    }

    @Override
    public float mouseClickMove(int mouseX, int mouseY, float x, float y, float x2, float y2, int clickedMouseButton, long timeSinceLastClick) {
        return (float)this.getFont().getFontHeight() + 5.0f;
    }

    @Override
    public float mouseClicked(int mouseX, int mouseY, float x, float y, float x2, float y2, int mouseButton) {
        float stringStateEndY;
        float stringStateStartX = x + (float)this.getValueNameStringWidth() - (float)2;
        float stringStateStartY = y - (float)3;
        String stateStr = (Boolean)((BoolValue)this.getValue()).get() != false ? "true" : "false";
        float stringStateEndX = stringStateStartX + (float)this.getFont().getStringWidth(stateStr) + (float)2;
        if (AugustusUtilsKt.isHover(mouseX, mouseY, stringStateStartX, stringStateStartY, stringStateEndX, stringStateEndY = y + (float)this.getFont().getFontHeight() + (float)3) && mouseButton == 0) {
            Value.set$default(this.getValue(), (Boolean)((BoolValue)this.getValue()).get() == false, false, 2, null);
            return 0.0f;
        }
        return (float)this.getFont().getFontHeight() + 5.0f;
    }
}

