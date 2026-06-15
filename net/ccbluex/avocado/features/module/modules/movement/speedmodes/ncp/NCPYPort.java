/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/NCPYPort;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "jumps", "", "onMotion", "", "Avocado"})
public final class NCPYPort
extends SpeedMode {
    @NotNull
    public static final NCPYPort INSTANCE = new NCPYPort();
    private static int jumps;

    private NCPYPort() {
        super("NCPYPort");
    }

    @Override
    public void onMotion() {
        block8: {
            block7: {
                if (this.getMc().thePlayer.isOnLadder()) break block7;
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                if (!PlayerExtensionKt.isInLiquid(entityPlayerSP) && !this.getMc().thePlayer.isInWeb && PlayerExtensionKt.isMoving(this.getMc().thePlayer) && !this.getMc().thePlayer.isInWater()) break block8;
            }
            return;
        }
        if (jumps >= 4 && this.getMc().thePlayer.onGround) {
            jumps = 0;
        }
        if (this.getMc().thePlayer.onGround) {
            this.getMc().thePlayer.motionY = jumps <= 1 ? 0.42 : 0.4;
            float f = MathExtensionsKt.toRadians(this.getMc().thePlayer.rotationYaw);
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionX -= (double)((float)Math.sin(f) * 0.2f);
            entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionZ += (double)((float)Math.cos(f) * 0.2f);
            int n = jumps;
            jumps = n + 1;
        } else if (jumps <= 1) {
            this.getMc().thePlayer.motionY = -5.0;
        }
        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
    }
}

