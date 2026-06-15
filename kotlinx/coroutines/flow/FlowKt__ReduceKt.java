/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ReduceKt;
import kotlinx.coroutines.flow.FlowKt__ReduceKt$first$;
import kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=5, xi=48, d1={"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001e\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00a2\u0006\u0002\u0010\u0003\u001aB\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u00a2\u0006\u0002\u0010\t\u001a \u0010\n\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00a2\u0006\u0002\u0010\u0003\u001aD\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u00a2\u0006\u0002\u0010\t\u001av\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\f*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\r\u001a\u0002H\f2H\b\u0004\u0010\u000e\u001aB\b\u0001\u0012\u0013\u0012\u0011H\f\u00a2\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u0011H\u0001\u00a2\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0086H\u00a2\u0006\u0002\u0010\u0014\u001a\u001e\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00a2\u0006\u0002\u0010\u0003\u001a \u0010\u0016\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00a2\u0006\u0002\u0010\u0003\u001ap\u0010\u0017\u001a\u0002H\u0018\"\u0004\b\u0000\u0010\u0018\"\b\b\u0001\u0010\u0001*\u0002H\u0018*\b\u0012\u0004\u0012\u0002H\u00010\u00022F\u0010\u000e\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0018\u00a2\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u0001\u00a2\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001a\u001a\u001e\u0010\u001b\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00a2\u0006\u0002\u0010\u0003\u001a \u0010\u001c\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u001d"}, d2={"first", "T", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "firstOrNull", "fold", "R", "initial", "operation", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "acc", "value", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "last", "lastOrNull", "reduce", "S", "accumulator", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "single", "singleOrNull", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension(value={"SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,168:1\n123#2,15:169\n123#2,15:184\n123#2,15:199\n123#2,15:214\n123#2,15:229\n*S KotlinDebug\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n68#1:169,15\n88#1:184,15\n102#1:199,15\n120#1:214,15\n133#1:229,15\n*E\n"})
final class FlowKt__ReduceKt {
    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <S, T extends S> Object reduce(@NotNull Flow<? extends T> var0, @NotNull Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> var1_1, @NotNull Continuation<? super S> var2_2) {
        if (!(var2_2 instanceof reduce.1)) ** GOTO lbl-1000
        var5_3 = var2_2;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super reduce.1>)var2_2){
                Object L$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.reduce(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                accumulator = new Ref.ObjectRef<Object>();
                accumulator.element = NullSurrogateKt.NULL;
                $continuation.L$0 = accumulator;
                $continuation.label = 1;
                v0 = $this$reduce.collect(new FlowCollector(accumulator, operation){
                    final /* synthetic */ Ref.ObjectRef<Object> $accumulator;
                    final /* synthetic */ Function3<S, T, Continuation<? super S>, Object> $operation;
                    {
                        this.$accumulator = $accumulator;
                        this.$operation = $operation;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public final Object emit(T var1_1, @NotNull Continuation<? super Unit> var2_2) {
                        block7: {
                            if (!(var2_2 instanceof reduce.emit.1)) ** GOTO lbl-1000
                            var5_3 = var2_2;
                            if ((var5_3.label & -2147483648) != 0) {
                                var5_3.label -= -2147483648;
                            } else lbl-1000:
                            // 2 sources

                            {
                                $continuation = new ContinuationImpl(this, var2_2){
                                    Object L$0;
                                    /* synthetic */ Object result;
                                    final /* synthetic */ reduce.2<T> this$0;
                                    int label;
                                    {
                                        this.this$0 = this$0;
                                        super($completion);
                                    }

                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object $result) {
                                        this.result = $result;
                                        this.label |= Integer.MIN_VALUE;
                                        return this.this$0.emit(null, this);
                                    }
                                };
                            }
                            $result = $continuation.result;
                            var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch ($continuation.label) {
                                case 0: {
                                    ResultKt.throwOnFailure($result);
                                    v0 = this.$accumulator;
                                    if (this.$accumulator.element == NullSurrogateKt.NULL) break;
                                    var3_6 = v0;
                                    $continuation.L$0 = var3_6;
                                    $continuation.label = 1;
                                    v1 = this.$operation.invoke(this.$accumulator.element, value, $continuation);
                                    if (v1 == var6_5) {
                                        return var6_5;
                                    }
                                    ** GOTO lbl25
                                }
                                case 1: {
                                    var3_6 = (Ref.ObjectRef)$continuation.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v1 = $result;
lbl25:
                                    // 2 sources

                                    v2 = v1;
                                    v0 = var3_6;
                                    break block7;
                                }
                            }
                            v2 = var1_1;
                        }
                        v0.element = v2;
                        return Unit.INSTANCE;
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }, $continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                accumulator = (Ref.ObjectRef<Object>)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl24:
                // 2 sources

                if (accumulator.element == NullSurrogateKt.NULL) {
                    throw new NoSuchElementException("Empty flow can't be reduced");
                }
                return accumulator.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T, R> Object fold(@NotNull Flow<? extends T> var0, R var1_1, @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2_2, @NotNull Continuation<? super R> var3_3) {
        if (!(var3_3 instanceof fold.1)) ** GOTO lbl-1000
        var7_4 = var3_3;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super fold.1>)var3_3){
                Object L$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt__ReduceKt.fold(null, null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $i$f$fold = false;
                accumulator = new Ref.ObjectRef<T>();
                accumulator.element = initial;
                $continuation.L$0 = accumulator;
                $continuation.label = 1;
                v0 = $this$fold.collect(new FlowCollector(accumulator, operation){
                    final /* synthetic */ Ref.ObjectRef<R> $accumulator;
                    final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> $operation;
                    {
                        this.$accumulator = $accumulator;
                        this.$operation = $operation;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public final Object emit(T var1_1, @NotNull Continuation<? super Unit> var2_2) {
                        if (!(var2_2 instanceof fold.emit.1)) ** GOTO lbl-1000
                        var5_3 = var2_2;
                        if ((var5_3.label & -2147483648) != 0) {
                            var5_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, var2_2){
                                Object L$0;
                                /* synthetic */ Object result;
                                final /* synthetic */ fold.2<T> this$0;
                                int label;
                                {
                                    this.this$0 = this$0;
                                    super($completion);
                                }

                                @Nullable
                                public final Object invokeSuspend(@NotNull Object $result) {
                                    this.result = $result;
                                    this.label |= Integer.MIN_VALUE;
                                    return this.this$0.emit(null, this);
                                }
                            };
                        }
                        $result = $continuation.result;
                        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure($result);
                                $continuation.L$0 = var3_6 = this.$accumulator;
                                $continuation.label = 1;
                                v0 = this.$operation.invoke(this.$accumulator.element, value, $continuation);
                                if (v0 == var6_5) {
                                    return var6_5;
                                }
                                ** GOTO lbl22
                            }
                            case 1: {
                                var3_6 = (Ref.ObjectRef<R>)$continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl22:
                                // 2 sources

                                var3_6.element = v0;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @Nullable
                    public final Object emit$$forInline(T value, @NotNull Continuation<? super Unit> $completion) {
                        InlineMarker.mark(4);
                        new /* invalid duplicate definition of identical inner class */;
                        InlineMarker.mark(5);
                        Ref.ObjectRef<R> objectRef = this.$accumulator;
                        Object object = this.$operation.invoke(this.$accumulator.element, value, $completion);
                        objectRef.element = object;
                        return Unit.INSTANCE;
                    }
                }, $continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                $i$f$fold = false;
                accumulator = (Ref.ObjectRef<T>)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl26:
                // 2 sources

                return accumulator.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final <T, R> Object fold$$forInline(Flow<? extends T> $this$fold, R initial, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> operation, Continuation<? super R> $completion) {
        boolean $i$f$fold = false;
        Ref.ObjectRef accumulator = new Ref.ObjectRef();
        accumulator.element = initial;
        FlowCollector flowCollector = new /* invalid duplicate definition of identical inner class */;
        InlineMarker.mark(0);
        $this$fold.collect(flowCollector, $completion);
        InlineMarker.mark(1);
        return accumulator.element;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object single(@NotNull Flow<? extends T> var0, @NotNull Continuation<? super T> var1_1) {
        if (!(var1_1 instanceof single.1)) ** GOTO lbl-1000
        var4_2 = var1_1;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super single.1>)var1_1){
                Object L$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.single(null, this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                result = new Ref.ObjectRef<Object>();
                result.element = NullSurrogateKt.NULL;
                $continuation.L$0 = result;
                $continuation.label = 1;
                v0 = $this$single.collect(new FlowCollector(result){
                    final /* synthetic */ Ref.ObjectRef<Object> $result;
                    {
                        this.$result = $result;
                    }

                    @Nullable
                    public final Object emit(T value, @NotNull Continuation<? super Unit> $completion) {
                        if (!(this.$result.element == NullSurrogateKt.NULL)) {
                            boolean bl = false;
                            String string = "Flow has more than one element";
                            throw new IllegalArgumentException(string.toString());
                        }
                        this.$result.element = value;
                        return Unit.INSTANCE;
                    }
                }, $continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl24
            }
            case 1: {
                result = (Ref.ObjectRef<Object>)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl24:
                // 2 sources

                if (result.element == NullSurrogateKt.NULL) {
                    throw new NoSuchElementException("Flow is empty");
                }
                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object singleOrNull(@NotNull Flow<? extends T> var0, @NotNull Continuation<? super T> var1_1) {
        if (!(var1_1 instanceof singleOrNull.1)) ** GOTO lbl-1000
        var8_2 = var1_1;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super singleOrNull.1>)var1_1){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.singleOrNull(null, this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                result = new Ref.ObjectRef();
                result.element = NullSurrogateKt.NULL;
                $this$collectWhile$iv = $this$singleOrNull;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(result){
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$result$inlined = objectRef;
                    }

                    @Nullable
                    public Object emit(T value, @NotNull Continuation<? super Unit> $completion) {
                        boolean bl;
                        Continuation<? super Unit> continuation = $completion;
                        T it = value;
                        boolean bl2 = false;
                        if (this.$result$inlined.element == NullSurrogateKt.NULL) {
                            this.$result$inlined.element = it;
                            bl = true;
                        } else {
                            this.$result$inlined.element = NullSurrogateKt.NULL;
                            bl = false;
                        }
                        if (!bl) {
                            throw new AbortFlowException(this);
                        }
                        return Unit.INSTANCE;
                    }
                };
                $continuation.L$0 = result;
                $continuation.L$1 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var9_4) goto lbl25
lbl24:
                // 1 sources

                return var9_4;
lbl25:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                $i$f$collectWhile = false;
                collector$iv = $continuation.L$1;
                result = (Ref.ObjectRef)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl38:
                // 3 sources

                return result.element == NullSurrogateKt.NULL ? null : result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object first(@NotNull Flow<? extends T> var0, @NotNull Continuation<? super T> var1_1) {
        if (!(var1_1 instanceof first.1)) ** GOTO lbl-1000
        var8_2 = var1_1;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super first.1>)var1_1){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.first(null, this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                result = new Ref.ObjectRef();
                result.element = NullSurrogateKt.NULL;
                $this$collectWhile$iv = $this$first;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(result){
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$result$inlined = objectRef;
                    }

                    @Nullable
                    public Object emit(T value, @NotNull Continuation<? super Unit> $completion) {
                        Continuation<? super Unit> continuation = $completion;
                        T it = value;
                        boolean bl = false;
                        this.$result$inlined.element = it;
                        if (!false) {
                            throw new AbortFlowException(this);
                        }
                        return Unit.INSTANCE;
                    }
                };
                $continuation.L$0 = result;
                $continuation.L$1 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var9_4) goto lbl25
lbl24:
                // 1 sources

                return var9_4;
lbl25:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                $i$f$collectWhile = false;
                collector$iv = $continuation.L$1;
                result = (Ref.ObjectRef)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl38:
                // 3 sources

                if (result.element == NullSurrogateKt.NULL) {
                    throw new NoSuchElementException("Expected at least one element");
                }
                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object first(@NotNull Flow<? extends T> var0, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1_1, @NotNull Continuation<? super T> var2_2) {
        if (!(var2_2 instanceof first.3)) ** GOTO lbl-1000
        var9_3 = var2_2;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super first.3>)var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.first(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                result = new Ref.ObjectRef();
                result.element = NullSurrogateKt.NULL;
                $this$collectWhile$iv = $this$first;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(predicate, result){
                    final /* synthetic */ Function2 $predicate$inlined;
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$predicate$inlined = function2;
                        this.$result$inlined = objectRef;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(T var1_1, @NotNull Continuation<? super Unit> var2_2) {
                        if (!(var2_2 instanceof first$$inlined$collectWhile$2$1)) ** GOTO lbl-1000
                        var3_3 = var2_2;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, var2_2){
                                Object L$0;
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ first$$inlined$collectWhile$2 this$0;
                                Object L$1;
                                {
                                    this.this$0 = this$0;
                                    super($completion);
                                }

                                @Nullable
                                public final Object invokeSuspend(@NotNull Object $result) {
                                    this.result = $result;
                                    this.label |= Integer.MIN_VALUE;
                                    return this.this$0.emit(null, this);
                                }
                            };
                        }
                        $result = $continuation.result;
                        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure($result);
                                var6_6 = $continuation;
                                it = value;
                                $i$a$-collectWhile-FlowKt__ReduceKt$first$4 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = it;
                                $continuation.label = 1;
                                InlineMarker.mark(6);
                                v0 = this.$predicate$inlined.invoke(it, $continuation);
                                InlineMarker.mark(7);
                                v1 = v0;
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl31
                            }
                            case 1: {
                                $i$a$-collectWhile-FlowKt__ReduceKt$first$4 = false;
                                it = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl31:
                                // 2 sources

                                if (((Boolean)v1).booleanValue()) {
                                    this.$result$inlined.element = it;
                                    v2 = false;
                                } else {
                                    v2 = true;
                                }
                                if (!v2) {
                                    throw new AbortFlowException(this);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                };
                $continuation.L$0 = predicate;
                $continuation.L$1 = result;
                $continuation.L$2 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var10_5) goto lbl26
lbl25:
                // 1 sources

                return var10_5;
lbl26:
                // 1 sources

                ** GOTO lbl40
            }
            case 1: {
                $i$f$collectWhile = false;
                collector$iv = $continuation.L$2;
                result = (Ref.ObjectRef)$continuation.L$1;
                predicate = (Function2)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl40:
                // 3 sources

                if (result.element == NullSurrogateKt.NULL) {
                    throw new NoSuchElementException("Expected at least one element matching the predicate " + predicate);
                }
                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object firstOrNull(@NotNull Flow<? extends T> var0, @NotNull Continuation<? super T> var1_1) {
        if (!(var1_1 instanceof firstOrNull.1)) ** GOTO lbl-1000
        var8_2 = var1_1;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super firstOrNull.1>)var1_1){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.firstOrNull(null, this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                result = new Ref.ObjectRef();
                $this$collectWhile$iv = $this$firstOrNull;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(result){
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$result$inlined = objectRef;
                    }

                    @Nullable
                    public Object emit(T value, @NotNull Continuation<? super Unit> $completion) {
                        Continuation<? super Unit> continuation = $completion;
                        T it = value;
                        boolean bl = false;
                        this.$result$inlined.element = it;
                        if (!false) {
                            throw new AbortFlowException(this);
                        }
                        return Unit.INSTANCE;
                    }
                };
                $continuation.L$0 = result;
                $continuation.L$1 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var9_4) goto lbl24
lbl23:
                // 1 sources

                return var9_4;
lbl24:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                $i$f$collectWhile = false;
                collector$iv = $continuation.L$1;
                result = (Ref.ObjectRef)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl37:
                // 3 sources

                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object firstOrNull(@NotNull Flow<? extends T> var0, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1_1, @NotNull Continuation<? super T> var2_2) {
        if (!(var2_2 instanceof firstOrNull.3)) ** GOTO lbl-1000
        var9_3 = var2_2;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super firstOrNull.3>)var2_2){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.firstOrNull(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                result = new Ref.ObjectRef();
                $this$collectWhile$iv = $this$firstOrNull;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>((Function2)predicate, result){
                    final /* synthetic */ Function2 $predicate$inlined;
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$predicate$inlined = function2;
                        this.$result$inlined = objectRef;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(T var1_1, @NotNull Continuation<? super Unit> var2_2) {
                        if (!(var2_2 instanceof firstOrNull$$inlined$collectWhile$2$1)) ** GOTO lbl-1000
                        var3_3 = var2_2;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, var2_2){
                                Object L$0;
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ firstOrNull$$inlined$collectWhile$2 this$0;
                                Object L$1;
                                {
                                    this.this$0 = this$0;
                                    super($completion);
                                }

                                @Nullable
                                public final Object invokeSuspend(@NotNull Object $result) {
                                    this.result = $result;
                                    this.label |= Integer.MIN_VALUE;
                                    return this.this$0.emit(null, this);
                                }
                            };
                        }
                        $result = $continuation.result;
                        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure($result);
                                var6_6 = $continuation;
                                it = value;
                                $i$a$-collectWhile-FlowKt__ReduceKt$firstOrNull$4 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = it;
                                $continuation.label = 1;
                                InlineMarker.mark(6);
                                v0 = this.$predicate$inlined.invoke(it, $continuation);
                                InlineMarker.mark(7);
                                v1 = v0;
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl31
                            }
                            case 1: {
                                $i$a$-collectWhile-FlowKt__ReduceKt$firstOrNull$4 = false;
                                it = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl31:
                                // 2 sources

                                if (((Boolean)v1).booleanValue()) {
                                    this.$result$inlined.element = it;
                                    v2 = false;
                                } else {
                                    v2 = true;
                                }
                                if (!v2) {
                                    throw new AbortFlowException(this);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                };
                $continuation.L$0 = result;
                $continuation.L$1 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var10_5) goto lbl24
lbl23:
                // 1 sources

                return var10_5;
lbl24:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                $i$f$collectWhile = false;
                collector$iv = $continuation.L$1;
                result = (Ref.ObjectRef)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl37:
                // 3 sources

                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object last(@NotNull Flow<? extends T> var0, @NotNull Continuation<? super T> var1_1) {
        if (!(var1_1 instanceof last.1)) ** GOTO lbl-1000
        var4_2 = var1_1;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super last.1>)var1_1){
                Object L$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.last(null, this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                result = new Ref.ObjectRef<Object>();
                result.element = NullSurrogateKt.NULL;
                $continuation.L$0 = result;
                $continuation.label = 1;
                v0 = $this$last.collect(new FlowCollector(result){
                    final /* synthetic */ Ref.ObjectRef<Object> $result;
                    {
                        this.$result = $result;
                    }

                    @Nullable
                    public final Object emit(T it, @NotNull Continuation<? super Unit> $completion) {
                        this.$result.element = it;
                        return Unit.INSTANCE;
                    }
                }, $continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl24
            }
            case 1: {
                result = (Ref.ObjectRef<Object>)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl24:
                // 2 sources

                if (result.element == NullSurrogateKt.NULL) {
                    throw new NoSuchElementException("Expected at least one element");
                }
                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object lastOrNull(@NotNull Flow<? extends T> var0, @NotNull Continuation<? super T> var1_1) {
        if (!(var1_1 instanceof lastOrNull.1)) ** GOTO lbl-1000
        var4_2 = var1_1;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super lastOrNull.1>)var1_1){
                Object L$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.lastOrNull(null, this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $continuation.L$0 = result = new Ref.ObjectRef<T>();
                $continuation.label = 1;
                v0 = $this$lastOrNull.collect(new FlowCollector(result){
                    final /* synthetic */ Ref.ObjectRef<T> $result;
                    {
                        this.$result = $result;
                    }

                    @Nullable
                    public final Object emit(T it, @NotNull Continuation<? super Unit> $completion) {
                        this.$result.element = it;
                        return Unit.INSTANCE;
                    }
                }, $continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                result = (Ref.ObjectRef<T>)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl22:
                // 2 sources

                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

