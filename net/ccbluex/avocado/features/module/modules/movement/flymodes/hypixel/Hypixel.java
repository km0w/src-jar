/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.hypixel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.StepEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/hypixel/Hypixel;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "tickTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "msTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onEnable", "", "onUpdate", "onPacket", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "onBB", "Lnet/ccbluex/avocado/event/BlockBBEvent;", "onJump", "Lnet/ccbluex/avocado/event/JumpEvent;", "onStep", "Lnet/ccbluex/avocado/event/StepEvent;", "Avocado"})
public final class Hypixel
extends FlyMode {
    @NotNull
    public static final Hypixel INSTANCE = new Hypixel();
    @NotNull
    private static final TickTimer tickTimer = new TickTimer();
    @NotNull
    private static final MSTimer msTimer = new MSTimer();

    private Hypixel() {
        super("Hypixel");
    }

    @Override
    public void onEnable() {
        msTimer.reset();
        tickTimer.reset();
    }

    @Override
    public void onUpdate() {
        this.getMc().timer.timerSpeed = Fly.INSTANCE.getHypixelBoost() && !msTimer.hasTimePassed(Fly.INSTANCE.getHypixelBoostDelay()) ? 1.0f + Fly.INSTANCE.getHypixelBoostTimer() * ((float)msTimer.hasTimeLeft(Fly.INSTANCE.getHypixelBoostDelay()) / (float)Fly.INSTANCE.getHypixelBoostDelay()) : 1.0f;
        tickTimer.update();
        if (tickTimer.hasTimePassed(2)) {
            this.getMc().thePlayer.setPosition(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY + 1.0E-5, this.getMc().thePlayer.posZ);
            tickTimer.reset();
        }
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer) {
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
}

