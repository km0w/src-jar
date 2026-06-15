/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.rotation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.ccbluex.avocado.features.module.modules.combat.Backtrack;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\fH\u0007J2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\f\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/utils/rotation/RaycastUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "raycastEntity", "Lnet/minecraft/entity/Entity;", "range", "", "yaw", "", "pitch", "entityFilter", "Lkotlin/Function1;", "", "runWithModifiedRaycastResult", "", "rotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "wallRange", "action", "Lnet/minecraft/util/MovingObjectPosition;", "Avocado"})
public final class RaycastUtils
implements MinecraftInstance {
    @NotNull
    public static final RaycastUtils INSTANCE = new RaycastUtils();

    private RaycastUtils() {
    }

    @JvmOverloads
    @Nullable
    public final Entity raycastEntity(double range, float yaw, float pitch, @NotNull Function1<? super Entity, Boolean> entityFilter) {
        Intrinsics.checkNotNullParameter(entityFilter, "entityFilter");
        Entity renderViewEntity = this.getMc().getRenderViewEntity();
        if (renderViewEntity == null || this.getMc().theWorld == null) {
            return null;
        }
        Ref.DoubleRef blockReachDistance = new Ref.DoubleRef();
        blockReachDistance.element = range;
        Vec3 eyePosition = PlayerExtensionKt.getEyes(renderViewEntity);
        Vec3 entityLook = RotationUtils.INSTANCE.getVectorForRotation(yaw, pitch);
        Vec3 vec = MathExtensionsKt.plus(eyePosition, MathExtensionsKt.times(entityLook, blockReachDistance.element));
        List<Entity> entityList = this.getMc().theWorld.getEntities(Entity.class, arg_0 -> RaycastUtils.raycastEntity$lambda$1(arg_0 -> RaycastUtils.raycastEntity$lambda$0(renderViewEntity, arg_0), arg_0));
        Ref.ObjectRef pointedEntity = new Ref.ObjectRef();
        for (Entity entity : entityList) {
            Intrinsics.checkNotNull(entity);
            if (!entityFilter.invoke(entity).booleanValue()) continue;
            Function0<Boolean> checkEntity = () -> RaycastUtils.raycastEntity$lambda$2(entity, eyePosition, vec, blockReachDistance, pointedEntity, renderViewEntity);
            checkEntity.invoke();
            if (!Intrinsics.areEqual(Backtrack.INSTANCE.getMode(), "Legacy")) continue;
            Backtrack.INSTANCE.loopThroughBacktrackData(entity, checkEntity);
        }
        return (Entity)pointedEntity.element;
    }

    public static /* synthetic */ Entity raycastEntity$default(RaycastUtils raycastUtils, double d2, float f, float f2, Function1 function1, int n, Object object) {
        if ((n & 2) != 0) {
            f = RotationUtils.INSTANCE.getServerRotation().getYaw();
        }
        if ((n & 4) != 0) {
            f2 = RotationUtils.INSTANCE.getServerRotation().getPitch();
        }
        return raycastUtils.raycastEntity(d2, f, f2, function1);
    }

    public final void runWithModifiedRaycastResult(@NotNull Rotation rotation, double range, double wallRange, @NotNull Function1<? super MovingObjectPosition, Unit> action) {
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(action, "action");
        Entity entity = this.getMc().getRenderViewEntity();
        Entity prevPointedEntity = this.getMc().pointedEntity;
        MovingObjectPosition prevObjectMouseOver = this.getMc().objectMouseOver;
        if (entity != null && this.getMc().theWorld != null) {
            this.getMc().pointedEntity = null;
            double buildReach = this.getMc().playerController.getCurrentGameType().isCreative() ? 5.0 : 4.5;
            Vec3 vec3 = PlayerExtensionKt.getEyes(entity);
            Vec3 vec31 = RotationUtils.INSTANCE.getVectorForRotation(rotation);
            Vec3 vec32 = vec3.addVector(vec31.xCoord * buildReach, vec31.yCoord * buildReach, vec31.zCoord * buildReach);
            this.getMc().objectMouseOver = entity.worldObj.rayTraceBlocks(vec3, vec32, false, false, true);
            double d1 = buildReach;
            boolean flag = false;
            if (this.getMc().playerController.extendedReach()) {
                d1 = 6.0;
            } else if (buildReach > 3.0) {
                flag = true;
            }
            if (this.getMc().objectMouseOver != null) {
                d1 = this.getMc().objectMouseOver.hitVec.distanceTo(vec3);
            }
            Entity pointedEntity = null;
            Vec3 vec33 = null;
            List<EntityLivingBase> list = this.getMc().theWorld.getEntities(EntityLivingBase.class, arg_0 -> RaycastUtils.runWithModifiedRaycastResult$lambda$4(arg_0 -> RaycastUtils.runWithModifiedRaycastResult$lambda$3(entity, arg_0), arg_0));
            double d2 = d1;
            for (EntityLivingBase entity1 : list) {
                Iterator iterator2;
                float f1 = entity1.getCollisionBorderSize();
                ArrayList<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
                boxes.add(entity1.getEntityBoundingBox().expand(f1, f1, f1));
                Intrinsics.checkNotNull(entity1);
                Backtrack.INSTANCE.loopThroughBacktrackData(entity1, () -> RaycastUtils.runWithModifiedRaycastResult$lambda$5(boxes, entity1, f1));
                Intrinsics.checkNotNullExpressionValue(boxes.iterator(), "iterator(...)");
                while (iterator2.hasNext()) {
                    Object e2 = iterator2.next();
                    Intrinsics.checkNotNullExpressionValue(e2, "next(...)");
                    AxisAlignedBB box = (AxisAlignedBB)e2;
                    MovingObjectPosition intercept = box.calculateIntercept(vec3, vec32);
                    if (box.isVecInside(vec3)) {
                        if (!(d2 >= 0.0)) continue;
                        pointedEntity = entity1;
                        MovingObjectPosition movingObjectPosition = intercept;
                        vec33 = movingObjectPosition == null ? vec3 : movingObjectPosition.hitVec;
                        d2 = 0.0;
                        continue;
                    }
                    if (intercept == null) continue;
                    double d3 = vec3.distanceTo(intercept.hitVec);
                    Vec3 vec34 = intercept.hitVec;
                    Intrinsics.checkNotNullExpressionValue(vec34, "hitVec");
                    if (!RotationUtils.INSTANCE.isVisible(vec34)) {
                        if (!(d3 <= wallRange) || !(d3 < d2) && !(d2 == 0.0)) continue;
                        pointedEntity = entity1;
                        vec33 = intercept.hitVec;
                        d2 = d3;
                        continue;
                    }
                    if (!(d3 < d2) && !(d2 == 0.0)) continue;
                    if (entity1 == entity.ridingEntity && !entity.canRiderInteract()) {
                        if (!(d2 == 0.0)) continue;
                        pointedEntity = entity1;
                        vec33 = intercept.hitVec;
                        continue;
                    }
                    pointedEntity = entity1;
                    vec33 = intercept.hitVec;
                    d2 = d3;
                }
            }
            if (pointedEntity != null && flag && vec3.distanceTo(vec33) > range) {
                pointedEntity = null;
                this.getMc().objectMouseOver = new MovingObjectPosition(MovingObjectPosition.MovingObjectType.MISS, Objects.requireNonNull(vec33), null, new BlockPos(vec33));
            }
            if (pointedEntity != null && (d2 < d1 || this.getMc().objectMouseOver == null)) {
                this.getMc().objectMouseOver = new MovingObjectPosition(pointedEntity, vec33);
                if (pointedEntity instanceof EntityLivingBase || pointedEntity instanceof EntityItemFrame) {
                    this.getMc().pointedEntity = pointedEntity;
                }
            }
            MovingObjectPosition movingObjectPosition = this.getMc().objectMouseOver;
            Intrinsics.checkNotNullExpressionValue(movingObjectPosition, "objectMouseOver");
            action.invoke(movingObjectPosition);
            this.getMc().objectMouseOver = prevObjectMouseOver;
            this.getMc().pointedEntity = prevPointedEntity;
        }
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @JvmOverloads
    @Nullable
    public final Entity raycastEntity(double range, float yaw, @NotNull Function1<? super Entity, Boolean> entityFilter) {
        Intrinsics.checkNotNullParameter(entityFilter, "entityFilter");
        return RaycastUtils.raycastEntity$default(this, range, yaw, 0.0f, entityFilter, 4, null);
    }

    @JvmOverloads
    @Nullable
    public final Entity raycastEntity(double range, @NotNull Function1<? super Entity, Boolean> entityFilter) {
        Intrinsics.checkNotNullParameter(entityFilter, "entityFilter");
        return RaycastUtils.raycastEntity$default(this, range, 0.0f, 0.0f, entityFilter, 6, null);
    }

    private static final boolean raycastEntity$lambda$0(Entity $renderViewEntity, Entity it) {
        return !(it == null || !(it instanceof EntityLivingBase) && !(it instanceof EntityLargeFireball) || it instanceof EntityPlayer && ((EntityPlayer)it).isSpectator() || !it.canBeCollidedWith() || Intrinsics.areEqual(it, $renderViewEntity));
    }

    private static final boolean raycastEntity$lambda$1(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean raycastEntity$lambda$2(Entity $entity, Vec3 $eyePosition, Vec3 $vec, Ref.DoubleRef $blockReachDistance, Ref.ObjectRef $pointedEntity, Entity $renderViewEntity) {
        double eyeDistance;
        Intrinsics.checkNotNull($entity);
        AxisAlignedBB axisAlignedBB = PlayerExtensionKt.getHitBox($entity);
        MovingObjectPosition movingObjectPosition = axisAlignedBB.calculateIntercept($eyePosition, $vec);
        if (axisAlignedBB.isVecInside($eyePosition)) {
            if ($blockReachDistance.element >= 0.0) {
                $pointedEntity.element = $entity;
                $blockReachDistance.element = 0.0;
            }
        } else if (movingObjectPosition != null && ((eyeDistance = $eyePosition.distanceTo(movingObjectPosition.hitVec)) < $blockReachDistance.element || $blockReachDistance.element == 0.0)) {
            if (Intrinsics.areEqual($entity, $renderViewEntity.ridingEntity) && !$renderViewEntity.canRiderInteract()) {
                if ($blockReachDistance.element == 0.0) {
                    $pointedEntity.element = $entity;
                }
            } else {
                $pointedEntity.element = $entity;
                $blockReachDistance.element = eyeDistance;
            }
        }
        return false;
    }

    private static final boolean runWithModifiedRaycastResult$lambda$3(Entity $entity, EntityLivingBase it) {
        return it != null && (!(it instanceof EntityPlayer) || !((EntityPlayer)it).isSpectator()) && it.canBeCollidedWith() && !Intrinsics.areEqual(it, $entity);
    }

    private static final boolean runWithModifiedRaycastResult$lambda$4(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean runWithModifiedRaycastResult$lambda$5(ArrayList $boxes, EntityLivingBase $entity1, float $f1) {
        $boxes.add($entity1.getEntityBoundingBox().expand($f1, $f1, $f1));
        return false;
    }
}

