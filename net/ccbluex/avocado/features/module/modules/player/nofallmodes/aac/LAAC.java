/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.aac;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/aac/LAAC;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "jumped", "", "onUpdate", "", "onJump", "event", "Lnet/ccbluex/avocado/event/JumpEvent;", "onMove", "Lnet/ccbluex/avocado/event/MoveEvent;", "Avocado"})
public final class LAAC
extends NoFallMode {
    @NotNull
    public static final LAAC INSTANCE = new LAAC();
    private static boolean jumped;

    private LAAC() {
        super("LAAC");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        if (thePlayer.onGround) {
            jumped = false;
        }
        if (thePlayer.motionY > 0.0) {
            jumped = true;
        }
        if (!(jumped || !thePlayer.onGround || thePlayer.isOnLadder() || thePlayer.isInWater() || thePlayer.isInWeb)) {
            thePlayer.motionY = -6.0;
        }
    }

    @Override
    public void onJump(@NotNull JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        jumped = true;
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        if (!(jumped || thePlayer.onGround || thePlayer.isOnLadder() || thePlayer.isInWater() || thePlayer.isInWeb || !(thePlayer.motionY < 0.0))) {
            event2.zeroXZ();
        }
    }
}

