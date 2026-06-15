/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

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
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.item.ItemFishingRod;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/AutoFish;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "rodOutTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoFish.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoFish.kt\nnet/ccbluex/avocado/features/module/modules/player/AutoFish\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,33:1\n22#2,7:34\n*S KotlinDebug\n*F\n+ 1 AutoFish.kt\nnet/ccbluex/avocado/features/module/modules/player/AutoFish\n*L\n19#1:34,7\n*E\n"})
public final class AutoFish
extends Module {
    @NotNull
    public static final AutoFish INSTANCE;
    @NotNull
    private static final MSTimer rodOutTimer;
    @NotNull
    private static final Unit onUpdate;

    private AutoFish() {
        super("AutoFish", Category.PLAYER, 0, false, null, null, true, false, false, false, 828, null);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        EntityPlayerSP thePlayer;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = thePlayer = AutoFish.INSTANCE.getMc().thePlayer;
        if ((entityPlayerSP != null ? entityPlayerSP.getHeldItem() : null) == null || !(AutoFish.INSTANCE.getMc().thePlayer.getHeldItem().getItem() instanceof ItemFishingRod)) {
            return Unit.INSTANCE;
        }
        EntityFishHook fishEntity = thePlayer.fishEntity;
        if (rodOutTimer.hasTimePassed(500) && fishEntity == null || fishEntity != null && fishEntity.motionX == 0.0 && fishEntity.motionZ == 0.0 && !(fishEntity.motionY == 0.0)) {
            INSTANCE.getMc().rightClickMouse();
            rodOutTimer.reset();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new AutoFish();
        rodOutTimer = new MSTimer();
        Listenable listenable = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = AutoFish::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

