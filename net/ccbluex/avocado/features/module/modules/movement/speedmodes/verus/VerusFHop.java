/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.verus;

import kotlin.Metadata;
import kotlin.Unit;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/verus/VerusFHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onMotion", "", "Avocado"})
public final class VerusFHop
extends SpeedMode {
    @NotNull
    public static final VerusFHop INSTANCE = new VerusFHop();

    private VerusFHop() {
        super("VerusFHop");
    }

    @Override
    public void onMotion() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.onGround) {
            Unit unit = !(player.movementInput.moveForward == 0.0f) && !(player.movementInput.moveStrafe == 0.0f) ? MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.4825f, false, null, 0.0, 14, null) : MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.535f, false, null, 0.0, 14, null);
            PlayerExtensionKt.tryJump(player);
            v2 = Unit.INSTANCE;
        } else {
            v2 = !(player.movementInput.moveForward == 0.0f) && !(player.movementInput.moveStrafe == 0.0f) ? MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.334f, false, null, 0.0, 14, null) : MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.3345f, false, null, 0.0, 14, null);
        }
    }
}

