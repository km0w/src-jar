/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/Minesucht;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "minesuchtTP", "", "onUpdate", "", "Avocado"})
public final class Minesucht
extends FlyMode {
    @NotNull
    public static final Minesucht INSTANCE = new Minesucht();
    private static long minesuchtTP;

    private Minesucht() {
        super("Minesucht");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNull(entityPlayerSP);
        double x = MathExtensionsKt.component1(entityPlayerSP);
        double y = MathExtensionsKt.component2(entityPlayerSP);
        double z = MathExtensionsKt.component3(entityPlayerSP);
        if (!this.getMc().gameSettings.keyBindForward.isKeyDown()) {
            return;
        }
        if (System.currentTimeMillis() - minesuchtTP > 99L) {
            Packet[] packetArray;
            EntityPlayerSP entityPlayerSP2 = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP2, "thePlayer");
            Vec3 vec3 = PlayerExtensionKt.getEyes(entityPlayerSP2);
            Vec3 vec32 = this.getMc().thePlayer.getLook(1.0f);
            Intrinsics.checkNotNullExpressionValue(vec32, "getLook(...)");
            Vec3 vec = MathExtensionsKt.plus(vec3, MathExtensionsKt.times(vec32, 7.0));
            if ((double)this.getMc().thePlayer.fallDistance > 0.8) {
                packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + (double)50, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y + (double)20, z, true)};
                PacketUtils.sendPackets$default(packetArray, false, 2, null);
                this.getMc().thePlayer.fall(100.0f, 100.0f);
                this.getMc().thePlayer.fallDistance = 0.0f;
            }
            packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(vec.xCoord, y + (double)50, vec.zCoord, true), new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false), new C03PacketPlayer.C04PacketPlayerPosition(vec.xCoord, y, vec.zCoord, true), new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
            minesuchtTP = System.currentTimeMillis();
        } else {
            Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, true)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
        }
    }
}

