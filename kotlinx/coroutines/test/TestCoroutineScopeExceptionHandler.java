/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bb\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2={"Lkotlinx/coroutines/test/TestCoroutineScopeExceptionHandler;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "kotlinx-coroutines-test"})
interface TestCoroutineScopeExceptionHandler
extends CoroutineExceptionHandler {

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static <R> R fold(@NotNull TestCoroutineScopeExceptionHandler $this, R initial, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            return CoroutineExceptionHandler.DefaultImpls.fold($this, initial, operation);
        }

        @Nullable
        public static <E extends CoroutineContext.Element> E get(@NotNull TestCoroutineScopeExceptionHandler $this, @NotNull CoroutineContext.Key<E> key) {
            return CoroutineExceptionHandler.DefaultImpls.get($this, key);
        }

        @NotNull
        public static CoroutineContext minusKey(@NotNull TestCoroutineScopeExceptionHandler $this, @NotNull CoroutineContext.Key<?> key) {
            return CoroutineExceptionHandler.DefaultImpls.minusKey($this, key);
        }

        @NotNull
        public static CoroutineContext plus(@NotNull TestCoroutineScopeExceptionHandler $this, @NotNull CoroutineContext context) {
            return CoroutineExceptionHandler.DefaultImpls.plus($this, context);
        }
    }
}

