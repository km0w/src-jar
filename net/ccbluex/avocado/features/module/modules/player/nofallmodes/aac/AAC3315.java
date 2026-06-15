/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/aac/AAC3315;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class AAC3315
extends NoFallMode {
    @NotNull
    public static final AAC3315 INSTANCE = new AAC3315();

    private AAC3315() {
        super("AAC3.3.15");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        if (this.getMc().isIntegratedServerRunning()) {
            return;
        }
        if (this.getMc().thePlayer.fallDistance > 2.0f) {
            PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(thePlayer.posX, Double.NaN, thePlayer.posZ, false), false, 2, null);
            thePlayer.fallDistance = -9999.0f;
        }
    }
}

