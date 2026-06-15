/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.InternalCompletionHandler;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0006\u0010\u0015\u001a\u00020\rR\t\u0010\u0005\u001a\u00020\u0006X\u0082\u0004R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lkotlinx/coroutines/ThreadState;", "Lkotlinx/coroutines/InternalCompletionHandler;", "job", "Lkotlinx/coroutines/Job;", "(Lkotlinx/coroutines/Job;)V", "_state", "Lkotlinx/atomicfu/AtomicInt;", "cancelHandle", "Lkotlinx/coroutines/DisposableHandle;", "targetThread", "Ljava/lang/Thread;", "kotlin.jvm.PlatformType", "clearInterrupt", "", "invalidState", "", "state", "", "invoke", "cause", "", "setup", "kotlinx-coroutines-core"})
final class ThreadState
implements InternalCompletionHandler {
    @NotNull
    private final Job job;
    private volatile /* synthetic */ int _state$volatile;
    private final Thread targetThread;
    @Nullable
    private DisposableHandle cancelHandle;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _state$volatile$FU;

    public ThreadState(@NotNull Job job) {
        this.job = job;
        this.targetThread = Thread.currentThread();
    }

    private final /* synthetic */ int get_state$volatile() {
        return this._state$volatile;
    }

    private final /* synthetic */ void set_state$volatile(int value) {
        this._state$volatile = value;
    }

    public final void setup() {
        this.cancelHandle = JobKt.invokeOnCompletion(this.job, true, true, this);
        ThreadState threadState = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = ThreadState._state$volatile$FU;
        block4: while (true) {
            int state = handler$atomicfu$iv.get(this);
            boolean bl = false;
            switch (state) {
                case 0: {
                    if (!ThreadState._state$volatile$FU.compareAndSet(this, state, 0)) continue block4;
                    return;
                }
                case 2: 
                case 3: {
                    return;
                }
                default: {
                    this.invalidState(state);
                    throw new KotlinNothingValueException();
                }
            }
            break;
        }
    }

    public final void clearInterrupt() {
        ThreadState threadState = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = ThreadState._state$volatile$FU;
        block5: while (true) {
            int state = handler$atomicfu$iv.get(this);
            boolean bl = false;
            switch (state) {
                case 0: {
                    if (!ThreadState._state$volatile$FU.compareAndSet(this, state, 1)) continue block5;
                    DisposableHandle disposableHandle = this.cancelHandle;
                    if (disposableHandle != null) {
                        disposableHandle.dispose();
                    }
                    return;
                }
                case 2: {
                    break;
                }
                case 3: {
                    Thread.interrupted();
                    return;
                }
                default: {
                    this.invalidState(state);
                    throw new KotlinNothingValueException();
                }
            }
        }
    }

    @Override
    public void invoke(@Nullable Throwable cause) {
        ThreadState threadState = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = ThreadState._state$volatile$FU;
        block4: while (true) {
            int state = handler$atomicfu$iv.get(this);
            boolean bl = false;
            switch (state) {
                case 0: {
                    if (!ThreadState._state$volatile$FU.compareAndSet(this, state, 2)) continue block4;
                    this.targetThread.interrupt();
                    ThreadState._state$volatile$FU.set(this, 3);
                    return;
                }
                case 1: 
                case 2: 
                case 3: {
                    return;
                }
                default: {
                    this.invalidState(state);
                    throw new KotlinNothingValueException();
                }
            }
            break;
        }
    }

    private final Void invalidState(int state) {
        throw new IllegalStateException(("Illegal state " + state).toString());
    }

    private final /* synthetic */ void loop$atomicfu(Object dispatchReceiver$atomicfu, AtomicIntegerFieldUpdater handler$atomicfu, Function1<? super Integer, Unit> action$atomicfu) {
        while (true) {
            int n = handler$atomicfu.get(dispatchReceiver$atomicfu);
            action$atomicfu.invoke((Integer)n);
        }
    }

    static {
        _state$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(ThreadState.class, "_state$volatile");
    }
}

