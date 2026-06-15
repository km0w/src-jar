/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import kotlin.Metadata;
import kotlinx.coroutines.test.CancellableContinuationRunnable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u00a8\u0006\u0004"}, d2={"cancellableRunnableIsCancelled", "", "runnable", "Lkotlinx/coroutines/test/CancellableContinuationRunnable;", "kotlinx-coroutines-test"})
public final class TestDispatcherKt {
    private static final boolean cancellableRunnableIsCancelled(CancellableContinuationRunnable runnable2) {
        return !runnable2.continuation.isActive();
    }

    public static final /* synthetic */ boolean access$cancellableRunnableIsCancelled(CancellableContinuationRunnable runnable2) {
        return TestDispatcherKt.cancellableRunnableIsCancelled(runnable2);
    }
}

