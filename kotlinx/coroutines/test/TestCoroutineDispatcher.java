/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.test.SchedulerAsDelayController;
import kotlinx.coroutines.test.TestCoroutineDispatcher;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.TestCoroutineSchedulerKt;
import kotlinx.coroutines.test.TestDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Deprecated(message="The execution order of `TestCoroutineDispatcher` can be confusing, and the mechanism of pausing is typically misunderstood. Please use `StandardTestDispatcher` or `UnconfinedTestDispatcher` instead.", level=DeprecationLevel.WARNING)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0017J,\u0010\u0016\u001a\u00020\u000f2\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017H\u0097@\u00a2\u0006\u0002\u0010\u001aJ\u001c\u0010\u001b\u001a\u00020\u001c2\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u000fH\u0017J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006 "}, d2={"Lkotlinx/coroutines/test/TestCoroutineDispatcher;", "Lkotlinx/coroutines/test/TestDispatcher;", "Lkotlinx/coroutines/Delay;", "Lkotlinx/coroutines/test/SchedulerAsDelayController;", "scheduler", "Lkotlinx/coroutines/test/TestCoroutineScheduler;", "(Lkotlinx/coroutines/test/TestCoroutineScheduler;)V", "value", "", "dispatchImmediately", "setDispatchImmediately", "(Z)V", "getScheduler", "()Lkotlinx/coroutines/test/TestCoroutineScheduler;", "dispatch", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dispatchYield", "pauseDispatcher", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "post", "Lkotlinx/coroutines/DisposableHandle;", "resumeDispatcher", "toString", "", "kotlinx-coroutines-test"})
public final class TestCoroutineDispatcher
extends TestDispatcher
implements Delay,
SchedulerAsDelayController {
    @NotNull
    private final TestCoroutineScheduler scheduler;
    private boolean dispatchImmediately;

    public TestCoroutineDispatcher(@NotNull TestCoroutineScheduler scheduler) {
        this.scheduler = scheduler;
        this.dispatchImmediately = true;
    }

    public /* synthetic */ TestCoroutineDispatcher(TestCoroutineScheduler testCoroutineScheduler, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            testCoroutineScheduler = new TestCoroutineScheduler();
        }
        this(testCoroutineScheduler);
    }

    @Override
    @NotNull
    public TestCoroutineScheduler getScheduler() {
        return this.scheduler;
    }

    private final void setDispatchImmediately(boolean value) {
        this.dispatchImmediately = value;
        if (value) {
            this.getScheduler().advanceUntilIdle();
        }
    }

    @Override
    public void dispatch(@NotNull CoroutineContext context, @NotNull Runnable block) {
        TestCoroutineSchedulerKt.checkSchedulerInContext(this.getScheduler(), context);
        if (this.dispatchImmediately) {
            this.getScheduler().sendDispatchEvent$kotlinx_coroutines_test(context);
            block.run();
        } else {
            this.post(block, context);
        }
    }

    @Override
    public void dispatchYield(@NotNull CoroutineContext context, @NotNull Runnable block) {
        TestCoroutineSchedulerKt.checkSchedulerInContext(this.getScheduler(), context);
        this.post(block, context);
    }

    @Override
    @NotNull
    public String toString() {
        return "TestCoroutineDispatcher[scheduler=" + this.getScheduler() + ']';
    }

    private final DisposableHandle post(Runnable block, CoroutineContext context) {
        return this.getScheduler().registerEvent$kotlinx_coroutines_test(this, 0L, block, context, post.1.INSTANCE);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Override
    @Deprecated(message="Please use a dispatcher that is paused by default, like `StandardTestDispatcher`.", level=DeprecationLevel.ERROR)
    @Nullable
    public Object pauseDispatcher(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> var1_1, @NotNull Continuation<? super Unit> var2_2) {
        if (!(var2_2 instanceof pauseDispatcher.1)) ** GOTO lbl-1000
        var6_3 = var2_2;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, var2_2){
                Object L$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ TestCoroutineDispatcher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.pauseDispatcher(null, this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                previous = this.dispatchImmediately;
                this.setDispatchImmediately(false);
                $continuation.L$0 = this;
                $continuation.Z$0 = previous;
                $continuation.label = 1;
                v0 = block.invoke($continuation);
                ** if (v0 != var7_5) goto lbl22
lbl21:
                // 1 sources

                return var7_5;
lbl22:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                previous = $continuation.Z$0;
                this = (TestCoroutineDispatcher)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl30:
                    // 2 sources

                    this.setDispatchImmediately(previous != false);
                }
                catch (Throwable var4_7) {
                    this.setDispatchImmediately(previous != false);
                    throw var4_7;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Deprecated(message="Please use a dispatcher that is paused by default, like `StandardTestDispatcher`.", level=DeprecationLevel.ERROR)
    public void pauseDispatcher() {
        this.setDispatchImmediately(false);
    }

    @Override
    @Deprecated(message="Please use a dispatcher that is paused by default, like `StandardTestDispatcher`.", level=DeprecationLevel.ERROR)
    public void resumeDispatcher() {
        this.setDispatchImmediately(true);
    }

    @Override
    public long getCurrentTime() {
        return SchedulerAsDelayController.DefaultImpls.getCurrentTime(this);
    }

    @Override
    @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.apply { advanceTimeBy(delayTimeMillis); runCurrent() }", imports={}), level=DeprecationLevel.ERROR)
    public long advanceTimeBy(long delayTimeMillis) {
        return SchedulerAsDelayController.DefaultImpls.advanceTimeBy(this, delayTimeMillis);
    }

    @Override
    @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.advanceUntilIdle()", imports={}), level=DeprecationLevel.ERROR)
    public long advanceUntilIdle() {
        return SchedulerAsDelayController.DefaultImpls.advanceUntilIdle(this);
    }

    @Override
    @Deprecated(message="This function delegates to the test scheduler, which may cause confusing behavior unless made explicit.", replaceWith=@ReplaceWith(expression="this.scheduler.runCurrent()", imports={}), level=DeprecationLevel.ERROR)
    public void runCurrent() {
        SchedulerAsDelayController.DefaultImpls.runCurrent(this);
    }

    @Override
    @ExperimentalCoroutinesApi
    public void cleanupTestCoroutines() {
        SchedulerAsDelayController.DefaultImpls.cleanupTestCoroutines(this);
    }

    public TestCoroutineDispatcher() {
        this(null, 1, null);
    }
}

