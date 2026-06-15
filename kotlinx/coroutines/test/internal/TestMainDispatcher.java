/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DefaultExecutorKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.TestDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0002\"#B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\u001c\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0016J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u001c\u001a\u00020\u000fJ\u001e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001fH\u0016J\u000e\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u0004R\u0014\u0010\u0006\u001a\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00018VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lkotlinx/coroutines/test/internal/TestMainDispatcher;", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "delegate", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "delay", "getDelay", "()Lkotlinx/coroutines/Delay;", "Lkotlinx/coroutines/test/internal/TestMainDispatcher$NonConcurrentlyModifiable;", "immediate", "getImmediate", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "mainDispatcher", "dispatch", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dispatchYield", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "", "isDispatchNeeded", "", "resetDispatcher", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "setDispatcher", "dispatcher", "Companion", "NonConcurrentlyModifiable", "kotlinx-coroutines-test"})
@SourceDebugExtension(value={"SMAP\nTestMainDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestMainDispatcher.kt\nkotlinx/coroutines/test/internal/TestMainDispatcher\n+ 2 TestMainDispatcher.kt\nkotlinx/coroutines/test/internal/TestMainDispatcherKt\n*L\n1#1,96:1\n92#2:97\n*S KotlinDebug\n*F\n+ 1 TestMainDispatcher.kt\nkotlinx/coroutines/test/internal/TestMainDispatcher\n*L\n20#1:97\n*E\n"})
public final class TestMainDispatcher
extends MainCoroutineDispatcher
implements Delay {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CoroutineDispatcher mainDispatcher;
    @NotNull
    private NonConcurrentlyModifiable<CoroutineDispatcher> delegate;

    public TestMainDispatcher(@NotNull CoroutineDispatcher delegate) {
        this.mainDispatcher = delegate;
        this.delegate = new NonConcurrentlyModifiable<CoroutineDispatcher>(this.mainDispatcher, "Dispatchers.Main");
    }

    private final Delay getDelay() {
        CoroutineDispatcher coroutineDispatcher = this.delegate.getValue();
        Delay delay = coroutineDispatcher instanceof Delay ? (Delay)((Object)coroutineDispatcher) : null;
        if (delay == null) {
            boolean $i$f$getDefaultDelay = false;
            delay = DefaultExecutorKt.getDefaultDelay();
        }
        return delay;
    }

    @Override
    @NotNull
    public MainCoroutineDispatcher getImmediate() {
        CoroutineDispatcher coroutineDispatcher = this.delegate.getValue();
        MainCoroutineDispatcher mainCoroutineDispatcher = coroutineDispatcher instanceof MainCoroutineDispatcher ? (MainCoroutineDispatcher)coroutineDispatcher : null;
        if (mainCoroutineDispatcher == null || (mainCoroutineDispatcher = mainCoroutineDispatcher.getImmediate()) == null) {
            mainCoroutineDispatcher = this;
        }
        return mainCoroutineDispatcher;
    }

    @Override
    public void dispatch(@NotNull CoroutineContext context, @NotNull Runnable block) {
        this.delegate.getValue().dispatch(context, block);
    }

    @Override
    public boolean isDispatchNeeded(@NotNull CoroutineContext context) {
        return this.delegate.getValue().isDispatchNeeded(context);
    }

    @Override
    public void dispatchYield(@NotNull CoroutineContext context, @NotNull Runnable block) {
        this.delegate.getValue().dispatchYield(context, block);
    }

    public final void setDispatcher(@NotNull CoroutineDispatcher dispatcher) {
        this.delegate.setValue(dispatcher);
    }

    public final void resetDispatcher() {
        this.delegate.setValue(this.mainDispatcher);
    }

    @Override
    public void scheduleResumeAfterDelay(long timeMillis, @NotNull CancellableContinuation<? super Unit> continuation) {
        this.getDelay().scheduleResumeAfterDelay(timeMillis, continuation);
    }

    @Override
    @NotNull
    public DisposableHandle invokeOnTimeout(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        return this.getDelay().invokeOnTimeout(timeMillis, block, context);
    }

    @Override
    @Deprecated(message="Deprecated without replacement as an internal method never intended for public use", level=DeprecationLevel.ERROR)
    @Nullable
    public Object delay(long time, @NotNull Continuation<? super Unit> $completion) {
        return Delay.DefaultImpls.delay(this, time, $completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2={"Lkotlinx/coroutines/test/internal/TestMainDispatcher$Companion;", "", "()V", "currentTestDispatcher", "Lkotlinx/coroutines/test/TestDispatcher;", "getCurrentTestDispatcher$kotlinx_coroutines_test", "()Lkotlinx/coroutines/test/TestDispatcher;", "currentTestScheduler", "Lkotlinx/coroutines/test/TestCoroutineScheduler;", "getCurrentTestScheduler$kotlinx_coroutines_test", "()Lkotlinx/coroutines/test/TestCoroutineScheduler;", "kotlinx-coroutines-test"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final TestDispatcher getCurrentTestDispatcher$kotlinx_coroutines_test() {
            MainCoroutineDispatcher mainCoroutineDispatcher = Dispatchers.getMain();
            Object object = mainCoroutineDispatcher instanceof TestMainDispatcher ? (TestMainDispatcher)mainCoroutineDispatcher : null;
            CoroutineDispatcher coroutineDispatcher = object != null && (object = ((TestMainDispatcher)object).delegate) != null ? (CoroutineDispatcher)((NonConcurrentlyModifiable)object).getValue() : null;
            return coroutineDispatcher instanceof TestDispatcher ? (TestDispatcher)coroutineDispatcher : null;
        }

        @Nullable
        public final TestCoroutineScheduler getCurrentTestScheduler$kotlinx_coroutines_test() {
            TestDispatcher testDispatcher = this.getCurrentTestDispatcher$kotlinx_coroutines_test();
            return testDispatcher != null ? testDispatcher.getScheduler() : null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0014\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0002J\u0014\u0010\u0018\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0002R\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004R\u0011\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\bX\u0082\u0004R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\bX\u0082\u0004R\t\u0010\f\u001a\u00020\rX\u0082\u0004R$\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00008F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\bX\u0082\u0004\u00a8\u0006\u0019"}, d2={"Lkotlinx/coroutines/test/internal/TestMainDispatcher$NonConcurrentlyModifiable;", "T", "", "initialValue", "name", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "_value", "Lkotlinx/atomicfu/AtomicRef;", "exceptionWhenReading", "", "reader", "readers", "Lkotlinx/atomicfu/AtomicInt;", "value", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "writer", "concurrentRW", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "location", "concurrentWW", "kotlinx-coroutines-test"})
    @SourceDebugExtension(value={"SMAP\nTestMainDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestMainDispatcher.kt\nkotlinx/coroutines/test/internal/TestMainDispatcher$NonConcurrentlyModifiable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
    private static final class NonConcurrentlyModifiable<T> {
        @NotNull
        private final String name;
        private volatile /* synthetic */ Object reader$volatile;
        private volatile /* synthetic */ int readers$volatile;
        private volatile /* synthetic */ Object writer$volatile;
        private volatile /* synthetic */ Object exceptionWhenReading$volatile;
        private volatile /* synthetic */ Object _value$volatile;
        private static final /* synthetic */ AtomicReferenceFieldUpdater reader$volatile$FU;
        private static final /* synthetic */ AtomicIntegerFieldUpdater readers$volatile$FU;
        private static final /* synthetic */ AtomicReferenceFieldUpdater writer$volatile$FU;
        private static final /* synthetic */ AtomicReferenceFieldUpdater exceptionWhenReading$volatile$FU;
        private static final /* synthetic */ AtomicReferenceFieldUpdater _value$volatile$FU;

        public NonConcurrentlyModifiable(T initialValue, @NotNull String name) {
            this.name = name;
            this._value$volatile = initialValue;
        }

        private final /* synthetic */ Object getReader$volatile() {
            return this.reader$volatile;
        }

        private final /* synthetic */ void setReader$volatile(Object value) {
            this.reader$volatile = value;
        }

        private final /* synthetic */ int getReaders$volatile() {
            return this.readers$volatile;
        }

        private final /* synthetic */ void setReaders$volatile(int value) {
            this.readers$volatile = value;
        }

        private final /* synthetic */ Object getWriter$volatile() {
            return this.writer$volatile;
        }

        private final /* synthetic */ void setWriter$volatile(Object value) {
            this.writer$volatile = value;
        }

        private final /* synthetic */ Object getExceptionWhenReading$volatile() {
            return this.exceptionWhenReading$volatile;
        }

        private final /* synthetic */ void setExceptionWhenReading$volatile(Object value) {
            this.exceptionWhenReading$volatile = value;
        }

        private final /* synthetic */ Object get_value$volatile() {
            return this._value$volatile;
        }

        private final /* synthetic */ void set_value$volatile(Object value) {
            this._value$volatile = value;
        }

        private final IllegalStateException concurrentWW(Throwable location) {
            return new IllegalStateException(this.name + " is modified concurrently", location);
        }

        private final IllegalStateException concurrentRW(Throwable location) {
            return new IllegalStateException(this.name + " is used concurrently with setting it", location);
        }

        public final T getValue() {
            NonConcurrentlyModifiable.reader$volatile$FU.set(this, new Throwable("reader location"));
            NonConcurrentlyModifiable.readers$volatile$FU.incrementAndGet(this);
            Throwable throwable = (Throwable)NonConcurrentlyModifiable.writer$volatile$FU.get(this);
            if (throwable != null) {
                Throwable it = throwable;
                boolean bl = false;
                NonConcurrentlyModifiable.exceptionWhenReading$volatile$FU.set(this, this.concurrentRW(it));
            }
            Object result2 = NonConcurrentlyModifiable._value$volatile$FU.get(this);
            NonConcurrentlyModifiable.readers$volatile$FU.decrementAndGet(this);
            return (T)result2;
        }

        public final void setValue(T value) {
            Throwable throwable = NonConcurrentlyModifiable.exceptionWhenReading$volatile$FU.getAndSet(this, null);
            if (throwable != null) {
                Throwable it = throwable;
                boolean bl = false;
                throw it;
            }
            if (NonConcurrentlyModifiable.readers$volatile$FU.get(this) != 0 && (throwable = (Throwable)NonConcurrentlyModifiable.reader$volatile$FU.get(this)) != null) {
                Throwable it = throwable;
                boolean bl = false;
                throw this.concurrentRW(it);
            }
            Throwable writerLocation = new Throwable("other writer location");
            Throwable throwable2 = NonConcurrentlyModifiable.writer$volatile$FU.getAndSet(this, writerLocation);
            if (throwable2 != null) {
                Throwable it = throwable2;
                boolean bl = false;
                throw this.concurrentWW(it);
            }
            NonConcurrentlyModifiable._value$volatile$FU.set(this, value);
            NonConcurrentlyModifiable.writer$volatile$FU.compareAndSet(this, writerLocation, null);
            if (NonConcurrentlyModifiable.readers$volatile$FU.get(this) != 0 && (throwable2 = (Throwable)NonConcurrentlyModifiable.reader$volatile$FU.get(this)) != null) {
                Throwable it = throwable2;
                boolean bl = false;
                throw this.concurrentRW(it);
            }
        }

        static {
            reader$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, Object.class, "reader$volatile");
            readers$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, "readers$volatile");
            writer$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, Object.class, "writer$volatile");
            exceptionWhenReading$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, Object.class, "exceptionWhenReading$volatile");
            _value$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, Object.class, "_value$volatile");
        }
    }
}

