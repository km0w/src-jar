/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/aac/AACHop5;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class AACHop5
extends SpeedMode {
    @NotNull
    public static final AACHop5 INSTANCE = new AACHop5();

    private AACHop5() {
        super("AACHop5");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!PlayerExtensionKt.isMoving(thePlayer) || PlayerExtensionKt.isInLiquid(thePlayer) || thePlayer.isOnLadder() || thePlayer.isRiding()) {
            return;
        }
        if (thePlayer.onGround) {
            PlayerExtensionKt.tryJump(thePlayer);
            this.getMc().timer.timerSpeed = 0.9385f;
            thePlayer.speedInAir = 0.0201f;
        }
        if ((double)thePlayer.fallDistance < 2.5) {
            if ((double)thePlayer.fallDistance > 0.7) {
                if (thePlayer.ticksExisted % 3 == 0) {
                    this.getMc().timer.timerSpeed = 1.925f;
                } else if ((double)this.getMc().thePlayer.fallDistance < 1.25) {
                    this.getMc().timer.timerSpeed = 1.7975f;
                }
            }
            thePlayer.speedInAir = 0.02f;
        }
    }
}

