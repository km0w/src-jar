/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.LongJumpMode;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/other/Buzz;", "Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/LongJumpMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class Buzz
extends LongJumpMode {
    @NotNull
    public static final Buzz INSTANCE = new Buzz();

    private Buzz() {
        super("Buzz");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        entityPlayerSP.motionY += 0.4679942989799998;
        MovementUtils.INSTANCE.setSpeed(MovementUtils.INSTANCE.getSpeed() * 0.7578698f);
    }
}

