/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/aac/AAC3313;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "wasDead", "", "onUpdate", "", "onDisable", "Avocado"})
public final class AAC3313
extends FlyMode {
    @NotNull
    public static final AAC3313 INSTANCE = new AAC3313();
    private static boolean wasDead;

    private AAC3313() {
        super("AAC3.3.13");
    }

    @Override
    public void onUpdate() {
        if (this.getMc().thePlayer.isDead) {
            wasDead = true;
        }
        if (wasDead || this.getMc().thePlayer.onGround) {
            wasDead = false;
            this.getMc().thePlayer.motionY = Fly.INSTANCE.getAacMotion2();
            this.getMc().thePlayer.onGround = false;
        }
        this.getMc().timer.timerSpeed = 1.0f;
        if (Keyboard.isKeyDown(29)) {
            this.getMc().timer.timerSpeed = 0.2f;
            this.getMc().rightClickDelayTimer = 0;
        }
    }

    @Override
    public void onDisable() {
        wasDead = false;
    }
}

