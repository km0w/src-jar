/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlinx.coroutines.sync.SemaphoreSegment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0017Jb\u0010\u0016\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0019\u001a\u0002H\u00182!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u0011H\u0018\u00a2\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001d0\u00122!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u0011H\u0018\u00a2\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0012H\u0083\b\u00a2\u0006\u0002\u0010\u001fJ\u0016\u0010\u0016\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140 H\u0005J\u000e\u0010!\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\u0014H\u0002J\b\u0010%\u001a\u00020\u0003H\u0002J\u001e\u0010&\u001a\u00020\u00142\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0004J\b\u0010+\u001a\u00020\u0014H\u0016J\b\u0010,\u001a\u00020\u001dH\u0016J\b\u0010-\u001a\u00020\u001dH\u0002J\f\u0010.\u001a\u00020\u001d*\u00020*H\u0002R\t\u0010\u0006\u001a\u00020\u0007X\u0082\u0004R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\t\u0010\r\u001a\u00020\fX\u0082\u0004R\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a8\u0006/"}, d2={"Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Semaphore;", "permits", "", "acquiredPermits", "(II)V", "_availablePermits", "Lkotlinx/atomicfu/AtomicInt;", "availablePermits", "getAvailablePermits", "()I", "deqIdx", "Lkotlinx/atomicfu/AtomicLong;", "enqIdx", "head", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "onCancellationRelease", "Lkotlin/Function1;", "", "", "tail", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "waiter", "suspend", "Lkotlin/ParameterName;", "name", "", "onAcquired", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CancellableContinuation;", "acquireSlowPath", "addAcquireToQueue", "Lkotlinx/coroutines/Waiter;", "coerceAvailablePermitsAtMaximum", "decPermits", "onAcquireRegFunction", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "ignoredParam", "", "release", "tryAcquire", "tryResumeNextFromQueue", "tryResumeAcquire", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 5 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n1#1,392:1\n200#1,10:406\n200#1,10:416\n1#2:393\n336#3,12:394\n68#4,3:426\n42#4,8:429\n68#4,3:440\n42#4,8:443\n370#5:437\n370#5:438\n362#5:439\n373#5:451\n362#5:452\n370#5:453\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreImpl\n*L\n192#1:406,10\n216#1:416,10\n182#1:394,12\n284#1:426,3\n284#1:429,8\n317#1:440,3\n317#1:443,8\n288#1:437\n294#1:438\n308#1:439\n323#1:451\n329#1:452\n332#1:453\n*E\n"})
public class SemaphoreImpl
implements Semaphore {
    private final int permits;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ Object tail$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ int _availablePermits$volatile;
    @NotNull
    private final Function1<Throwable, Unit> onCancellationRelease;
    private static final /* synthetic */ AtomicReferenceFieldUpdater head$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater deqIdx$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater tail$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater enqIdx$volatile$FU;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _availablePermits$volatile$FU;

    public SemaphoreImpl(int permits, int acquiredPermits) {
        this.permits = permits;
        if (!(this.permits > 0)) {
            boolean $i$a$-require-SemaphoreImpl$32 = false;
            String $i$a$-require-SemaphoreImpl$32 = "Semaphore should have at least 1 permit, but had " + this.permits;
            throw new IllegalArgumentException($i$a$-require-SemaphoreImpl$32.toString());
        }
        if (!(0 <= acquiredPermits ? acquiredPermits <= this.permits : false)) {
            boolean bl = false;
            String string = "The number of acquired permits should be in 0.." + this.permits;
            throw new IllegalArgumentException(string.toString());
        }
        SemaphoreSegment s = new SemaphoreSegment(0L, null, 2);
        this.head$volatile = s;
        this.tail$volatile = s;
        this._availablePermits$volatile = this.permits - acquiredPermits;
        this.onCancellationRelease = new Function1<Throwable, Unit>(this){
            final /* synthetic */ SemaphoreImpl this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final void invoke(@NotNull Throwable throwable) {
                this.this$0.release();
            }
        };
    }

    private final /* synthetic */ Object getHead$volatile() {
        return this.head$volatile;
    }

    private final /* synthetic */ void setHead$volatile(Object value) {
        this.head$volatile = value;
    }

    private final /* synthetic */ long getDeqIdx$volatile() {
        return this.deqIdx$volatile;
    }

    private final /* synthetic */ void setDeqIdx$volatile(long value) {
        this.deqIdx$volatile = value;
    }

    private final /* synthetic */ Object getTail$volatile() {
        return this.tail$volatile;
    }

    private final /* synthetic */ void setTail$volatile(Object value) {
        this.tail$volatile = value;
    }

    private final /* synthetic */ long getEnqIdx$volatile() {
        return this.enqIdx$volatile;
    }

    private final /* synthetic */ void setEnqIdx$volatile(long value) {
        this.enqIdx$volatile = value;
    }

    private final /* synthetic */ int get_availablePermits$volatile() {
        return this._availablePermits$volatile;
    }

    private final /* synthetic */ void set_availablePermits$volatile(int value) {
        this._availablePermits$volatile = value;
    }

    @Override
    public int getAvailablePermits() {
        return Math.max(SemaphoreImpl._availablePermits$volatile$FU.get(this), 0);
    }

    @Override
    public boolean tryAcquire() {
        while (true) {
            int p;
            if ((p = SemaphoreImpl._availablePermits$volatile$FU.get(this)) > this.permits) {
                this.coerceAvailablePermitsAtMaximum();
                continue;
            }
            if (p <= 0) {
                return false;
            }
            if (SemaphoreImpl._availablePermits$volatile$FU.compareAndSet(this, p, p - 1)) break;
        }
        return true;
    }

    @Override
    @Nullable
    public Object acquire(@NotNull Continuation<? super Unit> $completion) {
        return SemaphoreImpl.acquire$suspendImpl(this, $completion);
    }

    static /* synthetic */ Object acquire$suspendImpl(SemaphoreImpl $this, Continuation<? super Unit> $completion) {
        int p = $this.decPermits();
        if (p > 0) {
            return Unit.INSTANCE;
        }
        Object object = $this.acquireSlowPath($completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object acquireSlowPath(Continuation<? super Unit> $completion) {
        boolean $i$f$suspendCancellableCoroutineReusable = false;
        Continuation<? super Unit> uCont$iv = $completion;
        boolean bl = false;
        CancellableContinuationImpl<? super Unit> cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(uCont$iv));
        try {
            CancellableContinuationImpl<? super Unit> cont = cancellable$iv;
            boolean bl2 = false;
            if (!this.addAcquireToQueue(cont)) {
                this.acquire((CancellableContinuation<? super Unit>)cont);
            }
        }
        catch (Throwable e$iv) {
            cancellable$iv.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw e$iv;
        }
        Object object = cancellable$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    protected final void acquire(@NotNull CancellableContinuation<? super Unit> waiter) {
        CancellableContinuation<? super Unit> cont;
        SemaphoreImpl this_$iv = this;
        boolean $i$f$acquire = false;
        do {
            int p$iv;
            if ((p$iv = this_$iv.decPermits()) > 0) {
                cont = waiter;
                boolean bl = false;
                cont.resume(Unit.INSTANCE, this.onCancellationRelease);
                break;
            }
            cont = waiter;
            boolean bl = false;
            Intrinsics.checkNotNull(cont, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
        } while (!this.addAcquireToQueue((Waiter)((Object)cont)));
    }

    private final <W> void acquire(W waiter, Function1<? super W, Boolean> suspend, Function1<? super W, Unit> onAcquired) {
        boolean $i$f$acquire = false;
        do {
            int p;
            if ((p = this.decPermits()) <= 0) continue;
            onAcquired.invoke(waiter);
            return;
        } while (!suspend.invoke(waiter).booleanValue());
    }

    protected final void onAcquireRegFunction(@NotNull SelectInstance<?> select, @Nullable Object ignoredParam) {
        SelectInstance<?> s;
        SemaphoreImpl this_$iv = this;
        boolean $i$f$acquire = false;
        do {
            int p$iv;
            if ((p$iv = this_$iv.decPermits()) > 0) {
                s = select;
                boolean bl = false;
                s.selectInRegistrationPhase(Unit.INSTANCE);
                break;
            }
            s = select;
            boolean bl = false;
            Intrinsics.checkNotNull(s, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
        } while (!this.addAcquireToQueue((Waiter)((Object)s)));
    }

    private final int decPermits() {
        int p;
        while ((p = SemaphoreImpl._availablePermits$volatile$FU.getAndDecrement(this)) > this.permits) {
        }
        return p;
    }

    @Override
    public void release() {
        do {
            int p;
            if ((p = SemaphoreImpl._availablePermits$volatile$FU.getAndIncrement(this)) >= this.permits) {
                this.coerceAvailablePermitsAtMaximum();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (p < 0) continue;
            return;
        } while (!this.tryResumeNextFromQueue());
    }

    private final void coerceAvailablePermitsAtMaximum() {
        int cur;
        while ((cur = SemaphoreImpl._availablePermits$volatile$FU.get(this)) > this.permits && !SemaphoreImpl._availablePermits$volatile$FU.compareAndSet(this, cur, this.permits)) {
        }
    }

    /*
     * WARNING - void declaration
     */
    private final boolean addAcquireToQueue(Waiter waiter) {
        Object this_$iv;
        Object s$iv;
        SemaphoreSegment curTail = (SemaphoreSegment)SemaphoreImpl.tail$volatile$FU.get(this);
        long enqIdx = SemaphoreImpl.enqIdx$volatile$FU.getAndIncrement(this);
        KFunction createNewSegment2 = addAcquireToQueue.createNewSegment.1.INSTANCE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = SemaphoreImpl.tail$volatile$FU;
        long id$iv22 = enqIdx / (long)SemaphoreKt.access$getSEGMENT_SIZE$p();
        while (!SegmentOrClosed.isClosed-impl(s$iv = ConcurrentLinkedListKt.findSegmentInternal((Segment)curTail, id$iv22, (Function2)((Object)createNewSegment2)))) {
            boolean bl;
            Object to$iv$iv = SegmentOrClosed.getSegment-impl(s$iv);
            while (true) {
                void handler$atomicfu$iv;
                Segment cur$iv$iv = (Segment)handler$atomicfu$iv.get(this);
                boolean bl2 = false;
                if (cur$iv$iv.id >= ((Segment)to$iv$iv).id) {
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).tryIncPointers$kotlinx_coroutines_core()) {
                    bl = false;
                    break;
                }
                if (handler$atomicfu$iv.compareAndSet(this, cur$iv$iv, to$iv$iv)) {
                    if (cur$iv$iv.decPointers$kotlinx_coroutines_core()) {
                        cur$iv$iv.remove();
                    }
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).decPointers$kotlinx_coroutines_core()) continue;
                ((ConcurrentLinkedListNode)to$iv$iv).remove();
            }
            if (!bl) continue;
        }
        SemaphoreSegment segment = (SemaphoreSegment)SegmentOrClosed.getSegment-impl(s$iv);
        int i2 = (int)(enqIdx % (long)SemaphoreKt.access$getSEGMENT_SIZE$p());
        SemaphoreSegment id$iv22 = segment;
        Symbol expected$iv = null;
        boolean $i$f$cas = false;
        if (((SemaphoreSegment)this_$iv).getAcquirers().compareAndSet(i2, expected$iv, waiter)) {
            waiter.invokeOnCancellation(segment, i2);
            return true;
        }
        this_$iv = segment;
        expected$iv = SemaphoreKt.access$getPERMIT$p();
        Symbol value$iv = SemaphoreKt.access$getTAKEN$p();
        boolean $i$f$cas2 = false;
        if (((SemaphoreSegment)this_$iv).getAcquirers().compareAndSet(i2, expected$iv, value$iv)) {
            this_$iv = waiter;
            if (this_$iv instanceof CancellableContinuation) {
                Intrinsics.checkNotNull(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                CancellableContinuation cfr_ignored_0 = (CancellableContinuation)((Object)waiter);
                ((CancellableContinuation)((Object)waiter)).resume(Unit.INSTANCE, this.onCancellationRelease);
            } else if (this_$iv instanceof SelectInstance) {
                ((SelectInstance)((Object)waiter)).selectInRegistrationPhase(Unit.INSTANCE);
            } else {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            return true;
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            SemaphoreSegment this_$iv2 = segment;
            boolean $i$f$get = false;
            if (!(this_$iv2.getAcquirers().get(i2) == SemaphoreKt.access$getBROKEN$p())) {
                throw new AssertionError();
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean tryResumeNextFromQueue() {
        void this_$iv222;
        Object to$iv$iv;
        Object s$iv;
        SemaphoreSegment curHead = (SemaphoreSegment)SemaphoreImpl.head$volatile$FU.get(this);
        long deqIdx = SemaphoreImpl.deqIdx$volatile$FU.getAndIncrement(this);
        long id = deqIdx / (long)SemaphoreKt.access$getSEGMENT_SIZE$p();
        KFunction createNewSegment2 = tryResumeNextFromQueue.createNewSegment.1.INSTANCE;
        AtomicReferenceFieldUpdater handler$atomicfu$iv = SemaphoreImpl.head$volatile$FU;
        while (!SegmentOrClosed.isClosed-impl(s$iv = ConcurrentLinkedListKt.findSegmentInternal((Segment)curHead, id, (Function2)((Object)createNewSegment2)))) {
            boolean bl;
            to$iv$iv = SegmentOrClosed.getSegment-impl(s$iv);
            while (true) {
                Segment cur$iv$iv = (Segment)handler$atomicfu$iv.get(this);
                boolean bl2 = false;
                if (cur$iv$iv.id >= ((Segment)to$iv$iv).id) {
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).tryIncPointers$kotlinx_coroutines_core()) {
                    bl = false;
                    break;
                }
                if (handler$atomicfu$iv.compareAndSet(this, cur$iv$iv, to$iv$iv)) {
                    if (cur$iv$iv.decPointers$kotlinx_coroutines_core()) {
                        cur$iv$iv.remove();
                    }
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).decPointers$kotlinx_coroutines_core()) continue;
                ((ConcurrentLinkedListNode)to$iv$iv).remove();
            }
            if (!bl) continue;
        }
        SemaphoreSegment segment = (SemaphoreSegment)SegmentOrClosed.getSegment-impl(s$iv);
        segment.cleanPrev();
        if (segment.id > id) {
            return false;
        }
        int i2 = (int)(deqIdx % (long)SemaphoreKt.access$getSEGMENT_SIZE$p());
        to$iv$iv = segment;
        Symbol value$iv222 = SemaphoreKt.access$getPERMIT$p();
        boolean $i$f$getAndSet = false;
        Symbol cellState = this_$iv222.getAcquirers().getAndSet(i2, value$iv222);
        if (cellState == null) {
            void expected$iv;
            int this_$iv222 = SemaphoreKt.access$getMAX_SPIN_CYCLES$p();
            int value$iv222 = 0;
            while (value$iv222 < this_$iv222) {
                int it = value$iv222++;
                boolean bl = false;
                SemaphoreSegment this_$iv = segment;
                boolean $i$f$get = false;
                if (this_$iv.getAcquirers().get(i2) != SemaphoreKt.access$getTAKEN$p()) continue;
                return true;
            }
            SemaphoreSegment this_$iv222 = segment;
            Symbol value$iv222 = SemaphoreKt.access$getPERMIT$p();
            Symbol value$iv = SemaphoreKt.access$getBROKEN$p();
            boolean $i$f$cas = false;
            return !this_$iv222.getAcquirers().compareAndSet(i2, expected$iv, value$iv);
        }
        if (cellState == SemaphoreKt.access$getCANCELLED$p()) {
            return false;
        }
        return this.tryResumeAcquire(cellState);
    }

    private final boolean tryResumeAcquire(Object $this$tryResumeAcquire) {
        boolean bl;
        Object object = $this$tryResumeAcquire;
        if (object instanceof CancellableContinuation) {
            Intrinsics.checkNotNull($this$tryResumeAcquire, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            CancellableContinuation cfr_ignored_0 = (CancellableContinuation)$this$tryResumeAcquire;
            Object token2 = ((CancellableContinuation)$this$tryResumeAcquire).tryResume(Unit.INSTANCE, null, this.onCancellationRelease);
            if (token2 != null) {
                ((CancellableContinuation)$this$tryResumeAcquire).completeResume(token2);
                bl = true;
            } else {
                bl = false;
            }
        } else if (object instanceof SelectInstance) {
            bl = ((SelectInstance)$this$tryResumeAcquire).trySelect(this, Unit.INSTANCE);
        } else {
            throw new IllegalStateException(("unexpected: " + $this$tryResumeAcquire).toString());
        }
        return bl;
    }

    public static final /* synthetic */ Object access$acquireSlowPath(SemaphoreImpl $this, Continuation $completion) {
        return $this.acquireSlowPath($completion);
    }

    static {
        head$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head$volatile");
        deqIdx$volatile$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx$volatile");
        tail$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail$volatile");
        enqIdx$volatile$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx$volatile");
        _availablePermits$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits$volatile");
    }
}

