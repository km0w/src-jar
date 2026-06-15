/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.intave;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/intave/IntaveHop14;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "BOOST_CONSTANT", "", "onUpdate", "", "Avocado"})
public final class IntaveHop14
extends SpeedMode {
    @NotNull
    public static final IntaveHop14 INSTANCE = new IntaveHop14();
    private static final double BOOST_CONSTANT = 0.003;

    private IntaveHop14() {
        super("IntaveHop14");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!PlayerExtensionKt.isMoving(player) || PlayerExtensionKt.isInLiquid(player) || player.isInWeb || player.isOnLadder()) {
            return;
        }
        if (player.onGround) {
            player.motionY = 0.42 - (Speed.INSTANCE.getIntaveLowHop() ? 1.7E-14 : 0.0);
            if (player.isSprinting()) {
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, Speed.INSTANCE.getStrafeStrength(), 7, null);
            }
            this.getMc().timer.timerSpeed = Speed.INSTANCE.getGroundTimer();
        } else {
            this.getMc().timer.timerSpeed = Speed.INSTANCE.getAirTimer();
        }
        if (Speed.INSTANCE.getBoost() && player.motionY > 0.003 && player.isSprinting()) {
            player.motionX *= (double)1.0f + 0.003 * (double)Speed.INSTANCE.getInitialBoostMultiplier();
            player.motionZ *= (double)1.0f + 0.003 * (double)Speed.INSTANCE.getInitialBoostMultiplier();
        }
    }
}

