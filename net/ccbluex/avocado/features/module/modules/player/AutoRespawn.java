/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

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
import net.ccbluex.avocado.features.module.modules.exploit.Ghost;
import net.minecraft.client.gui.GuiGameOver;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u00020\u000b\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/AutoRespawn;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "instant", "", "getInstant", "()Z", "instant$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoRespawn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoRespawn.kt\nnet/ccbluex/avocado/features/module/modules/player/AutoRespawn\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,30:1\n22#2,7:31\n*S KotlinDebug\n*F\n+ 1 AutoRespawn.kt\nnet/ccbluex/avocado/features/module/modules/player/AutoRespawn\n*L\n19#1:31,7\n*E\n"})
public final class AutoRespawn
extends Module {
    @NotNull
    public static final AutoRespawn INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue instant$delegate;
    @NotNull
    private static final Unit onUpdate;

    private AutoRespawn() {
        super("AutoRespawn", Category.PLAYER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final boolean getInstant() {
        return (Boolean)instant$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        block5: {
            block4: {
                Intrinsics.checkNotNullParameter(it, "it");
                thePlayer = AutoRespawn.INSTANCE.getMc().thePlayer;
                if (thePlayer == null || Ghost.INSTANCE.handleEvents()) {
                    return Unit.INSTANCE;
                }
                if (!AutoRespawn.INSTANCE.getInstant()) break block4;
                v0 = AutoRespawn.INSTANCE.getMc().thePlayer.getHealth() == 0.0f || AutoRespawn.INSTANCE.getMc().thePlayer.isDead;
                break block5;
            }
            if (!(AutoRespawn.INSTANCE.getMc().currentScreen instanceof GuiGameOver)) ** GOTO lbl-1000
            v1 = AutoRespawn.INSTANCE.getMc().currentScreen;
            Intrinsics.checkNotNull(v1, "null cannot be cast to non-null type net.minecraft.client.gui.GuiGameOver");
            if (((GuiGameOver)v1).enableButtonsTimer >= 20) {
                v0 = true;
            } else lbl-1000:
            // 2 sources

            {
                v0 = false;
            }
        }
        if (v0) {
            thePlayer.respawnPlayer();
            AutoRespawn.INSTANCE.getMc().displayGuiScreen(null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoRespawn.class, "instant", "getInstant()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoRespawn();
        instant$delegate = Configurable.boolean$default(INSTANCE, "Instant", true, null, 4, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = AutoRespawn::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

