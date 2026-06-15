/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.spectre;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/spectre/SpectreOnGround;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "speedUp", "", "onMove", "", "event", "Lnet/ccbluex/avocado/event/MoveEvent;", "Avocado"})
public final class SpectreOnGround
extends SpeedMode {
    @NotNull
    public static final SpectreOnGround INSTANCE = new SpectreOnGround();
    private static int speedUp;

    private SpectreOnGround() {
        super("SpectreOnGround");
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!PlayerExtensionKt.isMoving(this.getMc().thePlayer) || this.getMc().thePlayer.movementInput.jump) {
            return;
        }
        if (speedUp >= 10) {
            if (this.getMc().thePlayer.onGround) {
                this.getMc().thePlayer.motionX = 0.0;
                this.getMc().thePlayer.motionZ = 0.0;
                speedUp = 0;
            }
            return;
        }
        if (this.getMc().thePlayer.onGround && this.getMc().gameSettings.keyBindForward.isKeyDown()) {
            float f = MathExtensionsKt.toRadians(this.getMc().thePlayer.rotationYaw);
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionX -= (double)((float)Math.sin(f) * 0.145f);
            entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionZ += (double)((float)Math.cos(f) * 0.145f);
            event2.setX(this.getMc().thePlayer.motionX);
            event2.setY(0.005);
            event2.setZ(this.getMc().thePlayer.motionZ);
            int n = speedUp;
            speedUp = n + 1;
        }
    }
}

