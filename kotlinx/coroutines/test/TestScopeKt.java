/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.TimeSource;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.test.TestCoroutineDispatchersKt;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.TestDispatcher;
import kotlinx.coroutines.test.TestScope;
import kotlinx.coroutines.test.TestScopeImpl;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000<\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u001a\u0014\u0010\u0017\u001a\u00020\u0018*\u00020\n2\u0006\u0010\u0019\u001a\u00020\tH\u0007\u001a\u001e\u0010\u0017\u001a\u00020\u0018*\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001c\u0010\u001d\u001a\f\u0010\u001e\u001a\u00020\u0018*\u00020\nH\u0007\u001a\f\u0010\u001f\u001a\u00020 *\u00020\nH\u0000\u001a\f\u0010!\u001a\u00020\u0018*\u00020\nH\u0007\u001a\f\u0010\"\u001a\u00020\u0016*\u00020\u0016H\u0000\"$\u0010\u0000\u001a\u00020\u00018\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\"\u001e\u0010\b\u001a\u00020\t*\u00020\n8FX\u0087\u0004\u00a2\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u001e\u0010\u000f\u001a\u00020\u0010*\u00020\n8FX\u0087\u0004\u00a2\u0006\f\u0012\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006#"}, d2={"catchNonTestRelatedExceptions", "", "getCatchNonTestRelatedExceptions$annotations", "()V", "getCatchNonTestRelatedExceptions", "()Z", "setCatchNonTestRelatedExceptions", "(Z)V", "currentTime", "", "Lkotlinx/coroutines/test/TestScope;", "getCurrentTime$annotations", "(Lkotlinx/coroutines/test/TestScope;)V", "getCurrentTime", "(Lkotlinx/coroutines/test/TestScope;)J", "testTimeSource", "Lkotlin/time/TimeSource$WithComparableMarks;", "getTestTimeSource$annotations", "getTestTimeSource", "(Lkotlinx/coroutines/test/TestScope;)Lkotlin/time/TimeSource$WithComparableMarks;", "TestScope", "context", "Lkotlin/coroutines/CoroutineContext;", "advanceTimeBy", "", "delayTimeMillis", "delayTime", "Lkotlin/time/Duration;", "advanceTimeBy-HG0u8IE", "(Lkotlinx/coroutines/test/TestScope;J)V", "advanceUntilIdle", "asSpecificImplementation", "Lkotlinx/coroutines/test/TestScopeImpl;", "runCurrent", "withDelaySkipping", "kotlinx-coroutines-test"})
@SourceDebugExtension(value={"SMAP\nTestScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestScope.kt\nkotlinx/coroutines/test/TestScopeKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,331:1\n44#2,4:332\n1#3:336\n*S KotlinDebug\n*F\n+ 1 TestScope.kt\nkotlinx/coroutines/test/TestScopeKt\n*L\n166#1:332,4\n*E\n"})
public final class TestScopeKt {
    private static boolean catchNonTestRelatedExceptions = true;

    public static final long getCurrentTime(@NotNull TestScope $this$currentTime) {
        return $this$currentTime.getTestScheduler().getCurrentTime();
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void getCurrentTime$annotations(TestScope testScope) {
    }

    @ExperimentalCoroutinesApi
    public static final void advanceUntilIdle(@NotNull TestScope $this$advanceUntilIdle) {
        $this$advanceUntilIdle.getTestScheduler().advanceUntilIdle();
    }

    @ExperimentalCoroutinesApi
    public static final void runCurrent(@NotNull TestScope $this$runCurrent) {
        $this$runCurrent.getTestScheduler().runCurrent();
    }

    @ExperimentalCoroutinesApi
    public static final void advanceTimeBy(@NotNull TestScope $this$advanceTimeBy, long delayTimeMillis) {
        $this$advanceTimeBy.getTestScheduler().advanceTimeBy(delayTimeMillis);
    }

    @ExperimentalCoroutinesApi
    public static final void advanceTimeBy-HG0u8IE(@NotNull TestScope $this$advanceTimeBy_u2dHG0u8IE, long delayTime) {
        $this$advanceTimeBy_u2dHG0u8IE.getTestScheduler().advanceTimeBy-LRDsOJo(delayTime);
    }

    @NotNull
    public static final TimeSource.WithComparableMarks getTestTimeSource(@NotNull TestScope $this$testTimeSource) {
        return $this$testTimeSource.getTestScheduler().getTimeSource();
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void getTestTimeSource$annotations(TestScope testScope) {
    }

    @NotNull
    public static final TestScope TestScope(@NotNull CoroutineContext context) {
        TestScopeImpl testScopeImpl;
        CoroutineContext ctxWithDispatcher = TestScopeKt.withDelaySkipping(context);
        Ref.ObjectRef scope = new Ref.ObjectRef();
        if ((CoroutineExceptionHandler)ctxWithDispatcher.get(CoroutineExceptionHandler.Key) != null) {
            throw new IllegalArgumentException("A CoroutineExceptionHandler was passed to TestScope. Please pass it as an argument to a `launch` or `async` block on an already-created scope if uncaught exceptions require special treatment.");
        }
        boolean $i$f$CoroutineExceptionHandler = false;
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        CoroutineExceptionHandler exceptionHandler = new CoroutineExceptionHandler(key, scope){
            final /* synthetic */ Ref.ObjectRef $scope$inlined;
            {
                this.$scope$inlined = objectRef;
                super($super_call_param$1);
            }

            public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
                Throwable exception2 = exception;
                boolean bl = false;
                T t = this.$scope$inlined.element;
                Intrinsics.checkNotNull(t);
                ((TestScopeImpl)t).reportException(exception2);
            }
        };
        TestScopeImpl it = testScopeImpl = new TestScopeImpl(ctxWithDispatcher.plus(exceptionHandler));
        boolean bl = false;
        scope.element = it;
        return testScopeImpl;
    }

    public static /* synthetic */ TestScope TestScope$default(CoroutineContext coroutineContext, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return TestScopeKt.TestScope(coroutineContext);
    }

    @NotNull
    public static final CoroutineContext withDelaySkipping(@NotNull CoroutineContext $this$withDelaySkipping) {
        TestDispatcher testDispatcher;
        ContinuationInterceptor dispatcher = (ContinuationInterceptor)$this$withDelaySkipping.get(ContinuationInterceptor.Key);
        if (dispatcher instanceof TestDispatcher) {
            TestCoroutineScheduler ctxScheduler = (TestCoroutineScheduler)$this$withDelaySkipping.get(TestCoroutineScheduler.Key);
            if (ctxScheduler != null && !(((TestDispatcher)dispatcher).getScheduler() == ctxScheduler)) {
                boolean bl = false;
                String string = "Both a TestCoroutineScheduler " + ctxScheduler + " and TestDispatcher " + dispatcher + " linked to another scheduler were passed.";
                throw new IllegalArgumentException(string.toString());
            }
            testDispatcher = (TestDispatcher)dispatcher;
        } else if (dispatcher == null) {
            testDispatcher = TestCoroutineDispatchersKt.StandardTestDispatcher$default((TestCoroutineScheduler)$this$withDelaySkipping.get(TestCoroutineScheduler.Key), null, 2, null);
        } else {
            throw new IllegalArgumentException("Dispatcher must implement TestDispatcher: " + dispatcher);
        }
        TestDispatcher dispatcher2 = testDispatcher;
        return $this$withDelaySkipping.plus(dispatcher2).plus(dispatcher2.getScheduler());
    }

    @NotNull
    public static final TestScopeImpl asSpecificImplementation(@NotNull TestScope $this$asSpecificImplementation) {
        if (!($this$asSpecificImplementation instanceof TestScopeImpl)) {
            throw new NoWhenBranchMatchedException();
        }
        return (TestScopeImpl)$this$asSpecificImplementation;
    }

    public static final boolean getCatchNonTestRelatedExceptions() {
        return catchNonTestRelatedExceptions;
    }

    public static final void setCatchNonTestRelatedExceptions(boolean bl) {
        catchNonTestRelatedExceptions = bl;
    }

    @PublishedApi
    public static /* synthetic */ void getCatchNonTestRelatedExceptions$annotations() {
    }
}

