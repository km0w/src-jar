/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.internal;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0080\b\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a*\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f*\u00060\rj\u0002`\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u0010H\u0080\b\u00a2\u0006\u0002\u0010\u0011\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000*\f\b\u0000\u0010\u0012\"\u00020\r2\u00020\r*\u001e\b\u0000\u0010\u0013\u001a\u0004\b\u0000\u0010\f\"\b\u0012\u0004\u0012\u0002H\f0\u00142\b\u0012\u0004\u0012\u0002H\f0\u0014\u00a8\u0006\u0015"}, d2={"REMOVE_FUTURE_ON_CANCEL", "Ljava/lang/reflect/Method;", "identitySet", "", "E", "expectedSize", "", "removeFutureOnCancel", "", "executor", "Ljava/util/concurrent/Executor;", "withLock", "T", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "action", "Lkotlin/Function0;", "(Ljava/util/concurrent/locks/ReentrantLock;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "ReentrantLock", "WorkaroundAtomicReference", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlinx-coroutines-core"})
public final class ConcurrentKt {
    @Nullable
    private static final Method REMOVE_FUTURE_ON_CANCEL;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final <T> T withLock(@NotNull ReentrantLock $this$withLock, @NotNull Function0<? extends T> action) {
        T t;
        boolean $i$f$withLock = false;
        Lock lock = $this$withLock;
        lock.lock();
        try {
            t = action.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            lock.unlock();
            InlineMarker.finallyEnd(1);
        }
        return t;
    }

    @NotNull
    public static final <E> Set<E> identitySet(int expectedSize) {
        boolean $i$f$identitySet = false;
        return Collections.newSetFromMap(new IdentityHashMap(expectedSize));
    }

    public static final boolean removeFutureOnCancel(@NotNull Executor executor) {
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor)executor : null;
            if (scheduledThreadPoolExecutor == null) {
                return false;
            }
            ScheduledThreadPoolExecutor executor2 = scheduledThreadPoolExecutor;
            Method method = REMOVE_FUTURE_ON_CANCEL;
            if (method == null) {
                return false;
            }
            Object[] objectArray = new Object[]{true};
            method.invoke(executor2, objectArray);
            return true;
        }
        catch (Throwable e2) {
            return false;
        }
    }

    public static /* synthetic */ void ReentrantLock$annotations() {
    }

    public static /* synthetic */ void WorkaroundAtomicReference$annotations() {
    }

    static {
        Object object;
        try {
            object = new Class[]{Boolean.TYPE};
            object = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", (Class<?>)object);
        }
        catch (Throwable e2) {
            object = null;
        }
        REMOVE_FUTURE_ON_CANCEL = object;
    }
}

