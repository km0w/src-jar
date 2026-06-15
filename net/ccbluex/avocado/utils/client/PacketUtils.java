/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import io.netty.util.concurrent.GenericFutureListener;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import net.ccbluex.avocado.event.DelayedPacketProcessEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.GameLoopEvent;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.modules.combat.FakeLag;
import net.ccbluex.avocado.features.module.modules.combat.Velocity;
import net.ccbluex.avocado.injection.implementations.IMixinEntity;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PPSCounter;
import net.ccbluex.avocado.utils.client.PacketUtilsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.INetHandler;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\n\u001a\u00020\u000b2\u0010\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\rJ\u0012\u0010\n\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0007J\u0006\u0010\u000f\u001a\u00020\u000bJ\u001e\u0010\u001b\u001a\u00020\u00112\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u000bH\u0007J3\u0010\u001e\u001a\u00020\u00112\u001a\u0010\u001f\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00070 \"\u0006\u0012\u0002\b\u00030\u00072\b\b\u0002\u0010!\u001a\u00020\u000bH\u0007\u00a2\u0006\u0002\u0010\"J)\u0010#\u001a\u00020\u00112\u001a\u0010\u001f\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00070 \"\u0006\u0012\u0002\b\u00030\u0007H\u0007\u00a2\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007H\u0003R\u0018\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0015\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0017\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u0019\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001a\u0010\u0013\u00a8\u0006&"}, d2={"Lnet/ccbluex/avocado/utils/client/PacketUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "queuedPackets", "Lkotlin/collections/ArrayDeque;", "Lnet/minecraft/network/Packet;", "queueLock", "Ljava/util/concurrent/locks/ReentrantLock;", "schedulePacketProcess", "", "elements", "", "element", "isQueueEmpty", "onTick", "", "getOnTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "onGameLoop", "getOnGameLoop", "onWorld", "getOnWorld", "sendPacket", "packet", "triggerEvent", "sendPackets", "packets", "", "triggerEvents", "([Lnet/minecraft/network/Packet;Z)V", "handlePackets", "([Lnet/minecraft/network/Packet;)V", "handlePacket", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPacketUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PacketUtils.kt\nnet/ccbluex/avocado/utils/client/PacketUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CollectionExtension.kt\nnet/ccbluex/avocado/utils/kotlin/CollectionExtensionKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,250:1\n13409#2,2:251\n13409#2,2:253\n1#3:255\n3#4,15:256\n22#5,7:271\n30#5,6:278\n27#5,2:284\n22#5,7:286\n22#5,7:293\n*S KotlinDebug\n*F\n+ 1 PacketUtils.kt\nnet/ccbluex/avocado/utils/client/PacketUtils\n*L\n139#1:251,2\n143#1:253,2\n98#1:256,15\n47#1:271,7\n59#1:278,6\n59#1:284,2\n92#1:286,7\n109#1:293,7\n*E\n"})
public final class PacketUtils
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final PacketUtils INSTANCE;
    @NotNull
    private static final ArrayDeque<Packet<?>> queuedPackets;
    @NotNull
    private static final ReentrantLock queueLock;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onGameLoop;
    @NotNull
    private static final Unit onWorld;

    private PacketUtils() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final boolean schedulePacketProcess(@NotNull Collection<? extends Packet<?>> elements) {
        boolean bl;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Lock lock = queueLock;
        lock.lock();
        try {
            boolean bl2 = false;
            bl = queuedPackets.addAll(elements);
        }
        finally {
            lock.unlock();
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final boolean schedulePacketProcess(@NotNull Packet<?> element) {
        boolean bl;
        Intrinsics.checkNotNullParameter(element, "element");
        Lock lock = queueLock;
        lock.lock();
        try {
            boolean bl2 = false;
            bl = queuedPackets.add(element);
        }
        finally {
            lock.unlock();
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final boolean isQueueEmpty() {
        boolean bl;
        Lock lock = queueLock;
        lock.lock();
        try {
            boolean bl2 = false;
            bl = queuedPackets.isEmpty();
        }
        finally {
            lock.unlock();
        }
        return bl;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnGameLoop() {
        return onGameLoop;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @JvmStatic
    public static final void sendPacket(@NotNull Packet<?> packet, boolean triggerEvent) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        if (triggerEvent) {
            NetHandlerPlayClient netHandlerPlayClient = INSTANCE.getMc().getNetHandler();
            if (netHandlerPlayClient != null) {
                netHandlerPlayClient.addToSendQueue(packet);
            }
            return;
        }
        Object object = INSTANCE.getMc().getNetHandler();
        if (object == null || (object = ((NetHandlerPlayClient)object).getNetworkManager()) == null) {
            return;
        }
        Object netManager = object;
        PPSCounter.INSTANCE.registerType(PPSCounter.PacketType.SEND);
        if (((NetworkManager)netManager).isChannelOpen()) {
            ((NetworkManager)netManager).flushOutboundQueue();
            ((NetworkManager)netManager).dispatchPacket(packet, null);
        } else {
            ReentrantReadWriteLock reentrantReadWriteLock = ((NetworkManager)netManager).readWriteLock;
            Intrinsics.checkNotNullExpressionValue(reentrantReadWriteLock, "readWriteLock");
            ReentrantReadWriteLock reentrantReadWriteLock2 = reentrantReadWriteLock;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock2.readLock();
            int n = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
            for (int j = 0; j < n; ++j) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock2.writeLock();
            writeLock.lock();
            try {
                boolean bl = false;
                Queue<NetworkManager.InboundHandlerTuplePacketListener> queue = ((NetworkManager)netManager).outboundPacketsQueue;
                Intrinsics.checkNotNullExpressionValue(queue, "outboundPacketsQueue");
                Collection collection = queue;
                GenericFutureListener[] genericFutureListenerArray = new GenericFutureListener[]{null};
                collection.add(new NetworkManager.InboundHandlerTuplePacketListener(packet, genericFutureListenerArray));
                Unit unit = Unit.INSTANCE;
            }
            finally {
                for (int j = 0; j < n; ++j) {
                    readLock.lock();
                }
                writeLock.unlock();
            }
        }
    }

    public static /* synthetic */ void sendPacket$default(Packet packet, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        PacketUtils.sendPacket(packet, bl);
    }

    @JvmStatic
    public static final void sendPackets(@NotNull Packet<?>[] packets, boolean triggerEvents) {
        Intrinsics.checkNotNullParameter(packets, "packets");
        Packet<?>[] $this$forEach$iv = packets;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int j = 0; j < n; ++j) {
            Packet<?> element$iv;
            Packet<?> it = element$iv = $this$forEach$iv[j];
            boolean bl = false;
            PacketUtils.sendPacket(it, triggerEvents);
        }
    }

    public static /* synthetic */ void sendPackets$default(Packet[] packetArray, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        PacketUtils.sendPackets(packetArray, bl);
    }

    @JvmStatic
    public static final void handlePackets(Packet<?> ... packets) {
        Intrinsics.checkNotNullParameter(packets, "packets");
        Packet<?>[] $this$forEach$iv = packets;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int j = 0; j < n; ++j) {
            Packet<?> element$iv;
            Packet<?> it = element$iv = $this$forEach$iv[j];
            boolean bl = false;
            PacketUtils.handlePacket(it);
        }
    }

    @JvmStatic
    private static final void handlePacket(Packet<?> packet) {
        Object $this$handlePacket_u24lambda_u2418;
        Object object = INSTANCE;
        try {
            $this$handlePacket_u24lambda_u2418 = object;
            boolean bl = false;
            Intrinsics.checkNotNull(packet, "null cannot be cast to non-null type net.minecraft.network.Packet<net.minecraft.network.play.INetHandlerPlayClient>");
            packet.processPacket((INetHandler)((PacketUtils)$this$handlePacket_u24lambda_u2418).getMc().getNetHandler());
            $this$handlePacket_u24lambda_u2418 = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable bl) {
            $this$handlePacket_u24lambda_u2418 = Result.constructor-impl(ResultKt.createFailure(bl));
        }
        object = $this$handlePacket_u24lambda_u2418;
        if (Result.isSuccess-impl(object)) {
            Unit it = (Unit)object;
            boolean bl = false;
            PPSCounter.INSTANCE.registerType(PPSCounter.PacketType.RECEIVED);
        }
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Override
    public boolean handleEvents() {
        return Listenable.DefaultImpls.handleEvents(this);
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @Nullable
    public Listenable getParent() {
        return Listenable.DefaultImpls.getParent(this);
    }

    private static final Unit onTick$lambda$4(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        for (Entity entity : PacketUtils.INSTANCE.getMc().theWorld.loadedEntityList) {
            if (!(entity instanceof EntityLivingBase)) continue;
            IMixinEntity iMixinEntity = entity;
            IMixinEntity iMixinEntity2 = iMixinEntity instanceof IMixinEntity ? (IMixinEntity)iMixinEntity : null;
            if (iMixinEntity2 == null) continue;
            IMixinEntity $this$onTick_u24lambda_u244_u24lambda_u243 = iMixinEntity = iMixinEntity2;
            boolean bl = false;
            if ($this$onTick_u24lambda_u244_u24lambda_u243.getTruePos()) continue;
            PacketUtilsKt.updateSpawnPosition$default($this$onTick_u24lambda_u244_u24lambda_u243, PlayerExtensionKt.getCurrPos(entity), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onGameLoop$lambda$12(GameLoopEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((DelayedPacketProcessEvent)EventManager.INSTANCE.call((Event)new DelayedPacketProcessEvent())).isCancelled()) {
            return Unit.INSTANCE;
        }
        Lock lock = queueLock;
        lock.lock();
        try {
            boolean bl = false;
            Collection $this$removeEach_u24default$iv = queuedPackets;
            int max$iv = $this$removeEach_u24default$iv.size();
            boolean $i$f$removeEach = false;
            int i$iv = 0;
            Iterator iterator$iv = $this$removeEach_u24default$iv.iterator();
            while (iterator$iv.hasNext() && i$iv <= max$iv) {
                Object next$iv = iterator$iv.next();
                Packet packet = (Packet)next$iv;
                boolean bl2 = false;
                PacketUtils.handlePacket(packet);
                PacketEvent packetEvent = new PacketEvent(packet, EventState.RECEIVE);
                EventManager.INSTANCE.call((Event)packetEvent, FakeLag.INSTANCE);
                EventManager.INSTANCE.call((Event)packetEvent, Velocity.INSTANCE);
                if (!true) continue;
                iterator$iv.remove();
                ++i$iv;
            }
            Unit unit = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onWorld$lambda$14(WorldEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getWorldClient() == null) {
            Lock lock = queueLock;
            lock.lock();
            try {
                boolean bl = false;
                queuedPackets.clear();
                Unit unit = Unit.INSTANCE;
            }
            finally {
                lock.unlock();
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler$iv$iv;
        void dispatcher$iv;
        byte priority$iv;
        Listenable $this$handler_u24default$iv;
        INSTANCE = new PacketUtils();
        queuedPackets = new ArrayDeque();
        queueLock = new ReentrantLock();
        Listenable listenable = INSTANCE;
        int n = 2;
        Function1<GameTickEvent, Unit> action$iv = PacketUtils::onTick$lambda$4;
        boolean always$iv22 = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv22, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        CoroutineDispatcher always$iv22 = Dispatchers.getMain();
        byte priority$iv2 = 2;
        int always$iv = 0;
        $i$f$handler = false;
        Listenable listenable2 = $this$handler_u24default$iv;
        Function1 action$iv$iv = new Function1<PacketEvent, Unit>($this$handler_u24default$iv, (CoroutineDispatcher)dispatcher$iv, always$iv != 0){
            final /* synthetic */ Listenable $this_handler;
            final /* synthetic */ CoroutineDispatcher $dispatcher;
            final /* synthetic */ boolean $always;
            {
                this.$this_handler = $receiver;
                this.$dispatcher = $dispatcher;
                this.$always = $always;
            }

            /*
             * Ignored method signature, as it can't be verified against descriptor
             */
            public final void invoke(Event it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ExtensionsKt.launchSequence(this.$this_handler, this.$dispatcher, this.$always, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(it, null){
                    int label;
                    private /* synthetic */ Object L$0;
                    final /* synthetic */ Event $it;
                    {
                        this.$it = $it;
                        super(2, $completion);
                    }

                    public final Object invokeSuspend(Object $completion) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure($completion);
                                CoroutineScope $this$launchSequence = (CoroutineScope)this.L$0;
                                Continuation cfr_ignored_0 = (Continuation)this;
                                PacketEvent event2 = (PacketEvent)this.$it;
                                boolean bl = false;
                                WorldClient worldClient = PacketUtils.INSTANCE.getMc().theWorld;
                                if (worldClient != null) {
                                    WorldClient world = worldClient;
                                    Packet<?> packet = event2.getPacket();
                                    if (packet instanceof S0CPacketSpawnPlayer) {
                                        IMixinEntity iMixinEntity = world.getEntityByID(((S0CPacketSpawnPlayer)packet).getEntityID());
                                        IMixinEntity iMixinEntity2 = iMixinEntity instanceof IMixinEntity ? (IMixinEntity)iMixinEntity : null;
                                        if (iMixinEntity2 != null) {
                                            IMixinEntity $this$onPacket_u24lambda_u249_u24lambda_u245 = iMixinEntity = iMixinEntity2;
                                            boolean bl2 = false;
                                            PacketUtilsKt.updateSpawnPosition$default($this$onPacket_u24lambda_u249_u24lambda_u245, new Vec3(PacketUtilsKt.getRealX((S0CPacketSpawnPlayer)packet), PacketUtilsKt.getRealY((S0CPacketSpawnPlayer)packet), PacketUtilsKt.getRealZ((S0CPacketSpawnPlayer)packet)), false, 2, null);
                                        }
                                    } else if (packet instanceof S0FPacketSpawnMob) {
                                        IMixinEntity iMixinEntity = world.getEntityByID(((S0FPacketSpawnMob)packet).getEntityID());
                                        IMixinEntity iMixinEntity3 = iMixinEntity instanceof IMixinEntity ? (IMixinEntity)iMixinEntity : null;
                                        if (iMixinEntity3 != null) {
                                            IMixinEntity $this$onPacket_u24lambda_u249_u24lambda_u246 = iMixinEntity = iMixinEntity3;
                                            boolean bl3 = false;
                                            PacketUtilsKt.updateSpawnPosition$default($this$onPacket_u24lambda_u249_u24lambda_u246, new Vec3(PacketUtilsKt.getRealX((S0FPacketSpawnMob)packet), PacketUtilsKt.getRealY((S0FPacketSpawnMob)packet), PacketUtilsKt.getRealZ((S0FPacketSpawnMob)packet)), false, 2, null);
                                        }
                                    } else if (packet instanceof S14PacketEntity) {
                                        IMixinEntity mixinEntity;
                                        Entity entity = ((S14PacketEntity)packet).getEntity(world);
                                        IMixinEntity iMixinEntity = mixinEntity = entity instanceof IMixinEntity ? (IMixinEntity)entity : null;
                                        if (iMixinEntity != null) {
                                            IMixinEntity $this$onPacket_u24lambda_u249_u24lambda_u246;
                                            IMixinEntity $this$onPacket_u24lambda_u249_u24lambda_u247 = $this$onPacket_u24lambda_u249_u24lambda_u246 = iMixinEntity;
                                            boolean bl4 = false;
                                            if (!$this$onPacket_u24lambda_u249_u24lambda_u247.getTruePos()) {
                                                PacketUtilsKt.updateSpawnPosition$default($this$onPacket_u24lambda_u249_u24lambda_u247, PlayerExtensionKt.getCurrPos(entity), false, 2, null);
                                            }
                                            $this$onPacket_u24lambda_u249_u24lambda_u247.setTrueX($this$onPacket_u24lambda_u249_u24lambda_u247.getTrueX() + PacketUtilsKt.getRealMotionX((S14PacketEntity)packet));
                                            $this$onPacket_u24lambda_u249_u24lambda_u247.setTrueY($this$onPacket_u24lambda_u249_u24lambda_u247.getTrueY() + PacketUtilsKt.getRealMotionY((S14PacketEntity)packet));
                                            $this$onPacket_u24lambda_u249_u24lambda_u247.setTrueZ($this$onPacket_u24lambda_u249_u24lambda_u247.getTrueZ() + PacketUtilsKt.getRealMotionZ((S14PacketEntity)packet));
                                        }
                                    } else if (packet instanceof S18PacketEntityTeleport) {
                                        IMixinEntity iMixinEntity = world.getEntityByID(((S18PacketEntityTeleport)packet).getEntityId());
                                        IMixinEntity iMixinEntity4 = iMixinEntity instanceof IMixinEntity ? (IMixinEntity)iMixinEntity : null;
                                        if (iMixinEntity4 != null) {
                                            IMixinEntity $this$onPacket_u24lambda_u249_u24lambda_u248 = iMixinEntity = iMixinEntity4;
                                            boolean bl5 = false;
                                            PacketUtilsKt.updateSpawnPosition($this$onPacket_u24lambda_u249_u24lambda_u248, new Vec3(PacketUtilsKt.getRealX((S18PacketEntityTeleport)packet), PacketUtilsKt.getRealY((S18PacketEntityTeleport)packet), PacketUtilsKt.getRealZ((S18PacketEntityTeleport)packet)), true);
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook((Listenable)$this$handler$iv$iv, always$iv != 0, priority$iv2, action$iv$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = -5;
        Function1<Event, Unit> action$iv2 = PacketUtils::onGameLoop$lambda$12;
        boolean always$iv3 = false;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameLoopEvent.class, new EventHook<GameLoopEvent>($this$handler_u24default$iv, always$iv3, priority$iv, action$iv2));
        onGameLoop = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        priority$iv = -1;
        action$iv2 = PacketUtils::onWorld$lambda$14;
        always$iv3 = false;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<GameLoopEvent>($this$handler_u24default$iv, always$iv3, priority$iv, action$iv2));
        onWorld = Unit.INSTANCE;
    }
}

