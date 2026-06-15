/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Active;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.CancelledContinuation;
import kotlinx.coroutines.ChildContinuation;
import kotlinx.coroutines.CompletedContinuation;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.DispatchedTaskKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.InternalCompletionHandler;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonDisposableHandle;
import kotlinx.coroutines.NotCompleted;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00d2\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001b\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u0012\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0012H\u0002J\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103J\u001a\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002042\b\u00102\u001a\u0004\u0018\u000103H\u0002J\u0017\u00105\u001a\u00020/2\f\u00106\u001a\b\u0012\u0004\u0012\u00020/07H\u0082\bJ1\u00108\u001a\u00020/2!\u00109\u001a\u001d\u0012\u0013\u0012\u001103\u00a2\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/0:2\u0006\u00102\u001a\u000203J\u001e\u0010=\u001a\u00020/2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030?2\b\u00102\u001a\u0004\u0018\u000103H\u0002J\u0012\u0010@\u001a\u00020\u001d2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u001f\u0010A\u001a\u00020/2\b\u0010B\u001a\u0004\u0018\u00010\u00122\u0006\u00102\u001a\u000203H\u0010\u00a2\u0006\u0002\bCJ\u0010\u0010D\u001a\u00020\u001d2\u0006\u00102\u001a\u000203H\u0002J\u0010\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020\u0012H\u0016J\r\u0010G\u001a\u00020/H\u0000\u00a2\u0006\u0002\bHJ\b\u0010I\u001a\u00020/H\u0002J\u0010\u0010J\u001a\u00020/2\u0006\u0010K\u001a\u00020\nH\u0002J\u0010\u0010L\u001a\u0002032\u0006\u0010M\u001a\u00020NH\u0016J\u0019\u0010O\u001a\u0004\u0018\u0001032\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0010\u00a2\u0006\u0002\bPJ\n\u0010Q\u001a\u0004\u0018\u00010\u0012H\u0001J\u0010\u0010R\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016J\u001f\u0010U\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0010\u00a2\u0006\u0004\bV\u0010WJ\b\u0010X\u001a\u00020/H\u0016J\n\u0010Y\u001a\u0004\u0018\u00010\u0010H\u0002J1\u0010Z\u001a\u00020/2'\u00100\u001a#\u0012\u0015\u0012\u0013\u0018\u000103\u00a2\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/0:j\u0002`[H\u0016J\u001c\u0010Z\u001a\u00020/2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030?2\u0006\u0010\\\u001a\u00020\nH\u0016J\u0010\u0010]\u001a\u00020/2\u0006\u00100\u001a\u00020\u0012H\u0002J\u0015\u0010^\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0000\u00a2\u0006\u0002\b_J\b\u0010`\u001a\u00020\u001dH\u0002J\u001a\u0010a\u001a\u00020/2\u0006\u00100\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010b\u001a\u00020(H\u0014J\u0015\u0010c\u001a\u00020/2\u0006\u00102\u001a\u000203H\u0000\u00a2\u0006\u0002\bdJ\r\u0010e\u001a\u00020/H\u0000\u00a2\u0006\u0002\bfJ\b\u0010g\u001a\u00020\u001dH\u0001J:\u0010h\u001a\u00020/2\u0006\u0010i\u001a\u00028\u00002#\u00109\u001a\u001f\u0012\u0013\u0012\u001103\u00a2\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u00010:H\u0016\u00a2\u0006\u0002\u0010jJA\u0010k\u001a\u00020/2\b\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\n2%\b\u0002\u00109\u001a\u001f\u0012\u0013\u0012\u001103\u00a2\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u00010:H\u0002J\u001b\u0010l\u001a\u00020/2\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000nH\u0016\u00a2\u0006\u0002\u0010oJS\u0010p\u001a\u0004\u0018\u00010\u00122\u0006\u0010$\u001a\u00020q2\b\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\n2#\u00109\u001a\u001f\u0012\u0013\u0012\u001103\u00a2\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u00010:2\b\u0010r\u001a\u0004\u0018\u00010\u0012H\u0002J\u000f\u0010s\u001a\u0004\u0018\u00010\u0012H\u0010\u00a2\u0006\u0002\btJ\b\u0010u\u001a\u00020(H\u0016J\b\u0010v\u001a\u00020\u001dH\u0002J!\u0010v\u001a\u0004\u0018\u00010\u00122\u0006\u0010i\u001a\u00028\u00002\b\u0010r\u001a\u0004\u0018\u00010\u0012H\u0016\u00a2\u0006\u0002\u0010wJF\u0010v\u001a\u0004\u0018\u00010\u00122\u0006\u0010i\u001a\u00028\u00002\b\u0010r\u001a\u0004\u0018\u00010\u00122#\u00109\u001a\u001f\u0012\u0013\u0012\u001103\u00a2\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u00010:H\u0016\u00a2\u0006\u0002\u0010xJC\u0010y\u001a\u0004\u0018\u00010z2\b\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010r\u001a\u0004\u0018\u00010\u00122#\u00109\u001a\u001f\u0012\u0013\u0012\u001103\u00a2\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020/\u0018\u00010:H\u0002J\u0012\u0010{\u001a\u0004\u0018\u00010\u00122\u0006\u0010|\u001a\u000203H\u0016J\b\u0010}\u001a\u00020\u001dH\u0002J\u001a\u0010~\u001a\u00020/*\u00020\u007f2\u0006\u0010i\u001a\u00028\u0000H\u0016\u00a2\u0006\u0003\u0010\u0080\u0001J\u0015\u0010\u0081\u0001\u001a\u00020/*\u00020\u007f2\u0006\u0010|\u001a\u000203H\u0016R\t\u0010\f\u001a\u00020\rX\u0082\u0004R\u0011\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004R\u0011\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fX\u0082\u0004R\u001c\u0010\u0013\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0016\u0010!\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010\u00128@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b)\u0010*\u00a8\u0006\u0082\u0001"}, d2={"Lkotlinx/coroutines/CancellableContinuationImpl;", "T", "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/Waiter;", "delegate", "Lkotlin/coroutines/Continuation;", "resumeMode", "", "(Lkotlin/coroutines/Continuation;I)V", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicInt;", "_parentHandle", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/DisposableHandle;", "_state", "", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "isActive", "", "()Z", "isCancelled", "isCompleted", "parentHandle", "getParentHandle", "()Lkotlinx/coroutines/DisposableHandle;", "state", "getState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "stateDebugRepresentation", "", "getStateDebugRepresentation", "()Ljava/lang/String;", "alreadyResumedError", "", "proposedUpdate", "callCancelHandler", "", "handler", "Lkotlinx/coroutines/CancelHandler;", "cause", "", "Lkotlinx/coroutines/InternalCompletionHandler;", "callCancelHandlerSafely", "block", "Lkotlin/Function0;", "callOnCancellation", "onCancellation", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "callSegmentOnCancellation", "segment", "Lkotlinx/coroutines/internal/Segment;", "cancel", "cancelCompletedResult", "takenState", "cancelCompletedResult$kotlinx_coroutines_core", "cancelLater", "completeResume", "token", "detachChild", "detachChild$kotlinx_coroutines_core", "detachChildIfNonResuable", "dispatchResume", "mode", "getContinuationCancellationCause", "parent", "Lkotlinx/coroutines/Job;", "getExceptionalResult", "getExceptionalResult$kotlinx_coroutines_core", "getResult", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "initCancellability", "installParentHandle", "invokeOnCancellation", "Lkotlinx/coroutines/CompletionHandler;", "index", "invokeOnCancellationImpl", "invokeOnCancellationInternal", "invokeOnCancellationInternal$kotlinx_coroutines_core", "isReusable", "multipleHandlersError", "nameString", "parentCancelled", "parentCancelled$kotlinx_coroutines_core", "releaseClaimedReusableContinuation", "releaseClaimedReusableContinuation$kotlinx_coroutines_core", "resetStateReusable", "resume", "value", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "resumeImpl", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "resumedState", "Lkotlinx/coroutines/NotCompleted;", "idempotent", "takeState", "takeState$kotlinx_coroutines_core", "toString", "tryResume", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tryResumeImpl", "Lkotlinx/coroutines/internal/Symbol;", "tryResumeWithException", "exception", "trySuspend", "resumeUndispatched", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "kotlinx-coroutines-core"})
@PublishedApi
@SourceDebugExtension(value={"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImplKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,681:1\n226#1,10:685\n226#1,10:695\n226#1,10:706\n1#2:682\n20#3:683\n20#3:684\n18#3:705\n17#3:716\n18#3,3:717\n17#3:720\n18#3,3:721\n18#3:728\n17#3,4:729\n57#4,2:724\n57#4,2:726\n57#4,2:733\n*S KotlinDebug\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n*L\n242#1:685,10\n245#1:695,10\n250#1:706,10\n68#1:683\n154#1:684\n248#1:705\n273#1:716\n274#1:717,3\n283#1:720\n284#1:721,3\n385#1:728\n388#1:729,4\n325#1:724,2\n335#1:726,2\n605#1:733,2\n*E\n"})
public class CancellableContinuationImpl<T>
extends DispatchedTask<T>
implements CancellableContinuation<T>,
CoroutineStackFrame,
Waiter {
    @NotNull
    private final Continuation<T> delegate;
    @NotNull
    private final CoroutineContext context;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _decisionAndIndex$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _state$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _parentHandle$volatile$FU;

    /*
     * WARNING - void declaration
     */
    public CancellableContinuationImpl(@NotNull Continuation<? super T> delegate, int resumeMode) {
        super(resumeMode);
        void decision$iv;
        boolean bl;
        this.delegate = delegate;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            bl = false;
            if (!(resumeMode != -1)) {
                throw new AssertionError();
            }
        }
        this.context = this.delegate.getContext();
        bl = false;
        int index$iv = 0x1FFFFFFF;
        boolean $i$f$decisionAndIndex = false;
        this._decisionAndIndex$volatile = (decision$iv << 29) + index$iv;
        this._state$volatile = Active.INSTANCE;
    }

    @Override
    @NotNull
    public final Continuation<T> getDelegate$kotlinx_coroutines_core() {
        return this.delegate;
    }

    @Override
    @NotNull
    public CoroutineContext getContext() {
        return this.context;
    }

    private final /* synthetic */ int get_decisionAndIndex$volatile() {
        return this._decisionAndIndex$volatile;
    }

    private final /* synthetic */ void set_decisionAndIndex$volatile(int value) {
        this._decisionAndIndex$volatile = value;
    }

    private final /* synthetic */ Object get_state$volatile() {
        return this._state$volatile;
    }

    private final /* synthetic */ void set_state$volatile(Object value) {
        this._state$volatile = value;
    }

    private final /* synthetic */ Object get_parentHandle$volatile() {
        return this._parentHandle$volatile;
    }

    private final /* synthetic */ void set_parentHandle$volatile(Object value) {
        this._parentHandle$volatile = value;
    }

    private final DisposableHandle getParentHandle() {
        return (DisposableHandle)CancellableContinuationImpl._parentHandle$volatile$FU.get(this);
    }

    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        return CancellableContinuationImpl._state$volatile$FU.get(this);
    }

    @Override
    public boolean isActive() {
        return this.getState$kotlinx_coroutines_core() instanceof NotCompleted;
    }

    @Override
    public boolean isCompleted() {
        return !(this.getState$kotlinx_coroutines_core() instanceof NotCompleted);
    }

    @Override
    public boolean isCancelled() {
        return this.getState$kotlinx_coroutines_core() instanceof CancelledContinuation;
    }

    private final String getStateDebugRepresentation() {
        Object object = this.getState$kotlinx_coroutines_core();
        return object instanceof NotCompleted ? "Active" : (object instanceof CancelledContinuation ? "Cancelled" : "Completed");
    }

    @Override
    public void initCancellability() {
        DisposableHandle disposableHandle = this.installParentHandle();
        if (disposableHandle == null) {
            return;
        }
        DisposableHandle handle2 = disposableHandle;
        if (this.isCompleted()) {
            handle2.dispose();
            CancellableContinuationImpl._parentHandle$volatile$FU.set(this, NonDisposableHandle.INSTANCE);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isReusable() {
        if (!DispatchedTaskKt.isReusableMode(this.resumeMode)) return false;
        Continuation<T> continuation = this.delegate;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        if (!((DispatchedContinuation)continuation).isReusable$kotlinx_coroutines_core()) return false;
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @JvmName(name="resetStateReusable")
    public final boolean resetStateReusable() {
        void decision$iv;
        boolean bl;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl2 = false;
            if (!(this.resumeMode == 2)) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl3 = false;
            if (!(this.getParentHandle() != NonDisposableHandle.INSTANCE)) {
                throw new AssertionError();
            }
        }
        Object state = CancellableContinuationImpl._state$volatile$FU.get(this);
        if (DebugKt.getASSERTIONS_ENABLED()) {
            bl = false;
            if (!(!(state instanceof NotCompleted))) {
                throw new AssertionError();
            }
        }
        if (state instanceof CompletedContinuation && ((CompletedContinuation)state).idempotentResume != null) {
            this.detachChild$kotlinx_coroutines_core();
            return false;
        }
        bl = false;
        int index$iv = 0x1FFFFFFF;
        boolean $i$f$decisionAndIndex = false;
        CancellableContinuationImpl._decisionAndIndex$volatile$FU.set(this, (int)((decision$iv << 29) + index$iv));
        CancellableContinuationImpl._state$volatile$FU.set(this, Active.INSTANCE);
        return true;
    }

    @Override
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.delegate;
        return continuation instanceof CoroutineStackFrame ? (CoroutineStackFrame)((Object)continuation) : null;
    }

    @Override
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    @Nullable
    public Object takeState$kotlinx_coroutines_core() {
        return this.getState$kotlinx_coroutines_core();
    }

    @Override
    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable Object takenState, @NotNull Throwable cause) {
        CancellableContinuationImpl cancellableContinuationImpl = this;
        AtomicReferenceFieldUpdater handler$atomicfu$iv = CancellableContinuationImpl._state$volatile$FU;
        while (true) {
            Object state = handler$atomicfu$iv.get(this);
            boolean bl = false;
            Object v = state;
            if (v instanceof NotCompleted) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (v instanceof CompletedExceptionally) {
                return;
            }
            if (v instanceof CompletedContinuation) {
                if (!(!((CompletedContinuation)state).getCancelled())) {
                    boolean bl2 = false;
                    String string = "Must be called at most once";
                    throw new IllegalStateException(string.toString());
                }
                CompletedContinuation update = CompletedContinuation.copy$default((CompletedContinuation)state, null, null, null, null, cause, 15, null);
                if (!CancellableContinuationImpl._state$volatile$FU.compareAndSet(this, state, update)) continue;
                ((CompletedContinuation)state).invokeHandlers(this, cause);
                return;
            }
            if (CancellableContinuationImpl._state$volatile$FU.compareAndSet(this, state, new CompletedContinuation(state, null, null, null, cause, 14, null))) break;
        }
    }

    private final boolean cancelLater(Throwable cause) {
        if (!this.isReusable()) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        DispatchedContinuation dispatched = (DispatchedContinuation)continuation;
        return dispatched.postponeCancellation$kotlinx_coroutines_core(cause);
    }

    @Override
    public boolean cancel(@Nullable Throwable cause) {
        CancelledContinuation update;
        Object state;
        CancellableContinuationImpl cancellableContinuationImpl = this;
        AtomicReferenceFieldUpdater handler$atomicfu$iv = CancellableContinuationImpl._state$volatile$FU;
        do {
            state = handler$atomicfu$iv.get(this);
            boolean bl = false;
            if (!(state instanceof NotCompleted)) {
                return false;
            }
            update = new CancelledContinuation(this, cause, state instanceof CancelHandler || state instanceof Segment);
        } while (!CancellableContinuationImpl._state$volatile$FU.compareAndSet(this, state, update));
        NotCompleted notCompleted = (NotCompleted)state;
        if (notCompleted instanceof CancelHandler) {
            this.callCancelHandler((CancelHandler)state, cause);
        } else if (notCompleted instanceof Segment) {
            this.callSegmentOnCancellation((Segment)state, cause);
        }
        this.detachChildIfNonResuable();
        this.dispatchResume(this.resumeMode);
        return true;
    }

    public final void parentCancelled$kotlinx_coroutines_core(@NotNull Throwable cause) {
        if (this.cancelLater(cause)) {
            return;
        }
        this.cancel(cause);
        this.detachChildIfNonResuable();
    }

    private final void callCancelHandlerSafely(Function0<Unit> block) {
        boolean $i$f$callCancelHandlerSafely = false;
        try {
            block.invoke();
        }
        catch (Throwable ex) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, ex));
        }
    }

    private final void callCancelHandler(InternalCompletionHandler handler2, Throwable cause) {
        CancellableContinuationImpl this_$iv = this;
        boolean $i$f$callCancelHandlerSafely = false;
        try {
            boolean bl = false;
            handler2.invoke(cause);
        }
        catch (Throwable ex$iv) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this_$iv.getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this_$iv, ex$iv));
        }
    }

    public final void callCancelHandler(@NotNull CancelHandler handler2, @Nullable Throwable cause) {
        CancellableContinuationImpl this_$iv = this;
        boolean $i$f$callCancelHandlerSafely = false;
        try {
            boolean bl = false;
            handler2.invoke(cause);
        }
        catch (Throwable ex$iv) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this_$iv.getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this_$iv, ex$iv));
        }
    }

    private final void callSegmentOnCancellation(Segment<?> segment, Throwable cause) {
        int $this$index$iv = CancellableContinuationImpl._decisionAndIndex$volatile$FU.get(this);
        boolean $i$f$getIndex = false;
        int index = $this$index$iv & 0x1FFFFFFF;
        if (!(index != 0x1FFFFFFF)) {
            boolean $i$a$-check-CancellableContinuationImpl$callSegmentOnCancellation$22 = false;
            String $i$a$-check-CancellableContinuationImpl$callSegmentOnCancellation$22 = "The index for Segment.onCancellation(..) is broken";
            throw new IllegalStateException($i$a$-check-CancellableContinuationImpl$callSegmentOnCancellation$22.toString());
        }
        CancellableContinuationImpl this_$iv = this;
        boolean $i$f$callCancelHandlerSafely = false;
        try {
            boolean bl = false;
            segment.onCancellation(index, cause, this.getContext());
        }
        catch (Throwable ex$iv) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this_$iv.getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this_$iv, ex$iv));
        }
    }

    public final void callOnCancellation(@NotNull Function1<? super Throwable, Unit> onCancellation, @NotNull Throwable cause) {
        try {
            onCancellation.invoke(cause);
        }
        catch (Throwable ex) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, ex));
        }
    }

    @NotNull
    public Throwable getContinuationCancellationCause(@NotNull Job parent) {
        return parent.getCancellationException();
    }

    /*
     * WARNING - void declaration
     */
    private final boolean trySuspend() {
        CancellableContinuationImpl cancellableContinuationImpl = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = CancellableContinuationImpl._decisionAndIndex$volatile$FU;
        block4: while (true) {
            int cur = handler$atomicfu$iv.get(this);
            boolean bl = false;
            int $this$decision$iv = cur;
            boolean $i$f$getDecision = false;
            switch ($this$decision$iv >> 29) {
                case 0: {
                    void decision$iv;
                    $this$decision$iv = 1;
                    int $this$index$iv = cur;
                    boolean $i$f$getIndex = false;
                    int index$iv = $this$index$iv & 0x1FFFFFFF;
                    boolean $i$f$decisionAndIndex = false;
                    if (!CancellableContinuationImpl._decisionAndIndex$volatile$FU.compareAndSet(this, cur, (int)((decision$iv << 29) + index$iv))) continue block4;
                    return true;
                }
                case 2: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already suspended".toString());
                }
            }
            break;
        }
    }

    /*
     * WARNING - void declaration
     */
    private final boolean tryResume() {
        CancellableContinuationImpl cancellableContinuationImpl = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = CancellableContinuationImpl._decisionAndIndex$volatile$FU;
        block4: while (true) {
            int cur = handler$atomicfu$iv.get(this);
            boolean bl = false;
            int $this$decision$iv = cur;
            boolean $i$f$getDecision = false;
            switch ($this$decision$iv >> 29) {
                case 0: {
                    void decision$iv;
                    $this$decision$iv = 2;
                    int $this$index$iv = cur;
                    boolean $i$f$getIndex = false;
                    int index$iv = $this$index$iv & 0x1FFFFFFF;
                    boolean $i$f$decisionAndIndex = false;
                    if (!CancellableContinuationImpl._decisionAndIndex$volatile$FU.compareAndSet(this, cur, (int)((decision$iv << 29) + index$iv))) continue block4;
                    return true;
                }
                case 1: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already resumed".toString());
                }
            }
            break;
        }
    }

    @PublishedApi
    @Nullable
    public final Object getResult() {
        Job job;
        Object state;
        boolean isReusable = this.isReusable();
        if (this.trySuspend()) {
            if (this.getParentHandle() == null) {
                this.installParentHandle();
            }
            if (isReusable) {
                this.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            }
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (isReusable) {
            this.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
        }
        if ((state = this.getState$kotlinx_coroutines_core()) instanceof CompletedExceptionally) {
            Throwable exception$iv = ((CompletedExceptionally)state).cause;
            boolean $i$f$recoverStackTrace = false;
            throw !DebugKt.getRECOVER_STACK_TRACES() || !((Continuation)this instanceof CoroutineStackFrame) ? exception$iv : StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame)((Object)((Continuation)this)));
        }
        if (DispatchedTaskKt.isCancellableMode(this.resumeMode) && (job = (Job)this.getContext().get(Job.Key)) != null && !job.isActive()) {
            CancellationException cause = job.getCancellationException();
            this.cancelCompletedResult$kotlinx_coroutines_core(state, cause);
            boolean $i$f$recoverStackTrace = false;
            throw !DebugKt.getRECOVER_STACK_TRACES() || !((Continuation)this instanceof CoroutineStackFrame) ? (Throwable)cause : StackTraceRecoveryKt.access$recoverFromStackFrame(cause, (CoroutineStackFrame)((Object)((Continuation)this)));
        }
        return this.getSuccessfulResult$kotlinx_coroutines_core(state);
    }

    private final DisposableHandle installParentHandle() {
        Job job = (Job)this.getContext().get(Job.Key);
        if (job == null) {
            return null;
        }
        Job parent = job;
        DisposableHandle handle2 = JobKt.invokeOnCompletion$default(parent, true, false, new ChildContinuation(this), 2, null);
        CancellableContinuationImpl._parentHandle$volatile$FU.compareAndSet(this, null, handle2);
        return handle2;
    }

    public final void releaseClaimedReusableContinuation$kotlinx_coroutines_core() {
        Continuation<T> continuation = this.delegate;
        Object object = continuation instanceof DispatchedContinuation ? (DispatchedContinuation)continuation : null;
        if (object == null || (object = ((DispatchedContinuation)object).tryReleaseClaimedContinuation$kotlinx_coroutines_core(this)) == null) {
            return;
        }
        Object cancellationCause = object;
        this.detachChild$kotlinx_coroutines_core();
        this.cancel((Throwable)cancellationCause);
    }

    @Override
    public void resumeWith(@NotNull Object result2) {
        CancellableContinuationImpl.resumeImpl$default(this, CompletionStateKt.toState(result2, this), this.resumeMode, null, 4, null);
    }

    @Override
    public void resume(T value, @Nullable Function1<? super Throwable, Unit> onCancellation) {
        this.resumeImpl(value, this.resumeMode, onCancellation);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void invokeOnCancellation(@NotNull Segment<?> segment, int index) {
        void decision$iv;
        void var6_6;
        int n;
        CancellableContinuationImpl cancellableContinuationImpl = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = CancellableContinuationImpl._decisionAndIndex$volatile$FU;
        do {
            int it = n = handler$atomicfu$iv.get(this);
            boolean bl = false;
            int $this$index$iv = it;
            boolean $i$f$getIndex = false;
            if (!(($this$index$iv & 0x1FFFFFFF) == 0x1FFFFFFF)) {
                boolean $i$a$-check-CancellableContinuationImpl$invokeOnCancellation$1$22 = false;
                String $i$a$-check-CancellableContinuationImpl$invokeOnCancellation$1$22 = "invokeOnCancellation should be called at most once";
                throw new IllegalStateException($i$a$-check-CancellableContinuationImpl$invokeOnCancellation$1$22.toString());
            }
            int $this$decision$iv = it;
            boolean $i$f$getDecision = false;
            $this$decision$iv >>= 29;
            boolean $i$f$decisionAndIndex = false;
        } while (!handler$atomicfu$iv.compareAndSet(this, n, (int)(var6_6 = (decision$iv << 29) + index)));
        this.invokeOnCancellationImpl(segment);
    }

    @Override
    public void invokeOnCancellation(@NotNull Function1<? super Throwable, Unit> handler2) {
        CancellableContinuationKt.invokeOnCancellation(this, new CancelHandler.UserSupplied(handler2));
    }

    public final void invokeOnCancellationInternal$kotlinx_coroutines_core(@NotNull CancelHandler handler2) {
        this.invokeOnCancellationImpl(handler2);
    }

    private final void invokeOnCancellationImpl(Object handler2) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!(handler2 instanceof CancelHandler || handler2 instanceof Segment)) {
                throw new AssertionError();
            }
        }
        CancellableContinuationImpl bl = this;
        AtomicReferenceFieldUpdater handler$atomicfu$iv = CancellableContinuationImpl._state$volatile$FU;
        while (true) {
            CompletedContinuation update;
            Object state = handler$atomicfu$iv.get(this);
            boolean bl2 = false;
            Object v = state;
            if (v instanceof Active) {
                if (!CancellableContinuationImpl._state$volatile$FU.compareAndSet(this, state, handler2)) continue;
                return;
            }
            if (v instanceof CancelHandler ? true : v instanceof Segment) {
                this.multipleHandlersError(handler2, state);
                continue;
            }
            if (v instanceof CompletedExceptionally) {
                if (!((CompletedExceptionally)state).makeHandled()) {
                    this.multipleHandlersError(handler2, state);
                }
                if (state instanceof CancelledContinuation) {
                    Throwable cause;
                    CompletedExceptionally completedExceptionally = state instanceof CompletedExceptionally ? (CompletedExceptionally)state : null;
                    Throwable throwable = cause = completedExceptionally != null ? completedExceptionally.cause : null;
                    if (handler2 instanceof CancelHandler) {
                        this.callCancelHandler((CancelHandler)handler2, cause);
                    } else {
                        Intrinsics.checkNotNull(handler2, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        Segment segment = (Segment)handler2;
                        this.callSegmentOnCancellation(segment, cause);
                    }
                }
                return;
            }
            if (v instanceof CompletedContinuation) {
                if (((CompletedContinuation)state).cancelHandler != null) {
                    this.multipleHandlersError(handler2, state);
                }
                if (handler2 instanceof Segment) {
                    return;
                }
                Intrinsics.checkNotNull(handler2, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                CancelHandler cfr_ignored_0 = (CancelHandler)handler2;
                if (((CompletedContinuation)state).getCancelled()) {
                    this.callCancelHandler((CancelHandler)handler2, ((CompletedContinuation)state).cancelCause);
                    return;
                }
                update = CompletedContinuation.copy$default((CompletedContinuation)state, null, (CancelHandler)handler2, null, null, null, 29, null);
                if (!CancellableContinuationImpl._state$volatile$FU.compareAndSet(this, state, update)) continue;
                return;
            }
            if (handler2 instanceof Segment) {
                return;
            }
            Intrinsics.checkNotNull(handler2, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            CancelHandler cfr_ignored_1 = (CancelHandler)handler2;
            update = new CompletedContinuation(state, (CancelHandler)handler2, null, null, null, 28, null);
            if (CancellableContinuationImpl._state$volatile$FU.compareAndSet(this, state, update)) break;
        }
    }

    private final void multipleHandlersError(Object handler2, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler2 + ", already has " + state).toString());
    }

    private final void dispatchResume(int mode) {
        if (this.tryResume()) {
            return;
        }
        DispatchedTaskKt.dispatch(this, mode);
    }

    private final Object resumedState(NotCompleted state, Object proposedUpdate, int resumeMode, Function1<? super Throwable, Unit> onCancellation, Object idempotent) {
        Object object;
        if (proposedUpdate instanceof CompletedExceptionally) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                boolean bl = false;
                if (!(idempotent == null)) {
                    throw new AssertionError();
                }
            }
            if (DebugKt.getASSERTIONS_ENABLED()) {
                boolean bl = false;
                if (!(onCancellation == null)) {
                    throw new AssertionError();
                }
            }
            object = proposedUpdate;
        } else {
            object = !DispatchedTaskKt.isCancellableMode(resumeMode) && idempotent == null ? proposedUpdate : (onCancellation != null || state instanceof CancelHandler || idempotent != null ? new CompletedContinuation(proposedUpdate, state instanceof CancelHandler ? (CancelHandler)state : null, onCancellation, idempotent, null, 16, null) : proposedUpdate);
        }
        return object;
    }

    private final void resumeImpl(Object proposedUpdate, int resumeMode, Function1<? super Throwable, Unit> onCancellation) {
        Object v;
        Object state;
        block3: {
            Object update;
            CancellableContinuationImpl cancellableContinuationImpl = this;
            AtomicReferenceFieldUpdater handler$atomicfu$iv = CancellableContinuationImpl._state$volatile$FU;
            do {
                state = handler$atomicfu$iv.get(this);
                boolean bl = false;
                v = state;
                if (!(v instanceof NotCompleted)) break block3;
                update = this.resumedState((NotCompleted)state, proposedUpdate, resumeMode, onCancellation, null);
            } while (!CancellableContinuationImpl._state$volatile$FU.compareAndSet(this, state, update));
            this.detachChildIfNonResuable();
            this.dispatchResume(resumeMode);
            return;
        }
        if (v instanceof CancelledContinuation && ((CancelledContinuation)state).makeResumed()) {
            Function1<? super Throwable, Unit> function1 = onCancellation;
            if (function1 != null) {
                Function1<? super Throwable, Unit> it = function1;
                boolean bl = false;
                this.callOnCancellation(it, ((CancelledContinuation)state).cause);
            }
            return;
        }
        this.alreadyResumedError(proposedUpdate);
        throw new KotlinNothingValueException();
    }

    static /* synthetic */ void resumeImpl$default(CancellableContinuationImpl cancellableContinuationImpl, Object object, int n, Function1 function1, int n2, Object object2) {
        if (object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((n2 & 4) != 0) {
            function1 = null;
        }
        cancellableContinuationImpl.resumeImpl(object, n, function1);
    }

    private final Symbol tryResumeImpl(Object proposedUpdate, Object idempotent, Function1<? super Throwable, Unit> onCancellation) {
        Object v;
        Object state;
        block6: {
            Object update;
            CancellableContinuationImpl cancellableContinuationImpl = this;
            AtomicReferenceFieldUpdater handler$atomicfu$iv = CancellableContinuationImpl._state$volatile$FU;
            do {
                state = handler$atomicfu$iv.get(this);
                boolean bl = false;
                v = state;
                if (!(v instanceof NotCompleted)) break block6;
                update = this.resumedState((NotCompleted)state, proposedUpdate, this.resumeMode, onCancellation, idempotent);
            } while (!CancellableContinuationImpl._state$volatile$FU.compareAndSet(this, state, update));
            this.detachChildIfNonResuable();
            return CancellableContinuationImplKt.RESUME_TOKEN;
        }
        if (v instanceof CompletedContinuation) {
            Symbol symbol;
            if (idempotent != null && ((CompletedContinuation)state).idempotentResume == idempotent) {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    boolean bl = false;
                    if (!Intrinsics.areEqual(((CompletedContinuation)state).result, proposedUpdate)) {
                        throw new AssertionError();
                    }
                }
                symbol = CancellableContinuationImplKt.RESUME_TOKEN;
            } else {
                symbol = null;
            }
            return symbol;
        }
        return null;
    }

    private final Void alreadyResumedError(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    private final void detachChildIfNonResuable() {
        if (!this.isReusable()) {
            this.detachChild$kotlinx_coroutines_core();
        }
    }

    public final void detachChild$kotlinx_coroutines_core() {
        DisposableHandle disposableHandle = this.getParentHandle();
        if (disposableHandle == null) {
            return;
        }
        DisposableHandle handle2 = disposableHandle;
        handle2.dispose();
        CancellableContinuationImpl._parentHandle$volatile$FU.set(this, NonDisposableHandle.INSTANCE);
    }

    @Override
    @Nullable
    public Object tryResume(T value, @Nullable Object idempotent) {
        return this.tryResumeImpl(value, idempotent, null);
    }

    @Override
    @Nullable
    public Object tryResume(T value, @Nullable Object idempotent, @Nullable Function1<? super Throwable, Unit> onCancellation) {
        return this.tryResumeImpl(value, idempotent, onCancellation);
    }

    @Override
    @Nullable
    public Object tryResumeWithException(@NotNull Throwable exception) {
        return this.tryResumeImpl(new CompletedExceptionally(exception, false, 2, null), null, null);
    }

    @Override
    public void completeResume(@NotNull Object token2) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!(token2 == CancellableContinuationImplKt.RESUME_TOKEN)) {
                throw new AssertionError();
            }
        }
        this.dispatchResume(this.resumeMode);
    }

    @Override
    public void resumeUndispatched(@NotNull CoroutineDispatcher $this$resumeUndispatched, T value) {
        DispatchedContinuation dc;
        Continuation<T> continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = dc = continuation instanceof DispatchedContinuation ? (DispatchedContinuation)continuation : null;
        CancellableContinuationImpl.resumeImpl$default(this, value, (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == $this$resumeUndispatched ? 4 : this.resumeMode, null, 4, null);
    }

    @Override
    public void resumeUndispatchedWithException(@NotNull CoroutineDispatcher $this$resumeUndispatchedWithException, @NotNull Throwable exception) {
        Continuation<T> continuation = this.delegate;
        DispatchedContinuation dc = continuation instanceof DispatchedContinuation ? (DispatchedContinuation)continuation : null;
        DispatchedContinuation dispatchedContinuation = dc;
        CancellableContinuationImpl.resumeImpl$default(this, new CompletedExceptionally(exception, false, 2, null), (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == $this$resumeUndispatchedWithException ? 4 : this.resumeMode, null, 4, null);
    }

    @Override
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable Object state) {
        return (T)(state instanceof CompletedContinuation ? ((CompletedContinuation)state).result : state);
    }

    @Override
    @Nullable
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable Object state) {
        Throwable throwable;
        Throwable throwable2 = super.getExceptionalResult$kotlinx_coroutines_core(state);
        if (throwable2 != null) {
            Throwable it = throwable2;
            boolean bl = false;
            Continuation<T> continuation$iv = this.delegate;
            boolean $i$f$recoverStackTrace = false;
            throwable = !DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv instanceof CoroutineStackFrame) ? it : StackTraceRecoveryKt.access$recoverFromStackFrame(it, (CoroutineStackFrame)((Object)continuation$iv));
        } else {
            throwable = null;
        }
        return throwable;
    }

    @NotNull
    public String toString() {
        return this.nameString() + '(' + DebugStringsKt.toDebugString(this.delegate) + "){" + this.getStateDebugRepresentation() + "}@" + DebugStringsKt.getHexAddress(this);
    }

    @NotNull
    protected String nameString() {
        return "CancellableContinuation";
    }

    private final /* synthetic */ void loop$atomicfu(Object dispatchReceiver$atomicfu, AtomicReferenceFieldUpdater handler$atomicfu, Function1<Object, Unit> action$atomicfu) {
        while (true) {
            action$atomicfu.invoke(handler$atomicfu.get(dispatchReceiver$atomicfu));
        }
    }

    private final /* synthetic */ void loop$atomicfu(Object dispatchReceiver$atomicfu, AtomicIntegerFieldUpdater handler$atomicfu, Function1<? super Integer, Unit> action$atomicfu) {
        while (true) {
            int n = handler$atomicfu.get(dispatchReceiver$atomicfu);
            action$atomicfu.invoke((Integer)n);
        }
    }

    private final /* synthetic */ void update$atomicfu(Object dispatchReceiver$atomicfu, AtomicIntegerFieldUpdater handler$atomicfu, Function1<? super Integer, Integer> action$atomicfu) {
        Integer n;
        int n2;
        while (!handler$atomicfu.compareAndSet(dispatchReceiver$atomicfu, n2 = handler$atomicfu.get(dispatchReceiver$atomicfu), ((Number)(n = action$atomicfu.invoke((Integer)n2))).intValue())) {
        }
    }

    static {
        _decisionAndIndex$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decisionAndIndex$volatile");
        _state$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state$volatile");
        _parentHandle$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_parentHandle$volatile");
    }
}

