/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.nowebmodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.NoWebMode;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/aac/AAC;", "Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/NoWebMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class AAC
extends NoWebMode {
    @NotNull
    public static final AAC INSTANCE = new AAC();

    private AAC() {
        super("AAC");
    }

    @Override
    public void onUpdate() {
        if (!this.getMc().thePlayer.isInWeb) {
            return;
        }
        this.getMc().thePlayer.jumpMovementFactor = 0.59f;
        if (!this.getMc().gameSettings.keyBindSneak.isKeyDown()) {
            this.getMc().thePlayer.motionY = 0.0;
        }
    }
}

