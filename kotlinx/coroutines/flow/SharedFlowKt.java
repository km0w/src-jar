/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a0\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t\u001a6\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\u000b\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0000\u001a#\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u00a2\u0006\u0002\u0010\u0015\u001a+\u0010\u0016\u001a\u00020\u0017*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002\u00a2\u0006\u0002\u0010\u0019\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"NO_VALUE", "Lkotlinx/coroutines/internal/Symbol;", "MutableSharedFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "T", "replay", "", "extraBufferCapacity", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "fuseSharedFlow", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/SharedFlow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "getBufferAt", "", "", "index", "", "([Ljava/lang/Object;J)Ljava/lang/Object;", "setBufferAt", "", "item", "([Ljava/lang/Object;JLjava/lang/Object;)V", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,741:1\n1#2:742\n*E\n"})
public final class SharedFlowKt {
    @JvmField
    @NotNull
    public static final Symbol NO_VALUE = new Symbol("NO_VALUE");

    @NotNull
    public static final <T> MutableSharedFlow<T> MutableSharedFlow(int replay, int extraBufferCapacity, @NotNull BufferOverflow onBufferOverflow) {
        if (!(replay >= 0)) {
            boolean $i$a$-require-SharedFlowKt$MutableSharedFlow$42 = false;
            String $i$a$-require-SharedFlowKt$MutableSharedFlow$42 = "replay cannot be negative, but was " + replay;
            throw new IllegalArgumentException($i$a$-require-SharedFlowKt$MutableSharedFlow$42.toString());
        }
        if (!(extraBufferCapacity >= 0)) {
            boolean $i$a$-require-SharedFlowKt$MutableSharedFlow$52 = false;
            String $i$a$-require-SharedFlowKt$MutableSharedFlow$52 = "extraBufferCapacity cannot be negative, but was " + extraBufferCapacity;
            throw new IllegalArgumentException($i$a$-require-SharedFlowKt$MutableSharedFlow$52.toString());
        }
        if (!(replay > 0 || extraBufferCapacity > 0 || onBufferOverflow == BufferOverflow.SUSPEND)) {
            boolean $i$a$-require-SharedFlowKt$MutableSharedFlow$62 = false;
            String $i$a$-require-SharedFlowKt$MutableSharedFlow$62 = "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + (Object)((Object)onBufferOverflow);
            throw new IllegalArgumentException($i$a$-require-SharedFlowKt$MutableSharedFlow$62.toString());
        }
        int bufferCapacity0 = replay + extraBufferCapacity;
        int bufferCapacity = bufferCapacity0 < 0 ? Integer.MAX_VALUE : bufferCapacity0;
        return new SharedFlowImpl(replay, bufferCapacity, onBufferOverflow);
    }

    public static /* synthetic */ MutableSharedFlow MutableSharedFlow$default(int n, int n2, BufferOverflow bufferOverflow, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = 0;
        }
        if ((n3 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return SharedFlowKt.MutableSharedFlow(n, n2, bufferOverflow);
    }

    private static final Object getBufferAt(Object[] $this$getBufferAt, long index) {
        return $this$getBufferAt[(int)index & $this$getBufferAt.length - 1];
    }

    private static final void setBufferAt(Object[] $this$setBufferAt, long index, Object item) {
        $this$setBufferAt[(int)index & $this$setBufferAt.length - 1] = item;
    }

    @NotNull
    public static final <T> Flow<T> fuseSharedFlow(@NotNull SharedFlow<? extends T> $this$fuseSharedFlow, @NotNull CoroutineContext context, int capacity, @NotNull BufferOverflow onBufferOverflow) {
        if ((capacity == 0 || capacity == -3) && onBufferOverflow == BufferOverflow.SUSPEND) {
            return $this$fuseSharedFlow;
        }
        return new ChannelFlowOperatorImpl($this$fuseSharedFlow, context, capacity, onBufferOverflow);
    }

    public static final /* synthetic */ Object access$getBufferAt(Object[] $receiver, long index) {
        return SharedFlowKt.getBufferAt($receiver, index);
    }

    public static final /* synthetic */ void access$setBufferAt(Object[] $receiver, long index, Object item) {
        SharedFlowKt.setBufferAt($receiver, index, item);
    }
}

