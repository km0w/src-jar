/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.timing;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001eB\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0006\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0086\b\u00f8\u0001\u0000JR\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00122#\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0013\u00a2\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001a\u001a\u00020\t\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u001f"}, d2={"Lnet/ccbluex/avocado/utils/timing/WaitTickUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "scheduledActions", "Lkotlin/collections/ArrayDeque;", "Lnet/ccbluex/avocado/utils/timing/WaitTickUtils$ScheduledAction;", "schedule", "", "ticks", "", "requester", "", "action", "Lkotlin/Function0;", "conditionalSchedule", "isConditional", "", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "tick", "(Ljava/lang/Object;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function1;)V", "hasScheduled", "obj", "onTick", "getOnTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "ScheduledAction", "Avocado"})
@SourceDebugExtension(value={"SMAP\nWaitTickUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTickUtils.kt\nnet/ccbluex/avocado/utils/timing/WaitTickUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CollectionExtension.kt\nnet/ccbluex/avocado/utils/kotlin/CollectionExtensionKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,69:1\n1755#2,3:70\n3#3,15:73\n22#4,7:88\n*S KotlinDebug\n*F\n+ 1 WaitTickUtils.kt\nnet/ccbluex/avocado/utils/timing/WaitTickUtils\n*L\n40#1:70,3\n45#1:73,15\n42#1:88,7\n*E\n"})
public final class WaitTickUtils
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final WaitTickUtils INSTANCE;
    @NotNull
    private static final ArrayDeque<ScheduledAction> scheduledActions;
    @NotNull
    private static final Unit onTick;

    private WaitTickUtils() {
    }

    public final void schedule(int ticks, @Nullable Object requester, @NotNull Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        boolean $i$f$schedule = false;
        this.conditionalSchedule(requester, ticks, false, (Function1<? super Integer, Boolean>)new Function1<Integer, Boolean>(action){
            final /* synthetic */ Function0<Unit> $action;
            {
                this.$action = $action;
            }

            public final Boolean invoke(int it) {
                this.$action.invoke();
                return null;
            }
        });
    }

    public static /* synthetic */ void schedule$default(WaitTickUtils $this, int ticks, Object requester, Function0 action, int n, Object object) {
        if ((n & 2) != 0) {
            requester = null;
        }
        if ((n & 4) != 0) {
            action = schedule.1.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(action, "action");
        boolean $i$f$schedule = false;
        $this.conditionalSchedule(requester, ticks, false, (Function1<? super Integer, Boolean>)new /* invalid duplicate definition of identical inner class */);
    }

    public final void conditionalSchedule(@Nullable Object requester, @Nullable Integer ticks, boolean isConditional, @NotNull Function1<? super Integer, Boolean> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Integer n = ticks;
        if (n != null && n == 0) {
            action.invoke((Integer)0);
            return;
        }
        Integer n2 = ticks;
        int time = n2 != null ? n2 : 0;
        ((Collection)scheduledActions).add(new ScheduledAction(requester, time, isConditional, ClientUtils.INSTANCE.getRunTimeTicks() + time, action));
    }

    public static /* synthetic */ void conditionalSchedule$default(WaitTickUtils waitTickUtils, Object object, Integer n, boolean bl, Function1 function1, int n2, Object object2) {
        if ((n2 & 1) != 0) {
            object = null;
        }
        if ((n2 & 2) != 0) {
            n = null;
        }
        if ((n2 & 4) != 0) {
            bl = true;
        }
        waitTickUtils.conditionalSchedule(object, n, bl, function1);
    }

    public final boolean hasScheduled(@NotNull Object obj) {
        boolean bl;
        block3: {
            Intrinsics.checkNotNullParameter(obj, "obj");
            Iterable $this$any$iv = scheduledActions;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    ScheduledAction it = (ScheduledAction)element$iv;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual(it.getRequester(), obj)) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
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

    private static final Unit onTick$lambda$2(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int currentTick = ClientUtils.INSTANCE.getRunTimeTicks();
        Collection $this$removeEach_u24default$iv = scheduledActions;
        int max$iv = $this$removeEach_u24default$iv.size();
        boolean $i$f$removeEach = false;
        int i$iv = 0;
        Iterator iterator$iv = $this$removeEach_u24default$iv.iterator();
        while (iterator$iv.hasNext() && i$iv <= max$iv) {
            boolean bl;
            boolean shouldRemove;
            Object next$iv = iterator$iv.next();
            ScheduledAction action = (ScheduledAction)next$iv;
            boolean bl2 = false;
            int elapsed = action.getDuration() - (action.getTicks() - currentTick);
            boolean bl3 = shouldRemove = currentTick >= action.getTicks();
            if (!action.isConditional()) {
                if (shouldRemove) {
                    Boolean bl4 = action.getAction().invoke(elapsed);
                    bl = bl4 != null ? bl4 : true;
                } else {
                    bl = false;
                }
            } else {
                Boolean bl5 = action.getAction().invoke(elapsed);
                bl = bl5 != null ? bl5 : shouldRemove;
            }
            if (!bl) continue;
            iterator$iv.remove();
            ++i$iv;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void priority$iv;
        void $this$handler_u24default$iv;
        INSTANCE = new WaitTickUtils();
        scheduledActions = new ArrayDeque();
        Listenable listenable = INSTANCE;
        int n = -1;
        Function1<GameTickEvent, Unit> action$iv = WaitTickUtils::onTick$lambda$2;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>((Listenable)$this$handler_u24default$iv, always$iv, (byte)priority$iv, action$iv));
        onTick = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BN\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0004H\u00c6\u0003J&\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\tH\u00c6\u0003JZ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042%\b\u0002\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\tH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0004H\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R.\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/utils/timing/WaitTickUtils$ScheduledAction;", "", "requester", "duration", "", "isConditional", "", "ticks", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "tick", "<init>", "(Ljava/lang/Object;IZILkotlin/jvm/functions/Function1;)V", "getRequester", "()Ljava/lang/Object;", "getDuration", "()I", "()Z", "getTicks", "getAction", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "Avocado"})
    private static final class ScheduledAction {
        @Nullable
        private final Object requester;
        private final int duration;
        private final boolean isConditional;
        private final int ticks;
        @NotNull
        private final Function1<Integer, Boolean> action;

        public ScheduledAction(@Nullable Object requester, int duration, boolean isConditional, int ticks, @NotNull Function1<? super Integer, Boolean> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.requester = requester;
            this.duration = duration;
            this.isConditional = isConditional;
            this.ticks = ticks;
            this.action = action;
        }

        @Nullable
        public final Object getRequester() {
            return this.requester;
        }

        public final int getDuration() {
            return this.duration;
        }

        public final boolean isConditional() {
            return this.isConditional;
        }

        public final int getTicks() {
            return this.ticks;
        }

        @NotNull
        public final Function1<Integer, Boolean> getAction() {
            return this.action;
        }

        @Nullable
        public final Object component1() {
            return this.requester;
        }

        public final int component2() {
            return this.duration;
        }

        public final boolean component3() {
            return this.isConditional;
        }

        public final int component4() {
            return this.ticks;
        }

        @NotNull
        public final Function1<Integer, Boolean> component5() {
            return this.action;
        }

        @NotNull
        public final ScheduledAction copy(@Nullable Object requester, int duration, boolean isConditional, int ticks, @NotNull Function1<? super Integer, Boolean> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ScheduledAction(requester, duration, isConditional, ticks, action);
        }

        public static /* synthetic */ ScheduledAction copy$default(ScheduledAction scheduledAction, Object object, int n, boolean bl, int n2, Function1 function1, int n3, Object object2) {
            if ((n3 & 1) != 0) {
                object = scheduledAction.requester;
            }
            if ((n3 & 2) != 0) {
                n = scheduledAction.duration;
            }
            if ((n3 & 4) != 0) {
                bl = scheduledAction.isConditional;
            }
            if ((n3 & 8) != 0) {
                n2 = scheduledAction.ticks;
            }
            if ((n3 & 0x10) != 0) {
                function1 = scheduledAction.action;
            }
            return scheduledAction.copy(object, n, bl, n2, function1);
        }

        @NotNull
        public String toString() {
            return "ScheduledAction(requester=" + this.requester + ", duration=" + this.duration + ", isConditional=" + this.isConditional + ", ticks=" + this.ticks + ", action=" + this.action + ")";
        }

        public int hashCode() {
            int result2 = this.requester == null ? 0 : this.requester.hashCode();
            result2 = result2 * 31 + Integer.hashCode(this.duration);
            result2 = result2 * 31 + Boolean.hashCode(this.isConditional);
            result2 = result2 * 31 + Integer.hashCode(this.ticks);
            result2 = result2 * 31 + this.action.hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScheduledAction)) {
                return false;
            }
            ScheduledAction scheduledAction = (ScheduledAction)other;
            if (!Intrinsics.areEqual(this.requester, scheduledAction.requester)) {
                return false;
            }
            if (this.duration != scheduledAction.duration) {
                return false;
            }
            if (this.isConditional != scheduledAction.isConditional) {
                return false;
            }
            if (this.ticks != scheduledAction.ticks) {
                return false;
            }
            return Intrinsics.areEqual(this.action, scheduledAction.action);
        }
    }
}

