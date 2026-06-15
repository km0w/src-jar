/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.flow;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ChannelsKt;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=5, xi=48, d1={"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007\u001a\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0005\u001a,\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\n\u001a6\u0010\u000b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0082@\u00a2\u0006\u0004\b\u000e\u0010\u000f\u001a$\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0005\u00a8\u0006\u0014"}, d2={"asFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "Lkotlinx/coroutines/channels/BroadcastChannel;", "consumeAsFlow", "Lkotlinx/coroutines/channels/ReceiveChannel;", "emitAll", "", "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitAllImpl", "consume", "", "emitAllImpl$FlowKt__ChannelsKt", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produceIn", "scope", "Lkotlinx/coroutines/CoroutineScope;", "receiveAsFlow", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension(value={"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/flow/FlowKt__ChannelsKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,172:1\n105#2:173\n*S KotlinDebug\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/flow/FlowKt__ChannelsKt\n*L\n149#1:173\n*E\n"})
final class FlowKt__ChannelsKt {
    @Nullable
    public static final <T> Object emitAll(@NotNull FlowCollector<? super T> $this$emitAll, @NotNull ReceiveChannel<? extends T> channel, @NotNull Continuation<? super Unit> $completion) {
        Object object = FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt($this$emitAll, channel, true, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final <T> Object emitAllImpl$FlowKt__ChannelsKt(FlowCollector<? super T> var0, ReceiveChannel<? extends T> var1_1, boolean var2_2, Continuation<? super Unit> var3_3) {
        if (!(var3_3 instanceof emitAllImpl.1)) ** GOTO lbl-1000
        var8_4 = var3_3;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super emitAllImpl.1>)var3_3){
                Object L$0;
                Object L$1;
                Object L$2;
                boolean Z$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt__ChannelsKt.access$emitAllImpl$FlowKt__ChannelsKt(null, null, false, this);
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                FlowKt.ensureActive($this$emitAllImpl);
                cause = null;
                try {
                    var5_8 = channel.iterator();
                }
                catch (Throwable e) {
                    try {
                        cause = e;
                        throw e;
                    }
                    catch (Throwable var5_10) {
                        if (consume == false) throw var5_10;
                        ChannelsKt.cancelConsumed(channel, cause);
                        throw var5_10;
                    }
                }
lbl26:
                // 3 sources

                while (true) {
                    $continuation.L$0 = $this$emitAllImpl;
                    $continuation.L$1 = channel;
                    $continuation.L$2 = var5_8;
                    $continuation.Z$0 = consume;
                    $continuation.label = 1;
                    v0 = var5_8.hasNext($continuation);
                    if (v0 == var9_6) {
                        return var9_6;
                    }
                    ** GOTO lbl45
                    break;
                }
            }
            case 1: {
                consume = $continuation.Z$0;
                var5_8 = (ChannelIterator<E>)$continuation.L$2;
                cause = null;
                channel = (ReceiveChannel)$continuation.L$1;
                $this$emitAllImpl = (FlowCollector)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl45:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) break;
                    element = var5_8.next();
                    $continuation.L$0 = $this$emitAllImpl;
                    $continuation.L$1 = channel;
                    $continuation.L$2 = var5_8;
                    $continuation.Z$0 = consume;
                    $continuation.label = 2;
                    v1 = $this$emitAllImpl.emit(element, $continuation);
                    if (v1 != var9_6) ** GOTO lbl26
                }
                return var9_6;
            }
            case 2: {
                consume = $continuation.Z$0;
                var5_8 = (ChannelIterator)$continuation.L$2;
                cause = null;
                channel = (ReceiveChannel)$continuation.L$1;
                $this$emitAllImpl = (FlowCollector)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v1 = $result;
                    ** continue;
                }
            }
        }
        if (consume == false) return Unit.INSTANCE;
        ChannelsKt.cancelConsumed(channel, cause);
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public static final <T> Flow<T> receiveAsFlow(@NotNull ReceiveChannel<? extends T> $this$receiveAsFlow) {
        return new ChannelAsFlow($this$receiveAsFlow, false, null, 0, null, 28, null);
    }

    @NotNull
    public static final <T> Flow<T> consumeAsFlow(@NotNull ReceiveChannel<? extends T> $this$consumeAsFlow) {
        return new ChannelAsFlow($this$consumeAsFlow, true, null, 0, null, 28, null);
    }

    @Deprecated(message="'BroadcastChannel' is obsolete and all corresponding operators are deprecated in the favour of StateFlow and SharedFlow", level=DeprecationLevel.ERROR)
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull BroadcastChannel<T> $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$asFlow){
            final /* synthetic */ BroadcastChannel $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = broadcastChannel;
            }

            @Nullable
            public Object collect(@NotNull FlowCollector<? super T> collector2, @NotNull Continuation<? super Unit> $completion) {
                Continuation<? super Unit> continuation = $completion;
                FlowCollector<? super T> $this$asFlow_u24lambda_u240 = collector2;
                boolean bl = false;
                Object object = FlowKt.emitAll($this$asFlow_u24lambda_u240, this.$this_asFlow$inlined.openSubscription(), $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T> ReceiveChannel<T> produceIn(@NotNull Flow<? extends T> $this$produceIn, @NotNull CoroutineScope scope) {
        return ChannelFlowKt.asChannelFlow($this$produceIn).produceImpl(scope);
    }

    public static final /* synthetic */ Object access$emitAllImpl$FlowKt__ChannelsKt(FlowCollector $receiver, ReceiveChannel channel, boolean consume, Continuation $completion) {
        return FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt($receiver, channel, consume, $completion);
    }
}

