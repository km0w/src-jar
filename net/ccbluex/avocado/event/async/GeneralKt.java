/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event.async;

import java.util.function.BooleanSupplier;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import net.ccbluex.avocado.event.async.GeneralKt;
import net.ccbluex.avocado.event.async.TickScheduler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000(\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u000e\b\u0004\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0086H\u00a2\u0006\u0002\u0010\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0086@\u00a2\u0006\u0002\u0010\t\u001a;\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00012#\b\u0004\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00040\fH\u0086H\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0011"}, d2={"waitUntil", "", "condition", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitTicks", "", "ticks", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitConditional", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "elapsedTicks", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGeneral.kt\nKotlin\n*S Kotlin\n*F\n+ 1 General.kt\nnet/ccbluex/avocado/event/async/GeneralKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n22#1:86\n23#1,2:96\n38#1:98\n22#1:101\n23#1,2:111\n38#1:113\n22#1:116\n23#1,2:126\n38#1:128\n318#2,11:74\n318#2,9:87\n327#2,2:99\n318#2,9:102\n327#2,2:114\n318#2,9:117\n327#2,2:129\n1#3:85\n*S KotlinDebug\n*F\n+ 1 General.kt\nnet/ccbluex/avocado/event/async/GeneralKt\n*L\n51#1:86\n51#1:96,2\n51#1:98\n69#1:101\n69#1:111,2\n69#1:113\n69#1:116\n69#1:126,2\n69#1:128\n22#1:74,11\n51#1:87,9\n51#1:99,2\n69#1:102,9\n69#1:114,2\n69#1:117,9\n69#1:129,2\n*E\n"})
public final class GeneralKt {
    @Nullable
    public static final Object waitUntil(@NotNull Function0<Boolean> condition, @NotNull Continuation<? super Integer> $completion) {
        boolean $i$f$waitUntil = false;
        boolean $i$f$suspendCancellableCoroutine = false;
        Continuation<? super Integer> uCont$iv = $completion;
        boolean bl = false;
        CancellableContinuationImpl<? super Integer> cancellable$iv = new CancellableContinuationImpl<Integer>(IntrinsicsKt.intercepted(uCont$iv), 1);
        cancellable$iv.initCancellability();
        CancellableContinuation cont = cancellable$iv;
        boolean bl2 = false;
        Ref.IntRef waitingTick = new Ref.IntRef();
        TickScheduler.INSTANCE.schedule(new BooleanSupplier(waitingTick, condition, cont){
            final /* synthetic */ Ref.IntRef $waitingTick;
            final /* synthetic */ Function0<Boolean> $condition;
            final /* synthetic */ CancellableContinuation<Integer> $cont;
            {
                this.$waitingTick = $waitingTick;
                this.$condition = $condition;
                this.$cont = $cont;
            }

            public final boolean getAsBoolean() {
                int n = this.$waitingTick.element;
                this.$waitingTick.element = n + 1;
                try {
                    int n2;
                    if (this.$condition.invoke().booleanValue()) {
                        ((Continuation)this.$cont).resumeWith(Result.constructor-impl(this.$waitingTick.element));
                        n2 = 1;
                    } else {
                        n2 = 0;
                    }
                    n = n2;
                }
                catch (Throwable e2) {
                    ((Continuation)this.$cont).resumeWith(Result.constructor-impl(ResultKt.createFailure(e2)));
                    n = 1;
                }
                return n != 0;
            }
        });
        Object object = cancellable$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return object;
    }

    private static final Object waitUntil$$forInline(Function0<Boolean> condition, Continuation<? super Integer> $completion) {
        boolean $i$f$waitUntil = false;
        boolean $i$f$suspendCancellableCoroutine = false;
        InlineMarker.mark(0);
        Continuation<? super Integer> uCont$iv = $completion;
        boolean bl = false;
        CancellableContinuationImpl<? super Integer> cancellable$iv = new CancellableContinuationImpl<Integer>(IntrinsicsKt.intercepted(uCont$iv), 1);
        cancellable$iv.initCancellability();
        CancellableContinuation cont = cancellable$iv;
        boolean bl2 = false;
        Ref.IntRef waitingTick = new Ref.IntRef();
        TickScheduler.INSTANCE.schedule(new /* invalid duplicate definition of identical inner class */);
        Object object = cancellable$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        InlineMarker.mark(1);
        return object;
    }

    @Nullable
    public static final Object waitTicks(int ticks, @NotNull Continuation<? super Unit> $completion) {
        if (!(ticks >= 0)) {
            boolean $i$a$-require-GeneralKt$waitTicks$32 = false;
            String $i$a$-require-GeneralKt$waitTicks$32 = "Negative tick: " + ticks;
            throw new IllegalArgumentException($i$a$-require-GeneralKt$waitTicks$32.toString());
        }
        if (ticks == 0) {
            return Unit.INSTANCE;
        }
        Ref.IntRef remainingTick = new Ref.IntRef();
        remainingTick.element = ticks;
        boolean $i$f$waitUntil = false;
        boolean $i$f$suspendCancellableCoroutine = false;
        Continuation<? super Unit> uCont$iv$iv = $completion;
        boolean bl = false;
        CancellableContinuationImpl<? super Unit> cancellable$iv$iv = new CancellableContinuationImpl<Unit>(IntrinsicsKt.intercepted(uCont$iv$iv), 1);
        cancellable$iv$iv.initCancellability();
        CancellableContinuation cont$iv = cancellable$iv$iv;
        boolean bl2 = false;
        Ref.IntRef waitingTick$iv = new Ref.IntRef();
        TickScheduler.INSTANCE.schedule(new BooleanSupplier(waitingTick$iv, cont$iv, remainingTick){
            final /* synthetic */ Ref.IntRef $waitingTick;
            final /* synthetic */ CancellableContinuation $cont;
            final /* synthetic */ Ref.IntRef $remainingTick$inlined;
            {
                this.$waitingTick = $waitingTick;
                this.$cont = $cont;
                this.$remainingTick$inlined = intRef;
            }

            public final boolean getAsBoolean() {
                int n = this.$waitingTick.element;
                this.$waitingTick.element = n + 1;
                try {
                    int n2;
                    boolean bl = false;
                    this.$remainingTick$inlined.element += -1;
                    if (this.$remainingTick$inlined.element == 0) {
                        ((Continuation)this.$cont).resumeWith(Result.constructor-impl(this.$waitingTick.element));
                        n2 = 1;
                    } else {
                        n2 = 0;
                    }
                    n = n2;
                }
                catch (Throwable e2) {
                    ((Continuation)this.$cont).resumeWith(Result.constructor-impl(ResultKt.createFailure(e2)));
                    n = 1;
                }
                return n != 0;
            }
        });
        Object object = cancellable$iv$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object waitConditional(int var0, @NotNull Function1<? super Integer, Boolean> var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof waitConditional.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super waitConditional.1>)$completion){
                int I$0;
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GeneralKt.waitConditional(0, null, this);
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $i$f$waitConditional = false;
                if (!(ticks >= 0)) {
                    $i$a$-require-GeneralKt$waitConditional$2 = false;
                    $i$a$-require-GeneralKt$waitConditional$2 = "Negative tick: " + ticks;
                    throw new IllegalArgumentException($i$a$-require-GeneralKt$waitConditional$2.toString());
                }
                if (ticks == 0) {
                    return Boxing.boxBoolean(true);
                }
                elapsedTicks = new Ref.IntRef();
                $i$f$waitUntil = false;
                $i$f$suspendCancellableCoroutine = false;
                $continuation.L$0 = callback;
                $continuation.L$1 = elapsedTicks;
                $continuation.I$0 = ticks;
                $continuation.label = 1;
                uCont$iv$iv = $continuation;
                $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendCancellableCoroutine$2$iv$iv = false;
                cancellable$iv$iv = new CancellableContinuationImpl<T>(IntrinsicsKt.intercepted(uCont$iv$iv), 1);
                cancellable$iv$iv.initCancellability();
                cont$iv = cancellable$iv$iv;
                $i$a$-suspendCancellableCoroutine-GeneralKt$waitUntil$2$iv = false;
                waitingTick$iv = new Ref.IntRef();
                TickScheduler.INSTANCE.schedule(new BooleanSupplier(waitingTick$iv, cont$iv, elapsedTicks, ticks, (Function1)callback){
                    final /* synthetic */ Ref.IntRef $waitingTick;
                    final /* synthetic */ CancellableContinuation $cont;
                    final /* synthetic */ Ref.IntRef $elapsedTicks$inlined;
                    final /* synthetic */ int $ticks$inlined;
                    final /* synthetic */ Function1 $callback$inlined;
                    {
                        this.$waitingTick = $waitingTick;
                        this.$cont = $cont;
                        this.$elapsedTicks$inlined = intRef;
                        this.$ticks$inlined = n;
                        this.$callback$inlined = function1;
                    }

                    /*
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final boolean getAsBoolean() {
                        int n = this.$waitingTick.element;
                        this.$waitingTick.element = n + 1;
                        try {
                            boolean bl = false;
                            if (this.$elapsedTicks$inlined.element < this.$ticks$inlined) {
                                int n2 = this.$elapsedTicks$inlined.element;
                                this.$elapsedTicks$inlined.element = n2 + 1;
                                if ((Boolean)this.$callback$inlined.invoke(n2) == false) return 0 != 0;
                            }
                            boolean bl2 = true;
                            if (!bl2) return 0 != 0;
                            ((Continuation)this.$cont).resumeWith(Result.constructor-impl(this.$waitingTick.element));
                            return 1 != 0;
                        }
                        catch (Throwable e2) {
                            ((Continuation)this.$cont).resumeWith(Result.constructor-impl(ResultKt.createFailure(e2)));
                            return 1 != 0;
                        }
                    }
                });
                v0 = cancellable$iv$iv.getResult();
                if (v0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended($continuation);
                }
                v1 = v0;
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl55
            }
            case 1: {
                $i$f$waitConditional = false;
                $i$f$waitUntil = false;
                $i$f$suspendCancellableCoroutine = false;
                ticks = $continuation.I$0;
                elapsedTicks = (Ref.IntRef)$continuation.L$1;
                (Function1)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v1 = $result;
lbl55:
                // 2 sources

                return Boxing.boxBoolean(elapsedTicks.element >= ticks);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final Object waitConditional$$forInline(int ticks, Function1<? super Integer, Boolean> callback, Continuation<? super Boolean> $completion) {
        boolean $i$f$waitConditional = false;
        boolean bl = ticks >= 0;
        if (!bl) {
            boolean $i$a$-require-GeneralKt$waitConditional$32 = false;
            String $i$a$-require-GeneralKt$waitConditional$32 = "Negative tick: " + ticks;
            throw new IllegalArgumentException($i$a$-require-GeneralKt$waitConditional$32.toString());
        }
        if (ticks == 0) {
            return true;
        }
        Ref.IntRef elapsedTicks = new Ref.IntRef();
        boolean $i$f$waitUntil = false;
        boolean $i$f$suspendCancellableCoroutine = false;
        InlineMarker.mark(0);
        Continuation<? super Boolean> uCont$iv$iv = $completion;
        boolean bl2 = false;
        CancellableContinuationImpl<? super Boolean> cancellable$iv$iv = new CancellableContinuationImpl<Boolean>(IntrinsicsKt.intercepted(uCont$iv$iv), 1);
        cancellable$iv$iv.initCancellability();
        CancellableContinuation cont$iv = cancellable$iv$iv;
        boolean bl3 = false;
        Ref.IntRef waitingTick$iv = new Ref.IntRef();
        TickScheduler.INSTANCE.schedule(new /* invalid duplicate definition of identical inner class */);
        if (cancellable$iv$iv.getResult() == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        InlineMarker.mark(1);
        return elapsedTicks.element >= ticks;
    }
}

