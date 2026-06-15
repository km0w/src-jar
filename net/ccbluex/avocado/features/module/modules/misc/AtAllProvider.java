/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import com.mojang.authlib.GameProfile;
import java.util.Collection;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.network.play.client.C01PacketChatMessage;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001c\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001a\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/AtAllProvider;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "delay", "Lkotlin/ranges/IntRange;", "getDelay", "()Lkotlin/ranges/IntRange;", "delay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "retry", "", "getRetry", "()Z", "retry$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "sendQueue", "Lkotlin/collections/ArrayDeque;", "", "retryQueue", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "onDisable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAtAllProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtAllProvider.kt\nnet/ccbluex/avocado/features/module/modules/misc/AtAllProvider\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,86:1\n22#2,7:87\n*S KotlinDebug\n*F\n+ 1 AtAllProvider.kt\nnet/ccbluex/avocado/features/module/modules/misc/AtAllProvider\n*L\n53#1:87,7\n*E\n"})
public final class AtAllProvider
extends Module {
    @NotNull
    public static final AtAllProvider INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntRangeValue delay$delegate;
    @NotNull
    private static final BoolValue retry$delegate;
    @NotNull
    private static final ArrayDeque<String> sendQueue;
    @NotNull
    private static final ArrayDeque<String> retryQueue;
    @NotNull
    private static final ReentrantLock lock;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onPacket;

    private AtAllProvider() {
        super("AtAllProvider", Category.MISC, 0, false, null, null, true, false, false, false, 828, null);
    }

    private final IntRange getDelay() {
        return (IntRange)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getRetry() {
        return (Boolean)retry$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onDisable() {
        Lock lock = AtAllProvider.lock;
        lock.lock();
        try {
            boolean bl = false;
            sendQueue.clear();
            retryQueue.clear();
            Unit unit = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        super.onDisable();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onPacket$lambda$3(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!(event2.getPacket() instanceof C01PacketChatMessage)) {
            return Unit.INSTANCE;
        }
        String message = ((C01PacketChatMessage)event2.getPacket()).message;
        Intrinsics.checkNotNull(message);
        if (!StringsKt.contains$default((CharSequence)message, "@a", false, 2, null)) {
            return Unit.INSTANCE;
        }
        Lock lock = AtAllProvider.lock;
        lock.lock();
        try {
            boolean bl = false;
            String selfName = AtAllProvider.INSTANCE.getMc().thePlayer.getName();
            for (NetworkPlayerInfo playerInfo : INSTANCE.getMc().getNetHandler().getPlayerInfoMap()) {
                String playerName;
                Object object = playerInfo;
                String string = object != null && (object = ((NetworkPlayerInfo)object).getGameProfile()) != null ? ((GameProfile)object).getName() : (playerName = null);
                if (Intrinsics.areEqual(playerName, selfName)) continue;
                String string2 = playerName;
                if (string2 == null || (string2 = StringsKt.replace$default(string2, "[^a-zA-Z0-9_]", "", false, 4, null)) == null) continue;
                String it = string2;
                boolean bl2 = false;
                String string3 = StringsKt.replace$default(message, "@a", it, false, 4, null);
                string2 = string3;
                if (string3 == null) {
                    continue;
                }
                String filteredName = string2;
                ((Collection)sendQueue).add(filteredName);
            }
            if (INSTANCE.getRetry()) {
                retryQueue.clear();
                CollectionsKt.addAll((Collection)retryQueue, (Iterable)sendQueue);
            }
            Unit unit = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        event2.cancelEvent();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ ReentrantLock access$getLock$p() {
        return lock;
    }

    public static final /* synthetic */ IntRange access$getDelay(AtAllProvider $this) {
        return $this.getDelay();
    }

    public static final /* synthetic */ ArrayDeque access$getSendQueue$p() {
        return sendQueue;
    }

    public static final /* synthetic */ boolean access$getRetry(AtAllProvider $this) {
        return $this.getRetry();
    }

    public static final /* synthetic */ ArrayDeque access$getRetryQueue$p() {
        return retryQueue;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AtAllProvider.class, "delay", "getDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(AtAllProvider.class, "retry", "getRetry()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AtAllProvider();
        delay$delegate = Configurable.intRange$default(INSTANCE, "Delay", new IntRange(500, 1000), new IntRange(0, 20000), null, null, 24, null);
        retry$delegate = Configurable.boolean$default(INSTANCE, "Retry", false, null, 4, null);
        sendQueue = new ArrayDeque();
        retryQueue = new ArrayDeque();
        lock = new ReentrantLock();
        ExtensionsKt.loopSequence$default(INSTANCE, null, false, (byte)0, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        Lock lock = AtAllProvider.access$getLock$p();
                        lock.lock();
                        try {
                            boolean bl = false;
                            if (AtAllProvider.access$getSendQueue$p().isEmpty()) {
                                if (!AtAllProvider.access$getRetry(AtAllProvider.INSTANCE) || AtAllProvider.access$getRetryQueue$p().isEmpty()) {
                                    Unit unit = Unit.INSTANCE;
                                    return unit;
                                }
                                CollectionsKt.addAll((Collection)AtAllProvider.access$getSendQueue$p(), AtAllProvider.access$getRetryQueue$p());
                            }
                            AtAllProvider.INSTANCE.getMc().thePlayer.sendChatMessage((String)AtAllProvider.access$getSendQueue$p().removeFirst());
                            Unit unit = Unit.INSTANCE;
                        }
                        finally {
                            lock.unlock();
                        }
                        this.label = 1;
                        Object object3 = DelayKt.delay(RangesKt.random(AtAllProvider.access$getDelay(AtAllProvider.INSTANCE), (Random)Random.Default), this);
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

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 7, null);
        onUpdate = Unit.INSTANCE;
        object = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = AtAllProvider::onPacket$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

