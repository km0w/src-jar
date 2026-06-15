/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.augustus.values;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.RangeSlider;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AbstractAugustusValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusUtilsKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J8\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016JH\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J@\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\tH\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0016J0\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AugustusFloatRangeValueComponent;", "Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AbstractAugustusValueComponent;", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "value", "<init>", "(Lnet/ccbluex/avocado/config/FloatRangeValue;)V", "currentSlider", "Lnet/ccbluex/avocado/config/RangeSlider;", "sliderWidth", "", "drawValue", "", "mouseX", "mouseY", "x", "y", "x2", "y2", "mouseClickMove", "clickedMouseButton", "timeSinceLastClick", "", "mouseClicked", "mouseButton", "mouseReleased", "", "state", "drawBorderRect", "color", "Ljava/awt/Color;", "Avocado"})
public final class AugustusFloatRangeValueComponent
extends AbstractAugustusValueComponent<FloatRangeValue> {
    @Nullable
    private RangeSlider currentSlider;
    private final int sliderWidth;

    public AugustusFloatRangeValueComponent(@NotNull FloatRangeValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super((Value)value);
        this.sliderWidth = 106;
    }

    @Override
    public float drawValue(int mouseX, int mouseY, float x, float y, float x2, float y2) {
        if (this.currentSlider != null && !Mouse.isButtonDown(0)) {
            this.currentSlider = null;
        }
        float minRange = ((FloatRangeValue)this.getValue()).getMinimum();
        float deltaRange = ((FloatRangeValue)this.getValue()).getMaximum() - minRange;
        float slideStartX = x + (float)this.getValueNameStringWidth();
        float minValue = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)this.getValue()).get()).getStart()).floatValue();
        float maxValue = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)this.getValue()).get()).getEndInclusive()).floatValue();
        float minValueWidth = (minValue - minRange) * (float)(this.sliderWidth - 6) / deltaRange;
        float maxValueWidth = (maxValue - minRange) * (float)(this.sliderWidth - 6) / deltaRange;
        float minValueRounded = (float)MathKt.roundToInt(minValue * (float)100) / 100.0f;
        float maxValueRounded = (float)MathKt.roundToInt(maxValue * (float)100) / 100.0f;
        String valueString = minValueRounded + " - " + maxValueRounded;
        int valueStringWidth = this.getFont().getStringWidth(valueString);
        this.drawBorderRect(slideStartX - 1.0f, y - (float)3, slideStartX + (float)this.sliderWidth + 1.0f, y + (float)this.getFont().getFontHeight() - 1.0f, new Color(220, 220, 220));
        RenderUtils.INSTANCE.drawRect(slideStartX + minValueWidth, y - (float)2, slideStartX + maxValueWidth + (float)6, y + (float)this.getFont().getFontHeight() - (float)2, new Color(30, 144, 255));
        this.getFont().drawString(valueString, slideStartX + (float)((this.sliderWidth - valueStringWidth) / 2), y + 1.0f, new Color(200, 200, 200).getRGB());
        return (float)this.getFont().getFontHeight() + 5.0f;
    }

    @Override
    public float mouseClickMove(int mouseX, int mouseY, float x, float y, float x2, float y2, int clickedMouseButton, long timeSinceLastClick) {
        float minRange = ((FloatRangeValue)this.getValue()).getMinimum();
        float maxRange = ((FloatRangeValue)this.getValue()).getMaximum();
        float deltaRange = maxRange - minRange;
        float slideStartX = x + (float)this.getValueNameStringWidth();
        float minValue = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)this.getValue()).get()).getStart()).floatValue();
        float maxValue = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)this.getValue()).get()).getEndInclusive()).floatValue();
        float minValueWidth = (minValue - minRange) * (float)(this.sliderWidth - 6) / deltaRange;
        float maxValueWidth = (maxValue - minRange) * (float)(this.sliderWidth - 6) / deltaRange;
        if (AugustusUtilsKt.isHover(mouseX, mouseY, slideStartX - (float)5, y - (float)3, slideStartX + (float)this.sliderWidth + (float)5, y + (float)this.getFont().getFontHeight() - 1.0f)) {
            float rounded;
            float newValue;
            boolean isOnRightSlider;
            float leftSliderPos = slideStartX + minValueWidth;
            float rightSliderPos = slideStartX + maxValueWidth + (float)6;
            float distToSlider1 = (float)mouseX - leftSliderPos;
            float distToSlider2 = (float)mouseX - rightSliderPos;
            boolean closerToLeft = Math.abs(distToSlider1) < Math.abs(distToSlider2);
            boolean isOnLeftSlider = ((float)mouseX > slideStartX && (float)mouseX < leftSliderPos || closerToLeft) && rightSliderPos > slideStartX - (float)5;
            boolean bl = isOnRightSlider = ((float)mouseX > rightSliderPos && (float)mouseX < slideStartX + (float)this.sliderWidth + (float)5 || !closerToLeft) && leftSliderPos < slideStartX + (float)this.sliderWidth + (float)5;
            if (isOnLeftSlider && this.currentSlider == null || this.currentSlider == RangeSlider.LEFT) {
                newValue = minRange + ((float)mouseX - slideStartX) / (float)(this.sliderWidth - 6) * deltaRange;
                rounded = (float)MathKt.roundToInt(newValue * (float)100) / 100.0f;
                FloatRangeValue.setFirst$default((FloatRangeValue)this.getValue(), RangesKt.coerceIn(rounded, minRange, maxValue), false, 2, null);
            }
            if (isOnRightSlider && this.currentSlider == null || this.currentSlider == RangeSlider.RIGHT) {
                newValue = minRange + ((float)(mouseX - 6) - slideStartX) / (float)(this.sliderWidth - 6) * deltaRange;
                rounded = (float)MathKt.roundToInt(newValue * (float)100) / 100.0f;
                FloatRangeValue.setLast$default((FloatRangeValue)this.getValue(), RangesKt.coerceIn(rounded, minValue, maxRange), false, 2, null);
            }
            if (this.currentSlider != null) {
                if (isOnLeftSlider) {
                    this.currentSlider = RangeSlider.LEFT;
                } else if (isOnRightSlider) {
                    this.currentSlider = RangeSlider.RIGHT;
                }
            }
        }
        return (float)this.getFont().getFontHeight() + 5.0f;
    }

    @Override
    public float mouseClicked(int mouseX, int mouseY, float x, float y, float x2, float y2, int mouseButton) {
        return (float)this.getFont().getFontHeight() + 5.0f;
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int state) {
        this.currentSlider = null;
    }

    private final void drawBorderRect(float x, float y, float x2, float y2, Color color) {
        RenderUtils.INSTANCE.drawRect(x, y, x2, y + 1.0f, color);
        RenderUtils.INSTANCE.drawRect(x, y2 - 1.0f, x2, y2, color);
        RenderUtils.INSTANCE.drawRect(x, y, x + 1.0f, y2, color);
        RenderUtils.INSTANCE.drawRect(x2 - 1.0f, y, x2, y2, color);
    }
}

