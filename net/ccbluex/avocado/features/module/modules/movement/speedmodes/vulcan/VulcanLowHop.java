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

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/vulcan/VulcanLowHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class VulcanLowHop
extends SpeedMode {
    @NotNull
    public static final VulcanLowHop INSTANCE = new VulcanLowHop();

    private VulcanLowHop() {
        super("VulcanLowHop");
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
            if (!player.onGround && (double)player.fallDistance > 1.1) {
                this.getMc().timer.timerSpeed = 1.0f;
                player.motionY = -0.25;
                return;
            }
            if (player.onGround) {
                PlayerExtensionKt.tryJump(player);
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.4815f, false, null, 0.0, 14, null);
                this.getMc().timer.timerSpeed = 1.263f;
            } else if (player.ticksExisted % 4 == 0) {
                player.motionY = player.ticksExisted % 3 == 0 ? -0.01 / player.motionY : -player.motionY / player.posY;
                this.getMc().timer.timerSpeed = 0.8985f;
            }
        } else {
            this.getMc().timer.timerSpeed = 1.0f;
        }
    }
}

