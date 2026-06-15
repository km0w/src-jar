/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/Boost;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "motionDelay", "", "ground", "", "onMotion", "", "shouldSpeedUp", "", "Avocado"})
public final class Boost
extends SpeedMode {
    @NotNull
    public static final Boost INSTANCE = new Boost();
    private static int motionDelay;
    private static float ground;

    private Boost() {
        super("Boost");
    }

    @Override
    public void onMotion() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        double speed = 3.1981;
        double offset = 4.69;
        boolean shouldOffset = true;
        List<AxisAlignedBB> list = this.getMc().theWorld.getCollidingBoundingBoxes(thePlayer, thePlayer.getEntityBoundingBox().offset(thePlayer.motionX / offset, 0.0, thePlayer.motionZ / offset));
        Intrinsics.checkNotNullExpressionValue(list, "getCollidingBoundingBoxes(...)");
        if (!((Collection)list).isEmpty()) {
            shouldOffset = false;
        }
        if (thePlayer.onGround && ground < 1.0f) {
            ground += 0.2f;
        }
        if (!thePlayer.onGround) {
            ground = 0.0f;
        }
        if (ground == 1.0f && this.shouldSpeedUp()) {
            if (!thePlayer.isSprinting()) {
                offset += 0.8;
            }
            if (!(thePlayer.moveStrafing == 0.0f)) {
                speed -= 0.1;
                offset += 0.5;
            }
            if (thePlayer.isInWater()) {
                speed -= 0.1;
            }
            switch (++motionDelay) {
                case 1: {
                    thePlayer.motionX *= speed;
                    thePlayer.motionZ *= speed;
                    break;
                }
                case 2: {
                    thePlayer.motionX /= 1.458;
                    thePlayer.motionZ /= 1.458;
                    break;
                }
                case 4: {
                    if (shouldOffset) {
                        thePlayer.setPosition(thePlayer.posX + thePlayer.motionX / offset, thePlayer.posY, thePlayer.posZ + thePlayer.motionZ / offset);
                    }
                    motionDelay = 0;
                }
            }
        }
    }

    private final boolean shouldSpeedUp() {
        return !this.getMc().thePlayer.isInLava() && !this.getMc().thePlayer.isOnLadder() && !this.getMc().thePlayer.isSneaking() && PlayerExtensionKt.isMoving(this.getMc().thePlayer);
    }
}

