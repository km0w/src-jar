/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.movement;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0002!\"BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u00a2\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0004\b\r\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lnet/ccbluex/avocado/utils/movement/FallingPlayer;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "x", "", "y", "z", "motionX", "motionY", "motionZ", "yaw", "", "strafe", "forward", "<init>", "(DDDDDDFFF)V", "player", "Lnet/minecraft/client/entity/EntityPlayerSP;", "predict", "", "(Lnet/minecraft/client/entity/EntityPlayerSP;Z)V", "calculateForTick", "", "findCollision", "Lnet/ccbluex/avocado/utils/movement/FallingPlayer$CollisionResult;", "ticks", "", "rayTrace", "Lnet/minecraft/util/BlockPos;", "start", "Lnet/minecraft/util/Vec3;", "end", "offsets", "", "Companion", "CollisionResult", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFallingPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallingPlayer.kt\nnet/ccbluex/avocado/utils/movement/FallingPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
public final class FallingPlayer
implements MinecraftInstance {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private double x;
    private double y;
    private double z;
    private double motionX;
    private double motionY;
    private double motionZ;
    private final float yaw;
    private float strafe;
    private float forward;
    @NotNull
    private final List<Vec3> offsets;

    public FallingPlayer(double x, double y, double z, double motionX, double motionY, double motionZ, float yaw, float strafe, float forward) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.motionX = motionX;
        this.motionY = motionY;
        this.motionZ = motionZ;
        this.yaw = yaw;
        this.strafe = strafe;
        this.forward = forward;
        Vec3[] vec3Array = new Vec3[]{new Vec3(0.0, 0.0, 0.0), new Vec3(0.3, 0.0, 0.3), new Vec3(-0.3, 0.0, 0.3), new Vec3(0.3, 0.0, -0.3), new Vec3(-0.3, 0.0, -0.3), new Vec3(0.3, 0.0, 0.15), new Vec3(-0.3, 0.0, 0.15), new Vec3(0.15, 0.0, 0.3), new Vec3(0.15, 0.0, -0.3)};
        this.offsets = CollectionsKt.listOf(vec3Array);
    }

    public FallingPlayer(@NotNull EntityPlayerSP player, boolean predict) {
        Intrinsics.checkNotNullParameter(player, "player");
        this(predict ? player.posX + player.motionX : player.posX, predict ? player.posY + player.motionY : player.posY, predict ? player.posZ + player.motionZ : player.posZ, player.motionX, player.motionY, player.motionZ, player.rotationYaw, player.moveStrafing, player.moveForward);
    }

    public /* synthetic */ FallingPlayer(EntityPlayerSP entityPlayerSP, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            bl = false;
        }
        this(entityPlayerSP, bl);
    }

    private final void calculateForTick() {
        this.strafe *= 0.98f;
        this.forward *= 0.98f;
        float v = this.strafe * this.strafe + this.forward * this.forward;
        if (v >= 1.0E-4f) {
            v = this.getMc().thePlayer.jumpMovementFactor / RangesKt.coerceAtLeast((float)Math.sqrt(v), 1.0f);
            this.strafe *= v;
            this.forward *= v;
            float f1 = (float)Math.sin(MathExtensionsKt.toRadians(this.yaw));
            float f2 = (float)Math.cos(MathExtensionsKt.toRadians(this.yaw));
            this.motionX += (double)(this.strafe * f2 - this.forward * f1);
            this.motionZ += (double)(this.forward * f2 + this.strafe * f1);
        }
        this.motionY -= 0.08;
        this.motionX *= 0.91;
        this.motionY *= (double)0.98f;
        this.motionY *= 0.91;
        this.motionZ *= 0.91;
        this.x += this.motionX;
        this.y += this.motionY;
        this.z += this.motionZ;
    }

    @Nullable
    public final CollisionResult findCollision(int ticks) {
        for (int j = 0; j < ticks; ++j) {
            int i2 = j;
            boolean bl = false;
            Vec3 start = new Vec3(this.x, this.y, this.z);
            this.calculateForTick();
            Vec3 end = new Vec3(this.x, this.y, this.z);
            for (Vec3 offset : this.offsets) {
                BlockPos blockPos = this.rayTrace(MathExtensionsKt.plus(start, offset), end);
                if (blockPos == null) continue;
                BlockPos it = blockPos;
                boolean bl2 = false;
                return new CollisionResult(it, i2);
            }
        }
        return null;
    }

    private final BlockPos rayTrace(Vec3 start, Vec3 end) {
        MovingObjectPosition movingObjectPosition = this.getMc().theWorld.rayTraceBlocks(start, end, true);
        if (movingObjectPosition == null) {
            return null;
        }
        MovingObjectPosition result2 = movingObjectPosition;
        return result2.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK && result2.sideHit == EnumFacing.UP ? result2.getBlockPos() : null;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/avocado/utils/movement/FallingPlayer$CollisionResult;", "", "pos", "Lnet/minecraft/util/BlockPos;", "tick", "", "<init>", "(Lnet/minecraft/util/BlockPos;I)V", "getPos", "()Lnet/minecraft/util/BlockPos;", "getTick", "()I", "Avocado"})
    public static final class CollisionResult {
        @NotNull
        private final BlockPos pos;
        private final int tick;

        public CollisionResult(@NotNull BlockPos pos, int tick) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            this.pos = pos;
            this.tick = tick;
        }

        @NotNull
        public final BlockPos getPos() {
            return this.pos;
        }

        public final int getTick() {
            return this.tick;
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086\u0002\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/utils/movement/FallingPlayer$Companion;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "invoke", "Lnet/ccbluex/avocado/utils/movement/FallingPlayer;", "Avocado"})
    public static final class Companion
    implements MinecraftInstance {
        private Companion() {
        }

        @NotNull
        public final FallingPlayer invoke() {
            return new FallingPlayer(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY, this.getMc().thePlayer.posZ, this.getMc().thePlayer.motionX, this.getMc().thePlayer.motionY, this.getMc().thePlayer.motionZ, this.getMc().thePlayer.rotationYaw, this.getMc().thePlayer.moveStrafing, this.getMc().thePlayer.moveForward);
        }

        @Override
        @NotNull
        public Minecraft getMc() {
            return MinecraftInstance.DefaultImpls.getMc(this);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

