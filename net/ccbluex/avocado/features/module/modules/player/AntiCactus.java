/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.block.BlockCactus;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/AntiCactus;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onBlockBB", "", "getOnBlockBB", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAntiCactus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AntiCactus.kt\nnet/ccbluex/avocado/features/module/modules/player/AntiCactus\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,25:1\n22#2,7:26\n*S KotlinDebug\n*F\n+ 1 AntiCactus.kt\nnet/ccbluex/avocado/features/module/modules/player/AntiCactus\n*L\n17#1:26,7\n*E\n"})
public final class AntiCactus
extends Module {
    @NotNull
    public static final AntiCactus INSTANCE;
    @NotNull
    private static final Unit onBlockBB;

    private AntiCactus() {
        super("AntiCactus", Category.PLAYER, 0, false, null, null, false, false, false, false, 892, null);
    }

    @NotNull
    public final Unit getOnBlockBB() {
        return onBlockBB;
    }

    private static final Unit onBlockBB$lambda$0(BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getBlock() instanceof BlockCactus) {
            event2.setBoundingBox(new AxisAlignedBB(event2.getX(), event2.getY(), event2.getZ(), (double)event2.getX() + 1.0, (double)event2.getY() + 1.0, (double)event2.getZ() + 1.0));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new AntiCactus();
        Listenable listenable = INSTANCE;
        Function1<BlockBBEvent, Unit> action$iv = AntiCactus::onBlockBB$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<BlockBBEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBlockBB = Unit.INSTANCE;
    }
}

