/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.attack;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.CancellableEvent;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.PlayerTickEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u00019B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J>\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rJ\b\u0010&\u001a\u00020\u001eH\u0002J\b\u0010'\u001a\u00020\u001eH\u0002J\u0012\u0010(\u001a\u00020\r2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030*J\u000e\u0010+\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000bJ\u0006\u0010,\u001a\u00020\u000fJ\u0006\u0010-\u001a\u00020\rJ\u0010\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u000200H\u0002J\u0014\u00101\u001a\u00020\r2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030*H\u0002J\u0006\u00108\u001a\u00020\u001eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u00102\u001a\u00020\u001e\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0013\u00106\u001a\u00020\u001e\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b7\u00104\u00a8\u0006:"}, d2={"Lnet/ccbluex/avocado/utils/attack/LagManager;", "Lnet/ccbluex/avocado/event/Listenable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "packetQueue", "Ljava/util/Deque;", "Lnet/ccbluex/avocado/utils/attack/LagManager$LagPacket;", "getPacketQueue", "()Ljava/util/Deque;", "tickDelay", "", "flushing", "", "lastPosition", "Lnet/minecraft/util/Vec3;", "tickIndex", "delayCounter", "", "hasTarget", "currentPosition", "lagRangeEnabled", "lagRangeDelay", "lagRangeRange", "", "lagRangeWeaponsOnly", "lagRangeAllowTools", "lagRangeBotCheck", "lagRangeTeams", "setLagRangeSettings", "", "enabled", "delay", "range", "weaponsOnly", "allowTools", "botCheck", "teams", "flushQueue", "incrementDelays", "handlePacket", "packet", "Lnet/minecraft/network/Packet;", "setDelay", "getLastPosition", "isFlushing", "isValidTarget", "entityPlayer", "Lnet/minecraft/entity/player/EntityPlayer;", "shouldResetOnPacket", "onTick", "getOnTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "resetLagRange", "LagPacket", "Avocado"})
@SourceDebugExtension(value={"SMAP\nLagManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LagManager.kt\nnet/ccbluex/avocado/utils/attack/LagManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,178:1\n1863#2,2:179\n22#3,7:181\n22#3,7:188\n*S KotlinDebug\n*F\n+ 1 LagManager.kt\nnet/ccbluex/avocado/utils/attack/LagManager\n*L\n81#1:179,2\n141#1:181,7\n151#1:188,7\n*E\n"})
public final class LagManager
implements Listenable,
MinecraftInstance {
    @NotNull
    public static final LagManager INSTANCE;
    @NotNull
    private static final Deque<LagPacket> packetQueue;
    private static int tickDelay;
    private static boolean flushing;
    @NotNull
    private static Vec3 lastPosition;
    private static int tickIndex;
    private static long delayCounter;
    private static boolean hasTarget;
    @Nullable
    private static Vec3 currentPosition;
    private static boolean lagRangeEnabled;
    private static int lagRangeDelay;
    private static float lagRangeRange;
    private static boolean lagRangeWeaponsOnly;
    private static boolean lagRangeAllowTools;
    private static boolean lagRangeBotCheck;
    private static boolean lagRangeTeams;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onPacket;

    private LagManager() {
    }

    @NotNull
    public final Deque<LagPacket> getPacketQueue() {
        return packetQueue;
    }

    public final void setLagRangeSettings(boolean enabled, int delay, float range, boolean weaponsOnly, boolean allowTools, boolean botCheck, boolean teams) {
        lagRangeEnabled = enabled;
        lagRangeDelay = delay;
        lagRangeRange = range;
        lagRangeWeaponsOnly = weaponsOnly;
        lagRangeAllowTools = allowTools;
        lagRangeBotCheck = botCheck;
        lagRangeTeams = teams;
    }

    private final void flushQueue() {
        if (this.getMc().getNetHandler() == null) {
            packetQueue.clear();
        } else {
            flushing = true;
            while (!((Collection)packetQueue).isEmpty()) {
                Packet<?> c03;
                LagPacket lagPacket = packetQueue.peek();
                if (tickDelay > 0) {
                    LagPacket lagPacket2 = lagPacket;
                    Intrinsics.checkNotNull(lagPacket2);
                    if (lagPacket2.getDelay() <= tickDelay) break;
                }
                packetQueue.poll();
                LagPacket lagPacket3 = lagPacket;
                Intrinsics.checkNotNull(lagPacket3);
                PacketUtils.sendPacket$default(lagPacket3.getPacket(), false, 2, null);
                if (!(lagPacket.getPacket() instanceof C03PacketPlayer) || !((C03PacketPlayer)(c03 = lagPacket.getPacket())).isMoving()) continue;
                lastPosition = new Vec3(((C03PacketPlayer)c03).x, ((C03PacketPlayer)c03).y, ((C03PacketPlayer)c03).z);
            }
            flushing = false;
        }
    }

    private final void incrementDelays() {
        Iterable $this$forEach$iv = packetQueue;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            LagPacket it = (LagPacket)element$iv;
            boolean bl = false;
            int n = it.getDelay();
            it.setDelay(n + 1);
        }
    }

    public final boolean handlePacket(@NotNull Packet<?> packet) {
        Packet<?> c03;
        Intrinsics.checkNotNullParameter(packet, "packet");
        this.flushQueue();
        if (packet instanceof C00PacketKeepAlive || packet instanceof C01PacketChatMessage) {
            return false;
        }
        if (tickDelay > 0) {
            packetQueue.offer(new LagPacket(packet));
            return true;
        }
        if (packet instanceof C03PacketPlayer && ((C03PacketPlayer)(c03 = packet)).isMoving()) {
            lastPosition = new Vec3(((C03PacketPlayer)c03).x, ((C03PacketPlayer)c03).y, ((C03PacketPlayer)c03).z);
        }
        return false;
    }

    public final void setDelay(int delay) {
        tickDelay = delay;
    }

    @NotNull
    public final Vec3 getLastPosition() {
        return lastPosition;
    }

    public final boolean isFlushing() {
        return flushing;
    }

    private final boolean isValidTarget(EntityPlayer entityPlayer) {
        block5: {
            block4: {
                if (Intrinsics.areEqual(entityPlayer, this.getMc().thePlayer) || Intrinsics.areEqual(entityPlayer, this.getMc().thePlayer.ridingEntity)) {
                    return false;
                }
                if (Intrinsics.areEqual(entityPlayer, this.getMc().getRenderViewEntity())) break block4;
                Entity entity = this.getMc().getRenderViewEntity();
                if (!Intrinsics.areEqual(entityPlayer, entity != null ? entity.ridingEntity : null)) break block5;
            }
            return false;
        }
        return entityPlayer.deathTime <= 0;
    }

    private final boolean shouldResetOnPacket(Packet<?> packet) {
        ItemStack item;
        Packet<?> packet2 = packet;
        boolean bl = packet2 instanceof C02PacketUseEntity ? true : (packet2 instanceof C07PacketPlayerDigging ? ((C07PacketPlayerDigging)packet).getStatus() != C07PacketPlayerDigging.Action.RELEASE_USE_ITEM : (packet2 instanceof C08PacketPlayerBlockPlacement ? (item = ((C08PacketPlayerBlockPlacement)packet).getStack()) == null || !(item.getItem() instanceof ItemSword) : false));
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

    public final void resetLagRange() {
        this.setDelay(0);
        tickIndex = -1;
        delayCounter = 0L;
        hasTarget = false;
        currentPosition = null;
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

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final Unit onTick$lambda$1(PlayerTickEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getState() == EventState.POST) {
            if (LagManager.INSTANCE.getMc().thePlayer.isDead) {
                INSTANCE.setDelay(0);
            }
            INSTANCE.incrementDelays();
            INSTANCE.flushQueue();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$2(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getPacket() instanceof C00Handshake || event2.getPacket() instanceof C00PacketLoginStart || event2.getPacket() instanceof C00PacketServerQuery || event2.getPacket() instanceof C01PacketPing || event2.getPacket() instanceof C01PacketEncryptionResponse) {
            INSTANCE.setDelay(0);
        }
        if (lagRangeEnabled && INSTANCE.shouldResetOnPacket(event2.getPacket())) {
            INSTANCE.setDelay(0);
            tickIndex = -1;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        INSTANCE = new LagManager();
        packetQueue = new ArrayDeque();
        lastPosition = new Vec3(0.0, 0.0, 0.0);
        tickIndex = -1;
        lagRangeDelay = 150;
        lagRangeRange = 10.0f;
        lagRangeWeaponsOnly = true;
        lagRangeBotCheck = true;
        lagRangeTeams = true;
        Listenable listenable = INSTANCE;
        Function1<CancellableEvent, Unit> action$iv = LagManager::onTick$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PlayerTickEvent.class, new EventHook<PlayerTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = LagManager::onPacket$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PlayerTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/avocado/utils/attack/LagManager$LagPacket;", "", "packet", "Lnet/minecraft/network/Packet;", "<init>", "(Lnet/minecraft/network/Packet;)V", "getPacket", "()Lnet/minecraft/network/Packet;", "delay", "", "getDelay", "()I", "setDelay", "(I)V", "Avocado"})
    public static final class LagPacket {
        @NotNull
        private final Packet<?> packet;
        private int delay;

        public LagPacket(@NotNull Packet<?> packet) {
            Intrinsics.checkNotNullParameter(packet, "packet");
            this.packet = packet;
        }

        @NotNull
        public final Packet<?> getPacket() {
            return this.packet;
        }

        public final int getDelay() {
            return this.delay;
        }

        public final void setDelay(int n) {
            this.delay = n;
        }
    }
}

