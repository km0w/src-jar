/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.timing.TickTimer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/CubeCraft;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "tickTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "onUpdate", "", "onMove", "event", "Lnet/ccbluex/avocado/event/MoveEvent;", "Avocado"})
public final class CubeCraft
extends FlyMode {
    @NotNull
    public static final CubeCraft INSTANCE = new CubeCraft();
    @NotNull
    private static final TickTimer tickTimer = new TickTimer();

    private CubeCraft() {
        super("CubeCraft");
    }

    @Override
    public void onUpdate() {
        this.getMc().timer.timerSpeed = 0.6f;
        tickTimer.update();
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        double yaw = MathExtensionsKt.toRadiansD(this.getMc().thePlayer.rotationYaw);
        if (tickTimer.hasTimePassed(2)) {
            event2.setX(-Math.sin(yaw) * 2.4);
            event2.setZ(Math.cos(yaw) * 2.4);
            tickTimer.reset();
        } else {
            event2.setX(-Math.sin(yaw) * 0.2);
            event2.setZ(Math.cos(yaw) * 0.2);
        }
    }
}

