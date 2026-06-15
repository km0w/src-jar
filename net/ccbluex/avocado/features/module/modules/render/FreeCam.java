/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.event.CameraPositionEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MovementInputEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.InputExtensionsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0006\u0010 \u001a\u00020\u0014J\u0006\u0010!\u001a\u00020\u0014J\u000e\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020$J\u001e\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\u000bR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0016\u001a\u00020\u0014\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010*\u001a\u00020\u0014\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b+\u0010\u0018\u00a8\u0006-"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/FreeCam;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "speed", "", "getSpeed", "()F", "speed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "allowCameraInteract", "", "getAllowCameraInteract", "()Z", "allowCameraInteract$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "allowRotationChange", "getAllowRotationChange", "allowRotationChange$delegate", "onEnable", "", "onDisable", "onInputEvent", "getOnInputEvent", "()Lkotlin/Unit;", "Lkotlin/Unit;", "originalPos", "Lnet/ccbluex/avocado/features/module/modules/render/FreeCam$PositionPair;", "pos", "updatePosition", "velocity", "Lnet/minecraft/util/Vec3;", "useModifiedPosition", "restoreOriginalPosition", "renderPlayerFromAllPerspectives", "entity", "Lnet/minecraft/entity/EntityLivingBase;", "modifyRaycast", "original", "Lnet/minecraft/entity/Entity;", "tickDelta", "shouldDisableRotations", "onWorldChange", "getOnWorldChange", "PositionPair", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFreeCam.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FreeCam.kt\nnet/ccbluex/avocado/features/module/modules/render/FreeCam\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,123:1\n1#2:124\n22#3,7:125\n22#3,7:132\n*S KotlinDebug\n*F\n+ 1 FreeCam.kt\nnet/ccbluex/avocado/features/module/modules/render/FreeCam\n*L\n48#1:125,7\n118#1:132,7\n*E\n"})
public final class FreeCam
extends Module {
    @NotNull
    public static final FreeCam INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue speed$delegate;
    @NotNull
    private static final BoolValue allowCameraInteract$delegate;
    @NotNull
    private static final BoolValue allowRotationChange$delegate;
    @NotNull
    private static final Unit onInputEvent;
    @Nullable
    private static PositionPair originalPos;
    @Nullable
    private static PositionPair pos;
    @NotNull
    private static final Unit onWorldChange;

    private FreeCam() {
        super("FreeCam", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final float getSpeed() {
        return ((Number)speed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final boolean getAllowCameraInteract() {
        return (Boolean)allowCameraInteract$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getAllowRotationChange() {
        return (Boolean)allowRotationChange$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    @Override
    public void onEnable() {
        this.updatePosition(MathExtensionsKt.getVec3_ZERO());
    }

    @Override
    public void onDisable() {
        pos = null;
        originalPos = null;
    }

    @NotNull
    public final Unit getOnInputEvent() {
        return onInputEvent;
    }

    private final void updatePosition(Vec3 velocity) {
        PositionPair positionPair;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        PositionPair positionPair2 = pos;
        if (positionPair2 == null) {
            positionPair2 = new PositionPair(PlayerExtensionKt.getCurrPos(player), PlayerExtensionKt.getCurrPos(player), null, 4, null);
        }
        PositionPair $this$updatePosition_u24lambda_u241 = positionPair = positionPair2;
        boolean bl = false;
        $this$updatePosition_u24lambda_u241.plusAssign(velocity);
        pos = positionPair;
    }

    public final void useModifiedPosition() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        originalPos = new PositionPair(PlayerExtensionKt.getCurrPos(player), PlayerExtensionKt.getPrevPos(player), PlayerExtensionKt.getLastTickPos(player));
        CameraPositionEvent event2 = new CameraPositionEvent(PlayerExtensionKt.getCurrPos(player), PlayerExtensionKt.getPrevPos(player), PlayerExtensionKt.getLastTickPos(player), null, 8, null);
        EventManager.INSTANCE.call((Event)event2);
        PositionPair positionPair = event2.getResult();
        if (positionPair != null) {
            PositionPair $this$useModifiedPosition_u24lambda_u242 = positionPair;
            boolean bl = false;
            PlayerExtensionKt.setPosAndPrevPos(player, $this$useModifiedPosition_u24lambda_u242.getPos(), $this$useModifiedPosition_u24lambda_u242.getLastPos(), $this$useModifiedPosition_u24lambda_u242.getExtraPos());
            return;
        }
        PositionPair positionPair2 = pos;
        if (positionPair2 == null) {
            return;
        }
        PositionPair data = positionPair2;
        PlayerExtensionKt.setPosAndPrevPos(player, data.getPos(), data.getLastPos(), data.getExtraPos());
    }

    public final void restoreOriginalPosition() {
        block1: {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return;
            }
            EntityPlayerSP player = entityPlayerSP;
            PositionPair positionPair = originalPos;
            if (positionPair == null) break block1;
            PositionPair $this$restoreOriginalPosition_u24lambda_u243 = positionPair;
            boolean bl = false;
            PlayerExtensionKt.setPosAndPrevPos(player, $this$restoreOriginalPosition_u24lambda_u243.getPos(), $this$restoreOriginalPosition_u24lambda_u243.getLastPos(), $this$restoreOriginalPosition_u24lambda_u243.getExtraPos());
        }
    }

    public final boolean renderPlayerFromAllPerspectives(@NotNull EntityLivingBase entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return this.handleEvents() && Intrinsics.areEqual(entity, this.getMc().thePlayer) || entity.isPlayerSleeping();
    }

    @NotNull
    public final Vec3 modifyRaycast(@NotNull Vec3 original, @NotNull Entity entity, float tickDelta) {
        Vec3 vec3;
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (!(this.handleEvents() && Intrinsics.areEqual(entity, this.getMc().thePlayer) && this.getAllowCameraInteract())) {
            return original;
        }
        Object object = pos;
        if (object != null && (object = ((PositionPair)object).interpolate(tickDelta)) != null) {
            Object it = object;
            boolean bl = false;
            vec3 = new Vec3(((Vec3)it).xCoord, ((Vec3)it).yCoord + (double)entity.getEyeHeight(), ((Vec3)it).zCoord);
        } else {
            vec3 = original;
        }
        return vec3;
    }

    public final boolean shouldDisableRotations() {
        return this.handleEvents() && !this.getAllowRotationChange();
    }

    @NotNull
    public final Unit getOnWorldChange() {
        return onWorldChange;
    }

    private static final Unit onInputEvent$lambda$0(MovementInputEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        double speed = INSTANCE.getSpeed();
        float yAxisMovement = event2.getOriginalInput().jump ? 1.0f : (event2.getOriginalInput().sneak ? -1.0f : 0.0f);
        Vec3 base = MovementUtils.strafe$default(MovementUtils.INSTANCE, MathExtensionsKt.getVec3_ZERO(), 0.0f, speed, 0.0, !InputExtensionsKt.isMoving(event2.getOriginalInput()), 5, null);
        Vec3 velocity = new Vec3(base.xCoord, (double)yAxisMovement * speed, base.zCoord);
        INSTANCE.updatePosition(velocity);
        InputExtensionsKt.reset(event2.getOriginalInput());
        return Unit.INSTANCE;
    }

    private static final Unit onWorldChange$lambda$5(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.setState(false);
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FreeCam.class, "speed", "getSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(FreeCam.class, "allowCameraInteract", "getAllowCameraInteract()Z", 0)), Reflection.property1(new PropertyReference1Impl(FreeCam.class, "allowRotationChange", "getAllowRotationChange()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FreeCam();
        speed$delegate = Configurable.float$default(INSTANCE, "Speed", 0.8f, RangesKt.rangeTo(0.1f, 2.0f), null, null, 24, null);
        allowCameraInteract$delegate = Configurable.boolean$default(INSTANCE, "AllowCameraInteract", true, null, 4, null);
        allowRotationChange$delegate = Configurable.boolean$default(INSTANCE, "AllowRotationChange", true, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = FreeCam::onInputEvent$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MovementInputEvent.class, new EventHook<MovementInputEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onInputEvent = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FreeCam::onWorldChange$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<MovementInputEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorldChange = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H\u0086\u0002J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/FreeCam$PositionPair;", "", "pos", "Lnet/minecraft/util/Vec3;", "lastPos", "extraPos", "<init>", "(Lnet/minecraft/util/Vec3;Lnet/minecraft/util/Vec3;Lnet/minecraft/util/Vec3;)V", "getPos", "()Lnet/minecraft/util/Vec3;", "setPos", "(Lnet/minecraft/util/Vec3;)V", "getLastPos", "setLastPos", "getExtraPos", "setExtraPos", "plusAssign", "", "velocity", "interpolate", "tickDelta", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
    public static final class PositionPair {
        @NotNull
        private Vec3 pos;
        @NotNull
        private Vec3 lastPos;
        @NotNull
        private Vec3 extraPos;

        public PositionPair(@NotNull Vec3 pos, @NotNull Vec3 lastPos, @NotNull Vec3 extraPos) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            Intrinsics.checkNotNullParameter(lastPos, "lastPos");
            Intrinsics.checkNotNullParameter(extraPos, "extraPos");
            this.pos = pos;
            this.lastPos = lastPos;
            this.extraPos = extraPos;
        }

        public /* synthetic */ PositionPair(Vec3 vec3, Vec3 vec32, Vec3 vec33, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 4) != 0) {
                vec33 = vec32;
            }
            this(vec3, vec32, vec33);
        }

        @NotNull
        public final Vec3 getPos() {
            return this.pos;
        }

        public final void setPos(@NotNull Vec3 vec3) {
            Intrinsics.checkNotNullParameter(vec3, "<set-?>");
            this.pos = vec3;
        }

        @NotNull
        public final Vec3 getLastPos() {
            return this.lastPos;
        }

        public final void setLastPos(@NotNull Vec3 vec3) {
            Intrinsics.checkNotNullParameter(vec3, "<set-?>");
            this.lastPos = vec3;
        }

        @NotNull
        public final Vec3 getExtraPos() {
            return this.extraPos;
        }

        public final void setExtraPos(@NotNull Vec3 vec3) {
            Intrinsics.checkNotNullParameter(vec3, "<set-?>");
            this.extraPos = vec3;
        }

        public final void plusAssign(@NotNull Vec3 velocity) {
            Intrinsics.checkNotNullParameter(velocity, "velocity");
            this.extraPos = this.pos;
            this.lastPos = this.pos;
            this.pos = MathExtensionsKt.plus(this.pos, velocity);
        }

        @NotNull
        public final Vec3 interpolate(float tickDelta) {
            return new Vec3(this.lastPos.xCoord + (this.pos.xCoord - this.lastPos.xCoord) * (double)tickDelta, this.lastPos.yCoord + (this.pos.yCoord - this.lastPos.yCoord) * (double)tickDelta, this.lastPos.zCoord + (this.pos.zCoord - this.lastPos.zCoord) * (double)tickDelta);
        }

        @NotNull
        public final Vec3 component1() {
            return this.pos;
        }

        @NotNull
        public final Vec3 component2() {
            return this.lastPos;
        }

        @NotNull
        public final Vec3 component3() {
            return this.extraPos;
        }

        @NotNull
        public final PositionPair copy(@NotNull Vec3 pos, @NotNull Vec3 lastPos, @NotNull Vec3 extraPos) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            Intrinsics.checkNotNullParameter(lastPos, "lastPos");
            Intrinsics.checkNotNullParameter(extraPos, "extraPos");
            return new PositionPair(pos, lastPos, extraPos);
        }

        public static /* synthetic */ PositionPair copy$default(PositionPair positionPair, Vec3 vec3, Vec3 vec32, Vec3 vec33, int n, Object object) {
            if ((n & 1) != 0) {
                vec3 = positionPair.pos;
            }
            if ((n & 2) != 0) {
                vec32 = positionPair.lastPos;
            }
            if ((n & 4) != 0) {
                vec33 = positionPair.extraPos;
            }
            return positionPair.copy(vec3, vec32, vec33);
        }

        @NotNull
        public String toString() {
            return "PositionPair(pos=" + this.pos + ", lastPos=" + this.lastPos + ", extraPos=" + this.extraPos + ")";
        }

        public int hashCode() {
            int result2 = this.pos.hashCode();
            result2 = result2 * 31 + this.lastPos.hashCode();
            result2 = result2 * 31 + this.extraPos.hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PositionPair)) {
                return false;
            }
            PositionPair positionPair = (PositionPair)other;
            if (!Intrinsics.areEqual(this.pos, positionPair.pos)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.lastPos, positionPair.lastPos)) {
                return false;
            }
            return Intrinsics.areEqual(this.extraPos, positionPair.extraPos);
        }
    }
}

