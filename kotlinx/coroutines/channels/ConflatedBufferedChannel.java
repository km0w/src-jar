/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.channels;

import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\"\b\u0002\u0010\u0007\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\n\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00028\u0000H\u0090@\u00a2\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\rH\u0010\u00a2\u0006\u0002\b\u0019J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\rH\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b \u0010!J+\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\rH\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b#\u0010!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006$"}, d2={"Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/jvm/functions/Function1;)V", "isConflatedDropOldest", "", "()Z", "registerSelectForSend", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "element", "", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBroadcast", "sendBroadcast$kotlinx_coroutines_core", "shouldSendSuspend", "shouldSendSuspend$kotlinx_coroutines_core", "trySend", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "trySendDropLatest", "isSendOp", "trySendDropLatest-Mj0NB7M", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "trySendImpl", "trySendImpl-Mj0NB7M", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nConflatedBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,94:1\n556#2,5:95\n522#2,6:100\n522#2,6:106\n556#2,5:112\n*S KotlinDebug\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n*L\n37#1:95,5\n49#1:100,6\n81#1:106,6\n84#1:112,5\n*E\n"})
public class ConflatedBufferedChannel<E>
extends BufferedChannel<E> {
    private final int capacity;
    @NotNull
    private final BufferOverflow onBufferOverflow;

    public ConflatedBufferedChannel(int capacity, @NotNull BufferOverflow onBufferOverflow, @Nullable Function1<? super E, Unit> onUndeliveredElement) {
        super(capacity, onUndeliveredElement);
        this.capacity = capacity;
        this.onBufferOverflow = onBufferOverflow;
        if (!(this.onBufferOverflow != BufferOverflow.SUSPEND)) {
            boolean $i$a$-require-ConflatedBufferedChannel$32 = false;
            String $i$a$-require-ConflatedBufferedChannel$32 = "This implementation does not support suspension for senders, use " + Reflection.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName() + " instead";
            throw new IllegalArgumentException($i$a$-require-ConflatedBufferedChannel$32.toString());
        }
        if (!(this.capacity >= 1)) {
            boolean bl = false;
            String string = "Buffered channel capacity must be at least 1, but " + this.capacity + " was specified";
            throw new IllegalArgumentException(string.toString());
        }
    }

    public /* synthetic */ ConflatedBufferedChannel(int n, BufferOverflow bufferOverflow, Function1 function1, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            function1 = null;
        }
        this(n, bufferOverflow, function1);
    }

    @Override
    protected boolean isConflatedDropOldest() {
        return this.onBufferOverflow == BufferOverflow.DROP_OLDEST;
    }

    @Override
    @Nullable
    public Object send(E element, @NotNull Continuation<? super Unit> $completion) {
        return ConflatedBufferedChannel.send$suspendImpl(this, element, $completion);
    }

    static /* synthetic */ <E> Object send$suspendImpl(ConflatedBufferedChannel<E> $this, E element, Continuation<? super Unit> $completion) {
        Object $this$onClosed_u2dWpGqRn0$iv = super.trySendImpl-Mj0NB7M(element, true);
        boolean bl = false;
        if ($this$onClosed_u2dWpGqRn0$iv instanceof ChannelResult.Closed) {
            Throwable it = ChannelResult.exceptionOrNull-impl($this$onClosed_u2dWpGqRn0$iv);
            boolean bl2 = false;
            Object object = $this.onUndeliveredElement;
            if (object != null && (object = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default((Function1)object, element, null, 2, null)) != null) {
                Object it2 = object;
                boolean bl3 = false;
                ExceptionsKt.addSuppressed((Throwable)it2, $this.getSendException());
                throw it2;
            }
            throw $this.getSendException();
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object sendBroadcast$kotlinx_coroutines_core(E element, @NotNull Continuation<? super Boolean> $completion) {
        return ConflatedBufferedChannel.sendBroadcast$suspendImpl(this, element, $completion);
    }

    static /* synthetic */ <E> Object sendBroadcast$suspendImpl(ConflatedBufferedChannel<E> $this, E element, Continuation<? super Boolean> $completion) {
        Object $this$onSuccess_u2dWpGqRn0$iv = super.trySendImpl-Mj0NB7M(element, true);
        boolean bl = false;
        if (!($this$onSuccess_u2dWpGqRn0$iv instanceof ChannelResult.Failed)) {
            Unit it = (Unit)$this$onSuccess_u2dWpGqRn0$iv;
            boolean bl2 = false;
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }

    @Override
    @NotNull
    public Object trySend-JP2dKIU(E element) {
        return this.trySendImpl-Mj0NB7M(element, false);
    }

    private final Object trySendImpl-Mj0NB7M(E element, boolean isSendOp) {
        return this.onBufferOverflow == BufferOverflow.DROP_LATEST ? this.trySendDropLatest-Mj0NB7M(element, isSendOp) : this.trySendDropOldest-JP2dKIU(element);
    }

    private final Object trySendDropLatest-Mj0NB7M(E element, boolean isSendOp) {
        UndeliveredElementException undeliveredElementException;
        Function1 function1;
        Object result2 = super.trySend-JP2dKIU(element);
        if (ChannelResult.isSuccess-impl(result2) || ChannelResult.isClosed-impl(result2)) {
            return result2;
        }
        if (isSendOp && (function1 = this.onUndeliveredElement) != null && (undeliveredElementException = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(function1, element, null, 2, null)) != null) {
            UndeliveredElementException it = undeliveredElementException;
            boolean bl = false;
            throw it;
        }
        return ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void registerSelectForSend(@NotNull SelectInstance<?> select, @Nullable Object element) {
        void $this$onClosed_u2dWpGqRn0$iv;
        Object it = this.trySend-JP2dKIU(element);
        boolean bl = false;
        Object $this$onSuccess_u2dWpGqRn0$iv = it;
        boolean bl2 = false;
        if (!($this$onSuccess_u2dWpGqRn0$iv instanceof ChannelResult.Failed)) {
            Unit it2 = (Unit)$this$onSuccess_u2dWpGqRn0$iv;
            boolean bl3 = false;
            select.selectInRegistrationPhase(Unit.INSTANCE);
            return;
        }
        boolean bl4 = false;
        if ($this$onClosed_u2dWpGqRn0$iv instanceof ChannelResult.Closed) {
            Throwable it3 = ChannelResult.exceptionOrNull-impl($this$onClosed_u2dWpGqRn0$iv);
            boolean bl5 = false;
            select.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
            return;
        }
        throw new IllegalStateException("unreachable".toString());
    }

    @Override
    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        return false;
    }
}

