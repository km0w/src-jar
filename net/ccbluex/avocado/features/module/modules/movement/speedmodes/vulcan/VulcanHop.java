/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.vulcan;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/vulcan/VulcanHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class VulcanHop
extends SpeedMode {
    @NotNull
    public static final VulcanHop INSTANCE = new VulcanHop();

    private VulcanHop() {
        super("VulcanHop");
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
            if (player.isAirBorne && player.fallDistance > 2.0f) {
                this.getMc().timer.timerSpeed = 1.0f;
                return;
            }
            if (player.onGround) {
                PlayerExtensionKt.tryJump(player);
                if (player.motionY > 0.0) {
                    this.getMc().timer.timerSpeed = 1.1453f;
                }
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.4815f, false, null, 0.0, 14, null);
            } else if (player.motionY < 0.0) {
                this.getMc().timer.timerSpeed = 0.9185f;
            }
        } else {
            this.getMc().timer.timerSpeed = 1.0f;
        }
    }
}

