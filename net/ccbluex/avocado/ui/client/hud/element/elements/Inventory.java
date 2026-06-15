/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Inventory")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010(\u001a\u00020)H\u0016J0\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u000e\u0010%\u001a\u00020\u0013X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0013X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0013X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Inventory;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "<init>", "()V", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "title", "", "getTitle", "()Ljava/lang/String;", "title$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "titleColor", "Lnet/ccbluex/avocado/config/ColorValue;", "roundedRectRadius", "", "getRoundedRectRadius", "()F", "roundedRectRadius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "borderValue", "", "getBorderValue", "()Z", "borderValue$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "borderColor", "backgroundColor", "Ljava/awt/Color;", "getBackgroundColor", "()Ljava/awt/Color;", "backgroundColor$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "width", "height", "padding", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "renderInv", "", "slot", "", "endSlot", "x", "y", "Avocado"})
public final class Inventory
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final FontValue font$delegate = Configurable.font$default(this, "Font", Fonts.INSTANCE.getFontProductSans40(), null, 4, null);
    @NotNull
    private final ListValue title$delegate;
    @NotNull
    private final ColorValue titleColor;
    @NotNull
    private final FloatValue roundedRectRadius$delegate;
    @NotNull
    private final BoolValue borderValue$delegate;
    @NotNull
    private final ColorValue borderColor;
    @NotNull
    private final ColorValue backgroundColor$delegate;
    private final float width;
    private final float height;
    private final float padding;

    public Inventory() {
        super("Inventory", 300.0, 50.0, 0.0f, null, 24, null);
        String[] stringArray = new String[]{"Center", "Left", "Right", "None"};
        this.title$delegate = Configurable.choices$default(this, "Title", stringArray, "Left", null, 8, null);
        Configurable configurable = this;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.titleColor = Configurable.color$default(configurable, "TitleColor", color, false, () -> Inventory.titleColor$lambda$0(this), 4, null);
        this.roundedRectRadius$delegate = Configurable.float$default(this, "Rounded-Radius", 3.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, null);
        this.borderValue$delegate = Configurable.boolean$default(this, "Border", true, null, 4, null);
        Configurable configurable2 = this;
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.borderColor = Configurable.color$default(configurable2, "BorderColor", color2, false, () -> Inventory.borderColor$lambda$1(this), 4, null);
        Configurable configurable3 = this;
        Color color3 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color3, "BLACK");
        this.backgroundColor$delegate = Configurable.color$default(configurable3, "BackgroundColor", ColorUtils.INSTANCE.withAlpha(color3, 150), false, null, 12, null);
        this.width = 174.0f;
        this.height = 66.0f;
        this.padding = 6.0f;
    }

    private final FontRenderer getFont() {
        return (FontRenderer)this.font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final String getTitle() {
        return (String)this.title$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final float getRoundedRectRadius() {
        return ((Number)this.roundedRectRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final boolean getBorderValue() {
        return (Boolean)this.borderValue$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final Color getBackgroundColor() {
        return this.backgroundColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    @Override
    @NotNull
    public Border drawElement() {
        FontRenderer font = this.getFont();
        float startY = !Intrinsics.areEqual(this.getTitle(), "None") ? -(this.padding + (float)font.FONT_HEIGHT) : 0.0f;
        Color borderColor = this.borderColor.selectedColor();
        Color titleColor = this.titleColor.selectedColor();
        RenderUtils.drawRoundedRect2$default(RenderUtils.INSTANCE, 0.0f, startY, this.width, this.height, this.getBackgroundColor(), this.getRoundedRectRadius(), null, 64, null);
        if (this.getBorderValue()) {
            RenderUtils.INSTANCE.drawBorder(0.0f, startY, this.width, this.height, 3.0f, borderColor.getRGB());
            RenderUtils.INSTANCE.drawRect(0.0f, 0.0f, this.width, 1.0f, borderColor);
        }
        GlStateManager.resetColor();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        String invDisplayName = this.getMc().thePlayer.inventory.getDisplayName().getFormattedText();
        String string = this.getTitle().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "center": {
                font.drawString(invDisplayName, this.width / (float)2 - (float)font.getStringWidth(invDisplayName) / 2.0f, -((float)font.FONT_HEIGHT), titleColor.getRGB(), false);
                break;
            }
            case "left": {
                font.drawString(invDisplayName, this.padding, -((float)font.FONT_HEIGHT), titleColor.getRGB(), false);
                break;
            }
            case "right": {
                font.drawString(invDisplayName, this.width - this.padding - (float)font.getStringWidth(invDisplayName), -((float)font.FONT_HEIGHT), titleColor.getRGB(), false);
            }
        }
        RenderHelper.enableGUIStandardItemLighting();
        this.renderInv(9, 17, 6, 6, font);
        this.renderInv(18, 26, 6, 24, font);
        this.renderInv(27, 35, 6, 42, font);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.enableAlpha();
        GlStateManager.disableBlend();
        GlStateManager.disableLighting();
        return new Border(0.0f, startY, this.width, this.height);
    }

    private final void renderInv(int slot, int endSlot, int x, int y, FontRenderer font) {
        int xOffset = x;
        int i2 = slot;
        if (i2 <= endSlot) {
            while (true) {
                xOffset += 18;
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                if (ItemUtilsKt.inventorySlot(entityPlayerSP, i2).getStack() != null) {
                    ItemStack stack;
                    if (this.getMc().currentScreen instanceof GuiHudDesigner) {
                        GL11.glDisable(2929);
                    }
                    this.getMc().getRenderItem().renderItemAndEffectIntoGUI(stack, xOffset - 18, y);
                    this.getMc().getRenderItem().renderItemOverlays(font, stack, xOffset - 18, y);
                    if (this.getMc().currentScreen instanceof GuiHudDesigner) {
                        GL11.glEnable(2929);
                    }
                }
                if (i2 == endSlot) break;
                ++i2;
            }
        }
    }

    private static final boolean titleColor$lambda$0(Inventory this$0) {
        return !Intrinsics.areEqual(this$0.getTitle(), "None");
    }

    private static final boolean borderColor$lambda$1(Inventory this$0) {
        return this$0.getBorderValue();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Inventory.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(Inventory.class, "title", "getTitle()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Inventory.class, "roundedRectRadius", "getRoundedRectRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(Inventory.class, "borderValue", "getBorderValue()Z", 0)), Reflection.property1(new PropertyReference1Impl(Inventory.class, "backgroundColor", "getBackgroundColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

