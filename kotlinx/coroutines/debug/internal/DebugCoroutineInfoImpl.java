/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.debug.internal;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl;
import kotlinx.coroutines.debug.internal.StackTraceFrame;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B#\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0000\u00a2\u0006\u0002\b&J\b\u0010'\u001a\u00020\u000eH\u0016J)\u0010(\u001a\u00020)2\u0006\u0010 \u001a\u00020\u000e2\n\u0010*\u001a\u0006\u0012\u0002\b\u00030+2\u0006\u0010,\u001a\u00020-H\u0000\u00a2\u0006\u0002\b.J\"\u0010/\u001a\u00020)*\b\u0012\u0004\u0012\u00020\u0015002\b\u0010*\u001a\u0004\u0018\u00010\fH\u0082P\u00a2\u0006\u0002\u00101R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\f8@@@X\u0080\u000e\u00a2\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u00020\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2={"Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "", "context", "Lkotlin/coroutines/CoroutineContext;", "creationStackBottom", "Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "sequenceNumber", "", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/debug/internal/StackTraceFrame;J)V", "_context", "Ljava/lang/ref/WeakReference;", "_lastObservedFrame", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "_state", "", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getCreationStackBottom$kotlinx_coroutines_core", "()Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "creationStackTrace", "", "Ljava/lang/StackTraceElement;", "getCreationStackTrace", "()Ljava/util/List;", "value", "lastObservedFrame", "getLastObservedFrame$kotlinx_coroutines_core", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "setLastObservedFrame$kotlinx_coroutines_core", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)V", "lastObservedThread", "Ljava/lang/Thread;", "state", "getState$kotlinx_coroutines_core", "()Ljava/lang/String;", "unmatchedResume", "", "lastObservedStackTrace", "lastObservedStackTrace$kotlinx_coroutines_core", "toString", "updateState", "", "frame", "Lkotlin/coroutines/Continuation;", "shouldBeMatched", "", "updateState$kotlinx_coroutines_core", "yieldFrames", "Lkotlin/sequences/SequenceScope;", "(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"})
@PublishedApi
@SourceDebugExtension(value={"SMAP\nDebugCoroutineInfoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugCoroutineInfoImpl.kt\nkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
public final class DebugCoroutineInfoImpl {
    @Nullable
    private final StackTraceFrame creationStackBottom;
    @JvmField
    public final long sequenceNumber;
    @NotNull
    private final WeakReference<CoroutineContext> _context;
    @JvmField
    @NotNull
    public volatile String _state;
    private int unmatchedResume;
    @JvmField
    @Nullable
    public volatile Thread lastObservedThread;
    @JvmField
    @Nullable
    public volatile WeakReference<CoroutineStackFrame> _lastObservedFrame;

    public DebugCoroutineInfoImpl(@Nullable CoroutineContext context, @Nullable StackTraceFrame creationStackBottom, long sequenceNumber) {
        this.creationStackBottom = creationStackBottom;
        this.sequenceNumber = sequenceNumber;
        this._context = new WeakReference<CoroutineContext>(context);
        this._state = "CREATED";
    }

    @Nullable
    public final StackTraceFrame getCreationStackBottom$kotlinx_coroutines_core() {
        return this.creationStackBottom;
    }

    @Nullable
    public final CoroutineContext getContext() {
        return (CoroutineContext)this._context.get();
    }

    @NotNull
    public final List<StackTraceElement> getCreationStackTrace() {
        return this.creationStackTrace();
    }

    @NotNull
    public final String getState$kotlinx_coroutines_core() {
        return this._state;
    }

    public final synchronized void updateState$kotlinx_coroutines_core(@NotNull String state, @NotNull Continuation<?> frame, boolean shouldBeMatched) {
        if (Intrinsics.areEqual(this._state, "RUNNING") && Intrinsics.areEqual(state, "RUNNING") && shouldBeMatched) {
            ++this.unmatchedResume;
        } else if (this.unmatchedResume > 0 && Intrinsics.areEqual(state, "SUSPENDED")) {
            this.unmatchedResume += -1;
            return;
        }
        if (Intrinsics.areEqual(this._state, state) && Intrinsics.areEqual(state, "SUSPENDED") && this.getLastObservedFrame$kotlinx_coroutines_core() != null) {
            return;
        }
        this._state = state;
        this.setLastObservedFrame$kotlinx_coroutines_core(frame instanceof CoroutineStackFrame ? (CoroutineStackFrame)((Object)frame) : null);
        this.lastObservedThread = Intrinsics.areEqual(state, "RUNNING") ? Thread.currentThread() : null;
    }

    @Nullable
    public final CoroutineStackFrame getLastObservedFrame$kotlinx_coroutines_core() {
        WeakReference<CoroutineStackFrame> weakReference = this._lastObservedFrame;
        return weakReference != null ? (CoroutineStackFrame)weakReference.get() : null;
    }

    /*
     * WARNING - void declaration
     */
    public final void setLastObservedFrame$kotlinx_coroutines_core(@Nullable CoroutineStackFrame value) {
        WeakReference<void> weakReference;
        DebugCoroutineInfoImpl debugCoroutineInfoImpl = this;
        CoroutineStackFrame coroutineStackFrame = value;
        if (coroutineStackFrame != null) {
            void it;
            CoroutineStackFrame coroutineStackFrame2 = coroutineStackFrame;
            DebugCoroutineInfoImpl debugCoroutineInfoImpl2 = debugCoroutineInfoImpl;
            boolean bl = false;
            weakReference = new WeakReference<void>(it);
            debugCoroutineInfoImpl = debugCoroutineInfoImpl2;
        } else {
            weakReference = null;
        }
        debugCoroutineInfoImpl._lastObservedFrame = weakReference;
    }

    @NotNull
    public final List<StackTraceElement> lastObservedStackTrace$kotlinx_coroutines_core() {
        if (this.getLastObservedFrame$kotlinx_coroutines_core() == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList<StackTraceElement> result2 = new ArrayList<StackTraceElement>();
        for (CoroutineStackFrame frame = v2077567; frame != null; frame = frame.getCallerFrame()) {
            StackTraceElement it;
            if (frame.getStackTraceElement() == null) continue;
            boolean bl = false;
            result2.add(it);
        }
        return result2;
    }

    private final List<StackTraceElement> creationStackTrace() {
        StackTraceFrame stackTraceFrame = this.creationStackBottom;
        if (stackTraceFrame == null) {
            return CollectionsKt.emptyList();
        }
        StackTraceFrame bottom = stackTraceFrame;
        return SequencesKt.toList(SequencesKt.sequence((Function2)new Function2<SequenceScope<? super StackTraceElement>, Continuation<? super Unit>, Object>(this, bottom, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ DebugCoroutineInfoImpl this$0;
            final /* synthetic */ StackTraceFrame $bottom;
            {
                this.this$0 = $receiver;
                this.$bottom = $bottom;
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
                        SequenceScope $this$sequence = (SequenceScope)this.L$0;
                        this.label = 1;
                        Object object3 = DebugCoroutineInfoImpl.access$yieldFrames(this.this$0, $this$sequence, this.$bottom.getCallerFrame(), this);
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
                Function2<SequenceScope<? super StackTraceElement>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull SequenceScope<? super StackTraceElement> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object yieldFrames(SequenceScope<? super StackTraceElement> var1_1, CoroutineStackFrame var2_2, Continuation<? super Unit> var3_3) {
        block10: {
            if (!(var3_3 instanceof yieldFrames.1)) ** GOTO lbl-1000
            var9_4 = var3_3;
            if ((var9_4.label & -2147483648) != 0) {
                var9_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, var3_3){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    /* synthetic */ Object result;
                    final /* synthetic */ DebugCoroutineInfoImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DebugCoroutineInfoImpl.access$yieldFrames(this.this$0, null, null, this);
                    }
                };
            }
            $result = $continuation.result;
            var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            block0 : switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure($result);
lbl12:
                    // 2 sources

                    while (true) {
                        if (frame == null) {
                            return Unit.INSTANCE;
                        }
                        if (frame.getStackTraceElement() == null) break block0;
                        $i$a$-let-DebugCoroutineInfoImpl$yieldFrames$2 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = $this$yieldFrames;
                        $continuation.L$2 = frame;
                        $continuation.label = 1;
                        v0 = $this$yieldFrames.yield(it, $continuation);
                        if (v0 == var10_6) {
                            return var10_6;
                        }
                        break block10;
                        break;
                    }
                }
                case 1: {
                    $i$a$-let-DebugCoroutineInfoImpl$yieldFrames$2 = false;
                    frame = (CoroutineStackFrame)$continuation.L$2;
                    $this$yieldFrames = (SequenceScope)$continuation.L$1;
                    this = (DebugCoroutineInfoImpl)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                    break;
                }
            }
        }
        caller = frame.getCallerFrame();
        if (caller != null) {
            var5_8 = this;
            var6_9 = $this$yieldFrames;
            this = var5_8;
            var1_1 = var6_9;
            var2_2 = caller;
            ** continue;
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public String toString() {
        return "DebugCoroutineInfo(state=" + this.getState$kotlinx_coroutines_core() + ",context=" + this.getContext() + ')';
    }

    public static final /* synthetic */ Object access$yieldFrames(DebugCoroutineInfoImpl $this, SequenceScope $receiver, CoroutineStackFrame frame, Continuation $completion) {
        return $this.yieldFrames($receiver, frame, $completion);
    }
}

