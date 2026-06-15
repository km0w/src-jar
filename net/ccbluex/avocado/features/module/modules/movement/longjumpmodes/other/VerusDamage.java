/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.LongJump;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.LongJumpMode;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/other/VerusDamage;", "Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/LongJumpMode;", "<init>", "()V", "damaged", "", "getDamaged", "()Z", "setDamaged", "(Z)V", "onEnable", "", "onDisable", "onUpdate", "Avocado"})
public final class VerusDamage
extends LongJumpMode {
    @NotNull
    public static final VerusDamage INSTANCE = new VerusDamage();
    private static boolean damaged;

    private VerusDamage() {
        super("VerusDamage");
    }

    public final boolean getDamaged() {
        return damaged;
    }

    public final void setDamaged(boolean bl) {
        damaged = bl;
    }

    @Override
    public void onEnable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!PlayerExtensionKt.isMoving(player)) {
            ClientUtilsKt.chat("Pls move while toggling LongJump. Using AutoJump option is recommended.");
            return;
        }
        PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(player.posX, player.posY + 3.0001, player.posZ, false), false, 2, null);
        PacketUtils.sendPacket$default(new C03PacketPlayer.C06PacketPlayerPosLook(player.posX, player.posY, player.posZ, player.rotationYaw, player.rotationPitch, false), false, 2, null);
        PacketUtils.sendPacket$default(new C03PacketPlayer.C06PacketPlayerPosLook(player.posX, player.posY, player.posZ, player.rotationYaw, player.rotationPitch, true), false, 2, null);
        damaged = true;
    }

    @Override
    public void onDisable() {
        damaged = false;
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (PlayerExtensionKt.isInLiquid(player) || player.isInWeb || player.isOnLadder()) {
            LongJump.INSTANCE.setState(false);
            return;
        }
        if (damaged && PlayerExtensionKt.isMoving(player)) {
            player.jumpMovementFactor = 0.15f;
            player.motionY += (double)0.015f;
            if (LongJump.INSTANCE.getAutoDisable() && player.motionY <= -0.4330104027478734) {
                PlayerExtensionKt.stopXZ(player);
                LongJump.INSTANCE.setState(false);
            }
        } else if (LongJump.INSTANCE.getAutoDisable()) {
            LongJump.INSTANCE.setState(false);
        }
    }
}

