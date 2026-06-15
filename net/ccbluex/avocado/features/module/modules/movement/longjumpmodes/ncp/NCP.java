/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.ncp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.modules.movement.LongJump;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.LongJumpMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/ncp/NCP;", "Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/LongJumpMode;", "<init>", "()V", "onUpdate", "", "onMove", "event", "Lnet/ccbluex/avocado/event/MoveEvent;", "Avocado"})
public final class NCP
extends LongJumpMode {
    @NotNull
    public static final NCP INSTANCE = new NCP();

    private NCP() {
        super("NCP");
    }

    @Override
    public void onUpdate() {
        MovementUtils.INSTANCE.setSpeed(MovementUtils.INSTANCE.getSpeed() * (LongJump.INSTANCE.getCanBoost() ? LongJump.INSTANCE.getNcpBoost() : 1.0f));
        LongJump.INSTANCE.setCanBoost(false);
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!PlayerExtensionKt.isMoving(this.getMc().thePlayer) && LongJump.INSTANCE.getJumped()) {
            this.getMc().thePlayer.motionX = 0.0;
            this.getMc().thePlayer.motionZ = 0.0;
            event2.zeroXZ();
        }
    }
}

