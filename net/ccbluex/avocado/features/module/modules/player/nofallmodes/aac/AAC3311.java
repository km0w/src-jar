/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.aac;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/aac/AAC3311;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class AAC3311
extends NoFallMode {
    @NotNull
    public static final AAC3311 INSTANCE = new AAC3311();

    private AAC3311() {
        super("AAC3.3.11");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        if (thePlayer.fallDistance > 2.0f) {
            Intrinsics.checkNotNull(thePlayer);
            PlayerExtensionKt.stopXZ(thePlayer);
            Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(thePlayer.posX, thePlayer.posY - 0.001, thePlayer.posZ, MovementUtils.INSTANCE.getServerOnGround()), new C03PacketPlayer(true)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
        }
    }
}

