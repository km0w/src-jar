/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.StrafeEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u0019H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001e\u001a\u00020\u0019\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010 \u001a\u00020\u0019\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u001b\u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/Strafe;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "strength", "", "getStrength", "()F", "strength$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "noMoveStop", "", "getNoMoveStop", "()Z", "noMoveStop$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onGroundStrafe", "getOnGroundStrafe", "onGroundStrafe$delegate", "allDirectionsJump", "getAllDirectionsJump", "allDirectionsJump$delegate", "wasDown", "jump", "onJump", "", "getOnJump", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onEnable", "onUpdate", "getOnUpdate", "onStrafe", "getOnStrafe", "Avocado"})
@SourceDebugExtension(value={"SMAP\nStrafe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strafe.kt\nnet/ccbluex/avocado/features/module/modules/movement/Strafe\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,79:1\n22#2,7:80\n22#2,7:87\n22#2,7:94\n*S KotlinDebug\n*F\n+ 1 Strafe.kt\nnet/ccbluex/avocado/features/module/modules/movement/Strafe\n*L\n28#1:80,7\n38#1:87,7\n58#1:94,7\n*E\n"})
public final class Strafe
extends Module {
    @NotNull
    public static final Strafe INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue strength$delegate;
    @NotNull
    private static final BoolValue noMoveStop$delegate;
    @NotNull
    private static final BoolValue onGroundStrafe$delegate;
    @NotNull
    private static final BoolValue allDirectionsJump$delegate;
    private static boolean wasDown;
    private static boolean jump;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onStrafe;

    private Strafe() {
        super("Strafe", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final float getStrength() {
        return ((Number)strength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final boolean getNoMoveStop() {
        return (Boolean)noMoveStop$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getOnGroundStrafe() {
        return (Boolean)onGroundStrafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getAllDirectionsJump() {
        return (Boolean)allDirectionsJump$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @Override
    public void onEnable() {
        wasDown = false;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnStrafe() {
        return onStrafe;
    }

    private static final Unit onJump$lambda$0(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (jump) {
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Strafe.INSTANCE.getMc().thePlayer.onGround && Strafe.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown() && INSTANCE.getAllDirectionsJump() && PlayerExtensionKt.isMoving(Strafe.INSTANCE.getMc().thePlayer)) {
            EntityPlayerSP entityPlayerSP = Strafe.INSTANCE.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            if (!(PlayerExtensionKt.isInLiquid(entityPlayerSP) || Strafe.INSTANCE.getMc().thePlayer.isOnLadder() || Strafe.INSTANCE.getMc().thePlayer.isInWeb)) {
                if (Strafe.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown()) {
                    Strafe.INSTANCE.getMc().gameSettings.keyBindJump.pressed = false;
                    wasDown = true;
                }
                float yaw = Strafe.INSTANCE.getMc().thePlayer.rotationYaw;
                Strafe.INSTANCE.getMc().thePlayer.rotationYaw = MathExtensionsKt.toDegreesF(MovementUtils.INSTANCE.getDirection());
                EntityPlayerSP entityPlayerSP2 = Strafe.INSTANCE.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP2, "thePlayer");
                PlayerExtensionKt.tryJump(entityPlayerSP2);
                Strafe.INSTANCE.getMc().thePlayer.rotationYaw = yaw;
                jump = true;
                if (!wasDown) return Unit.INSTANCE;
                Strafe.INSTANCE.getMc().gameSettings.keyBindJump.pressed = true;
                wasDown = false;
                return Unit.INSTANCE;
            }
        }
        jump = false;
        return Unit.INSTANCE;
    }

    private static final Unit onStrafe$lambda$2(StrafeEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!PlayerExtensionKt.isMoving(Strafe.INSTANCE.getMc().thePlayer)) {
            if (INSTANCE.getNoMoveStop()) {
                Strafe.INSTANCE.getMc().thePlayer.motionX = 0.0;
                Strafe.INSTANCE.getMc().thePlayer.motionZ = 0.0;
            }
            return Unit.INSTANCE;
        }
        float shotSpeed = MovementUtils.INSTANCE.getSpeed();
        float speed = shotSpeed * INSTANCE.getStrength();
        double motionX = Strafe.INSTANCE.getMc().thePlayer.motionX * (double)(1.0f - INSTANCE.getStrength());
        double motionZ = Strafe.INSTANCE.getMc().thePlayer.motionZ * (double)(1.0f - INSTANCE.getStrength());
        if (!Strafe.INSTANCE.getMc().thePlayer.onGround || INSTANCE.getOnGroundStrafe()) {
            double yaw = MovementUtils.INSTANCE.getDirection();
            Strafe.INSTANCE.getMc().thePlayer.motionX = -Math.sin(yaw) * (double)speed + motionX;
            Strafe.INSTANCE.getMc().thePlayer.motionZ = Math.cos(yaw) * (double)speed + motionZ;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Strafe.class, "strength", "getStrength()F", 0)), Reflection.property1(new PropertyReference1Impl(Strafe.class, "noMoveStop", "getNoMoveStop()Z", 0)), Reflection.property1(new PropertyReference1Impl(Strafe.class, "onGroundStrafe", "getOnGroundStrafe()Z", 0)), Reflection.property1(new PropertyReference1Impl(Strafe.class, "allDirectionsJump", "getAllDirectionsJump()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Strafe();
        strength$delegate = Configurable.float$default(INSTANCE, "Strength", 0.5f, RangesKt.rangeTo(0.0f, 1.0f), null, null, 24, null);
        noMoveStop$delegate = Configurable.boolean$default(INSTANCE, "NoMoveStop", false, null, 4, null);
        onGroundStrafe$delegate = Configurable.boolean$default(INSTANCE, "OnGroundStrafe", false, null, 4, null);
        allDirectionsJump$delegate = Configurable.boolean$default(INSTANCE, "AllDirectionsJump", false, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Strafe::onJump$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<JumpEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Strafe::onUpdate$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<JumpEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Strafe::onStrafe$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StrafeEvent.class, new EventHook<JumpEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStrafe = Unit.INSTANCE;
    }
}

