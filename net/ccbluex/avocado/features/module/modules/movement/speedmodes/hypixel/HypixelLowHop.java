/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.hypixel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/hypixel/HypixelLowHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "onJump", "event", "Lnet/ccbluex/avocado/event/JumpEvent;", "Avocado"})
public final class HypixelLowHop
extends SpeedMode {
    @NotNull
    public static final HypixelLowHop INSTANCE = new HypixelLowHop();

    private HypixelLowHop() {
        super("HypixelLowHop");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!PlayerExtensionKt.isMoving(player) || (double)player.fallDistance > 1.2) {
            return;
        }
        if (player.onGround) {
            PlayerExtensionKt.tryJump(player);
            MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
            return;
        }
        switch (PlayerExtensionKt.getAirTicks(player)) {
            case 1: {
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
                break;
            }
            case 5: {
                player.motionY -= 0.1905189780583944;
                break;
            }
            case 4: {
                player.motionY -= 0.03;
                break;
            }
            case 6: {
                player.motionY *= 1.01;
                break;
            }
            case 7: {
                if (!Speed.INSTANCE.getGlide()) break;
                player.motionY /= 1.5;
            }
        }
        if (PlayerExtensionKt.getAirTicks(player) >= 7 && Speed.INSTANCE.getGlide()) {
            MovementUtils.strafe$default(MovementUtils.INSTANCE, RangesKt.coerceAtLeast(MovementUtils.INSTANCE.getSpeed(), 0.281f), false, null, 0.7, 6, null);
        }
        if (player.hurtTime == 9) {
            MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
        }
        PotionEffect potionEffect = player.getActivePotionEffect(Potion.moveSpeed);
        if ((potionEffect != null ? potionEffect.getAmplifier() : 0) == 2) {
            switch (PlayerExtensionKt.getAirTicks(player)) {
                case 1: 
                case 2: 
                case 5: 
                case 6: 
                case 8: {
                    player.motionX *= 1.2;
                    player.motionZ *= 1.2;
                }
            }
        }
    }

    @Override
    public void onJump(@NotNull JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!PlayerExtensionKt.isMoving(player)) {
            return;
        }
        PotionEffect potionEffect = player.getActivePotionEffect(Potion.moveSpeed);
        float atLeast = 0.281f + 0.13f * (float)(potionEffect != null ? potionEffect.getAmplifier() : 0);
        MovementUtils.strafe$default(MovementUtils.INSTANCE, RangesKt.coerceAtLeast(MovementUtils.INSTANCE.getSpeed(), atLeast), false, null, 0.0, 14, null);
    }
}

