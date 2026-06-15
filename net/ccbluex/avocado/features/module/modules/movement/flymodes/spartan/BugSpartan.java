/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.spartan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/spartan/BugSpartan;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onEnable", "", "onUpdate", "Avocado"})
public final class BugSpartan
extends FlyMode {
    @NotNull
    public static final BugSpartan INSTANCE = new BugSpartan();

    private BugSpartan() {
        super("BugSpartan");
    }

    @Override
    public void onEnable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNull(entityPlayerSP);
        double x = MathExtensionsKt.component1(entityPlayerSP);
        double y = MathExtensionsKt.component2(entityPlayerSP);
        double z = MathExtensionsKt.component3(entityPlayerSP);
        int n = 65;
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.049, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
        }
        PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.1, z, true), false, 2, null);
        EntityPlayerSP entityPlayerSP2 = this.getMc().thePlayer;
        entityPlayerSP2.motionX *= 0.1;
        entityPlayerSP2 = this.getMc().thePlayer;
        entityPlayerSP2.motionZ *= 0.1;
        this.getMc().thePlayer.swingItem();
    }

    @Override
    public void onUpdate() {
        this.getMc().thePlayer.capabilities.isFlying = false;
        this.getMc().thePlayer.motionY = this.getMc().gameSettings.keyBindJump.isKeyDown() ? (double)Fly.INSTANCE.getVanillaSpeed() : (this.getMc().gameSettings.keyBindSneak.isKeyDown() ? -((double)Fly.INSTANCE.getVanillaSpeed()) : 0.0);
        MovementUtils.strafe$default(MovementUtils.INSTANCE, Fly.INSTANCE.getVanillaSpeed(), true, null, 0.0, 12, null);
    }
}

