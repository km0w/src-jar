/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.player.InventoryCleaner;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.shader.shaders.GlowShader;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010W\u001a\u00020Q2\u0006\u0010X\u001a\u00020K2\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010Y\u001a\u00020\u000bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001d\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b \u0010\u0013R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u001b\u0010(\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019R\u001b\u0010,\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b.\u0010\u0015\u001a\u0004\b-\u0010\u0013R\u001b\u0010/\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b1\u0010\u000f\u001a\u0004\b0\u0010\rR\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u00107\u001a\u0004\b4\u00105R\u001b\u00108\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b:\u0010\u000f\u001a\u0004\b9\u0010\rR\u001e\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020<@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b>\u0010?R\u001b\u0010@\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\u000f\u001a\u0004\bA\u0010\rR\u001b\u0010C\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\u0015\u001a\u0004\bD\u0010\u0013R\u001b\u0010F\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\u000f\u001a\u0004\bG\u0010\rR!\u0010I\u001a\b\u0012\u0004\u0012\u00020K0J8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bL\u0010MR\u0013\u0010P\u001a\u00020Q\u00a2\u0006\n\n\u0002\u0010T\u001a\u0004\bR\u0010SR\u0013\u0010U\u001a\u00020Q\u00a2\u0006\n\n\u0002\u0010T\u001a\u0004\bV\u0010S\u00a8\u0006Z"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/ItemESP;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "itemText", "", "getItemText", "()Z", "itemText$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "glowRenderScale", "", "getGlowRenderScale", "()F", "glowRenderScale$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "glowRadius", "", "getGlowRadius", "()I", "glowRadius$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "glowFade", "getGlowFade", "glowFade$delegate", "glowTargetAlpha", "getGlowTargetAlpha", "glowTargetAlpha$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "maxRenderDistance", "getMaxRenderDistance", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "scale", "getScale", "scale$delegate", "itemCounts", "getItemCounts", "itemCounts$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "fontShadow", "getFontShadow", "fontShadow$delegate", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "onLook", "getOnLook", "onLook$delegate", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "thruBlocks", "getThruBlocks", "thruBlocks$delegate", "itemEntities", "", "Lnet/minecraft/entity/item/EntityItem;", "getItemEntities", "()Ljava/util/Collection;", "itemEntities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender2D", "getOnRender2D", "renderEntityText", "entity", "handleEvents", "Avocado"})
@SourceDebugExtension(value={"SMAP\nItemESP.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemESP.kt\nnet/ccbluex/avocado/features/module/modules/render/ItemESP\n+ 2 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,153:1\n65#2,2:154\n22#3,7:156\n22#3,7:163\n*S KotlinDebug\n*F\n+ 1 ItemESP.kt\nnet/ccbluex/avocado/features/module/modules/render/ItemESP\n*L\n60#1:154,2\n65#1:156,7\n89#1:163,7\n*E\n"})
public final class ItemESP
extends Module {
    @NotNull
    public static final ItemESP INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue itemText$delegate;
    @NotNull
    private static final FloatValue glowRenderScale$delegate;
    @NotNull
    private static final IntValue glowRadius$delegate;
    @NotNull
    private static final IntValue glowFade$delegate;
    @NotNull
    private static final FloatValue glowTargetAlpha$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    @NotNull
    private static final FloatValue scale$delegate;
    @NotNull
    private static final BoolValue itemCounts$delegate;
    @NotNull
    private static final FontValue font$delegate;
    @NotNull
    private static final BoolValue fontShadow$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final BoolValue thruBlocks$delegate;
    @NotNull
    private static final EntityLookup itemEntities$delegate;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onRender2D;

    private ItemESP() {
        super("ItemESP", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getItemText() {
        return (Boolean)itemText$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final float getGlowRenderScale() {
        return ((Number)glowRenderScale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final int getGlowRadius() {
        return ((Number)glowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final int getGlowFade() {
        return ((Number)glowFade$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final float getGlowTargetAlpha() {
        return ((Number)glowTargetAlpha$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final boolean getItemCounts() {
        return (Boolean)itemCounts$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final FontRenderer getFont() {
        return (FontRenderer)font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10]);
    }

    private final boolean getFontShadow() {
        return (Boolean)fontShadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2.0) : value;
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).floatValue();
    }

    private final boolean getThruBlocks() {
        return (Boolean)thruBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final Collection<EntityItem> getItemEntities() {
        return itemEntities$delegate.getValue(this, $$delegatedProperties[15]);
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    private final void renderEntityText(EntityItem entity, Color color) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        RenderManager renderManager = this.getMc().getRenderManager();
        float rotateX = this.getMc().gameSettings.thirdPersonView == 2 ? -1.0f : 1.0f;
        GL11.glPushAttrib(8192);
        GL11.glPushMatrix();
        Vec3 vec3 = PlayerExtensionKt.interpolatedPosition$default(entity, PlayerExtensionKt.getLastTickPos(entity), null, 2, null);
        Intrinsics.checkNotNull(renderManager);
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1(vec32);
        double y = MathExtensionsKt.component2(vec32);
        double z = MathExtensionsKt.component3(vec32);
        GL11.glTranslated(x, y, z);
        GL11.glRotatef(-renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(renderManager.playerViewX * rotateX, 1.0f, 0.0f, 0.0f);
        int[] nArray = new int[]{2896, 2929};
        RenderUtils.INSTANCE.disableGlCap(nArray);
        RenderUtils.INSTANCE.enableGlCap(3042);
        GL11.glBlendFunc(770, 771);
        FontRenderer fontRenderer = this.getFont();
        float scale = RangesKt.coerceAtLeast(thePlayer.getDistanceToEntity(entity) / 4.0f, 1.0f) / 150.0f * this.getScale();
        GL11.glScalef(-scale, -scale, scale);
        ItemStack itemStack = entity.getEntityItem();
        String text = itemStack.getDisplayName() + (String)(this.getItemCounts() ? " (" + itemStack.stackSize + ")" : "");
        float width = (float)fontRenderer.getStringWidth(text) * 0.5f;
        fontRenderer.drawString(text, 1.0f + -width, Intrinsics.areEqual(fontRenderer, Fonts.INSTANCE.getMinecraftFont()) ? 1.0f : 1.5f, color.getRGB(), this.getFontShadow());
        RenderUtils.INSTANCE.resetCaps();
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    @Override
    public boolean handleEvents() {
        return super.handleEvents() || InventoryCleaner.INSTANCE.handleEvents() && InventoryCleaner.INSTANCE.getHighlightUseful();
    }

    private static final boolean glowRenderScale_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowRadius_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowFade_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowTargetAlpha_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final Unit maxRenderDistance_delegate$lambda$4(int value) {
        INSTANCE.setMaxRenderDistanceSq(Math.pow(value, 2));
        return Unit.INSTANCE;
    }

    private static final boolean scale_delegate$lambda$5() {
        return INSTANCE.getItemText();
    }

    private static final boolean itemCounts_delegate$lambda$6() {
        return INSTANCE.getItemText();
    }

    private static final boolean font_delegate$lambda$7() {
        return INSTANCE.getItemText();
    }

    private static final boolean fontShadow_delegate$lambda$8() {
        return INSTANCE.getItemText();
    }

    private static final boolean maxAngleDifference_delegate$lambda$9() {
        return INSTANCE.getOnLook();
    }

    private static final boolean itemEntities_delegate$lambda$10(EntityItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ItemESP.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(it) <= maxRenderDistanceSq;
    }

    private static final boolean itemEntities_delegate$lambda$11(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean itemEntities_delegate$lambda$12(EntityItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !INSTANCE.getOnLook() || EntityUtils.INSTANCE.isLookingOnEntities(it, INSTANCE.getMaxAngleDifference());
    }

    private static final boolean itemEntities_delegate$lambda$13(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean itemEntities_delegate$lambda$14(EntityItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getThruBlocks() || RotationUtils.INSTANCE.isEntityHeightVisible(it);
    }

    private static final boolean itemEntities_delegate$lambda$15(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onRender3D$lambda$16(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ItemESP.INSTANCE.getMc().theWorld == null || ItemESP.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        for (EntityItem entityItem : ItemESP.INSTANCE.getItemEntities()) {
            if (!InventoryCleaner.INSTANCE.handleEvents() || !InventoryCleaner.INSTANCE.getHighlightUseful()) ** GOTO lbl-1000
            v0 = entityItem.getEntityItem();
            v1 = ItemESP.INSTANCE.getMc().thePlayer.openContainer.getInventory();
            Intrinsics.checkNotNullExpressionValue(v1, "getInventory(...)");
            if (InventoryCleaner.isStackUseful$default(InventoryCleaner.INSTANCE, v0, v1, MapsKt.mapOf(TuplesKt.to(entityItem.getEntityItem(), entityItem)), false, false, 24, null)) {
                v2 = true;
            } else lbl-1000:
            // 2 sources

            {
                v2 = isUseful = false;
            }
            if (ItemESP.INSTANCE.getItemText()) {
                var4_4 = isUseful != false ? Color.green : ItemESP.INSTANCE.getColor();
                Intrinsics.checkNotNull(var4_4);
                ItemESP.INSTANCE.renderEntityText(entityItem, var4_4);
            }
            if (Intrinsics.areEqual(ItemESP.INSTANCE.getMode(), "Glow")) continue;
            v3 = entityItem;
            var4_4 = isUseful != false ? Color.green : ItemESP.INSTANCE.getColor();
            Intrinsics.checkNotNull(var4_4);
            RenderUtils.INSTANCE.drawEntityBox(v3, var4_4, Intrinsics.areEqual(ItemESP.INSTANCE.getMode(), "Box"));
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onRender2D$lambda$17(Render2DEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(ItemESP.INSTANCE.getMode(), "Glow")) {
            return Unit.INSTANCE;
        }
        for (EntityItem entityItem : ItemESP.INSTANCE.getItemEntities()) {
            if (!InventoryCleaner.INSTANCE.handleEvents() || !InventoryCleaner.INSTANCE.getHighlightUseful()) ** GOTO lbl-1000
            v0 = entityItem.getEntityItem();
            v1 = ItemESP.INSTANCE.getMc().thePlayer.openContainer.getInventory();
            Intrinsics.checkNotNullExpressionValue(v1, "getInventory(...)");
            if (InventoryCleaner.isStackUseful$default(InventoryCleaner.INSTANCE, v0, v1, MapsKt.mapOf(TuplesKt.to(entityItem.getEntityItem(), entityItem)), false, false, 24, null)) {
                v2 = true;
            } else lbl-1000:
            // 2 sources

            {
                v2 = false;
            }
            isUseful = v2;
            GlowShader.INSTANCE.startDraw(event.getPartialTicks(), ItemESP.INSTANCE.getGlowRenderScale());
            ItemESP.INSTANCE.getMc().getRenderManager().renderEntityStatic(entityItem, event.getPartialTicks(), true);
            var4_4 = isUseful != false ? Color.green : ItemESP.INSTANCE.getColor();
            Intrinsics.checkNotNull(var4_4);
            GlowShader.INSTANCE.stopDraw(var4_4, ItemESP.INSTANCE.getGlowRadius(), ItemESP.INSTANCE.getGlowFade(), ItemESP.INSTANCE.getGlowTargetAlpha());
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ItemESP.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "itemText", "getItemText()Z", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "glowRenderScale", "getGlowRenderScale()F", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "glowRadius", "getGlowRadius()I", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "glowFade", "getGlowFade()I", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "glowTargetAlpha", "getGlowTargetAlpha()F", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "color", "getColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "itemCounts", "getItemCounts()Z", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "fontShadow", "getFontShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "thruBlocks", "getThruBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(ItemESP.class, "itemEntities", "getItemEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new ItemESP();
        objectArray = new String[]{"Box", "OtherBox", "Glow"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])objectArray, "Box", null, 8, null);
        itemText$delegate = Configurable.boolean$default(INSTANCE, "ItemText", false, null, 4, null);
        glowRenderScale$delegate = Configurable.float$default(INSTANCE, "Glow-Renderscale", 1.0f, RangesKt.rangeTo(0.5f, 2.0f), null, ItemESP::glowRenderScale_delegate$lambda$0, 8, null);
        glowRadius$delegate = Configurable.int$default(INSTANCE, "Glow-Radius", 4, new IntRange(1, 5), null, ItemESP::glowRadius_delegate$lambda$1, 8, null);
        glowFade$delegate = Configurable.int$default(INSTANCE, "Glow-Fade", 10, new IntRange(0, 30), null, ItemESP::glowFade_delegate$lambda$2, 8, null);
        glowTargetAlpha$delegate = Configurable.float$default(INSTANCE, "Glow-Target-Alpha", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), null, ItemESP::glowTargetAlpha_delegate$lambda$3, 8, null);
        Configurable configurable = INSTANCE;
        Color color = Color.GREEN;
        Intrinsics.checkNotNullExpressionValue(color, "GREEN");
        color$delegate = Configurable.color$default(configurable, "Color", color, false, null, 12, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 50, new IntRange(1, 200), null, null, 24, null).onChanged(ItemESP::maxRenderDistance_delegate$lambda$4);
        scale$delegate = Configurable.float$default(INSTANCE, "Scale", 3.0f, RangesKt.rangeTo(1.0f, 5.0f), null, ItemESP::scale_delegate$lambda$5, 8, null);
        itemCounts$delegate = INSTANCE.boolean("ItemCounts", true, ItemESP::itemCounts_delegate$lambda$6);
        font$delegate = INSTANCE.font("Font", Fonts.INSTANCE.getFontProductSans45(), ItemESP::font_delegate$lambda$7);
        fontShadow$delegate = INSTANCE.boolean("Shadow", true, ItemESP::fontShadow_delegate$lambda$8);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 90.0f, RangesKt.rangeTo(5.0f, 90.0f), null, ItemESP::maxAngleDifference_delegate$lambda$9, 8, null);
        thruBlocks$delegate = Configurable.boolean$default(INSTANCE, "ThruBlocks", true, null, 4, null);
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        itemEntities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityItem.class, updateCycle$iv, null, 8, null).filter(arg_0 -> ItemESP.itemEntities_delegate$lambda$11(ItemESP::itemEntities_delegate$lambda$10, arg_0)).filter(arg_0 -> ItemESP.itemEntities_delegate$lambda$13(ItemESP::itemEntities_delegate$lambda$12, arg_0)).filter(arg_0 -> ItemESP.itemEntities_delegate$lambda$15(ItemESP::itemEntities_delegate$lambda$14, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Event, Unit> action$iv = ItemESP::onRender3D$lambda$16;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ItemESP::onRender2D$lambda$17;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
    }
}

