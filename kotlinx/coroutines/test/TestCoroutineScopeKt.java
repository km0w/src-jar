/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.test.DelayController;
import kotlinx.coroutines.test.TestCoroutineDispatcher;
import kotlinx.coroutines.test.TestCoroutineExceptionHandler;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.TestCoroutineScope;
import kotlinx.coroutines.test.TestCoroutineScopeExceptionHandler;
import kotlinx.coroutines.test.TestCoroutineScopeImpl;
import kotlinx.coroutines.test.TestCoroutineScopeKt;
import kotlinx.coroutines.test.TestScopeKt;
import kotlinx.coroutines.test.UncaughtExceptionCaptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000H\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0012\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\tH\u0007\u001a\u0012\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\tH\u0007\u001a\u0012\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019*\u00020\tH\u0000\u001a\u0014\u0010\u001b\u001a\u00020\u001c*\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0001H\u0007\u001a\f\u0010\u001e\u001a\u00020\u001c*\u00020\u0002H\u0007\u001a\f\u0010\u001f\u001a\u00020\u001c*\u00020\u0002H\u0007\u001a0\u0010\u001f\u001a\u00020\u001c*\u00020\u00022\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\"\u0012\u0006\u0012\u0004\u0018\u00010#0!H\u0087@\u00a2\u0006\u0002\u0010$\u001a\f\u0010%\u001a\u00020\u001c*\u00020\u0002H\u0007\u001a\f\u0010&\u001a\u00020\u001c*\u00020\u0002H\u0007\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004\u00a2\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001b\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\t8\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\f\u001a\u00020\b*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u00028FX\u0087\u0004\u00a2\u0006\f\u0012\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006'"}, d2={"currentTime", "", "Lkotlinx/coroutines/test/TestCoroutineScope;", "getCurrentTime$annotations", "(Lkotlinx/coroutines/test/TestCoroutineScope;)V", "getCurrentTime", "(Lkotlinx/coroutines/test/TestCoroutineScope;)J", "delayController", "Lkotlinx/coroutines/test/DelayController;", "Lkotlin/coroutines/CoroutineContext;", "getDelayController", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/test/DelayController;", "delayControllerForPausing", "getDelayControllerForPausing", "(Lkotlinx/coroutines/test/TestCoroutineScope;)Lkotlinx/coroutines/test/DelayController;", "uncaughtExceptions", "", "", "getUncaughtExceptions$annotations", "getUncaughtExceptions", "(Lkotlinx/coroutines/test/TestCoroutineScope;)Ljava/util/List;", "TestCoroutineScope", "context", "createTestCoroutineScope", "activeJobs", "", "Lkotlinx/coroutines/Job;", "advanceTimeBy", "", "delayTimeMillis", "advanceUntilIdle", "pauseDispatcher", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/test/TestCoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeDispatcher", "runCurrent", "kotlinx-coroutines-test"})
@SourceDebugExtension(value={"SMAP\nTestCoroutineScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestCoroutineScope.kt\nkotlinx/coroutines/test/TestCoroutineScopeKt\n*L\n1#1,345:1\n215#1,2:346\n215#1,2:348\n215#1,2:350\n215#1,2:352\n215#1,2:354\n*S KotlinDebug\n*F\n+ 1 TestCoroutineScope.kt\nkotlinx/coroutines/test/TestCoroutineScopeKt\n*L\n226#1:346,2\n243#1:348,2\n260#1:350,2\n271#1:352,2\n343#1:354,2\n*E\n"})
public final class TestCoroutineScopeKt {
    @NotNull
    public static final Set<Job> activeJobs(@NotNull CoroutineContext $this$activeJobs) {
        Object e2 = $this$activeJobs.get(Job.Key);
        if (e2 == null) {
            String string = "Required value was null.";
            throw new IllegalStateException(string.toString());
        }
        return SequencesKt.toSet(SequencesKt.filter(((Job)e2).getChildren(), activeJobs.1.INSTANCE));
    }

    @Deprecated(message="This constructs a `TestCoroutineScope` with a deprecated `CoroutineDispatcher` by default. Please use `createTestCoroutineScope` instead.", replaceWith=@ReplaceWith(expression="createTestCoroutineScope(TestCoroutineDispatcher() + TestCoroutineExceptionHandler() + context)", imports={"kotlin.coroutines.EmptyCoroutineContext"}), level=DeprecationLevel.WARNING)
    @NotNull
    public static final TestCoroutineScope TestCoroutineScope(@NotNull CoroutineContext context) {
        TestCoroutineScheduler testCoroutineScheduler = (TestCoroutineScheduler)context.get(TestCoroutineScheduler.Key);
        if (testCoroutineScheduler == null) {
            testCoroutineScheduler = new TestCoroutineScheduler();
        }
        TestCoroutineScheduler scheduler = testCoroutineScheduler;
        return TestCoroutineScopeKt.createTestCoroutineScope(new TestCoroutineDispatcher(scheduler).plus(new TestCoroutineExceptionHandler()).plus(context));
    }

    public static /* synthetic */ TestCoroutineScope TestCoroutineScope$default(CoroutineContext coroutineContext, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return TestCoroutineScopeKt.TestCoroutineScope(coroutineContext);
    }

    @Deprecated(message="This function was introduced in order to help migrate from TestCoroutineScope to TestScope. Please use TestScope() construction instead, or just runTest(), without creating a scope.", level=DeprecationLevel.WARNING)
    @ExperimentalCoroutinesApi
    @NotNull
    public static final TestCoroutineScope createTestCoroutineScope(@NotNull CoroutineContext context) {
        TestCoroutineScopeImpl testCoroutineScopeImpl;
        CoroutineExceptionHandler coroutineExceptionHandler;
        CoroutineContext ctxWithDispatcher = TestScopeKt.withDelaySkipping(context);
        Ref.ObjectRef<TestCoroutineScopeImpl> scope = new Ref.ObjectRef<TestCoroutineScopeImpl>();
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        TestCoroutineScopeExceptionHandler ownExceptionHandler2 = new TestCoroutineScopeExceptionHandler(scope, key){
            final /* synthetic */ Ref.ObjectRef<TestCoroutineScopeImpl> $scope;
            {
                this.$scope = $scope;
                super($super_call_param$1);
            }

            public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
                T t = this.$scope.element;
                Intrinsics.checkNotNull(t);
                if (!((TestCoroutineScopeImpl)t).reportException(exception)) {
                    throw exception;
                }
            }
        };
        CoroutineExceptionHandler exceptionHandler = (CoroutineExceptionHandler)ctxWithDispatcher.get(CoroutineExceptionHandler.Key);
        if (exceptionHandler instanceof UncaughtExceptionCaptor) {
            coroutineExceptionHandler = exceptionHandler;
        } else if (exceptionHandler == null) {
            coroutineExceptionHandler = ownExceptionHandler2;
        } else if (exceptionHandler instanceof TestCoroutineScopeExceptionHandler) {
            coroutineExceptionHandler = ownExceptionHandler2;
        } else {
            throw new IllegalArgumentException("A CoroutineExceptionHandler was passed to TestCoroutineScope. Please pass it as an argument to a `launch` or `async` block on an already-created scope if uncaught exceptions require special treatment.");
        }
        CoroutineExceptionHandler exceptionHandler2 = coroutineExceptionHandler;
        Job job = (Job)ctxWithDispatcher.get(Job.Key);
        if (job == null) {
            job = JobKt.Job$default(null, 1, null);
        }
        Job job2 = job;
        TestCoroutineScopeImpl it = testCoroutineScopeImpl = new TestCoroutineScopeImpl(ctxWithDispatcher.plus(exceptionHandler2).plus(job2));
        boolean bl = false;
        scope.element = it;
        return testCoroutineScopeImpl;
    }

    public static /* synthetic */ TestCoroutineScope createTestCoroutineScope$default(CoroutineContext coroutineContext, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return TestCoroutineScopeKt.createTestCoroutineScope(coroutineContext);
    }

    private static final DelayController getDelayController(CoroutineContext $this$delayController) {
        boolean $i$f$getDelayController = false;
        ContinuationInterceptor handler2 = (ContinuationInterceptor)$this$delayController.get(ContinuationInterceptor.Key);
        return handler2 instanceof DelayController ? (DelayController)((Object)handler2) : null;
    }

    public static final long getCurrentTime(@NotNull TestCoroutineScope $this$currentTime) {
        CoroutineContext $this$delayController$iv = $this$currentTime.getCoroutineContext();
        boolean $i$f$getDelayController = false;
        ContinuationInterceptor handler$iv = (ContinuationInterceptor)$this$delayController$iv.get(ContinuationInterceptor.Key);
        DelayController delayController = handler$iv instanceof DelayController ? (DelayController)((Object)handler$iv) : null;
        return delayController != null ? delayController.getCurrentTime() : $this$currentTime.getTestScheduler().getCurrentTime();
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void getCurrentTime$annotations(TestCoroutineScope testCoroutineScope) {
    }

    @Deprecated(message="The name of this function is misleading: it not only advances the time, but also runs the tasks scheduled *at* the ending moment.", replaceWith=@ReplaceWith(expression="this.testScheduler.apply { advanceTimeBy(delayTimeMillis); runCurrent() }", imports={}), level=DeprecationLevel.ERROR)
    @ExperimentalCoroutinesApi
    public static final void advanceTimeBy(@NotNull TestCoroutineScope $this$advanceTimeBy, long delayTimeMillis) {
        DelayController controller;
        CoroutineContext $this$delayController$iv = $this$advanceTimeBy.getCoroutineContext();
        boolean $i$f$getDelayController = false;
        ContinuationInterceptor handler$iv = (ContinuationInterceptor)$this$delayController$iv.get(ContinuationInterceptor.Key);
        DelayController delayController = controller = handler$iv instanceof DelayController ? (DelayController)((Object)handler$iv) : null;
        if (controller == null) {
            $this$advanceTimeBy.getTestScheduler().advanceTimeBy(delayTimeMillis);
            $this$advanceTimeBy.getTestScheduler().runCurrent();
        } else {
            controller.advanceTimeBy(delayTimeMillis);
        }
    }

    @ExperimentalCoroutinesApi
    public static final void advanceUntilIdle(@NotNull TestCoroutineScope $this$advanceUntilIdle) {
        CoroutineContext $this$delayController$iv = $this$advanceUntilIdle.getCoroutineContext();
        boolean $i$f$getDelayController = false;
        ContinuationInterceptor handler$iv = (ContinuationInterceptor)$this$delayController$iv.get(ContinuationInterceptor.Key);
        DelayController delayController = handler$iv instanceof DelayController ? (DelayController)((Object)handler$iv) : null;
        if (delayController != null) {
            delayController.advanceUntilIdle();
        } else {
            $this$advanceUntilIdle.getTestScheduler().advanceUntilIdle();
        }
    }

    @ExperimentalCoroutinesApi
    public static final void runCurrent(@NotNull TestCoroutineScope $this$runCurrent) {
        Unit unit;
        CoroutineContext $this$delayController$iv = $this$runCurrent.getCoroutineContext();
        boolean $i$f$getDelayController = false;
        ContinuationInterceptor handler$iv = (ContinuationInterceptor)$this$delayController$iv.get(ContinuationInterceptor.Key);
        DelayController delayController = handler$iv instanceof DelayController ? (DelayController)((Object)handler$iv) : null;
        if (delayController != null) {
            delayController.runCurrent();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            $this$runCurrent.getTestScheduler().runCurrent();
        }
    }

    @Deprecated(message="The test coroutine scope isn't able to pause its dispatchers in the general case. Only `TestCoroutineDispatcher` supports pausing; pause it directly, or use a dispatcher that is always \"paused\", like `StandardTestDispatcher`.", replaceWith=@ReplaceWith(expression="(this.coroutineContext[ContinuationInterceptor]!! as DelayController).pauseDispatcher(block)", imports={"kotlin.coroutines.ContinuationInterceptor"}), level=DeprecationLevel.ERROR)
    @ExperimentalCoroutinesApi
    @Nullable
    public static final Object pauseDispatcher(@NotNull TestCoroutineScope $this$pauseDispatcher, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block, @NotNull Continuation<? super Unit> $completion) {
        Object object = TestCoroutineScopeKt.getDelayControllerForPausing($this$pauseDispatcher).pauseDispatcher(block, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Deprecated(message="The test coroutine scope isn't able to pause its dispatchers in the general case. Only `TestCoroutineDispatcher` supports pausing; pause it directly, or use a dispatcher that is always \"paused\", like `StandardTestDispatcher`.", replaceWith=@ReplaceWith(expression="(this.coroutineContext[ContinuationInterceptor]!! as DelayController).pauseDispatcher()", imports={"kotlin.coroutines.ContinuationInterceptor"}), level=DeprecationLevel.ERROR)
    @ExperimentalCoroutinesApi
    public static final void pauseDispatcher(@NotNull TestCoroutineScope $this$pauseDispatcher) {
        TestCoroutineScopeKt.getDelayControllerForPausing($this$pauseDispatcher).pauseDispatcher();
    }

    @Deprecated(message="The test coroutine scope isn't able to pause its dispatchers in the general case. Only `TestCoroutineDispatcher` supports pausing; pause it directly, or use a dispatcher that is always \"paused\", like `StandardTestDispatcher`.", replaceWith=@ReplaceWith(expression="(this.coroutineContext[ContinuationInterceptor]!! as DelayController).resumeDispatcher()", imports={"kotlin.coroutines.ContinuationInterceptor"}), level=DeprecationLevel.ERROR)
    @ExperimentalCoroutinesApi
    public static final void resumeDispatcher(@NotNull TestCoroutineScope $this$resumeDispatcher) {
        TestCoroutineScopeKt.getDelayControllerForPausing($this$resumeDispatcher).resumeDispatcher();
    }

    @NotNull
    public static final List<Throwable> getUncaughtExceptions(@NotNull TestCoroutineScope $this$uncaughtExceptions) {
        Object e2 = $this$uncaughtExceptions.getCoroutineContext().get(CoroutineExceptionHandler.Key);
        Object object = e2 instanceof UncaughtExceptionCaptor ? (UncaughtExceptionCaptor)e2 : null;
        if (object == null || (object = object.getUncaughtExceptions()) == null) {
            object = CollectionsKt.emptyList();
        }
        return object;
    }

    @Deprecated(message="This list is only populated if `UncaughtExceptionCaptor` is in the test context, and so can be easily misused. It is only present for backward compatibility and will be removed in the subsequent releases. If you need to check the list of exceptions, please consider creating your own `CoroutineExceptionHandler`.", level=DeprecationLevel.ERROR)
    public static /* synthetic */ void getUncaughtExceptions$annotations(TestCoroutineScope testCoroutineScope) {
    }

    private static final DelayController getDelayControllerForPausing(TestCoroutineScope $this$delayControllerForPausing) {
        CoroutineContext $this$delayController$iv = $this$delayControllerForPausing.getCoroutineContext();
        boolean $i$f$getDelayController = false;
        ContinuationInterceptor handler$iv = (ContinuationInterceptor)$this$delayController$iv.get(ContinuationInterceptor.Key);
        DelayController delayController = handler$iv instanceof DelayController ? (DelayController)((Object)handler$iv) : null;
        if (delayController == null) {
            throw new IllegalStateException("This scope isn't able to pause its dispatchers");
        }
        return delayController;
    }
}

