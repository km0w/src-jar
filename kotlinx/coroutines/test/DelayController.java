/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Deprecated(message="Use `TestCoroutineScheduler` to control virtual time.", level=DeprecationLevel.ERROR)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H'J\b\u0010\n\u001a\u00020\u0003H'J\b\u0010\u000b\u001a\u00020\fH'J\b\u0010\r\u001a\u00020\fH'J,\u0010\r\u001a\u00020\f2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\fH'J\b\u0010\u0013\u001a\u00020\fH'R\u001a\u0010\u0002\u001a\u00020\u00038&X\u00a7\u0004\u00a2\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0014"}, d2={"Lkotlinx/coroutines/test/DelayController;", "", "currentTime", "", "getCurrentTime$annotations", "()V", "getCurrentTime", "()J", "advanceTimeBy", "delayTimeMillis", "advanceUntilIdle", "cleanupTestCoroutines", "", "pauseDispatcher", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeDispatcher", "runCurrent", "kotlinx-coroutines-test"})
@ExperimentalCoroutinesApi
public interface DelayController {
    public long getCurrentTime();

    @ExperimentalCoroutinesApi
    public long advanceTimeBy(long var1);

    @ExperimentalCoroutinesApi
    public long advanceUntilIdle();

    @ExperimentalCoroutinesApi
    public void runCurrent();

    @ExperimentalCoroutinesApi
    public void cleanupTestCoroutines() throws AssertionError;

    @Deprecated(message="Please use a dispatcher that is paused by default, like `StandardTestDispatcher`.", level=DeprecationLevel.ERROR)
    @Nullable
    public Object pauseDispatcher(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> var1, @NotNull Continuation<? super Unit> var2);

    @Deprecated(message="Please use a dispatcher that is paused by default, like `StandardTestDispatcher`.", level=DeprecationLevel.ERROR)
    public void pauseDispatcher();

    @Deprecated(message="Please use a dispatcher that is paused by default, like `StandardTestDispatcher`.", level=DeprecationLevel.ERROR)
    public void resumeDispatcher();

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @ExperimentalCoroutinesApi
        public static /* synthetic */ void getCurrentTime$annotations() {
        }
    }
}

