/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/MineSecure;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "timer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onUpdate", "", "Avocado"})
public final class MineSecure
extends FlyMode {
    @NotNull
    public static final MineSecure INSTANCE = new MineSecure();
    @NotNull
    private static final MSTimer timer = new MSTimer();

    private MineSecure() {
        super("MineSecure");
    }

    @Override
    public void onUpdate() {
        this.getMc().thePlayer.capabilities.isFlying = false;
        this.getMc().thePlayer.motionY = this.getMc().gameSettings.keyBindSneak.isKeyDown() ? 0.0 : -0.01;
        MovementUtils.strafe$default(MovementUtils.INSTANCE, Fly.INSTANCE.getVanillaSpeed(), true, null, 0.0, 12, null);
        if (!timer.hasTimePassed(150) || !this.getMc().gameSettings.keyBindJump.isKeyDown()) {
            return;
        }
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNull(entityPlayerSP);
        double x = MathExtensionsKt.component1(entityPlayerSP);
        double y = MathExtensionsKt.component2(entityPlayerSP);
        double z = MathExtensionsKt.component3(entityPlayerSP);
        Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + (double)5, z, false), new C03PacketPlayer.C04PacketPlayerPosition(0.5, -1000.0, 0.5, false)};
        PacketUtils.sendPackets$default(packetArray, false, 2, null);
        double yaw = MathExtensionsKt.toRadiansD(this.getMc().thePlayer.rotationYaw);
        this.getMc().thePlayer.setPosition(x - Math.sin(yaw) * 0.4, y, z + Math.cos(yaw) * 0.4);
        timer.reset();
    }
}

