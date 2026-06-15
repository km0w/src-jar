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
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.client.settings.GameSettings;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\u0005H\u0016R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/KeepTabList;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nKeepTabList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepTabList.kt\nnet/ccbluex/avocado/features/module/modules/render/KeepTabList\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,25:1\n22#2,7:26\n*S KotlinDebug\n*F\n+ 1 KeepTabList.kt\nnet/ccbluex/avocado/features/module/modules/render/KeepTabList\n*L\n16#1:26,7\n*E\n"})
public final class KeepTabList
extends Module {
    @NotNull
    public static final KeepTabList INSTANCE;
    @NotNull
    private static final Unit onUpdate;

    private KeepTabList() {
        super("KeepTabList", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @Override
    public void onDisable() {
        this.getMc().gameSettings.keyBindPlayerList.pressed = GameSettings.isKeyDown(this.getMc().gameSettings.keyBindPlayerList);
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (KeepTabList.INSTANCE.getMc().thePlayer == null || KeepTabList.INSTANCE.getMc().theWorld == null) {
            return Unit.INSTANCE;
        }
        KeepTabList.INSTANCE.getMc().gameSettings.keyBindPlayerList.pressed = true;
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new KeepTabList();
        Listenable listenable = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = KeepTabList::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

