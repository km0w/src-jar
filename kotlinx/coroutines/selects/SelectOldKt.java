/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.selects.SelectBuilder;
import kotlinx.coroutines.selects.SelectBuilderImpl;
import kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000&\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\u001a5\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u001f\b\u0004\u0010\u0002\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\b\u0006H\u0081H\u00a2\u0006\u0002\u0010\u0007\u001a5\u0010\b\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u001f\b\u0004\u0010\u0002\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\b\u0006H\u0081H\u00a2\u0006\u0002\u0010\u0007\u001a%\u0010\t\u001a\u00020\u0005\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000b2\u0006\u0010\f\u001a\u0002H\nH\u0002\u00a2\u0006\u0002\u0010\r\u001a\u0018\u0010\u000e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u00a8\u0006\u0011"}, d2={"selectOld", "R", "builder", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/SelectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectUnbiasedOld", "resumeUndispatched", "T", "Lkotlinx/coroutines/CancellableContinuation;", "result", "(Lkotlinx/coroutines/CancellableContinuation;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "exception", "", "kotlinx-coroutines-core"})
public final class SelectOldKt {
    @PublishedApi
    @Nullable
    public static final <R> Object selectOld(@NotNull Function1<? super SelectBuilder<? super R>, Unit> builder, @NotNull Continuation<? super R> $completion) {
        boolean $i$f$selectOld = false;
        Continuation<? super R> uCont = $completion;
        boolean bl = false;
        SelectBuilderImpl<R> scope = new SelectBuilderImpl<R>(uCont);
        try {
            builder.invoke(scope);
        }
        catch (Throwable e2) {
            scope.handleBuilderException(e2);
        }
        Object object = scope.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return object;
    }

    @PublishedApi
    private static final <R> Object selectOld$$forInline(Function1<? super SelectBuilder<? super R>, Unit> builder, Continuation<? super R> $completion) {
        boolean $i$f$selectOld = false;
        InlineMarker.mark(0);
        Continuation<? super R> uCont = $completion;
        boolean bl = false;
        SelectBuilderImpl<R> scope = new SelectBuilderImpl<R>(uCont);
        try {
            builder.invoke(scope);
        }
        catch (Throwable e2) {
            scope.handleBuilderException(e2);
        }
        Object object = scope.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        InlineMarker.mark(1);
        return object;
    }

    @PublishedApi
    @Nullable
    public static final <R> Object selectUnbiasedOld(@NotNull Function1<? super SelectBuilder<? super R>, Unit> builder, @NotNull Continuation<? super R> $completion) {
        boolean $i$f$selectUnbiasedOld = false;
        Continuation<? super R> uCont = $completion;
        boolean bl = false;
        UnbiasedSelectBuilderImpl<R> scope = new UnbiasedSelectBuilderImpl<R>(uCont);
        try {
            builder.invoke(scope);
        }
        catch (Throwable e2) {
            scope.handleBuilderException(e2);
        }
        Object object = scope.initSelectResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return object;
    }

    @PublishedApi
    private static final <R> Object selectUnbiasedOld$$forInline(Function1<? super SelectBuilder<? super R>, Unit> builder, Continuation<? super R> $completion) {
        boolean $i$f$selectUnbiasedOld = false;
        InlineMarker.mark(0);
        Continuation<? super R> uCont = $completion;
        boolean bl = false;
        UnbiasedSelectBuilderImpl<R> scope = new UnbiasedSelectBuilderImpl<R>(uCont);
        try {
            builder.invoke(scope);
        }
        catch (Throwable e2) {
            scope.handleBuilderException(e2);
        }
        Object object = scope.initSelectResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        InlineMarker.mark(1);
        return object;
    }

    private static final <T> void resumeUndispatched(CancellableContinuation<? super T> $this$resumeUndispatched, T result2) {
        CoroutineDispatcher dispatcher = (CoroutineDispatcher)$this$resumeUndispatched.getContext().get(CoroutineDispatcher.Key);
        if (dispatcher != null) {
            $this$resumeUndispatched.resumeUndispatched(dispatcher, result2);
        } else {
            ((Continuation)$this$resumeUndispatched).resumeWith(Result.constructor-impl(result2));
        }
    }

    private static final void resumeUndispatchedWithException(CancellableContinuation<?> $this$resumeUndispatchedWithException, Throwable exception) {
        CoroutineDispatcher dispatcher = (CoroutineDispatcher)$this$resumeUndispatchedWithException.getContext().get(CoroutineDispatcher.Key);
        if (dispatcher != null) {
            $this$resumeUndispatchedWithException.resumeUndispatchedWithException(dispatcher, exception);
        } else {
            ((Continuation)$this$resumeUndispatchedWithException).resumeWith(Result.constructor-impl(ResultKt.createFailure(exception)));
        }
    }

    public static final /* synthetic */ void access$resumeUndispatchedWithException(CancellableContinuation $receiver, Throwable exception) {
        SelectOldKt.resumeUndispatchedWithException($receiver, exception);
    }

    public static final /* synthetic */ void access$resumeUndispatched(CancellableContinuation $receiver, Object result2) {
        SelectOldKt.resumeUndispatched($receiver, result2);
    }
}

