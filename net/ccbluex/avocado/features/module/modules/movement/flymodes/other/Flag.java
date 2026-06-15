/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/Flag;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class Flag
extends FlyMode {
    @NotNull
    public static final Flag INSTANCE = new Flag();

    private Flag() {
        super("Flag");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNull(entityPlayerSP);
        double x = MathExtensionsKt.component1(entityPlayerSP);
        double y = MathExtensionsKt.component2(entityPlayerSP);
        double z = MathExtensionsKt.component3(entityPlayerSP);
        Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x + this.getMc().thePlayer.motionX * (double)999, y + (this.getMc().gameSettings.keyBindJump.isKeyDown() ? 1.5624 : 1.0E-8) - (this.getMc().gameSettings.keyBindSneak.isKeyDown() ? 0.0624 : 2.0E-8), z + this.getMc().thePlayer.motionZ * (double)999, true), new C03PacketPlayer.C04PacketPlayerPosition(x + this.getMc().thePlayer.motionX * (double)999, y - (double)6969, z + this.getMc().thePlayer.motionZ * (double)999, true)};
        PacketUtils.sendPackets$default(packetArray, false, 2, null);
        this.getMc().thePlayer.setPosition(x + this.getMc().thePlayer.motionX * (double)11, y, z + this.getMc().thePlayer.motionZ * (double)11);
        this.getMc().thePlayer.motionY = 0.0;
    }
}

