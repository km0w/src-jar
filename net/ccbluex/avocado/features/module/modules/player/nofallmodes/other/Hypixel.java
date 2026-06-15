/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/Hypixel;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "jump", "", "onPacket", "", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "Avocado"})
public final class Hypixel
extends NoFallMode {
    @NotNull
    public static final Hypixel INSTANCE = new Hypixel();
    private static boolean jump;

    private Hypixel() {
        super("Hypixel");
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer.C04PacketPlayerPosition) {
            if ((double)player.fallDistance >= 3.3) {
                jump = true;
            }
            if (jump && player.onGround) {
                ((C03PacketPlayer.C04PacketPlayerPosition)packet).onGround = false;
                if (!this.getMc().gameSettings.keyBindJump.isKeyDown()) {
                    player.setPosition(((C03PacketPlayer.C04PacketPlayerPosition)packet).getPositionX(), ((C03PacketPlayer.C04PacketPlayerPosition)packet).getPositionY() + 0.09, ((C03PacketPlayer.C04PacketPlayerPosition)packet).getPositionZ());
                }
                jump = false;
            }
        }
    }
}

