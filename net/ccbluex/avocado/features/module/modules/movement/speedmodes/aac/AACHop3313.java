/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.aac;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.block.BlockCarpet;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/aac/AACHop3313;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "onDisable", "Avocado"})
public final class AACHop3313
extends SpeedMode {
    @NotNull
    public static final AACHop3313 INSTANCE = new AACHop3313();

    private AACHop3313() {
        super("AACHop3.3.13");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!PlayerExtensionKt.isMoving(thePlayer) || PlayerExtensionKt.isInLiquid(thePlayer) || thePlayer.isOnLadder() || thePlayer.isRiding() || thePlayer.hurtTime > 0) {
            return;
        }
        if (thePlayer.onGround && thePlayer.isCollidedVertically) {
            float yawRad = MathExtensionsKt.toRadians(thePlayer.rotationYaw);
            thePlayer.motionX -= (double)((float)Math.sin(yawRad) * 0.202f);
            thePlayer.motionZ += (double)((float)Math.cos(yawRad) * 0.202f);
            thePlayer.motionY = 0.405;
            EventManager.INSTANCE.call((Event)new JumpEvent(0.405f, EventState.PRE));
            MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
        } else if (thePlayer.fallDistance < 0.31f) {
            BlockPos blockPos = thePlayer.getPosition();
            Intrinsics.checkNotNullExpressionValue(blockPos, "getPosition(...)");
            if (BlockExtensionKt.getBlock(blockPos) instanceof BlockCarpet) {
                return;
            }
            thePlayer.jumpMovementFactor = thePlayer.moveStrafing == 0.0f ? 0.027f : 0.021f;
            thePlayer.motionX *= 1.001;
            thePlayer.motionZ *= 1.001;
            if (!thePlayer.isCollidedHorizontally) {
                thePlayer.motionY -= (double)0.014999993f;
            }
        } else {
            thePlayer.jumpMovementFactor = 0.02f;
        }
    }

    @Override
    public void onDisable() {
        this.getMc().thePlayer.jumpMovementFactor = 0.02f;
    }
}

