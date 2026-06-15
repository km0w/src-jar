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
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/aac/AAC1910;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "jump", "", "onEnable", "", "onUpdate", "onRender3D", "event", "Lnet/ccbluex/avocado/event/Render3DEvent;", "Avocado"})
public final class AAC1910
extends FlyMode {
    @NotNull
    public static final AAC1910 INSTANCE = new AAC1910();
    private static double jump;

    private AAC1910() {
        super("AAC1.9.10");
    }

    @Override
    public void onEnable() {
        jump = 3.8;
    }

    @Override
    public void onUpdate() {
        if (this.getMc().gameSettings.keyBindJump.isKeyDown()) {
            jump += 0.2;
        }
        if (this.getMc().gameSettings.keyBindSneak.isKeyDown()) {
            jump -= 0.2;
        }
        if (Fly.INSTANCE.getStartY() + jump > this.getMc().thePlayer.posY) {
            PacketUtils.sendPacket$default(new C03PacketPlayer(true), false, 2, null);
            this.getMc().thePlayer.motionY = 0.8;
            MovementUtils.strafe$default(MovementUtils.INSTANCE, Fly.INSTANCE.getAacSpeed(), false, null, 0.0, 14, null);
        }
        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
    }

    @Override
    public void onRender3D(@NotNull Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        RenderUtils.INSTANCE.drawPlatform(Fly.INSTANCE.getStartY() + jump, new Color(0, 0, 255, 90), 1.0);
    }
}

