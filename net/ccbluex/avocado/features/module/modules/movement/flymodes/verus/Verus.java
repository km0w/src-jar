/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.verus;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/verus/Verus;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "boostTicks", "", "onEnable", "", "onDisable", "onUpdate", "onPacket", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "onJump", "Lnet/ccbluex/avocado/event/JumpEvent;", "Avocado"})
public final class Verus
extends FlyMode {
    @NotNull
    public static final Verus INSTANCE = new Verus();
    private static int boostTicks;

    private Verus() {
        super("Verus");
    }

    @Override
    public void onEnable() {
        boostTicks = 0;
        if (this.getMc().theWorld.getCollidingBoundingBoxes(this.getMc().thePlayer, this.getMc().thePlayer.getEntityBoundingBox().offset(0.0, 3.0001, 0.0).expand(0.0, 0.0, 0.0)).isEmpty()) {
            if (Fly.INSTANCE.getDamage()) {
                PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY + 3.0001, this.getMc().thePlayer.posZ, false), false, 2, null);
            }
            PacketUtils.sendPacket$default(new C03PacketPlayer.C06PacketPlayerPosLook(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY, this.getMc().thePlayer.posZ, this.getMc().thePlayer.rotationYaw, this.getMc().thePlayer.rotationPitch, false), false, 2, null);
            PacketUtils.sendPacket$default(new C03PacketPlayer.C06PacketPlayerPosLook(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY, this.getMc().thePlayer.posZ, this.getMc().thePlayer.rotationYaw, this.getMc().thePlayer.rotationPitch, true), false, 2, null);
        }
        this.getMc().thePlayer.setPosition(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY + (double)Fly.INSTANCE.getYBoost(), this.getMc().thePlayer.posZ);
    }

    @Override
    public void onDisable() {
        if (boostTicks > 0) {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP != null) {
                PlayerExtensionKt.stopXZ(entityPlayerSP);
            }
            this.getMc().timer.timerSpeed = 1.0f;
        }
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP != null) {
            PlayerExtensionKt.stopXZ(entityPlayerSP);
        }
        EntityPlayerSP entityPlayerSP2 = this.getMc().thePlayer;
        if (entityPlayerSP2 != null) {
            PlayerExtensionKt.stop(entityPlayerSP2);
        }
        if (boostTicks == 0 && this.getMc().thePlayer.hurtTime > 0) {
            boostTicks = Fly.INSTANCE.getBoostTicksValue();
        }
        int n = boostTicks;
        boostTicks = n + -1;
        if (Fly.INSTANCE.getTimerSlow()) {
            this.getMc().timer.timerSpeed = this.getMc().thePlayer.ticksExisted % 3 == 0 ? 0.15f : 0.08f;
        }
        MovementUtils.strafe$default(MovementUtils.INSTANCE, Fly.INSTANCE.getBoostMotion(), true, null, 0.0, 12, null);
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer) {
            ((C03PacketPlayer)packet).onGround = true;
        }
    }

    @Override
    public void onJump(@NotNull JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        event2.cancelEvent();
    }
}

