/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.extensions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.injection.implementations.IMixinEntity;
import net.ccbluex.avocado.utils.attack.CPSCounter;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000v\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u001a\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\u000f\u001a\u00020\u0010*\u00020\u0011\u001a\n\u0010\u0012\u001a\u00020\b*\u00020\u0002\u001a\n\u0010\u0013\u001a\u00020\b*\u00020\u0002\u001a\n\u0010\u0014\u001a\u00020\b*\u00020\u0011\u001a(\u00105\u001a\u000206*\u00020\u00022\u0006\u0010'\u001a\u00020\r2\b\b\u0002\u0010%\u001a\u00020\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r\u001a'\u00107\u001a\u000206*\u00020\t2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010:\u001a\u0015\u0010G\u001a\u000206*\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0086\u0002\u001a#\u0010C\u001a\u00020\r*\u00020\u00022\u0006\u0010H\u001a\u00020\r2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010J\u001a\n\u0010K\u001a\u000206*\u00020\t\u001a\n\u0010L\u001a\u000206*\u00020\t\u001a\n\u0010M\u001a\u000206*\u00020\t\u001a\u0015\u0010N\u001a\u000206*\u00020,2\u0006\u0010O\u001a\u00020\bH\u0086\u0004\u001a.\u0010P\u001a\u00020\b*\u00020\t2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020\r2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010W\u001a\u0012\u0010X\u001a\u00020\b*\u00020\t2\u0006\u0010V\u001a\u00020W\u001a\n\u0010Y\u001a\u000206*\u00020\t\u001a7\u0010Z\u001a\u000206*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\b2\f\u0010\\\u001a\b\u0012\u0004\u0012\u0002060]H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010^\"*\u0010\u0017\u001a\u00020\u0016*\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u00168F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\"*\u0010\u001c\u001a\u00020\u0016*\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u00168F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b\"\u0015\u0010\u001f\u001a\u00020\u0006*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b \u0010!\"\u0015\u0010\"\u001a\u00020\r*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b#\u0010$\"\u0015\u0010%\u001a\u00020\r*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b&\u0010$\"\u0015\u0010'\u001a\u00020\r*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b(\u0010$\"\u0015\u0010)\u001a\u00020\r*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b*\u0010$\"\u0017\u0010+\u001a\u00020\b*\u0004\u0018\u00010,8F\u00a2\u0006\u0006\u001a\u0004\b+\u0010-\"\u0015\u0010.\u001a\u00020\u0010*\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b/\u00100\"\u0015\u00101\u001a\u00020\u0010*\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b2\u00100\"\u0015\u00103\u001a\u00020\b*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b3\u00104\"(\u0010;\u001a\u00020\u000b*\u00020\t2\u0006\u00108\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?\"(\u0010@\u001a\u00020\u000b*\u00020\t2\u0006\u00109\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?\"\u0015\u0010C\u001a\u00020\r*\u00020D8F\u00a2\u0006\u0006\u001a\u0004\bE\u0010F\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006_"}, d2={"getDistanceToEntityBox", "", "Lnet/minecraft/entity/Entity;", "entity", "getDistanceToBox", "box", "Lnet/minecraft/util/AxisAlignedBB;", "isNearEdge", "", "Lnet/minecraft/client/entity/EntityPlayerSP;", "threshold", "", "getNearestPointBB", "Lnet/minecraft/util/Vec3;", "eye", "getPing", "", "Lnet/minecraft/entity/player/EntityPlayer;", "isAnimal", "isMob", "isClientFriend", "value", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "rotation", "getRotation", "(Lnet/minecraft/entity/Entity;)Lnet/ccbluex/avocado/utils/rotation/Rotation;", "setRotation", "(Lnet/minecraft/entity/Entity;Lnet/ccbluex/avocado/utils/rotation/Rotation;)V", "prevRotation", "getPrevRotation", "setPrevRotation", "hitBox", "getHitBox", "(Lnet/minecraft/entity/Entity;)Lnet/minecraft/util/AxisAlignedBB;", "eyes", "getEyes", "(Lnet/minecraft/entity/Entity;)Lnet/minecraft/util/Vec3;", "prevPos", "getPrevPos", "currPos", "getCurrPos", "lastTickPos", "getLastTickPos", "isMoving", "Lnet/minecraft/entity/EntityLivingBase;", "(Lnet/minecraft/entity/EntityLivingBase;)Z", "airTicks", "getAirTicks", "(Lnet/minecraft/client/entity/EntityPlayerSP;)I", "groundTicks", "getGroundTicks", "isInLiquid", "(Lnet/minecraft/entity/Entity;)Z", "setPosAndPrevPos", "", "setFixedSensitivityAngles", "yaw", "pitch", "(Lnet/minecraft/client/entity/EntityPlayerSP;Ljava/lang/Float;Ljava/lang/Float;)V", "fixedSensitivityYaw", "getFixedSensitivityYaw", "(Lnet/minecraft/client/entity/EntityPlayerSP;)F", "setFixedSensitivityYaw", "(Lnet/minecraft/client/entity/EntityPlayerSP;F)V", "fixedSensitivityPitch", "getFixedSensitivityPitch", "setFixedSensitivityPitch", "interpolatedPosition", "Lnet/ccbluex/avocado/injection/implementations/IMixinEntity;", "getInterpolatedPosition", "(Lnet/ccbluex/avocado/injection/implementations/IMixinEntity;)Lnet/minecraft/util/Vec3;", "plusAssign", "start", "extraHeight", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/Vec3;Ljava/lang/Float;)Lnet/minecraft/util/Vec3;", "stopY", "stopXZ", "stop", "setSprintSafely", "new", "onPlayerRightClick", "clickPos", "Lnet/minecraft/util/BlockPos;", "side", "Lnet/minecraft/util/EnumFacing;", "clickVec", "stack", "Lnet/minecraft/item/ItemStack;", "sendUseItem", "tryJump", "attackEntityWithModifiedSprint", "affectMovementBySprint", "swing", "Lkotlin/Function0;", "(Lnet/minecraft/client/entity/EntityPlayerSP;Lnet/minecraft/entity/Entity;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)V", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPlayerExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerExtension.kt\nnet/ccbluex/avocado/utils/extensions/PlayerExtensionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1#2:333\n*E\n"})
public final class PlayerExtensionKt {
    public static final double getDistanceToEntityBox(@NotNull Entity $this$getDistanceToEntityBox, @NotNull Entity entity) {
        Intrinsics.checkNotNullParameter($this$getDistanceToEntityBox, "<this>");
        Intrinsics.checkNotNullParameter(entity, "entity");
        return PlayerExtensionKt.getEyes($this$getDistanceToEntityBox).distanceTo(PlayerExtensionKt.getNearestPointBB(PlayerExtensionKt.getEyes($this$getDistanceToEntityBox), PlayerExtensionKt.getHitBox(entity)));
    }

    public static final double getDistanceToBox(@NotNull Entity $this$getDistanceToBox, @NotNull AxisAlignedBB box) {
        Intrinsics.checkNotNullParameter($this$getDistanceToBox, "<this>");
        Intrinsics.checkNotNullParameter(box, "box");
        return PlayerExtensionKt.getEyes($this$getDistanceToBox).distanceTo(PlayerExtensionKt.getNearestPointBB(PlayerExtensionKt.getEyes($this$getDistanceToBox), box));
    }

    public static final boolean isNearEdge(@NotNull EntityPlayerSP $this$isNearEdge, float threshold) {
        Intrinsics.checkNotNullParameter($this$isNearEdge, "<this>");
        Vec3 playerPos = new Vec3($this$isNearEdge.posX, $this$isNearEdge.posY, $this$isNearEdge.posZ);
        BlockPos blockPos = new BlockPos(playerPos);
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        for (int x = -3; x < 4; ++x) {
            for (int z = -3; z < 4; ++z) {
                Vec3 checkPosCenter;
                double distance;
                BlockPos.MutableBlockPos checkPos = BlockExtensionKt.set(mutable, blockPos, x, -1, z);
                if (!$this$isNearEdge.worldObj.isAirBlock(checkPos) || !((distance = playerPos.distanceTo(checkPosCenter = new Vec3((double)checkPos.getX() + 0.5, checkPos.getY(), (double)checkPos.getZ() + 0.5))) <= (double)threshold)) continue;
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final Vec3 getNearestPointBB(@NotNull Vec3 eye, @NotNull AxisAlignedBB box) {
        Intrinsics.checkNotNullParameter(eye, "eye");
        Intrinsics.checkNotNullParameter(box, "box");
        double[] dArray = new double[]{eye.xCoord, eye.yCoord, eye.zCoord};
        double[] origin = dArray;
        double[] dArray2 = new double[]{box.minX, box.minY, box.minZ};
        double[] destMins = dArray2;
        double[] dArray3 = new double[]{box.maxX, box.maxY, box.maxZ};
        double[] destMaxs = dArray3;
        for (int i2 = 0; i2 < 3; ++i2) {
            if (origin[i2] > destMaxs[i2]) {
                origin[i2] = destMaxs[i2];
                continue;
            }
            if (!(origin[i2] < destMins[i2])) continue;
            origin[i2] = destMins[i2];
        }
        return new Vec3(origin[0], origin[1], origin[2]);
    }

    public static final int getPing(@NotNull EntityPlayer $this$getPing) {
        Intrinsics.checkNotNullParameter($this$getPing, "<this>");
        NetworkPlayerInfo networkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo($this$getPing.getUniqueID());
        return networkPlayerInfo != null ? networkPlayerInfo.getResponseTime() : 0;
    }

    public static final boolean isAnimal(@NotNull Entity $this$isAnimal) {
        Intrinsics.checkNotNullParameter($this$isAnimal, "<this>");
        return $this$isAnimal instanceof EntityAnimal || $this$isAnimal instanceof EntitySquid || $this$isAnimal instanceof EntityGolem || $this$isAnimal instanceof EntityBat;
    }

    public static final boolean isMob(@NotNull Entity $this$isMob) {
        Intrinsics.checkNotNullParameter($this$isMob, "<this>");
        return $this$isMob instanceof EntityMob || $this$isMob instanceof EntityVillager || $this$isMob instanceof EntitySlime || $this$isMob instanceof EntityGhast || $this$isMob instanceof EntityDragon;
    }

    public static final boolean isClientFriend(@NotNull EntityPlayer $this$isClientFriend) {
        Intrinsics.checkNotNullParameter($this$isClientFriend, "<this>");
        String string = $this$isClientFriend.getName();
        if (string == null) {
            return false;
        }
        String entityName = string;
        return FileManager.INSTANCE.getFriendsConfig().isFriend(ColorUtils.INSTANCE.stripColor(entityName));
    }

    @NotNull
    public static final Rotation getRotation(@Nullable Entity $this$rotation) {
        Entity entity = $this$rotation;
        Entity entity2 = $this$rotation;
        return new Rotation(entity != null ? entity.rotationYaw : 0.0f, entity2 != null ? entity2.rotationPitch : 0.0f);
    }

    public static final void setRotation(@Nullable Entity $this$rotation, @NotNull Rotation value) {
        block0: {
            Intrinsics.checkNotNullParameter(value, "value");
            Entity entity = $this$rotation;
            if (entity == null) break block0;
            Entity $this$_set_rotation__u24lambda_u240 = entity;
            boolean bl = false;
            $this$_set_rotation__u24lambda_u240.rotationYaw = value.getYaw();
            $this$_set_rotation__u24lambda_u240.rotationPitch = value.getPitch();
        }
    }

    @NotNull
    public static final Rotation getPrevRotation(@Nullable Entity $this$prevRotation) {
        Entity entity = $this$prevRotation;
        Entity entity2 = $this$prevRotation;
        return new Rotation(entity != null ? entity.prevRotationYaw : 0.0f, entity2 != null ? entity2.prevRotationPitch : 0.0f);
    }

    public static final void setPrevRotation(@Nullable Entity $this$prevRotation, @NotNull Rotation value) {
        block0: {
            Intrinsics.checkNotNullParameter(value, "value");
            Entity entity = $this$prevRotation;
            if (entity == null) break block0;
            Entity $this$_set_prevRotation__u24lambda_u241 = entity;
            boolean bl = false;
            $this$_set_prevRotation__u24lambda_u241.prevRotationYaw = value.getYaw();
            $this$_set_prevRotation__u24lambda_u241.prevRotationPitch = value.getPitch();
        }
    }

    @NotNull
    public static final AxisAlignedBB getHitBox(@NotNull Entity $this$hitBox) {
        Intrinsics.checkNotNullParameter($this$hitBox, "<this>");
        double borderSize = $this$hitBox.getCollisionBorderSize();
        AxisAlignedBB axisAlignedBB = $this$hitBox.getEntityBoundingBox().expand(borderSize, borderSize, borderSize);
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "expand(...)");
        return axisAlignedBB;
    }

    @NotNull
    public static final Vec3 getEyes(@NotNull Entity $this$eyes) {
        Intrinsics.checkNotNullParameter($this$eyes, "<this>");
        Vec3 vec3 = $this$eyes.getPositionEyes(1.0f);
        Intrinsics.checkNotNullExpressionValue(vec3, "getPositionEyes(...)");
        return vec3;
    }

    @NotNull
    public static final Vec3 getPrevPos(@NotNull Entity $this$prevPos) {
        Intrinsics.checkNotNullParameter($this$prevPos, "<this>");
        return new Vec3($this$prevPos.prevPosX, $this$prevPos.prevPosY, $this$prevPos.prevPosZ);
    }

    @NotNull
    public static final Vec3 getCurrPos(@NotNull Entity $this$currPos) {
        Intrinsics.checkNotNullParameter($this$currPos, "<this>");
        Vec3 vec3 = $this$currPos.getPositionVector();
        Intrinsics.checkNotNullExpressionValue(vec3, "getPositionVector(...)");
        return vec3;
    }

    @NotNull
    public static final Vec3 getLastTickPos(@NotNull Entity $this$lastTickPos) {
        Intrinsics.checkNotNullParameter($this$lastTickPos, "<this>");
        return new Vec3($this$lastTickPos.lastTickPosX, $this$lastTickPos.lastTickPosY, $this$lastTickPos.lastTickPosZ);
    }

    public static final boolean isMoving(@Nullable EntityLivingBase $this$isMoving) {
        boolean bl;
        EntityLivingBase entityLivingBase = $this$isMoving;
        if (entityLivingBase != null) {
            EntityLivingBase $this$_get_isMoving__u24lambda_u242 = entityLivingBase;
            boolean bl2 = false;
            bl = !($this$_get_isMoving__u24lambda_u242.moveForward == 0.0f) || !($this$_get_isMoving__u24lambda_u242.moveStrafing == 0.0f);
        } else {
            bl = false;
        }
        return bl;
    }

    public static final int getAirTicks(@NotNull EntityPlayerSP $this$airTicks) {
        Intrinsics.checkNotNullParameter($this$airTicks, "<this>");
        return MovementUtils.INSTANCE.getAirTicks();
    }

    public static final int getGroundTicks(@NotNull EntityPlayerSP $this$groundTicks) {
        Intrinsics.checkNotNullParameter($this$groundTicks, "<this>");
        return MovementUtils.INSTANCE.getGroundTicks();
    }

    public static final boolean isInLiquid(@NotNull Entity $this$isInLiquid) {
        Intrinsics.checkNotNullParameter($this$isInLiquid, "<this>");
        return $this$isInLiquid.isInWater() || $this$isInLiquid.isInLava();
    }

    public static final void setPosAndPrevPos(@NotNull Entity $this$setPosAndPrevPos, @NotNull Vec3 currPos, @NotNull Vec3 prevPos, @Nullable Vec3 lastTickPos) {
        block0: {
            Intrinsics.checkNotNullParameter($this$setPosAndPrevPos, "<this>");
            Intrinsics.checkNotNullParameter(currPos, "currPos");
            Intrinsics.checkNotNullParameter(prevPos, "prevPos");
            $this$setPosAndPrevPos.setPosition(currPos.xCoord, currPos.yCoord, currPos.zCoord);
            $this$setPosAndPrevPos.prevPosX = prevPos.xCoord;
            $this$setPosAndPrevPos.prevPosY = prevPos.yCoord;
            $this$setPosAndPrevPos.prevPosZ = prevPos.zCoord;
            Vec3 vec3 = lastTickPos;
            if (vec3 == null) break block0;
            Vec3 it = vec3;
            boolean bl = false;
            $this$setPosAndPrevPos.lastTickPosX = it.xCoord;
            $this$setPosAndPrevPos.lastTickPosY = it.yCoord;
            $this$setPosAndPrevPos.lastTickPosZ = it.zCoord;
        }
    }

    public static /* synthetic */ void setPosAndPrevPos$default(Entity entity, Vec3 vec3, Vec3 vec32, Vec3 vec33, int n, Object object) {
        if ((n & 2) != 0) {
            vec32 = vec3;
        }
        if ((n & 4) != 0) {
            vec33 = null;
        }
        PlayerExtensionKt.setPosAndPrevPos(entity, vec3, vec32, vec33);
    }

    public static final void setFixedSensitivityAngles(@NotNull EntityPlayerSP $this$setFixedSensitivityAngles, @Nullable Float yaw, @Nullable Float pitch) {
        Intrinsics.checkNotNullParameter($this$setFixedSensitivityAngles, "<this>");
        if (yaw != null) {
            PlayerExtensionKt.setFixedSensitivityYaw($this$setFixedSensitivityAngles, yaw.floatValue());
        }
        if (pitch != null) {
            PlayerExtensionKt.setFixedSensitivityPitch($this$setFixedSensitivityAngles, pitch.floatValue());
        }
    }

    public static /* synthetic */ void setFixedSensitivityAngles$default(EntityPlayerSP entityPlayerSP, Float f, Float f2, int n, Object object) {
        if ((n & 1) != 0) {
            f = null;
        }
        if ((n & 2) != 0) {
            f2 = null;
        }
        PlayerExtensionKt.setFixedSensitivityAngles(entityPlayerSP, f, f2);
    }

    public static final float getFixedSensitivityYaw(@NotNull EntityPlayerSP $this$fixedSensitivityYaw) {
        Intrinsics.checkNotNullParameter($this$fixedSensitivityYaw, "<this>");
        return RotationUtils.getFixedSensitivityAngle$default(RotationUtils.INSTANCE, MinecraftInstance.mc.thePlayer.rotationYaw, 0.0f, 0.0f, 6, null);
    }

    public static final void setFixedSensitivityYaw(@NotNull EntityPlayerSP $this$fixedSensitivityYaw, float yaw) {
        Intrinsics.checkNotNullParameter($this$fixedSensitivityYaw, "<this>");
        $this$fixedSensitivityYaw.rotationYaw = RotationUtils.getFixedSensitivityAngle$default(RotationUtils.INSTANCE, yaw, $this$fixedSensitivityYaw.rotationYaw, 0.0f, 4, null);
    }

    public static final float getFixedSensitivityPitch(@NotNull EntityPlayerSP $this$fixedSensitivityPitch) {
        Intrinsics.checkNotNullParameter($this$fixedSensitivityPitch, "<this>");
        return RotationUtils.getFixedSensitivityAngle$default(RotationUtils.INSTANCE, $this$fixedSensitivityPitch.rotationPitch, 0.0f, 0.0f, 6, null);
    }

    public static final void setFixedSensitivityPitch(@NotNull EntityPlayerSP $this$fixedSensitivityPitch, float pitch) {
        Intrinsics.checkNotNullParameter($this$fixedSensitivityPitch, "<this>");
        $this$fixedSensitivityPitch.rotationPitch = RotationUtils.getFixedSensitivityAngle$default(RotationUtils.INSTANCE, RangesKt.coerceIn(pitch, -90.0f, 90.0f), $this$fixedSensitivityPitch.rotationPitch, 0.0f, 4, null);
    }

    @NotNull
    public static final Vec3 getInterpolatedPosition(@NotNull IMixinEntity $this$interpolatedPosition) {
        Intrinsics.checkNotNullParameter($this$interpolatedPosition, "<this>");
        return new Vec3($this$interpolatedPosition.getLerpX(), $this$interpolatedPosition.getLerpY(), $this$interpolatedPosition.getLerpZ());
    }

    public static final void plusAssign(@NotNull EntityPlayerSP $this$plusAssign, float value) {
        Intrinsics.checkNotNullParameter($this$plusAssign, "<this>");
        PlayerExtensionKt.setFixedSensitivityYaw($this$plusAssign, PlayerExtensionKt.getFixedSensitivityYaw($this$plusAssign) + value);
        PlayerExtensionKt.setFixedSensitivityPitch($this$plusAssign, PlayerExtensionKt.getFixedSensitivityPitch($this$plusAssign) + value);
    }

    @NotNull
    public static final Vec3 interpolatedPosition(@NotNull Entity $this$interpolatedPosition, @NotNull Vec3 start, @Nullable Float extraHeight) {
        Intrinsics.checkNotNullParameter($this$interpolatedPosition, "<this>");
        Intrinsics.checkNotNullParameter(start, "start");
        Float f = extraHeight;
        return new Vec3(start.xCoord + ($this$interpolatedPosition.posX - start.xCoord) * (double)MinecraftInstance.mc.timer.renderPartialTicks, start.yCoord + ($this$interpolatedPosition.posY - start.yCoord) * (double)MinecraftInstance.mc.timer.renderPartialTicks + (double)(f != null ? f.floatValue() : 0.0f), start.zCoord + ($this$interpolatedPosition.posZ - start.zCoord) * (double)MinecraftInstance.mc.timer.renderPartialTicks);
    }

    public static /* synthetic */ Vec3 interpolatedPosition$default(Entity entity, Vec3 vec3, Float f, int n, Object object) {
        if ((n & 2) != 0) {
            f = null;
        }
        return PlayerExtensionKt.interpolatedPosition(entity, vec3, f);
    }

    public static final void stopY(@NotNull EntityPlayerSP $this$stopY) {
        Intrinsics.checkNotNullParameter($this$stopY, "<this>");
        $this$stopY.motionY = 0.0;
    }

    public static final void stopXZ(@NotNull EntityPlayerSP $this$stopXZ) {
        Intrinsics.checkNotNullParameter($this$stopXZ, "<this>");
        $this$stopXZ.motionX = 0.0;
        $this$stopXZ.motionZ = 0.0;
    }

    public static final void stop(@NotNull EntityPlayerSP $this$stop) {
        Intrinsics.checkNotNullParameter($this$stop, "<this>");
        PlayerExtensionKt.stopXZ($this$stop);
        PlayerExtensionKt.stopY($this$stop);
    }

    public static final void setSprintSafely(@NotNull EntityLivingBase $this$setSprintSafely, boolean bl) {
        Intrinsics.checkNotNullParameter($this$setSprintSafely, "<this>");
        if (bl == $this$setSprintSafely.isSprinting()) {
            return;
        }
        $this$setSprintSafely.setSprinting(bl);
    }

    public static final boolean onPlayerRightClick(@NotNull EntityPlayerSP $this$onPlayerRightClick, @NotNull BlockPos clickPos, @NotNull EnumFacing side, @NotNull Vec3 clickVec, @Nullable ItemStack stack) {
        boolean bl;
        Item item;
        Intrinsics.checkNotNullParameter($this$onPlayerRightClick, "<this>");
        Intrinsics.checkNotNullParameter(clickPos, "clickPos");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(clickVec, "clickVec");
        PlayerControllerMP playerControllerMP = MinecraftInstance.mc.playerController;
        if (playerControllerMP == null) {
            return false;
        }
        PlayerControllerMP controller = playerControllerMP;
        controller.syncCurrentPlayItem();
        if (!$this$onPlayerRightClick.worldObj.getWorldBorder().contains(clickPos)) {
            return false;
        }
        float[] fArray = MathExtensionsKt.toFloatArray(MathExtensionsKt.minus(clickVec, BlockExtensionKt.toVec(clickPos)));
        float facingX = fArray[0];
        float facingY = fArray[1];
        float facingZ = fArray[2];
        Function0<Boolean> sendClick = () -> PlayerExtensionKt.onPlayerRightClick$lambda$4(clickPos, side, stack, facingX, facingY, facingZ);
        if (controller.isSpectator()) {
            return sendClick.invoke();
        }
        ItemStack itemStack = stack;
        Item item2 = item = itemStack != null ? itemStack.getItem() : null;
        boolean bl2 = item2 != null ? item2.onItemUseFirst(stack, $this$onPlayerRightClick, $this$onPlayerRightClick.worldObj, clickPos, side, facingX, facingY, facingZ) : false;
        if (bl2) {
            return true;
        }
        IBlockState blockState = BlockExtensionKt.getState(clickPos);
        if (!$this$onPlayerRightClick.isSneaking() || item == null || item.doesSneakBypassUse($this$onPlayerRightClick.worldObj, clickPos, $this$onPlayerRightClick)) {
            Object object = blockState;
            boolean bl3 = object != null && (object = object.getBlock()) != null ? ((Block)object).onBlockActivated($this$onPlayerRightClick.worldObj, clickPos, blockState, $this$onPlayerRightClick, side, facingX, facingY, facingZ) : false;
            if (bl3) {
                return sendClick.invoke();
            }
        }
        if (item instanceof ItemBlock && !((ItemBlock)item).canPlaceBlockOnSide($this$onPlayerRightClick.worldObj, clickPos, side, $this$onPlayerRightClick, stack)) {
            return false;
        }
        sendClick.invoke();
        if (stack == null) {
            return false;
        }
        int prevMetadata = stack.getMetadata();
        int prevSize = stack.stackSize;
        boolean it = bl = stack.onItemUse($this$onPlayerRightClick, $this$onPlayerRightClick.worldObj, clickPos, side, facingX, facingY, facingZ);
        boolean bl4 = false;
        if (controller.isInCreativeMode()) {
            stack.setItemDamage(prevMetadata);
            stack.stackSize = prevSize;
        }
        return bl;
    }

    public static /* synthetic */ boolean onPlayerRightClick$default(EntityPlayerSP entityPlayerSP, BlockPos blockPos, EnumFacing enumFacing, Vec3 vec3, ItemStack itemStack, int n, Object object) {
        if ((n & 8) != 0) {
            itemStack = entityPlayerSP.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()];
        }
        return PlayerExtensionKt.onPlayerRightClick(entityPlayerSP, blockPos, enumFacing, vec3, itemStack);
    }

    public static final boolean sendUseItem(@NotNull EntityPlayerSP $this$sendUseItem, @NotNull ItemStack stack) {
        boolean bl;
        Intrinsics.checkNotNullParameter($this$sendUseItem, "<this>");
        Intrinsics.checkNotNullParameter(stack, "stack");
        if (MinecraftInstance.mc.playerController.isSpectator()) {
            return false;
        }
        PlayerControllerMP playerControllerMP = MinecraftInstance.mc.playerController;
        if (playerControllerMP != null) {
            playerControllerMP.syncCurrentPlayItem();
        }
        PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(stack), false, 2, null);
        int prevSize = stack.stackSize;
        ItemStack newStack = stack.useItemRightClick($this$sendUseItem.worldObj, $this$sendUseItem);
        if (!Intrinsics.areEqual(newStack, stack) || newStack.stackSize != prevSize) {
            MinecraftInstance.mc.thePlayer.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = newStack.stackSize <= 0 ? null : newStack;
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    public static final void tryJump(@NotNull EntityPlayerSP $this$tryJump) {
        Intrinsics.checkNotNullParameter($this$tryJump, "<this>");
        if (!MinecraftInstance.mc.gameSettings.keyBindJump.isKeyDown()) {
            $this$tryJump.jump();
        }
    }

    public static final void attackEntityWithModifiedSprint(@NotNull EntityPlayerSP $this$attackEntityWithModifiedSprint, @NotNull Entity entity, @Nullable Boolean affectMovementBySprint, @NotNull Function0<Unit> swing) {
        Intrinsics.checkNotNullParameter($this$attackEntityWithModifiedSprint, "<this>");
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(swing, "swing");
        boolean $i$f$attackEntityWithModifiedSprint = false;
        swing.invoke();
        MovementUtils.INSTANCE.setAffectSprintOnAttack(affectMovementBySprint);
        try {
            PlayerControllerMP playerControllerMP = MinecraftInstance.mc.playerController;
            if (playerControllerMP != null) {
                playerControllerMP.attackEntity($this$attackEntityWithModifiedSprint, entity);
            }
        }
        catch (Exception any2) {
            any2.printStackTrace();
        }
        MovementUtils.INSTANCE.setAffectSprintOnAttack(null);
        CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.LEFT);
    }

    public static /* synthetic */ void attackEntityWithModifiedSprint$default(EntityPlayerSP $this$attackEntityWithModifiedSprint_u24default, Entity entity, Boolean affectMovementBySprint, Function0 swing, int n, Object object) {
        if ((n & 2) != 0) {
            affectMovementBySprint = null;
        }
        Intrinsics.checkNotNullParameter($this$attackEntityWithModifiedSprint_u24default, "<this>");
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(swing, "swing");
        boolean $i$f$attackEntityWithModifiedSprint = false;
        swing.invoke();
        MovementUtils.INSTANCE.setAffectSprintOnAttack(affectMovementBySprint);
        try {
            PlayerControllerMP playerControllerMP = MinecraftInstance.mc.playerController;
            if (playerControllerMP != null) {
                playerControllerMP.attackEntity($this$attackEntityWithModifiedSprint_u24default, entity);
            }
        }
        catch (Exception any2) {
            any2.printStackTrace();
        }
        MovementUtils.INSTANCE.setAffectSprintOnAttack(null);
        CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.LEFT);
    }

    private static final boolean onPlayerRightClick$lambda$4(BlockPos $clickPos, EnumFacing $side, ItemStack $stack, float $facingX, float $facingY, float $facingZ) {
        PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement($clickPos, $side.getIndex(), $stack, $facingX, $facingY, $facingZ), false, 2, null);
        return true;
    }
}

