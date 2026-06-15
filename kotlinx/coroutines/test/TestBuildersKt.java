/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.test.TestBuildersKt__TestBuildersDeprecatedKt;
import kotlinx.coroutines.test.TestBuildersKt__TestBuildersKt;
import kotlinx.coroutines.test.TestCoroutineDispatcher;
import kotlinx.coroutines.test.TestCoroutineScope;
import kotlinx.coroutines.test.TestScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=4, xi=48, d1={"kotlinx/coroutines/test/TestBuildersKt__TestBuildersDeprecatedKt", "kotlinx/coroutines/test/TestBuildersKt__TestBuildersKt"})
public final class TestBuildersKt {
    public static final long DEFAULT_DISPATCH_TIMEOUT_MS = 60000L;

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers. Please see the migration guide for details: https://github.com/Kotlin/kotlinx.coroutines/blob/master/kotlinx-coroutines-test/MIGRATION.md", level=DeprecationLevel.WARNING)
    public static final void runBlockingTest(@NotNull CoroutineContext context, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestBuildersKt__TestBuildersDeprecatedKt.runBlockingTest(context, testBody);
    }

    public static /* synthetic */ void runBlockingTest$default(CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        TestBuildersKt__TestBuildersDeprecatedKt.runBlockingTest$default(coroutineContext, function2, n, object);
    }

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers.", level=DeprecationLevel.WARNING)
    public static final void runBlockingTestOnTestScope(@NotNull CoroutineContext context, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestBuildersKt__TestBuildersDeprecatedKt.runBlockingTestOnTestScope(context, testBody);
    }

    public static /* synthetic */ void runBlockingTestOnTestScope$default(CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        TestBuildersKt__TestBuildersDeprecatedKt.runBlockingTestOnTestScope$default(coroutineContext, function2, n, object);
    }

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers. Please see the migration guide for details: https://github.com/Kotlin/kotlinx.coroutines/blob/master/kotlinx-coroutines-test/MIGRATION.md", level=DeprecationLevel.WARNING)
    public static final void runBlockingTest(@NotNull TestCoroutineScope $this$runBlockingTest, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        TestBuildersKt__TestBuildersDeprecatedKt.runBlockingTest($this$runBlockingTest, block);
    }

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers.", level=DeprecationLevel.WARNING)
    public static final void runBlockingTest(@NotNull TestScope $this$runBlockingTest, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        TestBuildersKt__TestBuildersDeprecatedKt.runBlockingTest($this$runBlockingTest, block);
    }

    @Deprecated(message="Use `runTest` instead to support completing from other dispatchers. Please see the migration guide for details: https://github.com/Kotlin/kotlinx.coroutines/blob/master/kotlinx-coroutines-test/MIGRATION.md", level=DeprecationLevel.WARNING)
    public static final void runBlockingTest(@NotNull TestCoroutineDispatcher $this$runBlockingTest, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        TestBuildersKt__TestBuildersDeprecatedKt.runBlockingTest($this$runBlockingTest, block);
    }

    @Deprecated(message="Use `runTest` instead.", level=DeprecationLevel.WARNING)
    @ExperimentalCoroutinesApi
    public static final void runTestWithLegacyScope(@NotNull CoroutineContext context, long dispatchTimeoutMs, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestBuildersKt__TestBuildersDeprecatedKt.runTestWithLegacyScope(context, dispatchTimeoutMs, testBody);
    }

    public static /* synthetic */ void runTestWithLegacyScope$default(CoroutineContext coroutineContext, long l, Function2 function2, int n, Object object) {
        TestBuildersKt__TestBuildersDeprecatedKt.runTestWithLegacyScope$default(coroutineContext, l, function2, n, object);
    }

    @Deprecated(message="Use `TestScope.runTest` instead.", level=DeprecationLevel.WARNING)
    @ExperimentalCoroutinesApi
    public static final void runTest(@NotNull TestCoroutineScope $this$runTest, long dispatchTimeoutMs, @NotNull Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        TestBuildersKt__TestBuildersDeprecatedKt.runTest($this$runTest, dispatchTimeoutMs, block);
    }

    public static /* synthetic */ void runTest$default(TestCoroutineScope testCoroutineScope, long l, Function2 function2, int n, Object object) {
        TestBuildersKt__TestBuildersDeprecatedKt.runTest$default(testCoroutineScope, l, function2, n, object);
    }

    public static final void runTest-8Mi8wO0(@NotNull CoroutineContext context, long timeout2, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestBuildersKt__TestBuildersKt.runTest-8Mi8wO0(context, timeout2, testBody);
    }

    public static /* synthetic */ void runTest-8Mi8wO0$default(CoroutineContext coroutineContext, long l, Function2 function2, int n, Object object) {
        TestBuildersKt__TestBuildersKt.runTest-8Mi8wO0$default(coroutineContext, l, function2, n, object);
    }

    @Deprecated(message="Define a total timeout for the whole test instead of using dispatchTimeoutMs. Warning: the proposed replacement is not identical as it uses 'dispatchTimeoutMs' as the timeout for the whole test!", replaceWith=@ReplaceWith(expression="runTest(context, timeout = dispatchTimeoutMs.milliseconds, testBody)", imports={"kotlin.time.Duration.Companion.milliseconds"}), level=DeprecationLevel.WARNING)
    public static final void runTest(@NotNull CoroutineContext context, long dispatchTimeoutMs, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestBuildersKt__TestBuildersKt.runTest(context, dispatchTimeoutMs, testBody);
    }

    public static /* synthetic */ void runTest$default(CoroutineContext coroutineContext, long l, Function2 function2, int n, Object object) {
        TestBuildersKt__TestBuildersKt.runTest$default(coroutineContext, l, function2, n, object);
    }

    public static final void runTest-8Mi8wO0(@NotNull TestScope $this$runTest_u2d8Mi8wO0, long timeout2, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestBuildersKt__TestBuildersKt.runTest-8Mi8wO0($this$runTest_u2d8Mi8wO0, timeout2, testBody);
    }

    public static /* synthetic */ void runTest-8Mi8wO0$default(TestScope testScope, long l, Function2 function2, int n, Object object) {
        TestBuildersKt__TestBuildersKt.runTest-8Mi8wO0$default(testScope, l, function2, n, object);
    }

    @Deprecated(message="Define a total timeout for the whole test instead of using dispatchTimeoutMs. Warning: the proposed replacement is not identical as it uses 'dispatchTimeoutMs' as the timeout for the whole test!", replaceWith=@ReplaceWith(expression="this.runTest(timeout = dispatchTimeoutMs.milliseconds, testBody)", imports={"kotlin.time.Duration.Companion.milliseconds"}), level=DeprecationLevel.WARNING)
    public static final void runTest(@NotNull TestScope $this$runTest, long dispatchTimeoutMs, @NotNull Function2<? super TestScope, ? super Continuation<? super Unit>, ? extends Object> testBody) {
        TestBuildersKt__TestBuildersKt.runTest($this$runTest, dispatchTimeoutMs, testBody);
    }

    @Deprecated(message="Used for support of legacy behavior")
    @Nullable
    public static final <T extends AbstractCoroutine<? super Unit>> Object runTestCoroutineLegacy-SYHnMyU(@NotNull CoroutineScope $this$runTestCoroutineLegacy_u2dSYHnMyU, @NotNull T coroutine, long dispatchTimeout, @NotNull Function1<? super T, ? extends Throwable> tryGetCompletionCause, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> testBody, @NotNull Function0<? extends List<? extends Throwable>> cleanup, @NotNull Continuation<? super Unit> $completion) {
        return TestBuildersKt__TestBuildersKt.runTestCoroutineLegacy-SYHnMyU($this$runTestCoroutineLegacy_u2dSYHnMyU, coroutine, dispatchTimeout, tryGetCompletionCause, testBody, cleanup, $completion);
    }

    public static final void throwAll(@Nullable Throwable head, @NotNull List<? extends Throwable> other) {
        TestBuildersKt__TestBuildersKt.throwAll(head, other);
    }

    @Deprecated(message="This is for binary compatibility with the `runTest` overload that existed at some point", level=DeprecationLevel.HIDDEN)
    @JvmName(name="runTest$default")
    public static final /* synthetic */ void runTest$default(TestScope $this$runTestLegacy, long dispatchTimeoutMs, Function2 testBody, int marker, Object unused2) {
        TestBuildersKt__TestBuildersKt.runTest$default($this$runTestLegacy, dispatchTimeoutMs, testBody, marker, unused2);
    }
}

