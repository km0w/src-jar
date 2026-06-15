/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovementInput;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/ncp/SNCPBHop;", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "<init>", "()V", "level", "", "moveSpeed", "", "lastDist", "timerDelay", "onEnable", "", "onDisable", "onMotion", "onMove", "event", "Lnet/ccbluex/avocado/event/MoveEvent;", "baseMoveSpeed", "getBaseMoveSpeed", "()D", "round", "value", "Avocado"})
public final class SNCPBHop
extends SpeedMode {
    @NotNull
    public static final SNCPBHop INSTANCE = new SNCPBHop();
    private static int level = 1;
    private static double moveSpeed = 0.2873;
    private static double lastDist;
    private static int timerDelay;

    private SNCPBHop() {
        super("SNCPBHop");
    }

    @Override
    public void onEnable() {
        this.getMc().timer.timerSpeed = 1.0f;
        lastDist = 0.0;
        moveSpeed = 0.0;
        level = 4;
    }

    @Override
    public void onDisable() {
        this.getMc().timer.timerSpeed = 1.0f;
        moveSpeed = this.getBaseMoveSpeed();
        level = 0;
    }

    @Override
    public void onMotion() {
        double xDist = this.getMc().thePlayer.posX - this.getMc().thePlayer.prevPosX;
        double zDist = this.getMc().thePlayer.posZ - this.getMc().thePlayer.prevPosZ;
        lastDist = Math.sqrt(xDist * xDist + zDist * zDist);
    }

    @Override
    public void onMove(@NotNull MoveEvent event2) {
        EntityPlayerSP entityPlayerSP;
        Intrinsics.checkNotNullParameter(event2, "event");
        ++timerDelay;
        if ((timerDelay %= 5) != 0) {
            this.getMc().timer.timerSpeed = 1.0f;
        } else {
            if (PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
                this.getMc().timer.timerSpeed = 32767.0f;
            }
            if (PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
                this.getMc().timer.timerSpeed = 1.3f;
                entityPlayerSP = this.getMc().thePlayer;
                entityPlayerSP.motionX *= (double)1.02f;
                entityPlayerSP = this.getMc().thePlayer;
                entityPlayerSP.motionZ *= (double)1.02f;
            }
        }
        if (this.getMc().thePlayer.onGround && PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
            level = 2;
        }
        if (this.round(this.getMc().thePlayer.posY - (double)((int)this.getMc().thePlayer.posY)) == this.round(0.138)) {
            entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionY -= 0.08;
            event2.setY(event2.getY() - 0.09316090325960147);
            entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.posY -= 0.09316090325960147;
        }
        if (level == 1 && PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
            level = 2;
            moveSpeed = 1.35 * this.getBaseMoveSpeed() - 0.01;
        } else if (level == 2) {
            level = 3;
            this.getMc().thePlayer.motionY = 0.3994f;
            event2.setY(0.3994f);
            moveSpeed *= 2.149;
        } else if (level == 3) {
            level = 4;
            double difference = 0.66 * (lastDist - this.getBaseMoveSpeed());
            moveSpeed = lastDist - difference;
        } else if (level == 88) {
            moveSpeed = this.getBaseMoveSpeed();
            lastDist = 0.0;
            level = 89;
        } else {
            if (level == 89) {
                List<AxisAlignedBB> list = this.getMc().theWorld.getCollidingBoundingBoxes(this.getMc().thePlayer, this.getMc().thePlayer.getEntityBoundingBox().offset(0.0, this.getMc().thePlayer.motionY, 0.0));
                Intrinsics.checkNotNullExpressionValue(list, "getCollidingBoundingBoxes(...)");
                if (!((Collection)list).isEmpty() || this.getMc().thePlayer.isCollidedVertically) {
                    level = 1;
                }
                lastDist = 0.0;
                moveSpeed = this.getBaseMoveSpeed();
                return;
            }
            List<AxisAlignedBB> list = this.getMc().theWorld.getCollidingBoundingBoxes(this.getMc().thePlayer, this.getMc().thePlayer.getEntityBoundingBox().offset(0.0, this.getMc().thePlayer.motionY, 0.0));
            Intrinsics.checkNotNullExpressionValue(list, "getCollidingBoundingBoxes(...)");
            if (!((Collection)list).isEmpty() || this.getMc().thePlayer.isCollidedVertically) {
                moveSpeed = this.getBaseMoveSpeed();
                lastDist = 0.0;
                level = 88;
                return;
            }
            moveSpeed = lastDist - lastDist / 159.0;
        }
        moveSpeed = RangesKt.coerceAtLeast(moveSpeed, this.getBaseMoveSpeed());
        MovementInput movementInput = this.getMc().thePlayer.movementInput;
        float forward = movementInput.moveForward;
        float strafe = movementInput.moveStrafe;
        float yaw = this.getMc().thePlayer.rotationYaw;
        if (forward == 0.0f && strafe == 0.0f) {
            event2.setX(0.0);
            event2.setZ(0.0);
        } else if (!(forward == 0.0f)) {
            if (strafe >= 1.0f) {
                yaw += (float)(forward > 0.0f ? -45 : 45);
                strafe = 0.0f;
            } else if (strafe <= -1.0f) {
                yaw += (float)(forward > 0.0f ? 45 : -45);
                strafe = 0.0f;
            }
            if (forward > 0.0f) {
                forward = 1.0f;
            } else if (forward < 0.0f) {
                forward = -1.0f;
            }
        }
        double mx2 = Math.cos(MathExtensionsKt.toRadiansD(yaw + 90.0f));
        double mz2 = Math.sin(MathExtensionsKt.toRadiansD(yaw + 90.0f));
        event2.setX((double)forward * moveSpeed * mx2 + (double)strafe * moveSpeed * mz2);
        event2.setZ((double)forward * moveSpeed * mz2 - (double)strafe * moveSpeed * mx2);
        this.getMc().thePlayer.stepHeight = 0.6f;
        if (!PlayerExtensionKt.isMoving(this.getMc().thePlayer)) {
            event2.zeroXZ();
        }
    }

    private final double getBaseMoveSpeed() {
        double baseSpeed = 0.2873;
        if (this.getMc().thePlayer.isPotionActive(Potion.moveSpeed)) {
            baseSpeed *= 1.0 + 0.2 * (double)(this.getMc().thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1);
        }
        return baseSpeed;
    }

    private final double round(double value) {
        BigDecimal bigDecimal = new BigDecimal(value);
        bigDecimal = bigDecimal.setScale(3, RoundingMode.HALF_UP);
        return bigDecimal.doubleValue();
    }
}

