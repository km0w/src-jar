/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import kotlin.Metadata;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.test.StandardTestDispatcherImpl;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.TestDispatcher;
import kotlinx.coroutines.test.UnconfinedTestDispatcherImpl;
import kotlinx.coroutines.test.internal.TestMainDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a \u0010\u0006\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007\u00a8\u0006\u0007"}, d2={"StandardTestDispatcher", "Lkotlinx/coroutines/test/TestDispatcher;", "scheduler", "Lkotlinx/coroutines/test/TestCoroutineScheduler;", "name", "", "UnconfinedTestDispatcher", "kotlinx-coroutines-test"})
public final class TestCoroutineDispatchersKt {
    @ExperimentalCoroutinesApi
    @NotNull
    public static final TestDispatcher UnconfinedTestDispatcher(@Nullable TestCoroutineScheduler scheduler, @Nullable String name) {
        TestCoroutineScheduler testCoroutineScheduler = scheduler;
        if (testCoroutineScheduler == null && (testCoroutineScheduler = TestMainDispatcher.Companion.getCurrentTestScheduler$kotlinx_coroutines_test()) == null) {
            testCoroutineScheduler = new TestCoroutineScheduler();
        }
        return new UnconfinedTestDispatcherImpl(testCoroutineScheduler, name);
    }

    public static /* synthetic */ TestDispatcher UnconfinedTestDispatcher$default(TestCoroutineScheduler testCoroutineScheduler, String string, int n, Object object) {
        if ((n & 1) != 0) {
            testCoroutineScheduler = null;
        }
        if ((n & 2) != 0) {
            string = null;
        }
        return TestCoroutineDispatchersKt.UnconfinedTestDispatcher(testCoroutineScheduler, string);
    }

    @NotNull
    public static final TestDispatcher StandardTestDispatcher(@Nullable TestCoroutineScheduler scheduler, @Nullable String name) {
        TestCoroutineScheduler testCoroutineScheduler = scheduler;
        if (testCoroutineScheduler == null && (testCoroutineScheduler = TestMainDispatcher.Companion.getCurrentTestScheduler$kotlinx_coroutines_test()) == null) {
            testCoroutineScheduler = new TestCoroutineScheduler();
        }
        return new StandardTestDispatcherImpl(testCoroutineScheduler, name);
    }

    public static /* synthetic */ TestDispatcher StandardTestDispatcher$default(TestCoroutineScheduler testCoroutineScheduler, String string, int n, Object object) {
        if ((n & 1) != 0) {
            testCoroutineScheduler = null;
        }
        if ((n & 2) != 0) {
            string = null;
        }
        return TestCoroutineDispatchersKt.StandardTestDispatcher(testCoroutineScheduler, string);
    }
}

