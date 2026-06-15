/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.nowebmodes.intave;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.NoWebMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/intave/IntaveNew;", "Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/NoWebMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class IntaveNew
extends NoWebMode {
    @NotNull
    public static final IntaveNew INSTANCE = new IntaveNew();

    private IntaveNew() {
        super("IntaveNew");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!thePlayer.isInWeb) {
            return;
        }
        if (PlayerExtensionKt.isMoving(thePlayer) && thePlayer.moveStrafing == 0.0f && thePlayer.onGround) {
            if (this.getMc().thePlayer.ticksExisted % 3 == 0) {
                v1 = MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.734f, false, null, 0.0, 14, null);
            } else {
                EntityPlayerSP entityPlayerSP2 = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP2, "thePlayer");
                PlayerExtensionKt.tryJump(entityPlayerSP2);
                v1 = MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.346f, false, null, 0.0, 14, null);
            }
        }
    }
}

