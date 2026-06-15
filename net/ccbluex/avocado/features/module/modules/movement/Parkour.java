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
import net.ccbluex.avocado.event.MovementInputEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/Parkour;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onMovementInput", "", "getOnMovementInput", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nParkour.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Parkour.kt\nnet/ccbluex/avocado/features/module/modules/movement/Parkour\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,30:1\n22#2,7:31\n*S KotlinDebug\n*F\n+ 1 Parkour.kt\nnet/ccbluex/avocado/features/module/modules/movement/Parkour\n*L\n17#1:31,7\n*E\n"})
public final class Parkour
extends Module {
    @NotNull
    public static final Parkour INSTANCE;
    @NotNull
    private static final Unit onMovementInput;

    private Parkour() {
        super("Parkour", Category.MOVEMENT, 0, false, null, null, true, false, false, false, 828, null);
    }

    @NotNull
    public final Unit getOnMovementInput() {
        return onMovementInput;
    }

    private static final Unit onMovementInput$lambda$0(MovementInputEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Parkour.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(event2.getOriginalInput());
        simPlayer.tick();
        if (PlayerExtensionKt.isMoving(thePlayer) && thePlayer.onGround && !thePlayer.isSneaking() && !Parkour.INSTANCE.getMc().gameSettings.keyBindSneak.isKeyDown() && !simPlayer.getOnGround()) {
            event2.getOriginalInput().jump = true;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new Parkour();
        Listenable listenable = INSTANCE;
        Function1<MovementInputEvent, Unit> action$iv = Parkour::onMovementInput$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MovementInputEvent.class, new EventHook<MovementInputEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMovementInput = Unit.INSTANCE;
    }
}

