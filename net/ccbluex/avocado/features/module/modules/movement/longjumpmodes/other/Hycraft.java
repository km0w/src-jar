/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.LongJumpMode;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/other/Hycraft;", "Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/LongJumpMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class Hycraft
extends LongJumpMode {
    @NotNull
    public static final Hycraft INSTANCE = new Hycraft();

    private Hycraft() {
        super("Hycraft");
    }

    @Override
    public void onUpdate() {
        if (this.getMc().thePlayer.motionY < 0.0) {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionY *= (double)0.75f;
            this.getMc().thePlayer.jumpMovementFactor = 0.055f;
        } else {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionY += (double)0.02f;
            this.getMc().thePlayer.jumpMovementFactor = 0.08f;
        }
    }
}

