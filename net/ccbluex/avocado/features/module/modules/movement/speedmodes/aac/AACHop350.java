/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.aac;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/aac/AACHop350;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onMotion", "", "event", "Lnet/ccbluex/avocado/event/MotionEvent;", "onEnable", "onDisable", "Avocado"})
public final class AACHop350
extends SpeedMode {
    @NotNull
    public static final AACHop350 INSTANCE = new AACHop350();

    private AACHop350() {
        super("AACHop3.5.0");
    }

    public final void onMotion(@NotNull MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (event2.getEventState() == EventState.POST && PlayerExtensionKt.isMoving(thePlayer) && !PlayerExtensionKt.isInLiquid(thePlayer) && !this.getMc().thePlayer.isSneaking()) {
            thePlayer.jumpMovementFactor += 0.00208f;
            if (thePlayer.fallDistance <= 1.0f) {
                if (thePlayer.onGround) {
                    PlayerExtensionKt.tryJump(thePlayer);
                    thePlayer.motionX *= (double)1.0118f;
                    thePlayer.motionZ *= (double)1.0118f;
                } else {
                    thePlayer.motionY -= (double)0.0147f;
                    thePlayer.motionX *= (double)1.00138f;
                    thePlayer.motionZ *= (double)1.00138f;
                }
            }
        }
    }

    @Override
    public void onEnable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (thePlayer.onGround) {
            thePlayer.motionX = 0.0;
            thePlayer.motionZ = 0.0;
        }
    }

    @Override
    public void onDisable() {
        block0: {
            if (this.getMc().thePlayer == null) break block0;
            this.getMc().thePlayer.jumpMovementFactor = 0.02f;
        }
    }
}

