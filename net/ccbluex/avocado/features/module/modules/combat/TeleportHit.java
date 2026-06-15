/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import javax.vecmath.Vector3d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.pathfinding.PathUtils;
import net.ccbluex.avocado.utils.rotation.RaycastUtils;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u00020\t\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/TeleportHit;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "targetEntity", "Lnet/minecraft/entity/EntityLivingBase;", "shouldHit", "", "onMotion", "", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTeleportHit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeleportHit.kt\nnet/ccbluex/avocado/features/module/modules/combat/TeleportHit\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,75:1\n1863#2,2:76\n1#3:78\n22#4,7:79\n*S KotlinDebug\n*F\n+ 1 TeleportHit.kt\nnet/ccbluex/avocado/features/module/modules/combat/TeleportHit\n*L\n53#1:76,2\n29#1:79,7\n*E\n"})
public final class TeleportHit
extends Module {
    @NotNull
    public static final TeleportHit INSTANCE;
    @Nullable
    private static EntityLivingBase targetEntity;
    private static boolean shouldHit;
    @NotNull
    private static final Unit onMotion;

    private TeleportHit() {
        super("TeleportHit", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    private static final boolean onMotion$lambda$4$lambda$0(Entity raycastedEntity) {
        Intrinsics.checkNotNullParameter(raycastedEntity, "raycastedEntity");
        return raycastedEntity instanceof EntityLivingBase;
    }

    private static final Unit onMotion$lambda$4(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getEventState() != EventState.PRE) {
            return Unit.INSTANCE;
        }
        Entity facedEntity = RaycastUtils.raycastEntity$default(RaycastUtils.INSTANCE, 100.0, 0.0f, 0.0f, TeleportHit::onMotion$lambda$4$lambda$0, 6, null);
        EntityPlayerSP entityPlayerSP = TeleportHit.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (TeleportHit.INSTANCE.getMc().gameSettings.keyBindAttack.isKeyDown() && EntityUtils.INSTANCE.isSelected(facedEntity, true)) {
            Entity entity = facedEntity;
            Double d2 = entity != null ? Double.valueOf(entity.getDistanceSqToEntity(TeleportHit.INSTANCE.getMc().thePlayer)) : null;
            Intrinsics.checkNotNull(d2);
            if (d2 >= 1.0) {
                Intrinsics.checkNotNull(facedEntity, "null cannot be cast to non-null type net.minecraft.entity.EntityLivingBase");
                targetEntity = (EntityLivingBase)facedEntity;
            }
        }
        EntityLivingBase entityLivingBase = targetEntity;
        if (entityLivingBase != null) {
            EntityLivingBase it = entityLivingBase;
            boolean bl = false;
            if (!shouldHit) {
                shouldHit = true;
                return Unit.INSTANCE;
            }
            if (thePlayer.fallDistance > 0.0f) {
                Vec3 rotationVector = RotationUtils.INSTANCE.getVectorForRotation(TeleportHit.INSTANCE.getMc().thePlayer.rotationYaw, 0.0f);
                double x = TeleportHit.INSTANCE.getMc().thePlayer.posX + rotationVector.xCoord * (double)(TeleportHit.INSTANCE.getMc().thePlayer.getDistanceToEntity(it) - 1.0f);
                double z = TeleportHit.INSTANCE.getMc().thePlayer.posZ + rotationVector.zCoord * (double)(TeleportHit.INSTANCE.getMc().thePlayer.getDistanceToEntity(it) - 1.0f);
                double y = it.posY + 0.25;
                Iterable $this$forEach$iv = PathUtils.INSTANCE.findPath(x, y + 1.0, z, 4.0);
                boolean $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    Vector3d pos = (Vector3d)element$iv;
                    boolean bl2 = false;
                    PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(pos.x, pos.y, pos.z, false), false, 2, null);
                }
                thePlayer.swingItem();
                PacketUtils.sendPacket$default(new C02PacketUseEntity((Entity)it, C02PacketUseEntity.Action.ATTACK), false, 2, null);
                thePlayer.onCriticalHit(it);
                shouldHit = false;
                targetEntity = null;
            } else if (thePlayer.onGround) {
                thePlayer.jump();
            }
        } else {
            TeleportHit $this$onMotion_u24lambda_u244_u24lambda_u243 = INSTANCE;
            boolean bl = false;
            shouldHit = false;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new TeleportHit();
        Listenable listenable = INSTANCE;
        Function1<MotionEvent, Unit> action$iv = TeleportHit::onMotion$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
    }
}

