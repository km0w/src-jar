/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.CoroutinesInternalError;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DispatchedTaskKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.UndispatchedCoroutine;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TaskContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\b!\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u000f\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0010\u00a2\u0006\u0002\b\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010\u00a2\u0006\u0002\b\u0014J\u001f\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010\u00a2\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0000\u00a2\u0006\u0002\b\u001bJ\u0006\u0010\u001c\u001a\u00020\fJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u000eH \u00a2\u0006\u0002\b\u001eR\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "resumeMode", "", "(I)V", "delegate", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "cancelCompletedResult", "", "takenState", "", "cause", "", "cancelCompletedResult$kotlinx_coroutines_core", "getExceptionalResult", "state", "getExceptionalResult$kotlinx_coroutines_core", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "handleFatalException", "exception", "finallyException", "handleFatalException$kotlinx_coroutines_core", "run", "takeState", "takeState$kotlinx_coroutines_core", "kotlinx-coroutines-core"})
@PublishedApi
@SourceDebugExtension(value={"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,218:1\n1#2:219\n103#3,10:220\n114#3,2:234\n216#4:230\n217#4:233\n57#5,2:231\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n*L\n86#1:220,10\n86#1:234,2\n99#1:230\n99#1:233\n99#1:231,2\n*E\n"})
public abstract class DispatchedTask<T>
extends Task {
    @JvmField
    public int resumeMode;

    public DispatchedTask(int resumeMode) {
        this.resumeMode = resumeMode;
    }

    @NotNull
    public abstract Continuation<T> getDelegate$kotlinx_coroutines_core();

    @Nullable
    public abstract Object takeState$kotlinx_coroutines_core();

    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable Object takenState, @NotNull Throwable cause) {
    }

    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable Object state) {
        return (T)state;
    }

    @Nullable
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable Object state) {
        CompletedExceptionally completedExceptionally = state instanceof CompletedExceptionally ? (CompletedExceptionally)state : null;
        return completedExceptionally != null ? completedExceptionally.cause : null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void run() {
        Object $this$run_u24lambda_u242;
        Object continuation22222;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!(this.resumeMode != -1)) {
                throw new AssertionError();
            }
        }
        TaskContext taskContext = this.taskContext;
        Throwable fatalException = null;
        try {
            Continuation<T> continuation = this.getDelegate$kotlinx_coroutines_core();
            Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            DispatchedContinuation delegate = (DispatchedContinuation)continuation;
            continuation22222 = delegate.continuation;
            Object countOrElement$iv = delegate.countOrElement;
            boolean $i$f$withContinuationContext = false;
            CoroutineContext context$iv = continuation22222.getContext();
            Object oldValue$iv = ThreadContextKt.updateThreadContext(context$iv, countOrElement$iv);
            UndispatchedCoroutine<?> undispatchedCompletion$iv = oldValue$iv != ThreadContextKt.NO_THREAD_ELEMENTS ? CoroutineContextKt.updateUndispatchedCompletion(continuation22222, context$iv, oldValue$iv) : null;
            try {
                Job job;
                boolean bl = false;
                CoroutineContext context = continuation22222.getContext();
                Object state = this.takeState$kotlinx_coroutines_core();
                Throwable exception = this.getExceptionalResult$kotlinx_coroutines_core(state);
                Job job2 = job = exception == null && DispatchedTaskKt.isCancellableMode(this.resumeMode) ? (Job)context.get(Job.Key) : null;
                if (job != null && !job.isActive()) {
                    CancellationException cause = job.getCancellationException();
                    this.cancelCompletedResult$kotlinx_coroutines_core(state, cause);
                    Continuation $this$resumeWithStackTrace$iv = continuation22222;
                    boolean $i$f$resumeWithStackTrace = false;
                    boolean $i$f$recoverStackTrace = false;
                    $this$resumeWithStackTrace$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(!DebugKt.getRECOVER_STACK_TRACES() || !($this$resumeWithStackTrace$iv instanceof CoroutineStackFrame) ? (Throwable)cause : StackTraceRecoveryKt.access$recoverFromStackFrame(cause, (CoroutineStackFrame)((Object)$this$resumeWithStackTrace$iv)))));
                } else if (exception != null) {
                    continuation22222.resumeWith(Result.constructor-impl(ResultKt.createFailure(exception)));
                } else {
                    continuation22222.resumeWith(Result.constructor-impl(this.getSuccessfulResult$kotlinx_coroutines_core(state)));
                }
                Unit unit = Unit.INSTANCE;
            }
            finally {
                if (undispatchedCompletion$iv == null || undispatchedCompletion$iv.clearThreadContext()) {
                    ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
                }
            }
            continuation22222 = this;
        }
        catch (Throwable e2) {
            try {
                fatalException = e2;
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
            finally {
                Object object;
                DispatchedTask continuation22222 = this;
                try {
                    DispatchedTask $this$run_u24lambda_u2422 = continuation22222;
                    boolean bl = false;
                    taskContext.afterTask();
                    object = Result.constructor-impl(Unit.INSTANCE);
                }
                catch (Throwable bl) {
                    object = Result.constructor-impl(ResultKt.createFailure(bl));
                }
                Object result3 = object;
                this.handleFatalException$kotlinx_coroutines_core(fatalException, Result.exceptionOrNull-impl(result3));
            }
        }
        try {
            $this$run_u24lambda_u242 = (DispatchedTask)continuation22222;
            boolean bl = false;
            taskContext.afterTask();
            $this$run_u24lambda_u242 = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable bl) {
            $this$run_u24lambda_u242 = Result.constructor-impl(ResultKt.createFailure(bl));
        }
        Object result2 = $this$run_u24lambda_u242;
        this.handleFatalException$kotlinx_coroutines_core(fatalException, Result.exceptionOrNull-impl(result2));
    }

    public final void handleFatalException$kotlinx_coroutines_core(@Nullable Throwable exception, @Nullable Throwable finallyException) {
        Throwable throwable;
        if (exception == null && finallyException == null) {
            return;
        }
        if (exception != null && finallyException != null) {
            ExceptionsKt.addSuppressed(exception, finallyException);
        }
        if ((throwable = exception) == null) {
            throwable = finallyException;
        }
        Throwable cause = throwable;
        String string = "Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers";
        Throwable throwable2 = cause;
        Intrinsics.checkNotNull(throwable2);
        CoroutinesInternalError reason = new CoroutinesInternalError(string, throwable2);
        CoroutineExceptionHandlerKt.handleCoroutineException(this.getDelegate$kotlinx_coroutines_core().getContext(), reason);
    }
}

