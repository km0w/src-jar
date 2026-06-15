/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.augustus.values;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AbstractAugustusValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusUtilsKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J8\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016JH\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J@\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J0\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AugustusFloatValueComponent;", "Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AbstractAugustusValueComponent;", "Lnet/ccbluex/avocado/config/FloatValue;", "value", "<init>", "(Lnet/ccbluex/avocado/config/FloatValue;)V", "sliderWidth", "", "dragging", "", "drawValue", "", "mouseX", "mouseY", "x", "y", "x2", "y2", "mouseClickMove", "clickedMouseButton", "timeSinceLastClick", "", "mouseClicked", "mouseButton", "mouseReleased", "", "state", "drawBorderRect", "color", "Ljava/awt/Color;", "Avocado"})
public final class AugustusFloatValueComponent
extends AbstractAugustusValueComponent<FloatValue> {
    private final int sliderWidth;
    private boolean dragging;

    public AugustusFloatValueComponent(@NotNull FloatValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super((Value)value);
        this.sliderWidth = 120;
    }

    @Override
    public float drawValue(int mouseX, int mouseY, float x, float y, float x2, float y2) {
        if (this.dragging && !Mouse.isButtonDown(0)) {
            this.dragging = false;
        }
        float minRange = ((FloatValue)this.getValue()).getMinimum();
        float slideStartX = x + (float)this.getValueNameStringWidth();
        float currentVal = ((Number)((FloatValue)this.getValue()).get()).floatValue();
        float valueWidth = (currentVal - minRange) * (float)this.sliderWidth / (((FloatValue)this.getValue()).getMaximum() - minRange);
        float valueRounded = (float)MathKt.roundToInt(currentVal * (float)100) / 100.0f;
        int valueStringWidth = this.getFont().getStringWidth(String.valueOf(valueRounded));
        this.drawBorderRect(slideStartX - 1.0f, y - (float)3, slideStartX + (float)this.sliderWidth + 1.0f, y + (float)this.getFont().getFontHeight() - 1.0f, new Color(220, 220, 220));
        RenderUtils.INSTANCE.drawRect(slideStartX, y - (float)2, slideStartX + valueWidth, y + (float)this.getFont().getFontHeight() - (float)2, new Color(30, 144, 255));
        this.getFont().drawString(String.valueOf(valueRounded), slideStartX + (float)((this.sliderWidth - valueStringWidth) / 2), y + 1.0f, new Color(200, 200, 200).getRGB());
        return (float)this.getFont().getFontHeight() + 5.0f;
    }

    @Override
    public float mouseClickMove(int mouseX, int mouseY, float x, float y, float x2, float y2, int clickedMouseButton, long timeSinceLastClick) {
        if (!this.dragging) {
            return (float)this.getFont().getFontHeight() + 5.0f;
        }
        float minRange = ((FloatValue)this.getValue()).getMinimum();
        float maxRange = ((FloatValue)this.getValue()).getMaximum();
        float slideStartX = x + (float)this.getValueNameStringWidth();
        float newValue = minRange + ((float)mouseX - slideStartX + 1.0f) * (maxRange - minRange) / (float)this.sliderWidth;
        Value.set$default(this.getValue(), Float.valueOf(RangesKt.coerceIn(newValue, minRange, maxRange)), false, 2, null);
        return 0.0f;
    }

    @Override
    public float mouseClicked(int mouseX, int mouseY, float x, float y, float x2, float y2, int mouseButton) {
        float slideStartX = x + (float)this.getValueNameStringWidth();
        this.dragging = mouseButton == 0 && AugustusUtilsKt.isHover(mouseX, mouseY, slideStartX - (float)5, y - (float)3, slideStartX + (float)this.sliderWidth + (float)5, y + (float)this.getFont().getFontHeight() - 1.0f);
        return (float)this.getFont().getFontHeight() + 5.0f;
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int state) {
        this.dragging = false;
    }

    private final void drawBorderRect(float x, float y, float x2, float y2, Color color) {
        RenderUtils.INSTANCE.drawRect(x, y, x2, y + 1.0f, color);
        RenderUtils.INSTANCE.drawRect(x, y2 - 1.0f, x2, y2, color);
        RenderUtils.INSTANCE.drawRect(x, y, x + 1.0f, y2, color);
        RenderUtils.INSTANCE.drawRect(x2 - 1.0f, y, x2, y2, color);
    }
}

