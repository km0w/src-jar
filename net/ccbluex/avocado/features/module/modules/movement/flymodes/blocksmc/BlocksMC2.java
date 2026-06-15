/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.blocksmc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u000fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0011\u001a\u00020\u000f\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/blocksmc/BlocksMC2;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "isFlying", "", "isNotUnder", "isBlinked", "jumped", "packets", "", "Lnet/minecraft/network/Packet;", "packetsReceived", "onUpdate", "", "onDisable", "onWorld", "getOnWorld", "()Lkotlin/Unit;", "Lkotlin/Unit;", "handleTimerSlow", "player", "Lnet/minecraft/client/entity/EntityPlayerSP;", "shouldFly", "world", "Lnet/minecraft/world/World;", "handlePlayerFlying", "onPacket", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "onMotion", "Lnet/ccbluex/avocado/event/MotionEvent;", "blink", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBlocksMC2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlocksMC2.kt\nnet/ccbluex/avocado/features/module/modules/movement/flymodes/blocksmc/BlocksMC2\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,210:1\n37#2,2:211\n37#2,2:213\n37#2,2:215\n22#3,7:217\n*S KotlinDebug\n*F\n+ 1 BlocksMC2.kt\nnet/ccbluex/avocado/features/module/modules/movement/flymodes/blocksmc/BlocksMC2\n*L\n179#1:211,2\n194#1:213,2\n204#1:215,2\n102#1:217,7\n*E\n"})
public final class BlocksMC2
extends FlyMode
implements Listenable {
    @NotNull
    public static final BlocksMC2 INSTANCE;
    private static boolean isFlying;
    private static boolean isNotUnder;
    private static boolean isBlinked;
    private static boolean jumped;
    @NotNull
    private static final List<Packet<?>> packets;
    @NotNull
    private static final List<Packet<?>> packetsReceived;
    @NotNull
    private static final Unit onWorld;

    private BlocksMC2() {
        super("BlocksMC2");
    }

    @Override
    public void onUpdate() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return;
        }
        WorldClient world = worldClient;
        if (isFlying) {
            if (player.onGround && Fly.INSTANCE.getStopOnLanding()) {
                if (Fly.INSTANCE.getDebugFly()) {
                    ClientUtilsKt.chat("Ground Detected.. Stopping Fly");
                }
                Fly.INSTANCE.setState(false);
            }
            if (!PlayerExtensionKt.isMoving(player) && Fly.INSTANCE.getStopOnNoMove()) {
                if (Fly.INSTANCE.getDebugFly()) {
                    ClientUtilsKt.chat("No Movement Detected.. Stopping Fly. (Could be flagged)");
                }
                Fly.INSTANCE.setState(false);
            }
        }
        if (this.shouldFly(player, world)) {
            if (isBlinked) {
                if (Fly.INSTANCE.getStable()) {
                    player.motionY = 0.0;
                }
                this.handleTimerSlow(player);
                this.handlePlayerFlying(player);
            } else if (player.onGround) {
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
            }
        } else if (Fly.INSTANCE.getDebugFly()) {
            ClientUtilsKt.chat("Pls stand under a block");
        }
    }

    @Override
    public void onDisable() {
        isNotUnder = false;
        isFlying = false;
        jumped = false;
        isBlinked = false;
        if (this.getMc().thePlayer == null) {
            return;
        }
        this.blink();
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    private final void handleTimerSlow(EntityPlayerSP player) {
        this.getMc().timer.timerSpeed = !player.onGround && Fly.INSTANCE.getTimerSlowed() ? (player.ticksExisted % 4 == 0 ? 0.45f : 0.4f) : 1.0f;
    }

    private final boolean shouldFly(EntityPlayerSP player, World world) {
        return world.getCollidingBoundingBoxes(player, player.getEntityBoundingBox().offset(0.0, 0.5, 0.0)).isEmpty() || isFlying;
    }

    private final void handlePlayerFlying(EntityPlayerSP player) {
        switch (PlayerExtensionKt.getAirTicks(player)) {
            case 0: {
                if (!isNotUnder) break;
                MovementUtils.strafe$default(MovementUtils.INSTANCE, Fly.INSTANCE.getBoostSpeed() + Fly.INSTANCE.getExtraBoost(), false, null, 0.0, 14, null);
                PlayerExtensionKt.tryJump(player);
                isFlying = true;
                isNotUnder = false;
                break;
            }
            case 1: {
                if (!isFlying) break;
                MovementUtils.strafe$default(MovementUtils.INSTANCE, Fly.INSTANCE.getBoostSpeed(), false, null, 0.0, 14, null);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (this.getMc().thePlayer == null || this.getMc().theWorld == null || this.getMc().thePlayer.isDead) {
            return;
        }
        if (event2.isCancelled()) {
            return;
        }
        Packet<?> packet2 = packet;
        if (packet2 instanceof C00Handshake || packet2 instanceof C00PacketServerQuery || packet2 instanceof C01PacketPing || packet2 instanceof S02PacketChat || packet2 instanceof S40PacketDisconnect) {
            return;
        }
        if (!isBlinked) {
            List<Packet<?>> list;
            isNotUnder = true;
            isBlinked = true;
            if (Fly.INSTANCE.getDebugFly()) {
                ClientUtilsKt.chat("blinked.. fly now!");
            }
            if (event2.getEventType() == EventState.RECEIVE && this.getMc().thePlayer.ticksExisted > 10) {
                event2.cancelEvent();
                list = packetsReceived;
                synchronized (list) {
                    boolean $i$a$-synchronized-BlocksMC2$onPacket$32 = false;
                    ((Collection)packetsReceived).add(packet);
                    Unit $i$a$-synchronized-BlocksMC2$onPacket$32 = Unit.INSTANCE;
                }
            }
            if (event2.getEventType() == EventState.SEND) {
                list = packets;
                synchronized (list) {
                    boolean bl = false;
                    Collection $this$toTypedArray$iv = packets;
                    boolean $i$f$toTypedArray = false;
                    Collection thisCollection$iv = $this$toTypedArray$iv;
                    Packet[] packetArray = thisCollection$iv.toArray(new Packet[0]);
                    PacketUtils.sendPackets(Arrays.copyOf(packetArray, packetArray.length), false);
                    Unit unit = Unit.INSTANCE;
                }
                packets.clear();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onMotion(@NotNull MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (thePlayer.isDead || this.getMc().thePlayer.ticksExisted <= 10) {
            this.blink();
        }
        List<Packet<?>> list = packets;
        synchronized (list) {
            boolean bl = false;
            Collection $this$toTypedArray$iv = packets;
            boolean $i$f$toTypedArray = false;
            Collection thisCollection$iv = $this$toTypedArray$iv;
            Packet[] packetArray = thisCollection$iv.toArray(new Packet[0]);
            PacketUtils.sendPackets(Arrays.copyOf(packetArray, packetArray.length), false);
            Unit unit = Unit.INSTANCE;
        }
        packets.clear();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void blink() {
        List<Packet<?>> list = packetsReceived;
        synchronized (list) {
            boolean bl = false;
            bl = PacketUtils.INSTANCE.schedulePacketProcess((Collection)packetsReceived);
        }
        list = packets;
        synchronized (list) {
            boolean bl = false;
            Collection $this$toTypedArray$iv = packets;
            boolean $i$f$toTypedArray = false;
            Collection thisCollection$iv = $this$toTypedArray$iv;
            Packet[] packetArray = thisCollection$iv.toArray(new Packet[0]);
            PacketUtils.sendPackets(Arrays.copyOf(packetArray, packetArray.length), false);
            Unit unit = Unit.INSTANCE;
        }
        packets.clear();
        packetsReceived.clear();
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

    private static final Unit onWorld$lambda$0(WorldEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Fly.INSTANCE.setState(false);
        if (event2.getWorldClient() == null) {
            packets.clear();
            packetsReceived.clear();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new BlocksMC2();
        packets = new ArrayList();
        packetsReceived = new ArrayList();
        Listenable listenable = INSTANCE;
        Function1<WorldEvent, Unit> action$iv = BlocksMC2::onWorld$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<WorldEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

