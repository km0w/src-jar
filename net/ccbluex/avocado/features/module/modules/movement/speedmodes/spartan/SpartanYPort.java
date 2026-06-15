/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.spartan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/spartan/SpartanYPort;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "airMoves", "", "onMotion", "", "Avocado"})
public final class SpartanYPort
extends SpeedMode {
    @NotNull
    public static final SpartanYPort INSTANCE = new SpartanYPort();
    private static int airMoves;

    private SpartanYPort() {
        super("SpartanYPort");
    }

    @Override
    public void onMotion() {
        if (this.getMc().gameSettings.keyBindForward.isKeyDown()) {
            if (this.getMc().thePlayer.onGround) {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                PlayerExtensionKt.tryJump(entityPlayerSP);
                airMoves = 0;
            } else {
                this.getMc().timer.timerSpeed = 1.08f;
                if (airMoves >= 3) {
                    this.getMc().thePlayer.jumpMovementFactor = 0.0275f;
                }
                if (airMoves >= 4 && airMoves % 2 == 0) {
                    this.getMc().thePlayer.motionY = -0.32 - RandomUtils.nextDouble$default(RandomUtils.INSTANCE, 0.0, 0.009, 1, null);
                    this.getMc().thePlayer.jumpMovementFactor = 0.0238f;
                }
                int n = airMoves;
                airMoves = n + 1;
            }
        }
    }
}

