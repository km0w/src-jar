/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event.async;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.BooleanSupplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/event/async/TickScheduler;", "Lnet/ccbluex/avocado/event/Listenable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "currentTickTasks", "Ljava/util/ArrayList;", "Ljava/util/function/BooleanSupplier;", "Lkotlin/collections/ArrayList;", "nextTickTasks", "schedule", "", "breakLoop", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTickScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickScheduler.kt\nnet/ccbluex/avocado/event/async/TickScheduler\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,52:1\n22#2,7:53\n*S KotlinDebug\n*F\n+ 1 TickScheduler.kt\nnet/ccbluex/avocado/event/async/TickScheduler\n*L\n35#1:53,7\n*E\n"})
public final class TickScheduler
implements Listenable,
MinecraftInstance {
    @NotNull
    public static final TickScheduler INSTANCE;
    @NotNull
    private static final ArrayList<BooleanSupplier> currentTickTasks;
    @NotNull
    private static final ArrayList<BooleanSupplier> nextTickTasks;

    private TickScheduler() {
    }

    public final void schedule(@NotNull BooleanSupplier breakLoop) {
        Intrinsics.checkNotNullParameter(breakLoop, "breakLoop");
        this.getMc().addScheduledTask(() -> TickScheduler.schedule$lambda$3(breakLoop));
    }

    @Override
    public boolean handleEvents() {
        return Listenable.DefaultImpls.handleEvents(this);
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @Nullable
    public Listenable getParent() {
        return Listenable.DefaultImpls.getParent(this);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final boolean lambda$2$lambda$0(BooleanSupplier it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAsBoolean();
    }

    private static final boolean lambda$2$lambda$1(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit _init_$lambda$2(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        currentTickTasks.removeIf(arg_0 -> TickScheduler.lambda$2$lambda$1(TickScheduler::lambda$2$lambda$0, arg_0));
        CollectionsKt.addAll((Collection)currentTickTasks, (Iterable)nextTickTasks);
        nextTickTasks.clear();
        return Unit.INSTANCE;
    }

    private static final void schedule$lambda$3(BooleanSupplier $breakLoop) {
        ((Collection)nextTickTasks).add($breakLoop);
    }

    /*
     * WARNING - void declaration
     */
    static {
        void priority$iv;
        void $this$handler_u24default$iv;
        INSTANCE = new TickScheduler();
        currentTickTasks = new ArrayList();
        nextTickTasks = new ArrayList();
        Listenable listenable = INSTANCE;
        int n = 127;
        Function1<GameTickEvent, Unit> action$iv = TickScheduler::_init_$lambda$2;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>((Listenable)$this$handler_u24default$iv, always$iv, (byte)priority$iv, action$iv));
    }
}

