/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.vanilla;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/vanilla/Vanilla;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onMove", "", "event", "Lnet/ccbluex/avocado/event/MoveEvent;", "Avocado"})
public final class Vanilla
extends FlyMode {
    @NotNull
    public static final Vanilla INSTANCE = new Vanilla();

    private Vanilla() {
        super("Vanilla");
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        MovementUtils.strafe$default(MovementUtils.INSTANCE, Fly.INSTANCE.getVanillaSpeed(), true, event2, 0.0, 8, null);
        thePlayer.onGround = false;
        thePlayer.isInWeb = false;
        thePlayer.capabilities.isFlying = false;
        double ySpeed = 0.0;
        if (this.getMc().gameSettings.keyBindJump.isKeyDown()) {
            ySpeed += (double)Fly.INSTANCE.getVanillaSpeed();
        }
        if (this.getMc().gameSettings.keyBindSneak.isKeyDown()) {
            ySpeed -= (double)Fly.INSTANCE.getVanillaSpeed();
        }
        thePlayer.motionY = ySpeed;
        event2.setY(ySpeed);
        Fly.INSTANCE.handleVanillaKickBypass();
    }
}

