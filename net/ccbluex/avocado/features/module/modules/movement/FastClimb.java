/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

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
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockVine;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010!\u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001fR\u0014\u0010#\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u0007\u00a8\u0006%"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/FastClimb;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "speed", "", "getSpeed", "()F", "speed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "climbSpeed", "getClimbSpeed", "climbSpeed$delegate", "tickDelay", "", "getTickDelay", "()I", "tickDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "climbDelay", "climbCount", "playerClimb", "", "onMove", "getOnMove", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onBlockBB", "getOnBlockBB", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFastClimb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastClimb.kt\nnet/ccbluex/avocado/features/module/modules/movement/FastClimb\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,161:1\n22#2,7:162\n22#2,7:169\n*S KotlinDebug\n*F\n+ 1 FastClimb.kt\nnet/ccbluex/avocado/features/module/modules/movement/FastClimb\n*L\n46#1:162,7\n152#1:169,7\n*E\n"})
public final class FastClimb
extends Module {
    @NotNull
    public static final FastClimb INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue speed$delegate;
    @NotNull
    private static final FloatValue climbSpeed$delegate;
    @NotNull
    private static final IntValue tickDelay$delegate;
    private static final int climbDelay;
    private static int climbCount;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onBlockBB;

    private FastClimb() {
        super("FastClimb", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getSpeed() {
        return ((Number)speed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final float getClimbSpeed() {
        return ((Number)climbSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final int getTickDelay() {
        return ((Number)tickDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final void playerClimb() {
        this.getMc().thePlayer.motionY = 0.0;
        this.getMc().thePlayer.isInWeb = true;
        this.getMc().thePlayer.onGround = true;
        this.getMc().thePlayer.isInWeb = false;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getOnBlockBB() {
        return onBlockBB;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private static final boolean speed_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final boolean climbSpeed_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Delay");
    }

    private static final boolean tickDelay_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Delay");
    }

    private static final boolean onMove$lambda$4$lambda$3(Block it) {
        return it instanceof BlockLadder || it instanceof BlockVine;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit onMove$lambda$4(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        String mode = INSTANCE.getMode();
        EntityPlayerSP entityPlayerSP = FastClimb.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (Intrinsics.areEqual(mode, "Vanilla") && thePlayer.isCollidedHorizontally && thePlayer.isOnLadder()) {
            event2.setY(INSTANCE.getSpeed());
            thePlayer.motionY = 0.0;
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(mode, "Delay") && thePlayer.isCollidedHorizontally && thePlayer.isOnLadder()) {
            if (climbCount >= climbDelay) {
                event2.setY(INSTANCE.getClimbSpeed());
                INSTANCE.playerClimb();
                C03PacketPlayer.C04PacketPlayerPosition currentPos = new C03PacketPlayer.C04PacketPlayerPosition(FastClimb.INSTANCE.getMc().thePlayer.posX, FastClimb.INSTANCE.getMc().thePlayer.posY, FastClimb.INSTANCE.getMc().thePlayer.posZ, true);
                PacketUtils.sendPacket$default(currentPos, false, 2, null);
                climbCount = 0;
                return Unit.INSTANCE;
            }
            thePlayer.posY = thePlayer.prevPosY;
            INSTANCE.playerClimb();
            ++climbCount;
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(mode, "AAC3.0.0") && thePlayer.isCollidedHorizontally) {
            double x = 0.0;
            double z = 0.0;
            EnumFacing enumFacing = thePlayer.getHorizontalFacing();
            switch (enumFacing == null ? -1 : WhenMappings.$EnumSwitchMapping$0[enumFacing.ordinal()]) {
                case 1: {
                    z = -0.99;
                    break;
                }
                case 2: {
                    x = 0.99;
                    break;
                }
                case 3: {
                    z = 0.99;
                    break;
                }
                case 4: {
                    x = -0.99;
                    break;
                }
            }
            Block block = BlockExtensionKt.getBlock(new BlockPos(thePlayer.posX + x, thePlayer.posY, thePlayer.posZ + z));
            if (!(block instanceof BlockLadder)) {
                if (!(block instanceof BlockVine)) return Unit.INSTANCE;
            }
            event2.setY(0.5);
            thePlayer.motionY = 0.0;
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(mode, "AAC3.0.5") && FastClimb.INSTANCE.getMc().gameSettings.keyBindForward.isKeyDown()) {
            AxisAlignedBB axisAlignedBB = thePlayer.getEntityBoundingBox();
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
            if (BlockUtils.INSTANCE.collideBlockIntersects(axisAlignedBB, FastClimb::onMove$lambda$4$lambda$3)) {
                event2.setX(0.0);
                event2.setY(0.5);
                event2.setZ(0.0);
                thePlayer.motionX = 0.0;
                thePlayer.motionY = 0.0;
                thePlayer.motionZ = 0.0;
                return Unit.INSTANCE;
            }
        }
        if (Intrinsics.areEqual(mode, "SAAC3.1.2") && thePlayer.isCollidedHorizontally && thePlayer.isOnLadder()) {
            event2.setY(0.1649);
            thePlayer.motionY = 0.0;
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(mode, "AAC3.1.2") && thePlayer.isCollidedHorizontally && thePlayer.isOnLadder()) {
            event2.setY(0.1699);
            thePlayer.motionY = 0.0;
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(mode, "Clip")) return Unit.INSTANCE;
        if (!thePlayer.isOnLadder()) return Unit.INSTANCE;
        if (!FastClimb.INSTANCE.getMc().gameSettings.keyBindForward.isKeyDown()) return Unit.INSTANCE;
        int i2 = (int)thePlayer.posY;
        int n = (int)thePlayer.posY + 8;
        if (i2 > n) return Unit.INSTANCE;
        while (true) {
            Block block;
            if (!((block = BlockExtensionKt.getBlock(new BlockPos(thePlayer.posX, (double)i2, thePlayer.posZ))) instanceof BlockLadder)) {
                double x = 0.0;
                double z = 0.0;
                EnumFacing enumFacing = thePlayer.getHorizontalFacing();
                switch (enumFacing == null ? -1 : WhenMappings.$EnumSwitchMapping$0[enumFacing.ordinal()]) {
                    case 1: {
                        z = -1.0;
                        break;
                    }
                    case 2: {
                        x = 1.0;
                        break;
                    }
                    case 3: {
                        z = 1.0;
                        break;
                    }
                    case 4: {
                        x = -1.0;
                        break;
                    }
                }
                thePlayer.setPosition(thePlayer.posX + x, i2, thePlayer.posZ + z);
                return Unit.INSTANCE;
            }
            thePlayer.setPosition(thePlayer.posX, i2, thePlayer.posZ);
            if (i2 == n) return Unit.INSTANCE;
            ++i2;
        }
    }

    private static final Unit onBlockBB$lambda$5(BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (FastClimb.INSTANCE.getMc().thePlayer != null && (event2.getBlock() instanceof BlockLadder || event2.getBlock() instanceof BlockVine) && Intrinsics.areEqual(INSTANCE.getMode(), "AAC3.0.5") && FastClimb.INSTANCE.getMc().thePlayer.isOnLadder()) {
            event2.setBoundingBox(null);
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FastClimb.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(FastClimb.class, "speed", "getSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(FastClimb.class, "climbSpeed", "getClimbSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(FastClimb.class, "tickDelay", "getTickDelay()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FastClimb();
        object = new String[]{"Vanilla", "Delay", "Clip", "AAC3.0.0", "AAC3.0.5", "SAAC3.1.2", "AAC3.1.2"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Vanilla", null, 8, null);
        speed$delegate = Configurable.float$default(INSTANCE, "Speed", 1.0f, RangesKt.rangeTo(0.01f, 5.0f), null, FastClimb::speed_delegate$lambda$0, 8, null);
        climbSpeed$delegate = Configurable.float$default(INSTANCE, "ClimbSpeed", 1.0f, RangesKt.rangeTo(0.01f, 5.0f), null, FastClimb::climbSpeed_delegate$lambda$1, 8, null);
        tickDelay$delegate = Configurable.int$default(INSTANCE, "TickDelay", 10, new IntRange(1, 20), null, FastClimb::tickDelay_delegate$lambda$2, 8, null);
        climbDelay = INSTANCE.getTickDelay();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = FastClimb::onMove$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FastClimb::onBlockBB$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBlockBB = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EnumFacing.values().length];
            try {
                nArray[EnumFacing.NORTH.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.EAST.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.SOUTH.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.WEST.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

