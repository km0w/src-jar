/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.intrinsics;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0082\b\u001aO\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\n2\u0006\u0010\u000b\u001a\u0002H\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00a2\u0006\u0002\u0010\f\u001a;\u0010\r\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00a2\u0006\u0002\u0010\u000e\u001aV\u0010\u000f\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\t*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\u000b\u001a\u0002H\t2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\n\u00a2\u0006\u0002\b\u0011H\u0000\u00a2\u0006\u0002\u0010\u0012\u001aV\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\t*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\u000b\u001a\u0002H\t2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\n\u00a2\u0006\u0002\b\u0011H\u0000\u00a2\u0006\u0002\u0010\u0012\u001a?\u0010\u0014\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00062\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019H\u0082\b\u00a8\u0006\u001a"}, d2={"startDirect", "", "T", "completion", "Lkotlin/coroutines/Continuation;", "block", "Lkotlin/Function1;", "", "startCoroutineUndispatched", "R", "Lkotlin/Function2;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "startCoroutineUnintercepted", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "startUndispatchedOrReturn", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/internal/ScopeCoroutine;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "startUndispatchedOrReturnIgnoreTimeout", "undispatchedResult", "shouldThrow", "", "", "startBlock", "Lkotlin/Function0;", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nUndispatched.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Undispatched.kt\nkotlinx/coroutines/intrinsics/UndispatchedKt\n+ 2 ProbesSupport.kt\nkotlinx/coroutines/internal/ProbesSupportKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,110:1\n38#1:111\n39#1,11:113\n38#1:124\n39#1,2:126\n41#1,9:133\n80#1,4:143\n97#1,6:147\n103#1,5:155\n80#1,4:160\n97#1,6:164\n103#1,5:172\n8#2:112\n8#2:125\n8#2:142\n91#3,5:128\n57#4,2:153\n57#4,2:170\n57#4,2:177\n57#4,2:179\n*S KotlinDebug\n*F\n+ 1 Undispatched.kt\nkotlinx/coroutines/intrinsics/UndispatchedKt\n*L\n14#1:111\n14#1:113,11\n25#1:124\n25#1:126,2\n25#1:133,9\n60#1:143,4\n60#1:147,6\n60#1:155,5\n71#1:160,4\n71#1:164,6\n71#1:172,5\n14#1:112\n25#1:125\n38#1:142\n26#1:128,5\n60#1:153,2\n71#1:170,2\n102#1:177,2\n103#1:179,2\n*E\n"})
public final class UndispatchedKt {
    public static final <T> void startCoroutineUnintercepted(@NotNull Function1<? super Continuation<? super T>, ? extends Object> $this$startCoroutineUnintercepted, @NotNull Continuation<? super T> completion) {
        block3: {
            Object object;
            boolean $i$f$startDirect = false;
            boolean $i$f$probeCoroutineCreated = false;
            Continuation<T> actualCompletion$iv = DebugProbesKt.probeCoroutineCreated(completion);
            try {
                Continuation<T> actualCompletion = actualCompletion$iv;
                boolean bl = false;
                Function1<? super Continuation<? super T>, ? extends Object> function1 = $this$startCoroutineUnintercepted;
                object = !(function1 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function1, actualCompletion) : ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1)).invoke(actualCompletion);
            }
            catch (Throwable e$iv) {
                actualCompletion$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
                break block3;
            }
            Object value$iv = object;
            if (value$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                actualCompletion$iv.resumeWith(Result.constructor-impl(value$iv));
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public static final <R, T> void startCoroutineUndispatched(@NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> $this$startCoroutineUndispatched, R receiver, @NotNull Continuation<? super T> completion) {
        block7: {
            Object object;
            boolean $i$f$startDirect = false;
            boolean $i$f$probeCoroutineCreated = false;
            Continuation<T> actualCompletion$iv = DebugProbesKt.probeCoroutineCreated(completion);
            try {
                Object object2;
                void context$iv;
                Continuation<T> actualCompletion = actualCompletion$iv;
                boolean bl = false;
                CoroutineContext coroutineContext = completion.getContext();
                Object countOrElement$iv = null;
                boolean $i$f$withCoroutineContext = false;
                Object oldValue$iv = ThreadContextKt.updateThreadContext((CoroutineContext)context$iv, countOrElement$iv);
                try {
                    boolean bl2 = false;
                    Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2 = $this$startCoroutineUndispatched;
                    object2 = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, receiver, actualCompletion) : ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(receiver, actualCompletion);
                }
                finally {
                    ThreadContextKt.restoreThreadContext((CoroutineContext)context$iv, oldValue$iv);
                }
                object = object2;
            }
            catch (Throwable e$iv) {
                actualCompletion$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
                break block7;
            }
            Object value$iv = object;
            if (value$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                actualCompletion$iv.resumeWith(Result.constructor-impl(value$iv));
            }
        }
    }

    private static final <T> void startDirect(Continuation<? super T> completion, Function1<? super Continuation<? super T>, ? extends Object> block) {
        Object object;
        boolean $i$f$startDirect = false;
        boolean $i$f$probeCoroutineCreated = false;
        Continuation<T> actualCompletion = DebugProbesKt.probeCoroutineCreated(completion);
        try {
            object = block.invoke(actualCompletion);
        }
        catch (Throwable e2) {
            actualCompletion.resumeWith(Result.constructor-impl(ResultKt.createFailure(e2)));
            return;
        }
        Object value = object;
        if (value != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            actualCompletion.resumeWith(Result.constructor-impl(value));
        }
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public static final <T, R> Object startUndispatchedOrReturn(@NotNull ScopeCoroutine<? super T> $this$startUndispatchedOrReturn, R receiver, @NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> block) {
        Object object;
        Object object2;
        ScopeCoroutine<T> $this$undispatchedResult$iv = $this$startUndispatchedOrReturn;
        boolean $i$f$undispatchedResult = false;
        try {
            boolean bl = false;
            Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2 = block;
            object2 = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, receiver, (Continuation)$this$startUndispatchedOrReturn) : ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(receiver, (Continuation)$this$startUndispatchedOrReturn);
        }
        catch (Throwable e$iv) {
            object2 = new CompletedExceptionally(e$iv, false, 2, null);
        }
        CompletedExceptionally result$iv = object2;
        if (result$iv == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        } else {
            Object state$iv = $this$undispatchedResult$iv.makeCompletingOnce$kotlinx_coroutines_core(result$iv);
            if (state$iv == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            } else if (state$iv instanceof CompletedExceptionally) {
                Throwable it = ((CompletedExceptionally)state$iv).cause;
                boolean bl = false;
                if (true) {
                    void exception$iv$iv;
                    e$iv = ((CompletedExceptionally)state$iv).cause;
                    Continuation continuation$iv$iv = $this$undispatchedResult$iv.uCont;
                    boolean $i$f$recoverStackTrace = false;
                    throw !DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv$iv instanceof CoroutineStackFrame) ? exception$iv$iv : StackTraceRecoveryKt.access$recoverFromStackFrame((Throwable)exception$iv$iv, (CoroutineStackFrame)((Object)continuation$iv$iv));
                }
                if (result$iv instanceof CompletedExceptionally) {
                    Throwable exception$iv$iv = result$iv.cause;
                    Continuation continuation$iv$iv = $this$undispatchedResult$iv.uCont;
                    boolean $i$f$recoverStackTrace = false;
                    throw !DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv$iv instanceof CoroutineStackFrame) ? exception$iv$iv : StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv$iv, (CoroutineStackFrame)((Object)continuation$iv$iv));
                }
                object = result$iv;
            } else {
                object = JobSupportKt.unboxState(state$iv);
            }
        }
        return object;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public static final <T, R> Object startUndispatchedOrReturnIgnoreTimeout(@NotNull ScopeCoroutine<? super T> $this$startUndispatchedOrReturnIgnoreTimeout, R receiver, @NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> block) {
        Object object;
        Object object2;
        ScopeCoroutine<T> $this$undispatchedResult$iv = $this$startUndispatchedOrReturnIgnoreTimeout;
        boolean $i$f$undispatchedResult = false;
        try {
            boolean bl = false;
            Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2 = block;
            object2 = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, receiver, (Continuation)$this$startUndispatchedOrReturnIgnoreTimeout) : ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(receiver, (Continuation)$this$startUndispatchedOrReturnIgnoreTimeout);
        }
        catch (Throwable e$iv) {
            object2 = new CompletedExceptionally(e$iv, false, 2, null);
        }
        CompletedExceptionally result$iv = object2;
        if (result$iv == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        } else {
            Object state$iv = $this$undispatchedResult$iv.makeCompletingOnce$kotlinx_coroutines_core(result$iv);
            if (state$iv == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            } else if (state$iv instanceof CompletedExceptionally) {
                Throwable e2 = ((CompletedExceptionally)state$iv).cause;
                boolean bl = false;
                if (!(e2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException)e2).coroutine != $this$startUndispatchedOrReturnIgnoreTimeout) {
                    void exception$iv$iv;
                    e$iv = ((CompletedExceptionally)state$iv).cause;
                    Continuation continuation$iv$iv = $this$undispatchedResult$iv.uCont;
                    boolean $i$f$recoverStackTrace = false;
                    throw !DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv$iv instanceof CoroutineStackFrame) ? exception$iv$iv : StackTraceRecoveryKt.access$recoverFromStackFrame((Throwable)exception$iv$iv, (CoroutineStackFrame)((Object)continuation$iv$iv));
                }
                if (result$iv instanceof CompletedExceptionally) {
                    Throwable exception$iv$iv = result$iv.cause;
                    Continuation continuation$iv$iv = $this$undispatchedResult$iv.uCont;
                    boolean $i$f$recoverStackTrace = false;
                    throw !DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv$iv instanceof CoroutineStackFrame) ? exception$iv$iv : StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv$iv, (CoroutineStackFrame)((Object)continuation$iv$iv));
                }
                object = result$iv;
            } else {
                object = JobSupportKt.unboxState(state$iv);
            }
        }
        return object;
    }

    /*
     * WARNING - void declaration
     */
    private static final <T> Object undispatchedResult(ScopeCoroutine<? super T> $this$undispatchedResult, Function1<? super Throwable, Boolean> shouldThrow, Function0<? extends Object> startBlock) {
        Object object;
        Object object2;
        boolean $i$f$undispatchedResult = false;
        try {
            object2 = startBlock.invoke();
        }
        catch (Throwable e2) {
            object2 = new CompletedExceptionally(e2, false, 2, null);
        }
        Object result2 = object2;
        if (result2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Object state = $this$undispatchedResult.makeCompletingOnce$kotlinx_coroutines_core(result2);
        if (state == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (state instanceof CompletedExceptionally) {
            if (shouldThrow.invoke(((CompletedExceptionally)state).cause).booleanValue()) {
                void exception$iv;
                e2 = ((CompletedExceptionally)state).cause;
                Continuation continuation$iv = $this$undispatchedResult.uCont;
                boolean $i$f$recoverStackTrace = false;
                throw !DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv instanceof CoroutineStackFrame) ? exception$iv : StackTraceRecoveryKt.access$recoverFromStackFrame((Throwable)exception$iv, (CoroutineStackFrame)((Object)continuation$iv));
            }
            if (result2 instanceof CompletedExceptionally) {
                Throwable exception$iv = ((CompletedExceptionally)result2).cause;
                Continuation continuation$iv = $this$undispatchedResult.uCont;
                boolean $i$f$recoverStackTrace = false;
                throw !DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv instanceof CoroutineStackFrame) ? exception$iv : StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame)((Object)continuation$iv));
            }
            object = result2;
        } else {
            object = JobSupportKt.unboxState(state);
        }
        return object;
    }
}

