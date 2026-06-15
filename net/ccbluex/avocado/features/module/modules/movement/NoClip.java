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
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\f\u001a\u00020\u000b\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/NoClip;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "speed", "", "getSpeed", "()F", "speed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "onDisable", "", "onMove", "getOnMove", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNoClip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoClip.kt\nnet/ccbluex/avocado/features/module/modules/movement/NoClip\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,43:1\n22#2,7:44\n*S KotlinDebug\n*F\n+ 1 NoClip.kt\nnet/ccbluex/avocado/features/module/modules/movement/NoClip\n*L\n21#1:44,7\n*E\n"})
public final class NoClip
extends Module {
    @NotNull
    public static final NoClip INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue speed$delegate;
    @NotNull
    private static final Unit onMove;

    private NoClip() {
        super("NoClip", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final float getSpeed() {
        return ((Number)speed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    @Override
    public void onDisable() {
        block0: {
            if (this.getMc().thePlayer == null) break block0;
            this.getMc().thePlayer.noClip = false;
        }
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    private static final Unit onMove$lambda$0(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = NoClip.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        MovementUtils.strafe$default(MovementUtils.INSTANCE, INSTANCE.getSpeed(), true, event2, 0.0, 8, null);
        thePlayer.noClip = true;
        thePlayer.onGround = false;
        thePlayer.capabilities.isFlying = false;
        double ySpeed = 0.0;
        if (NoClip.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown()) {
            ySpeed += (double)INSTANCE.getSpeed();
        }
        if (NoClip.INSTANCE.getMc().gameSettings.keyBindSneak.isKeyDown()) {
            ySpeed -= (double)INSTANCE.getSpeed();
        }
        thePlayer.motionY = ySpeed;
        event2.setY(ySpeed);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NoClip.class, "speed", "getSpeed()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new NoClip();
        speed$delegate = Configurable.float$default(INSTANCE, "Speed", 0.5f, RangesKt.rangeTo(0.0f, 10.0f), null, null, 24, null);
        object = INSTANCE;
        Function1<MoveEvent, Unit> action$iv = NoClip::onMove$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<MoveEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
    }
}

