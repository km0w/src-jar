/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/aac/AAC;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "currentState", "", "onUpdate", "", "Avocado"})
public final class AAC
extends NoFallMode {
    @NotNull
    public static final AAC INSTANCE = new AAC();
    private static int currentState;

    private AAC() {
        super("AAC");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        if (thePlayer.fallDistance > 2.0f) {
            PacketUtils.sendPacket$default(new C03PacketPlayer(true), false, 2, null);
            currentState = 2;
        } else if (currentState == 2 && thePlayer.fallDistance < 2.0f) {
            thePlayer.motionY = 0.1;
            currentState = 3;
            return;
        }
        switch (currentState) {
            case 3: {
                thePlayer.motionY = 0.1;
                currentState = 4;
                break;
            }
            case 4: {
                thePlayer.motionY = 0.1;
                currentState = 5;
                break;
            }
            case 5: {
                thePlayer.motionY = 0.1;
                currentState = 1;
            }
        }
    }
}

