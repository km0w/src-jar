/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.spectre;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/spectre/SpectreLowHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onMotion", "", "Avocado"})
public final class SpectreLowHop
extends SpeedMode {
    @NotNull
    public static final SpectreLowHop INSTANCE = new SpectreLowHop();

    private SpectreLowHop() {
        super("SpectreLowHop");
    }

    @Override
    public void onMotion() {
        if (!PlayerExtensionKt.isMoving(this.getMc().thePlayer) || this.getMc().thePlayer.movementInput.jump) {
            return;
        }
        if (this.getMc().thePlayer.onGround) {
            MovementUtils.strafe$default(MovementUtils.INSTANCE, 1.1f, false, null, 0.0, 14, null);
            this.getMc().thePlayer.motionY = 0.15;
            return;
        }
        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
    }
}

