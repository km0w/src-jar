/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.intrinsics;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a#\u0010\u0006\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0082\b\u001a\u001e\u0010\t\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00032\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0000\u001a;\u0010\t\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u000b*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0003H\u0007\u00a2\u0006\u0002\u0010\u000e\u001av\u0010\t\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\u000b*\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00102\u0006\u0010\u0011\u001a\u0002H\u000f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00032%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0000\u00a2\u0006\u0002\u0010\u0016\u00a8\u0006\u0017"}, d2={"dispatcherFailure", "", "completion", "Lkotlin/coroutines/Continuation;", "e", "", "runSafely", "block", "Lkotlin/Function0;", "startCoroutineCancellable", "fatalCompletion", "T", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lkotlin/Function2;", "receiver", "onCancellation", "Lkotlin/ParameterName;", "name", "cause", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;Lkotlin/jvm/functions/Function1;)V", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nCancellable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n1#1,64:1\n45#1,6:65\n45#1,6:71\n45#1,6:77\n*S KotlinDebug\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n13#1:65,6\n25#1:71,6\n34#1:77,6\n*E\n"})
public final class CancellableKt {
    @InternalCoroutinesApi
    public static final <T> void startCoroutineCancellable(@NotNull Function1<? super Continuation<? super T>, ? extends Object> $this$startCoroutineCancellable, @NotNull Continuation<? super T> completion) {
        boolean $i$f$runSafely = false;
        try {
            boolean bl = false;
            DispatchedContinuationKt.resumeCancellableWith$default(IntrinsicsKt.intercepted(IntrinsicsKt.createCoroutineUnintercepted($this$startCoroutineCancellable, completion)), Result.constructor-impl(Unit.INSTANCE), null, 2, null);
        }
        catch (Throwable e$iv) {
            CancellableKt.dispatcherFailure(completion, e$iv);
        }
    }

    public static final <R, T> void startCoroutineCancellable(@NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> $this$startCoroutineCancellable, R receiver, @NotNull Continuation<? super T> completion, @Nullable Function1<? super Throwable, Unit> onCancellation) {
        boolean $i$f$runSafely = false;
        try {
            boolean bl = false;
            DispatchedContinuationKt.resumeCancellableWith(IntrinsicsKt.intercepted(IntrinsicsKt.createCoroutineUnintercepted($this$startCoroutineCancellable, receiver, completion)), Result.constructor-impl(Unit.INSTANCE), onCancellation);
        }
        catch (Throwable e$iv) {
            CancellableKt.dispatcherFailure(completion, e$iv);
        }
    }

    public static /* synthetic */ void startCoroutineCancellable$default(Function2 function2, Object object, Continuation continuation, Function1 function1, int n, Object object2) {
        if ((n & 4) != 0) {
            function1 = null;
        }
        CancellableKt.startCoroutineCancellable(function2, object, continuation, function1);
    }

    public static final void startCoroutineCancellable(@NotNull Continuation<? super Unit> $this$startCoroutineCancellable, @NotNull Continuation<?> fatalCompletion) {
        boolean $i$f$runSafely = false;
        try {
            boolean bl = false;
            DispatchedContinuationKt.resumeCancellableWith$default(IntrinsicsKt.intercepted($this$startCoroutineCancellable), Result.constructor-impl(Unit.INSTANCE), null, 2, null);
        }
        catch (Throwable e$iv) {
            CancellableKt.dispatcherFailure(fatalCompletion, e$iv);
        }
    }

    private static final void runSafely(Continuation<?> completion, Function0<Unit> block) {
        boolean $i$f$runSafely = false;
        try {
            block.invoke();
        }
        catch (Throwable e2) {
            CancellableKt.dispatcherFailure(completion, e2);
        }
    }

    private static final void dispatcherFailure(Continuation<?> completion, Throwable e2) {
        completion.resumeWith(Result.constructor-impl(ResultKt.createFailure(e2)));
        throw e2;
    }
}

