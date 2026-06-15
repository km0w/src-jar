/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00060\u0004j\u0002`\u0005B\u0005\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000H\u0001\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0019J,\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00028\u00002\u0014\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\r0\u001dH\u0086\b\u00a2\u0006\u0002\u0010\u001eJ0\u0010\u001f\u001a\u0004\u0018\u00018\u00002!\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\r0\u001d\u00a2\u0006\u0002\u0010#J\u000f\u0010$\u001a\u0004\u0018\u00018\u0000H\u0001\u00a2\u0006\u0002\u0010%J\r\u0010&\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010%J\u0015\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\nH\u0002\u00a2\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00028\u0000\u00a2\u0006\u0002\u0010*J\u0015\u0010+\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\u0010H\u0001\u00a2\u0006\u0002\u0010-J$\u0010.\u001a\u0004\u0018\u00018\u00002\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u001dH\u0086\b\u00a2\u0006\u0002\u0010#J\r\u0010/\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010%J\u0011\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u0010H\u0082\u0010J\u0011\u00102\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u0010H\u0082\u0010J\u0018\u00103\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0010H\u0002R\t\u0010\u0007\u001a\u00020\bX\u0082\u0004R\u001a\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u000eR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@BX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u00065"}, d2={"Lkotlinx/coroutines/internal/ThreadSafeHeap;", "T", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "()V", "_size", "Lkotlinx/atomicfu/AtomicInt;", "a", "", "[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "isEmpty", "", "()Z", "value", "", "size", "getSize", "()I", "setSize", "(I)V", "addImpl", "", "node", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "addLast", "addLastIf", "cond", "Lkotlin/Function1;", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;Lkotlin/jvm/functions/Function1;)Z", "find", "predicate", "Lkotlin/ParameterName;", "name", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "firstImpl", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "peek", "realloc", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "remove", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", "removeAtImpl", "index", "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "removeFirstIf", "removeFirstOrNull", "siftDownFrom", "i", "siftUpFrom", "swap", "j", "kotlinx-coroutines-core"})
@InternalCoroutinesApi
@SourceDebugExtension(value={"SMAP\nThreadSafeHeap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n24#2,4:160\n24#2,4:165\n24#2,4:170\n24#2,4:175\n24#2,4:180\n24#2,4:185\n24#2,4:190\n16#3:164\n16#3:169\n16#3:174\n16#3:179\n16#3:184\n16#3:189\n16#3:194\n1#4:195\n*S KotlinDebug\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n33#1:160,4\n41#1:165,4\n43#1:170,4\n51#1:175,4\n60#1:180,4\n63#1:185,4\n72#1:190,4\n33#1:164\n41#1:169\n43#1:174\n51#1:179\n60#1:184\n63#1:189\n72#1:194\n*E\n"})
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>> {
    @Nullable
    private T[] a;
    private volatile /* synthetic */ int _size$volatile;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _size$volatile$FU;

    private final /* synthetic */ int get_size$volatile() {
        return this._size$volatile;
    }

    private final /* synthetic */ void set_size$volatile(int value) {
        this._size$volatile = value;
    }

    public final int getSize() {
        return ThreadSafeHeap._size$volatile$FU.get(this);
    }

    private final void setSize(int value) {
        ThreadSafeHeap._size$volatile$FU.set(this, value);
    }

    public final boolean isEmpty() {
        return this.getSize() == 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public final T find(@NotNull Function1<? super T, Boolean> predicate) {
        T t;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        ThreadSafeHeap threadSafeHeap = this;
        synchronized (threadSafeHeap) {
            T t2;
            block4: {
                boolean bl = false;
                int n = this.getSize();
                for (int i2 = 0; i2 < n; ++i2) {
                    T value;
                    Intrinsics.checkNotNull(this.a != null ? this.a[i2] : null);
                    value = value;
                    if (!predicate.invoke(value).booleanValue()) continue;
                    t2 = value;
                    break block4;
                }
                t2 = null;
            }
            t = t2;
        }
        return t;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public final T peek() {
        T t;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        ThreadSafeHeap threadSafeHeap = this;
        synchronized (threadSafeHeap) {
            boolean bl = false;
            t = this.firstImpl();
        }
        return t;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public final T removeFirstOrNull() {
        T t;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        ThreadSafeHeap threadSafeHeap = this;
        synchronized (threadSafeHeap) {
            boolean bl = false;
            t = this.getSize() > 0 ? (T)this.removeAtImpl(0) : null;
        }
        return t;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Nullable
    public final T removeFirstIf(@NotNull Function1<? super T, Boolean> predicate) {
        block5: {
            boolean $i$f$removeFirstIf = false;
            boolean $i$f$synchronized = false;
            boolean $i$f$synchronizedImpl = false;
            ThreadSafeHeap threadSafeHeap = this;
            // MONITORENTER : threadSafeHeap
            boolean bl = false;
            if (this.firstImpl() != null) break block5;
            T t = null;
            InlineMarker.finallyStart(2);
            // MONITOREXIT : threadSafeHeap
            InlineMarker.finallyEnd(2);
            return t;
        }
        try {
            T t;
            T first2 = t;
            T t2 = predicate.invoke(first2).booleanValue() ? (T)this.removeAtImpl(0) : null;
            return t2;
        }
        finally {
            InlineMarker.finallyStart(1);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void addLast(@NotNull T node) {
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        ThreadSafeHeap threadSafeHeap = this;
        synchronized (threadSafeHeap) {
            boolean bl = false;
            this.addImpl(node);
            Unit unit = Unit.INSTANCE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final boolean addLastIf(@NotNull T node, @NotNull Function1<? super T, Boolean> cond) {
        boolean $i$f$addLastIf = false;
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        ThreadSafeHeap threadSafeHeap = this;
        synchronized (threadSafeHeap) {
            boolean bl;
            try {
                boolean bl2;
                boolean bl3 = false;
                if (cond.invoke(this.firstImpl()).booleanValue()) {
                    this.addImpl(node);
                    bl2 = true;
                } else {
                    bl2 = false;
                }
                bl = bl2;
            }
            finally {
                InlineMarker.finallyStart(1);
                // MONITOREXIT @DISABLED, blocks:[1, 3] lbl20 : MonitorExitStatement: MONITOREXIT : var6_6
                InlineMarker.finallyEnd(1);
            }
            return bl;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final boolean remove(@NotNull T node) {
        boolean $i$f$synchronized = false;
        boolean $i$f$synchronizedImpl = false;
        ThreadSafeHeap threadSafeHeap = this;
        synchronized (threadSafeHeap) {
            boolean bl;
            boolean bl2 = false;
            if (node.getHeap() == null) {
                bl = false;
            } else {
                int index = node.getIndex();
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    boolean bl3 = false;
                    if (!(index >= 0)) {
                        throw new AssertionError();
                    }
                }
                this.removeAtImpl(index);
                bl = true;
            }
            boolean bl4 = bl;
            return bl4;
        }
    }

    @PublishedApi
    @Nullable
    public final T firstImpl() {
        return (T)(this.a != null ? this.a[0] : null);
    }

    /*
     * Unable to fully structure code
     */
    @PublishedApi
    @NotNull
    public final T removeAtImpl(int index) {
        block6: {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                $i$a$-assert-ThreadSafeHeap$removeAtImpl$1 = false;
                if (!(this.getSize() > 0)) {
                    throw new AssertionError();
                }
            }
            Intrinsics.checkNotNull(this.a);
            a = this.a;
            var3_4 = this.getSize();
            this.setSize(var3_4 + -1);
            if (index >= this.getSize()) break block6;
            this.swap(index, this.getSize());
            j = (index - 1) / 2;
            if (index <= 0) ** GOTO lbl-1000
            v0 = a[index];
            Intrinsics.checkNotNull(v0);
            v1 = (Comparable)v0;
            v2 = a[j];
            Intrinsics.checkNotNull(v2);
            if (v1.compareTo(v2) < 0) {
                this.swap(index, j);
                this.siftUpFrom(j);
            } else lbl-1000:
            // 2 sources

            {
                this.siftDownFrom(index);
            }
        }
        v3 = a[this.getSize()];
        Intrinsics.checkNotNull(v3);
        result = v3;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            $i$a$-assert-ThreadSafeHeap$removeAtImpl$2 = false;
            if (!(result.getHeap() == this)) {
                throw new AssertionError();
            }
        }
        result.setHeap(null);
        result.setIndex(-1);
        a[this.getSize()] = null;
        return result;
    }

    @PublishedApi
    public final void addImpl(@NotNull T node) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!(node.getHeap() == null)) {
                throw new AssertionError();
            }
        }
        node.setHeap(this);
        ThreadSafeHeapNode[] a2 = this.realloc();
        int n = this.getSize();
        this.setSize(n + 1);
        int i2 = n;
        a2[i2] = node;
        node.setIndex(i2);
        this.siftUpFrom(i2);
    }

    private final void siftUpFrom(int i2) {
        while (i2 > 0) {
            Intrinsics.checkNotNull(this.a);
            T[] a2 = this.a;
            int j = (i2 - 1) / 2;
            T t = a2[j];
            Intrinsics.checkNotNull(t);
            Comparable comparable = (Comparable)t;
            T t2 = a2[i2];
            Intrinsics.checkNotNull(t2);
            if (comparable.compareTo(t2) <= 0) {
                return;
            }
            this.swap(i2, j);
            i2 = j;
        }
        return;
    }

    private final void siftDownFrom(int i2) {
        int j;
        while ((j = 2 * i2 + 1) < this_.getSize()) {
            Intrinsics.checkNotNull(this_.a);
            T[] a2 = this_.a;
            if (j + 1 < this_.getSize()) {
                T t = a2[j + 1];
                Intrinsics.checkNotNull(t);
                Comparable comparable = (Comparable)t;
                T t2 = a2[j];
                Intrinsics.checkNotNull(t2);
                if (comparable.compareTo(t2) < 0) {
                    ++j;
                }
            }
            T t = a2[i2];
            Intrinsics.checkNotNull(t);
            Comparable comparable = (Comparable)t;
            T t3 = a2[j];
            Intrinsics.checkNotNull(t3);
            if (comparable.compareTo(t3) <= 0) {
                return;
            }
            this_.swap(i2, j);
            ThreadSafeHeap threadSafeHeap = this_;
            int n = j;
            ThreadSafeHeap this_ = threadSafeHeap;
            i2 = n;
        }
        return;
    }

    private final T[] realloc() {
        Object[] objectArray;
        T[] a2 = this.a;
        if (a2 == null) {
            ThreadSafeHeapNode[] threadSafeHeapNodeArray;
            ThreadSafeHeapNode[] it = threadSafeHeapNodeArray = new ThreadSafeHeapNode[4];
            boolean bl = false;
            this.a = it;
            objectArray = threadSafeHeapNodeArray;
        } else if (this.getSize() >= a2.length) {
            T[] TArray = Arrays.copyOf(a2, this.getSize() * 2);
            Intrinsics.checkNotNullExpressionValue(TArray, "copyOf(...)");
            T[] TArray2 = TArray;
            ThreadSafeHeapNode[] it = (ThreadSafeHeapNode[])TArray2;
            boolean bl = false;
            this.a = it;
            objectArray = (ThreadSafeHeapNode[])TArray2;
        } else {
            objectArray = a2;
        }
        return objectArray;
    }

    private final void swap(int i2, int j) {
        Intrinsics.checkNotNull(this.a);
        T[] a2 = this.a;
        T t = a2[j];
        Intrinsics.checkNotNull(t);
        T ni = t;
        T t2 = a2[i2];
        Intrinsics.checkNotNull(t2);
        T nj = t2;
        a2[i2] = ni;
        a2[j] = nj;
        ni.setIndex(i2);
        nj.setIndex(j);
    }

    static {
        _size$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(ThreadSafeHeap.class, "_size$volatile");
    }
}

