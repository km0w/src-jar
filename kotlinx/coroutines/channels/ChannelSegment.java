/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.channels.WaiterEB;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00000\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ)\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0000\u00a2\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\tH\u0000\u00a2\u0006\u0002\b\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0000\u00a2\u0006\u0002\b\u001fJ\u0017\u0010 \u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\tH\u0000\u00a2\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\tH\u0000\u00a2\u0006\u0002\b$J\"\u0010%\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)H\u0016J\u0016\u0010*\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0015J\u0017\u0010,\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\tH\u0000\u00a2\u0006\u0004\b-\u0010\"J\u001a\u0010.\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u0010H\u0002J\u001f\u00100\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u0010H\u0000\u00a2\u0006\u0002\b1J\u001f\u00102\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u00103\u001a\u00028\u0000H\u0000\u00a2\u0006\u0004\b4\u00105R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004R\u0014\u0010\u0011\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u00a8\u00066"}, d2={"Lkotlinx/coroutines/channels/ChannelSegment;", "E", "Lkotlinx/coroutines/internal/Segment;", "id", "", "prev", "channel", "Lkotlinx/coroutines/channels/BufferedChannel;", "pointers", "", "(JLkotlinx/coroutines/channels/ChannelSegment;Lkotlinx/coroutines/channels/BufferedChannel;I)V", "_channel", "getChannel", "()Lkotlinx/coroutines/channels/BufferedChannel;", "data", "Lkotlinx/atomicfu/AtomicArray;", "", "numberOfSlots", "getNumberOfSlots", "()I", "casState", "", "index", "from", "to", "casState$kotlinx_coroutines_core", "cleanElement", "", "cleanElement$kotlinx_coroutines_core", "getAndSetState", "update", "getAndSetState$kotlinx_coroutines_core", "getElement", "getElement$kotlinx_coroutines_core", "(I)Ljava/lang/Object;", "getState", "getState$kotlinx_coroutines_core", "onCancellation", "cause", "", "context", "Lkotlin/coroutines/CoroutineContext;", "onCancelledRequest", "receiver", "retrieveElement", "retrieveElement$kotlinx_coroutines_core", "setElementLazy", "value", "setState", "setState$kotlinx_coroutines_core", "storeElement", "element", "storeElement$kotlinx_coroutines_core", "(ILjava/lang/Object;)V", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/ChannelSegment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3086:1\n1#2:3087\n*E\n"})
public final class ChannelSegment<E>
extends Segment<ChannelSegment<E>> {
    @Nullable
    private final BufferedChannel<E> _channel;
    private final /* synthetic */ AtomicReferenceArray data;

    public ChannelSegment(long id, @Nullable ChannelSegment<E> prev, @Nullable BufferedChannel<E> channel, int pointers) {
        super(id, (Segment)prev, pointers);
        this._channel = channel;
        this.data = new AtomicReferenceArray(BufferedChannelKt.SEGMENT_SIZE * 2);
    }

    @NotNull
    public final BufferedChannel<E> getChannel() {
        BufferedChannel<E> bufferedChannel = this._channel;
        Intrinsics.checkNotNull(bufferedChannel);
        return bufferedChannel;
    }

    private final /* synthetic */ AtomicReferenceArray getData() {
        return this.data;
    }

    @Override
    public int getNumberOfSlots() {
        return BufferedChannelKt.SEGMENT_SIZE;
    }

    public final void storeElement$kotlinx_coroutines_core(int index, E element) {
        this.setElementLazy(index, element);
    }

    public final E getElement$kotlinx_coroutines_core(int index) {
        return this.getData().get(index * 2);
    }

    public final E retrieveElement$kotlinx_coroutines_core(int index) {
        E e2;
        E it = e2 = this.getElement$kotlinx_coroutines_core(index);
        boolean bl = false;
        this.cleanElement$kotlinx_coroutines_core(index);
        return e2;
    }

    public final void cleanElement$kotlinx_coroutines_core(int index) {
        this.setElementLazy(index, null);
    }

    private final void setElementLazy(int index, Object value) {
        this.getData().set(index * 2, value);
    }

    @Nullable
    public final Object getState$kotlinx_coroutines_core(int index) {
        return this.getData().get(index * 2 + 1);
    }

    public final void setState$kotlinx_coroutines_core(int index, @Nullable Object value) {
        this.getData().set(index * 2 + 1, value);
    }

    public final boolean casState$kotlinx_coroutines_core(int index, @Nullable Object from, @Nullable Object to) {
        return this.getData().compareAndSet(index * 2 + 1, from, to);
    }

    @Nullable
    public final Object getAndSetState$kotlinx_coroutines_core(int index, @Nullable Object update) {
        return this.getData().getAndSet(index * 2 + 1, update);
    }

    @Override
    public void onCancellation(int index, @Nullable Throwable cause, @NotNull CoroutineContext context) {
        Object cur;
        boolean isSender = index >= BufferedChannelKt.SEGMENT_SIZE;
        int index2 = isSender ? index - BufferedChannelKt.SEGMENT_SIZE : index;
        E element = this.getElement$kotlinx_coroutines_core(index2);
        while (true) {
            cur = this.getState$kotlinx_coroutines_core(index2);
            if (cur instanceof Waiter || cur instanceof WaiterEB) {
                Symbol update = isSender ? BufferedChannelKt.access$getINTERRUPTED_SEND$p() : BufferedChannelKt.access$getINTERRUPTED_RCV$p();
                if (!this.casState$kotlinx_coroutines_core(index2, cur, update)) continue;
                this.cleanElement$kotlinx_coroutines_core(index2);
                this.onCancelledRequest(index2, !isSender);
                if (isSender) {
                    Function1 function1 = this.getChannel().onUndeliveredElement;
                    if (function1 != null) {
                        OnUndeliveredElementKt.callUndeliveredElement(function1, element, context);
                    }
                }
                return;
            }
            if (cur == BufferedChannelKt.access$getINTERRUPTED_SEND$p() || cur == BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                this.cleanElement$kotlinx_coroutines_core(index2);
                if (isSender) {
                    Function1 function1 = this.getChannel().onUndeliveredElement;
                    if (function1 != null) {
                        OnUndeliveredElementKt.callUndeliveredElement(function1, element, context);
                    }
                }
                return;
            }
            if (cur != BufferedChannelKt.access$getRESUMING_BY_EB$p() && cur != BufferedChannelKt.access$getRESUMING_BY_RCV$p()) break;
        }
        if (cur == BufferedChannelKt.access$getDONE_RCV$p() || cur == BufferedChannelKt.BUFFERED) {
            return;
        }
        if (cur == BufferedChannelKt.getCHANNEL_CLOSED()) {
            return;
        }
        throw new IllegalStateException(("unexpected state: " + cur).toString());
    }

    public final void onCancelledRequest(int index, boolean receiver) {
        if (receiver) {
            this.getChannel().waitExpandBufferCompletion$kotlinx_coroutines_core(this.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)index);
        }
        this.onSlotCleaned();
    }
}

