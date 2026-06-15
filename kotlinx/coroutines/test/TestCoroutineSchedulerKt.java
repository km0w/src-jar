/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000>\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\b\u0010\n\u001a\u00020\u000bH\u0002\u001a\b\u0010\f\u001a\u00020\u000bH\u0002\u001a:\u0010\r\u001a\u00020\u000e\"\u0012\b\u0000\u0010\u000f*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u000f0\u0011*\b\u0012\u0004\u0012\u0002H\u000f0\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u00020\u000e0\u0014H\u0002\u00a8\u0006\u0015"}, d2={"addClamping", "", "a", "b", "checkSchedulerInContext", "", "scheduler", "Lkotlinx/coroutines/test/TestCoroutineScheduler;", "context", "Lkotlin/coroutines/CoroutineContext;", "currentTimeAheadOfEvents", "", "invalidSchedulerState", "none", "", "T", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "predicate", "Lkotlin/Function1;", "kotlinx-coroutines-test"})
@SourceDebugExtension(value={"SMAP\nTestCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestCoroutineScheduler.kt\nkotlinx/coroutines/test/TestCoroutineSchedulerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n1#2:278\n*E\n"})
public final class TestCoroutineSchedulerKt {
    private static final Void currentTimeAheadOfEvents() {
        TestCoroutineSchedulerKt.invalidSchedulerState();
        throw new KotlinNothingValueException();
    }

    private static final Void invalidSchedulerState() {
        throw new IllegalStateException("The test scheduler entered an invalid state. Please report this at https://github.com/Kotlin/kotlinx.coroutines/issues.");
    }

    private static final long addClamping(long a2, long b2) {
        long it = a2 + b2;
        boolean bl = false;
        return it >= 0L ? it : Long.MAX_VALUE;
    }

    public static final void checkSchedulerInContext(@NotNull TestCoroutineScheduler scheduler, @NotNull CoroutineContext context) {
        TestCoroutineScheduler testCoroutineScheduler = (TestCoroutineScheduler)context.get(TestCoroutineScheduler.Key);
        if (testCoroutineScheduler != null) {
            TestCoroutineScheduler it = testCoroutineScheduler;
            boolean bl = false;
            if (!(it == scheduler)) {
                boolean bl2 = false;
                String string = "Detected use of different schedulers. If you need to use several test coroutine dispatchers, create one `TestCoroutineScheduler` and pass it to each of them.";
                throw new IllegalStateException(string.toString());
            }
        }
    }

    private static final <T extends ThreadSafeHeapNode & Comparable<? super T>> boolean none(ThreadSafeHeap<T> $this$none, Function1<? super T, Boolean> predicate) {
        return $this$none.find(predicate) == null;
    }

    public static final /* synthetic */ boolean access$none(ThreadSafeHeap $receiver, Function1 predicate) {
        return TestCoroutineSchedulerKt.none($receiver, predicate);
    }

    public static final /* synthetic */ long access$addClamping(long a2, long b2) {
        return TestCoroutineSchedulerKt.addClamping(a2, b2);
    }

    public static final /* synthetic */ Void access$currentTimeAheadOfEvents() {
        return TestCoroutineSchedulerKt.currentTimeAheadOfEvents();
    }
}

