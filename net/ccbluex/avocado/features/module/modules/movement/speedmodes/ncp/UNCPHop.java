/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/UNCPHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "speed", "", "tick", "", "onUpdate", "", "onDisable", "Avocado"})
public final class UNCPHop
extends SpeedMode {
    @NotNull
    public static final UNCPHop INSTANCE = new UNCPHop();
    private static float speed;
    private static int tick;

    private UNCPHop() {
        super("UNCPHop");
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
            if (player.onGround) {
                speed = player.isPotionActive(Potion.moveSpeed) && player.getActivePotionEffect(Potion.moveSpeed).getAmplifier() >= 1 ? 0.4563f : 0.3385f;
                PlayerExtensionKt.tryJump(player);
            } else {
                speed *= 0.98f;
            }
            if (player.isAirBorne && player.fallDistance > 2.0f) {
                this.getMc().timer.timerSpeed = 1.0f;
                return;
            }
            MovementUtils.strafe$default(MovementUtils.INSTANCE, speed, false, null, 0.0, 12, null);
            if (!player.onGround && ++tick % 3 == 0) {
                this.getMc().timer.timerSpeed = 1.0815f;
                tick = 0;
            } else {
                this.getMc().timer.timerSpeed = 0.9598f;
            }
        } else {
            this.getMc().timer.timerSpeed = 1.0f;
        }
    }

    @Override
    public void onDisable() {
        this.getMc().timer.timerSpeed = 1.0f;
    }
}

