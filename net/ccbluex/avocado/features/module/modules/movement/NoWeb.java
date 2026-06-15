/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.NoWebMode;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.aac.AAC;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.aac.LAAC;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.intave.IntaveNew;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.intave.IntaveOld;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.other.None;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.other.OldGrim;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.other.Rewi;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\nR\u001b\u0010\u000b\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/NoWeb;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "noWebModes", "", "Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/NoWebMode;", "[Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/NoWebMode;", "modes", "", "[Ljava/lang/String;", "mode", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "tag", "getTag", "modeModule", "getModeModule", "()Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/NoWebMode;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNoWeb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoWeb.kt\nnet/ccbluex/avocado/features/module/modules/movement/NoWeb\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,54:1\n1#2:55\n11165#3:56\n11500#3,3:57\n37#4,2:60\n22#5,7:62\n*S KotlinDebug\n*F\n+ 1 NoWeb.kt\nnet/ccbluex/avocado/features/module/modules/movement/NoWeb\n*L\n38#1:56\n38#1:57,3\n38#1:60,2\n44#1:62,7\n*E\n"})
public final class NoWeb
extends Module {
    @NotNull
    public static final NoWeb INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final NoWebMode[] noWebModes;
    @NotNull
    private static final String[] modes;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final Unit onUpdate;

    private NoWeb() {
        super("NoWeb", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private final NoWebMode getModeModule() {
        NoWebMode noWebMode;
        block1: {
            NoWebMode[] noWebModeArray = noWebModes;
            int n = noWebModeArray.length;
            for (int j = 0; j < n; ++j) {
                NoWebMode noWebMode2;
                NoWebMode it = noWebMode2 = noWebModeArray[j];
                boolean bl = false;
                if (!Intrinsics.areEqual(it.getModeName(), INSTANCE.getMode())) continue;
                noWebMode = noWebMode2;
                break block1;
            }
            noWebMode = null;
        }
        Intrinsics.checkNotNull(noWebMode);
        return noWebMode;
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onUpdate();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        void $this$mapTo$iv$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NoWeb.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new NoWeb();
        objectArray = new NoWebMode[]{None.INSTANCE, AAC.INSTANCE, LAAC.INSTANCE, IntaveOld.INSTANCE, IntaveNew.INSTANCE, Rewi.INSTANCE, OldGrim.INSTANCE};
        noWebModes = objectArray;
        NoWebMode[] $this$map$iv = noWebModes;
        boolean $i$f$map = false;
        NoWebMode[] noWebModeArray = $this$map$iv;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length);
        boolean $i$f$mapTo = false;
        int n = ((void)$this$mapTo$iv$iv).length;
        for (int j = 0; j < n; ++j) {
            void it;
            void item$iv$iv;
            void var8_9 = item$iv$iv = $this$mapTo$iv$iv[j];
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getModeName());
        }
        Object $this$toTypedArray$iv = (List)destination$iv$iv;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        modes = thisCollection$iv.toArray(new String[0]);
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", modes, "None", null, 8, null);
        $this$toTypedArray$iv = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = NoWeb::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

