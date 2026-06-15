/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlinx.coroutines.scheduling.CoroutineScheduler;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u00a8\u0006\u0005"}, d2={"isSchedulerWorker", "", "thread", "Ljava/lang/Thread;", "mayNotBlock", "kotlinx-coroutines-core"})
public final class CoroutineSchedulerKt {
    @JvmName(name="isSchedulerWorker")
    public static final boolean isSchedulerWorker(@NotNull Thread thread2) {
        return thread2 instanceof CoroutineScheduler.Worker;
    }

    @JvmName(name="mayNotBlock")
    public static final boolean mayNotBlock(@NotNull Thread thread2) {
        return thread2 instanceof CoroutineScheduler.Worker && ((CoroutineScheduler.Worker)thread2).state == CoroutineScheduler.WorkerState.CPU_ACQUIRED;
    }
}

