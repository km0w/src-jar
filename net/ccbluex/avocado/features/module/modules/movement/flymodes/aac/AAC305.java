/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/aac/AAC305;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "tick", "", "onUpdate", "", "Avocado"})
public final class AAC305
extends FlyMode {
    @NotNull
    public static final AAC305 INSTANCE = new AAC305();
    private static int tick;

    private AAC305() {
        super("AAC3.0.5");
    }

    @Override
    public void onUpdate() {
        if (tick == 2) {
            this.getMc().thePlayer.motionY = 0.1;
        } else if (tick > 2) {
            tick = 0;
        }
        if (Fly.INSTANCE.getAacFast()) {
            this.getMc().thePlayer.jumpMovementFactor = this.getMc().thePlayer.movementInput.moveStrafe == 0.0f ? 0.08f : 0.0f;
        }
        int n = tick;
        tick = n + 1;
    }
}

