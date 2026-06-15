/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/other/SlowHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onMotion", "", "Avocado"})
public final class SlowHop
extends SpeedMode {
    @NotNull
    public static final SlowHop INSTANCE = new SlowHop();

    private SlowHop() {
        super("SlowHop");
    }

    @Override
    public void onMotion() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (PlayerExtensionKt.isInLiquid(player) || player.isInWeb || player.isOnLadder()) {
            return;
        }
        if (PlayerExtensionKt.isMoving(player)) {
            if (player.onGround) {
                PlayerExtensionKt.tryJump(player);
            } else {
                MovementUtils.INSTANCE.setSpeed(MovementUtils.INSTANCE.getSpeed() * 1.011f);
            }
        } else {
            player.motionX = 0.0;
            player.motionZ = 0.0;
        }
    }
}

