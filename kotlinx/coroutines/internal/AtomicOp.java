/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.OpDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0006H&\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u0013R\u0011\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00008VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2={"Lkotlinx/coroutines/internal/AtomicOp;", "T", "Lkotlinx/coroutines/internal/OpDescriptor;", "()V", "_consensus", "Lkotlinx/atomicfu/AtomicRef;", "", "atomicOp", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "complete", "", "affected", "failure", "(Ljava/lang/Object;Ljava/lang/Object;)V", "decide", "decision", "perform", "prepare", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"})
@InternalCoroutinesApi
@SourceDebugExtension(value={"SMAP\nAtomic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Atomic.kt\nkotlinx/coroutines/internal/AtomicOp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public abstract class AtomicOp<T>
extends OpDescriptor {
    private volatile /* synthetic */ Object _consensus$volatile;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _consensus$volatile$FU;

    public AtomicOp() {
        this._consensus$volatile = AtomicKt.NO_DECISION;
    }

    private final /* synthetic */ Object get_consensus$volatile() {
        return this._consensus$volatile;
    }

    private final /* synthetic */ void set_consensus$volatile(Object value) {
        this._consensus$volatile = value;
    }

    @Override
    @NotNull
    public AtomicOp<?> getAtomicOp() {
        return this;
    }

    private final Object decide(Object decision) {
        Object current;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!(decision != AtomicKt.NO_DECISION)) {
                throw new AssertionError();
            }
        }
        if ((current = AtomicOp._consensus$volatile$FU.get(this)) != AtomicKt.NO_DECISION) {
            return current;
        }
        if (AtomicOp._consensus$volatile$FU.compareAndSet(this, AtomicKt.NO_DECISION, decision)) {
            return decision;
        }
        return AtomicOp._consensus$volatile$FU.get(this);
    }

    @Nullable
    public abstract Object prepare(T var1);

    public abstract void complete(T var1, @Nullable Object var2);

    @Override
    @Nullable
    public final Object perform(@Nullable Object affected) {
        Object decision = AtomicOp._consensus$volatile$FU.get(this);
        if (decision == AtomicKt.NO_DECISION) {
            decision = this.decide(this.prepare(affected));
        }
        this.complete(affected, decision);
        return decision;
    }

    static {
        _consensus$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(AtomicOp.class, Object.class, "_consensus$volatile");
    }
}

