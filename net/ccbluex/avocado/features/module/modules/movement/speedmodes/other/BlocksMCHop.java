/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.other;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/other/BlocksMCHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class BlocksMCHop
extends SpeedMode {
    @NotNull
    public static final BlocksMCHop INSTANCE = new BlocksMCHop();

    private BlocksMCHop() {
        super("BlocksMCHop");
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
            } else {
                if (Speed.INSTANCE.getFullStrafe()) {
                    MovementUtils.strafe$default(MovementUtils.INSTANCE, MovementUtils.INSTANCE.getSpeed() - 0.004f, false, null, 0.0, 14, null);
                } else if (PlayerExtensionKt.getAirTicks(player) >= 6) {
                    MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
                }
                PotionEffect potionEffect = player.getActivePotionEffect(Potion.moveSpeed);
                if ((potionEffect != null ? potionEffect.getAmplifier() : 0) > 0 && PlayerExtensionKt.getAirTicks(player) == 3) {
                    player.motionX *= 1.12;
                    player.motionZ *= 1.12;
                }
                if (Speed.INSTANCE.getBmcLowHop() && PlayerExtensionKt.getAirTicks(player) == 4) {
                    if (Speed.INSTANCE.getSafeY()) {
                        if (player.posY % 1.0 == 0.16610926093821377) {
                            player.motionY = -0.09800000190734863;
                        }
                    } else {
                        player.motionY = -0.09800000190734863;
                    }
                }
                if (player.hurtTime == 9 && Speed.INSTANCE.getBmcDamageBoost()) {
                    MovementUtils.strafe$default(MovementUtils.INSTANCE, RangesKt.coerceAtLeast(MovementUtils.INSTANCE.getSpeed(), 0.7f), false, null, 0.0, 14, null);
                }
                if (Speed.INSTANCE.getDamageLowHop() && player.hurtTime >= 1 && player.motionY > 0.0) {
                    player.motionY -= 0.15;
                }
            }
        }
    }
}

