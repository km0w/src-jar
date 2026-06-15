/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.test.RunningInRunTest;
import kotlinx.coroutines.test.TestBodyCoroutine;
import kotlinx.coroutines.test.TestBuildersJvmKt;
import kotlinx.coroutines.test.TestBuildersKt;
import kotlinx.coroutines.test.TestBuildersKt__TestBuildersDeprecatedKt;
import kotlinx.coroutines.test.TestCoroutineDispatcher;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.TestCoroutineScope;
import kotlinx.coroutines.test.TestCoroutineScopeKt;
import kotlinx.coroutines.test.TestScope;
import kotlinx.coroutines.test.TestScopeImpl;
import kotlinx.coroutines.test.TestScopeKt;
import kotlinx.coroutines.test.UncompletedCoroutinesError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=5, xi=48, d1={"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a@\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032'\u0010\u0004\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u00a2\u0006\u0002\b\tH\u0007\u00a2\u0006\u0002\u0010\n\u001a@\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032'\u0010\u0004\u001a#\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u00a2\u0006\u0002\b\tH\u0007\u00a2\u0006\u0002\u0010\n\u001aJ\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2'\u0010\u0004\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u00a2\u0006\u0002\b\tH\u0007\u00a2\u0006\u0002\u0010\u0010\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00112'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u00a2\u0006\u0002\b\tH\u0007\u00a2\u0006\u0002\u0010\u0013\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00062'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u00a2\u0006\u0002\b\tH\u0007\u00a2\u0006\u0002\u0010\u0014\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\f2'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u00a2\u0006\u0002\b\tH\u0007\u00a2\u0006\u0002\u0010\u0015\u001aH\u0010\u0016\u001a\u00060\u0001j\u0002`\u0017*\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f2'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u00a2\u0006\u0002\b\tH\u0007\u00a2\u0006\u0002\u0010\u0018\u00a8\u0006\u0019"}, d2={"runBlockingTest", "", "context", "Lkotlin/coroutines/CoroutineContext;", "testBody", "Lkotlin/Function2;", "Lkotlinx/coroutines/test/TestCoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "runBlockingTestOnTestScope", "Lkotlinx/coroutines/test/TestScope;", "runTestWithLegacyScope", "dispatchTimeoutMs", "", "(Lkotlin/coroutines/CoroutineContext;JLkotlin/jvm/functions/Function2;)V", "Lkotlinx/coroutines/test/TestCoroutineDispatcher;", "block", "(Lkotlinx/coroutines/test/TestCoroutineDispatcher;Lkotlin/jvm/functions/Function2;)V", "(Lkotlinx/coroutines/test/TestCoroutineScope;Lkotlin/jvm/functions/Function2;)V", "(Lkotlinx/coroutines/test/TestScope;Lkotlin/jvm/functions/Function2;)V", "runTest", "Lkotlinx/coroutines/test/TestResult;", "(Lkotlinx/coroutines/test/TestCoroutineScope;JLkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-test"}, xs="kotlinx/coroutines/test/TestBuildersKt")
final class TestBuildersKt__TestBuildersDeprecatedKt {
    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers. Please see the migration guide for details: https://github.com/Kotlin/kotlinx.coroutines/blob/master/kotlinx-coroutines-test/MIGRATION.md", level=DeprecationLevel.WARNING)
    public static final void runBlockingTest(@NotNull CoroutineContext context, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestCoroutineScope scope = TestCoroutineScopeKt.createTestCoroutineScope(new TestCoroutineDispatcher(null, 1, null).plus(SupervisorKt.SupervisorJob$default(null, 1, null)).plus(context));
        TestCoroutineScheduler scheduler = scope.getTestScheduler();
        Deferred deferred2 = BuildersKt.async$default(scope, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(testBody, scope, null){
            int label;
            final /* synthetic */ Function2<TestCoroutineScope, Continuation<? super Unit>, Object> $testBody;
            final /* synthetic */ TestCoroutineScope $scope;
            {
                this.$testBody = $testBody;
                this.$scope = $scope;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        this.label = 1;
                        Object object3 = this.$testBody.invoke(this.$scope, this);
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure($result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 3, null);
        scheduler.advanceUntilIdle();
        Throwable throwable = deferred2.getCompletionExceptionOrNull();
        if (throwable != null) {
            Throwable it = throwable;
            boolean bl = false;
            throw it;
        }
        scope.cleanupTestCoroutines();
    }

    public static /* synthetic */ void runBlockingTest$default(CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        TestBuildersKt.runBlockingTest(coroutineContext, (Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)function2);
    }

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers.", level=DeprecationLevel.WARNING)
    public static final void runBlockingTestOnTestScope(@NotNull CoroutineContext context, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        Throwable throwable;
        CoroutineContext completeContext = new TestCoroutineDispatcher(null, 1, null).plus(SupervisorKt.SupervisorJob$default(null, 1, null)).plus(context);
        Set<Job> startJobs = TestCoroutineScopeKt.activeJobs(completeContext);
        TestScopeImpl scope = TestScopeKt.asSpecificImplementation(TestScopeKt.TestScope(completeContext));
        scope.enter();
        scope.start(CoroutineStart.UNDISPATCHED, scope, (Function2)new Function2<TestScopeImpl, Continuation<? super Unit>, Object>(testBody, scope, null){
            int label;
            final /* synthetic */ Function2<TestScope, Continuation<? super Unit>, Object> $testBody;
            final /* synthetic */ TestScopeImpl $scope;
            {
                this.$testBody = $testBody;
                this.$scope = $scope;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        this.label = 1;
                        Object object3 = this.$testBody.invoke(this.$scope, this);
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure($result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            @Nullable
            public final Object invoke(@NotNull TestScopeImpl p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        });
        scope.getTestScheduler().advanceUntilIdle();
        try {
            throwable = scope.getCompletionExceptionOrNull();
        }
        catch (IllegalStateException e2) {
            throwable = null;
        }
        Throwable throwable2 = throwable;
        CoroutineScopeKt.cancel$default(scope.getBackgroundScope(), null, 1, null);
        scope.getTestScheduler().advanceUntilIdleOr$kotlinx_coroutines_test(runBlockingTestOnTestScope.2.INSTANCE);
        if (throwable2 != null) {
            List<Throwable> list;
            Throwable it = throwable2;
            boolean bl = false;
            try {
                list = scope.legacyLeave();
            }
            catch (UncompletedCoroutinesError e3) {
                list = CollectionsKt.emptyList();
            }
            List<Throwable> exceptions2 = list;
            TestBuildersKt.throwAll(it, exceptions2);
            return;
        }
        TestBuildersKt.throwAll(null, scope.legacyLeave());
        Set<Job> jobs = SetsKt.minus(TestCoroutineScopeKt.activeJobs(completeContext), (Iterable)startJobs);
        if (!((Collection)jobs).isEmpty()) {
            throw new UncompletedCoroutinesError("Some jobs were not completed at the end of the test: " + jobs);
        }
    }

    public static /* synthetic */ void runBlockingTestOnTestScope$default(CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        TestBuildersKt.runBlockingTestOnTestScope(coroutineContext, function2);
    }

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers. Please see the migration guide for details: https://github.com/Kotlin/kotlinx.coroutines/blob/master/kotlinx-coroutines-test/MIGRATION.md", level=DeprecationLevel.WARNING)
    public static final void runBlockingTest(@NotNull TestCoroutineScope $this$runBlockingTest, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        TestBuildersKt.runBlockingTest($this$runBlockingTest.getCoroutineContext(), block);
    }

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers.", level=DeprecationLevel.WARNING)
    public static final void runBlockingTest(@NotNull TestScope $this$runBlockingTest, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        TestBuildersKt.runBlockingTestOnTestScope($this$runBlockingTest.getCoroutineContext(), block);
    }

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers. Please see the migration guide for details: https://github.com/Kotlin/kotlinx.coroutines/blob/master/kotlinx-coroutines-test/MIGRATION.md", level=DeprecationLevel.WARNING)
    public static final void runBlockingTest(@NotNull TestCoroutineDispatcher $this$runBlockingTest, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        TestBuildersKt.runBlockingTest((CoroutineContext)$this$runBlockingTest, block);
    }

    @Deprecated(message="Use `runTest` instead.", level=DeprecationLevel.WARNING)
    @ExperimentalCoroutinesApi
    public static final void runTestWithLegacyScope(@NotNull CoroutineContext context, long dispatchTimeoutMs, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        if (context.get(RunningInRunTest.INSTANCE) != null) {
            throw new IllegalStateException("Calls to `runTest` can't be nested. Please read the docs on `TestResult` for details.");
        }
        TestBodyCoroutine testScope = new TestBodyCoroutine(TestCoroutineScopeKt.createTestCoroutineScope(context.plus(RunningInRunTest.INSTANCE)));
        TestBuildersJvmKt.createTestResult((Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(testScope, dispatchTimeoutMs, testBody, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ TestBodyCoroutine $testScope;
            final /* synthetic */ long $dispatchTimeoutMs;
            final /* synthetic */ Function2<TestCoroutineScope, Continuation<? super Unit>, Object> $testBody;
            {
                this.$testScope = $testScope;
                this.$dispatchTimeoutMs = $dispatchTimeoutMs;
                this.$testBody = $testBody;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var2_3;
                        ResultKt.throwOnFailure(object);
                        CoroutineScope $this$createTestResult = (CoroutineScope)this.L$0;
                        this.label = 1;
                        Object object3 = TestBuildersKt.runTestCoroutineLegacy-SYHnMyU((CoroutineScope)var2_3, (AbstractCoroutine)this.$testScope, DurationKt.toDuration(this.$dispatchTimeoutMs, DurationUnit.MILLISECONDS), runTestWithLegacyScope.1.INSTANCE, this.$testBody, (Function0<? extends List<? extends Throwable>>)new Function0<List<? extends Throwable>>(this.$testScope){
                            final /* synthetic */ TestBodyCoroutine $testScope;
                            {
                                this.$testScope = $testScope;
                                super(0);
                            }

                            @NotNull
                            public final List<Throwable> invoke() {
                                List<Throwable> list;
                                try {
                                    this.$testScope.cleanup();
                                    list = CollectionsKt.emptyList();
                                }
                                catch (UncompletedCoroutinesError e2) {
                                    throw e2;
                                }
                                catch (Throwable e3) {
                                    list = CollectionsKt.listOf(e3);
                                }
                                return list;
                            }
                        }, this);
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure($result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    public static /* synthetic */ void runTestWithLegacyScope$default(CoroutineContext coroutineContext, long l, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((n & 2) != 0) {
            l = 60000L;
        }
        TestBuildersKt.runTestWithLegacyScope(coroutineContext, l, function2);
    }

    @Deprecated(message="Use `TestScope.runTest` instead.", level=DeprecationLevel.WARNING)
    @ExperimentalCoroutinesApi
    public static final void runTest(@NotNull TestCoroutineScope $this$runTest, long dispatchTimeoutMs, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        TestBuildersKt.runTestWithLegacyScope($this$runTest.getCoroutineContext(), dispatchTimeoutMs, block);
    }

    public static /* synthetic */ void runTest$default(TestCoroutineScope testCoroutineScope, long l, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            l = 60000L;
        }
        TestBuildersKt.runTest(testCoroutineScope, l, function2);
    }
}

