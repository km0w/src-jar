/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/aac/AAC316;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "tick", "", "noFlag", "", "onUpdate", "", "onDisable", "Avocado"})
public final class AAC316
extends FlyMode {
    @NotNull
    public static final AAC316 INSTANCE = new AAC316();
    private static int tick;
    private static boolean noFlag;

    private AAC316() {
        super("AAC3.1.6-Gomme");
    }

    @Override
    public void onUpdate() {
        this.getMc().thePlayer.capabilities.isFlying = true;
        if (tick == 2) {
            var1_1 = this.getMc().thePlayer;
            var1_1.motionY += 0.05;
        } else if (tick > 2) {
            var1_1 = this.getMc().thePlayer;
            var1_1.motionY -= 0.05;
            tick = 0;
        }
        int n = tick;
        tick = n + 1;
        if (!noFlag) {
            PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY, this.getMc().thePlayer.posZ, this.getMc().thePlayer.onGround), false, 2, null);
        }
        if (this.getMc().thePlayer.posY <= 0.0) {
            noFlag = true;
        }
    }

    @Override
    public void onDisable() {
        noFlag = false;
    }
}

