/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.aac;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.render.RenderUtils;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/aac/AAC3312;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onUpdate", "", "onRender3D", "event", "Lnet/ccbluex/avocado/event/Render3DEvent;", "Avocado"})
public final class AAC3312
extends FlyMode {
    @NotNull
    public static final AAC3312 INSTANCE = new AAC3312();

    private AAC3312() {
        super("AAC3.3.12");
    }

    @Override
    public void onUpdate() {
        if (this.getMc().thePlayer.posY < -70.0) {
            this.getMc().thePlayer.motionY = Fly.INSTANCE.getAacMotion();
        }
        this.getMc().timer.timerSpeed = 1.0f;
        if (Keyboard.isKeyDown(29)) {
            this.getMc().timer.timerSpeed = 0.2f;
            this.getMc().rightClickDelayTimer = 0;
        }
    }

    @Override
    public void onRender3D(@NotNull Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        RenderUtils.INSTANCE.drawPlatform(-70.0, new Color(0, 0, 255, 90), 1.0);
    }
}

