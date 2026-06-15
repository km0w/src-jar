/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

import java.awt.Color;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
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
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.rotation.VecRotation;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020\u0005H\u0016J\u0010\u0010h\u001a\u00020\u00052\u0006\u0010i\u001a\u00020LH\u0002J\u0012\u0010n\u001a\u0004\u0018\u00010L2\u0006\u0010o\u001a\u00020\u000bH\u0002J\u0010\u0010p\u001a\u00020\u00052\u0006\u0010q\u001a\u00020LH\u0002J\u0010\u0010r\u001a\u00020`2\u0006\u0010i\u001a\u00020LH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001d\u0010\u0013R\u001b\u0010\u001f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b&\u0010\rR\u001b\u0010)\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010\t\u001a\u0004\b*\u0010\u0007R\u001b\u0010,\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b.\u0010\t\u001a\u0004\b-\u0010\u0007R\u000e\u0010/\u001a\u000200X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u00101\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u00104\u001a\u0004\b2\u0010\u0007R\u001b\u00105\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b7\u00104\u001a\u0004\b6\u0010\u0019R\u001b\u00108\u001a\u0002098BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u00104\u001a\u0004\b:\u0010;R\u001b\u0010=\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u00104\u001a\u0004\b>\u0010\u0007R\u001b\u0010@\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u00104\u001a\u0004\bB\u0010CR\u001b\u0010E\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bG\u0010\t\u001a\u0004\bF\u0010\u0007R\u001b\u0010H\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bJ\u0010(\u001a\u0004\bI\u0010\rR\"\u0010M\u001a\u0004\u0018\u00010L2\b\u0010K\u001a\u0004\u0018\u00010L@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0010\u0010P\u001a\u0004\u0018\u00010LX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010LX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020VX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010W\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0019\"\u0004\bY\u0010ZR\u001a\u0010[\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0007\"\u0004\b\\\u0010]R\u000e\u0010^\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010b\u001a\u00020`\u00a2\u0006\n\n\u0002\u0010e\u001a\u0004\bc\u0010dR\u0013\u0010f\u001a\u00020`\u00a2\u0006\n\n\u0002\u0010e\u001a\u0004\bg\u0010dR\u0013\u0010j\u001a\u00020`\u00a2\u0006\n\n\u0002\u0010e\u001a\u0004\bk\u0010dR\u0013\u0010l\u001a\u00020`\u00a2\u0006\n\n\u0002\u0010e\u001a\u0004\bm\u0010dR\u0014\u0010s\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bt\u0010\u0013\u00a8\u0006u"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/Fucker;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "hypixel", "", "getHypixel", "()Z", "hypixel$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "block", "", "getBlock", "()I", "block$delegate", "Lnet/ccbluex/avocado/config/BlockValue;", "throughWalls", "", "getThroughWalls", "()Ljava/lang/String;", "throughWalls$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "action", "getAction", "action$delegate", "surroundings", "getSurroundings", "surroundings$delegate", "instant", "getInstant", "instant$delegate", "switch", "getSwitch", "switch$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "swing", "getSwing", "swing$delegate", "noHit", "getNoHit", "noHit$delegate", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "blockProgress", "getBlockProgress", "blockProgress$delegate", "Lnet/ccbluex/avocado/config/Value;", "scale", "getScale", "scale$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "fontShadow", "getFontShadow", "fontShadow$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "ignoreOwnBed", "getIgnoreOwnBed", "ignoreOwnBed$delegate", "ownBedDist", "getOwnBedDist", "ownBedDist$delegate", "value", "Lnet/minecraft/util/BlockPos;", "pos", "getPos", "()Lnet/minecraft/util/BlockPos;", "obstructingPos", "spawnLocation", "Lnet/minecraft/util/Vec3;", "oldPos", "blockHitDelay", "switchTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "currentDamage", "getCurrentDamage", "setCurrentDamage", "(F)V", "isOwnBed", "setOwnBed", "(Z)V", "areSurroundings", "onToggle", "", "state", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRotationUpdate", "getOnRotationUpdate", "isBedNearSpawn", "currentPos", "onUpdate", "getOnUpdate", "onRender3D", "getOnRender3D", "find", "targetID", "isHittable", "blockPos", "clearTarget", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFucker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Fucker.kt\nnet/ccbluex/avocado/features/module/modules/world/Fucker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,371:1\n1863#2,2:372\n1755#2,3:375\n1#3:374\n22#4,7:378\n22#4,7:385\n22#4,7:392\n22#4,7:399\n*S KotlinDebug\n*F\n+ 1 Fucker.kt\nnet/ccbluex/avocado/features/module/modules/world/Fucker\n*L\n326#1:372,2\n350#1:375,3\n103#1:378,7\n112#1:385,7\n217#1:392,7\n295#1:399,7\n*E\n"})
public final class Fucker
extends Module {
    @NotNull
    public static final Fucker INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue hypixel$delegate;
    @NotNull
    private static final BlockValue block$delegate;
    @NotNull
    private static final ListValue throughWalls$delegate;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final ListValue action$delegate;
    @NotNull
    private static final BoolValue surroundings$delegate;
    @NotNull
    private static final BoolValue instant$delegate;
    @NotNull
    private static final IntValue switch$delegate;
    @NotNull
    private static final BoolValue swing$delegate;
    @NotNull
    private static final BoolValue noHit$delegate;
    @NotNull
    private static final RotationSettings options;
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
    private static final BoolValue ignoreOwnBed$delegate;
    @NotNull
    private static final IntValue ownBedDist$delegate;
    @Nullable
    private static BlockPos pos;
    @Nullable
    private static BlockPos obstructingPos;
    @Nullable
    private static Vec3 spawnLocation;
    @Nullable
    private static BlockPos oldPos;
    private static int blockHitDelay;
    @NotNull
    private static final MSTimer switchTimer;
    private static float currentDamage;
    private static boolean isOwnBed;
    private static boolean areSurroundings;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onRotationUpdate;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onRender3D;

    private Fucker() {
        super("Fucker", Category.WORLD, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getHypixel() {
        return (Boolean)hypixel$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final int getBlock() {
        return ((Number)block$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final String getThroughWalls() {
        return (String)throughWalls$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final String getAction() {
        return (String)action$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final boolean getSurroundings() {
        return (Boolean)surroundings$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getInstant() {
        return (Boolean)instant$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final int getSwitch() {
        return ((Number)switch$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final boolean getSwing() {
        return (Boolean)swing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    public final boolean getNoHit() {
        return (Boolean)noHit$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getBlockProgress() {
        return (Boolean)blockProgress$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10]);
    }

    private final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    private final FontRenderer getFont() {
        return (FontRenderer)font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12]);
    }

    private final boolean getFontShadow() {
        return (Boolean)fontShadow$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13]);
    }

    private final Color getColor() {
        return (Color)color$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14]);
    }

    private final boolean getIgnoreOwnBed() {
        return (Boolean)ignoreOwnBed$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[15]);
    }

    private final int getOwnBedDist() {
        return ((Number)ownBedDist$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).intValue();
    }

    @Nullable
    public final BlockPos getPos() {
        return pos;
    }

    public final float getCurrentDamage() {
        return currentDamage;
    }

    public final void setCurrentDamage(float f) {
        currentDamage = f;
    }

    public final boolean isOwnBed() {
        return isOwnBed;
    }

    public final void setOwnBed(boolean bl) {
        isOwnBed = bl;
    }

    @Override
    public void onToggle(boolean state) {
        if (pos != null && !this.getMc().thePlayer.capabilities.isCreativeMode) {
            PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK, pos, EnumFacing.DOWN), false, 2, null);
        }
        currentDamage = 0.0f;
        pos = null;
        obstructingPos = null;
        areSurroundings = false;
        isOwnBed = false;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    private final boolean isBedNearSpawn(BlockPos currentPos) {
        if (!Intrinsics.areEqual(BlockExtensionKt.getBlock(currentPos), Block.getBlockById(this.getBlock())) || spawnLocation == null) {
            return false;
        }
        Vec3 vec3 = spawnLocation;
        Intrinsics.checkNotNull(vec3);
        return vec3.squareDistanceTo(BlockExtensionKt.getCenter(currentPos)) < (double)(this.getOwnBedDist() * this.getOwnBedDist());
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private final BlockPos find(int targetID) {
        BlockPos.MutableBlockPos mutableBlockPos;
        Object object = this.getMc().thePlayer;
        if (object == null || (object = PlayerExtensionKt.getEyes((Entity)object)) == null) {
            return null;
        }
        Object eyes = object;
        double nearestBlockDistanceSq = 0.0;
        nearestBlockDistanceSq = Double.MAX_VALUE;
        BlockPos.MutableBlockPos nearestBlock = new BlockPos.MutableBlockPos();
        float rangeSq = this.getRange() * this.getRange();
        Iterable<BlockPos> $this$forEach$iv = BlockExtensionKt.getAllInBoxMutable((Vec3)eyes, (double)this.getRange() + 1.0);
        boolean $i$f$forEach = false;
        Iterator<BlockPos> iterator2 = $this$forEach$iv.iterator();
        while (iterator2.hasNext()) {
            BlockPos element$iv;
            BlockPos it = element$iv = iterator2.next();
            boolean bl = false;
            double distSq = it.distanceSqToCenter(((Vec3)eyes).xCoord, ((Vec3)eyes).yCoord, ((Vec3)eyes).zCoord);
            Block block = BlockExtensionKt.getBlock(it);
            boolean bl2 = block != null ? BlockExtensionKt.getId(block) == targetID : false;
            if (!bl2 || distSq > (double)rangeSq || distSq > nearestBlockDistanceSq || !INSTANCE.isHittable(it) && !INSTANCE.getSurroundings() && !INSTANCE.getHypixel()) continue;
            nearestBlockDistanceSq = distSq;
            BlockExtensionKt.set$default(nearestBlock, it, 0, 0, 0, 14, null);
        }
        BlockPos.MutableBlockPos it = mutableBlockPos = nearestBlock;
        boolean bl = false;
        return !(nearestBlockDistanceSq == Double.MAX_VALUE) ? mutableBlockPos : null;
    }

    private final boolean isHittable(BlockPos blockPos) {
        boolean bl;
        block8: {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return false;
            }
            EntityPlayerSP thePlayer = entityPlayerSP;
            String string = this.getThroughWalls().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            String string2 = string;
            if (Intrinsics.areEqual(string2, "raycast")) {
                Vec3 eyesPos = PlayerExtensionKt.getEyes(thePlayer);
                MovingObjectPosition movingObjectPosition = this.getMc().theWorld.rayTraceBlocks(eyesPos, BlockExtensionKt.getCenter(blockPos), false, true, false);
                bl = movingObjectPosition != null && Intrinsics.areEqual(movingObjectPosition.getBlockPos(), blockPos);
            } else if (Intrinsics.areEqual(string2, "around")) {
                Iterable $this$any$iv = EntriesMappings.entries$0;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        EnumFacing it = (EnumFacing)element$iv;
                        boolean bl2 = false;
                        BlockPos blockPos2 = blockPos.offset(it);
                        Intrinsics.checkNotNullExpressionValue(blockPos2, "offset(...)");
                        if (!(!BlockUtils.isBlockBBValid$default(BlockUtils.INSTANCE, blockPos2, null, false, false, 14, null))) continue;
                        bl = true;
                        break block8;
                    }
                    bl = false;
                }
            } else {
                bl = true;
            }
        }
        return bl;
    }

    private final void clearTarget(BlockPos currentPos) {
        if (Intrinsics.areEqual(currentPos, obstructingPos)) {
            obstructingPos = null;
        }
        if (Intrinsics.areEqual(currentPos, pos)) {
            pos = null;
        }
        areSurroundings = false;
        currentDamage = 0.0f;
    }

    @Override
    @NotNull
    public String getTag() {
        return BlockUtils.INSTANCE.getBlockName(this.getBlock());
    }

    private static final boolean throughWalls_delegate$lambda$0() {
        return !INSTANCE.getHypixel();
    }

    private static final boolean surroundings_delegate$lambda$1() {
        return !INSTANCE.getHypixel();
    }

    private static final boolean instant_delegate$lambda$2() {
        return (Intrinsics.areEqual(INSTANCE.getAction(), "Destroy") || INSTANCE.getSurroundings()) && !INSTANCE.getHypixel();
    }

    private static final boolean scale_delegate$lambda$3() {
        return INSTANCE.getBlockProgress();
    }

    private static final boolean font_delegate$lambda$4() {
        return INSTANCE.getBlockProgress();
    }

    private static final boolean fontShadow_delegate$lambda$5() {
        return INSTANCE.getBlockProgress();
    }

    private static final boolean color_delegate$lambda$6() {
        return INSTANCE.getBlockProgress();
    }

    private static final boolean ownBedDist_delegate$lambda$7() {
        return INSTANCE.getIgnoreOwnBed();
    }

    private static final Unit onPacket$lambda$8(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Fucker.INSTANCE.getMc().thePlayer == null || Fucker.INSTANCE.getMc().theWorld == null) {
            return Unit.INSTANCE;
        }
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S08PacketPlayerPosLook) {
            spawnLocation = new Vec3(((S08PacketPlayerPosLook)packet).getX(), ((S08PacketPlayerPosLook)packet).getY(), ((S08PacketPlayerPosLook)packet).getZ());
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRotationUpdate$lambda$9(RotationUpdateEvent it) {
        WorldClient world;
        EntityPlayerSP player;
        block31: {
            int targetId;
            block30: {
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP entityPlayerSP = Fucker.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return Unit.INSTANCE;
                }
                player = entityPlayerSP;
                WorldClient worldClient = Fucker.INSTANCE.getMc().theWorld;
                if (worldClient == null) {
                    return Unit.INSTANCE;
                }
                world = worldClient;
                if (INSTANCE.getNoHit() && KillAura.INSTANCE.handleEvents() && KillAura.INSTANCE.getTarget() != null) {
                    return Unit.INSTANCE;
                }
                targetId = INSTANCE.getBlock();
                if (pos == null) break block30;
                BlockPos blockPos = pos;
                Intrinsics.checkNotNull(blockPos);
                Block block = BlockExtensionKt.getBlock(blockPos);
                Intrinsics.checkNotNull(block);
                if (BlockExtensionKt.getId(block) != targetId) break block30;
                BlockPos blockPos2 = pos;
                Intrinsics.checkNotNull(blockPos2);
                if (!(BlockUtils.INSTANCE.getCenterDistance(blockPos2) > (double)INSTANCE.getRange())) break block31;
            }
            pos = INSTANCE.find(targetId);
            obstructingPos = null;
        }
        if (pos == null) {
            currentDamage = 0.0f;
            areSurroundings = false;
            isOwnBed = false;
            obstructingPos = null;
            return Unit.INSTANCE;
        }
        BlockPos blockPos = pos;
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        BlockPos currentPos = blockPos;
        isOwnBed = INSTANCE.getIgnoreOwnBed() && INSTANCE.isBedNearSpawn(currentPos);
        if (isOwnBed) {
            obstructingPos = null;
            return Unit.INSTANCE;
        }
        if (INSTANCE.getSurroundings() || INSTANCE.getHypixel()) {
            if (INSTANCE.getHypixel() && obstructingPos == null) {
                BlockPos abovePos = currentPos.up();
                Intrinsics.checkNotNull(abovePos);
                if (!Intrinsics.areEqual(BlockExtensionKt.getBlock(abovePos), Blocks.air) && INSTANCE.isHittable(abovePos)) {
                    BlockPos blockPos3 = obstructingPos = abovePos;
                    Intrinsics.checkNotNull(blockPos3);
                    currentPos = blockPos3;
                }
            } else if (INSTANCE.getSurroundings() && obstructingPos == null) {
                BlockPos blockPos4;
                eyes = PlayerExtensionKt.getEyes(player);
                VecRotation vecRotation = RotationUtils.faceBlock$default(RotationUtils.INSTANCE, currentPos, false, false, null, 14, null);
                if (vecRotation == null) {
                    return Unit.INSTANCE;
                }
                VecRotation spotToBed = vecRotation;
                MovingObjectPosition movingObjectPosition = world.rayTraceBlocks(eyes, spotToBed.getVec(), false, false, true);
                BlockPos blockPos5 = blockPos4 = movingObjectPosition != null ? movingObjectPosition.getBlockPos() : null;
                if (blockPos4 != null && !Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos4), Blocks.air) && !Intrinsics.areEqual(blockPos4, currentPos)) {
                    BlockPos blockPos6 = obstructingPos = blockPos4;
                    Intrinsics.checkNotNull(blockPos6);
                    currentPos = blockPos6;
                }
            } else if (obstructingPos != null) {
                BlockPos blockPos7 = obstructingPos;
                Intrinsics.checkNotNull(blockPos7);
                currentPos = blockPos7;
                if (INSTANCE.getSurroundings()) {
                    MovingObjectPosition rayTraceToBed;
                    MovingObjectPosition rayTraceResultToObstruction;
                    eyes = PlayerExtensionKt.getEyes(player);
                    VecRotation vecRotation = RotationUtils.faceBlock$default(RotationUtils.INSTANCE, currentPos, false, false, null, 14, null);
                    if (vecRotation == null) {
                        return Unit.INSTANCE;
                    }
                    VecRotation spotToObstruction = vecRotation;
                    MovingObjectPosition movingObjectPosition = rayTraceResultToObstruction = world.rayTraceBlocks(eyes, spotToObstruction.getVec(), false, false, true);
                    if (!Intrinsics.areEqual(movingObjectPosition != null ? movingObjectPosition.getBlockPos() : null, currentPos)) {
                        MovingObjectPosition movingObjectPosition2 = rayTraceResultToObstruction;
                        if ((movingObjectPosition2 != null ? movingObjectPosition2.typeOfHit : null) == MovingObjectPosition.MovingObjectType.BLOCK) {
                            obstructingPos = null;
                            return Unit.INSTANCE;
                        }
                    }
                    BlockPos blockPos8 = pos;
                    Intrinsics.checkNotNull(blockPos8);
                    VecRotation vecRotation2 = RotationUtils.faceBlock$default(RotationUtils.INSTANCE, blockPos8, false, false, null, 14, null);
                    if (vecRotation2 == null) {
                        return Unit.INSTANCE;
                    }
                    VecRotation spotToBed = vecRotation2;
                    MovingObjectPosition movingObjectPosition3 = rayTraceToBed = world.rayTraceBlocks(eyes, spotToBed.getVec(), false, false, true);
                    if (Intrinsics.areEqual(movingObjectPosition3 != null ? movingObjectPosition3.getBlockPos() : null, pos) && rayTraceToBed.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
                        obstructingPos = null;
                        BlockPos blockPos9 = pos;
                        Intrinsics.checkNotNull(blockPos9);
                        currentPos = blockPos9;
                    }
                }
            }
        }
        VecRotation vecRotation = RotationUtils.faceBlock$default(RotationUtils.INSTANCE, currentPos, false, false, null, 14, null);
        if (vecRotation == null) {
            return Unit.INSTANCE;
        }
        VecRotation spot = vecRotation;
        if (oldPos != null && !Intrinsics.areEqual(oldPos, currentPos)) {
            currentDamage = 0.0f;
            switchTimer.reset();
        }
        oldPos = currentPos;
        if (!switchTimer.hasTimePassed(INSTANCE.getSwitch())) {
            return Unit.INSTANCE;
        }
        if (blockHitDelay > 0) {
            int n = blockHitDelay;
            blockHitDelay = n + -1;
            return Unit.INSTANCE;
        }
        if (options.getRotationsActive()) {
            RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, spot.getRotation(), options, 0, 4, null);
        }
        return Unit.INSTANCE;
    }

    private static final void onUpdate$lambda$11$lambda$10(Ref.ObjectRef $currentPos, MovingObjectPosition $raytrace) {
        PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, (BlockPos)$currentPos.element, $raytrace.sideHit), false, 2, null);
    }

    private static final Unit onUpdate$lambda$11(UpdateEvent it) {
        Rotation rotation;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Fucker.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = Fucker.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        PlayerControllerMP playerControllerMP = Fucker.INSTANCE.getMc().playerController;
        if (playerControllerMP == null) {
            return Unit.INSTANCE;
        }
        PlayerControllerMP controller = playerControllerMP;
        Ref.ObjectRef currentPos = new Ref.ObjectRef();
        BlockPos blockPos = pos;
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        currentPos.element = blockPos;
        if (obstructingPos != null) {
            BlockPos blockPos2 = obstructingPos;
            Intrinsics.checkNotNull(blockPos2);
            currentPos.element = blockPos2;
        }
        if (options.getRotationsActive()) {
            rotation = RotationUtils.INSTANCE.getCurrentRotation();
            if (rotation == null) {
                rotation = PlayerExtensionKt.getRotation(player);
            }
        } else {
            rotation = Rotation.fixedSensitivity$default(RotationUtils.toRotation$default(RotationUtils.INSTANCE, BlockExtensionKt.getCenter((BlockPos)currentPos.element), false, null, 4, null), 0.0f, 1, null);
        }
        Rotation targetRotation = rotation;
        MovingObjectPosition movingObjectPosition = RotationUtils.INSTANCE.performRaytrace((BlockPos)currentPos.element, targetRotation, INSTANCE.getRange());
        if (movingObjectPosition == null) {
            return Unit.INSTANCE;
        }
        MovingObjectPosition raytrace = movingObjectPosition;
        if (Intrinsics.areEqual(INSTANCE.getAction(), "Destroy") || areSurroundings) {
            isOwnBed = INSTANCE.getIgnoreOwnBed() && INSTANCE.isBedNearSpawn((BlockPos)currentPos.element);
            if (isOwnBed) {
                obstructingPos = null;
                return Unit.INSTANCE;
            }
            EventManager.INSTANCE.call((Event)new ClickBlockEvent((BlockPos)currentPos.element, raytrace.sideHit));
            if (INSTANCE.getInstant() && !INSTANCE.getHypixel()) {
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, (BlockPos)currentPos.element, raytrace.sideHit), false, 2, null);
                if (INSTANCE.getSwing()) {
                    player.swingItem();
                }
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, (BlockPos)currentPos.element, raytrace.sideHit), false, 2, null);
                INSTANCE.clearTarget((BlockPos)currentPos.element);
                return Unit.INSTANCE;
            }
            Block block = BlockExtensionKt.getBlock((BlockPos)currentPos.element);
            if (block == null) {
                return Unit.INSTANCE;
            }
            Block block2 = block;
            if (currentDamage == 0.0f) {
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, (BlockPos)currentPos.element, raytrace.sideHit), false, 2, null);
                TickedActions.nextTick$default(TickedActions.INSTANCE, INSTANCE, 0, false, () -> Fucker.onUpdate$lambda$11$lambda$10(currentPos, raytrace), 3, null);
                if (player.capabilities.isCreativeMode || block2.getPlayerRelativeBlockHardness(player, world, (BlockPos)currentPos.element) >= 1.0f) {
                    if (INSTANCE.getSwing()) {
                        player.swingItem();
                    }
                    controller.onPlayerDestroyBlock((BlockPos)currentPos.element, raytrace.sideHit);
                    INSTANCE.clearTarget((BlockPos)currentPos.element);
                    return Unit.INSTANCE;
                }
            }
            if (INSTANCE.getSwing()) {
                player.swingItem();
            }
            world.sendBlockBreakProgress(player.getEntityId(), (BlockPos)currentPos.element, (int)((currentDamage += block2.getPlayerRelativeBlockHardness(player, world, (BlockPos)currentPos.element)) * 10.0f) - 1);
            if (currentDamage >= 1.0f) {
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, (BlockPos)currentPos.element, raytrace.sideHit), false, 2, null);
                controller.onPlayerDestroyBlock((BlockPos)currentPos.element, raytrace.sideHit);
                blockHitDelay = 4;
                INSTANCE.clearTarget((BlockPos)currentPos.element);
            }
        } else if (Intrinsics.areEqual(INSTANCE.getAction(), "Use")) {
            BlockPos blockPos3 = (BlockPos)currentPos.element;
            EnumFacing enumFacing = raytrace.sideHit;
            Intrinsics.checkNotNullExpressionValue(enumFacing, "sideHit");
            Vec3 vec3 = raytrace.hitVec;
            Intrinsics.checkNotNullExpressionValue(vec3, "hitVec");
            if (PlayerExtensionKt.onPlayerRightClick(player, blockPos3, enumFacing, vec3, player.getHeldItem())) {
                if (INSTANCE.getSwing()) {
                    player.swingItem();
                } else {
                    PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
                }
                blockHitDelay = 4;
                INSTANCE.clearTarget((BlockPos)currentPos.element);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$12(Render3DEvent it) {
        BlockPos posToDraw;
        block8: {
            block7: {
                BlockPos renderPos;
                Intrinsics.checkNotNullParameter(it, "it");
                BlockPos blockPos = obstructingPos;
                if (blockPos == null) {
                    blockPos = pos;
                }
                BlockPos blockPos2 = renderPos = blockPos;
                if (blockPos2 == null) {
                    return Unit.INSTANCE;
                }
                posToDraw = blockPos2;
                boolean bl = isOwnBed = INSTANCE.getIgnoreOwnBed() && INSTANCE.isBedNearSpawn(posToDraw);
                if (Fucker.INSTANCE.getMc().thePlayer == null) break block7;
                if (!isOwnBed) break block8;
            }
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(BlockExtensionKt.getBlockById(INSTANCE.getBlock()), Blocks.air)) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getBlockProgress()) {
            RenderUtils.drawBlockDamageText(posToDraw, currentDamage, INSTANCE.getFont(), INSTANCE.getFontShadow(), INSTANCE.getColor().getRGB(), INSTANCE.getScale());
        }
        Color color = Color.RED;
        Intrinsics.checkNotNullExpressionValue(color, "RED");
        RenderUtils.INSTANCE.drawBlockBox(posToDraw, color, true);
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Fucker.class, "hypixel", "getHypixel()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "block", "getBlock()I", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "throughWalls", "getThroughWalls()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "action", "getAction()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "surroundings", "getSurroundings()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "instant", "getInstant()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "switch", "getSwitch()I", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "swing", "getSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "noHit", "getNoHit()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "blockProgress", "getBlockProgress()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "fontShadow", "getFontShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "color", "getColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "ignoreOwnBed", "getIgnoreOwnBed()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fucker.class, "ownBedDist", "getOwnBedDist()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Fucker();
        hypixel$delegate = Configurable.boolean$default(INSTANCE, "Hypixel", false, null, 4, null);
        block$delegate = Configurable.block$default(INSTANCE, "Block", 26, null, 4, null);
        object = new String[]{"None", "Raycast", "Around"};
        throughWalls$delegate = INSTANCE.choices("ThroughWalls", (String[])object, "None", Fucker::throughWalls_delegate$lambda$0);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 5.0f, RangesKt.rangeTo(1.0f, 7.0f), null, null, 24, null);
        object = new String[]{"Destroy", "Use"};
        action$delegate = Configurable.choices$default(INSTANCE, "Action", (String[])object, "Destroy", null, 8, null);
        surroundings$delegate = INSTANCE.boolean("Surroundings", true, Fucker::surroundings_delegate$lambda$1);
        instant$delegate = INSTANCE.boolean("Instant", false, Fucker::instant_delegate$lambda$2);
        switch$delegate = Configurable.int$default(INSTANCE, "SwitchDelay", 250, new IntRange(0, 1000), null, null, 24, null);
        swing$delegate = Configurable.boolean$default(INSTANCE, "Swing", true, null, 4, null);
        noHit$delegate = Configurable.boolean$default(INSTANCE, "NoHit", false, null, 4, null);
        options = new RotationSettings(INSTANCE, null, null, 6, null).withoutKeepRotation();
        blockProgress$delegate = Configurable.boolean$default(INSTANCE, "BlockProgress", true, null, 4, null).subjective();
        scale$delegate = Configurable.float$default(INSTANCE, "Scale", 2.0f, RangesKt.rangeTo(1.0f, 6.0f), null, Fucker::scale_delegate$lambda$3, 8, null).subjective();
        font$delegate = INSTANCE.font("Font", Fonts.INSTANCE.getFontProductSans45(), Fucker::font_delegate$lambda$4).subjective();
        fontShadow$delegate = INSTANCE.boolean("Shadow", true, Fucker::fontShadow_delegate$lambda$5).subjective();
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(200, 100, 0), false, Fucker::color_delegate$lambda$6, 4, null).subjective();
        ignoreOwnBed$delegate = Configurable.boolean$default(INSTANCE, "IgnoreOwnBed", true, null, 4, null);
        ownBedDist$delegate = Configurable.int$default(INSTANCE, "MaxBedDistance", 16, new IntRange(1, 32), null, Fucker::ownBedDist_delegate$lambda$7, 8, null);
        switchTimer = new MSTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Fucker::onPacket$lambda$8;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fucker::onRotationUpdate$lambda$9;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fucker::onUpdate$lambda$11;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fucker::onRender3D$lambda$12;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class EntriesMappings {
        public static final /* synthetic */ EnumEntries<EnumFacing> entries$0;

        static {
            entries$0 = EnumEntriesKt.enumEntries((Enum[])EnumFacing.values());
        }
    }
}

