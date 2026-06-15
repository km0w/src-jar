/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/Spartan;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "spartanTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "onUpdate", "", "Avocado"})
public final class Spartan
extends NoFallMode {
    @NotNull
    public static final Spartan INSTANCE = new Spartan();
    @NotNull
    private static final TickTimer spartanTimer = new TickTimer();

    private Spartan() {
        super("Spartan");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        spartanTimer.update();
        if ((double)thePlayer.fallDistance > 1.5 && spartanTimer.hasTimePassed(10)) {
            Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(thePlayer.posX, thePlayer.posY + (double)10, thePlayer.posZ, true), new C03PacketPlayer.C04PacketPlayerPosition(thePlayer.posX, thePlayer.posY - (double)10, thePlayer.posZ, true)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
            spartanTimer.reset();
        }
    }
}

