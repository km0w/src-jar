/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.timing;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BooleanSupplier;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.event.async.TickScheduler;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002JT\u0010\u001b\u001a\u00020\u000b*\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\r2\u0016\b\u0006\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0004\u0012\u00020\u00180!H\u0086\b\u00f8\u0001\u0000J&\u0010#\u001a\u00020\u000b*\u00020\u000f2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010$\u001a\u00020\u0018*\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010%J\u0012\u0010&\u001a\u00020\u000b*\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\n\u0010'\u001a\u00020\u000b*\u00020\u000fJ\n\u0010(\u001a\u00020\r*\u00020\u000fJ\n\u0010)\u001a\u00020\u000b*\u00020\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\bj\b\u0012\u0004\u0012\u00020\u0006`\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u001a\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006+"}, d2={"Lnet/ccbluex/avocado/utils/timing/TickedActions;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "actions", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lnet/ccbluex/avocado/utils/timing/TickedActions$Action;", "calledThisTick", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "schedule", "", "id", "", "module", "Lnet/ccbluex/avocado/features/module/Module;", "allowDuplicates", "action", "Ljava/lang/Runnable;", "isScheduled", "clear", "size", "isEmpty", "onTick", "", "Lkotlin/Unit;", "onWorld", "clickNextTick", "slot", "button", "mode", "windowId", "callback", "Lkotlin/Function1;", "Lnet/minecraft/item/ItemStack;", "nextTick", "awaitTicked", "(Lnet/ccbluex/avocado/features/module/Module;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isTicked", "clearTicked", "countTicked", "hasNoTicked", "Action", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTickedActions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickedActions.kt\nnet/ccbluex/avocado/utils/timing/TickedActions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 General.kt\nnet/ccbluex/avocado/event/async/GeneralKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,85:1\n1755#2,3:86\n1782#2,4:89\n1863#2,2:108\n22#3:93\n23#3,2:103\n38#3:105\n318#4,9:94\n327#4,2:106\n22#5,7:110\n22#5,7:117\n*S KotlinDebug\n*F\n+ 1 TickedActions.kt\nnet/ccbluex/avocado/utils/timing/TickedActions\n*L\n32#1:86,3\n36#1:89,4\n44#1:108,2\n74#1:93\n74#1:103,2\n74#1:105\n74#1:94,9\n74#1:106,2\n40#1:110,7\n54#1:117,7\n*E\n"})
public final class TickedActions
implements Listenable {
    @NotNull
    public static final TickedActions INSTANCE;
    @NotNull
    private static final ConcurrentLinkedQueue<Action> actions;
    @NotNull
    private static final LinkedHashSet<Action> calledThisTick;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onWorld;

    private TickedActions() {
    }

    private final boolean schedule(int id, Module module, boolean allowDuplicates, Runnable action) {
        boolean bl;
        if (allowDuplicates || !this.isScheduled(id, module)) {
            ((Collection)actions).add(new Action(module, id, action));
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    static /* synthetic */ boolean schedule$default(TickedActions tickedActions, int n, Module module, boolean bl, Runnable runnable2, int n2, Object object) {
        if ((n2 & 4) != 0) {
            bl = false;
        }
        return tickedActions.schedule(n, module, bl, runnable2);
    }

    private final boolean isScheduled(int id, Module module) {
        boolean bl;
        block3: {
            Iterable $this$any$iv = actions;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Action it = (Action)element$iv;
                    boolean bl2 = false;
                    if (!(Intrinsics.areEqual(it.getOwner(), module) && it.getId() == id && !calledThisTick.contains(it))) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    private final boolean clear(Module module) {
        return actions.removeIf(arg_0 -> TickedActions.clear$lambda$2(arg_0 -> TickedActions.clear$lambda$1(module, arg_0), arg_0));
    }

    private final int size(Module module) {
        int n;
        Iterable $this$count$iv = actions;
        boolean $i$f$count = false;
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            n = 0;
        } else {
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Action it = (Action)element$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual(it.getOwner(), module) || ++count$iv >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n = count$iv;
        }
        return n;
    }

    private final boolean isEmpty(Module module) {
        return this.size(module) == 0;
    }

    public final boolean clickNextTick(@NotNull Module $this$clickNextTick, int slot, int button, int mode, boolean allowDuplicates, int windowId, @NotNull Function1<? super ItemStack, Unit> callback) {
        Intrinsics.checkNotNullParameter($this$clickNextTick, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean $i$f$clickNextTick = false;
        return this.nextTick($this$clickNextTick, slot, allowDuplicates, new Runnable($this$clickNextTick, windowId, slot, button, mode, callback){
            final /* synthetic */ Module $this_clickNextTick;
            final /* synthetic */ int $windowId;
            final /* synthetic */ int $slot;
            final /* synthetic */ int $button;
            final /* synthetic */ int $mode;
            final /* synthetic */ Function1<ItemStack, Unit> $callback;
            {
                this.$this_clickNextTick = $receiver;
                this.$windowId = $windowId;
                this.$slot = $slot;
                this.$button = $button;
                this.$mode = $mode;
                this.$callback = $callback;
            }

            public final void run() {
                PlayerControllerMP playerControllerMP = this.$this_clickNextTick.getMc().playerController;
                ItemStack newStack = playerControllerMP != null ? playerControllerMP.windowClick(this.$windowId, this.$slot, this.$button, this.$mode, this.$this_clickNextTick.getMc().thePlayer) : null;
                this.$callback.invoke(newStack);
            }
        });
    }

    public static /* synthetic */ boolean clickNextTick$default(TickedActions $this, Module $receiver, int slot, int button, int mode, boolean allowDuplicates, int windowId, Function1 callback, int n, Object object) {
        if ((n & 8) != 0) {
            allowDuplicates = false;
        }
        if ((n & 0x10) != 0) {
            windowId = $receiver.getMc().thePlayer.openContainer.windowId;
        }
        if ((n & 0x20) != 0) {
            callback = clickNextTick.1.INSTANCE;
        }
        Intrinsics.checkNotNullParameter($receiver, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean $i$f$clickNextTick = false;
        return $this.nextTick($receiver, slot, allowDuplicates, new /* invalid duplicate definition of identical inner class */);
    }

    public final boolean nextTick(@NotNull Module $this$nextTick, int id, boolean allowDuplicates, @NotNull Runnable action) {
        Intrinsics.checkNotNullParameter($this$nextTick, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        return this.schedule(id, $this$nextTick, allowDuplicates, action);
    }

    public static /* synthetic */ boolean nextTick$default(TickedActions tickedActions, Module module, int n, boolean bl, Runnable runnable2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = -1;
        }
        if ((n2 & 2) != 0) {
            bl = true;
        }
        return tickedActions.nextTick(module, n, bl, runnable2);
    }

    @Nullable
    public final Object awaitTicked(@NotNull Module $this$awaitTicked, @NotNull Continuation<? super Unit> $completion) {
        boolean $i$f$waitUntil = false;
        boolean $i$f$suspendCancellableCoroutine = false;
        Continuation<? super Unit> uCont$iv$iv = $completion;
        boolean bl = false;
        CancellableContinuationImpl<? super Unit> cancellable$iv$iv = new CancellableContinuationImpl<Unit>(IntrinsicsKt.intercepted(uCont$iv$iv), 1);
        cancellable$iv$iv.initCancellability();
        CancellableContinuation cont$iv = cancellable$iv$iv;
        boolean bl2 = false;
        Ref.IntRef waitingTick$iv = new Ref.IntRef();
        TickScheduler.INSTANCE.schedule(new BooleanSupplier(waitingTick$iv, cont$iv, $this$awaitTicked){
            final /* synthetic */ Ref.IntRef $waitingTick;
            final /* synthetic */ CancellableContinuation $cont;
            final /* synthetic */ Module $this_awaitTicked$inlined;
            {
                this.$waitingTick = $waitingTick;
                this.$cont = $cont;
                this.$this_awaitTicked$inlined = module;
            }

            public final boolean getAsBoolean() {
                int n = this.$waitingTick.element;
                this.$waitingTick.element = n + 1;
                try {
                    int n2;
                    boolean bl = false;
                    if (TickedActions.INSTANCE.hasNoTicked(this.$this_awaitTicked$inlined)) {
                        ((Continuation)this.$cont).resumeWith(Result.constructor-impl(this.$waitingTick.element));
                        n2 = 1;
                    } else {
                        n2 = 0;
                    }
                    n = n2;
                }
                catch (Throwable e2) {
                    ((Continuation)this.$cont).resumeWith(Result.constructor-impl(ResultKt.createFailure(e2)));
                    n = 1;
                }
                return n != 0;
            }
        });
        Object object = cancellable$iv$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public final boolean isTicked(@NotNull Module $this$isTicked, int id) {
        Intrinsics.checkNotNullParameter($this$isTicked, "<this>");
        return this.isScheduled(id, $this$isTicked);
    }

    public final boolean clearTicked(@NotNull Module $this$clearTicked) {
        Intrinsics.checkNotNullParameter($this$clearTicked, "<this>");
        return this.clear($this$clearTicked);
    }

    public final int countTicked(@NotNull Module $this$countTicked) {
        Intrinsics.checkNotNullParameter($this$countTicked, "<this>");
        return this.size($this$countTicked);
    }

    public final boolean hasNoTicked(@NotNull Module $this$hasNoTicked) {
        Intrinsics.checkNotNullParameter($this$hasNoTicked, "<this>");
        return this.isEmpty($this$hasNoTicked);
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

    private static final boolean clear$lambda$1(Module $module, Action it) {
        return Intrinsics.areEqual(it.getOwner(), $module);
    }

    private static final boolean clear$lambda$2(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onTick$lambda$5(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CollectionsKt.toCollection((Iterable)actions, (Collection)calledThisTick);
        Iterable $this$forEach$iv = calledThisTick;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Action it2 = (Action)element$iv;
            boolean bl = false;
            it2.getAction().run();
            if (!(!((Collection)actions).isEmpty())) continue;
            actions.remove();
        }
        calledThisTick.clear();
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$6(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        actions.clear();
        return Unit.INSTANCE;
    }

    static {
        byte priority$iv;
        Listenable $this$handler_u24default$iv;
        INSTANCE = new TickedActions();
        actions = new ConcurrentLinkedQueue();
        calledThisTick = new LinkedHashSet();
        Listenable listenable = INSTANCE;
        boolean bl = true;
        Function1<Event, Unit> action$iv = TickedActions::onTick$lambda$5;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TickedActions::onWorld$lambda$6;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/timing/TickedActions$Action;", "", "owner", "Lnet/ccbluex/avocado/features/module/Module;", "id", "", "action", "Ljava/lang/Runnable;", "<init>", "(Lnet/ccbluex/avocado/features/module/Module;ILjava/lang/Runnable;)V", "getOwner", "()Lnet/ccbluex/avocado/features/module/Module;", "getId", "()I", "getAction", "()Ljava/lang/Runnable;", "Avocado"})
    private static final class Action {
        @NotNull
        private final Module owner;
        private final int id;
        @NotNull
        private final Runnable action;

        public Action(@NotNull Module owner, int id, @NotNull Runnable action) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(action, "action");
            this.owner = owner;
            this.id = id;
            this.action = action;
        }

        @NotNull
        public final Module getOwner() {
            return this.owner;
        }

        public final int getId() {
            return this.id;
        }

        @NotNull
        public final Runnable getAction() {
            return this.action;
        }
    }
}

