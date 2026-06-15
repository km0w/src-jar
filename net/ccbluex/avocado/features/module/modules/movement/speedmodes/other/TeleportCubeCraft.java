/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/other/TeleportCubeCraft;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "timer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onMove", "", "event", "Lnet/ccbluex/avocado/event/MoveEvent;", "Avocado"})
public final class TeleportCubeCraft
extends SpeedMode {
    @NotNull
    public static final TeleportCubeCraft INSTANCE = new TeleportCubeCraft();
    @NotNull
    private static final MSTimer timer = new MSTimer();

    private TeleportCubeCraft() {
        super("TeleportCubeCraft");
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (PlayerExtensionKt.isMoving(this.getMc().thePlayer) && this.getMc().thePlayer.onGround && timer.hasTimePassed(300)) {
            double yaw = MovementUtils.INSTANCE.getDirection();
            float length = Speed.INSTANCE.getCubecraftPortLength();
            event2.setX(-Math.sin(yaw) * (double)length);
            event2.setZ(Math.cos(yaw) * (double)length);
            timer.reset();
        }
    }
}

