/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Armor")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Armor;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "modeValue", "", "getModeValue", "()Ljava/lang/String;", "modeValue$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "Avocado"})
public final class Armor
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ListValue modeValue$delegate;

    public Armor(double x, double y, float scale, @NotNull Side side) {
        Intrinsics.checkNotNullParameter(side, "side");
        super("Armor", x, y, scale, side);
        String[] stringArray = new String[]{"Horizontal", "Vertical"};
        this.modeValue$delegate = Configurable.choices$default(this, "Alignment", stringArray, "Horizontal", null, 8, null);
    }

    public /* synthetic */ Armor(double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = -8.0;
        }
        if ((n & 2) != 0) {
            d3 = 57.0;
        }
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        if ((n & 8) != 0) {
            side = new Side(Side.Horizontal.MIDDLE, Side.Vertical.DOWN);
        }
        this(d2, d3, f, side);
    }

    private final String getModeValue() {
        return (String)this.modeValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @Override
    @NotNull
    public Border drawElement() {
        if (this.getMc().playerController.isNotCreative()) {
            GL11.glPushMatrix();
            RenderItem renderItem = this.getMc().getRenderItem();
            boolean isInsideWater = this.getMc().thePlayer.isInsideOfMaterial(Material.water);
            int x = 1;
            int y = isInsideWater ? -10 : 0;
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            for (int index = 3; -1 < index; --index) {
                ItemStack stack;
                if (this.getMc().thePlayer.inventory.armorInventory[index] == null) continue;
                GL11.glPushMatrix();
                GL11.glEnable(3042);
                GL11.glBlendFunc(770, 771);
                RenderHelper.enableGUIStandardItemLighting();
                renderItem.renderItemIntoGUI(stack, x, y);
                renderItem.renderItemOverlays(this.getMc().fontRendererObj, stack, x, y);
                RenderHelper.disableStandardItemLighting();
                GL11.glDisable(3042);
                GL11.glPopMatrix();
                String string = this.getModeValue();
                if (Intrinsics.areEqual(string, "Horizontal")) {
                    x += 18;
                    continue;
                }
                if (!Intrinsics.areEqual(string, "Vertical")) continue;
                y += 18;
            }
            GlStateManager.enableAlpha();
            GlStateManager.disableBlend();
            GlStateManager.disableLighting();
            GlStateManager.disableCull();
            GL11.glPopMatrix();
        }
        return Intrinsics.areEqual(this.getModeValue(), "Horizontal") ? new Border(0.0f, 0.0f, 72.0f, 17.0f) : new Border(0.0f, 0.0f, 18.0f, 72.0f);
    }

    public Armor() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Armor.class, "modeValue", "getModeValue()Ljava/lang/String;", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

