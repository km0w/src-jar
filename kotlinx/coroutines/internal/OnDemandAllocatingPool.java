/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fJ\r\u0010\u0010\u001a\u00020\u0011H\u0000\u00a2\u0006\u0002\b\u0012J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\t\u0010\u0014\u001a\u00020\u0004H\u0082\bJ\r\u0010\u0015\u001a\u00020\r*\u00020\u0004H\u0082\bR\t\u0010\b\u001a\u00020\tX\u0082\u0004R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000bX\u0082\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lkotlinx/coroutines/internal/OnDemandAllocatingPool;", "T", "", "maxCapacity", "", "create", "Lkotlin/Function1;", "(ILkotlin/jvm/functions/Function1;)V", "controlState", "Lkotlinx/atomicfu/AtomicInt;", "elements", "Lkotlinx/atomicfu/AtomicArray;", "allocate", "", "close", "", "stateRepresentation", "", "stateRepresentation$kotlinx_coroutines_core", "toString", "tryForbidNewElements", "isClosed", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nOnDemandAllocatingPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnDemandAllocatingPool.kt\nkotlinx/coroutines/internal/OnDemandAllocatingPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 OnDemandAllocatingPool.kt\nkotlinx/coroutines/internal/OnDemandAllocatingPoolKt\n*L\n1#1,103:1\n37#1:104\n37#1:105\n28#1,10:106\n37#1:126\n1549#2:116\n1620#2,2:117\n1622#2:121\n1549#2:122\n1620#2,3:123\n97#3,2:119\n*S KotlinDebug\n*F\n+ 1 OnDemandAllocatingPool.kt\nkotlinx/coroutines/internal/OnDemandAllocatingPool\n*L\n31#1:104\n50#1:105\n72#1:106,10\n88#1:126\n73#1:116\n73#1:117,2\n73#1:121\n87#1:122\n87#1:123,3\n75#1:119,2\n*E\n"})
public final class OnDemandAllocatingPool<T> {
    private final int maxCapacity;
    @NotNull
    private final Function1<Integer, T> create;
    private volatile /* synthetic */ int controlState$volatile;
    private final /* synthetic */ AtomicReferenceArray elements;
    private static final /* synthetic */ AtomicIntegerFieldUpdater controlState$volatile$FU;

    public OnDemandAllocatingPool(int maxCapacity, @NotNull Function1<? super Integer, ? extends T> create2) {
        this.maxCapacity = maxCapacity;
        this.create = create2;
        this.elements = new AtomicReferenceArray(this.maxCapacity);
    }

    private final /* synthetic */ int getControlState$volatile() {
        return this.controlState$volatile;
    }

    private final /* synthetic */ void setControlState$volatile(int value) {
        this.controlState$volatile = value;
    }

    private final /* synthetic */ AtomicReferenceArray getElements() {
        return this.elements;
    }

    private final int tryForbidNewElements() {
        int it;
        boolean $i$f$tryForbidNewElements = false;
        OnDemandAllocatingPool onDemandAllocatingPool = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = OnDemandAllocatingPool.controlState$volatile$FU;
        do {
            it = handler$atomicfu$iv.get(this);
            boolean bl = false;
            OnDemandAllocatingPool onDemandAllocatingPool2 = this;
            int $this$isClosed$iv = it;
            boolean $i$f$isClosed = false;
            if (!(($this$isClosed$iv & Integer.MIN_VALUE) != 0)) continue;
            return 0;
        } while (!OnDemandAllocatingPool.controlState$volatile$FU.compareAndSet(this, it, it | Integer.MIN_VALUE));
        return it;
    }

    private final boolean isClosed(int $this$isClosed) {
        boolean $i$f$isClosed = false;
        return ($this$isClosed & Integer.MIN_VALUE) != 0;
    }

    public final boolean allocate() {
        int ctl;
        OnDemandAllocatingPool onDemandAllocatingPool = this;
        AtomicIntegerFieldUpdater handler$atomicfu$iv = OnDemandAllocatingPool.controlState$volatile$FU;
        do {
            ctl = handler$atomicfu$iv.get(this);
            boolean bl = false;
            OnDemandAllocatingPool onDemandAllocatingPool2 = this;
            int $this$isClosed$iv = ctl;
            boolean $i$f$isClosed = false;
            if (($this$isClosed$iv & Integer.MIN_VALUE) != 0) {
                return false;
            }
            if (ctl < this.maxCapacity) continue;
            return true;
        } while (!OnDemandAllocatingPool.controlState$volatile$FU.compareAndSet(this, ctl, ctl + 1));
        this.getElements().set(ctl, this.create.invoke(ctl));
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<T> close() {
        void $this$mapTo$iv$iv;
        int n;
        int $this$isClosed$iv$iv;
        block3: {
            int it$iv;
            OnDemandAllocatingPool this_$iv = this;
            boolean $i$f$tryForbidNewElements = false;
            OnDemandAllocatingPool onDemandAllocatingPool = this_$iv;
            AtomicIntegerFieldUpdater handler$atomicfu$iv$iv = OnDemandAllocatingPool.controlState$volatile$FU;
            do {
                it$iv = handler$atomicfu$iv$iv.get(this_$iv);
                boolean bl = false;
                OnDemandAllocatingPool onDemandAllocatingPool2 = this_$iv;
                $this$isClosed$iv$iv = it$iv;
                boolean $i$f$isClosed = false;
                if (!(($this$isClosed$iv$iv & Integer.MIN_VALUE) != 0)) continue;
                n = 0;
                break block3;
            } while (!OnDemandAllocatingPool.controlState$volatile$FU.compareAndSet(this_$iv, it$iv, it$iv | Integer.MIN_VALUE));
            n = it$iv;
        }
        int elementsExisting = n;
        Iterable $this$map$iv = RangesKt.until(0, elementsExisting);
        boolean $i$f$map = false;
        Iterable this_$iv$iv = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        Iterator iterator2 = $this$mapTo$iv$iv.iterator();
        while (iterator2.hasNext()) {
            void i2;
            Object element;
            int item$iv$iv;
            $this$isClosed$iv$iv = item$iv$iv = ((IntIterator)iterator2).nextInt();
            Collection collection = destination$iv$iv;
            boolean bl = false;
            boolean $i$f$loop = false;
            do {
                boolean bl2 = false;
            } while ((element = this.getElements().getAndSet((int)i2, null)) == null);
            collection.add(element);
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String stateRepresentation$kotlinx_coroutines_core() {
        void $this$mapTo$iv$iv;
        int ctl = OnDemandAllocatingPool.controlState$volatile$FU.get(this);
        Iterable $this$map$iv = RangesKt.until(0, ctl & Integer.MAX_VALUE);
        boolean $i$f$map22 = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        Iterator iterator2 = $this$mapTo$iv$iv.iterator();
        while (iterator2.hasNext()) {
            void it;
            int item$iv$iv;
            int n = item$iv$iv = ((IntIterator)iterator2).nextInt();
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.getElements().get((int)it));
        }
        String elementsStr = ((List)destination$iv$iv).toString();
        OnDemandAllocatingPool $i$f$map22 = this;
        int $this$isClosed$iv = ctl;
        boolean $i$f$isClosed = false;
        String closedStr = ($this$isClosed$iv & Integer.MIN_VALUE) != 0 ? "[closed]" : "";
        return elementsStr + closedStr;
    }

    @NotNull
    public String toString() {
        return "OnDemandAllocatingPool(" + this.stateRepresentation$kotlinx_coroutines_core() + ')';
    }

    private final /* synthetic */ void loop$atomicfu(Object dispatchReceiver$atomicfu, AtomicIntegerFieldUpdater handler$atomicfu, Function1<? super Integer, Unit> action$atomicfu) {
        while (true) {
            int n = handler$atomicfu.get(dispatchReceiver$atomicfu);
            action$atomicfu.invoke((Integer)n);
        }
    }

    static {
        controlState$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(OnDemandAllocatingPool.class, "controlState$volatile");
    }
}

