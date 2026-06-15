/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/OnGround;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onMotion", "", "Avocado"})
public final class OnGround
extends SpeedMode {
    @NotNull
    public static final OnGround INSTANCE = new OnGround();

    private OnGround() {
        super("OnGround");
    }

    @Override
    public void onMotion() {
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        if (thePlayer == null || !PlayerExtensionKt.isMoving(thePlayer)) {
            return;
        }
        if ((double)thePlayer.fallDistance > 3.994) {
            return;
        }
        if (thePlayer.isInWater() || thePlayer.isOnLadder() || thePlayer.isCollidedHorizontally) {
            return;
        }
        thePlayer.posY -= (double)0.3993f;
        thePlayer.motionY = -1000.0;
        thePlayer.cameraPitch = 0.3f;
        thePlayer.distanceWalkedModified = 44.0f;
        this.getMc().timer.timerSpeed = 1.0f;
        if (thePlayer.onGround) {
            thePlayer.posY += (double)0.3993f;
            thePlayer.motionY = 0.3993f;
            thePlayer.distanceWalkedOnStepModified = 44.0f;
            thePlayer.motionX *= (double)1.59f;
            thePlayer.motionZ *= (double)1.59f;
            thePlayer.cameraPitch = 0.0f;
            this.getMc().timer.timerSpeed = 1.199f;
        }
    }
}

