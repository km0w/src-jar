/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010(\u001a\u00020\u0011J \u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0016J\u0018\u0010.\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0016J \u0010/\u001a\u00020\u00112\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0014J\u0010\u00100\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0003H\u0002R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u000e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2={"Lnet/ccbluex/avocado/ui/client/GuiSliderMCP;", "Lnet/minecraft/client/gui/GuiButton;", "id", "", "x", "y", "width", "height", "dispString", "", "suffix", "min", "", "max", "value", "onChange", "Lkotlin/Function1;", "", "<init>", "(IIIIILjava/lang/String;Ljava/lang/String;DDDLkotlin/jvm/functions/Function1;)V", "getDispString", "()Ljava/lang/String;", "setDispString", "(Ljava/lang/String;)V", "getSuffix", "setSuffix", "getMin", "()D", "getMax", "getOnChange", "()Lkotlin/jvm/functions/Function1;", "v", "getValue", "setValue", "(D)V", "valueInt", "getValueInt", "()I", "dragging", "", "updateSlider", "mousePressed", "mc", "Lnet/minecraft/client/Minecraft;", "mouseX", "mouseY", "mouseReleased", "mouseDragged", "updateValue", "Avocado"})
public final class GuiSliderMCP
extends GuiButton {
    @NotNull
    private String dispString;
    @NotNull
    private String suffix;
    private final double min;
    private final double max;
    @NotNull
    private final Function1<GuiSliderMCP, Unit> onChange;
    private double value;
    private boolean dragging;

    public GuiSliderMCP(int id, int x, int y, int width, int height, @NotNull String dispString, @NotNull String suffix, double min, double max, double value, @NotNull Function1<? super GuiSliderMCP, Unit> onChange) {
        Intrinsics.checkNotNullParameter(dispString, "dispString");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        super(id, x, y, width, height, "");
        this.dispString = dispString;
        this.suffix = suffix;
        this.min = min;
        this.max = max;
        this.onChange = onChange;
        this.value = value;
        this.updateSlider();
    }

    @NotNull
    public final String getDispString() {
        return this.dispString;
    }

    public final void setDispString(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.dispString = string;
    }

    @NotNull
    public final String getSuffix() {
        return this.suffix;
    }

    public final void setSuffix(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.suffix = string;
    }

    public final double getMin() {
        return this.min;
    }

    public final double getMax() {
        return this.max;
    }

    @NotNull
    public final Function1<GuiSliderMCP, Unit> getOnChange() {
        return this.onChange;
    }

    public final double getValue() {
        return this.value;
    }

    public final void setValue(double v) {
        this.value = RangesKt.coerceIn(v, this.min, this.max);
        this.updateSlider();
        this.onChange.invoke(this);
    }

    public final int getValueInt() {
        return (int)this.value;
    }

    public final void updateSlider() {
        this.displayString = this.dispString + this.getValueInt() + this.suffix;
    }

    @Override
    public boolean mousePressed(@NotNull Minecraft mc, int mouseX, int mouseY) {
        Intrinsics.checkNotNullParameter(mc, "mc");
        if (super.mousePressed(mc, mouseX, mouseY)) {
            this.updateValue(mouseX);
            this.dragging = true;
            return true;
        }
        return false;
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY) {
        this.dragging = false;
    }

    @Override
    protected void mouseDragged(@NotNull Minecraft mc, int mouseX, int mouseY) {
        Intrinsics.checkNotNullParameter(mc, "mc");
        if (this.dragging) {
            this.updateValue(mouseX);
        }
    }

    private final void updateValue(int mouseX) {
        double pct = RangesKt.coerceIn((double)(mouseX - this.xPosition) / (double)this.width, 0.0, 1.0);
        this.setValue(this.min + (this.max - this.min) * pct);
    }
}

