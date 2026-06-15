/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/KeepAlive;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class KeepAlive
extends FlyMode {
    @NotNull
    public static final KeepAlive INSTANCE = new KeepAlive();

    private KeepAlive() {
        super("KeepAlive");
    }

    @Override
    public void onUpdate() {
        PacketUtils.sendPacket$default(new C00PacketKeepAlive(), false, 2, null);
        this.getMc().thePlayer.capabilities.isFlying = false;
        this.getMc().thePlayer.motionY = this.getMc().gameSettings.keyBindJump.isKeyDown() ? (double)Fly.INSTANCE.getVanillaSpeed() : (this.getMc().gameSettings.keyBindSneak.isKeyDown() ? -((double)Fly.INSTANCE.getVanillaSpeed()) : 0.0);
        MovementUtils.strafe$default(MovementUtils.INSTANCE, Fly.INSTANCE.getVanillaSpeed(), true, null, 0.0, 12, null);
    }
}

