/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/NCPHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onEnable", "", "onDisable", "onUpdate", "Avocado"})
public final class NCPHop
extends SpeedMode {
    @NotNull
    public static final NCPHop INSTANCE = new NCPHop();

    private NCPHop() {
        super("NCPHop");
    }

    @Override
    public void onEnable() {
        this.getMc().timer.timerSpeed = 1.0865f;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        this.getMc().thePlayer.speedInAir = 0.02f;
        this.getMc().timer.timerSpeed = 1.0f;
        super.onDisable();
    }

    @Override
    public void onUpdate() {
        if (PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
            if (this.getMc().thePlayer.onGround) {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                PlayerExtensionKt.tryJump(entityPlayerSP);
                this.getMc().thePlayer.speedInAir = 0.0223f;
            }
            MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
        } else {
            this.getMc().thePlayer.motionX = 0.0;
            this.getMc().thePlayer.motionZ = 0.0;
        }
    }
}

