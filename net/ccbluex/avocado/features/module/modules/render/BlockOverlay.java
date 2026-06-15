/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 8F\u00a2\u0006\u0006\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u00020$\u00a2\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0013\u0010(\u001a\u00020$\u00a2\u0006\n\n\u0002\u0010'\u001a\u0004\b)\u0010&\u00a8\u0006*"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/BlockOverlay;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "depth3D", "", "getDepth3D", "()Z", "depth3D$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "thickness", "", "getThickness", "()F", "thickness$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "info", "getInfo", "info$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "currentBlock", "Lnet/minecraft/util/BlockPos;", "getCurrentBlock", "()Lnet/minecraft/util/BlockPos;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender2D", "getOnRender2D", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBlockOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockOverlay.kt\nnet/ccbluex/avocado/features/module/modules/render/BlockOverlay\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,111:1\n22#2,7:112\n22#2,7:119\n*S KotlinDebug\n*F\n+ 1 BlockOverlay.kt\nnet/ccbluex/avocado/features/module/modules/render/BlockOverlay\n*L\n53#1:112,7\n91#1:119,7\n*E\n"})
public final class BlockOverlay
extends Module {
    @NotNull
    public static final BlockOverlay INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue depth3D$delegate;
    @NotNull
    private static final FloatValue thickness$delegate;
    @NotNull
    private static final BoolValue info$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onRender2D;

    private BlockOverlay() {
        super("BlockOverlay", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getDepth3D() {
        return (Boolean)depth3D$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final float getThickness() {
        return ((Number)thickness$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    public final boolean getInfo() {
        return (Boolean)info$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    @Nullable
    public final BlockPos getCurrentBlock() {
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return null;
        }
        WorldClient world = worldClient;
        Object object = this.getMc().objectMouseOver;
        if (object == null || (object = ((MovingObjectPosition)object).getBlockPos()) == null) {
            return null;
        }
        Block[] blockArray = new Block[]{Blocks.air, Blocks.water, Blocks.lava};
        Object blockPos = object;
        if (!ArraysKt.contains(blockArray, BlockExtensionKt.getBlock((BlockPos)blockPos)) && world.getWorldBorder().contains((BlockPos)blockPos)) {
            return blockPos;
        }
        return null;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    private static final Unit onRender3D$lambda$0(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BlockPos blockPos = INSTANCE.getCurrentBlock();
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        BlockPos blockPos2 = blockPos;
        Block block = BlockExtensionKt.getBlock(blockPos2);
        if (block == null) {
            return Unit.INSTANCE;
        }
        Block block2 = block;
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        RenderUtils.INSTANCE.glColor(INSTANCE.getColor());
        GL11.glLineWidth(INSTANCE.getThickness());
        GL11.glDisable(3553);
        if (INSTANCE.getDepth3D()) {
            GL11.glDisable(2929);
        }
        GL11.glDepthMask(false);
        block2.setBlockBoundsBasedOnState(BlockOverlay.INSTANCE.getMc().theWorld, blockPos2);
        EntityPlayerSP entityPlayerSP = BlockOverlay.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        Vec3 pos = PlayerExtensionKt.interpolatedPosition$default(thePlayer, PlayerExtensionKt.getLastTickPos(thePlayer), null, 2, null);
        double f = 0.002f;
        AxisAlignedBB axisAlignedBB = block2.getSelectedBoundingBox(BlockOverlay.INSTANCE.getMc().theWorld, blockPos2).expand(f, f, f);
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "expand(...)");
        AxisAlignedBB axisAlignedBB2 = MathExtensionsKt.offset(axisAlignedBB, MathExtensionsKt.unaryMinus(pos));
        String[] stringArray = new String[]{"box", "otherbox"};
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        if (ArraysKt.contains(stringArray, string)) {
            Intrinsics.checkNotNull(axisAlignedBB2);
            RenderUtils.INSTANCE.drawFilledBox(axisAlignedBB2);
        }
        stringArray = new String[]{"box", "outline"};
        String string2 = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        if (ArraysKt.contains(stringArray, string2)) {
            Intrinsics.checkNotNull(axisAlignedBB2);
            RenderUtils.INSTANCE.drawSelectionBoundingBox(axisAlignedBB2);
        }
        if (INSTANCE.getDepth3D()) {
            GL11.glEnable(2929);
        }
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glDepthMask(true);
        GlStateManager.resetColor();
        return Unit.INSTANCE;
    }

    private static final Unit onRender2D$lambda$1(Render2DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!INSTANCE.getInfo()) {
            return Unit.INSTANCE;
        }
        BlockPos blockPos = INSTANCE.getCurrentBlock();
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        BlockPos blockPos2 = blockPos;
        Block block = BlockExtensionKt.getBlock(blockPos2);
        if (block == null) {
            return Unit.INSTANCE;
        }
        Block block2 = block;
        String info = block2.getLocalizedName() + " \u00a77ID: " + Block.getIdFromBlock(block2);
        ScaledResolution scaledResolution = new ScaledResolution(INSTANCE.getMc());
        int width = MathExtensionsKt.component1(scaledResolution);
        int height = MathExtensionsKt.component2(scaledResolution);
        RenderUtils.INSTANCE.drawBorderedRect((float)(width / 2) - 2.0f, (float)(height / 2) + 5.0f, (float)(width / 2 + Fonts.INSTANCE.getFontProductSans45().getStringWidth(info)) + 2.0f, (float)(height / 2) + 16.0f, 3.0f, Color.BLACK.getRGB(), Color.BLACK.getRGB());
        GlStateManager.resetColor();
        Fonts.INSTANCE.getFontProductSans45().drawString(info, (float)width / 2.0f, (float)height / 2.0f + 7.0f, Color.WHITE.getRGB(), false);
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BlockOverlay.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BlockOverlay.class, "depth3D", "getDepth3D()Z", 0)), Reflection.property1(new PropertyReference1Impl(BlockOverlay.class, "thickness", "getThickness()F", 0)), Reflection.property1(new PropertyReference1Impl(BlockOverlay.class, "info", "getInfo()Z", 0)), Reflection.property1(new PropertyReference1Impl(BlockOverlay.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new BlockOverlay();
        object = new String[]{"Box", "OtherBox", "Outline"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Box", null, 8, null);
        depth3D$delegate = Configurable.boolean$default(INSTANCE, "Depth3D", false, null, 4, null);
        thickness$delegate = Configurable.float$default(INSTANCE, "Thickness", 2.0f, RangesKt.rangeTo(1.0f, 5.0f), null, null, 24, null);
        info$delegate = Configurable.boolean$default(INSTANCE, "Info", false, null, 4, null);
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(68, 117, 255, 100), false, null, 12, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = BlockOverlay::onRender3D$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = BlockOverlay::onRender2D$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
    }
}

