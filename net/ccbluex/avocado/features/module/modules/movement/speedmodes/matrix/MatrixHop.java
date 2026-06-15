/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.matrix;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/matrix/MatrixHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class MatrixHop
extends SpeedMode {
    @NotNull
    public static final MatrixHop INSTANCE = new MatrixHop();

    private MatrixHop() {
        super("MatrixHop");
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
        if (Speed.INSTANCE.getMatrixLowHop()) {
            player.jumpMovementFactor = 0.026f;
        }
        if (PlayerExtensionKt.isMoving(player)) {
            if (player.onGround) {
                MovementUtils.strafe$default(MovementUtils.INSTANCE, !Scaffold.INSTANCE.handleEvents() ? MovementUtils.INSTANCE.getSpeed() + Speed.INSTANCE.getExtraGroundBoost() : MovementUtils.INSTANCE.getSpeed(), false, null, 0.0, 14, null);
                player.motionY = 0.42 - (Speed.INSTANCE.getMatrixLowHop() ? 0.00348 : 0.0);
            } else if (!Scaffold.INSTANCE.handleEvents() && (double)MovementUtils.INSTANCE.getSpeed() < 0.19) {
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
            }
            player.speedInAir = (double)player.fallDistance <= 0.4 && player.moveStrafing == 0.0f ? 0.02035f : 0.02f;
        }
    }
}

