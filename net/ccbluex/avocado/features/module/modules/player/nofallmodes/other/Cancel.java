/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/Cancel;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "isFalling", "", "onPacket", "", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "onDisable", "Avocado"})
public final class Cancel
extends NoFallMode {
    @NotNull
    public static final Cancel INSTANCE = new Cancel();
    private static boolean isFalling;

    private Cancel() {
        super("Cancel");
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (event2.isCancelled()) {
            return;
        }
        if (packet instanceof S08PacketPlayerPosLook && isFalling) {
            PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(((S08PacketPlayerPosLook)packet).getX(), ((S08PacketPlayerPosLook)packet).getY(), ((S08PacketPlayerPosLook)packet).getZ(), true), false, 2, null);
            isFalling = false;
        }
        if (packet instanceof C03PacketPlayer && this.getMc().thePlayer.fallDistance > 3.0f) {
            isFalling = true;
            event2.cancelEvent();
        }
    }

    @Override
    public void onDisable() {
        this.getMc().thePlayer.fallDistance = 0.0f;
        isFalling = false;
    }
}

