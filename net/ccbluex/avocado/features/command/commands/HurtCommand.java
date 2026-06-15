/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/command/commands/HurtCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "Avocado"})
public final class HurtCommand
extends Command {
    @NotNull
    public static final HurtCommand INSTANCE = new HurtCommand();

    private HurtCommand() {
        super("hurt", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        int damage = 1;
        if (args2.length > 1) {
            try {
                damage = Integer.parseInt(args2[1]);
            }
            catch (NumberFormatException ignored) {
                this.chatSyntaxError();
                return;
            }
        }
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNull(entityPlayerSP);
        double x = MathExtensionsKt.component1(entityPlayerSP);
        double y = MathExtensionsKt.component2(entityPlayerSP);
        double z = MathExtensionsKt.component3(entityPlayerSP);
        int n = 65 * damage;
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.049, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
        }
        PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, true), false, 2, null);
        this.chat("You were damaged.");
    }
}

