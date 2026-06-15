/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.test.DelayController;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.UncompletedCoroutinesError;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0017J\b\u0010\u000e\u001a\u00020\u0003H\u0017J\b\u0010\u000f\u001a\u00020\u0010H\u0017J\b\u0010\u0011\u001a\u00020\u0010H\u0017R\u001a\u0010\u0002\u001a\u00020\u00038VX\u0097\u0004\u00a2\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0012"}, d2={"Lkotlinx/coroutines/test/SchedulerAsDelayController;", "Lkotlinx/coroutines/test/DelayController;", "currentTime", "", "getCurrentTime$annotations", "()V", "getCurrentTime", "()J", "scheduler", "Lkotlinx/coroutines/test/TestCoroutineScheduler;", "getScheduler", "()Lkotlinx/coroutines/test/TestCoroutineScheduler;", "advanceTimeBy", "delayTimeMillis", "advanceUntilIdle", "cleanupTestCoroutines", "", "runCurrent", "kotlinx-coroutines-test"})
public interface SchedulerAsDelayController
extends DelayController {
    @NotNull
    public TestCoroutineScheduler getScheduler();

    @Override
    public long getCurrentTime();

    @Override
    @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.apply { advanceTimeBy(delayTimeMillis); runCurrent() }", imports={}), level=DeprecationLevel.ERROR)
    public long advanceTimeBy(long var1);

    @Override
    @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.advanceUntilIdle()", imports={}), level=DeprecationLevel.ERROR)
    public long advanceUntilIdle();

    @Override
    @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.runCurrent()", imports={}), level=DeprecationLevel.ERROR)
    public void runCurrent();

    @Override
    @ExperimentalCoroutinesApi
    public void cleanupTestCoroutines();

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static long getCurrentTime(@NotNull SchedulerAsDelayController $this) {
            return $this.getScheduler().getCurrentTime();
        }

        @Deprecated(message="This property delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.currentTime", imports={}), level=DeprecationLevel.ERROR)
        public static /* synthetic */ void getCurrentTime$annotations() {
        }

        @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.apply { advanceTimeBy(delayTimeMillis); runCurrent() }", imports={}), level=DeprecationLevel.ERROR)
        public static long advanceTimeBy(@NotNull SchedulerAsDelayController $this, long delayTimeMillis) {
            long oldTime = $this.getScheduler().getCurrentTime();
            $this.getScheduler().advanceTimeBy(delayTimeMillis);
            $this.getScheduler().runCurrent();
            return $this.getScheduler().getCurrentTime() - oldTime;
        }

        @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.advanceUntilIdle()", imports={}), level=DeprecationLevel.ERROR)
        public static long advanceUntilIdle(@NotNull SchedulerAsDelayController $this) {
            long oldTime = $this.getScheduler().getCurrentTime();
            $this.getScheduler().advanceUntilIdle();
            return $this.getScheduler().getCurrentTime() - oldTime;
        }

        @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.runCurrent()", imports={}), level=DeprecationLevel.ERROR)
        public static void runCurrent(@NotNull SchedulerAsDelayController $this) {
            $this.getScheduler().runCurrent();
        }

        @ExperimentalCoroutinesApi
        public static void cleanupTestCoroutines(@NotNull SchedulerAsDelayController $this) {
            $this.getScheduler().runCurrent();
            if (!$this.getScheduler().isIdle$kotlinx_coroutines_test(false)) {
                throw new UncompletedCoroutinesError("Unfinished coroutines during tear-down. Ensure all coroutines are completed or cancelled by your test.");
            }
        }
    }
}

