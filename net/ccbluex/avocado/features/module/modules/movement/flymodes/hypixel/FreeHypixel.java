/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.hypixel;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/hypixel/FreeHypixel;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "timer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "startYaw", "", "startPitch", "onEnable", "", "onUpdate", "onMove", "event", "Lnet/ccbluex/avocado/event/MoveEvent;", "Avocado"})
public final class FreeHypixel
extends FlyMode {
    @NotNull
    public static final FreeHypixel INSTANCE = new FreeHypixel();
    @NotNull
    private static final TickTimer timer = new TickTimer();
    private static float startYaw;
    private static float startPitch;

    private FreeHypixel() {
        super("FreeHypixel");
    }

    @Override
    public void onEnable() {
        timer.reset();
        this.getMc().thePlayer.setPositionAndUpdate(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY + 0.42, this.getMc().thePlayer.posZ);
        startYaw = this.getMc().thePlayer.rotationYaw;
        startPitch = this.getMc().thePlayer.rotationPitch;
    }

    @Override
    public void onUpdate() {
        if (timer.hasTimePassed(10)) {
            this.getMc().thePlayer.capabilities.isFlying = true;
            return;
        }
        this.getMc().thePlayer.rotationYaw = startYaw;
        this.getMc().thePlayer.rotationPitch = startPitch;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        PlayerExtensionKt.stop(entityPlayerSP);
        if (Fly.INSTANCE.getStartY() == new BigDecimal(this.getMc().thePlayer.posY).setScale(3, RoundingMode.HALF_DOWN).doubleValue()) {
            timer.update();
        }
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!timer.hasTimePassed(10)) {
            event2.zero();
        }
    }
}

