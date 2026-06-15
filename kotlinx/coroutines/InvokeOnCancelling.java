/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlinx.coroutines.InternalCompletionHandler;
import kotlinx.coroutines.JobCancellingNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\t\u0010\u0005\u001a\u00020\u0006X\u0082\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lkotlinx/coroutines/InvokeOnCancelling;", "Lkotlinx/coroutines/JobCancellingNode;", "handler", "Lkotlinx/coroutines/InternalCompletionHandler;", "(Lkotlinx/coroutines/InternalCompletionHandler;)V", "_invoked", "Lkotlinx/atomicfu/AtomicInt;", "invoke", "", "cause", "", "kotlinx-coroutines-core"})
final class InvokeOnCancelling
extends JobCancellingNode {
    @NotNull
    private final InternalCompletionHandler handler;
    private volatile /* synthetic */ int _invoked$volatile;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _invoked$volatile$FU;

    public InvokeOnCancelling(@NotNull InternalCompletionHandler handler2) {
        this.handler = handler2;
    }

    private final /* synthetic */ int get_invoked$volatile() {
        return this._invoked$volatile;
    }

    private final /* synthetic */ void set_invoked$volatile(int value) {
        this._invoked$volatile = value;
    }

    @Override
    public void invoke(@Nullable Throwable cause) {
        if (InvokeOnCancelling._invoked$volatile$FU.compareAndSet(this, 0, 1)) {
            this.handler.invoke(cause);
        }
    }

    static {
        _invoked$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(InvokeOnCancelling.class, "_invoked$volatile");
    }
}

