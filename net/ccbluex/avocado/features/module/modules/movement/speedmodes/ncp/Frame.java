/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/Frame;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "motionTicks", "", "move", "", "tickTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "onMotion", "", "Avocado"})
public final class Frame
extends SpeedMode {
    @NotNull
    public static final Frame INSTANCE = new Frame();
    private static int motionTicks;
    private static boolean move;
    @NotNull
    private static final TickTimer tickTimer;

    private Frame() {
        super("Frame");
    }

    @Override
    public void onMotion() {
        if (PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
            double speed = 4.25;
            if (this.getMc().thePlayer.onGround) {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                PlayerExtensionKt.tryJump(entityPlayerSP);
                if (motionTicks == 1) {
                    tickTimer.reset();
                    if (move) {
                        this.getMc().thePlayer.motionX = 0.0;
                        this.getMc().thePlayer.motionZ = 0.0;
                        move = false;
                    }
                    motionTicks = 0;
                } else {
                    motionTicks = 1;
                }
            } else if (!move && motionTicks == 1 && tickTimer.hasTimePassed(5)) {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                entityPlayerSP.motionX *= speed;
                entityPlayerSP = this.getMc().thePlayer;
                entityPlayerSP.motionZ *= speed;
                move = true;
            }
            if (!this.getMc().thePlayer.onGround) {
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
            }
            tickTimer.update();
        }
    }

    static {
        tickTimer = new TickTimer();
    }
}

