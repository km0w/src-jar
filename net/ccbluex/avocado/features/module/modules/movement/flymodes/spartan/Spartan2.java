/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.spartan;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/spartan/Spartan2;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class Spartan2
extends FlyMode {
    @NotNull
    public static final Spartan2 INSTANCE = new Spartan2();

    private Spartan2() {
        super("Spartan2");
    }

    @Override
    public void onUpdate() {
        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.264f, false, null, 0.0, 14, null);
        if (this.getMc().thePlayer.ticksExisted % 8 == 0) {
            PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY + (double)10, this.getMc().thePlayer.posZ, true), false, 2, null);
        }
    }
}

