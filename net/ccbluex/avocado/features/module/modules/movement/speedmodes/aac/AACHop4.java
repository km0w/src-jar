/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/aac/AACHop4;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class AACHop4
extends SpeedMode {
    @NotNull
    public static final AACHop4 INSTANCE = new AACHop4();

    private AACHop4() {
        super("AACHop4");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        this.getMc().timer.timerSpeed = 1.0f;
        if (!PlayerExtensionKt.isMoving(thePlayer) || PlayerExtensionKt.isInLiquid(thePlayer) || thePlayer.isOnLadder() || thePlayer.isRiding()) {
            return;
        }
        if (thePlayer.onGround) {
            PlayerExtensionKt.tryJump(thePlayer);
        } else {
            this.getMc().timer.timerSpeed = (double)thePlayer.fallDistance <= 0.1 ? 1.5f : ((double)thePlayer.fallDistance < 1.3 ? 0.7f : 1.0f);
        }
    }
}

