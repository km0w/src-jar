/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\r\u001a\u00020\u000e\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/TrueSight;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "barriers", "", "getBarriers", "()Z", "barriers$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "entities", "getEntities", "entities$delegate", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTrueSight.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrueSight.kt\nnet/ccbluex/avocado/features/module/modules/render/TrueSight\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,22:1\n22#2,7:23\n*S KotlinDebug\n*F\n+ 1 TrueSight.kt\nnet/ccbluex/avocado/features/module/modules/render/TrueSight\n*L\n17#1:23,7\n*E\n"})
public final class TrueSight
extends Module {
    @NotNull
    public static final TrueSight INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue barriers$delegate;
    @NotNull
    private static final BoolValue entities$delegate;
    @NotNull
    private static final Unit onUpdate;

    private TrueSight() {
        super("TrueSight", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final boolean getBarriers() {
        return (Boolean)barriers$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getEntities() {
        return (Boolean)entities$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (INSTANCE.getBarriers() && TrueSight.INSTANCE.getMc().gameSettings.particleSetting == 2) {
            TrueSight.INSTANCE.getMc().gameSettings.particleSetting = 1;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TrueSight.class, "barriers", "getBarriers()Z", 0)), Reflection.property1(new PropertyReference1Impl(TrueSight.class, "entities", "getEntities()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new TrueSight();
        barriers$delegate = Configurable.boolean$default(INSTANCE, "Barriers", true, null, 4, null);
        entities$delegate = Configurable.boolean$default(INSTANCE, "Entities", true, null, 4, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = TrueSight::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

