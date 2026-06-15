/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.ThreadLocalEventLoop;
import kotlinx.coroutines.UndispatchedCoroutine;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0003\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082\b\u001aR\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u0002H\u000f0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00122%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0015\u00a2\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014H\u0007\u00a2\u0006\u0002\u0010\u0019\u001a\u0012\u0010\u001a\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\r0\u0005H\u0000\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"REUSABLE_CLAIMED", "Lkotlinx/coroutines/internal/Symbol;", "UNDEFINED", "executeUnconfined", "", "Lkotlinx/coroutines/internal/DispatchedContinuation;", "contState", "", "mode", "", "doYield", "block", "Lkotlin/Function0;", "", "resumeCancellableWith", "T", "Lkotlin/coroutines/Continuation;", "result", "Lkotlin/Result;", "onCancellation", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "yieldUndispatched", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 2 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,313:1\n293#1,5:321\n298#1,12:327\n310#1:383\n297#1:385\n298#1,12:387\n310#1:416\n213#2,7:314\n220#2:342\n239#2,8:343\n221#2:351\n251#2:352\n252#2,2:363\n254#2:367\n223#2:368\n225#2:384\n1#3:326\n1#3:386\n1#3:417\n196#4,3:339\n199#4,14:369\n196#4,17:399\n196#4,17:418\n103#5,10:353\n114#5,2:365\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n*L\n278#1:321,5\n278#1:327,12\n278#1:383\n283#1:385\n283#1:387,12\n283#1:416\n278#1:314,7\n278#1:342\n278#1:343,8\n278#1:351\n278#1:352\n278#1:363,2\n278#1:367\n278#1:368\n278#1:384\n278#1:326\n283#1:386\n278#1:339,3\n278#1:369,14\n283#1:399,17\n309#1:418,17\n278#1:353,10\n278#1:365,2\n*E\n"})
public final class DispatchedContinuationKt {
    @NotNull
    private static final Symbol UNDEFINED = new Symbol("UNDEFINED");
    @JvmField
    @NotNull
    public static final Symbol REUSABLE_CLAIMED = new Symbol("REUSABLE_CLAIMED");

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @InternalCoroutinesApi
    public static final <T> void resumeCancellableWith(@NotNull Continuation<? super T> $this$resumeCancellableWith, @NotNull Object result2, @Nullable Function1<? super Throwable, Unit> onCancellation) {
        if ($this$resumeCancellableWith instanceof DispatchedContinuation) {
            DispatchedContinuation this_$iv = (DispatchedContinuation)$this$resumeCancellableWith;
            boolean $i$f$resumeCancellableWith$kotlinx_coroutines_core = false;
            Object state$iv = CompletionStateKt.toState(result2, onCancellation);
            if (this_$iv.dispatcher.isDispatchNeeded(this_$iv.getContext())) {
                this_$iv._state = state$iv;
                this_$iv.resumeMode = 1;
                this_$iv.dispatcher.dispatch(this_$iv.getContext(), this_$iv);
            } else {
                void $this$executeUnconfined_u24default$iv$iv;
                DispatchedContinuation dispatchedContinuation = this_$iv;
                int mode$iv$iv = 1;
                boolean doYield$iv$iv = false;
                boolean $i$f$executeUnconfined = false;
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    boolean bl = false;
                    if (!true) {
                        throw new AssertionError();
                    }
                }
                EventLoop eventLoop$iv$iv = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
                if (eventLoop$iv$iv.isUnconfinedLoopActive()) {
                    $this$executeUnconfined_u24default$iv$iv._state = state$iv;
                    $this$executeUnconfined_u24default$iv$iv.resumeMode = mode$iv$iv;
                    eventLoop$iv$iv.dispatchUnconfined((DispatchedTask)$this$executeUnconfined_u24default$iv$iv);
                } else {
                    DispatchedTask $this$runUnconfinedEventLoop$iv$iv$iv = (DispatchedTask)$this$executeUnconfined_u24default$iv$iv;
                    boolean $i$f$runUnconfinedEventLoop = false;
                    eventLoop$iv$iv.incrementUseCount(true);
                    try {
                        boolean bl;
                        boolean bl2 = false;
                        DispatchedContinuation this_$iv$iv = this_$iv;
                        boolean $i$f$resumeCancelled$kotlinx_coroutines_core = false;
                        Object job$iv$iv = (Job)this_$iv$iv.getContext().get(Job.Key);
                        if (job$iv$iv != null && !job$iv$iv.isActive()) {
                            CancellationException cause$iv$iv = job$iv$iv.getCancellationException();
                            this_$iv$iv.cancelCompletedResult$kotlinx_coroutines_core(state$iv, cause$iv$iv);
                            ((Continuation)this_$iv$iv).resumeWith(Result.constructor-impl(ResultKt.createFailure(cause$iv$iv)));
                            bl = true;
                        } else {
                            bl = false;
                        }
                        if (!bl) {
                            void continuation$iv$iv$iv;
                            this_$iv$iv = this_$iv;
                            boolean $i$f$resumeUndispatchedWith$kotlinx_coroutines_core = false;
                            job$iv$iv = this_$iv$iv.continuation;
                            Object countOrElement$iv$iv$iv = this_$iv$iv.countOrElement;
                            boolean $i$f$withContinuationContext = false;
                            CoroutineContext context$iv$iv$iv = continuation$iv$iv$iv.getContext();
                            Object oldValue$iv$iv$iv = ThreadContextKt.updateThreadContext(context$iv$iv$iv, countOrElement$iv$iv$iv);
                            UndispatchedCoroutine<?> undispatchedCompletion$iv$iv$iv = oldValue$iv$iv$iv != ThreadContextKt.NO_THREAD_ELEMENTS ? CoroutineContextKt.updateUndispatchedCompletion(continuation$iv$iv$iv, context$iv$iv$iv, oldValue$iv$iv$iv) : null;
                            try {
                                boolean bl3 = false;
                                this_$iv$iv.continuation.resumeWith(result2);
                                Unit unit = Unit.INSTANCE;
                            }
                            finally {
                                if (undispatchedCompletion$iv$iv$iv == null || undispatchedCompletion$iv$iv$iv.clearThreadContext()) {
                                    ThreadContextKt.restoreThreadContext(context$iv$iv$iv, oldValue$iv$iv$iv);
                                }
                            }
                        }
                        while (eventLoop$iv$iv.processUnconfinedEvent()) {
                        }
                    }
                    catch (Throwable e$iv$iv$iv) {
                        $this$runUnconfinedEventLoop$iv$iv$iv.handleFatalException$kotlinx_coroutines_core(e$iv$iv$iv, null);
                    }
                    finally {
                        eventLoop$iv$iv.decrementUseCount(true);
                    }
                }
            }
        } else {
            $this$resumeCancellableWith.resumeWith(result2);
        }
    }

    public static /* synthetic */ void resumeCancellableWith$default(Continuation continuation, Object object, Function1 function1, int n, Object object2) {
        if ((n & 2) != 0) {
            function1 = null;
        }
        DispatchedContinuationKt.resumeCancellableWith(continuation, object, function1);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public static final boolean yieldUndispatched(@NotNull DispatchedContinuation<? super Unit> $this$yieldUndispatched) {
        void $this$executeUnconfined$iv;
        boolean bl;
        EventLoop eventLoop$iv;
        DispatchedContinuation<? super Unit> dispatchedContinuation = $this$yieldUndispatched;
        Unit unit = Unit.INSTANCE;
        boolean bl2 = true;
        boolean doYield$iv = true;
        boolean $i$f$executeUnconfined = false;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl3 = false;
            if (!true) {
                throw new AssertionError();
            }
        }
        if ((eventLoop$iv = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core()).isUnconfinedQueueEmpty()) {
            bl = false;
        } else if (eventLoop$iv.isUnconfinedLoopActive()) {
            void mode$iv;
            void contState$iv;
            $this$executeUnconfined$iv._state = contState$iv;
            $this$executeUnconfined$iv.resumeMode = mode$iv;
            eventLoop$iv.dispatchUnconfined((DispatchedTask)$this$executeUnconfined$iv);
            bl = true;
        } else {
            DispatchedTask $this$runUnconfinedEventLoop$iv$iv = (DispatchedTask)$this$executeUnconfined$iv;
            boolean $i$f$runUnconfinedEventLoop = false;
            eventLoop$iv.incrementUseCount(true);
            try {
                boolean bl4 = false;
                $this$yieldUndispatched.run();
                while (eventLoop$iv.processUnconfinedEvent()) {
                }
            }
            catch (Throwable e$iv$iv) {
                $this$runUnconfinedEventLoop$iv$iv.handleFatalException$kotlinx_coroutines_core(e$iv$iv, null);
            }
            finally {
                eventLoop$iv.decrementUseCount(true);
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final boolean executeUnconfined(DispatchedContinuation<?> $this$executeUnconfined, Object contState, int mode, boolean doYield, Function0<Unit> block) {
        boolean bl;
        boolean $i$f$executeUnconfined = false;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl2 = false;
            if (!(mode != -1)) {
                throw new AssertionError();
            }
        }
        EventLoop eventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if (doYield && eventLoop.isUnconfinedQueueEmpty()) {
            return false;
        }
        if (eventLoop.isUnconfinedLoopActive()) {
            $this$executeUnconfined._state = contState;
            $this$executeUnconfined.resumeMode = mode;
            eventLoop.dispatchUnconfined((DispatchedTask)$this$executeUnconfined);
            bl = true;
        } else {
            DispatchedTask $this$runUnconfinedEventLoop$iv = $this$executeUnconfined;
            boolean $i$f$runUnconfinedEventLoop = false;
            eventLoop.incrementUseCount(true);
            try {
                block.invoke();
                while (eventLoop.processUnconfinedEvent()) {
                }
            }
            catch (Throwable e$iv) {
                $this$runUnconfinedEventLoop$iv.handleFatalException$kotlinx_coroutines_core(e$iv, null);
            }
            finally {
                InlineMarker.finallyStart(1);
                eventLoop.decrementUseCount(true);
                InlineMarker.finallyEnd(1);
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static /* synthetic */ boolean executeUnconfined$default(DispatchedContinuation $this$executeUnconfined_u24default, Object contState, int mode, boolean doYield, Function0 block, int n, Object object) {
        boolean bl;
        if ((n & 4) != 0) {
            doYield = false;
        }
        boolean $i$f$executeUnconfined = false;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl2 = false;
            if (!(mode != -1)) {
                throw new AssertionError();
            }
        }
        EventLoop eventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if (doYield && eventLoop.isUnconfinedQueueEmpty()) {
            return false;
        }
        if (eventLoop.isUnconfinedLoopActive()) {
            $this$executeUnconfined_u24default._state = contState;
            $this$executeUnconfined_u24default.resumeMode = mode;
            eventLoop.dispatchUnconfined($this$executeUnconfined_u24default);
            bl = true;
        } else {
            DispatchedTask $this$runUnconfinedEventLoop$iv = $this$executeUnconfined_u24default;
            boolean $i$f$runUnconfinedEventLoop = false;
            eventLoop.incrementUseCount(true);
            try {
                block.invoke();
                while (eventLoop.processUnconfinedEvent()) {
                }
            }
            catch (Throwable e$iv) {
                $this$runUnconfinedEventLoop$iv.handleFatalException$kotlinx_coroutines_core(e$iv, null);
            }
            finally {
                InlineMarker.finallyStart(1);
                eventLoop.decrementUseCount(true);
                InlineMarker.finallyEnd(1);
            }
            bl = false;
        }
        return bl;
    }

    public static final /* synthetic */ Symbol access$getUNDEFINED$p() {
        return UNDEFINED;
    }
}

