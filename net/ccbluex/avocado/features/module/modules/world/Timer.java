/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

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
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0016\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/Timer;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "speed", "", "getSpeed", "()F", "speed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "onDisable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onWorld", "getOnWorld", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timer.kt\nnet/ccbluex/avocado/features/module/modules/world/Timer\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,43:1\n22#2,7:44\n22#2,7:51\n*S KotlinDebug\n*F\n+ 1 Timer.kt\nnet/ccbluex/avocado/features/module/modules/world/Timer\n*L\n27#1:44,7\n38#1:51,7\n*E\n"})
public final class Timer
extends Module {
    @NotNull
    public static final Timer INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue speed$delegate;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onWorld;

    private Timer() {
        super("Timer", Category.WORLD, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getSpeed() {
        return ((Number)speed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    @Override
    public void onDisable() {
        if (this.getMc().thePlayer == null) {
            return;
        }
        this.getMc().timer.timerSpeed = 1.0f;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Timer.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Always") || Intrinsics.areEqual(INSTANCE.getMode(), "OnMove") && PlayerExtensionKt.isMoving(player) || Intrinsics.areEqual(INSTANCE.getMode(), "NoMove") && !PlayerExtensionKt.isMoving(player)) {
            Timer.INSTANCE.getMc().timer.timerSpeed = INSTANCE.getSpeed();
            return Unit.INSTANCE;
        }
        Timer.INSTANCE.getMc().timer.timerSpeed = 1.0f;
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$1(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getWorldClient() == null) {
            INSTANCE.setState(false);
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Timer.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Timer.class, "speed", "getSpeed()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Timer();
        object = new String[]{"OnMove", "NoMove", "Always"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "OnMove", null, 8, null);
        speed$delegate = Configurable.float$default(INSTANCE, "Speed", 2.0f, RangesKt.rangeTo(0.1f, 10.0f), null, null, 24, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Timer::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Timer::onWorld$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

