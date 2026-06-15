/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event.async;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.async.TickScheduler;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\u001aL\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b\u00a2\u0006\u0002\b\f\u00a2\u0006\u0002\u0010\r\u001aV\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00102'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b\u00a2\u0006\u0002\b\f\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0012"}, d2={"launchSequence", "", "Lnet/ccbluex/avocado/event/Listenable;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "always", "", "body", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lnet/ccbluex/avocado/event/Listenable;Lkotlinx/coroutines/CoroutineDispatcher;ZLkotlin/jvm/functions/Function2;)V", "loopSequence", "priority", "", "(Lnet/ccbluex/avocado/event/Listenable;Lkotlinx/coroutines/CoroutineDispatcher;ZBLkotlin/jvm/functions/Function2;)V", "Avocado"})
@SourceDebugExtension(value={"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\nnet/ccbluex/avocado/event/async/ExtensionsKt\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,53:1\n27#2,2:54\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\nnet/ccbluex/avocado/event/async/ExtensionsKt\n*L\n45#1:54,2\n*E\n"})
public final class ExtensionsKt {
    public static final void launchSequence(@NotNull Listenable $this$launchSequence, @NotNull CoroutineDispatcher dispatcher, boolean always, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> body) {
        Intrinsics.checkNotNullParameter($this$launchSequence, "<this>");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(body, "body");
        Job job = BuildersKt.launch$default(EventManager.INSTANCE, dispatcher, null, body, 2, null);
        TickScheduler.INSTANCE.schedule(() -> ExtensionsKt.launchSequence$lambda$0(always, $this$launchSequence, job));
    }

    public static /* synthetic */ void launchSequence$default(Listenable listenable, CoroutineDispatcher coroutineDispatcher, boolean bl, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineDispatcher = Dispatchers.getUnconfined();
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        ExtensionsKt.launchSequence(listenable, coroutineDispatcher, bl, function2);
    }

    /*
     * WARNING - void declaration
     */
    public static final void loopSequence(@NotNull Listenable $this$loopSequence, @NotNull CoroutineDispatcher dispatcher, boolean always, byte priority, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> body) {
        void always$iv;
        void $this$handler$iv;
        Intrinsics.checkNotNullParameter($this$loopSequence, "<this>");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(body, "body");
        Ref.ObjectRef job = new Ref.ObjectRef();
        job.element = BuildersKt.launch$default(EventManager.INSTANCE, dispatcher, null, body, 2, null);
        Listenable listenable = $this$loopSequence;
        boolean bl = true;
        Function1<GameTickEvent, Unit> action$iv = arg_0 -> ExtensionsKt.loopSequence$lambda$1(always, $this$loopSequence, job, dispatcher, body, arg_0);
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>((Listenable)$this$handler$iv, (boolean)always$iv, priority, action$iv));
    }

    public static /* synthetic */ void loopSequence$default(Listenable listenable, CoroutineDispatcher coroutineDispatcher, boolean bl, byte by, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineDispatcher = Dispatchers.getUnconfined();
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            by = 0;
        }
        ExtensionsKt.loopSequence(listenable, coroutineDispatcher, bl, by, function2);
    }

    private static final boolean launchSequence$lambda$0(boolean $always, Listenable $this_launchSequence, Job $job) {
        boolean bl;
        if (!$always && !$this_launchSequence.handleEvents()) {
            Job.DefaultImpls.cancel$default($job, null, 1, null);
            bl = true;
        } else {
            bl = $job.isCompleted();
        }
        return bl;
    }

    private static final Unit loopSequence$lambda$1(boolean $always, Listenable $this_loopSequence, Ref.ObjectRef $job, CoroutineDispatcher $dispatcher, Function2 $body, GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!$always && !$this_loopSequence.handleEvents()) {
            Job.DefaultImpls.cancel$default((Job)$job.element, null, 1, null);
        } else if (!((Job)$job.element).isActive()) {
            $job.element = BuildersKt.launch$default(EventManager.INSTANCE, $dispatcher, null, $body, 2, null);
        }
        return Unit.INSTANCE;
    }
}

