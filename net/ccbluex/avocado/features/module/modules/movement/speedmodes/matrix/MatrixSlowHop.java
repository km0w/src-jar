/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.matrix;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/matrix/MatrixSlowHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class MatrixSlowHop
extends SpeedMode {
    @NotNull
    public static final MatrixSlowHop INSTANCE = new MatrixSlowHop();

    private MatrixSlowHop() {
        super("MatrixSlowHop");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (PlayerExtensionKt.isInLiquid(player) || player.isInWeb || player.isOnLadder()) {
            return;
        }
        if (PlayerExtensionKt.isMoving(player)) {
            if (!player.onGround && player.fallDistance > 2.0f) {
                this.getMc().timer.timerSpeed = 1.0f;
                return;
            }
            if (player.onGround) {
                player.motionY = 0.42 - (Speed.INSTANCE.getMatrixLowHop() ? 0.00348 : 0.0);
                this.getMc().timer.timerSpeed = 0.5195f;
                MovementUtils.strafe$default(MovementUtils.INSTANCE, MovementUtils.INSTANCE.getSpeed() + Speed.INSTANCE.getExtraGroundBoost(), false, null, 0.0, 14, null);
            } else {
                this.getMc().timer.timerSpeed = 1.0973f;
            }
            player.speedInAir = (double)player.fallDistance <= 0.4 && player.moveStrafing == 0.0f ? 0.02035f : 0.02f;
        } else {
            this.getMc().timer.timerSpeed = 1.0f;
        }
    }
}

