/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.async.ExtensionsKt;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aF\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0014\b\b\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\nH\u0086\b\u00f8\u0001\u0000\u001an\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2/\b\u0004\u0010\t\u001a)\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r\u00a2\u0006\u0002\b\u0011H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0013"}, d2={"handler", "", "T", "Lnet/ccbluex/avocado/event/Event;", "Lnet/ccbluex/avocado/event/Listenable;", "always", "", "priority", "", "action", "Lkotlin/Function1;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lnet/ccbluex/avocado/event/Listenable;Lkotlinx/coroutines/CoroutineDispatcher;ZBLkotlin/jvm/functions/Function3;)V", "Avocado"})
@SourceDebugExtension(value={"SMAP\nListenable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,36:1\n27#1,2:37\n*S KotlinDebug\n*F\n+ 1 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n35#1:37,2\n*E\n"})
public final class ListenableKt {
    public static final /* synthetic */ <T extends Event> void handler(Listenable $this$handler, boolean always, byte priority, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter($this$handler, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        boolean $i$f$handler = false;
        Intrinsics.reifiedOperationMarker(4, "T");
        EventManager.INSTANCE.registerEventHook(Event.class, new EventHook<T>($this$handler, always, priority, action));
    }

    public static /* synthetic */ void handler$default(Listenable $this$handler_u24default, boolean always, byte priority, Function1 action, int n, Object object) {
        if ((n & 1) != 0) {
            always = false;
        }
        if ((n & 2) != 0) {
            priority = 0;
        }
        Intrinsics.checkNotNullParameter($this$handler_u24default, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        boolean $i$f$handler = false;
        Intrinsics.reifiedOperationMarker(4, "T");
        EventManager.INSTANCE.registerEventHook(Event.class, new EventHook($this$handler_u24default, always, priority, action));
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ <T extends Event> void handler(Listenable $this$handler, CoroutineDispatcher dispatcher, boolean always, byte priority, Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object> action) {
        void $this$handler$iv;
        Intrinsics.checkNotNullParameter($this$handler, "<this>");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(action, "action");
        boolean $i$f$handler = false;
        Listenable listenable = $this$handler;
        Intrinsics.needClassReification();
        Function1 action$iv = new Function1<T, Unit>($this$handler, dispatcher, always, action){
            final /* synthetic */ Listenable $this_handler;
            final /* synthetic */ CoroutineDispatcher $dispatcher;
            final /* synthetic */ boolean $always;
            final /* synthetic */ Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $action;
            {
                this.$this_handler = $receiver;
                this.$dispatcher = $dispatcher;
                this.$always = $always;
                this.$action = $action;
            }

            public final void invoke(T it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ExtensionsKt.launchSequence(this.$this_handler, this.$dispatcher, this.$always, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$action, it, null){
                    int label;
                    private /* synthetic */ Object L$0;
                    final /* synthetic */ Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $action;
                    final /* synthetic */ T $it;
                    {
                        this.$action = $action;
                        this.$it = $it;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure(object);
                                CoroutineScope $this$launchSequence = (CoroutineScope)this.L$0;
                                this.label = 1;
                                Object object3 = this.$action.invoke($this$launchSequence, this.$it, this);
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure($result);
                                Object object3 = $result;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invokeSuspend$$forInline(Object $result) {
                        CoroutineScope $this$launchSequence = (CoroutineScope)this.L$0;
                        this.$action.invoke($this$launchSequence, this.$it, this);
                        return Unit.INSTANCE;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        var var3_3 = new /* invalid duplicate definition of identical inner class */;
                        var3_3.L$0 = value;
                        return var3_3;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                });
            }
        };
        boolean $i$f$handler2 = false;
        Intrinsics.reifiedOperationMarker(4, "T");
        EventManager.INSTANCE.registerEventHook(Event.class, new EventHook((Listenable)$this$handler$iv, always, priority, action$iv));
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void handler$default(Listenable $this$handler_u24default, CoroutineDispatcher dispatcher, boolean always, byte priority, Function3 action, int n, Object object) {
        void $this$handler$iv;
        if ((n & 2) != 0) {
            always = false;
        }
        if ((n & 4) != 0) {
            priority = 0;
        }
        Intrinsics.checkNotNullParameter($this$handler_u24default, "<this>");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(action, "action");
        boolean $i$f$handler = false;
        object = $this$handler_u24default;
        Intrinsics.needClassReification();
        Function1 action$iv = new /* invalid duplicate definition of identical inner class */;
        boolean $i$f$handler2 = false;
        Intrinsics.reifiedOperationMarker(4, "T");
        EventManager.INSTANCE.registerEventHook(Event.class, new EventHook((Listenable)$this$handler$iv, always, priority, action$iv));
    }
}

