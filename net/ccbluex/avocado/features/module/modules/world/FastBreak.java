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
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.world.Fucker;
import net.ccbluex.avocado.features.module.modules.world.Nuker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u00020\u000b\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/FastBreak;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "breakDamage", "", "getBreakDamage", "()F", "breakDamage$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFastBreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastBreak.kt\nnet/ccbluex/avocado/features/module/modules/world/FastBreak\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,30:1\n22#2,7:31\n*S KotlinDebug\n*F\n+ 1 FastBreak.kt\nnet/ccbluex/avocado/features/module/modules/world/FastBreak\n*L\n17#1:31,7\n*E\n"})
public final class FastBreak
extends Module {
    @NotNull
    public static final FastBreak INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue breakDamage$delegate;
    @NotNull
    private static final Unit onUpdate;

    private FastBreak() {
        super("FastBreak", Category.WORLD, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final float getBreakDamage() {
        return ((Number)breakDamage$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FastBreak.INSTANCE.getMc().playerController.blockHitDelay = 0;
        if (FastBreak.INSTANCE.getMc().playerController.curBlockDamageMP > INSTANCE.getBreakDamage()) {
            FastBreak.INSTANCE.getMc().playerController.curBlockDamageMP = 1.0f;
        }
        if (Fucker.INSTANCE.getCurrentDamage() > INSTANCE.getBreakDamage()) {
            Fucker.INSTANCE.setCurrentDamage(1.0f);
        }
        if (Nuker.INSTANCE.getCurrentDamage() > INSTANCE.getBreakDamage()) {
            Nuker.INSTANCE.setCurrentDamage(1.0f);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FastBreak.class, "breakDamage", "getBreakDamage()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FastBreak();
        breakDamage$delegate = Configurable.float$default(INSTANCE, "BreakDamage", 0.8f, RangesKt.rangeTo(0.1f, 1.0f), null, null, 24, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = FastBreak::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

