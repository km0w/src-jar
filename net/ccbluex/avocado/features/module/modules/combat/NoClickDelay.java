/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/NoClickDelay;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onTick", "", "getOnTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNoClickDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoClickDelay.kt\nnet/ccbluex/avocado/features/module/modules/combat/NoClickDelay\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,20:1\n22#2,7:21\n*S KotlinDebug\n*F\n+ 1 NoClickDelay.kt\nnet/ccbluex/avocado/features/module/modules/combat/NoClickDelay\n*L\n15#1:21,7\n*E\n"})
public final class NoClickDelay
extends Module {
    @NotNull
    public static final NoClickDelay INSTANCE;
    @NotNull
    private static final Unit onTick;

    private NoClickDelay() {
        super("NoClickDelay", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    private static final Unit onTick$lambda$0(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (NoClickDelay.INSTANCE.getMc().thePlayer == null || NoClickDelay.INSTANCE.getMc().theWorld == null) {
            return Unit.INSTANCE;
        }
        NoClickDelay.INSTANCE.getMc().leftClickCounter = 0;
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new NoClickDelay();
        Listenable listenable = INSTANCE;
        Function1<GameTickEvent, Unit> action$iv = NoClickDelay::onTick$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
    }
}

