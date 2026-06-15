/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.player.NoFall;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.utils.movement.FallingPlayer;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/HypixelTimer;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "onPacket", "", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "Avocado"})
public final class HypixelTimer
extends NoFallMode {
    @NotNull
    public static final HypixelTimer INSTANCE = new HypixelTimer();

    private HypixelTimer() {
        super("HypixelTimer");
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        Packet<?> packet = event2.getPacket();
        FallingPlayer fallingPlayer = FallingPlayer.Companion.invoke();
        if (packet instanceof C03PacketPlayer && fallingPlayer.findCollision(500) != null && (double)player.fallDistance - player.motionY >= 3.3) {
            this.getMc().timer.timerSpeed = 0.5f;
            ((C03PacketPlayer)packet).onGround = true;
            player.fallDistance = 0.0f;
            TickedActions.nextTick$default(TickedActions.INSTANCE, NoFall.INSTANCE, 0, false, HypixelTimer::onPacket$lambda$0, 3, null);
        }
    }

    private static final void onPacket$lambda$0() {
        HypixelTimer.INSTANCE.getMc().timer.timerSpeed = 1.0f;
    }
}

