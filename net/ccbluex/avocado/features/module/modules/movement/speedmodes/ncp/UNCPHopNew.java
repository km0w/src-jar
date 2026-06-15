/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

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

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/UNCPHopNew;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "airTick", "", "SPEED_VALUE", "", "BOOST_MULTIPLIER", "DAMAGE_BOOST_SPEED", "", "onUpdate", "", "calculateSpeed", "baseValue", "onDisable", "Avocado"})
public final class UNCPHopNew
extends SpeedMode {
    @NotNull
    public static final UNCPHopNew INSTANCE = new UNCPHopNew();
    private static int airTick;
    private static final double SPEED_VALUE = 0.199999999;
    private static final double BOOST_MULTIPLIER = 0.00718;
    private static final float DAMAGE_BOOST_SPEED = 0.5f;

    private UNCPHopNew() {
        super("UNCPHopNew");
    }

    @Override
    public void onUpdate() {
        int n;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.fallDistance > 2.0f) {
            if (this.getMc().timer.timerSpeed > 1.0f) {
                this.getMc().timer.timerSpeed = 1.0f;
            }
            return;
        }
        if (!PlayerExtensionKt.isMoving(player) || PlayerExtensionKt.isInLiquid(player) || player.isInWeb || player.isOnLadder()) {
            return;
        }
        if (player.onGround) {
            if (Speed.INSTANCE.getLowHop()) {
                player.motionY = 0.4;
            } else {
                PlayerExtensionKt.tryJump(player);
            }
            airTick = 0;
            return;
        }
        if (player.hurtTime <= 1 && (airTick = (n = airTick) + 1) == Speed.INSTANCE.getOnTick()) {
            MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
            player.motionY = -0.1523351824467155;
        }
        if (Speed.INSTANCE.getOnHurt()) {
            n = player.hurtTime;
            boolean bl = 2 <= n ? n < 5 : false;
            if (bl && player.motionY >= 0.0) {
                player.motionY -= 0.1;
            }
        }
        if (player.onGround) {
            MovementUtils.strafe$default(MovementUtils.INSTANCE, RangesKt.coerceAtLeast(MovementUtils.INSTANCE.getSpeed(), (float)this.calculateSpeed(0.281)), false, null, 0.0, 14, null);
        } else if (Speed.INSTANCE.getAirStrafe()) {
            MovementUtils.strafe$default(MovementUtils.INSTANCE, RangesKt.coerceAtLeast(MovementUtils.INSTANCE.getSpeed(), (float)this.calculateSpeed(0.2)), false, null, 0.7, 6, null);
        }
        if (Speed.INSTANCE.getTimerBoost()) {
            if (player.hurtTime <= 1) {
                switch (player.ticksExisted % 5) {
                    case 0: {
                        this.getMc().timer.timerSpeed = 1.025f;
                        break;
                    }
                    case 2: {
                        this.getMc().timer.timerSpeed = 1.08f;
                        break;
                    }
                    case 4: {
                        this.getMc().timer.timerSpeed = 1.0f;
                    }
                }
            } else if (player.hurtTime > 1) {
                this.getMc().timer.timerSpeed = 1.0f;
            }
        }
        if (Speed.INSTANCE.getShouldBoost()) {
            player.motionX *= 1.00718;
            player.motionZ *= 1.00718;
        }
        if (Speed.INSTANCE.getDamageBoost() && player.hurtTime >= 1) {
            MovementUtils.strafe$default(MovementUtils.INSTANCE, RangesKt.coerceAtLeast(MovementUtils.INSTANCE.getSpeed(), 0.5f), false, null, 0.0, 14, null);
        }
    }

    private final double calculateSpeed(double baseValue) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return 0.0;
        }
        EntityPlayerSP player = entityPlayerSP;
        PotionEffect potionEffect = player.getActivePotionEffect(Potion.moveSpeed);
        int speedAmplifier = potionEffect != null ? potionEffect.getAmplifier() : 0;
        return baseValue + 0.199999999 * (double)speedAmplifier;
    }

    @Override
    public void onDisable() {
        airTick = 0;
    }
}

