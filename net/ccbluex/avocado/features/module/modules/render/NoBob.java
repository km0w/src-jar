/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/NoBob;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onMotion", "", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNoBob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoBob.kt\nnet/ccbluex/avocado/features/module/modules/render/NoBob\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,19:1\n22#2,7:20\n*S KotlinDebug\n*F\n+ 1 NoBob.kt\nnet/ccbluex/avocado/features/module/modules/render/NoBob\n*L\n15#1:20,7\n*E\n"})
public final class NoBob
extends Module {
    @NotNull
    public static final NoBob INSTANCE;
    @NotNull
    private static final Unit onMotion;

    private NoBob() {
        super("NoBob", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    private static final Unit onMotion$lambda$0(MotionEvent it) {
        block0: {
            Intrinsics.checkNotNullParameter(it, "it");
            if (NoBob.INSTANCE.getMc().thePlayer == null) break block0;
            NoBob.INSTANCE.getMc().thePlayer.distanceWalkedModified = -1.0f;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new NoBob();
        Listenable listenable = INSTANCE;
        Function1<MotionEvent, Unit> action$iv = NoBob::onMotion$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
    }
}

