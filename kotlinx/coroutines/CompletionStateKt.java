/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CompletedWithCancellation;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u0000\u00a2\u0006\u0002\u0010\u0007\u001aF\u0010\b\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012%\b\u0002\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0000\u00a2\u0006\u0002\u0010\u0010\u001a+\u0010\b\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0000\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014"}, d2={"recoverResult", "Lkotlin/Result;", "T", "state", "", "uCont", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toState", "onCancellation", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "caller", "Lkotlinx/coroutines/CancellableContinuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nCompletionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletionState.kt\nkotlinx/coroutines/CompletionStateKt\n+ 2 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,63:1\n57#2,2:64\n57#2,2:66\n*S KotlinDebug\n*F\n+ 1 CompletionState.kt\nkotlinx/coroutines/CompletionStateKt\n*L\n17#1:64,2\n23#1:66,2\n*E\n"})
public final class CompletionStateKt {
    @Nullable
    public static final <T> Object toState(@NotNull Object $this$toState, @Nullable Function1<? super Throwable, Unit> onCancellation) {
        Object object;
        Object object2 = $this$toState;
        Throwable throwable = Result.exceptionOrNull-impl(object2);
        if (throwable == null) {
            Object it = object2;
            boolean bl = false;
            object = onCancellation != null ? new CompletedWithCancellation(it, onCancellation) : it;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            object = new CompletedExceptionally(it, false, 2, null);
        }
        return object;
    }

    public static /* synthetic */ Object toState$default(Object object, Function1 function1, int n, Object object2) {
        if ((n & 1) != 0) {
            function1 = null;
        }
        return CompletionStateKt.toState(object, function1);
    }

    @Nullable
    public static final <T> Object toState(@NotNull Object $this$toState, @NotNull CancellableContinuation<?> caller) {
        Object object;
        Object object2 = $this$toState;
        Throwable throwable = Result.exceptionOrNull-impl(object2);
        if (throwable == null) {
            Object it = object2;
            boolean bl = false;
            object = it;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            boolean $i$f$recoverStackTrace = false;
            object = new CompletedExceptionally(!DebugKt.getRECOVER_STACK_TRACES() || !((Continuation)caller instanceof CoroutineStackFrame) ? it : StackTraceRecoveryKt.access$recoverFromStackFrame(it, (CoroutineStackFrame)((Object)caller)), false, 2, null);
        }
        return object;
    }

    @NotNull
    public static final <T> Object recoverResult(@Nullable Object state, @NotNull Continuation<? super T> uCont) {
        Object object;
        if (state instanceof CompletedExceptionally) {
            Throwable exception$iv = ((CompletedExceptionally)state).cause;
            boolean $i$f$recoverStackTrace = false;
            object = Result.constructor-impl(ResultKt.createFailure(!DebugKt.getRECOVER_STACK_TRACES() || !(uCont instanceof CoroutineStackFrame) ? exception$iv : StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame)((Object)uCont))));
        } else {
            object = Result.constructor-impl(state);
        }
        return object;
    }
}

