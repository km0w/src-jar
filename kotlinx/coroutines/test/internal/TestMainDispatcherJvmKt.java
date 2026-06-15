/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.test.internal.TestMainDispatcher;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u00a8\u0006\u0003"}, d2={"getTestMainDispatcher", "Lkotlinx/coroutines/test/internal/TestMainDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "kotlinx-coroutines-test"})
@SourceDebugExtension(value={"SMAP\nTestMainDispatcherJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestMainDispatcherJvm.kt\nkotlinx/coroutines/test/internal/TestMainDispatcherJvmKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final class TestMainDispatcherJvmKt {
    @NotNull
    public static final TestMainDispatcher getTestMainDispatcher(@NotNull Dispatchers $this$getTestMainDispatcher) {
        MainCoroutineDispatcher mainDispatcher = Dispatchers.getMain();
        if (!(mainDispatcher instanceof TestMainDispatcher)) {
            boolean bl = false;
            String string = "TestMainDispatcher is not set as main dispatcher, have " + mainDispatcher + " instead.";
            throw new IllegalArgumentException(string.toString());
        }
        return (TestMainDispatcher)mainDispatcher;
    }
}

