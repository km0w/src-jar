/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.vulcan;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\fH\u0016\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/vulcan/VulcanGround288;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onUpdate", "", "onPacket", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "collidesBottom", "", "onJump", "Lnet/ccbluex/avocado/event/JumpEvent;", "Avocado"})
public final class VulcanGround288
extends SpeedMode {
    @NotNull
    public static final VulcanGround288 INSTANCE = new VulcanGround288();

    private VulcanGround288() {
        super("VulcanGround2.8.8");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (PlayerExtensionKt.isInLiquid(player) || player.isInWeb || player.isOnLadder()) {
            return;
        }
        if (PlayerExtensionKt.isMoving(player) && this.collidesBottom()) {
            PotionEffect speedEffect = player.getActivePotionEffect(Potion.moveSpeed);
            boolean isAffectedBySpeed = speedEffect != null && speedEffect.getAmplifier() > 0;
            boolean isMovingSideways = !(player.moveStrafing == 0.0f);
            float strafe = isAffectedBySpeed ? 0.59f : (isMovingSideways ? 0.41f : 0.42f);
            MovementUtils.strafe$default(MovementUtils.INSTANCE, strafe, false, null, 0.0, 14, null);
            player.motionY = 0.005;
        }
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer && this.collidesBottom()) {
            C03PacketPlayer c03PacketPlayer = (C03PacketPlayer)packet;
            c03PacketPlayer.y += 0.005;
        }
    }

    private final boolean collidesBottom() {
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return false;
        }
        WorldClient world = worldClient;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        List<AxisAlignedBB> list = world.getCollidingBoundingBoxes(player, player.getEntityBoundingBox().offset(0.0, -0.005, 0.0));
        Intrinsics.checkNotNullExpressionValue(list, "getCollidingBoundingBoxes(...)");
        return !((Collection)list).isEmpty();
    }

    @Override
    public void onJump(@NotNull JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        event2.cancelEvent();
    }
}

