/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0017\u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001c\u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u001e\u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010 \u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b!\u0010\u001a\u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/WallClimb;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "clipMode", "getClipMode", "clipMode$delegate", "checkerClimbMotion", "", "getCheckerClimbMotion", "()F", "checkerClimbMotion$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "glitch", "", "waited", "", "onMove", "", "getOnMove", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onUpdate", "getOnUpdate", "onPacket", "getOnPacket", "onBlockBB", "getOnBlockBB", "Avocado"})
@SourceDebugExtension(value={"SMAP\nWallClimb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WallClimb.kt\nnet/ccbluex/avocado/features/module/modules/movement/WallClimb\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,123:1\n22#2,7:124\n22#2,7:131\n22#2,7:138\n22#2,7:145\n*S KotlinDebug\n*F\n+ 1 WallClimb.kt\nnet/ccbluex/avocado/features/module/modules/movement/WallClimb\n*L\n29#1:124,7\n41#1:131,7\n95#1:138,7\n108#1:145,7\n*E\n"})
public final class WallClimb
extends Module {
    @NotNull
    public static final WallClimb INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final ListValue clipMode$delegate;
    @NotNull
    private static final FloatValue checkerClimbMotion$delegate;
    private static boolean glitch;
    private static int waited;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onBlockBB;

    private WallClimb() {
        super("WallClimb", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final String getClipMode() {
        return (String)clipMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final float getCheckerClimbMotion() {
        return ((Number)checkerClimbMotion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnBlockBB() {
        return onBlockBB;
    }

    private static final boolean clipMode_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Clip");
    }

    private static final boolean checkerClimbMotion_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "CheckerClimb");
    }

    private static final Unit onMove$lambda$2(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = WallClimb.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!thePlayer.isCollidedHorizontally || thePlayer.isOnLadder() || PlayerExtensionKt.isInLiquid(thePlayer)) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Simple")) {
            event2.setY(0.2);
            thePlayer.motionY = 0.0;
        }
        return Unit.INSTANCE;
    }

    private static final boolean onUpdate$lambda$4$lambda$3(Block it) {
        return !Intrinsics.areEqual(it, Blocks.air);
    }

    private static final Unit onUpdate$lambda$4(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP thePlayer = WallClimb.INSTANCE.getMc().thePlayer;
        if (event2.getEventState() != EventState.POST || thePlayer == null) {
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "clip": {
                if (thePlayer.motionY < 0.0) {
                    glitch = true;
                }
                if (!thePlayer.isCollidedHorizontally) break;
                String string2 = INSTANCE.getClipMode().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                String string3 = string2;
                if (Intrinsics.areEqual(string3, "jump")) {
                    if (!thePlayer.onGround) break;
                    PlayerExtensionKt.tryJump(thePlayer);
                    break;
                }
                if (!Intrinsics.areEqual(string3, "fast")) break;
                if (thePlayer.onGround) {
                    thePlayer.motionY = 0.42;
                    break;
                }
                if (!(thePlayer.motionY < 0.0)) break;
                thePlayer.motionY = -0.3;
                break;
            }
            case "checkerclimb": {
                AxisAlignedBB axisAlignedBB = thePlayer.getEntityBoundingBox();
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
                boolean isInsideBlock = BlockUtils.INSTANCE.collideBlockIntersects(axisAlignedBB, WallClimb::onUpdate$lambda$4$lambda$3);
                float motion = INSTANCE.getCheckerClimbMotion();
                if (!isInsideBlock || motion == 0.0f) break;
                thePlayer.motionY = motion;
                break;
            }
            case "aac3.3.12": {
                if (thePlayer.isCollidedHorizontally && !thePlayer.isOnLadder()) {
                    int n = waited;
                    waited = n + 1;
                    if (waited == 1) {
                        thePlayer.motionY = 0.43;
                    }
                    if (waited == 12) {
                        thePlayer.motionY = 0.43;
                    }
                    if (waited == 23) {
                        thePlayer.motionY = 0.43;
                    }
                    if (waited == 29) {
                        thePlayer.setPosition(thePlayer.posX, thePlayer.posY + 0.5, thePlayer.posZ);
                    }
                    if (waited < 30) break;
                    waited = 0;
                    break;
                }
                if (!thePlayer.onGround) break;
                waited = 0;
                break;
            }
            case "aacglide": {
                if (!thePlayer.isCollidedHorizontally || thePlayer.isOnLadder()) {
                    return Unit.INSTANCE;
                }
                thePlayer.motionY = -0.19;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$5(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer && glitch) {
            double yaw = MovementUtils.INSTANCE.getDirection();
            C03PacketPlayer c03PacketPlayer = (C03PacketPlayer)packet;
            c03PacketPlayer.x -= Math.sin(yaw) * 1.0E-8;
            c03PacketPlayer = (C03PacketPlayer)packet;
            c03PacketPlayer.z += Math.cos(yaw) * 1.0E-8;
            glitch = false;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onBlockBB$lambda$6(BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = WallClimb.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        String mode = INSTANCE.getMode();
        String string = mode.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        if (Intrinsics.areEqual(string2, "checkerclimb")) {
            if ((double)event2.getY() > thePlayer.posY) {
                event2.setBoundingBox(null);
            }
        } else if (Intrinsics.areEqual(string2, "clip") && Intrinsics.areEqual(event2.getBlock(), Blocks.air) && (double)event2.getY() < thePlayer.posY && thePlayer.isCollidedHorizontally && !thePlayer.isOnLadder() && !PlayerExtensionKt.isInLiquid(thePlayer)) {
            event2.setBoundingBox(AxisAlignedBB.fromBounds(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).offset(thePlayer.posX, (double)((int)thePlayer.posY) - 1.0, thePlayer.posZ));
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(WallClimb.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(WallClimb.class, "clipMode", "getClipMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(WallClimb.class, "checkerClimbMotion", "getCheckerClimbMotion()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new WallClimb();
        object = new String[]{"Simple", "CheckerClimb", "Clip", "AAC3.3.12", "AACGlide"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Simple", null, 8, null);
        object = new String[]{"Jump", "Fast"};
        clipMode$delegate = INSTANCE.choices("ClipMode", (String[])object, "Fast", WallClimb::clipMode_delegate$lambda$0);
        checkerClimbMotion$delegate = Configurable.float$default(INSTANCE, "CheckerClimbMotion", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), null, WallClimb::checkerClimbMotion_delegate$lambda$1, 8, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = WallClimb::onMove$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = WallClimb::onUpdate$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = WallClimb::onPacket$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = WallClimb::onBlockBB$lambda$6;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBlockBB = Unit.INSTANCE;
    }
}

