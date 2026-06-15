/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.injection.implementations.IMixinEntity;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0002\"(\u0010\u000b\u001a\u00020\n*\u00020\f2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\"(\u0010\u0011\u001a\u00020\n*\u00020\f2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010\"(\u0010\u0014\u001a\u00020\n*\u00020\f2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010\"\u0015\u0010\u000b\u001a\u00020\n*\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u0018\"\u0015\u0010\u0011\u001a\u00020\n*\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0018\"\u0015\u0010\u0014\u001a\u00020\n*\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018\"(\u0010\u0019\u001a\u00020\n*\u00020\u001a2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\"(\u0010\u001f\u001a\u00020\n*\u00020\u001a2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e\"(\u0010\"\u001a\u00020\n*\u00020\u001a2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001e\"\u0015\u0010\u0019\u001a\u00020\n*\u00020%8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010&\"\u0015\u0010\u001f\u001a\u00020\n*\u00020%8F\u00a2\u0006\u0006\u001a\u0004\b \u0010&\"\u0015\u0010\"\u001a\u00020\n*\u00020%8F\u00a2\u0006\u0006\u001a\u0004\b#\u0010&\"\u0015\u0010\u0019\u001a\u00020\n*\u00020'8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010(\"\u0015\u0010\u001f\u001a\u00020\n*\u00020'8F\u00a2\u0006\u0006\u001a\u0004\b \u0010(\"\u0015\u0010\"\u001a\u00020\n*\u00020'8F\u00a2\u0006\u0006\u001a\u0004\b#\u0010(\"\u0015\u0010\u0019\u001a\u00020\n*\u00020)8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010*\"\u0015\u0010\u001f\u001a\u00020\n*\u00020)8F\u00a2\u0006\u0006\u001a\u0004\b \u0010*\"\u0015\u0010\"\u001a\u00020\n*\u00020)8F\u00a2\u0006\u0006\u001a\u0004\b#\u0010*\"\u0015\u0010+\u001a\u00020,*\u00020-8F\u00a2\u0006\u0006\u001a\u0004\b.\u0010/\"(\u00101\u001a\u000200*\u0002022\u0006\u0010\t\u001a\u0002008F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106\"(\u0010+\u001a\u00020\u0004*\u0002022\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b.\u00107\"\u0004\b8\u00109\u00a8\u0006:"}, d2={"updateSpawnPosition", "", "Lnet/ccbluex/avocado/injection/implementations/IMixinEntity;", "target", "Lnet/minecraft/util/Vec3;", "ignoreInterpolation", "", "interpolatePosition", "entity", "value", "", "realMotionX", "Lnet/minecraft/network/play/server/S12PacketEntityVelocity;", "getRealMotionX", "(Lnet/minecraft/network/play/server/S12PacketEntityVelocity;)D", "setRealMotionX", "(Lnet/minecraft/network/play/server/S12PacketEntityVelocity;D)V", "realMotionY", "getRealMotionY", "setRealMotionY", "realMotionZ", "getRealMotionZ", "setRealMotionZ", "Lnet/minecraft/network/play/server/S14PacketEntity;", "(Lnet/minecraft/network/play/server/S14PacketEntity;)D", "realX", "Lnet/minecraft/network/play/server/S0EPacketSpawnObject;", "getRealX", "(Lnet/minecraft/network/play/server/S0EPacketSpawnObject;)D", "setRealX", "(Lnet/minecraft/network/play/server/S0EPacketSpawnObject;D)V", "realY", "getRealY", "setRealY", "realZ", "getRealZ", "setRealZ", "Lnet/minecraft/network/play/server/S0CPacketSpawnPlayer;", "(Lnet/minecraft/network/play/server/S0CPacketSpawnPlayer;)D", "Lnet/minecraft/network/play/server/S0FPacketSpawnMob;", "(Lnet/minecraft/network/play/server/S0FPacketSpawnMob;)D", "Lnet/minecraft/network/play/server/S18PacketEntityTeleport;", "(Lnet/minecraft/network/play/server/S18PacketEntityTeleport;)D", "pos", "Lnet/minecraft/util/BlockPos;", "Lnet/ccbluex/avocado/event/BlockBBEvent;", "getPos", "(Lnet/ccbluex/avocado/event/BlockBBEvent;)Lnet/minecraft/util/BlockPos;", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "rotation", "Lnet/minecraft/network/play/client/C03PacketPlayer;", "getRotation", "(Lnet/minecraft/network/play/client/C03PacketPlayer;)Lnet/ccbluex/avocado/utils/rotation/Rotation;", "setRotation", "(Lnet/minecraft/network/play/client/C03PacketPlayer;Lnet/ccbluex/avocado/utils/rotation/Rotation;)V", "(Lnet/minecraft/network/play/client/C03PacketPlayer;)Lnet/minecraft/util/Vec3;", "setPos", "(Lnet/minecraft/network/play/client/C03PacketPlayer;Lnet/minecraft/util/Vec3;)V", "Avocado"})
public final class PacketUtilsKt {
    public static final void updateSpawnPosition(@NotNull IMixinEntity $this$updateSpawnPosition, @NotNull Vec3 target, boolean ignoreInterpolation) {
        Intrinsics.checkNotNullParameter($this$updateSpawnPosition, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        $this$updateSpawnPosition.setTrueX(target.xCoord);
        $this$updateSpawnPosition.setTrueY(target.yCoord);
        $this$updateSpawnPosition.setTrueZ(target.zCoord);
        if (!ignoreInterpolation) {
            $this$updateSpawnPosition.setLerpX($this$updateSpawnPosition.getTrueX());
            $this$updateSpawnPosition.setLerpY($this$updateSpawnPosition.getTrueY());
            $this$updateSpawnPosition.setLerpZ($this$updateSpawnPosition.getTrueZ());
        }
        $this$updateSpawnPosition.setTruePos(true);
    }

    public static /* synthetic */ void updateSpawnPosition$default(IMixinEntity iMixinEntity, Vec3 vec3, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        PacketUtilsKt.updateSpawnPosition(iMixinEntity, vec3, bl);
    }

    public static final void interpolatePosition(@NotNull IMixinEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        IMixinEntity $this$interpolatePosition_u24lambda_u240 = entity;
        boolean bl = false;
        double delta = RenderUtils.INSTANCE.deltaTimeNormalized(3);
        $this$interpolatePosition_u24lambda_u240.setLerpX($this$interpolatePosition_u24lambda_u240.getLerpX() + ($this$interpolatePosition_u24lambda_u240.getTrueX() - $this$interpolatePosition_u24lambda_u240.getLerpX()) * delta);
        $this$interpolatePosition_u24lambda_u240.setLerpY($this$interpolatePosition_u24lambda_u240.getLerpY() + ($this$interpolatePosition_u24lambda_u240.getTrueY() - $this$interpolatePosition_u24lambda_u240.getLerpY()) * delta);
        $this$interpolatePosition_u24lambda_u240.setLerpZ($this$interpolatePosition_u24lambda_u240.getLerpZ() + ($this$interpolatePosition_u24lambda_u240.getTrueZ() - $this$interpolatePosition_u24lambda_u240.getLerpZ()) * delta);
    }

    public static final double getRealMotionX(@NotNull S12PacketEntityVelocity $this$realMotionX) {
        Intrinsics.checkNotNullParameter($this$realMotionX, "<this>");
        return (double)$this$realMotionX.motionX / 8000.0;
    }

    public static final void setRealMotionX(@NotNull S12PacketEntityVelocity $this$realMotionX, double value) {
        Intrinsics.checkNotNullParameter($this$realMotionX, "<this>");
        $this$realMotionX.motionX = MathKt.roundToInt(value * 8000.0);
    }

    public static final double getRealMotionY(@NotNull S12PacketEntityVelocity $this$realMotionY) {
        Intrinsics.checkNotNullParameter($this$realMotionY, "<this>");
        return (double)$this$realMotionY.motionY / 8000.0;
    }

    public static final void setRealMotionY(@NotNull S12PacketEntityVelocity $this$realMotionY, double value) {
        Intrinsics.checkNotNullParameter($this$realMotionY, "<this>");
        $this$realMotionY.motionX = MathKt.roundToInt(value * 8000.0);
    }

    public static final double getRealMotionZ(@NotNull S12PacketEntityVelocity $this$realMotionZ) {
        Intrinsics.checkNotNullParameter($this$realMotionZ, "<this>");
        return (double)$this$realMotionZ.motionZ / 8000.0;
    }

    public static final void setRealMotionZ(@NotNull S12PacketEntityVelocity $this$realMotionZ, double value) {
        Intrinsics.checkNotNullParameter($this$realMotionZ, "<this>");
        $this$realMotionZ.motionX = MathKt.roundToInt(value * 8000.0);
    }

    public static final double getRealMotionX(@NotNull S14PacketEntity $this$realMotionX) {
        Intrinsics.checkNotNullParameter($this$realMotionX, "<this>");
        return (double)$this$realMotionX.func_149062_c() / 32.0;
    }

    public static final double getRealMotionY(@NotNull S14PacketEntity $this$realMotionY) {
        Intrinsics.checkNotNullParameter($this$realMotionY, "<this>");
        return (double)$this$realMotionY.func_149061_d() / 32.0;
    }

    public static final double getRealMotionZ(@NotNull S14PacketEntity $this$realMotionZ) {
        Intrinsics.checkNotNullParameter($this$realMotionZ, "<this>");
        return (double)$this$realMotionZ.func_149064_e() / 32.0;
    }

    public static final double getRealX(@NotNull S0EPacketSpawnObject $this$realX) {
        Intrinsics.checkNotNullParameter($this$realX, "<this>");
        return (double)$this$realX.getX() / 32.0;
    }

    public static final void setRealX(@NotNull S0EPacketSpawnObject $this$realX, double value) {
        Intrinsics.checkNotNullParameter($this$realX, "<this>");
        $this$realX.setX(MathKt.roundToInt(value * 32.0));
    }

    public static final double getRealY(@NotNull S0EPacketSpawnObject $this$realY) {
        Intrinsics.checkNotNullParameter($this$realY, "<this>");
        return (double)$this$realY.getY() / 32.0;
    }

    public static final void setRealY(@NotNull S0EPacketSpawnObject $this$realY, double value) {
        Intrinsics.checkNotNullParameter($this$realY, "<this>");
        $this$realY.setY(MathKt.roundToInt(value * 32.0));
    }

    public static final double getRealZ(@NotNull S0EPacketSpawnObject $this$realZ) {
        Intrinsics.checkNotNullParameter($this$realZ, "<this>");
        return (double)$this$realZ.getZ() / 32.0;
    }

    public static final void setRealZ(@NotNull S0EPacketSpawnObject $this$realZ, double value) {
        Intrinsics.checkNotNullParameter($this$realZ, "<this>");
        $this$realZ.setZ(MathKt.roundToInt(value * 32.0));
    }

    public static final double getRealX(@NotNull S0CPacketSpawnPlayer $this$realX) {
        Intrinsics.checkNotNullParameter($this$realX, "<this>");
        return (double)$this$realX.getX() / 32.0;
    }

    public static final double getRealY(@NotNull S0CPacketSpawnPlayer $this$realY) {
        Intrinsics.checkNotNullParameter($this$realY, "<this>");
        return (double)$this$realY.getY() / 32.0;
    }

    public static final double getRealZ(@NotNull S0CPacketSpawnPlayer $this$realZ) {
        Intrinsics.checkNotNullParameter($this$realZ, "<this>");
        return (double)$this$realZ.getZ() / 32.0;
    }

    public static final double getRealX(@NotNull S0FPacketSpawnMob $this$realX) {
        Intrinsics.checkNotNullParameter($this$realX, "<this>");
        return (double)$this$realX.getX() / 32.0;
    }

    public static final double getRealY(@NotNull S0FPacketSpawnMob $this$realY) {
        Intrinsics.checkNotNullParameter($this$realY, "<this>");
        return (double)$this$realY.getY() / 32.0;
    }

    public static final double getRealZ(@NotNull S0FPacketSpawnMob $this$realZ) {
        Intrinsics.checkNotNullParameter($this$realZ, "<this>");
        return (double)$this$realZ.getZ() / 32.0;
    }

    public static final double getRealX(@NotNull S18PacketEntityTeleport $this$realX) {
        Intrinsics.checkNotNullParameter($this$realX, "<this>");
        return (double)$this$realX.getX() / 32.0;
    }

    public static final double getRealY(@NotNull S18PacketEntityTeleport $this$realY) {
        Intrinsics.checkNotNullParameter($this$realY, "<this>");
        return (double)$this$realY.getY() / 32.0;
    }

    public static final double getRealZ(@NotNull S18PacketEntityTeleport $this$realZ) {
        Intrinsics.checkNotNullParameter($this$realZ, "<this>");
        return (double)$this$realZ.getZ() / 32.0;
    }

    @NotNull
    public static final BlockPos getPos(@NotNull BlockBBEvent $this$pos) {
        Intrinsics.checkNotNullParameter($this$pos, "<this>");
        return new BlockPos($this$pos.getX(), $this$pos.getY(), $this$pos.getZ());
    }

    @NotNull
    public static final Rotation getRotation(@NotNull C03PacketPlayer $this$rotation) {
        Intrinsics.checkNotNullParameter($this$rotation, "<this>");
        return new Rotation($this$rotation.yaw, $this$rotation.pitch);
    }

    public static final void setRotation(@NotNull C03PacketPlayer $this$rotation, @NotNull Rotation value) {
        Intrinsics.checkNotNullParameter($this$rotation, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        $this$rotation.yaw = value.getYaw();
        $this$rotation.pitch = value.getPitch();
    }

    @NotNull
    public static final Vec3 getPos(@NotNull C03PacketPlayer $this$pos) {
        Intrinsics.checkNotNullParameter($this$pos, "<this>");
        return new Vec3($this$pos.x, $this$pos.y, $this$pos.z);
    }

    public static final void setPos(@NotNull C03PacketPlayer $this$pos, @NotNull Vec3 value) {
        Intrinsics.checkNotNullParameter($this$pos, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        $this$pos.x = value.xCoord;
        $this$pos.y = value.yCoord;
        $this$pos.z = value.zCoord;
    }
}

