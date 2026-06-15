/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.kotlin;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.test.TestDispatchers;
import net.ccbluex.avocado.utils.kotlin.RenderDispatcher;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/utils/kotlin/SharedScopes;", "", "<init>", "()V", "Default", "Lkotlinx/coroutines/CoroutineScope;", "IO", "stop", "", "Avocado"})
public final class SharedScopes {
    @NotNull
    public static final SharedScopes INSTANCE = new SharedScopes();
    @JvmField
    @NotNull
    public static final CoroutineScope Default = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
    @JvmField
    @NotNull
    public static final CoroutineScope IO = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));

    private SharedScopes() {
    }

    public final void stop() {
        CoroutineScopeKt.cancel$default(Default, null, 1, null);
        CoroutineScopeKt.cancel$default(IO, null, 1, null);
    }

    static {
        TestDispatchers.setMain(Dispatchers.INSTANCE, RenderDispatcher.INSTANCE);
    }
}

