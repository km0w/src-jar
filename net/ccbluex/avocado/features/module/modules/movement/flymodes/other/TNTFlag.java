/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/TNTFlag;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "velocityTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "hasReceivedVelocity", "", "onDisable", "", "onUpdate", "onPacket", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "Avocado"})
public final class TNTFlag
extends FlyMode {
    @NotNull
    public static final TNTFlag INSTANCE = new TNTFlag();
    @NotNull
    private static final MSTimer velocityTimer = new MSTimer();
    private static boolean hasReceivedVelocity;

    private TNTFlag() {
        super("TNTFlag");
    }

    @Override
    public void onDisable() {
        hasReceivedVelocity = false;
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (PlayerExtensionKt.isInLiquid(thePlayer) || thePlayer.isInWeb || thePlayer.isDead) {
            return;
        }
        if (hasReceivedVelocity) {
            if (thePlayer.onGround) {
                PlayerExtensionKt.tryJump(thePlayer);
            }
            hasReceivedVelocity = false;
        }
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        Packet<?> packet = event2.getPacket();
        if (event2.isCancelled()) {
            return;
        }
        if (packet instanceof S12PacketEntityVelocity && thePlayer.getEntityId() == ((S12PacketEntityVelocity)packet).entityID && ((S12PacketEntityVelocity)packet).motionY > 0 && (((S12PacketEntityVelocity)packet).motionX != 0 || ((S12PacketEntityVelocity)packet).motionZ != 0) || packet instanceof S27PacketExplosion && thePlayer.motionY + (double)((S27PacketExplosion)packet).field_149153_g > 0.0 && (!(thePlayer.motionX + (double)((S27PacketExplosion)packet).field_149152_f == 0.0) || !(thePlayer.motionZ + (double)((S27PacketExplosion)packet).field_149159_h == 0.0))) {
            velocityTimer.reset();
            hasReceivedVelocity = true;
            event2.cancelEvent();
        }
    }
}

