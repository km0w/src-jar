/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.EnumParticleTypes;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/Jetpack;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class Jetpack
extends FlyMode {
    @NotNull
    public static final Jetpack INSTANCE = new Jetpack();

    private Jetpack() {
        super("Jetpack");
    }

    @Override
    public void onUpdate() {
        if (!this.getMc().gameSettings.keyBindJump.isKeyDown()) {
            return;
        }
        this.getMc().effectRenderer.spawnEffectParticle(EnumParticleTypes.FLAME.getParticleID(), this.getMc().thePlayer.posX, this.getMc().thePlayer.posY + 0.2, this.getMc().thePlayer.posZ, -this.getMc().thePlayer.motionX, -0.5, -this.getMc().thePlayer.motionZ, new int[0]);
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        entityPlayerSP.motionY += 0.15;
        entityPlayerSP = this.getMc().thePlayer;
        entityPlayerSP.motionX *= 1.1;
        entityPlayerSP = this.getMc().thePlayer;
        entityPlayerSP.motionZ *= 1.1;
    }
}

