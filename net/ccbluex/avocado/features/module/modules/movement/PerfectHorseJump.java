/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/PerfectHorseJump;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPerfectHorseJump.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerfectHorseJump.kt\nnet/ccbluex/avocado/features/module/modules/movement/PerfectHorseJump\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,22:1\n22#2,7:23\n*S KotlinDebug\n*F\n+ 1 PerfectHorseJump.kt\nnet/ccbluex/avocado/features/module/modules/movement/PerfectHorseJump\n*L\n15#1:23,7\n*E\n"})
public final class PerfectHorseJump
extends Module {
    @NotNull
    public static final PerfectHorseJump INSTANCE;
    @NotNull
    private static final Unit onUpdate;

    private PerfectHorseJump() {
        super("PerfectHorseJump", Category.MOVEMENT, 0, false, null, null, true, false, false, false, 828, null);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = PerfectHorseJump.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        thePlayer.horseJumpPowerCounter = 9;
        thePlayer.horseJumpPower = 1.0f;
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new PerfectHorseJump();
        Listenable listenable = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = PerfectHorseJump::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

