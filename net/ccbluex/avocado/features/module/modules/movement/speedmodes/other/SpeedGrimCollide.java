/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.other;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/other/SpeedGrimCollide;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "onTick", "", "Avocado"})
public final class SpeedGrimCollide
extends SpeedMode {
    @NotNull
    public static final SpeedGrimCollide INSTANCE = new SpeedGrimCollide();

    private SpeedGrimCollide() {
        super("GrimCollide");
    }

    @Override
    public void onTick() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return;
        }
        WorldClient world = worldClient;
        if (!PlayerExtensionKt.isMoving(player)) {
            return;
        }
        AxisAlignedBB expandedBox = player.getEntityBoundingBox().expand(Speed.INSTANCE.getGrimCollideShrinkBox(), Speed.INSTANCE.getGrimCollideShrinkBox(), Speed.INSTANCE.getGrimCollideShrinkBox());
        int collisions = 0;
        for (Entity entity : world.loadedEntityList) {
            if (!(entity instanceof EntityLivingBase) || entity == player || entity instanceof EntityArmorStand || !expandedBox.intersectsWith(((EntityLivingBase)entity).getEntityBoundingBox())) continue;
            ++collisions;
        }
        if (collisions == 0) {
            return;
        }
        double yaw = Math.toRadians(player.rotationYaw);
        float boost = Speed.INSTANCE.getGrimCollideBoostSpeed() * (float)collisions;
        player.motionX += -Math.sin(yaw) * (double)boost;
        player.motionZ += Math.cos(yaw) * (double)boost;
    }
}

