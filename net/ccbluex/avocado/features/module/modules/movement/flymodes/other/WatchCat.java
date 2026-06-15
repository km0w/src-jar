/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/WatchCat;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class WatchCat
extends FlyMode {
    @NotNull
    public static final WatchCat INSTANCE = new WatchCat();

    private WatchCat() {
        super("WatchCat");
    }

    @Override
    public void onUpdate() {
        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.15f, false, null, 0.0, 14, null);
        this.getMc().thePlayer.setSprinting(true);
        if (this.getMc().thePlayer.posY < Fly.INSTANCE.getStartY() + (double)2) {
            this.getMc().thePlayer.motionY = RandomUtils.nextDouble$default(RandomUtils.INSTANCE, 0.0, 0.5, 1, null);
            return;
        }
        if (Fly.INSTANCE.getStartY() > this.getMc().thePlayer.posY) {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            PlayerExtensionKt.stopXZ(entityPlayerSP);
        }
    }
}

