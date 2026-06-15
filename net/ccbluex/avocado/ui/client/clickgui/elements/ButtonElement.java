/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.elements;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.ui.client.clickgui.ClickGui;
import net.ccbluex.avocado.ui.client.clickgui.elements.Element;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\u0004\b\t\u0010\nJ'\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0002\u0010#J \u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u0006X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012\u00a8\u0006%"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/elements/ButtonElement;", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/Element;", "displayName", "", "stateDependingColor", "Lkotlin/Function0;", "", "buttonAction", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDisplayName", "()Ljava/lang/String;", "getStateDependingColor", "()Lkotlin/jvm/functions/Function0;", "getButtonAction", "color", "getColor", "()I", "hoverText", "getHoverText", "setHoverText", "(Ljava/lang/String;)V", "value", "hoverTime", "getHoverTime", "setHoverTime", "(I)V", "height", "getHeight", "drawScreenAndClick", "", "mouseX", "mouseY", "mouseButton", "(IILjava/lang/Integer;)Z", "mouseClicked", "Avocado"})
public class ButtonElement
extends Element {
    @NotNull
    private final String displayName;
    @NotNull
    private final Function0<Integer> stateDependingColor;
    @NotNull
    private final Function0<Unit> buttonAction;
    @NotNull
    private String hoverText;
    private int hoverTime;
    private final int height;

    public ButtonElement(@NotNull String displayName, @NotNull Function0<Integer> stateDependingColor, @NotNull Function0<Unit> buttonAction) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(stateDependingColor, "stateDependingColor");
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        this.displayName = displayName;
        this.stateDependingColor = stateDependingColor;
        this.buttonAction = buttonAction;
        this.hoverText = "";
        this.height = 16;
    }

    public /* synthetic */ ButtonElement(String string, Function0 function0, Function0 function02, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            function0 = ButtonElement::_init_$lambda$0;
        }
        this(string, function0, function02);
    }

    @NotNull
    public String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final Function0<Integer> getStateDependingColor() {
        return this.stateDependingColor;
    }

    @NotNull
    public final Function0<Unit> getButtonAction() {
        return this.buttonAction;
    }

    public final int getColor() {
        return ((Number)this.stateDependingColor.invoke()).intValue();
    }

    @NotNull
    public String getHoverText() {
        return this.hoverText;
    }

    public void setHoverText(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.hoverText = string;
    }

    public final int getHoverTime() {
        return this.hoverTime;
    }

    public final void setHoverTime(int value) {
        this.hoverTime = RangesKt.coerceIn(value, 0, 7);
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public boolean drawScreenAndClick(int mouseX, int mouseY, @Nullable Integer mouseButton) {
        Avocado.INSTANCE.getClickGui().getStyle().drawButtonElement(mouseX, mouseY, this);
        return false;
    }

    @Override
    public boolean mouseClicked(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.isHovered(mouseX, mouseY)) {
            this.buttonAction.invoke();
            ClickGui.INSTANCE.getStyle().clickSound();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    private static final int _init_$lambda$0() {
        return Integer.MAX_VALUE;
    }
}

