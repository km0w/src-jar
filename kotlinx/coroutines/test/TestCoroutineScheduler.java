/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.AbstractLongTimeSource;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.TimeSource;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.test.BackgroundWork;
import kotlinx.coroutines.test.TestCoroutineScheduler;
import kotlinx.coroutines.test.TestCoroutineSchedulerKt;
import kotlinx.coroutines.test.TestDispatchEvent;
import kotlinx.coroutines.test.TestDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001DB\u0005\u00a2\u0006\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0007H\u0007J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#\u00f8\u0001\u0000\u00a2\u0006\u0004\b$\u0010%J\u0006\u0010&\u001a\u00020\u000eJ\u001b\u0010'\u001a\u00020\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0000\u00a2\u0006\u0002\b+J\u0017\u0010,\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020*H\u0000\u00a2\u0006\u0002\b.J\u0010\u0010/\u001a\u00020\u000eH\u0080@\u00a2\u0006\u0004\b0\u00101JM\u00102\u001a\u000203\"\b\b\u0000\u00104*\u00020\u00132\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u0002H42\u0006\u00109\u001a\u00020:2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u0002H4\u0012\u0004\u0012\u00020*0<H\u0000\u00a2\u0006\u0004\b=\u0010>J\u0006\u0010?\u001a\u00020\u000eJ\u0015\u0010@\u001a\u00020\u000e2\u0006\u00109\u001a\u00020:H\u0000\u00a2\u0006\u0002\bAJ\u001b\u0010B\u001a\u00020*2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0000\u00a2\u0006\u0002\bCR\t\u0010\u0004\u001a\u00020\u0005X\u0082\u0004R&\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0087\u000e\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00060\u0013j\u0002`\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00178@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00178@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006E"}, d2={"Lkotlinx/coroutines/test/TestCoroutineScheduler;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlin/coroutines/CoroutineContext$Element;", "()V", "count", "Lkotlinx/atomicfu/AtomicLong;", "<set-?>", "", "currentTime", "getCurrentTime$annotations", "getCurrentTime", "()J", "dispatchEvents", "Lkotlinx/coroutines/channels/Channel;", "", "dispatchEventsForeground", "events", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/test/TestDispatchEvent;", "", "lock", "Lkotlinx/coroutines/internal/SynchronizedObject;", "onDispatchEvent", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnDispatchEvent$kotlinx_coroutines_test", "()Lkotlinx/coroutines/selects/SelectClause1;", "onDispatchEventForeground", "getOnDispatchEventForeground$kotlinx_coroutines_test", "timeSource", "Lkotlin/time/TimeSource$WithComparableMarks;", "getTimeSource", "()Lkotlin/time/TimeSource$WithComparableMarks;", "advanceTimeBy", "delayTimeMillis", "delayTime", "Lkotlin/time/Duration;", "advanceTimeBy-LRDsOJo", "(J)V", "advanceUntilIdle", "advanceUntilIdleOr", "condition", "Lkotlin/Function0;", "", "advanceUntilIdleOr$kotlinx_coroutines_test", "isIdle", "strict", "isIdle$kotlinx_coroutines_test", "receiveDispatchEvent", "receiveDispatchEvent$kotlinx_coroutines_test", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerEvent", "Lkotlinx/coroutines/DisposableHandle;", "T", "dispatcher", "Lkotlinx/coroutines/test/TestDispatcher;", "timeDeltaMillis", "marker", "context", "Lkotlin/coroutines/CoroutineContext;", "isCancelled", "Lkotlin/Function1;", "registerEvent$kotlinx_coroutines_test", "(Lkotlinx/coroutines/test/TestDispatcher;JLjava/lang/Object;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "runCurrent", "sendDispatchEvent", "sendDispatchEvent$kotlinx_coroutines_test", "tryRunNextTaskUnless", "tryRunNextTaskUnless$kotlinx_coroutines_test", "Key", "kotlinx-coroutines-test"})
@SourceDebugExtension(value={"SMAP\nTestCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestCoroutineScheduler.kt\nkotlinx/coroutines/test/TestCoroutineScheduler\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n1#1,277:1\n24#2,4:278\n24#2,4:284\n24#2,4:289\n24#2,4:294\n24#2,4:299\n24#2,4:305\n24#2,4:317\n24#2,4:323\n24#2,4:335\n24#2,4:340\n16#3:282\n16#3:288\n16#3:293\n16#3:298\n16#3:303\n16#3:309\n16#3:321\n16#3:327\n16#3:339\n16#3:344\n1#4:283\n51#5:304\n52#5,7:310\n51#5:322\n52#5,7:328\n*S KotlinDebug\n*F\n+ 1 TestCoroutineScheduler.kt\nkotlinx/coroutines/test/TestCoroutineScheduler\n*L\n45#1:278,4\n71#1:284,4\n91#1:289,4\n127#1:294,4\n129#1:299,4\n130#1:305,4\n166#1:317,4\n168#1:323,4\n189#1:335,4\n79#1:340,4\n45#1:282\n71#1:288\n91#1:293\n127#1:298\n129#1:303\n130#1:309\n166#1:321\n168#1:327\n189#1:339\n79#1:344\n130#1:304\n130#1:310,7\n168#1:322\n168#1:328,7\n*E\n"})
public final class TestCoroutineScheduler
extends AbstractCoroutineContextElement
implements CoroutineContext.Element {
    @NotNull
    public static final Key Key = new Key(null);
    @NotNull
    private final ThreadSafeHeap<TestDispatchEvent<Object>> events = new ThreadSafeHeap();
    @NotNull
    private final Object lock = new Object();
    private volatile /* synthetic */ long count$volatile;
    private long currentTime;
    @NotNull
    private final Channel<Unit> dispatchEventsForeground = ChannelKt.Channel$default(-1, null, null, 6, null);
    @NotNull
    private final Channel<Unit> dispatchEvents = ChannelKt.Channel$default(-1, null, null, 6, null);
    @NotNull
    private final TimeSource.WithComparableMarks timeSource;
    private static final /* synthetic */ AtomicLongFieldUpdater count$volatile$FU;

    public TestCoroutineScheduler() {
        super(Key);
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.timeSource = new AbstractLongTimeSource(this, durationUnit){
            final /* synthetic */ TestCoroutineScheduler this$0;
            {
                this.this$0 = $receiver;
                super($super_call_param$1);
            }

            protected long read() {
                return this.this$0.getCurrentTime();
            }
        };
    }

    private final /* synthetic */ long getCount$volatile() {
        return this.count$volatile;
    }

    private final /* synthetic */ void setCount$volatile(long value) {
        this.count$volatile = value;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final long getCurrentTime() {
        long l;
        Object lock$iv = this.lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            boolean bl = false;
            l = this.currentTime;
        }
        return l;
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void getCurrentTime$annotations() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final <T> DisposableHandle registerEvent$kotlinx_coroutines_test(@NotNull TestDispatcher dispatcher, long timeDeltaMillis, @NotNull T marker, @NotNull CoroutineContext context, @NotNull Function1<? super T, Boolean> isCancelled) {
        DisposableHandle disposableHandle;
        if (!(timeDeltaMillis >= 0L)) {
            boolean bl = false;
            String string = "Attempted scheduling an event earlier in time (with the time delta " + timeDeltaMillis + ')';
            throw new IllegalArgumentException(string.toString());
        }
        TestCoroutineSchedulerKt.checkSchedulerInContext(this, context);
        long count2 = TestCoroutineScheduler.count$volatile$FU.getAndIncrement(this);
        boolean isForeground = context.get(BackgroundWork.INSTANCE) == null;
        Object lock$iv = this.lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            boolean bl = false;
            long time = TestCoroutineSchedulerKt.access$addClamping(this.getCurrentTime(), timeDeltaMillis);
            Intrinsics.checkNotNull(marker, "null cannot be cast to non-null type kotlin.Any");
            TestDispatchEvent<T> event2 = new TestDispatchEvent<T>(dispatcher, count2, time, marker, isForeground, new Function0<Boolean>(isCancelled, marker){
                final /* synthetic */ Function1<T, Boolean> $isCancelled;
                final /* synthetic */ T $marker;
                {
                    this.$isCancelled = $isCancelled;
                    this.$marker = $marker;
                    super(0);
                }

                @NotNull
                public final Boolean invoke() {
                    return this.$isCancelled.invoke(this.$marker);
                }
            });
            this.events.addLast((TestDispatchEvent<Object>)event2);
            this.sendDispatchEvent$kotlinx_coroutines_test(context);
            disposableHandle = () -> TestCoroutineScheduler.registerEvent$lambda$4$lambda$3(this, event2);
        }
        return disposableHandle;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final boolean tryRunNextTaskUnless$kotlinx_coroutines_test(@NotNull Function0<Boolean> condition) {
        TestDispatchEvent<Object> testDispatchEvent;
        Object lock$iv = this.lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            TestDispatchEvent<Object> testDispatchEvent2;
            block7: {
                block6: {
                    boolean bl = false;
                    if (!condition.invoke().booleanValue()) break block6;
                    boolean bl2 = false;
                    return bl2;
                }
                if (this.events.removeFirstOrNull() != null) break block7;
                boolean bl = false;
                return bl;
            }
            TestDispatchEvent<Object> event2 = testDispatchEvent2;
            if (this.getCurrentTime() > event2.time) {
                TestCoroutineSchedulerKt.access$currentTimeAheadOfEvents();
                throw new KotlinNothingValueException();
            }
            this.currentTime = event2.time;
            testDispatchEvent = event2;
        }
        TestDispatchEvent<Object> event3 = testDispatchEvent;
        event3.dispatcher.processEvent$kotlinx_coroutines_test(event3.marker);
        return true;
    }

    public final void advanceUntilIdle() {
        this.advanceUntilIdleOr$kotlinx_coroutines_test(new Function0<Boolean>(this){
            final /* synthetic */ TestCoroutineScheduler this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            @NotNull
            public final Boolean invoke() {
                return TestCoroutineSchedulerKt.access$none(TestCoroutineScheduler.access$getEvents$p(this.this$0), advanceUntilIdle.1.INSTANCE);
            }
        });
    }

    public final void advanceUntilIdleOr$kotlinx_coroutines_test(@NotNull Function0<Boolean> condition) {
        while (this.tryRunNextTaskUnless$kotlinx_coroutines_test(condition)) {
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void runCurrent() {
        long l;
        Object lock$iv = this.lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            boolean bl = false;
            l = this.getCurrentTime();
        }
        long timeMark = l;
        while (true) {
            TestDispatchEvent testDispatchEvent;
            Object lock$iv2 = this.lock;
            boolean $i$f$synchronized2 = false;
            boolean $i$f$synchronizedImpl2 = false;
            Object object2 = lock$iv2;
            synchronized (object2) {
                TestDispatchEvent<Object> testDispatchEvent2;
                boolean bl = false;
                ThreadSafeHeap<TestDispatchEvent<Object>> this_$iv = this.events;
                boolean $i$f$removeFirstIf = false;
                boolean $i$f$synchronized3 = false;
                boolean $i$f$synchronizedImpl3 = false;
                ThreadSafeHeap<TestDispatchEvent<Object>> threadSafeHeap = this_$iv;
                synchronized (threadSafeHeap) {
                    TestDispatchEvent<Object> testDispatchEvent3;
                    TestDispatchEvent<Object> first$iv;
                    block12: {
                        boolean bl2 = false;
                        if (this_$iv.firstImpl() != null) break block12;
                        TestDispatchEvent<Object> testDispatchEvent4 = null;
                        // MONITOREXIT @DISABLED, blocks:[1, 2, 5, 6, 10] lbl40 : MonitorExitStatement: MONITOREXIT : var14_17
                        testDispatchEvent2 = testDispatchEvent4;
                    }
                    TestDispatchEvent<Object> it = first$iv = testDispatchEvent3;
                    boolean bl3 = false;
                    TestDispatchEvent<Object> testDispatchEvent5 = it.time <= timeMark ? this_$iv.removeAtImpl(0) : null;
                    // MONITOREXIT @DISABLED, blocks:[1, 3, 5, 6, 10] lbl47 : MonitorExitStatement: MONITOREXIT : var14_17
                    testDispatchEvent2 = testDispatchEvent5;
                }
                if ((TestDispatchEvent)testDispatchEvent2 == null) {
                    return;
                }
            }
            TestDispatchEvent event2 = testDispatchEvent;
            event2.dispatcher.processEvent$kotlinx_coroutines_test(event2.marker);
        }
    }

    @ExperimentalCoroutinesApi
    public final void advanceTimeBy(long delayTimeMillis) {
        this.advanceTimeBy-LRDsOJo(DurationKt.toDuration(delayTimeMillis, DurationUnit.MILLISECONDS));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void advanceTimeBy-LRDsOJo(long delayTime) {
        if (!(!Duration.isNegative-impl(delayTime))) {
            boolean bl = false;
            String string = "Can not advance time by a negative delay: " + Duration.toString-impl(delayTime);
            throw new IllegalArgumentException(string.toString());
        }
        long startingTime = this.getCurrentTime();
        long targetTime = TestCoroutineSchedulerKt.access$addClamping(startingTime, Duration.getInWholeMilliseconds-impl(delayTime));
        while (true) {
            TestDispatchEvent testDispatchEvent;
            Object lock$iv = this.lock;
            boolean $i$f$synchronized = false;
            boolean $i$f$synchronizedImpl = false;
            Object object = lock$iv;
            synchronized (object) {
                TestDispatchEvent<Object> testDispatchEvent2;
                boolean bl = false;
                long timeMark = this.getCurrentTime();
                ThreadSafeHeap<TestDispatchEvent<Object>> this_$iv = this.events;
                boolean $i$f$removeFirstIf = false;
                boolean $i$f$synchronized2 = false;
                boolean $i$f$synchronizedImpl2 = false;
                ThreadSafeHeap<TestDispatchEvent<Object>> threadSafeHeap = this_$iv;
                synchronized (threadSafeHeap) {
                    TestDispatchEvent<Object> testDispatchEvent3;
                    TestDispatchEvent<Object> first$iv;
                    block11: {
                        boolean bl2 = false;
                        if (this_$iv.firstImpl() != null) break block11;
                        TestDispatchEvent<Object> testDispatchEvent4 = null;
                        // MONITOREXIT @DISABLED, blocks:[0, 1, 3, 4, 7] lbl31 : MonitorExitStatement: MONITOREXIT : var19_17
                        testDispatchEvent2 = testDispatchEvent4;
                    }
                    TestDispatchEvent<Object> it = first$iv = testDispatchEvent3;
                    boolean bl3 = false;
                    TestDispatchEvent<Object> testDispatchEvent5 = targetTime > it.time ? this_$iv.removeAtImpl(0) : null;
                    // MONITOREXIT @DISABLED, blocks:[0, 2, 3, 4, 7] lbl38 : MonitorExitStatement: MONITOREXIT : var19_17
                    testDispatchEvent2 = testDispatchEvent5;
                }
                TestDispatchEvent event2 = testDispatchEvent2;
                if (event2 == null) {
                    this.currentTime = targetTime;
                    return;
                }
                if (timeMark > event2.time) {
                    TestCoroutineSchedulerKt.access$currentTimeAheadOfEvents();
                    throw new KotlinNothingValueException();
                }
                this.currentTime = event2.time;
                testDispatchEvent = event2;
            }
            TestDispatchEvent event3 = testDispatchEvent;
            event3.dispatcher.processEvent$kotlinx_coroutines_test(event3.marker);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final boolean isIdle$kotlinx_coroutines_test(boolean strict) {
        boolean bl;
        Object lock$iv = this.lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            boolean bl2 = false;
            bl = strict ? this.events.isEmpty() : TestCoroutineSchedulerKt.access$none(this.events, isIdle.1.1.INSTANCE);
        }
        return bl;
    }

    public static /* synthetic */ boolean isIdle$kotlinx_coroutines_test$default(TestCoroutineScheduler testCoroutineScheduler, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = true;
        }
        return testCoroutineScheduler.isIdle$kotlinx_coroutines_test(bl);
    }

    public final void sendDispatchEvent$kotlinx_coroutines_test(@NotNull CoroutineContext context) {
        this.dispatchEvents.trySend-JP2dKIU(Unit.INSTANCE);
        if (context.get(BackgroundWork.INSTANCE) != BackgroundWork.INSTANCE) {
            this.dispatchEventsForeground.trySend-JP2dKIU(Unit.INSTANCE);
        }
    }

    @Nullable
    public final Object receiveDispatchEvent$kotlinx_coroutines_test(@NotNull Continuation<? super Unit> $completion) {
        Object object = this.dispatchEvents.receive($completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final SelectClause1<Unit> getOnDispatchEvent$kotlinx_coroutines_test() {
        return this.dispatchEvents.getOnReceive();
    }

    @NotNull
    public final SelectClause1<Unit> getOnDispatchEventForeground$kotlinx_coroutines_test() {
        return this.dispatchEventsForeground.getOnReceive();
    }

    @NotNull
    public final TimeSource.WithComparableMarks getTimeSource() {
        return this.timeSource;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final void registerEvent$lambda$4$lambda$3(TestCoroutineScheduler this$0, TestDispatchEvent $event) {
        Object lock$iv = this$0.lock;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        Object object = lock$iv;
        synchronized (object) {
            boolean bl = false;
            this$0.events.remove((TestDispatchEvent<Object>)((ThreadSafeHeapNode)$event));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final /* synthetic */ ThreadSafeHeap access$getEvents$p(TestCoroutineScheduler $this) {
        return $this.events;
    }

    static {
        count$volatile$FU = AtomicLongFieldUpdater.newUpdater(TestCoroutineScheduler.class, "count$volatile");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Lkotlinx/coroutines/test/TestCoroutineScheduler$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/test/TestCoroutineScheduler;", "()V", "kotlinx-coroutines-test"})
    public static final class Key
    implements CoroutineContext.Key<TestCoroutineScheduler> {
        private Key() {
        }

        public /* synthetic */ Key(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

