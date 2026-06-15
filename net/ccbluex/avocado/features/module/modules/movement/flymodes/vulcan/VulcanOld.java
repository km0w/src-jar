/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.vulcan;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/vulcan/VulcanOld;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class VulcanOld
extends FlyMode {
    @NotNull
    public static final VulcanOld INSTANCE = new VulcanOld();

    private VulcanOld() {
        super("VulcanOld");
    }

    @Override
    public void onUpdate() {
        if (!this.getMc().thePlayer.onGround && this.getMc().thePlayer.fallDistance > 0.0f) {
            if (this.getMc().thePlayer.ticksExisted % 2 == 0) {
                this.getMc().thePlayer.motionY = -0.1;
                this.getMc().thePlayer.jumpMovementFactor = 0.0265f;
            } else {
                this.getMc().thePlayer.motionY = -0.16;
                this.getMc().thePlayer.jumpMovementFactor = 0.0265f;
            }
        }
    }
}

