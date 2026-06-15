/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.AtomicOp;
import kotlinx.coroutines.internal.LockFreeLinkedListKt;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.Removed;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u00010B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0000j\u0002`\u000fJ%\u0010\u0017\u001a\u00020\t2\n\u0010\u0016\u001a\u00060\u0000j\u0002`\u000f2\u000e\b\u0004\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0019H\u0086\bJ \u0010\u001a\u001a\u00020\t2\n\u0010\u0016\u001a\u00060\u0000j\u0002`\u000f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u000fH\u0001J\u0012\u0010\u001b\u001a\u00020\t2\n\u0010\u0016\u001a\u00060\u0000j\u0002`\u000fJ\u001b\u0010\u001c\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0082\u0010J\u0019\u0010\u001f\u001a\u00060\u0000j\u0002`\u000f2\n\u0010 \u001a\u00060\u0000j\u0002`\u000fH\u0082\u0010J\u0014\u0010!\u001a\u00020\u00152\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u000fH\u0002J%\u0010\"\u001a\u00020#2\n\u0010\u0016\u001a\u00060\u0000j\u0002`\u000f2\u000e\b\u0004\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0019H\u0081\bJ\u0010\u0010$\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u000fH\u0014J\b\u0010%\u001a\u00020\tH\u0016J\u0010\u0010&\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u000fH\u0001J\b\u0010'\u001a\u00020\u0007H\u0002J\b\u0010(\u001a\u00020)H\u0016J(\u0010*\u001a\u00020+2\n\u0010\u0016\u001a\u00060\u0000j\u0002`\u000f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u000f2\u0006\u0010,\u001a\u00020#H\u0001J%\u0010-\u001a\u00020\u00152\n\u0010.\u001a\u00060\u0000j\u0002`\u000f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u000fH\u0000\u00a2\u0006\u0002\b/R\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004R\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004X\u0082\u0004R\u0011\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004X\u0082\u0004R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00018F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0015\u0010\u000e\u001a\u00060\u0000j\u0002`\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0012\u001a\u00060\u0000j\u0002`\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011\u00a8\u00061"}, d2={"Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "", "()V", "_next", "Lkotlinx/atomicfu/AtomicRef;", "_prev", "_removedRef", "Lkotlinx/coroutines/internal/Removed;", "isRemoved", "", "()Z", "next", "getNext", "()Ljava/lang/Object;", "nextNode", "Lkotlinx/coroutines/internal/Node;", "getNextNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "prevNode", "getPrevNode", "addLast", "", "node", "addLastIf", "condition", "Lkotlin/Function0;", "addNext", "addOneIfEmpty", "correctPrev", "op", "Lkotlinx/coroutines/internal/OpDescriptor;", "findPrevNonRemoved", "current", "finishAdd", "makeCondAddOp", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "nextIfRemoved", "remove", "removeOrNext", "removed", "toString", "", "tryCondAddNext", "", "condAdd", "validateNode", "prev", "validateNode$kotlinx_coroutines_core", "CondAddOp", "kotlinx-coroutines-core"})
@InternalCoroutinesApi
@SourceDebugExtension(value={"SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,351:1\n70#1,3:353\n1#2:352\n*S KotlinDebug\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n*L\n132#1:353,3\n*E\n"})
public class LockFreeLinkedListNode {
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;
    private volatile /* synthetic */ Object _removedRef$volatile;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _next$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _prev$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _removedRef$volatile$FU;

    public LockFreeLinkedListNode() {
        this._next$volatile = this;
        this._prev$volatile = this;
    }

    private final /* synthetic */ Object get_next$volatile() {
        return this._next$volatile;
    }

    private final /* synthetic */ void set_next$volatile(Object value) {
        this._next$volatile = value;
    }

    private final /* synthetic */ Object get_prev$volatile() {
        return this._prev$volatile;
    }

    private final /* synthetic */ void set_prev$volatile(Object value) {
        this._prev$volatile = value;
    }

    private final /* synthetic */ Object get_removedRef$volatile() {
        return this._removedRef$volatile;
    }

    private final /* synthetic */ void set_removedRef$volatile(Object value) {
        this._removedRef$volatile = value;
    }

    private final Removed removed() {
        Removed removed = (Removed)LockFreeLinkedListNode._removedRef$volatile$FU.get(this);
        if (removed == null) {
            Removed removed2;
            Removed it = removed2 = new Removed(this);
            boolean bl = false;
            LockFreeLinkedListNode._removedRef$volatile$FU.set(this, it);
            removed = removed2;
        }
        return removed;
    }

    @PublishedApi
    @NotNull
    public final CondAddOp makeCondAddOp(@NotNull LockFreeLinkedListNode node, @NotNull Function0<Boolean> condition) {
        boolean $i$f$makeCondAddOp = false;
        return new CondAddOp(node, condition){
            final /* synthetic */ Function0<Boolean> $condition;
            {
                this.$condition = $condition;
                super($node);
            }

            @Nullable
            public Object prepare(@NotNull LockFreeLinkedListNode affected) {
                return this.$condition.invoke() != false ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
            }
        };
    }

    public boolean isRemoved() {
        return this.getNext() instanceof Removed;
    }

    @NotNull
    public final Object getNext() {
        LockFreeLinkedListNode lockFreeLinkedListNode = this;
        AtomicReferenceFieldUpdater handler$atomicfu$iv = LockFreeLinkedListNode._next$volatile$FU;
        while (true) {
            Object next = handler$atomicfu$iv.get(this);
            boolean bl = false;
            if (!(next instanceof OpDescriptor)) {
                return next;
            }
            ((OpDescriptor)next).perform(this);
        }
    }

    @NotNull
    public final LockFreeLinkedListNode getNextNode() {
        Object it = this.getNext();
        boolean bl = false;
        Object object = it instanceof Removed ? (Removed)it : null;
        if (object == null || (object = ((Removed)object).ref) == null) {
            Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            object = (LockFreeLinkedListNode)it;
        }
        return object;
    }

    @NotNull
    public final LockFreeLinkedListNode getPrevNode() {
        LockFreeLinkedListNode lockFreeLinkedListNode = this.correctPrev(null);
        if (lockFreeLinkedListNode == null) {
            lockFreeLinkedListNode = this.findPrevNonRemoved((LockFreeLinkedListNode)LockFreeLinkedListNode._prev$volatile$FU.get(this));
        }
        return lockFreeLinkedListNode;
    }

    private final LockFreeLinkedListNode findPrevNonRemoved(LockFreeLinkedListNode current) {
        while (current.isRemoved()) {
            LockFreeLinkedListNode lockFreeLinkedListNode = this_;
            Object v = LockFreeLinkedListNode._prev$volatile$FU.get(current);
            LockFreeLinkedListNode this_ = lockFreeLinkedListNode;
            current = (LockFreeLinkedListNode)v;
        }
        return current;
    }

    public final boolean addOneIfEmpty(@NotNull LockFreeLinkedListNode node) {
        LockFreeLinkedListNode._prev$volatile$FU.set(node, this);
        LockFreeLinkedListNode._next$volatile$FU.set(node, this);
        do {
            Object next;
            if ((next = this.getNext()) == this) continue;
            return false;
        } while (!LockFreeLinkedListNode._next$volatile$FU.compareAndSet(this, this, node));
        node.finishAdd(this);
        return true;
    }

    public final void addLast(@NotNull LockFreeLinkedListNode node) {
        while (!this.getPrevNode().addNext(node, this)) {
        }
    }

    public final boolean addLastIf(@NotNull LockFreeLinkedListNode node, @NotNull Function0<Boolean> condition) {
        boolean $i$f$addLastIf = false;
        LockFreeLinkedListNode this_$iv = this;
        boolean $i$f$makeCondAddOp = false;
        CondAddOp condAdd = new /* invalid duplicate definition of identical inner class */;
        while (true) {
            LockFreeLinkedListNode prev = this.getPrevNode();
            switch (prev.tryCondAddNext(node, this, condAdd)) {
                case 1: {
                    return true;
                }
                case 2: {
                    return false;
                }
            }
        }
    }

    @PublishedApi
    public final boolean addNext(@NotNull LockFreeLinkedListNode node, @NotNull LockFreeLinkedListNode next) {
        LockFreeLinkedListNode._prev$volatile$FU.set(node, this);
        LockFreeLinkedListNode._next$volatile$FU.set(node, next);
        if (!LockFreeLinkedListNode._next$volatile$FU.compareAndSet(this, next, node)) {
            return false;
        }
        node.finishAdd(next);
        return true;
    }

    @PublishedApi
    public final int tryCondAddNext(@NotNull LockFreeLinkedListNode node, @NotNull LockFreeLinkedListNode next, @NotNull CondAddOp condAdd) {
        LockFreeLinkedListNode._prev$volatile$FU.set(node, this);
        LockFreeLinkedListNode._next$volatile$FU.set(node, next);
        condAdd.oldNext = next;
        if (!LockFreeLinkedListNode._next$volatile$FU.compareAndSet(this, next, condAdd)) {
            return 0;
        }
        return condAdd.perform(this) == null ? 1 : 2;
    }

    public boolean remove() {
        return this.removeOrNext() == null;
    }

    @PublishedApi
    @Nullable
    public final LockFreeLinkedListNode removeOrNext() {
        Removed removed;
        Object next;
        do {
            if ((next = this.getNext()) instanceof Removed) {
                return ((Removed)next).ref;
            }
            if (next == this) {
                return (LockFreeLinkedListNode)next;
            }
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            removed = ((LockFreeLinkedListNode)next).removed();
        } while (!LockFreeLinkedListNode._next$volatile$FU.compareAndSet(this, next, removed));
        ((LockFreeLinkedListNode)next).correctPrev(null);
        return null;
    }

    private final void finishAdd(LockFreeLinkedListNode next) {
        LockFreeLinkedListNode nextPrev;
        LockFreeLinkedListNode lockFreeLinkedListNode = this;
        AtomicReferenceFieldUpdater handler$atomicfu$iv = LockFreeLinkedListNode._prev$volatile$FU;
        do {
            nextPrev = (LockFreeLinkedListNode)handler$atomicfu$iv.get(next);
            boolean bl = false;
            if (this.getNext() == next) continue;
            return;
        } while (!LockFreeLinkedListNode._prev$volatile$FU.compareAndSet(next, nextPrev, this));
        if (this.isRemoved()) {
            next.correctPrev(null);
        }
    }

    @Nullable
    protected LockFreeLinkedListNode nextIfRemoved() {
        Object object = this.getNext();
        Removed removed = object instanceof Removed ? (Removed)object : null;
        return removed != null ? removed.ref : null;
    }

    private final LockFreeLinkedListNode correctPrev(OpDescriptor op) {
        block0: while (true) {
            LockFreeLinkedListNode oldPrev;
            LockFreeLinkedListNode prev = oldPrev = (LockFreeLinkedListNode)LockFreeLinkedListNode._prev$volatile$FU.get(this_);
            LockFreeLinkedListNode last2 = null;
            while (true) {
                LockFreeLinkedListNode this_;
                OpDescriptor opDescriptor;
                LockFreeLinkedListNode lockFreeLinkedListNode;
                Object prevNext = LockFreeLinkedListNode._next$volatile$FU.get(prev);
                if (prevNext == this_) {
                    if (oldPrev == prev) {
                        return prev;
                    }
                    if (!LockFreeLinkedListNode._prev$volatile$FU.compareAndSet(this_, oldPrev, prev)) {
                        lockFreeLinkedListNode = this_;
                        opDescriptor = op;
                        this_ = lockFreeLinkedListNode;
                        op = opDescriptor;
                        continue block0;
                    }
                    return prev;
                }
                if (this_.isRemoved()) {
                    return null;
                }
                if (prevNext == op) {
                    return prev;
                }
                if (prevNext instanceof OpDescriptor) {
                    ((OpDescriptor)prevNext).perform(prev);
                    lockFreeLinkedListNode = this_;
                    opDescriptor = op;
                    this_ = lockFreeLinkedListNode;
                    op = opDescriptor;
                    continue block0;
                }
                if (prevNext instanceof Removed) {
                    if (last2 != null) {
                        if (!LockFreeLinkedListNode._next$volatile$FU.compareAndSet(last2, prev, ((Removed)prevNext).ref)) {
                            lockFreeLinkedListNode = this_;
                            opDescriptor = op;
                            this_ = lockFreeLinkedListNode;
                            op = opDescriptor;
                            continue block0;
                        }
                        prev = last2;
                        last2 = null;
                        continue;
                    }
                    prev = (LockFreeLinkedListNode)LockFreeLinkedListNode._prev$volatile$FU.get(prev);
                    continue;
                }
                last2 = prev;
                Intrinsics.checkNotNull(prevNext, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                prev = (LockFreeLinkedListNode)prevNext;
            }
            break;
        }
    }

    public final void validateNode$kotlinx_coroutines_core(@NotNull LockFreeLinkedListNode prev, @NotNull LockFreeLinkedListNode next) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!(prev == LockFreeLinkedListNode._prev$volatile$FU.get(this))) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!(next == LockFreeLinkedListNode._next$volatile$FU.get(this))) {
                throw new AssertionError();
            }
        }
    }

    @NotNull
    public String toString() {
        return new PropertyReference0Impl(this){

            @Nullable
            public Object get() {
                return DebugStringsKt.getClassSimpleName(this.receiver);
            }
        } + '@' + DebugStringsKt.getHexAddress(this);
    }

    private final /* synthetic */ void loop$atomicfu(Object dispatchReceiver$atomicfu, AtomicReferenceFieldUpdater handler$atomicfu, Function1<Object, Unit> action$atomicfu) {
        while (true) {
            action$atomicfu.invoke(handler$atomicfu.get(dispatchReceiver$atomicfu));
        }
    }

    static {
        _next$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next$volatile");
        _prev$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev$volatile");
        _removedRef$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef$volatile");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0011\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u00a2\u0006\u0002\u0010\u0005J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002j\u0002`\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "newNode", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "oldNext", "complete", "", "affected", "failure", "", "kotlinx-coroutines-core"})
    @PublishedApi
    public static abstract class CondAddOp
    extends AtomicOp<LockFreeLinkedListNode> {
        @JvmField
        @NotNull
        public final LockFreeLinkedListNode newNode;
        @JvmField
        @Nullable
        public LockFreeLinkedListNode oldNext;

        public CondAddOp(@NotNull LockFreeLinkedListNode newNode) {
            this.newNode = newNode;
        }

        @Override
        public void complete(@NotNull LockFreeLinkedListNode affected, @Nullable Object failure) {
            LockFreeLinkedListNode update;
            boolean success = failure == null;
            LockFreeLinkedListNode lockFreeLinkedListNode = update = success ? this.newNode : this.oldNext;
            if (update != null && LockFreeLinkedListNode._next$volatile$FU.compareAndSet(affected, this, update) && success) {
                LockFreeLinkedListNode lockFreeLinkedListNode2 = this.oldNext;
                Intrinsics.checkNotNull(lockFreeLinkedListNode2);
                this.newNode.finishAdd(lockFreeLinkedListNode2);
            }
        }
    }
}

