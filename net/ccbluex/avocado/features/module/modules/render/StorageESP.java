/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import co.uk.hexeption.utils.OutlineUtils;
import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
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
import net.ccbluex.avocado.features.module.modules.world.ChestAura;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.shader.shaders.GlowShader;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010N\u001a\u0004\u0018\u00010O2\u0006\u0010P\u001a\u00020QH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001a\u0010\rR\u001b\u0010\u001c\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0007R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0013R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u001b\u0010+\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u000f\u001a\u0004\b,\u0010\rR\u001b\u0010.\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b/\u0010(R\u001e\u00103\u001a\u0002022\u0006\u00101\u001a\u000202@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b4\u00105R\u001b\u00106\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u0010*\u001a\u0004\b7\u0010(R\u001b\u00109\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b:\u0010(R\u001b\u0010<\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b>\u0010*\u001a\u0004\b=\u0010(R\u001b\u0010?\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bA\u0010*\u001a\u0004\b@\u0010(R\u001b\u0010B\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010*\u001a\u0004\bC\u0010(R\u001b\u0010E\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bG\u0010*\u001a\u0004\bF\u0010(R\u001b\u0010H\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bJ\u0010*\u001a\u0004\bI\u0010(R\u001b\u0010K\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bM\u0010*\u001a\u0004\bL\u0010(R\u0013\u0010R\u001a\u00020S\u00a2\u0006\n\n\u0002\u0010V\u001a\u0004\bT\u0010UR\u0013\u0010W\u001a\u00020S\u00a2\u0006\n\n\u0002\u0010V\u001a\u0004\bX\u0010U\u00a8\u0006Y"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/StorageESP;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "glowRenderScale", "", "getGlowRenderScale", "()F", "glowRenderScale$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "glowRadius", "", "getGlowRadius", "()I", "glowRadius$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "glowFade", "getGlowFade", "glowFade$delegate", "glowTargetAlpha", "getGlowTargetAlpha", "glowTargetAlpha$delegate", "espColorMode", "getEspColorMode", "espColorMode$delegate", "espColor", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "maxRenderDistance", "getMaxRenderDistance", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "onLook", "", "getOnLook", "()Z", "onLook$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "thruBlocks", "getThruBlocks", "thruBlocks$delegate", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "chest", "getChest", "chest$delegate", "enderChest", "getEnderChest", "enderChest$delegate", "furnace", "getFurnace", "furnace$delegate", "dispenser", "getDispenser", "dispenser$delegate", "hopper", "getHopper", "hopper$delegate", "enchantmentTable", "getEnchantmentTable", "enchantmentTable$delegate", "brewingStand", "getBrewingStand", "brewingStand$delegate", "sign", "getSign", "sign$delegate", "getColor", "Ljava/awt/Color;", "tileEntity", "Lnet/minecraft/tileentity/TileEntity;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender2D", "getOnRender2D", "Avocado"})
@SourceDebugExtension(value={"SMAP\nStorageESP.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageESP.kt\nnet/ccbluex/avocado/features/module/modules/render/StorageESP\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,284:1\n1485#2:285\n1510#2,3:286\n1513#2,3:296\n381#3,7:289\n216#4,2:299\n22#5,7:301\n22#5,7:308\n*S KotlinDebug\n*F\n+ 1 StorageESP.kt\nnet/ccbluex/avocado/features/module/modules/render/StorageESP\n*L\n253#1:285\n253#1:286,3\n253#1:296,3\n253#1:289,7\n254#1:299,2\n102#1:301,7\n245#1:308,7\n*E\n"})
public final class StorageESP
extends Module {
    @NotNull
    public static final StorageESP INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue glowRenderScale$delegate;
    @NotNull
    private static final IntValue glowRadius$delegate;
    @NotNull
    private static final IntValue glowFade$delegate;
    @NotNull
    private static final FloatValue glowTargetAlpha$delegate;
    @NotNull
    private static final ListValue espColorMode$delegate;
    @NotNull
    private static final ColorSettingsInteger espColor;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final BoolValue thruBlocks$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final BoolValue chest$delegate;
    @NotNull
    private static final BoolValue enderChest$delegate;
    @NotNull
    private static final BoolValue furnace$delegate;
    @NotNull
    private static final BoolValue dispenser$delegate;
    @NotNull
    private static final BoolValue hopper$delegate;
    @NotNull
    private static final BoolValue enchantmentTable$delegate;
    @NotNull
    private static final BoolValue brewingStand$delegate;
    @NotNull
    private static final BoolValue sign$delegate;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onRender2D;

    private StorageESP() {
        super("StorageESP", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getGlowRenderScale() {
        return ((Number)glowRenderScale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final int getGlowRadius() {
        return ((Number)glowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final int getGlowFade() {
        return ((Number)glowFade$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final float getGlowTargetAlpha() {
        return ((Number)glowTargetAlpha$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final String getEspColorMode() {
        return (String)espColorMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5]);
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final boolean getThruBlocks() {
        return (Boolean)thruBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2.0) : value;
    }

    private final boolean getChest() {
        return (Boolean)chest$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getEnderChest() {
        return (Boolean)enderChest$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getFurnace() {
        return (Boolean)furnace$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final boolean getDispenser() {
        return (Boolean)dispenser$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    private final boolean getHopper() {
        return (Boolean)hopper$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final boolean getEnchantmentTable() {
        return (Boolean)enchantmentTable$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[15]);
    }

    private final boolean getBrewingStand() {
        return (Boolean)brewingStand$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[16]);
    }

    private final boolean getSign() {
        return (Boolean)sign$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final Color getColor(TileEntity tileEntity) {
        return Intrinsics.areEqual(this.getEspColorMode(), "Custom") ? (this.getChest() && tileEntity instanceof TileEntityChest && !ChestAura.INSTANCE.getClickedTileEntities().contains(tileEntity) ? new Color(espColor.color().getRGB()) : (this.getEnderChest() && tileEntity instanceof TileEntityEnderChest && !ChestAura.INSTANCE.getClickedTileEntities().contains(tileEntity) ? new Color(espColor.color().getRGB()) : (this.getFurnace() && tileEntity instanceof TileEntityFurnace ? new Color(espColor.color().getRGB()) : (this.getDispenser() && tileEntity instanceof TileEntityDispenser ? new Color(espColor.color().getRGB()) : (this.getHopper() && tileEntity instanceof TileEntityHopper ? new Color(espColor.color().getRGB()) : (this.getEnchantmentTable() && tileEntity instanceof TileEntityEnchantmentTable ? new Color(espColor.color().getRGB()) : (this.getBrewingStand() && tileEntity instanceof TileEntityBrewingStand ? new Color(espColor.color().getRGB()) : (this.getSign() && tileEntity instanceof TileEntitySign ? new Color(espColor.color().getRGB()) : null)))))))) : (this.getChest() && tileEntity instanceof TileEntityChest && !ChestAura.INSTANCE.getClickedTileEntities().contains(tileEntity) ? new Color(0, 66, 255) : (this.getEnderChest() && tileEntity instanceof TileEntityEnderChest && !ChestAura.INSTANCE.getClickedTileEntities().contains(tileEntity) ? Color.MAGENTA : (this.getFurnace() && tileEntity instanceof TileEntityFurnace ? Color.BLACK : (this.getDispenser() && tileEntity instanceof TileEntityDispenser ? Color.BLACK : (this.getHopper() && tileEntity instanceof TileEntityHopper ? Color.GRAY : (this.getEnchantmentTable() && tileEntity instanceof TileEntityEnchantmentTable ? new Color(166, 202, 240) : (this.getBrewingStand() && tileEntity instanceof TileEntityBrewingStand ? Color.ORANGE : (this.getSign() && tileEntity instanceof TileEntitySign ? Color.RED : null))))))));
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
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

    private static final boolean espColor$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getEspColorMode(), "Custom");
    }

    private static final Unit maxRenderDistance_delegate$lambda$5(int value) {
        INSTANCE.setMaxRenderDistanceSq(Math.pow(value, 2));
        return Unit.INSTANCE;
    }

    private static final boolean maxAngleDifference_delegate$lambda$6() {
        return INSTANCE.getOnLook();
    }

    private static final Unit onRender3D$lambda$7(Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        try {
            if (Intrinsics.areEqual(INSTANCE.getMode(), "Outline")) {
                ClientUtils.INSTANCE.disableFastRender();
                OutlineUtils.checkSetupFBO();
            }
            float gamma = StorageESP.INSTANCE.getMc().gameSettings.gammaSetting;
            StorageESP.INSTANCE.getMc().gameSettings.gammaSetting = 100000.0f;
            for (TileEntity tileEntity : StorageESP.INSTANCE.getMc().theWorld.loadedTileEntityList) {
                Color color;
                BlockPos tileEntityPos;
                double distanceSquared;
                Intrinsics.checkNotNull(tileEntity);
                if (INSTANCE.getColor(tileEntity) == null || !((distanceSquared = StorageESP.INSTANCE.getMc().thePlayer.getDistanceSq((tileEntityPos = tileEntity.getPos()).getX(), tileEntityPos.getY(), tileEntityPos.getZ())) <= maxRenderDistanceSq)) continue;
                if (!(tileEntity instanceof TileEntityChest) && !(tileEntity instanceof TileEntityEnderChest)) {
                    BlockPos blockPos = tileEntity.getPos();
                    Intrinsics.checkNotNullExpressionValue(blockPos, "getPos(...)");
                    RenderUtils.INSTANCE.drawBlockBox(blockPos, color, !Intrinsics.areEqual(INSTANCE.getMode(), "OtherBox"));
                    if (!(tileEntity instanceof TileEntityEnchantmentTable)) continue;
                }
                if (INSTANCE.getOnLook() && !EntityUtils.INSTANCE.isLookingOnEntities(tileEntity, INSTANCE.getMaxAngleDifference()) || !INSTANCE.getThruBlocks() && !RotationUtils.INSTANCE.isEntityHeightVisible(tileEntity)) continue;
                switch (INSTANCE.getMode()) {
                    case "OtherBox": 
                    case "Box": {
                        BlockPos blockPos = tileEntity.getPos();
                        Intrinsics.checkNotNullExpressionValue(blockPos, "getPos(...)");
                        RenderUtils.INSTANCE.drawBlockBox(blockPos, color, !Intrinsics.areEqual(INSTANCE.getMode(), "OtherBox"));
                        break;
                    }
                    case "2D": {
                        BlockPos blockPos = tileEntity.getPos();
                        Intrinsics.checkNotNullExpressionValue(blockPos, "getPos(...)");
                        RenderUtils.INSTANCE.draw2D(blockPos, color.getRGB(), Color.BLACK.getRGB());
                        break;
                    }
                    case "Outline": {
                        RenderUtils.INSTANCE.glColor(color);
                        OutlineUtils.renderOne(3.0f);
                        TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, event2.getPartialTicks(), -1);
                        OutlineUtils.renderTwo();
                        TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, event2.getPartialTicks(), -1);
                        OutlineUtils.renderThree();
                        TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, event2.getPartialTicks(), -1);
                        OutlineUtils.renderFour(color);
                        TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, event2.getPartialTicks(), -1);
                        OutlineUtils.renderFive();
                        OutlineUtils.setColor(Color.WHITE);
                        break;
                    }
                    case "WireFrame": {
                        GL11.glPushMatrix();
                        GL11.glPushAttrib(1048575);
                        GL11.glPolygonMode(1032, 6913);
                        GL11.glDisable(3553);
                        GL11.glDisable(2896);
                        GL11.glDisable(2929);
                        GL11.glEnable(2848);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        GL11.glLineWidth(1.5f);
                        RenderUtils.INSTANCE.glColor(color);
                        TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, event2.getPartialTicks(), -1);
                        RenderUtils.INSTANCE.glColor(color);
                        TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, event2.getPartialTicks(), -1);
                        GL11.glPopAttrib();
                        GL11.glPopMatrix();
                    }
                }
            }
            for (Entity entity : StorageESP.INSTANCE.getMc().theWorld.loadedEntityList) {
                BlockPos entityPos = entity.getPosition();
                double distanceSquared = StorageESP.INSTANCE.getMc().thePlayer.getDistanceSq(entityPos.getX(), entityPos.getY(), entityPos.getZ());
                if (!(distanceSquared <= maxRenderDistanceSq) || !(entity instanceof EntityMinecartChest) || INSTANCE.getOnLook() && !EntityUtils.INSTANCE.isLookingOnEntities(entity, INSTANCE.getMaxAngleDifference()) || !INSTANCE.getThruBlocks() && !RotationUtils.INSTANCE.isEntityHeightVisible(entity)) continue;
                switch (INSTANCE.getMode()) {
                    case "OtherBox": 
                    case "Box": {
                        RenderUtils.INSTANCE.drawEntityBox(entity, new Color(0, 66, 255), !Intrinsics.areEqual(INSTANCE.getMode(), "OtherBox"));
                        break;
                    }
                    case "2d": {
                        BlockPos blockPos = ((EntityMinecartChest)entity).getPosition();
                        Intrinsics.checkNotNullExpressionValue(blockPos, "getPosition(...)");
                        RenderUtils.INSTANCE.draw2D(blockPos, new Color(0, 66, 255).getRGB(), Color.BLACK.getRGB());
                        break;
                    }
                    case "Outline": {
                        boolean entityShadow = StorageESP.INSTANCE.getMc().gameSettings.entityShadows;
                        StorageESP.INSTANCE.getMc().gameSettings.entityShadows = false;
                        RenderUtils.INSTANCE.glColor(new Color(0, 66, 255));
                        OutlineUtils.renderOne(3.0f);
                        INSTANCE.getMc().getRenderManager().renderEntityStatic(entity, StorageESP.INSTANCE.getMc().timer.renderPartialTicks, true);
                        OutlineUtils.renderTwo();
                        INSTANCE.getMc().getRenderManager().renderEntityStatic(entity, StorageESP.INSTANCE.getMc().timer.renderPartialTicks, true);
                        OutlineUtils.renderThree();
                        INSTANCE.getMc().getRenderManager().renderEntityStatic(entity, StorageESP.INSTANCE.getMc().timer.renderPartialTicks, true);
                        OutlineUtils.renderFour(new Color(0, 66, 255));
                        INSTANCE.getMc().getRenderManager().renderEntityStatic(entity, StorageESP.INSTANCE.getMc().timer.renderPartialTicks, true);
                        OutlineUtils.renderFive();
                        OutlineUtils.setColor(Color.WHITE);
                        StorageESP.INSTANCE.getMc().gameSettings.entityShadows = entityShadow;
                        break;
                    }
                    case "WireFrame": {
                        boolean entityShadow = StorageESP.INSTANCE.getMc().gameSettings.entityShadows;
                        StorageESP.INSTANCE.getMc().gameSettings.entityShadows = false;
                        GL11.glPushMatrix();
                        GL11.glPushAttrib(1048575);
                        GL11.glPolygonMode(1032, 6913);
                        GL11.glDisable(3553);
                        GL11.glDisable(2896);
                        GL11.glDisable(2929);
                        GL11.glEnable(2848);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        RenderUtils.INSTANCE.glColor(new Color(0, 66, 255));
                        INSTANCE.getMc().getRenderManager().renderEntityStatic(entity, StorageESP.INSTANCE.getMc().timer.renderPartialTicks, true);
                        RenderUtils.INSTANCE.glColor(new Color(0, 66, 255));
                        GL11.glLineWidth(1.5f);
                        INSTANCE.getMc().getRenderManager().renderEntityStatic(entity, StorageESP.INSTANCE.getMc().timer.renderPartialTicks, true);
                        GL11.glPopAttrib();
                        GL11.glPopMatrix();
                        StorageESP.INSTANCE.getMc().gameSettings.entityShadows = entityShadow;
                    }
                }
            }
            RenderUtils.INSTANCE.glColor(new Color(255, 255, 255, 255));
            StorageESP.INSTANCE.getMc().gameSettings.gammaSetting = gamma;
        }
        catch (Exception exception) {
            // empty catch block
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onRender2D$lambda$10(Render2DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (StorageESP.INSTANCE.getMc().theWorld == null || !Intrinsics.areEqual(INSTANCE.getMode(), "Glow")) {
            return Unit.INSTANCE;
        }
        RenderManager renderManager = INSTANCE.getMc().getRenderManager();
        try {
            void $this$groupByTo$iv$iv;
            List list = StorageESP.INSTANCE.getMc().theWorld.loadedTileEntityList;
            Intrinsics.checkNotNullExpressionValue(list, "loadedTileEntityList");
            Iterable $this$groupBy$iv = list;
            boolean $i$f$groupBy = false;
            Object object = $this$groupBy$iv;
            Map destination$iv$iv = new LinkedHashMap();
            boolean $i$f$groupByTo = false;
            for (Object element$iv$iv : $this$groupByTo$iv$iv) {
                Object object2;
                TileEntity it = (TileEntity)element$iv$iv;
                boolean bl = false;
                Intrinsics.checkNotNull(it);
                Color key$iv$iv = INSTANCE.getColor(it);
                Map $this$getOrPut$iv$iv$iv = destination$iv$iv;
                boolean $i$f$getOrPut = false;
                Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                if (value$iv$iv$iv == null) {
                    boolean bl2 = false;
                    List answer$iv$iv$iv = new ArrayList();
                    $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                    object2 = answer$iv$iv$iv;
                } else {
                    object2 = value$iv$iv$iv;
                }
                List list$iv$iv = (List)object2;
                list$iv$iv.add(element$iv$iv);
            }
            Map $this$forEach$iv = destination$iv$iv;
            boolean $i$f$forEach = false;
            object = $this$forEach$iv.entrySet().iterator();
            while (object.hasNext()) {
                Map.Entry element$iv;
                Map.Entry entry = element$iv = (Map.Entry)object.next();
                boolean bl = false;
                Color color = (Color)entry.getKey();
                List tileEntities = (List)entry.getValue();
                if (color == null) continue;
                GlowShader.INSTANCE.startDraw(event2.getPartialTicks(), INSTANCE.getGlowRenderScale());
                for (TileEntity entity : tileEntities) {
                    BlockPos blockPos = entity.getPos();
                    Intrinsics.checkNotNullExpressionValue(blockPos, "getPos(...)");
                    Vec3 pos = BlockExtensionKt.toVec(blockPos);
                    double distanceSquared = StorageESP.INSTANCE.getMc().thePlayer.getDistanceSq(pos.xCoord, pos.yCoord, pos.zCoord);
                    if (distanceSquared > maxRenderDistanceSq) continue;
                    if (INSTANCE.getOnLook()) {
                        Intrinsics.checkNotNull(entity);
                        if (!EntityUtils.INSTANCE.isLookingOnEntities(entity, INSTANCE.getMaxAngleDifference())) continue;
                    }
                    if (!INSTANCE.getThruBlocks()) {
                        Intrinsics.checkNotNull(entity);
                        if (!RotationUtils.INSTANCE.isEntityHeightVisible(entity)) continue;
                    }
                    Intrinsics.checkNotNull(renderManager);
                    Vec3 vec3 = MathExtensionsKt.minus(pos, MathExtensionsKt.getRenderPos(renderManager));
                    double x = MathExtensionsKt.component1(vec3);
                    double y = MathExtensionsKt.component2(vec3);
                    double z = MathExtensionsKt.component3(vec3);
                    TileEntityRendererDispatcher.instance.renderTileEntityAt(entity, x, y, z, event2.getPartialTicks());
                }
                GlowShader.INSTANCE.stopDraw(color, INSTANCE.getGlowRadius(), INSTANCE.getGlowFade(), INSTANCE.getGlowTargetAlpha());
            }
        }
        catch (Exception ex) {
            ClientUtils.INSTANCE.getLOGGER().error("An error occurred while rendering all storages for shader esp", (Throwable)ex);
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StorageESP.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "glowRenderScale", "getGlowRenderScale()F", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "glowRadius", "getGlowRadius()I", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "glowFade", "getGlowFade()I", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "glowTargetAlpha", "getGlowTargetAlpha()F", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "espColorMode", "getEspColorMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "thruBlocks", "getThruBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "chest", "getChest()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "enderChest", "getEnderChest()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "furnace", "getFurnace()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "dispenser", "getDispenser()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "hopper", "getHopper()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "enchantmentTable", "getEnchantmentTable()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "brewingStand", "getBrewingStand()Z", 0)), Reflection.property1(new PropertyReference1Impl(StorageESP.class, "sign", "getSign()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new StorageESP();
        object = new String[]{"Box", "OtherBox", "Outline", "Glow", "2D", "WireFrame"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Outline", null, 8, null);
        glowRenderScale$delegate = Configurable.float$default(INSTANCE, "Glow-Renderscale", 1.0f, RangesKt.rangeTo(0.5f, 2.0f), null, StorageESP::glowRenderScale_delegate$lambda$0, 8, null);
        glowRadius$delegate = Configurable.int$default(INSTANCE, "Glow-Radius", 4, new IntRange(1, 5), null, StorageESP::glowRadius_delegate$lambda$1, 8, null);
        glowFade$delegate = Configurable.int$default(INSTANCE, "Glow-Fade", 10, new IntRange(0, 30), null, StorageESP::glowFade_delegate$lambda$2, 8, null);
        glowTargetAlpha$delegate = Configurable.float$default(INSTANCE, "Glow-Target-Alpha", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), null, StorageESP::glowTargetAlpha_delegate$lambda$3, 8, null);
        object = new String[]{"None", "Custom"};
        espColorMode$delegate = Configurable.choices$default(INSTANCE, "ESP-ColorMode", (String[])object, "None", null, 8, null);
        espColor = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "ESPColor", null, false, StorageESP::espColor$lambda$4, 12, null), 255, 179, 72, 0, 8, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 100, new IntRange(1, 500), null, null, 24, null).onChanged(StorageESP::maxRenderDistance_delegate$lambda$5);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 90.0f, RangesKt.rangeTo(5.0f, 90.0f), null, StorageESP::maxAngleDifference_delegate$lambda$6, 8, null);
        thruBlocks$delegate = Configurable.boolean$default(INSTANCE, "ThruBlocks", true, null, 4, null);
        chest$delegate = Configurable.boolean$default(INSTANCE, "Chest", true, null, 4, null);
        enderChest$delegate = Configurable.boolean$default(INSTANCE, "EnderChest", true, null, 4, null);
        furnace$delegate = Configurable.boolean$default(INSTANCE, "Furnace", true, null, 4, null);
        dispenser$delegate = Configurable.boolean$default(INSTANCE, "Dispenser", true, null, 4, null);
        hopper$delegate = Configurable.boolean$default(INSTANCE, "Hopper", true, null, 4, null);
        enchantmentTable$delegate = Configurable.boolean$default(INSTANCE, "EnchantmentTable", false, null, 4, null);
        brewingStand$delegate = Configurable.boolean$default(INSTANCE, "BrewingStand", false, null, 4, null);
        sign$delegate = Configurable.boolean$default(INSTANCE, "Sign", false, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = StorageESP::onRender3D$lambda$7;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = StorageESP::onRender2D$lambda$10;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
    }
}

