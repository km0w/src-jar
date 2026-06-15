/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.ScopeCoroutine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u0002\u0010\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0000\u00a2\u0006\u0002\b\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002R\u000b\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004\u00a8\u0006\u0014"}, d2={"Lkotlinx/coroutines/DispatchedCoroutine;", "T", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "context", "Lkotlin/coroutines/CoroutineContext;", "uCont", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "_decision", "Lkotlinx/atomicfu/AtomicInt;", "afterCompletion", "", "state", "", "afterResume", "getResult", "getResult$kotlinx_coroutines_core", "tryResume", "", "trySuspend", "kotlinx-coroutines-core"})
@PublishedApi
public final class DispatchedCoroutine<T>
extends ScopeCoroutine<T> {
    @JvmField
    private volatile /* synthetic */ int _decision$volatile;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _decision$volatile$FU;

    public DispatchedCoroutine(@NotNull CoroutineContext context, @NotNull Continuation<? super T> uCont) {
        super(context, uCont);
    }

    private final boolean trySuspend() {
        DispatchedCoroutine dispatchedCoroutine = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = DispatchedCoroutine._decision$volatile$FU;
        block4: while (true) {
            int decision = handler$atomicfu$iv.get(this);
            boolean bl = false;
            switch (decision) {
                case 0: {
                    if (!DispatchedCoroutine._decision$volatile$FU.compareAndSet(this, 0, 1)) continue block4;
                    return true;
                }
                case 2: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already suspended".toString());
                }
            }
            break;
        }
    }

    private final boolean tryResume() {
        DispatchedCoroutine dispatchedCoroutine = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = DispatchedCoroutine._decision$volatile$FU;
        block4: while (true) {
            int decision = handler$atomicfu$iv.get(this);
            boolean bl = false;
            switch (decision) {
                case 0: {
                    if (!DispatchedCoroutine._decision$volatile$FU.compareAndSet(this, 0, 2)) continue block4;
                    return true;
                }
                case 1: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already resumed".toString());
                }
            }
            break;
        }
    }

    @Override
    protected void afterCompletion(@Nullable Object state) {
        this.afterResume(state);
    }

    @Override
    protected void afterResume(@Nullable Object state) {
        if (this.tryResume()) {
            return;
        }
        DispatchedContinuationKt.resumeCancellableWith$default(IntrinsicsKt.intercepted(this.uCont), CompletionStateKt.recoverResult(state, this.uCont), null, 2, null);
    }

    @Nullable
    public final Object getResult$kotlinx_coroutines_core() {
        if (this.trySuspend()) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Object state = JobSupportKt.unboxState(this.getState$kotlinx_coroutines_core());
        if (state instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally)state).cause;
        }
        return state;
    }

    private final /* synthetic */ void loop$atomicfu(Object dispatchReceiver$atomicfu, AtomicIntegerFieldUpdater handler$atomicfu, Function1<? super Integer, Unit> action$atomicfu) {
        while (true) {
            int n = handler$atomicfu.get(dispatchReceiver$atomicfu);
            action$atomicfu.invoke((Integer)n);
        }
    }

    static {
        _decision$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(DispatchedCoroutine.class, "_decision$volatile");
    }
}

