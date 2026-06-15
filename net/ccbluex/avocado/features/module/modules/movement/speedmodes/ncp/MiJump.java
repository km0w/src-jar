/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/MiJump;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onMotion", "", "Avocado"})
public final class MiJump
extends SpeedMode {
    @NotNull
    public static final MiJump INSTANCE = new MiJump();

    private MiJump() {
        super("MiJump");
    }

    @Override
    public void onMotion() {
        if (!PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
            return;
        }
        if (this.getMc().thePlayer.onGround && !this.getMc().thePlayer.movementInput.jump) {
            double maxSpeed;
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionY += 0.1;
            double multiplier = 1.8;
            EntityPlayerSP entityPlayerSP2 = this.getMc().thePlayer;
            entityPlayerSP2.motionX *= multiplier;
            entityPlayerSP2 = this.getMc().thePlayer;
            entityPlayerSP2.motionZ *= multiplier;
            float currentSpeed = MovementUtils.INSTANCE.getSpeed();
            if ((double)currentSpeed > (maxSpeed = 0.66)) {
                this.getMc().thePlayer.motionX = this.getMc().thePlayer.motionX / (double)currentSpeed * maxSpeed;
                this.getMc().thePlayer.motionZ = this.getMc().thePlayer.motionZ / (double)currentSpeed * maxSpeed;
            }
        }
        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
    }
}

