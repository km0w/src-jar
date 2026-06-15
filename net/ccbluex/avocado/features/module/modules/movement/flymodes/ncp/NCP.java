/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.ncp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/ncp/NCP;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onEnable", "", "onUpdate", "onPacket", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "Avocado"})
public final class NCP
extends FlyMode {
    @NotNull
    public static final NCP INSTANCE = new NCP();

    private NCP() {
        super("NCP");
    }

    @Override
    public void onEnable() {
        if (!this.getMc().thePlayer.onGround) {
            return;
        }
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
        this.getMc().thePlayer.motionY = this.getMc().gameSettings.keyBindSneak.isKeyDown() ? -0.5 : -((double)Fly.INSTANCE.getNcpMotion());
        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer) {
            ((C03PacketPlayer)packet).onGround = true;
        }
    }
}

