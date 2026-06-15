/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
import kotlinx.coroutines.test.internal.ExceptionCollectorAsService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\"\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007J\u0013\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\bJ\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\bH\u0016J\u000e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\bH\u0002R&\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00060\u0006j\u0002`\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lkotlinx/coroutines/test/internal/ExceptionCollector;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "()V", "callbacks", "", "", "Lkotlin/Function1;", "", "", "enabled", "", "lock", "Lkotlinx/coroutines/internal/SynchronizedObject;", "unprocessedExceptions", "", "addOnExceptionCallback", "owner", "callback", "equals", "other", "handleException", "exception", "context", "Lkotlin/coroutines/CoroutineContext;", "removeOnExceptionCallback", "reportException", "kotlinx-coroutines-test"})
@SourceDebugExtension(value={"SMAP\nExceptionCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExceptionCollector.kt\nkotlinx/coroutines/test/internal/ExceptionCollector\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n24#2,4:98\n24#2,4:105\n24#2,4:110\n16#3:102\n16#3:109\n16#3:114\n1855#4,2:103\n*S KotlinDebug\n*F\n+ 1 ExceptionCollector.kt\nkotlinx/coroutines/test/internal/ExceptionCollector\n*L\n29#1:98,4\n41#1:105,4\n54#1:110,4\n29#1:102\n41#1:109\n54#1:114\n34#1:103,2\n*E\n"})
public final class ExceptionCollector
extends AbstractCoroutineContextElement
implements CoroutineExceptionHandler {
    @NotNull
    public static final ExceptionCollector INSTANCE = new ExceptionCollector();
    @NotNull
    private static final Object lock = new Object();
    private static boolean enabled;
    @NotNull
    private static final List<Throwable> unprocessedExceptions;
    @NotNull
    private static final Map<Object, Function1<Throwable, Unit>> callbacks;

    private ExceptionCollector() {
        super(CoroutineExceptionHandler.Key);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void addOnExceptionCallback(@NotNull Object owner, @NotNull Function1<? super Throwable, Unit> callback) {
        Object lock$iv = lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            boolean bl = false;
            enabled = true;
            Function1<? super Throwable, Unit> previousValue = callbacks.put(owner, callback);
            if (!(previousValue == null)) {
                String string = "Check failed.";
                throw new IllegalStateException(string.toString());
            }
            Iterable $this$forEach$iv = unprocessedExceptions;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Throwable it = (Throwable)element$iv;
                boolean bl2 = false;
                INSTANCE.reportException(it);
            }
            unprocessedExceptions.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void removeOnExceptionCallback(@NotNull Object owner) {
        Object lock$iv = lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            Function1<Throwable, Unit> existingValue;
            boolean bl = false;
            if (enabled && !((existingValue = callbacks.remove(owner)) != null)) {
                String string = "Check failed.";
                throw new IllegalStateException(string.toString());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final boolean handleException(@NotNull Throwable exception) {
        Object lock$iv = lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            block6: {
                block5: {
                    boolean bl = false;
                    if (enabled) break block5;
                    boolean bl2 = false;
                    return bl2;
                }
                if (!INSTANCE.reportException(exception)) break block6;
                boolean bl = true;
                return bl;
            }
            unprocessedExceptions.add(exception);
            boolean bl = false;
            return bl;
        }
    }

    private final boolean reportException(Throwable exception) {
        boolean executedACallback = false;
        for (Function1<Throwable, Unit> callback : callbacks.values()) {
            callback.invoke(exception);
            executedACallback = true;
        }
        return executedACallback;
    }

    @Override
    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
        if (this.handleException(exception)) {
            throw ExceptionSuccessfullyProcessed.INSTANCE;
        }
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ExceptionCollector || other instanceof ExceptionCollectorAsService;
    }

    static {
        unprocessedExceptions = new ArrayList();
        callbacks = new LinkedHashMap();
    }
}

