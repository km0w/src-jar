/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.features.module.modules.player.Blink;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.client.PacketUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\\B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010U\u001a\u00020OH\u0016J\u0010\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020AH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001d\u0010\u0010R\u001b\u0010\u001f\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b \u0010\u0010R\u001b\u0010\"\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0012\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u000e\u0010+\u001a\u00020,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b1\u00102\u001a\u0004\b/\u00100R\u001c\u00103\u001a\u0004\u0018\u000104X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u000e\u00109\u001a\u00020:X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010CR&\u0010D\u001a\u001a\u0012\u0004\u0012\u00020F\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020H0G0EX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020.0JX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010KR\u000e\u0010L\u001a\u00020MX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010N\u001a\u00020O\u00a2\u0006\n\n\u0002\u0010R\u001a\u0004\bP\u0010QR\u0013\u0010S\u001a\u00020O\u00a2\u0006\n\n\u0002\u0010R\u001a\u0004\bT\u0010QR\u0013\u0010V\u001a\u00020O\u00a2\u0006\n\n\u0002\u0010R\u001a\u0004\bW\u0010QR\u0013\u0010X\u001a\u00020O\u00a2\u0006\n\n\u0002\u0010R\u001a\u0004\bY\u0010Q\u00a8\u0006]"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/ChestAura;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "chest", "", "getChest", "()Z", "chest$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "enderChest", "getEnderChest", "enderChest$delegate", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/Value;", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "throughWalls", "getThroughWalls", "throughWalls$delegate", "wallsRange", "getWallsRange", "wallsRange$delegate", "minDistanceFromOpponent", "getMinDistanceFromOpponent", "minDistanceFromOpponent$delegate", "visualSwing", "getVisualSwing", "visualSwing$delegate", "ignoreLooted", "getIgnoreLooted", "ignoreLooted$delegate", "detectRefill", "getDetectRefill", "detectRefill$delegate", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "openInfo", "", "getOpenInfo", "()Ljava/lang/String;", "openInfo$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "tileTarget", "Lnet/ccbluex/avocado/features/module/modules/world/ChestAura$TileTarget;", "getTileTarget", "()Lnet/ccbluex/avocado/features/module/modules/world/ChestAura$TileTarget;", "setTileTarget", "(Lnet/ccbluex/avocado/features/module/modules/world/ChestAura$TileTarget;)V", "timer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "searchRadiusSq", "rangeSq", "wallsRangeSq", "minDistanceFromOpponentSq", "clickedTileEntities", "", "Lnet/minecraft/tileentity/TileEntity;", "getClickedTileEntities", "()Ljava/util/Set;", "chestOpenMap", "", "Lnet/minecraft/util/BlockPos;", "Lkotlin/Pair;", "", "refillSubstrings", "", "[Ljava/lang/String;", "decimalFormat", "Ljava/text/DecimalFormat;", "onRotationUpdate", "", "getOnRotationUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onWorld", "getOnWorld", "onDisable", "onPacket", "getOnPacket", "onTick", "getOnTick", "shouldClickTileEntity", "entity", "TileTarget", "Avocado"})
@SourceDebugExtension(value={"SMAP\nChestAura.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChestAura.kt\nnet/ccbluex/avocado/features/module/modules/world/ChestAura\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,324:1\n1755#2,3:325\n1611#2,9:331\n1863#2:340\n1864#2:342\n1620#2:343\n1053#2:344\n295#2,2:345\n607#3:328\n183#3,2:329\n1#4:341\n1#4:347\n22#5,7:348\n22#5,7:355\n22#5,7:362\n22#5,7:369\n*S KotlinDebug\n*F\n+ 1 ChestAura.kt\nnet/ccbluex/avocado/features/module/modules/world/ChestAura\n*L\n112#1:325,3\n208#1:331,9\n208#1:340\n208#1:342\n208#1:343\n213#1:344\n216#1:345,2\n138#1:328\n140#1:329,2\n208#1:341\n105#1:348,7\n161#1:355,7\n170#1:362,7\n272#1:369,7\n*E\n"})
public final class ChestAura
extends Module {
    @NotNull
    public static final ChestAura INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue chest$delegate;
    @NotNull
    private static final BoolValue enderChest$delegate;
    @NotNull
    private static final Value range$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final BoolValue throughWalls$delegate;
    @NotNull
    private static final Value wallsRange$delegate;
    @NotNull
    private static final Value minDistanceFromOpponent$delegate;
    @NotNull
    private static final Value visualSwing$delegate;
    @NotNull
    private static final BoolValue ignoreLooted$delegate;
    @NotNull
    private static final BoolValue detectRefill$delegate;
    @NotNull
    private static final RotationSettings options;
    @NotNull
    private static final ListValue openInfo$delegate;
    @Nullable
    private static TileTarget tileTarget;
    @NotNull
    private static final MSTimer timer;
    private static float searchRadiusSq;
    private static float rangeSq;
    private static float wallsRangeSq;
    private static float minDistanceFromOpponentSq;
    @NotNull
    private static final Set<TileEntity> clickedTileEntities;
    @NotNull
    private static final Map<BlockPos, Pair<Integer, Long>> chestOpenMap;
    @NotNull
    private static final String[] refillSubstrings;
    @NotNull
    private static final DecimalFormat decimalFormat;
    @NotNull
    private static final Unit onRotationUpdate;
    @NotNull
    private static final Unit onWorld;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onTick;

    private ChestAura() {
        super("ChestAura", Category.WORLD, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getChest() {
        return (Boolean)chest$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getEnderChest() {
        return (Boolean)enderChest$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final boolean getThroughWalls() {
        return (Boolean)throughWalls$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final float getWallsRange() {
        return ((Number)wallsRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final float getMinDistanceFromOpponent() {
        return ((Number)minDistanceFromOpponent$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final boolean getVisualSwing() {
        return (Boolean)visualSwing$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7]);
    }

    private final boolean getIgnoreLooted() {
        return (Boolean)ignoreLooted$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final boolean getDetectRefill() {
        return (Boolean)detectRefill$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final String getOpenInfo() {
        return (String)openInfo$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10]);
    }

    @Nullable
    public final TileTarget getTileTarget() {
        return tileTarget;
    }

    public final void setTileTarget(@Nullable TileTarget tileTarget) {
        ChestAura.tileTarget = tileTarget;
    }

    @NotNull
    public final Set<TileEntity> getClickedTileEntities() {
        return clickedTileEntities;
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @Override
    public void onDisable() {
        clickedTileEntities.clear();
        chestOpenMap.clear();
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean shouldClickTileEntity(TileEntity entity) {
        if (clickedTileEntities.contains(entity)) {
            return false;
        }
        TileEntity tileEntity = entity;
        if (tileEntity instanceof TileEntityChest) {
            if (!this.getChest()) {
                return false;
            }
            BlockPos blockPos = ((TileEntityChest)entity).getPos();
            Intrinsics.checkNotNullExpressionValue(blockPos, "getPos(...)");
            Block block = BlockExtensionKt.getBlock(blockPos);
            if (!(block instanceof BlockChest)) {
                return false;
            }
            if (((BlockChest)block).getLockableContainer(this.getMc().theWorld, ((TileEntityChest)entity).getPos()) == null) return false;
            return true;
        }
        if (!(tileEntity instanceof TileEntityEnderChest)) return false;
        if (!this.getEnderChest()) return false;
        BlockPos blockPos = ((TileEntityEnderChest)entity).getPos().up();
        Intrinsics.checkNotNullExpressionValue(blockPos, "up(...)");
        Block block = BlockExtensionKt.getBlock(blockPos);
        if (block == null) return true;
        if (!block.isNormalCube()) return true;
        return false;
    }

    private static final Unit range_delegate$lambda$0(float value) {
        rangeSq = (float)Math.pow(value, 2);
        searchRadiusSq = (float)Math.pow(value + 1.0f, 2);
        return Unit.INSTANCE;
    }

    private static final boolean wallsRange_delegate$lambda$1() {
        return INSTANCE.getThroughWalls();
    }

    private static final float wallsRange_delegate$lambda$2(float f, float f2) {
        return RangesKt.coerceAtMost(f2, INSTANCE.getRange());
    }

    private static final Unit wallsRange_delegate$lambda$3(float value) {
        wallsRangeSq = (float)Math.pow(value, 2);
        return Unit.INSTANCE;
    }

    private static final Unit minDistanceFromOpponent_delegate$lambda$4(float value) {
        minDistanceFromOpponentSq = (float)Math.pow(value, 2);
        return Unit.INSTANCE;
    }

    private static final boolean onRotationUpdate$lambda$12$lambda$6(double $eyeX, double $eyeY, double $eyeZ, TileEntity it) {
        Intrinsics.checkNotNull(it);
        return INSTANCE.shouldClickTileEntity(it) && it.getPos().distanceSqToCenter($eyeX, $eyeY, $eyeZ) <= (double)searchRadiusSq;
    }

    private static final TileTarget onRotationUpdate$lambda$12$lambda$8$lambda$7(Vec3 $eyes, TileEntity $entity, Vec3 point) {
        TileTarget tileTarget;
        Intrinsics.checkNotNullParameter(point, "point");
        double distanceSq = point.squareDistanceTo($eyes);
        if (distanceSq <= (double)rangeSq) {
            Intrinsics.checkNotNull($entity);
            tileTarget = new TileTarget(point, $entity, distanceSq);
        } else {
            tileTarget = null;
        }
        return tileTarget;
    }

    private static final Sequence onRotationUpdate$lambda$12$lambda$8(Vec3 $eyes, TileEntity entity) {
        AxisAlignedBB box = entity.getBlockType().getSelectedBoundingBox(ChestAura.INSTANCE.getMc().theWorld, entity.getPos());
        Vec3[] vec3Array = new Vec3[1];
        Intrinsics.checkNotNull(box);
        vec3Array[0] = PlayerExtensionKt.getNearestPointBB($eyes, box);
        return SequencesKt.mapNotNull(SequencesKt.plus(SequencesKt.sequenceOf(vec3Array), MathExtensionsKt.getPointSequence(box, 0.1)), arg_0 -> ChestAura.onRotationUpdate$lambda$12$lambda$8$lambda$7($eyes, entity, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onRotationUpdate$lambda$12(RotationUpdateEvent it) {
        block16: {
            Object v5;
            block15: {
                void $this$firstOrNull$iv;
                Sequence $this$sortedBy$iv;
                boolean bl;
                EntityPlayerSP thePlayer;
                block14: {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (Blink.INSTANCE.handleEvents() || KillAura.INSTANCE.isBlockingChestAura() || !timer.hasTimePassed(INSTANCE.getDelay())) {
                        return Unit.INSTANCE;
                    }
                    EntityPlayerSP entityPlayerSP = ChestAura.INSTANCE.getMc().thePlayer;
                    if (entityPlayerSP == null) {
                        return Unit.INSTANCE;
                    }
                    thePlayer = entityPlayerSP;
                    List list = ChestAura.INSTANCE.getMc().theWorld.loadedEntityList;
                    Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
                    Iterable $this$any$iv = list;
                    boolean $i$f$any = false;
                    if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                        bl = false;
                    } else {
                        for (Object element$iv : $this$any$iv) {
                            Entity it2 = (Entity)element$iv;
                            boolean bl2 = false;
                            if (!(EntityUtils.INSTANCE.isSelected(it2, true) && thePlayer.getDistanceSqToEntity(it2) < (double)minDistanceFromOpponentSq)) continue;
                            bl = true;
                            break block14;
                        }
                        bl = false;
                    }
                }
                if (bl) {
                    return Unit.INSTANCE;
                }
                if (InventoryUtils.INSTANCE.getServerOpenContainer()) {
                    if (tileTarget != null) {
                        timer.reset();
                        return Unit.INSTANCE;
                    }
                }
                Vec3 eyes = PlayerExtensionKt.getEyes(thePlayer);
                double eyeX = MathExtensionsKt.component1(eyes);
                double eyeY = MathExtensionsKt.component2(eyes);
                double eyeZ = MathExtensionsKt.component3(eyes);
                List list = ChestAura.INSTANCE.getMc().theWorld.tickableTileEntities;
                Intrinsics.checkNotNullExpressionValue(list, "tickableTileEntities");
                Sequence sequence2 = SequencesKt.flatMap(SequencesKt.filter(CollectionsKt.asSequence(list), arg_0 -> ChestAura.onRotationUpdate$lambda$12$lambda$6(eyeX, eyeY, eyeZ, arg_0)), arg_0 -> ChestAura.onRotationUpdate$lambda$12$lambda$8(eyes, arg_0));
                boolean $i$f$sortedBy = false;
                $this$sortedBy$iv = SequencesKt.sortedWith($this$sortedBy$iv, new Comparator(){

                    public final int compare(T a2, T b2) {
                        TileTarget it = (TileTarget)a2;
                        boolean bl = false;
                        Comparable comparable = Double.valueOf(it.getDistanceSq());
                        it = (TileTarget)b2;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues(comparable2, it.getDistanceSq());
                    }
                });
                boolean $i$f$firstOrNull = false;
                for (Object element$iv : $this$firstOrNull$iv) {
                    boolean bl3;
                    TileTarget tileTarget = (TileTarget)element$iv;
                    boolean bl4 = false;
                    Vec3 vec = tileTarget.component1();
                    TileEntity entity = tileTarget.component2();
                    if (INSTANCE.getThroughWalls() && INSTANCE.getWallsRange() >= INSTANCE.getRange()) {
                        bl3 = true;
                    } else if (ChestAura.INSTANCE.getMc().theWorld.rayTraceBlocks(eyes, vec) == null) {
                        bl3 = false;
                    } else {
                        MovingObjectPosition result2;
                        double distanceSq = result2.hitVec.squareDistanceTo(eyes);
                        bl3 = !Intrinsics.areEqual(result2.getBlockPos(), entity.getPos()) ? INSTANCE.getThroughWalls() && distanceSq <= (double)wallsRangeSq : distanceSq <= (double)rangeSq;
                    }
                    if (!bl3) continue;
                    v5 = element$iv;
                    break block15;
                }
                v5 = null;
            }
            TileTarget tileTarget = v5;
            if (tileTarget == null) break block16;
            TileTarget it3 = tileTarget;
            boolean bl = false;
            ChestAura.tileTarget = it3;
            if (options.getRotationsActive()) {
                RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, RotationUtils.toRotation$default(RotationUtils.INSTANCE, it3.getClickPoint(), false, null, 6, null), options, 0, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$13(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.onDisable();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onPacket$lambda$17(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S29PacketSoundEffect) {
            if (!Intrinsics.areEqual(((S29PacketSoundEffect)packet).getSoundName(), "random.chestopen")) {
                return Unit.INSTANCE;
            }
            TileEntity tileEntity = ChestAura.INSTANCE.getMc().theWorld.getTileEntity(new BlockPos(((S29PacketSoundEffect)packet).getX(), ((S29PacketSoundEffect)packet).getY(), ((S29PacketSoundEffect)packet).getZ()));
            if (tileEntity == null) {
                return Unit.INSTANCE;
            }
            TileEntity entity = tileEntity;
            ((Collection)clickedTileEntities).add(entity);
        } else if (packet instanceof S24PacketBlockAction) {
            if (!INSTANCE.getIgnoreLooted() || !(((S24PacketBlockAction)packet).getBlockType() instanceof BlockChest) && !(((S24PacketBlockAction)packet).getBlockType() instanceof BlockEnderChest)) {
                return Unit.INSTANCE;
            }
            BlockPos packetBlockPos = ((S24PacketBlockAction)packet).getBlockPosition();
            ((Collection)clickedTileEntities).add(ChestAura.INSTANCE.getMc().theWorld.getTileEntity(packetBlockPos));
            if (!Intrinsics.areEqual(INSTANCE.getOpenInfo(), "Off")) {
                Object object;
                String timeTakenMsg;
                Pair<Integer, Long> pair = chestOpenMap.get(packetBlockPos);
                if (pair == null) {
                    pair = TuplesKt.to(null, null);
                }
                Pair<Integer, Long> pair2 = pair;
                Integer prevState = pair2.component1();
                Long prevTime = pair2.component2();
                Integer n = prevState;
                int n2 = ((S24PacketBlockAction)packet).getData2();
                if (n != null && n == n2) {
                    return Unit.INSTANCE;
                }
                if (((S24PacketBlockAction)packet).getData2() == 0) {
                    Integer n3 = prevState;
                    n2 = 1;
                    if (n3 == null || n3 != n2) {
                        return Unit.INSTANCE;
                    }
                }
                EntityPlayer player = null;
                String distance = null;
                Object object2 = tileTarget;
                if (!Intrinsics.areEqual(packetBlockPos, object2 != null && (object2 = ((TileTarget)object2).getEntity()) != null ? ((TileEntity)object2).getPos() : null)) {
                    Pair pair3;
                    Object v7;
                    List nearPlayers;
                    block27: {
                        void $this$sortedBy$iv;
                        void $this$mapNotNullTo$iv$iv;
                        Iterable $this$mapNotNull$iv;
                        List list = ChestAura.INSTANCE.getMc().theWorld.playerEntities;
                        if (list == null) {
                            return Unit.INSTANCE;
                        }
                        Iterable iterable = list;
                        boolean $i$f$mapNotNull = false;
                        void var11_14 = $this$mapNotNull$iv;
                        Collection destination$iv$iv = new ArrayList();
                        boolean $i$f$mapNotNullTo = false;
                        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                        boolean $i$f$forEach = false;
                        Iterator iterator2 = $this$forEach$iv$iv$iv.iterator();
                        while (iterator2.hasNext()) {
                            Pair<EntityPlayer, Double> it$iv$iv;
                            Object element$iv$iv$iv;
                            Object element$iv$iv = element$iv$iv$iv = iterator2.next();
                            boolean bl = false;
                            EntityPlayer it = (EntityPlayer)element$iv$iv;
                            boolean bl2 = false;
                            double distanceSq = it.getDistanceSqToCenter(packetBlockPos);
                            if ((distanceSq <= 36.0 ? TuplesKt.to(it, distanceSq) : null) == null) continue;
                            it$iv$iv = it$iv$iv;
                            boolean bl3 = false;
                            destination$iv$iv.add(it$iv$iv);
                        }
                        $this$mapNotNull$iv = (List)destination$iv$iv;
                        boolean $i$f$sortedBy = false;
                        nearPlayers = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(){

                            public final int compare(T a2, T b2) {
                                Pair it = (Pair)a2;
                                boolean bl = false;
                                Comparable comparable = (Double)it.getSecond();
                                it = (Pair)b2;
                                Comparable comparable2 = comparable;
                                bl = false;
                                return ComparisonsKt.compareValues(comparable2, (Comparable)((Double)it.getSecond()));
                            }
                        });
                        Iterable $this$firstOrNull$iv = nearPlayers;
                        boolean $i$f$firstOrNull = false;
                        for (Object element$iv : $this$firstOrNull$iv) {
                            Pair pair4 = (Pair)element$iv;
                            boolean bl = false;
                            EntityPlayer player2 = (EntityPlayer)pair4.component1();
                            MovingObjectPosition movingObjectPosition = player2.rayTrace(5.0, 1.0f);
                            if (!Intrinsics.areEqual(movingObjectPosition != null ? movingObjectPosition.getBlockPos() : null, packetBlockPos)) continue;
                            v7 = element$iv;
                            break block27;
                        }
                        v7 = null;
                    }
                    if ((pair3 = (Pair)v7) == null) {
                        pair3 = (Pair)CollectionsKt.first(nearPlayers);
                    }
                    player = (EntityPlayer)pair3.getFirst();
                    TileEntity entity = ChestAura.INSTANCE.getMc().theWorld.getTileEntity(packetBlockPos);
                    AxisAlignedBB box = entity.getBlockType().getSelectedBoundingBox(ChestAura.INSTANCE.getMc().theWorld, packetBlockPos);
                    Entity entity2 = player;
                    Intrinsics.checkNotNull(box);
                    distance = decimalFormat.format(PlayerExtensionKt.getDistanceToBox(entity2, box));
                } else {
                    player = ChestAura.INSTANCE.getMc().thePlayer;
                    TileTarget tileTarget = ChestAura.tileTarget;
                    Intrinsics.checkNotNull(tileTarget);
                    distance = decimalFormat.format(Math.sqrt(tileTarget.getDistanceSq()));
                }
                if (Intrinsics.areEqual(player, ChestAura.INSTANCE.getMc().thePlayer) ? Intrinsics.areEqual(INSTANCE.getOpenInfo(), "Other") : Intrinsics.areEqual(INSTANCE.getOpenInfo(), "Self")) {
                    return Unit.INSTANCE;
                }
                String actionMsg = ((S24PacketBlockAction)packet).getData2() == 1 ? "\u00a7a\u00a7lOpened\u00a73" : "\u00a7c\u00a7lClosed\u00a73";
                String string = timeTakenMsg = ((S24PacketBlockAction)packet).getData2() == 0 && prevTime != null ? ", took \u00a7b" + decimalFormat.format((double)(System.currentTimeMillis() - prevTime) / 1000.0) + " s\u00a73" : "";
                if (Intrinsics.areEqual(player, ChestAura.INSTANCE.getMc().thePlayer)) {
                    object = actionMsg;
                } else {
                    String string2 = player.getName();
                    String string3 = actionMsg.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
                    object = "\u00a7b" + string2 + " \u00a73" + string3;
                }
                String playerMsg = object;
                ClientUtilsKt.chat("\u00a78[\u00a79\u00a7lChestAura\u00a78] " + playerMsg + " chest from \u00a7b" + distance + " m\u00a73" + timeTakenMsg + ".");
                chestOpenMap.put(packetBlockPos, TuplesKt.to(((S24PacketBlockAction)packet).getData2(), System.currentTimeMillis()));
            }
        } else if (packet instanceof S45PacketTitle) {
            if (!INSTANCE.getDetectRefill()) {
                return Unit.INSTANCE;
            }
            IChatComponent iChatComponent = ((S45PacketTitle)packet).getMessage();
            if (StringUtils.INSTANCE.contains(iChatComponent != null ? iChatComponent.getUnformattedText() : null, refillSubstrings)) {
                clickedTileEntities.clear();
            }
        } else if (packet instanceof S0EPacketSpawnObject && INSTANCE.getIgnoreLooted() && ((S0EPacketSpawnObject)packet).getType() == 78) {
            TileEntity entity = ChestAura.INSTANCE.getMc().theWorld.getTileEntity(new BlockPos(PacketUtilsKt.getRealX((S0EPacketSpawnObject)packet), PacketUtilsKt.getRealY((S0EPacketSpawnObject)packet) + 2.0, PacketUtilsKt.getRealZ((S0EPacketSpawnObject)packet)));
            if (!(entity instanceof TileEntityChest) && !(entity instanceof TileEntityEnderChest)) {
                return Unit.INSTANCE;
            }
            ((Collection)clickedTileEntities).add(entity);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$21(GameTickEvent it) {
        block14: {
            MovingObjectPosition movingObjectPosition;
            MovingObjectPosition invisibleResult;
            MovingObjectPosition movingObjectPosition2;
            double distance;
            Rotation rotationToUse;
            Intrinsics.checkNotNullParameter(it, "it");
            EntityPlayerSP entityPlayerSP = ChestAura.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return Unit.INSTANCE;
            }
            EntityPlayerSP player = entityPlayerSP;
            TileTarget tileTarget = ChestAura.tileTarget;
            if (tileTarget == null) {
                return Unit.INSTANCE;
            }
            TileTarget target = tileTarget;
            if (options.getRotationsActive()) {
                v2 = RotationUtils.INSTANCE.getCurrentRotation();
                if (v2 == null) {
                    return Unit.INSTANCE;
                }
            } else {
                v2 = rotationToUse = RotationUtils.toRotation$default(RotationUtils.INSTANCE, target.getClickPoint(), false, null, 6, null);
            }
            if (!((distance = Math.sqrt(target.getDistanceSq())) <= (double)INSTANCE.getRange())) break block14;
            BlockPos pos = target.getEntity().getPos();
            Vec3 rotationVec = MathExtensionsKt.times(RotationUtils.INSTANCE.getVectorForRotation(rotationToUse), ChestAura.INSTANCE.getMc().playerController.getBlockReachDistance());
            Intrinsics.checkNotNull(pos);
            MovingObjectPosition movingObjectPosition3 = RotationUtils.performRayTrace$default(RotationUtils.INSTANCE, pos, rotationVec, null, 4, null);
            if (movingObjectPosition3 != null) {
                MovingObjectPosition movingObjectPosition4;
                MovingObjectPosition it2 = movingObjectPosition4 = movingObjectPosition3;
                boolean bl = false;
                movingObjectPosition2 = Intrinsics.areEqual(it2.getBlockPos(), pos) ? movingObjectPosition4 : null;
            } else {
                movingObjectPosition2 = null;
            }
            MovingObjectPosition visibleResult = movingObjectPosition2;
            MovingObjectPosition movingObjectPosition5 = RotationUtils.performRaytrace$default(RotationUtils.INSTANCE, pos, rotationToUse, 0.0f, 4, null);
            if (movingObjectPosition5 != null) {
                MovingObjectPosition movingObjectPosition6;
                MovingObjectPosition it3 = movingObjectPosition6 = movingObjectPosition5;
                boolean bl = false;
                v6 = Intrinsics.areEqual(it3.getBlockPos(), pos) ? movingObjectPosition6 : null;
            } else {
                v6 = invisibleResult = null;
            }
            if ((movingObjectPosition = visibleResult) == null) {
                movingObjectPosition = invisibleResult;
            }
            if (movingObjectPosition != null) {
                MovingObjectPosition $this$onTick_u24lambda_u2421_u24lambda_u2420 = movingObjectPosition;
                boolean bl = false;
                BlockPos blockPos = $this$onTick_u24lambda_u2421_u24lambda_u2420.getBlockPos();
                Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
                EnumFacing enumFacing = $this$onTick_u24lambda_u2421_u24lambda_u2420.sideHit;
                Intrinsics.checkNotNullExpressionValue(enumFacing, "sideHit");
                Vec3 vec3 = $this$onTick_u24lambda_u2421_u24lambda_u2420.hitVec;
                Intrinsics.checkNotNullExpressionValue(vec3, "hitVec");
                if (PlayerExtensionKt.onPlayerRightClick$default(player, blockPos, enumFacing, vec3, null, 8, null)) {
                    if (INSTANCE.getVisualSwing()) {
                        player.swingItem();
                    } else {
                        PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
                    }
                    timer.reset();
                }
            }
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ChestAura.class, "chest", "getChest()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "enderChest", "getEnderChest()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "throughWalls", "getThroughWalls()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "wallsRange", "getWallsRange()F", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "minDistanceFromOpponent", "getMinDistanceFromOpponent()F", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "visualSwing", "getVisualSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "ignoreLooted", "getIgnoreLooted()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "detectRefill", "getDetectRefill()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestAura.class, "openInfo", "getOpenInfo()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new ChestAura();
        chest$delegate = Configurable.boolean$default(INSTANCE, "Chest", true, null, 4, null);
        enderChest$delegate = Configurable.boolean$default(INSTANCE, "EnderChest", false, null, 4, null);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 5.0f, RangesKt.rangeTo(1.0f, 5.0f), null, null, 24, null).onChanged(ChestAura::range_delegate$lambda$0);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 200, new IntRange(50, 500), null, null, 24, null);
        throughWalls$delegate = Configurable.boolean$default(INSTANCE, "ThroughWalls", true, null, 4, null);
        wallsRange$delegate = Configurable.float$default(INSTANCE, "ThroughWallsRange", 3.0f, RangesKt.rangeTo(1.0f, 5.0f), null, ChestAura::wallsRange_delegate$lambda$1, 8, null).onChange(ChestAura::wallsRange_delegate$lambda$2).onChanged(ChestAura::wallsRange_delegate$lambda$3);
        minDistanceFromOpponent$delegate = Configurable.float$default(INSTANCE, "MinDistanceFromOpponent", 10.0f, RangesKt.rangeTo(0.0f, 30.0f), null, null, 24, null).onChanged(ChestAura::minDistanceFromOpponent_delegate$lambda$4);
        visualSwing$delegate = Configurable.boolean$default(INSTANCE, "VisualSwing", true, null, 4, null).subjective();
        ignoreLooted$delegate = Configurable.boolean$default(INSTANCE, "IgnoreLootedChests", true, null, 4, null);
        detectRefill$delegate = Configurable.boolean$default(INSTANCE, "DetectChestRefill", true, null, 4, null);
        options = new RotationSettings(INSTANCE, null, null, 6, null).withoutKeepRotation();
        object = new String[]{"Off", "Self", "Other", "Everyone"};
        openInfo$delegate = Configurable.choices$default(INSTANCE, "OpenInfo", (String[])object, "Off", null, 8, null);
        timer = new MSTimer();
        clickedTileEntities = new LinkedHashSet();
        chestOpenMap = new LinkedHashMap();
        object = new String[]{"refill", "reabastecidos"};
        refillSubstrings = object;
        decimalFormat = new DecimalFormat("##0.00", new DecimalFormatSymbols(Locale.ENGLISH));
        object = INSTANCE;
        Function1<Event, Unit> action$iv = ChestAura::onRotationUpdate$lambda$12;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ChestAura::onWorld$lambda$13;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ChestAura::onPacket$lambda$17;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ChestAura::onTick$lambda$21;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/ChestAura$TileTarget;", "", "clickPoint", "Lnet/minecraft/util/Vec3;", "entity", "Lnet/minecraft/tileentity/TileEntity;", "distanceSq", "", "<init>", "(Lnet/minecraft/util/Vec3;Lnet/minecraft/tileentity/TileEntity;D)V", "getClickPoint", "()Lnet/minecraft/util/Vec3;", "getEntity", "()Lnet/minecraft/tileentity/TileEntity;", "getDistanceSq", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
    public static final class TileTarget {
        @NotNull
        private final Vec3 clickPoint;
        @NotNull
        private final TileEntity entity;
        private final double distanceSq;

        public TileTarget(@NotNull Vec3 clickPoint, @NotNull TileEntity entity, double distanceSq) {
            Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
            Intrinsics.checkNotNullParameter(entity, "entity");
            this.clickPoint = clickPoint;
            this.entity = entity;
            this.distanceSq = distanceSq;
        }

        @NotNull
        public final Vec3 getClickPoint() {
            return this.clickPoint;
        }

        @NotNull
        public final TileEntity getEntity() {
            return this.entity;
        }

        public final double getDistanceSq() {
            return this.distanceSq;
        }

        @NotNull
        public final Vec3 component1() {
            return this.clickPoint;
        }

        @NotNull
        public final TileEntity component2() {
            return this.entity;
        }

        public final double component3() {
            return this.distanceSq;
        }

        @NotNull
        public final TileTarget copy(@NotNull Vec3 clickPoint, @NotNull TileEntity entity, double distanceSq) {
            Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
            Intrinsics.checkNotNullParameter(entity, "entity");
            return new TileTarget(clickPoint, entity, distanceSq);
        }

        public static /* synthetic */ TileTarget copy$default(TileTarget tileTarget, Vec3 vec3, TileEntity tileEntity, double d2, int n, Object object) {
            if ((n & 1) != 0) {
                vec3 = tileTarget.clickPoint;
            }
            if ((n & 2) != 0) {
                tileEntity = tileTarget.entity;
            }
            if ((n & 4) != 0) {
                d2 = tileTarget.distanceSq;
            }
            return tileTarget.copy(vec3, tileEntity, d2);
        }

        @NotNull
        public String toString() {
            return "TileTarget(clickPoint=" + this.clickPoint + ", entity=" + this.entity + ", distanceSq=" + this.distanceSq + ")";
        }

        public int hashCode() {
            int result2 = this.clickPoint.hashCode();
            result2 = result2 * 31 + this.entity.hashCode();
            result2 = result2 * 31 + Double.hashCode(this.distanceSq);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TileTarget)) {
                return false;
            }
            TileTarget tileTarget = (TileTarget)other;
            if (!Intrinsics.areEqual(this.clickPoint, tileTarget.clickPoint)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.entity, tileTarget.entity)) {
                return false;
            }
            return Double.compare(this.distanceSq, tileTarget.distanceSq) == 0;
        }
    }
}

