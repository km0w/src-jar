/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.hypixel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.StepEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0019H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/hypixel/BoostHypixel;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "state", "", "moveSpeed", "", "lastDistance", "tickTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "onEnable", "", "onMotion", "event", "Lnet/ccbluex/avocado/event/MotionEvent;", "onMove", "Lnet/ccbluex/avocado/event/MoveEvent;", "onPacket", "Lnet/ccbluex/avocado/event/PacketEvent;", "onBB", "Lnet/ccbluex/avocado/event/BlockBBEvent;", "onJump", "Lnet/ccbluex/avocado/event/JumpEvent;", "onStep", "Lnet/ccbluex/avocado/event/StepEvent;", "Avocado"})
public final class BoostHypixel
extends FlyMode {
    @NotNull
    public static final BoostHypixel INSTANCE = new BoostHypixel();
    private static int state = 1;
    private static double moveSpeed;
    private static double lastDistance;
    @NotNull
    private static final TickTimer tickTimer;

    private BoostHypixel() {
        super("BoostHypixel");
    }

    @Override
    public void onEnable() {
        if (!this.getMc().thePlayer.onGround) {
            return;
        }
        tickTimer.reset();
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNull(entityPlayerSP);
        double x = MathExtensionsKt.component1(entityPlayerSP);
        double y = MathExtensionsKt.component2(entityPlayerSP);
        double z = MathExtensionsKt.component3(entityPlayerSP);
        int n = 10;
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, true), false, 2, null);
        }
        for (double fallDistance = 3.0125; fallDistance > 0.0; fallDistance -= 0.0624986421) {
            Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.0624986421, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.0625, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.0624986421, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y + 1.3579E-6, z, false)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
        }
        PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, true), false, 2, null);
        EntityPlayerSP entityPlayerSP2 = this.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP2, "thePlayer");
        PlayerExtensionKt.tryJump(entityPlayerSP2);
        EntityPlayerSP entityPlayerSP3 = this.getMc().thePlayer;
        entityPlayerSP3.posY += (double)0.42f;
        state = 1;
        moveSpeed = 0.1;
        lastDistance = 0.0;
    }

    @Override
    public void onMotion(@NotNull MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event2.getEventState().ordinal()]) {
            case 1: {
                tickTimer.update();
                if (tickTimer.hasTimePassed(2)) {
                    this.getMc().thePlayer.setPosition(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY + 1.0E-5, this.getMc().thePlayer.posZ);
                    tickTimer.reset();
                }
                this.getMc().thePlayer.motionY = 0.0;
                break;
            }
            case 2: {
                double xDist = this.getMc().thePlayer.posX - this.getMc().thePlayer.prevPosX;
                double zDist = this.getMc().thePlayer.posZ - this.getMc().thePlayer.prevPosZ;
                lastDistance = Math.sqrt(xDist * xDist + zDist * zDist);
            }
        }
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
            event2.zeroXZ();
            return;
        }
        double amplifier = 1.0 + (this.getMc().thePlayer.isPotionActive(Potion.moveSpeed) ? 0.2 * ((double)this.getMc().thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1.0) : 0.0);
        double baseSpeed = 0.29 * amplifier;
        switch (state) {
            case 1: {
                moveSpeed = (this.getMc().thePlayer.isPotionActive(Potion.moveSpeed) ? 1.56 : 2.034) * baseSpeed;
                int n = state;
                state = n + 1;
                break;
            }
            case 2: {
                moveSpeed *= 2.16;
                int n = state;
                state = n + 1;
                break;
            }
            case 3: {
                moveSpeed = lastDistance - (this.getMc().thePlayer.ticksExisted % 2 == 0 ? 0.0103 : 0.0123) * (lastDistance - baseSpeed);
                int n = state;
                state = n + 1;
                break;
            }
            default: {
                moveSpeed = lastDistance - lastDistance / 159.8;
            }
        }
        moveSpeed = RangesKt.coerceAtMost(moveSpeed, 0.3);
        double yaw = MovementUtils.INSTANCE.getDirection();
        event2.setX(-Math.sin(yaw) * moveSpeed);
        event2.setZ(Math.cos(yaw) * moveSpeed);
        this.getMc().thePlayer.motionX = event2.getX();
        this.getMc().thePlayer.motionZ = event2.getZ();
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S08PacketPlayerPosLook) {
            Fly.INSTANCE.setState(false);
            ClientUtilsKt.chat("\u00a78[\u00a7c\u00a7lBoostHypixel-\u00a7a\u00a7lFly\u00a78] \u00a7cSetback detected.");
        } else if (packet instanceof C03PacketPlayer) {
            ((C03PacketPlayer)packet).onGround = false;
        }
    }

    @Override
    public void onBB(@NotNull BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Intrinsics.areEqual(event2.getBlock(), Blocks.air) && (double)event2.getY() < this.getMc().thePlayer.posY) {
            event2.setBoundingBox(AxisAlignedBB.fromBounds(event2.getX(), event2.getY(), event2.getZ(), (double)event2.getX() + 1.0, this.getMc().thePlayer.posY, (double)event2.getZ() + 1.0));
        }
    }

    @Override
    public void onJump(@NotNull JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        event2.cancelEvent();
    }

    @Override
    public void onStep(@NotNull StepEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        event2.setStepHeight(0.0f);
    }

    static {
        tickTimer = new TickTimer();
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EventState.values().length];
            try {
                nArray[EventState.PRE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EventState.POST.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

