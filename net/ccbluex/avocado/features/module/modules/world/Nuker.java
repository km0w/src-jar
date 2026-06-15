/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

import java.awt.Color;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BlockValue;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.ClickBlockEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.world.FastBreak;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.rotation.VecRotation;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010V\u001a\u00020\u00052\u0006\u0010W\u001a\u00020XH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\t\u001a\u0004\b\"\u0010\u0007R\u001b\u0010$\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b%\u0010\rR\u001b\u0010(\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b)\u0010\rR\u001b\u0010+\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b,\u0010\rR\u001b\u0010.\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u00101\u001a\u0004\b/\u0010\u0007R\u001b\u00102\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b4\u00101\u001a\u0004\b3\u0010\u0013R\u001b\u00105\u001a\u0002068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u00101\u001a\u0004\b7\u00108R\u001b\u0010:\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u00101\u001a\u0004\b;\u0010\u0007R\u001b\u0010=\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bA\u00101\u001a\u0004\b?\u0010@R\u001e\u0010B\u001a\u0012\u0012\u0004\u0012\u00020D0Cj\b\u0012\u0004\u0012\u00020D`EX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010DX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010K\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0013\"\u0004\bM\u0010NR\u0013\u0010O\u001a\u00020P\u00a2\u0006\n\n\u0002\u0010S\u001a\u0004\bQ\u0010RR\u0013\u0010T\u001a\u00020P\u00a2\u0006\n\n\u0002\u0010S\u001a\u0004\bU\u0010R\u00a8\u0006Y"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/Nuker;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "allBlocks", "", "getAllBlocks", "()Z", "allBlocks$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "blocks", "", "getBlocks", "()I", "blocks$delegate", "Lnet/ccbluex/avocado/config/BlockValue;", "radius", "", "getRadius", "()F", "radius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "throughWalls", "getThroughWalls", "throughWalls$delegate", "priority", "", "getPriority", "()Ljava/lang/String;", "priority$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "layer", "getLayer", "layer$delegate", "hitDelay", "getHitDelay", "hitDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "nuke", "getNuke", "nuke$delegate", "nukeDelay", "getNukeDelay", "nukeDelay$delegate", "blockProgress", "getBlockProgress", "blockProgress$delegate", "Lnet/ccbluex/avocado/config/Value;", "scale", "getScale", "scale$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "fontShadow", "getFontShadow", "fontShadow$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "attackedBlocks", "Ljava/util/HashSet;", "Lnet/minecraft/util/BlockPos;", "Lkotlin/collections/HashSet;", "currentBlock", "blockHitDelay", "nukeTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "nukedCount", "currentDamage", "getCurrentDamage", "setCurrentDamage", "(F)V", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "validBlock", "block", "Lnet/minecraft/block/Block;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNuker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Nuker.kt\nnet/ccbluex/avocado/features/module/modules/world/Nuker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,264:1\n1053#2:265\n1062#2:266\n1062#2:267\n22#3,7:268\n22#3,7:275\n*S KotlinDebug\n*F\n+ 1 Nuker.kt\nnet/ccbluex/avocado/features/module/modules/world/Nuker\n*L\n128#1:265\n134#1:266\n140#1:267\n84#1:268,7\n231#1:275,7\n*E\n"})
public final class Nuker
extends Module {
    @NotNull
    public static final Nuker INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue allBlocks$delegate;
    @NotNull
    private static final BlockValue blocks$delegate;
    @NotNull
    private static final FloatValue radius$delegate;
    @NotNull
    private static final BoolValue throughWalls$delegate;
    @NotNull
    private static final ListValue priority$delegate;
    @NotNull
    private static final RotationSettings options;
    @NotNull
    private static final BoolValue layer$delegate;
    @NotNull
    private static final IntValue hitDelay$delegate;
    @NotNull
    private static final IntValue nuke$delegate;
    @NotNull
    private static final IntValue nukeDelay$delegate;
    @NotNull
    private static final Value blockProgress$delegate;
    @NotNull
    private static final Value scale$delegate;
    @NotNull
    private static final Value font$delegate;
    @NotNull
    private static final Value fontShadow$delegate;
    @NotNull
    private static final Value color$delegate;
    @NotNull
    private static final HashSet<BlockPos> attackedBlocks;
    @Nullable
    private static BlockPos currentBlock;
    private static int blockHitDelay;
    @NotNull
    private static final TickTimer nukeTimer;
    private static int nukedCount;
    private static float currentDamage;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onRender3D;

    private Nuker() {
        super("Nuker", Category.WORLD, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final boolean getAllBlocks() {
        return (Boolean)allBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final int getBlocks() {
        return ((Number)blocks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final float getRadius() {
        return ((Number)radius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final boolean getThroughWalls() {
        return (Boolean)throughWalls$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final String getPriority() {
        return (String)priority$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final boolean getLayer() {
        return (Boolean)layer$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final int getHitDelay() {
        return ((Number)hitDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final int getNuke() {
        return ((Number)nuke$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final int getNukeDelay() {
        return ((Number)nukeDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).intValue();
    }

    private final boolean getBlockProgress() {
        return (Boolean)blockProgress$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9]);
    }

    private final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final FontRenderer getFont() {
        return (FontRenderer)font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    private final boolean getFontShadow() {
        return (Boolean)fontShadow$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12]);
    }

    private final Color getColor() {
        return (Color)color$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13]);
    }

    public final float getCurrentDamage() {
        return currentDamage;
    }

    public final void setCurrentDamage(float f) {
        currentDamage = f;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private final boolean validBlock(Block block) {
        return !Intrinsics.areEqual(block, Blocks.air) && !(block instanceof BlockLiquid) && !Intrinsics.areEqual(block, Blocks.bedrock);
    }

    private static final boolean blocks_delegate$lambda$0() {
        return !INSTANCE.getAllBlocks();
    }

    private static final boolean scale_delegate$lambda$2() {
        return INSTANCE.getBlockProgress();
    }

    private static final boolean font_delegate$lambda$3() {
        return INSTANCE.getBlockProgress();
    }

    private static final boolean fontShadow_delegate$lambda$4() {
        return INSTANCE.getBlockProgress();
    }

    private static final boolean color_delegate$lambda$5() {
        return INSTANCE.getBlockProgress();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean onUpdate$lambda$11$lambda$6(EntityPlayerSP $player, WorldClient $world, Vec3 $eyes, BlockPos pos, Block block) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!(BlockUtils.INSTANCE.getCenterDistance(pos) <= (double)INSTANCE.getRadius())) return false;
        if (!INSTANCE.validBlock(block)) return false;
        if (!INSTANCE.getAllBlocks() && Block.getIdFromBlock(block) != INSTANCE.getBlocks()) {
            return false;
        }
        if (INSTANCE.getLayer() && (double)pos.getY() < $player.posY) {
            return false;
        }
        if (INSTANCE.getThroughWalls()) return true;
        MovingObjectPosition movingObjectPosition = $world.rayTraceBlocks($eyes, BlockExtensionKt.getCenter(pos), false, true, false);
        if (!Intrinsics.areEqual(movingObjectPosition != null ? movingObjectPosition.getBlockPos() : null, pos)) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean onUpdate$lambda$11$lambda$10(EntityPlayerSP $player, WorldClient $world, Vec3 $eyes, BlockPos pos, Block block) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!(BlockUtils.INSTANCE.getCenterDistance(pos) <= (double)INSTANCE.getRadius())) return false;
        if (!INSTANCE.validBlock(block)) return false;
        if (INSTANCE.getLayer() && (double)pos.getY() < $player.posY) {
            return false;
        }
        if (!INSTANCE.getThroughWalls()) {
            MovingObjectPosition movingObjectPosition = $world.rayTraceBlocks($eyes, BlockExtensionKt.getCenter(pos), false, true, false);
            if (!Intrinsics.areEqual(movingObjectPosition != null ? movingObjectPosition.getBlockPos() : null, pos)) return true;
        }
        boolean bl = true;
        boolean isVisible = bl;
        if (!isVisible) return true;
        PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, EnumFacing.DOWN), false, 2, null);
        $player.swingItem();
        PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.DOWN), false, 2, null);
        ((Collection)attackedBlocks).add(pos);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final Unit onUpdate$lambda$11(UpdateEvent it) {
        Vec3 eyes;
        WorldClient world;
        EntityPlayerSP player;
        block17: {
            List list;
            Map validBlocks;
            block19: {
                boolean $i$f$sortedByDescending;
                Iterable $this$sortedByDescending$iv;
                BlockPos safePos;
                block18: {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (blockHitDelay > 0 && !FastBreak.INSTANCE.handleEvents()) {
                        int n = blockHitDelay;
                        blockHitDelay = n + -1;
                        return Unit.INSTANCE;
                    }
                    nukeTimer.update();
                    if (nukeTimer.hasTimePassed(INSTANCE.getNukeDelay())) {
                        nukedCount = 0;
                        nukeTimer.reset();
                    }
                    attackedBlocks.clear();
                    EntityPlayerSP entityPlayerSP = Nuker.INSTANCE.getMc().thePlayer;
                    if (entityPlayerSP == null) {
                        return Unit.INSTANCE;
                    }
                    player = entityPlayerSP;
                    WorldClient worldClient = Nuker.INSTANCE.getMc().theWorld;
                    if (worldClient == null) {
                        return Unit.INSTANCE;
                    }
                    world = worldClient;
                    eyes = PlayerExtensionKt.getEyes(player);
                    if (Nuker.INSTANCE.getMc().playerController.isInCreativeMode()) break block17;
                    validBlocks = BlockUtils.searchBlocks$default(BlockUtils.INSTANCE, MathKt.roundToInt(INSTANCE.getRadius()) + 1, null, null, (arg_0, arg_1) -> Nuker.onUpdate$lambda$11$lambda$6(player, world, eyes, arg_0, arg_1), 4, null);
                    safePos = new BlockPos(player).down();
                    String string = INSTANCE.getPriority();
                    switch (string.hashCode()) {
                        case 161278517: {
                            if (!string.equals("LightOpacity")) {
                                return Unit.INSTANCE;
                            }
                            break block18;
                        }
                        case 181289442: {
                            if (string.equals("Hardness")) break;
                            return Unit.INSTANCE;
                        }
                        case 353103893: {
                            if (!string.equals("Distance")) return Unit.INSTANCE;
                            Iterable $this$sortedBy$iv = validBlocks.entrySet();
                            boolean $i$f$sortedBy = false;
                            list = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(safePos){
                                final /* synthetic */ BlockPos $safePos$inlined;
                                {
                                    this.$safePos$inlined = blockPos;
                                }

                                public final int compare(T a2, T b2) {
                                    Map.Entry entry = (Map.Entry)a2;
                                    boolean bl = false;
                                    BlockPos pos = (BlockPos)entry.getKey();
                                    double distance = BlockUtils.INSTANCE.getCenterDistance(pos);
                                    entry = (Map.Entry)b2;
                                    Comparable comparable = Double.valueOf(pos.getX() == this.$safePos$inlined.getX() && this.$safePos$inlined.getY() <= pos.getY() && pos.getZ() == this.$safePos$inlined.getZ() ? Double.MAX_VALUE - distance : distance);
                                    bl = false;
                                    pos = (BlockPos)entry.getKey();
                                    distance = BlockUtils.INSTANCE.getCenterDistance(pos);
                                    return ComparisonsKt.compareValues(comparable, pos.getX() == this.$safePos$inlined.getX() && this.$safePos$inlined.getY() <= pos.getY() && pos.getZ() == this.$safePos$inlined.getZ() ? Double.MAX_VALUE - distance : distance);
                                }
                            });
                            break block19;
                        }
                    }
                    $this$sortedByDescending$iv = validBlocks.entrySet();
                    $i$f$sortedByDescending = false;
                    list = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator(player, world, safePos){
                        final /* synthetic */ EntityPlayerSP $player$inlined;
                        final /* synthetic */ WorldClient $world$inlined;
                        final /* synthetic */ BlockPos $safePos$inlined;
                        {
                            this.$player$inlined = entityPlayerSP;
                            this.$world$inlined = worldClient;
                            this.$safePos$inlined = blockPos;
                        }

                        public final int compare(T a2, T b2) {
                            Map.Entry entry = (Map.Entry)b2;
                            boolean bl = false;
                            BlockPos pos = (BlockPos)entry.getKey();
                            Block block = (Block)entry.getValue();
                            double hardness = block.getPlayerRelativeBlockHardness(this.$player$inlined, this.$world$inlined, pos);
                            entry = (Map.Entry)a2;
                            Comparable comparable = Double.valueOf(pos.getX() == this.$safePos$inlined.getX() && this.$safePos$inlined.getY() <= pos.getY() && pos.getZ() == this.$safePos$inlined.getZ() ? Double.MIN_VALUE + hardness : hardness);
                            bl = false;
                            pos = (BlockPos)entry.getKey();
                            block = (Block)entry.getValue();
                            hardness = block.getPlayerRelativeBlockHardness(this.$player$inlined, this.$world$inlined, pos);
                            return ComparisonsKt.compareValues(comparable, pos.getX() == this.$safePos$inlined.getX() && this.$safePos$inlined.getY() <= pos.getY() && pos.getZ() == this.$safePos$inlined.getZ() ? Double.MIN_VALUE + hardness : hardness);
                        }
                    });
                    break block19;
                }
                $this$sortedByDescending$iv = validBlocks.entrySet();
                $i$f$sortedByDescending = false;
                list = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator(safePos){
                    final /* synthetic */ BlockPos $safePos$inlined;
                    {
                        this.$safePos$inlined = blockPos;
                    }

                    public final int compare(T a2, T b2) {
                        Map.Entry entry = (Map.Entry)b2;
                        boolean bl = false;
                        BlockPos pos = (BlockPos)entry.getKey();
                        Block block = (Block)entry.getValue();
                        double opacity = block.getLightOpacity();
                        entry = (Map.Entry)a2;
                        Comparable comparable = Double.valueOf(pos.getX() == this.$safePos$inlined.getX() && this.$safePos$inlined.getY() <= pos.getY() && pos.getZ() == this.$safePos$inlined.getZ() ? Double.MIN_VALUE + opacity : opacity);
                        bl = false;
                        pos = (BlockPos)entry.getKey();
                        block = (Block)entry.getValue();
                        opacity = block.getLightOpacity();
                        return ComparisonsKt.compareValues(comparable, pos.getX() == this.$safePos$inlined.getX() && this.$safePos$inlined.getY() <= pos.getY() && pos.getZ() == this.$safePos$inlined.getZ() ? Double.MIN_VALUE + opacity : opacity);
                    }
                });
                break block19;
                return Unit.INSTANCE;
            }
            List sortedBlocks = list;
            for (Map.Entry entry : sortedBlocks) {
                BlockPos blockPos = (BlockPos)entry.getKey();
                Block block = (Block)entry.getValue();
                if (!Intrinsics.areEqual(blockPos, currentBlock)) {
                    currentDamage = 0.0f;
                }
                if (options.getRotationsActive()) {
                    VecRotation rotation;
                    if (RotationUtils.faceBlock$default(RotationUtils.INSTANCE, blockPos, false, false, null, 14, null) == null) {
                        return Unit.INSTANCE;
                    }
                    RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, rotation.getRotation(), options, 0, 4, null);
                }
                currentBlock = blockPos;
                ((Collection)attackedBlocks).add(blockPos);
                EventManager.INSTANCE.call((Event)new ClickBlockEvent(blockPos, EnumFacing.DOWN));
                if (currentDamage == 0.0f) {
                    PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, blockPos, EnumFacing.DOWN), false, 2, null);
                    if (block.getPlayerRelativeBlockHardness(player, world, blockPos) >= 1.0f) {
                        currentDamage = 0.0f;
                        player.swingItem();
                        Nuker.INSTANCE.getMc().playerController.onPlayerDestroyBlock(blockPos, EnumFacing.DOWN);
                        blockHitDelay = INSTANCE.getHitDelay();
                        validBlocks.remove(blockPos);
                        int n = nukedCount;
                        nukedCount = n + 1;
                        continue;
                    }
                }
                player.swingItem();
                world.sendBlockBreakProgress(player.getEntityId(), blockPos, (int)((currentDamage += block.getPlayerRelativeBlockHardness(player, world, blockPos)) * 10.0f) - 1);
                if (!(currentDamage >= 1.0f)) return Unit.INSTANCE;
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, blockPos, EnumFacing.DOWN), false, 2, null);
                Nuker.INSTANCE.getMc().playerController.onPlayerDestroyBlock(blockPos, EnumFacing.DOWN);
                blockHitDelay = INSTANCE.getHitDelay();
                currentDamage = 0.0f;
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        ItemStack itemStack = player.getHeldItem();
        if ((itemStack != null ? itemStack.getItem() : null) instanceof ItemSword) {
            return Unit.INSTANCE;
        }
        BlockUtils.searchBlocks$default(BlockUtils.INSTANCE, MathKt.roundToInt(INSTANCE.getRadius()) + 1, null, null, (arg_0, arg_1) -> Nuker.onUpdate$lambda$11$lambda$10(player, world, eyes, arg_0, arg_1), 4, null);
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$12(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Nuker.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Intrinsics.areEqual(BlockExtensionKt.getBlockById(INSTANCE.getBlocks()), Blocks.air)) {
            return Unit.INSTANCE;
        }
        Iterator<BlockPos> iterator2 = attackedBlocks.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator<BlockPos> iterator3 = iterator2;
        while (iterator3.hasNext()) {
            BlockPos pos;
            Intrinsics.checkNotNullExpressionValue(iterator3.next(), "next(...)");
            if (INSTANCE.getBlockProgress()) {
                RenderUtils.drawBlockDamageText(pos, currentDamage, INSTANCE.getFont(), INSTANCE.getFontShadow(), INSTANCE.getColor().getRGB(), INSTANCE.getScale());
            }
            Color color = Color.RED;
            Intrinsics.checkNotNullExpressionValue(color, "RED");
            RenderUtils.INSTANCE.drawBlockBox(pos, color, true);
        }
        if (!INSTANCE.getLayer()) {
            BlockPos safePos = new BlockPos(player).down();
            Intrinsics.checkNotNull(safePos);
            Block safeBlock = BlockExtensionKt.getBlock(safePos);
            if (safeBlock != null && INSTANCE.validBlock(safeBlock)) {
                Color color = Color.GREEN;
                Intrinsics.checkNotNullExpressionValue(color, "GREEN");
                RenderUtils.INSTANCE.drawBlockBox(safePos, color, true);
            }
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Nuker.class, "allBlocks", "getAllBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "blocks", "getBlocks()I", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "radius", "getRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "throughWalls", "getThroughWalls()Z", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "priority", "getPriority()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "layer", "getLayer()Z", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "hitDelay", "getHitDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "nuke", "getNuke()I", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "nukeDelay", "getNukeDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "blockProgress", "getBlockProgress()Z", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "fontShadow", "getFontShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Nuker.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Nuker();
        allBlocks$delegate = Configurable.boolean$default(INSTANCE, "AllBlocks", true, null, 4, null);
        blocks$delegate = INSTANCE.block("Block", 1, Nuker::blocks_delegate$lambda$0);
        radius$delegate = Configurable.float$default(INSTANCE, "Radius", 5.2f, RangesKt.rangeTo(1.0f, 6.0f), null, null, 24, null);
        throughWalls$delegate = Configurable.boolean$default(INSTANCE, "ThroughWalls", false, null, 4, null);
        object = new String[]{"Distance", "Hardness", "LightOpacity"};
        priority$delegate = Configurable.choices$default(INSTANCE, "Priority", (String[])object, "Distance", null, 8, null);
        Object $this$options_u24lambda_u241 = object = new RotationSettings(INSTANCE, null, null, 6, null);
        boolean bl = false;
        ((RotationSettings)$this$options_u24lambda_u241).setImmediate(true);
        Value.excludeWithState$default(((RotationSettings)$this$options_u24lambda_u241).getResetTicksValue(), null, 1, null);
        ((RotationSettings)$this$options_u24lambda_u241).withoutKeepRotation();
        options = object;
        layer$delegate = Configurable.boolean$default(INSTANCE, "Layer", false, null, 4, null);
        hitDelay$delegate = Configurable.int$default(INSTANCE, "HitDelay", 4, new IntRange(0, 20), null, null, 24, null);
        nuke$delegate = Configurable.int$default(INSTANCE, "Nuke", 1, new IntRange(1, 20), null, null, 24, null);
        nukeDelay$delegate = Configurable.int$default(INSTANCE, "NukeDelay", 1, new IntRange(1, 20), null, null, 24, null);
        blockProgress$delegate = Configurable.boolean$default(INSTANCE, "BlockProgress", true, null, 4, null).subjective();
        scale$delegate = Configurable.float$default(INSTANCE, "Scale", 2.0f, RangesKt.rangeTo(1.0f, 6.0f), null, Nuker::scale_delegate$lambda$2, 8, null).subjective();
        font$delegate = INSTANCE.font("Font", Fonts.INSTANCE.getFontProductSans45(), Nuker::font_delegate$lambda$3).subjective();
        fontShadow$delegate = INSTANCE.boolean("Shadow", true, Nuker::fontShadow_delegate$lambda$4).subjective();
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(200, 100, 0), false, Nuker::color_delegate$lambda$5, 4, null).subjective();
        attackedBlocks = new HashSet();
        nukeTimer = new TickTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Nuker::onUpdate$lambda$11;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Nuker::onRender3D$lambda$12;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

