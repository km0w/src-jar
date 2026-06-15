/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.selects.OnTimeoutKt;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.test.RunningInRunTest;
import kotlinx.coroutines.test.TestBuildersJvmKt;
import kotlinx.coroutines.test.TestBuildersKt;
import kotlinx.coroutines.test.TestBuildersKt__TestBuildersKt;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.TestScope;
import kotlinx.coroutines.test.TestScopeImpl;
import kotlinx.coroutines.test.TestScopeKt;
import kotlinx.coroutines.test.UncompletedCoroutinesError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=5, xi=48, d1={"\u0000~\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001af\u0010\u0006\u001a\u00060\u0007j\u0002`\b\"\u000e\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u0002H\t2\u0006\u0010\r\u001a\u00020\u00042\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u0002H\t\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u00a2\u0006\u0002\b\u00112\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00140\u0013H\u0082\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001aL\u0010\u0017\u001a\u00060\u000bj\u0002`\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00012'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d\u00a2\u0006\u0002\b\u0011H\u0007\u00a2\u0006\u0002\u0010!\u001aQ\u0010\u0017\u001a\u00060\u000bj\u0002`\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\"\u001a\u00020\u00042'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d\u00a2\u0006\u0002\b\u0011\u00f8\u0001\u0000\u00a2\u0006\u0004\b#\u0010!\u001a=\u0010$\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020 2\u0006\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u0002H\t0\u000f2\u0006\u0010(\u001a\u0002H\tH\u0002\u00a2\u0006\u0004\b)\u0010*\u001a \u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u00102\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014H\u0000\u001aF\u0010\u0017\u001a\u00060\u000bj\u0002`\u0018*\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00012'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d\u00a2\u0006\u0002\b\u0011H\u0007\u00a2\u0006\u0002\u0010.\u001aK\u0010\u0017\u001a\u00060\u000bj\u0002`\u0018*\u00020\u001e2\b\b\u0002\u0010\"\u001a\u00020\u00042'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d\u00a2\u0006\u0002\b\u0011\u00f8\u0001\u0000\u00a2\u0006\u0004\b#\u0010.\u001a\u008f\u0001\u0010/\u001a\u00020\u000b\"\u000e\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00020\u000b0\n*\u0002002\u0006\u0010\f\u001a\u0002H\t2\u0006\u0010\r\u001a\u00020\u00042\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u0002H\t\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u00a2\u0006\u0002\b\u00112'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u0002H\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d\u00a2\u0006\u0002\b\u00112\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00140\u0013H\u0081@\u00f8\u0001\u0000\u00a2\u0006\u0004\b1\u00102\u001aZ\u00103\u001a\u00060\u000bj\u0002`\u0018*\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00012'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d\u00a2\u0006\u0002\b\u00112\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010 H\u0007\u00a2\u0006\u0004\b7\u00108\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00069"}, d2={"DEFAULT_DISPATCH_TIMEOUT_MS", "", "DEFAULT_TIMEOUT", "Lkotlin/Result;", "Lkotlin/time/Duration;", "Ljava/lang/Object;", "handleTimeout", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "", "coroutine", "dispatchTimeout", "tryGetCompletionCause", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "cleanup", "Lkotlin/Function0;", "", "handleTimeout-dWUq8MI$TestBuildersKt__TestBuildersKt", "(Lkotlinx/coroutines/AbstractCoroutine;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/AssertionError;", "runTest", "Lkotlinx/coroutines/test/TestResult;", "context", "Lkotlin/coroutines/CoroutineContext;", "dispatchTimeoutMs", "testBody", "Lkotlin/Function2;", "Lkotlinx/coroutines/test/TestScope;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/coroutines/CoroutineContext;JLkotlin/jvm/functions/Function2;)V", "timeout", "runTest-8Mi8wO0", "systemProperty", "name", "", "parse", "default", "systemProperty$TestBuildersKt__TestBuildersKt", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object;", "throwAll", "head", "other", "(Lkotlinx/coroutines/test/TestScope;JLkotlin/jvm/functions/Function2;)V", "runTestCoroutineLegacy", "Lkotlinx/coroutines/CoroutineScope;", "runTestCoroutineLegacy-SYHnMyU", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/AbstractCoroutine;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runTestLegacy", "marker", "", "unused2", "runTest$default", "(Lkotlinx/coroutines/test/TestScope;JLkotlin/jvm/functions/Function2;ILjava/lang/Object;)V", "kotlinx-coroutines-test"}, xs="kotlinx/coroutines/test/TestBuildersKt")
@SourceDebugExtension(value={"SMAP\nTestBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestBuilders.kt\nkotlinx/coroutines/test/TestBuildersKt__TestBuildersKt\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,606:1\n51#2,8:607\n1#3:615\n1855#4,2:616\n1855#4,2:618\n1855#4,2:620\n*S KotlinDebug\n*F\n+ 1 TestBuilders.kt\nkotlinx/coroutines/test/TestBuildersKt__TestBuildersKt\n*L\n505#1:607,8\n563#1:616,2\n569#1:618,2\n574#1:620,2\n*E\n"})
final class TestBuildersKt__TestBuildersKt {
    @NotNull
    private static final Object DEFAULT_TIMEOUT;

    public static final void runTest-8Mi8wO0(@NotNull CoroutineContext context, long timeout2, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        if (!(context.get(RunningInRunTest.INSTANCE) == null)) {
            boolean bl = false;
            String string = "Calls to `runTest` can't be nested. Please read the docs on `TestResult` for details.";
            throw new IllegalStateException(string.toString());
        }
        TestBuildersKt.runTest-8Mi8wO0(TestScopeKt.TestScope(context.plus(RunningInRunTest.INSTANCE)), timeout2, testBody);
    }

    public static /* synthetic */ void runTest-8Mi8wO0$default(CoroutineContext coroutineContext, long l, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((n & 2) != 0) {
            Object object2 = DEFAULT_TIMEOUT;
            ResultKt.throwOnFailure(object2);
            l = ((Duration)object2).unbox-impl();
        }
        TestBuildersKt.runTest-8Mi8wO0(coroutineContext, l, (Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object>)function2);
    }

    @Deprecated(message="Define a total timeout for the whole test instead of using dispatchTimeoutMs. Warning: the proposed replacement is not identical as it uses 'dispatchTimeoutMs' as the timeout for the whole test!", replaceWith=@ReplaceWith(expression="runTest(context, timeout = dispatchTimeoutMs.milliseconds, testBody)", imports={"kotlin.time.Duration.Companion.milliseconds"}), level=DeprecationLevel.WARNING)
    public static final void runTest(@NotNull CoroutineContext context, long dispatchTimeoutMs, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        if (context.get(RunningInRunTest.INSTANCE) != null) {
            throw new IllegalStateException("Calls to `runTest` can't be nested. Please read the docs on `TestResult` for details.");
        }
        TestBuildersKt.runTest(TestScopeKt.TestScope(context.plus(RunningInRunTest.INSTANCE)), dispatchTimeoutMs, testBody);
    }

    public static /* synthetic */ void runTest$default(CoroutineContext coroutineContext, long l, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        TestBuildersKt.runTest(coroutineContext, l, (Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object>)function2);
    }

    public static final void runTest-8Mi8wO0(@NotNull TestScope $this$runTest_u2d8Mi8wO0, long timeout2, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestScopeImpl scope = TestScopeKt.asSpecificImplementation($this$runTest_u2d8Mi8wO0);
        boolean bl = false;
        scope.enter();
        TestBuildersJvmKt.createTestResult((Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(scope, timeout2, $this$runTest_u2d8Mi8wO0, testBody, null){
            Object L$1;
            Object L$2;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ TestScopeImpl $scope;
            final /* synthetic */ long $timeout;
            final /* synthetic */ TestScope $this_runTest;
            final /* synthetic */ Function2<TestScope, Continuation<? super Unit>, Object> $testBody;
            {
                this.$scope = $scope;
                this.$timeout = $timeout;
                this.$this_runTest = $receiver;
                this.$testBody = $testBody;
                super(2, $completion);
            }

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$createTestResult = (CoroutineScope)this.L$0;
                        this.$scope.start(CoroutineStart.UNDISPATCHED, this.$scope, (Function2)new Function2<TestScopeImpl, Continuation<? super Unit>, Object>(this.$testBody, null){
                            int label;
                            private /* synthetic */ Object L$0;
                            final /* synthetic */ Function2<TestScope, Continuation<? super Unit>, Object> $testBody;
                            {
                                this.$testBody = $testBody;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object var1_1) {
                                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure(var1_1);
                                        $this$start = (TestScopeImpl)this.L$0;
                                        this.L$0 = $this$start;
                                        this.label = 1;
                                        v0 = YieldKt.yield(this);
                                        if (v0 == var3_2) {
                                            return var3_2;
                                        }
                                        ** GOTO lbl16
                                    }
                                    case 1: {
                                        $this$start = (TestScopeImpl)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v0 = $result;
lbl16:
                                        // 2 sources

                                        this.L$0 = null;
                                        this.label = 2;
                                        v1 = this.$testBody.invoke($this$start, this);
                                        if (v1 == var3_2) {
                                            return var3_2;
                                        }
                                        ** GOTO lbl25
                                    }
                                    case 2: {
                                        ResultKt.throwOnFailure($result);
                                        v1 = $result;
lbl25:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @NotNull
                            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                                Function2<TestScopeImpl, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                function2.L$0 = value;
                                return (Continuation)((Object)function2);
                            }

                            @Nullable
                            public final Object invoke(@NotNull TestScopeImpl p1, @Nullable Continuation<? super Unit> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        });
                        timeoutError = new Ref.ObjectRef<Throwable>();
                        cancellationException = new Ref.ObjectRef<CancellationException>();
                        workRunner = BuildersKt.launch$default($this$createTestResult, new CoroutineName("kotlinx.coroutines.test runner"), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$this_runTest, null){
                            int label;
                            private /* synthetic */ Object L$0;
                            final /* synthetic */ TestScope $this_runTest;
                            {
                                this.$this_runTest = $receiver;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object var1_1) {
                                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                block0 : switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure(var1_1);
                                        $this$launch = (CoroutineScope)this.L$0;
lbl7:
                                        // 4 sources

                                        while (true) {
                                            executedSomething = this.$this_runTest.getTestScheduler().tryRunNextTaskUnless$kotlinx_coroutines_test(new Function0<Boolean>($this$launch){
                                                final /* synthetic */ CoroutineScope $$this$launch;
                                                {
                                                    this.$$this$launch = $$this$launch;
                                                    super(0);
                                                }

                                                @NotNull
                                                public final Boolean invoke() {
                                                    return !CoroutineScopeKt.isActive(this.$$this$launch);
                                                }
                                            });
                                            if (!executedSomething) break block0;
                                            this.L$0 = $this$launch;
                                            this.label = 1;
                                            v0 = YieldKt.yield(this);
                                            if (v0 != var4_2) ** GOTO lbl7
                                            return var4_2;
                                        }
                                    }
                                    case 1: {
                                        $this$launch = (CoroutineScope)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v0 = $result;
                                        ** GOTO lbl7
                                    }
                                }
                                this.L$0 = $this$launch;
                                this.label = 2;
                                v1 = this.$this_runTest.getTestScheduler().receiveDispatchEvent$kotlinx_coroutines_test(this);
                                if (v1 == var4_2) {
                                    return var4_2;
                                }
                                ** GOTO lbl30
                                {
                                    case 2: {
                                        $this$launch = (CoroutineScope)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v1 = $result;
lbl30:
                                        // 2 sources

                                        ** continue;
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
                        }, 2, null);
                        this.L$0 = timeoutError;
                        this.L$1 = cancellationException;
                        this.L$2 = workRunner;
                        this.label = 1;
                        v0 = TimeoutKt.withTimeout-KLykuaI(this.$timeout, (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$scope, workRunner, this.$timeout, timeoutError, cancellationException, null){
                            int label;
                            private /* synthetic */ Object L$0;
                            final /* synthetic */ TestScopeImpl $scope;
                            final /* synthetic */ Job $workRunner;
                            final /* synthetic */ long $timeout;
                            final /* synthetic */ Ref.ObjectRef<Throwable> $timeoutError;
                            final /* synthetic */ Ref.ObjectRef<CancellationException> $cancellationException;
                            {
                                this.$scope = $scope;
                                this.$workRunner = $workRunner;
                                this.$timeout = $timeout;
                                this.$timeoutError = $timeoutError;
                                this.$cancellationException = $cancellationException;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object var1_1) {
                                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure(var1_1);
                                        $this$withTimeout = (CoroutineScope)this.L$0;
                                        Job.DefaultImpls.invokeOnCompletion$default(JobKt.getJob($this$withTimeout.getCoroutineContext()), true, false, new Function1<Throwable, Unit>(this.$scope, this.$timeout, this.$timeoutError, this.$cancellationException){
                                            final /* synthetic */ TestScopeImpl $scope;
                                            final /* synthetic */ long $timeout;
                                            final /* synthetic */ Ref.ObjectRef<Throwable> $timeoutError;
                                            final /* synthetic */ Ref.ObjectRef<CancellationException> $cancellationException;
                                            {
                                                this.$scope = $scope;
                                                this.$timeout = $timeout;
                                                this.$timeoutError = $timeoutError;
                                                this.$cancellationException = $cancellationException;
                                                super(1);
                                            }

                                            public final void invoke(@Nullable Throwable exception) {
                                                if (exception instanceof TimeoutCancellationException) {
                                                    TestBuildersJvmKt.dumpCoroutines();
                                                    List<Job> activeChildren2 = SequencesKt.toList(SequencesKt.filter(this.$scope.getChildren(), runTest.2.activeChildren.1.INSTANCE));
                                                    Throwable completionCause = this.$scope.isCancelled() ? this.$scope.tryGetCompletionCause() : null;
                                                    String message = "After waiting for " + Duration.toString-impl(this.$timeout);
                                                    if (completionCause == null) {
                                                        message = message + ", the test coroutine is not completing";
                                                    }
                                                    if (!((Collection)activeChildren2).isEmpty()) {
                                                        message = message + ", there were active child jobs: " + activeChildren2;
                                                    }
                                                    if (completionCause != null && activeChildren2.isEmpty()) {
                                                        message = message + (this.$scope.isCompleted() ? ", the test coroutine completed" : ", the test coroutine was not completed");
                                                    }
                                                    this.$timeoutError.element = new UncompletedCoroutinesError(message);
                                                    this.$cancellationException.element = new CancellationException("The test timed out");
                                                    TestScopeImpl testScopeImpl = this.$scope;
                                                    Intrinsics.checkNotNull(testScopeImpl, "null cannot be cast to non-null type kotlinx.coroutines.Job");
                                                    Job job = testScopeImpl;
                                                    T t = this.$cancellationException.element;
                                                    Intrinsics.checkNotNull(t);
                                                    job.cancel((CancellationException)t);
                                                }
                                            }
                                        }, 2, null);
                                        this.label = 1;
                                        v0 = this.$scope.join(this);
                                        if (v0 == var3_2) {
                                            return var3_2;
                                        }
                                        ** GOTO lbl16
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure($result);
                                        v0 = $result;
lbl16:
                                        // 2 sources

                                        this.label = 2;
                                        v1 = JobKt.cancelAndJoin(this.$workRunner, this);
                                        if (v1 == var3_2) {
                                            return var3_2;
                                        }
                                        ** GOTO lbl24
                                    }
                                    case 2: {
                                        ResultKt.throwOnFailure($result);
                                        v1 = $result;
lbl24:
                                        // 2 sources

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
                        }, this);
                        ** if (v0 != var8_2) goto lbl19
lbl18:
                        // 1 sources

                        return var8_2;
lbl19:
                        // 1 sources

                        ** GOTO lbl28
                    }
                    case 1: {
                        workRunner = (Job)this.L$2;
                        cancellationException = (Ref.ObjectRef<CancellationException>)this.L$1;
                        timeoutError = (Ref.ObjectRef)this.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            v0 = $result;
                        }
                        catch (TimeoutCancellationException uncaughtExceptions) {
                            this.L$0 = timeoutError;
                            this.L$1 = cancellationException;
                            this.L$2 = workRunner;
                            this.label = 2;
                            v2 = this.$scope.join(this);
                            ** if (v2 != var8_2) goto lbl45
lbl44:
                            // 1 sources

                            return var8_2;
lbl45:
                            // 1 sources

                            ** GOTO lbl54
                        }
lbl28:
                        // 2 sources

                        CoroutineScopeKt.cancel$default(this.$this_runTest.getBackgroundScope(), null, 1, null);
                        this.$this_runTest.getTestScheduler().advanceUntilIdleOr$kotlinx_coroutines_test(runTest.2.3.INSTANCE);
                        uncaughtExceptions = this.$scope.leave();
                        v1 = (Throwable)timeoutError.element;
                        if (v1 == null) {
                            v1 = this.$scope.getCompletionExceptionOrNull();
                        }
                        TestBuildersKt.throwAll(v1, uncaughtExceptions);
                        ** GOTO lbl89
                    }
                    case 2: {
                        workRunner = (Job)this.L$2;
                        cancellationException = (Ref.ObjectRef)this.L$1;
                        timeoutError = (Ref.ObjectRef)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl54:
                        // 2 sources

                        if ((completion = this.$scope.getCompletionExceptionOrNull()) != null && completion != cancellationException.element) {
                            v3 = timeoutError.element;
                            Intrinsics.checkNotNull(v3);
                            ExceptionsKt.addSuppressed((Throwable)v3, completion);
                        }
                        this.L$0 = timeoutError;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        v4 = JobKt.cancelAndJoin(workRunner, this);
                        ** if (v4 != var8_2) goto lbl65
lbl64:
                        // 1 sources

                        return var8_2;
lbl65:
                        // 1 sources

                        ** GOTO lbl81
                    }
                    case 3: {
                        timeoutError = (Ref.ObjectRef<Throwable>)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v4 = $result;
                        {
                            catch (Throwable var6_10) {
                                CoroutineScopeKt.cancel$default(this.$this_runTest.getBackgroundScope(), null, 1, null);
                                this.$this_runTest.getTestScheduler().advanceUntilIdleOr$kotlinx_coroutines_test(runTest.2.3.INSTANCE);
                                uncaughtExceptions = this.$scope.leave();
                                v5 = (Throwable)timeoutError.element;
                                if (v5 == null) {
                                    v5 = this.$scope.getCompletionExceptionOrNull();
                                }
                                TestBuildersKt.throwAll(v5, uncaughtExceptions);
                                throw var6_10;
                            }
                        }
lbl81:
                        // 2 sources

                        CoroutineScopeKt.cancel$default(this.$this_runTest.getBackgroundScope(), null, 1, null);
                        this.$this_runTest.getTestScheduler().advanceUntilIdleOr$kotlinx_coroutines_test(runTest.2.3.INSTANCE);
                        uncaughtExceptions = this.$scope.leave();
                        v6 = (Throwable)timeoutError.element;
                        if (v6 == null) {
                            v6 = this.$scope.getCompletionExceptionOrNull();
                        }
                        TestBuildersKt.throwAll(v6, uncaughtExceptions);
lbl89:
                        // 2 sources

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

    public static /* synthetic */ void runTest-8Mi8wO0$default(TestScope testScope, long l, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            Object object2 = DEFAULT_TIMEOUT;
            ResultKt.throwOnFailure(object2);
            l = ((Duration)object2).unbox-impl();
        }
        TestBuildersKt.runTest-8Mi8wO0(testScope, l, (Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object>)function2);
    }

    @Deprecated(message="Define a total timeout for the whole test instead of using dispatchTimeoutMs. Warning: the proposed replacement is not identical as it uses 'dispatchTimeoutMs' as the timeout for the whole test!", replaceWith=@ReplaceWith(expression="this.runTest(timeout = dispatchTimeoutMs.milliseconds, testBody)", imports={"kotlin.time.Duration.Companion.milliseconds"}), level=DeprecationLevel.WARNING)
    public static final void runTest(@NotNull TestScope $this$runTest, long dispatchTimeoutMs, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestScopeImpl it = TestScopeKt.asSpecificImplementation($this$runTest);
        boolean bl = false;
        it.enter();
        TestBuildersJvmKt.createTestResult((Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(it, dispatchTimeoutMs, testBody, $this$runTest, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ TestScopeImpl $it;
            final /* synthetic */ long $dispatchTimeoutMs;
            final /* synthetic */ Function2<TestScope, Continuation<? super Unit>, Object> $testBody;
            final /* synthetic */ TestScope $this_runTest;
            {
                this.$it = $it;
                this.$dispatchTimeoutMs = $dispatchTimeoutMs;
                this.$testBody = $testBody;
                this.$this_runTest = $receiver;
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
                        CoroutineScope $this$createTestResult = (CoroutineScope)this.L$0;
                        this.label = 1;
                        Object object3 = TestBuildersKt.runTestCoroutineLegacy-SYHnMyU($this$createTestResult, (AbstractCoroutine)this.$it, DurationKt.toDuration(this.$dispatchTimeoutMs, DurationUnit.MILLISECONDS), runTest.3.1.INSTANCE, this.$testBody, (Function0<? extends List<? extends Throwable>>)new Function0<List<? extends Throwable>>(this.$this_runTest, this.$it){
                            final /* synthetic */ TestScope $this_runTest;
                            final /* synthetic */ TestScopeImpl $it;
                            {
                                this.$this_runTest = $receiver;
                                this.$it = $it;
                                super(0);
                            }

                            @NotNull
                            public final List<Throwable> invoke() {
                                CoroutineScopeKt.cancel$default(this.$this_runTest.getBackgroundScope(), null, 1, null);
                                this.$this_runTest.getTestScheduler().advanceUntilIdleOr$kotlinx_coroutines_test(runTest.3.1.INSTANCE);
                                return this.$it.legacyLeave();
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Deprecated(message="Used for support of legacy behavior")
    @Nullable
    public static final <T extends AbstractCoroutine<? super Unit>> Object runTestCoroutineLegacy-SYHnMyU(@NotNull CoroutineScope var0, @NotNull T var1_1, long var2_2, @NotNull Function1<? super T, ? extends Throwable> var4_3, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> var5_4, @NotNull Function0<? extends List<? extends Throwable>> var6_5, @NotNull Continuation<? super Unit> var7_6) {
        if (!(var7_6 instanceof runTestCoroutineLegacy.1)) ** GOTO lbl-1000
        var18_7 = var7_6;
        if ((var18_7.label & -2147483648) != 0) {
            var18_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super runTestCoroutineLegacy.1>)var7_6){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                long J$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TestBuildersKt.runTestCoroutineLegacy-SYHnMyU(null, null, 0L, null, null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var19_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                v0 = coroutine.getCoroutineContext().get(TestCoroutineScheduler.Key);
                Intrinsics.checkNotNull(v0);
                scheduler = (TestCoroutineScheduler)v0;
                coroutine.start(CoroutineStart.UNDISPATCHED, coroutine, (Function2)new Function2<T, Continuation<? super Unit>, Object>(testBody, null){
                    int label;
                    private /* synthetic */ Object L$0;
                    final /* synthetic */ Function2<T, Continuation<? super Unit>, Object> $testBody;
                    {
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
                                ResultKt.throwOnFailure(object);
                                AbstractCoroutine $this$start = (AbstractCoroutine)this.L$0;
                                this.label = 1;
                                Object object3 = this.$testBody.invoke($this$start, this);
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
                        Function2<T, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                        function2.L$0 = value;
                        return (Continuation)((Object)function2);
                    }

                    @Nullable
                    public final Object invoke(@NotNull T p1, @Nullable Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                completed = new Ref.BooleanRef();
lbl17:
                // 4 sources

                while (!completed.element) {
                    scheduler.advanceUntilIdle();
                    if (coroutine.isCompleted()) {
                        completed.element = true;
                        continue;
                    }
                    backgroundWorkRunner = BuildersKt.launch$default($this$runTestCoroutineLegacy_u2dSYHnMyU, new CoroutineName("background work runner"), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(scheduler, null){
                        int label;
                        private /* synthetic */ Object L$0;
                        final /* synthetic */ TestCoroutineScheduler $scheduler;
                        {
                            this.$scheduler = $scheduler;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object var1_1) {
                            var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            block0 : switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure(var1_1);
                                    $this$launch = (CoroutineScope)this.L$0;
lbl7:
                                    // 4 sources

                                    while (true) {
                                        executedSomething = this.$scheduler.tryRunNextTaskUnless$kotlinx_coroutines_test(new Function0<Boolean>($this$launch){
                                            final /* synthetic */ CoroutineScope $$this$launch;
                                            {
                                                this.$$this$launch = $$this$launch;
                                                super(0);
                                            }

                                            @NotNull
                                            public final Boolean invoke() {
                                                return !CoroutineScopeKt.isActive(this.$$this$launch);
                                            }
                                        });
                                        if (!executedSomething) break block0;
                                        this.L$0 = $this$launch;
                                        this.label = 1;
                                        v0 = YieldKt.yield(this);
                                        if (v0 != var4_2) ** GOTO lbl7
                                        return var4_2;
                                    }
                                }
                                case 1: {
                                    $this$launch = (CoroutineScope)this.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v0 = $result;
                                    ** GOTO lbl7
                                }
                            }
                            this.L$0 = $this$launch;
                            this.label = 2;
                            v1 = this.$scheduler.receiveDispatchEvent$kotlinx_coroutines_test(this);
                            if (v1 == var4_2) {
                                return var4_2;
                            }
                            ** GOTO lbl30
                            {
                                case 2: {
                                    $this$launch = (CoroutineScope)this.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v1 = $result;
lbl30:
                                    // 2 sources

                                    ** continue;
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
                    }, 2, null);
                    $i$f$select = false;
                    $this$select_u24lambda_u241$iv = new SelectImplementation<Object>($continuation.getContext());
                    $i$a$-run-SelectKt$select$3$iv = false;
                    $this$runTestCoroutineLegacy_SYHnMyU_u24lambda_u244 = $this$select_u24lambda_u241$iv;
                    $i$a$-select-TestBuildersKt__TestBuildersKt$runTestCoroutineLegacy$3 = false;
                    $this$runTestCoroutineLegacy_SYHnMyU_u24lambda_u244.invoke(coroutine.getOnJoin(), (Function1)new Function1<Continuation<? super Unit>, Object>(completed, null){
                        int label;
                        final /* synthetic */ Ref.BooleanRef $completed;
                        {
                            this.$completed = $completed;
                            super(1, $completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object object) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure(object);
                                    this.$completed.element = true;
                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        @NotNull
                        public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
                            return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                        }

                        @Nullable
                        public final Object invoke(@Nullable Continuation<? super Unit> p1) {
                            return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                        }
                    });
                    $this$runTestCoroutineLegacy_SYHnMyU_u24lambda_u244.invoke(scheduler.getOnDispatchEventForeground$kotlinx_coroutines_test(), (Function2)new Function2<Unit, Continuation<? super Unit>, Object>(null){
                        int label;

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object object) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure(object);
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
                        public final Object invoke(@NotNull Unit p1, @Nullable Continuation<? super Unit> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    });
                    OnTimeoutKt.onTimeout-8Mi8wO0($this$runTestCoroutineLegacy_SYHnMyU_u24lambda_u244, dispatchTimeout, (Function1)new Function1<Continuation<? super Unit>, Object>(coroutine, dispatchTimeout, tryGetCompletionCause, (Function0<? extends List<? extends Throwable>>)cleanup, null){
                        int label;
                        final /* synthetic */ T $coroutine;
                        final /* synthetic */ long $dispatchTimeout;
                        final /* synthetic */ Function1<T, Throwable> $tryGetCompletionCause;
                        final /* synthetic */ Function0<List<Throwable>> $cleanup;
                        {
                            this.$coroutine = $coroutine;
                            this.$dispatchTimeout = $dispatchTimeout;
                            this.$tryGetCompletionCause = $tryGetCompletionCause;
                            this.$cleanup = $cleanup;
                            super(1, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object object) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void dispatchTimeout$iv;
                                    void tryGetCompletionCause$iv;
                                    void coroutine$iv;
                                    List<Object> list;
                                    ResultKt.throwOnFailure(object);
                                    T t = this.$coroutine;
                                    long l = this.$dispatchTimeout;
                                    Function1<T, Throwable> function1 = this.$tryGetCompletionCause;
                                    Function0<List<Throwable>> cleanup$iv = this.$cleanup;
                                    boolean bl = false;
                                    try {
                                        list = cleanup$iv.invoke();
                                    }
                                    catch (UncompletedCoroutinesError uncompletedCoroutinesError) {
                                        list = CollectionsKt.emptyList();
                                    }
                                    List<Object> uncaughtExceptions$iv = list;
                                    List<Job> activeChildren$iv = SequencesKt.toList(SequencesKt.filter(coroutine$iv.getChildren(), handleTimeout.activeChildren.1.INSTANCE));
                                    Throwable completionCause$iv = coroutine$iv.isCancelled() ? (Throwable)tryGetCompletionCause$iv.invoke(coroutine$iv) : null;
                                    String message$iv = "After waiting for " + Duration.toString-impl((long)dispatchTimeout$iv);
                                    if (completionCause$iv == null) {
                                        message$iv = message$iv + ", the test coroutine is not completing";
                                    }
                                    if (!((Collection)activeChildren$iv).isEmpty()) {
                                        message$iv = message$iv + ", there were active child jobs: " + activeChildren$iv;
                                    }
                                    if (completionCause$iv != null && activeChildren$iv.isEmpty()) {
                                        message$iv = message$iv + (coroutine$iv.isCompleted() ? ", the test coroutine completed" : ", the test coroutine was not completed");
                                    }
                                    UncompletedCoroutinesError error$iv = new UncompletedCoroutinesError(message$iv);
                                    Throwable throwable = completionCause$iv;
                                    if (throwable != null) {
                                        Throwable cause$iv = throwable;
                                        boolean bl2 = false;
                                        ExceptionsKt.addSuppressed((Throwable)((Object)error$iv), cause$iv);
                                    }
                                    Iterable $this$forEach$iv$iv = uncaughtExceptions$iv;
                                    boolean $i$f$forEach = false;
                                    for (T element$iv$iv : $this$forEach$iv$iv) {
                                        Throwable it$iv = (Throwable)element$iv$iv;
                                        boolean bl3 = false;
                                        ExceptionsKt.addSuppressed((Throwable)((Object)error$iv), it$iv);
                                    }
                                    throw (AssertionError)error$iv;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        @NotNull
                        public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
                            return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                        }

                        @Nullable
                        public final Object invoke(@Nullable Continuation<? super Unit> p1) {
                            return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                        }
                    });
                    $continuation.L$0 = $this$runTestCoroutineLegacy_u2dSYHnMyU;
                    $continuation.L$1 = coroutine;
                    $continuation.L$2 = tryGetCompletionCause;
                    $continuation.L$3 = cleanup;
                    $continuation.L$4 = scheduler;
                    $continuation.L$5 = completed;
                    $continuation.L$6 = backgroundWorkRunner;
                    $continuation.J$0 = dispatchTimeout;
                    $continuation.label = 1;
                    v1 = $this$select_u24lambda_u241$iv.doSelect($continuation);
                    ** if (v1 != var19_9) goto lbl47
lbl46:
                    // 1 sources

                    return var19_9;
lbl47:
                    // 1 sources

                    ** GOTO lbl67
                }
                break;
            }
            case 1: {
                $i$f$select = false;
                $i$a$-run-SelectKt$select$3$iv = false;
                dispatchTimeout = $continuation.J$0;
                backgroundWorkRunner = (Job)$continuation.L$6;
                completed = (Ref.BooleanRef)$continuation.L$5;
                scheduler = (TestCoroutineScheduler)$continuation.L$4;
                cleanup = (Function0)$continuation.L$3;
                tryGetCompletionCause = (Function1)$continuation.L$2;
                coroutine = (AbstractCoroutine)$continuation.L$1;
                $this$runTestCoroutineLegacy_u2dSYHnMyU = (CoroutineScope)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v1 = $result;
lbl67:
                // 2 sources

                $continuation.L$0 = $this$runTestCoroutineLegacy_u2dSYHnMyU;
                $continuation.L$1 = coroutine;
                $continuation.L$2 = tryGetCompletionCause;
                $continuation.L$3 = cleanup;
                $continuation.L$4 = scheduler;
                $continuation.L$5 = completed;
                $continuation.L$6 = null;
                $continuation.J$0 = dispatchTimeout;
                $continuation.label = 2;
                v2 = JobKt.cancelAndJoin(backgroundWorkRunner, $continuation);
                if (v2 != var19_9) ** GOTO lbl17
                return var19_9;
            }
            case 2: {
                dispatchTimeout = $continuation.J$0;
                completed = (Ref.BooleanRef)$continuation.L$5;
                scheduler = (TestCoroutineScheduler)$continuation.L$4;
                cleanup = (Function0)$continuation.L$3;
                tryGetCompletionCause = (Function1)$continuation.L$2;
                coroutine = (AbstractCoroutine)$continuation.L$1;
                $this$runTestCoroutineLegacy_u2dSYHnMyU = (CoroutineScope)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v2 = $result;
                ** GOTO lbl17
            }
        }
        catch (Throwable var11_14) {
            $continuation.L$0 = var11_14;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.L$6 = null;
            $continuation.label = 3;
            v3 = JobKt.cancelAndJoin(backgroundWorkRunner, $continuation);
            if (v3 == var19_9) {
                return var19_9;
            }
            ** GOTO lbl107
        }
        {
            case 3: {
                var11_15 = (Throwable)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v3 = $result;
lbl107:
                // 2 sources

                throw var11_15;
            }
        }
        v4 = coroutine.getCompletionExceptionOrNull();
        if (v4 != null) {
            exception = v4;
            $i$a$-let-TestBuildersKt__TestBuildersKt$runTestCoroutineLegacy$4 = false;
            try {
                var14_19 = (List)cleanup.invoke();
            }
            catch (UncompletedCoroutinesError var15_21) {
                var14_19 = CollectionsKt.emptyList();
            }
            exceptions = var14_19;
            TestBuildersKt.throwAll(exception, exceptions);
        }
        TestBuildersKt.throwAll(null, (List)cleanup.invoke());
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final <T extends AbstractCoroutine<? super Unit>> AssertionError handleTimeout-dWUq8MI$TestBuildersKt__TestBuildersKt(T coroutine, long dispatchTimeout, Function1<? super T, ? extends Throwable> tryGetCompletionCause, Function0<? extends List<? extends Throwable>> cleanup) {
        List<Object> list;
        boolean bl = false;
        try {
            list = cleanup.invoke();
        }
        catch (UncompletedCoroutinesError e2) {
            list = CollectionsKt.emptyList();
        }
        List<Object> uncaughtExceptions = list;
        List<Job> activeChildren2 = SequencesKt.toList(SequencesKt.filter(coroutine.getChildren(), handleTimeout.activeChildren.1.INSTANCE));
        Throwable completionCause = coroutine.isCancelled() ? tryGetCompletionCause.invoke(coroutine) : null;
        String message = "After waiting for " + Duration.toString-impl(dispatchTimeout);
        if (completionCause == null) {
            message = message + ", the test coroutine is not completing";
        }
        if (!((Collection)activeChildren2).isEmpty()) {
            message = message + ", there were active child jobs: " + activeChildren2;
        }
        if (completionCause != null && activeChildren2.isEmpty()) {
            message = message + (coroutine.isCompleted() ? ", the test coroutine completed" : ", the test coroutine was not completed");
        }
        UncompletedCoroutinesError error = new UncompletedCoroutinesError(message);
        Throwable throwable = completionCause;
        if (throwable != null) {
            Throwable cause = throwable;
            boolean bl2 = false;
            ExceptionsKt.addSuppressed((Throwable)((Object)error), cause);
        }
        Iterable $this$forEach$iv = uncaughtExceptions;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Throwable it = (Throwable)element$iv;
            boolean bl3 = false;
            ExceptionsKt.addSuppressed((Throwable)((Object)error), it);
        }
        return error;
    }

    public static final void throwAll(@Nullable Throwable head, @NotNull List<? extends Throwable> other) {
        if (head != null) {
            Iterable $this$forEach$iv = other;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Throwable it = (Throwable)element$iv;
                boolean bl = false;
                ExceptionsKt.addSuppressed(head, it);
            }
            throw head;
        }
        List<? extends Throwable> $this$throwAll_u24lambda_u2411 = other;
        boolean bl = false;
        Throwable throwable = CollectionsKt.firstOrNull($this$throwAll_u24lambda_u2411);
        if (throwable != null) {
            Throwable $this$throwAll_u24lambda_u2411_u24lambda_u2410 = throwable;
            boolean bl2 = false;
            Iterable $this$forEach$iv = CollectionsKt.drop((Iterable)$this$throwAll_u24lambda_u2411, 1);
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Throwable it = (Throwable)element$iv;
                boolean bl3 = false;
                ExceptionsKt.addSuppressed($this$throwAll_u24lambda_u2411_u24lambda_u2410, it);
            }
            throw $this$throwAll_u24lambda_u2411_u24lambda_u2410;
        }
    }

    private static final <T> T systemProperty$TestBuildersKt__TestBuildersKt(String name, Function1<? super String, ? extends T> parse, T t) {
        String string = TestBuildersJvmKt.systemPropertyImpl(name);
        if (string == null) {
            return t;
        }
        String value = string;
        return parse.invoke(value);
    }

    @Deprecated(message="This is for binary compatibility with the `runTest` overload that existed at some point", level=DeprecationLevel.HIDDEN)
    @JvmName(name="runTest$default")
    public static final /* synthetic */ void runTest$default(TestScope $this$runTestLegacy, long dispatchTimeoutMs, Function2 testBody, int marker, Object unused2) {
        TestBuildersKt.runTest($this$runTestLegacy, (marker & 1) != 0 ? dispatchTimeoutMs : 60000L, (Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object>)testBody);
    }

    static {
        Object object;
        try {
            boolean bl = false;
            object = Result.constructor-impl(Duration.box-impl(TestBuildersKt__TestBuildersKt.systemProperty$TestBuildersKt__TestBuildersKt("kotlinx.coroutines.test.default_timeout", (Function1)new Function1<String, Duration>((Object)Duration.Companion){

                public final long invoke-5sfh64U(@NotNull String p0) {
                    return ((Duration.Companion)this.receiver).parse-UwyO8pc(p0);
                }
            }, Duration.box-impl(DurationKt.toDuration(60, DurationUnit.SECONDS))).unbox-impl()));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
        DEFAULT_TIMEOUT = object;
    }
}

