/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.verus;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/verus/VerusLowHopNew;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "speed", "", "onUpdate", "", "Avocado"})
public final class VerusLowHopNew
extends SpeedMode {
    @NotNull
    public static final VerusLowHopNew INSTANCE = new VerusLowHopNew();
    private static float speed;

    private VerusLowHopNew() {
        super("VerusLowHopNew");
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
                PlayerExtensionKt.tryJump(player);
                if (player.isPotionActive(Potion.moveSpeed)) {
                    int amplifier = player.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
                    speed = amplifier == 1 ? 0.55f : (amplifier >= 2 ? 0.7f : 0.33f);
                }
                speed = player.isPotionActive(Potion.moveSlowdown) && player.getActivePotionEffect(Potion.moveSlowdown).getAmplifier() == 1 ? 0.3f : 0.33f;
            } else {
                if (PlayerExtensionKt.getAirTicks(player) <= 1) {
                    this.getMc().thePlayer.motionY = -0.09800000190734863;
                }
                speed *= 0.99f;
            }
            MovementUtils.strafe$default(MovementUtils.INSTANCE, speed, false, null, 0.0, 12, null);
        }
    }
}

