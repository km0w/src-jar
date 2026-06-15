/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.FallingPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/VulcanFast288;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "onPacket", "", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "Avocado"})
public final class VulcanFast288
extends NoFallMode {
    @NotNull
    public static final VulcanFast288 INSTANCE = new VulcanFast288();

    private VulcanFast288() {
        super("VulcanFast2.8.8");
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
        if (packet instanceof C03PacketPlayer.C04PacketPlayerPosition) {
            FallingPlayer fallingPlayer = FallingPlayer.Companion.invoke();
            if ((double)player.fallDistance > 2.5 && player.fallDistance < 50.0f && fallingPlayer.findCollision(500) != null) {
                ((C03PacketPlayer.C04PacketPlayerPosition)packet).onGround = true;
                PlayerExtensionKt.stopXZ(player);
                player.motionY = -99.887575;
                player.setSneaking(true);
            }
        }
    }
}

