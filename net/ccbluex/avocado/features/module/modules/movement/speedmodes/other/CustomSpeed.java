/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.FallingPlayer;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemBucketMilk;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/other/CustomSpeed;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onMotion", "", "onEnable", "Avocado"})
public final class CustomSpeed
extends SpeedMode {
    @NotNull
    public static final CustomSpeed INSTANCE = new CustomSpeed();

    private CustomSpeed() {
        super("Custom");
    }

    @Override
    public void onMotion() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        ItemStack heldItem = player.getHeldItem();
        FallingPlayer fallingPlayer = FallingPlayer.Companion.invoke();
        if (Speed.INSTANCE.getNotOnVoid() && fallingPlayer.findCollision(500) == null || Speed.INSTANCE.getNotOnFalling() && player.fallDistance > 2.5f || Speed.INSTANCE.getNotOnConsuming() && player.isUsingItem() && (heldItem.getItem() instanceof ItemFood || heldItem.getItem() instanceof ItemPotion || heldItem.getItem() instanceof ItemBucketMilk)) {
            if (player.onGround) {
                PlayerExtensionKt.tryJump(player);
            }
            this.getMc().timer.timerSpeed = 1.0f;
            return;
        }
        if (PlayerExtensionKt.isMoving(player)) {
            if (player.onGround) {
                if (Speed.INSTANCE.getCustomGroundStrafe() > 0.0f) {
                    MovementUtils.strafe$default(MovementUtils.INSTANCE, Speed.INSTANCE.getCustomGroundStrafe(), false, null, 0.0, 14, null);
                }
                this.getMc().timer.timerSpeed = Speed.INSTANCE.getCustomGroundTimer();
                player.motionY = Speed.INSTANCE.getCustomY();
            } else {
                if (Speed.INSTANCE.getCustomAirStrafe() > 0.0f) {
                    MovementUtils.strafe$default(MovementUtils.INSTANCE, Speed.INSTANCE.getCustomAirStrafe(), false, null, 0.0, 14, null);
                }
                this.getMc().timer.timerSpeed = player.ticksExisted % Speed.INSTANCE.getCustomAirTimerTick() == 0 ? Speed.INSTANCE.getCustomAirTimer() : 1.0f;
            }
        }
    }

    @Override
    public void onEnable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Speed.INSTANCE.getResetXZ()) {
            PlayerExtensionKt.stopXZ(player);
        }
        if (Speed.INSTANCE.getResetY()) {
            PlayerExtensionKt.stopY(player);
        }
        super.onEnable();
    }
}

