/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J7\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0002\u0010\u001eJ\u0006\u0010#\u001a\u00020\u0018J\u0006\u0010$\u001a\u00020\u0018J\u0006\u0010%\u001a\u00020\u0018J\u0006\u0010&\u001a\u00020\u0018J\u0006\u0010'\u001a\u00020\u0018J\u0006\u0010(\u001a\u00020\u0018R\u0017\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0014\u001a\u00020\u00158F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R\u0013\u0010\u001f\u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!\u00a8\u0006)"}, d2={"Lnet/ccbluex/avocado/utils/client/BlinkUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "publicPacket", "Lnet/minecraft/network/Packet;", "getPublicPacket", "()Lnet/minecraft/network/Packet;", "packets", "", "getPackets", "()Ljava/util/List;", "packetsReceived", "getPacketsReceived", "fakePlayer", "Lnet/minecraft/client/entity/EntityOtherPlayerMP;", "positions", "Lnet/minecraft/util/Vec3;", "getPositions", "isBlinking", "", "()Z", "blink", "", "packet", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "sent", "receive", "(Lnet/minecraft/network/Packet;Lnet/ccbluex/avocado/event/PacketEvent;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "onWorld", "getOnWorld", "()Lkotlin/Unit;", "Lkotlin/Unit;", "syncSent", "syncReceived", "cancel", "unblink", "clear", "addFakePlayer", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBlinkUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlinkUtils.kt\nnet/ccbluex/avocado/utils/client/BlinkUtils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,217:1\n37#2,2:218\n37#2,2:220\n37#2,2:223\n1#3:222\n22#4,7:225\n*S KotlinDebug\n*F\n+ 1 BlinkUtils.kt\nnet/ccbluex/avocado/utils/client/BlinkUtils\n*L\n76#1:218,2\n129#1:220,2\n169#1:223,2\n113#1:225,7\n*E\n"})
public final class BlinkUtils
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final BlinkUtils INSTANCE;
    @Nullable
    private static final Packet<?> publicPacket;
    @NotNull
    private static final List<Packet<?>> packets;
    @NotNull
    private static final List<Packet<?>> packetsReceived;
    @Nullable
    private static EntityOtherPlayerMP fakePlayer;
    @NotNull
    private static final List<Vec3> positions;
    @NotNull
    private static final Unit onWorld;

    private BlinkUtils() {
    }

    @Nullable
    public final Packet<?> getPublicPacket() {
        return publicPacket;
    }

    @NotNull
    public final List<Packet<?>> getPackets() {
        return packets;
    }

    @NotNull
    public final List<Packet<?>> getPacketsReceived() {
        return packetsReceived;
    }

    @NotNull
    public final List<Vec3> getPositions() {
        return positions;
    }

    public final boolean isBlinking() {
        return packets.size() + packetsReceived.size() > 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void blink(@NotNull Packet<?> packet, @NotNull PacketEvent event2, @Nullable Boolean sent, @Nullable Boolean receive) {
        Vec3 packetPos;
        List<Packet<?>> list;
        Intrinsics.checkNotNullParameter(packet, "packet");
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (event2.isCancelled() || player.isDead || this.getMc().getCurrentServerData() == null) {
            return;
        }
        Packet<?> packet2 = packet;
        if (packet2 instanceof C00Handshake || packet2 instanceof C00PacketServerQuery || packet2 instanceof C01PacketPing || packet2 instanceof S02PacketChat || packet2 instanceof C01PacketChatMessage) {
            return;
        }
        if (packet2 instanceof S29PacketSoundEffect && Intrinsics.areEqual(((S29PacketSoundEffect)packet).getSoundName(), "game.player.hurt")) {
            return;
        }
        if (Intrinsics.areEqual(sent, true) && Intrinsics.areEqual(receive, false)) {
            if (event2.getEventType() == EventState.RECEIVE) {
                list = packetsReceived;
                synchronized (list) {
                    boolean bl = false;
                    bl = PacketUtils.INSTANCE.schedulePacketProcess((Collection)packetsReceived);
                }
                packetsReceived.clear();
            }
            if (event2.getEventType() == EventState.SEND) {
                Object $i$a$-synchronized-BlinkUtils$blink$102;
                event2.cancelEvent();
                list = packets;
                synchronized (list) {
                    boolean $i$a$-synchronized-BlinkUtils$blink$102 = false;
                    ((Collection)packets).add(packet);
                    $i$a$-synchronized-BlinkUtils$blink$102 = Unit.INSTANCE;
                }
                if (packet instanceof C03PacketPlayer && ((C03PacketPlayer)packet).isMoving()) {
                    packetPos = new Vec3(((C03PacketPlayer)packet).x, ((C03PacketPlayer)packet).y, ((C03PacketPlayer)packet).z);
                    $i$a$-synchronized-BlinkUtils$blink$102 = positions;
                    synchronized ($i$a$-synchronized-BlinkUtils$blink$102) {
                        boolean $i$a$-synchronized-BlinkUtils$blink$112 = false;
                        ((Collection)positions).add(packetPos);
                        Unit $i$a$-synchronized-BlinkUtils$blink$112 = Unit.INSTANCE;
                    }
                }
            }
        }
        if (Intrinsics.areEqual(receive, true) && Intrinsics.areEqual(sent, false)) {
            if (event2.getEventType() == EventState.RECEIVE && player.ticksExisted > 10) {
                event2.cancelEvent();
                list = packetsReceived;
                synchronized (list) {
                    boolean $i$a$-synchronized-BlinkUtils$blink$122 = false;
                    ((Collection)packetsReceived).add(packet);
                    Unit $i$a$-synchronized-BlinkUtils$blink$122 = Unit.INSTANCE;
                }
            }
            if (event2.getEventType() == EventState.SEND) {
                Object $i$a$-synchronized-BlinkUtils$blink$132;
                list = packets;
                synchronized (list) {
                    boolean $i$a$-synchronized-BlinkUtils$blink$132 = false;
                    Collection $this$toTypedArray$iv = packets;
                    boolean $i$f$toTypedArray = false;
                    Collection thisCollection$iv = $this$toTypedArray$iv;
                    Packet[] packetArray = thisCollection$iv.toArray(new Packet[0]);
                    PacketUtils.sendPackets(Arrays.copyOf(packetArray, packetArray.length), false);
                    $i$a$-synchronized-BlinkUtils$blink$132 = Unit.INSTANCE;
                }
                if (packet instanceof C03PacketPlayer && ((C03PacketPlayer)packet).isMoving()) {
                    packetPos = new Vec3(((C03PacketPlayer)packet).x, ((C03PacketPlayer)packet).y, ((C03PacketPlayer)packet).z);
                    $i$a$-synchronized-BlinkUtils$blink$132 = positions;
                    synchronized ($i$a$-synchronized-BlinkUtils$blink$132) {
                        boolean $i$a$-synchronized-BlinkUtils$blink$142 = false;
                        ((Collection)positions).add(packetPos);
                        Unit $i$a$-synchronized-BlinkUtils$blink$142 = Unit.INSTANCE;
                    }
                }
                packets.clear();
            }
        }
        if (Intrinsics.areEqual(sent, true) && Intrinsics.areEqual(receive, true)) {
            if (event2.getEventType() == EventState.RECEIVE && player.ticksExisted > 10) {
                event2.cancelEvent();
                list = packetsReceived;
                synchronized (list) {
                    boolean $i$a$-synchronized-BlinkUtils$blink$152 = false;
                    ((Collection)packetsReceived).add(packet);
                    Unit $i$a$-synchronized-BlinkUtils$blink$152 = Unit.INSTANCE;
                }
            }
            if (event2.getEventType() == EventState.SEND) {
                Object object;
                event2.cancelEvent();
                list = packets;
                synchronized (list) {
                    boolean bl = false;
                    ((Collection)packets).add(packet);
                    object = Unit.INSTANCE;
                }
                if (packet instanceof C03PacketPlayer && ((C03PacketPlayer)packet).isMoving()) {
                    packetPos = new Vec3(((C03PacketPlayer)packet).x, ((C03PacketPlayer)packet).y, ((C03PacketPlayer)packet).z);
                    object = positions;
                    synchronized (object) {
                        boolean bl = false;
                        ((Collection)positions).add(packetPos);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (Intrinsics.areEqual(sent, false) && Intrinsics.areEqual(receive, false)) {
            this.unblink();
        }
    }

    public static /* synthetic */ void blink$default(BlinkUtils blinkUtils, Packet packet, PacketEvent packetEvent, Boolean bl, Boolean bl2, int n, Object object) {
        if ((n & 4) != 0) {
            bl = true;
        }
        if ((n & 8) != 0) {
            bl2 = true;
        }
        blinkUtils.blink(packet, packetEvent, bl, bl2);
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void syncSent() {
        List<Packet<?>> list = packetsReceived;
        synchronized (list) {
            boolean bl = false;
            PacketUtils.INSTANCE.schedulePacketProcess((Collection)packetsReceived);
            packetsReceived.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void syncReceived() {
        List<Packet<?>> list = packets;
        synchronized (list) {
            boolean bl = false;
            Collection $this$toTypedArray$iv = packets;
            boolean $i$f$toTypedArray = false;
            Collection thisCollection$iv = $this$toTypedArray$iv;
            Packet[] packetArray = thisCollection$iv.toArray(new Packet[0]);
            PacketUtils.sendPackets(Arrays.copyOf(packetArray, packetArray.length), false);
            packets.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void cancel() {
        block12: {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return;
            }
            EntityPlayerSP player = entityPlayerSP;
            Vec3 vec3 = CollectionsKt.firstOrNull(positions);
            if (vec3 == null) {
                return;
            }
            Vec3 firstPosition = vec3;
            player.setPositionAndUpdate(firstPosition.xCoord, firstPosition.yCoord, firstPosition.zCoord);
            Object object = packets;
            synchronized (object) {
                boolean $i$a$-synchronized-BlinkUtils$cancel$32 = false;
                Iterator<Packet<?>> iterator2 = packets.iterator();
                while (iterator2.hasNext()) {
                    Packet<?> packet = iterator2.next();
                    if (packet instanceof C03PacketPlayer) {
                        iterator2.remove();
                        continue;
                    }
                    PacketUtils.sendPacket$default(packet, false, 2, null);
                    iterator2.remove();
                }
                Unit $i$a$-synchronized-BlinkUtils$cancel$32 = Unit.INSTANCE;
            }
            object = positions;
            synchronized (object) {
                boolean $i$a$-synchronized-BlinkUtils$cancel$42 = false;
                positions.clear();
                Unit $i$a$-synchronized-BlinkUtils$cancel$42 = Unit.INSTANCE;
            }
            EntityOtherPlayerMP entityOtherPlayerMP = fakePlayer;
            if (entityOtherPlayerMP == null) break block12;
            Object $this$cancel_u24lambda_u2415 = object = entityOtherPlayerMP;
            boolean bl = false;
            EntityOtherPlayerMP entityOtherPlayerMP2 = fakePlayer;
            if (entityOtherPlayerMP2 != null) {
                int it = entityOtherPlayerMP2.getEntityId();
                boolean bl2 = false;
                WorldClient worldClient = BlinkUtils.INSTANCE.getMc().theWorld;
                if (worldClient != null) {
                    worldClient.removeEntityFromWorld(it);
                }
            }
            fakePlayer = null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void unblink() {
        block8: {
            Object object = packetsReceived;
            synchronized (object) {
                boolean bl = false;
                bl = PacketUtils.INSTANCE.schedulePacketProcess((Collection)packetsReceived);
            }
            object = packets;
            synchronized (object) {
                boolean $i$a$-synchronized-BlinkUtils$unblink$32 = false;
                Collection $this$toTypedArray$iv = packets;
                boolean $i$f$toTypedArray = false;
                Collection thisCollection$iv = $this$toTypedArray$iv;
                Packet[] packetArray = thisCollection$iv.toArray(new Packet[0]);
                PacketUtils.sendPackets(Arrays.copyOf(packetArray, packetArray.length), false);
                Unit $i$a$-synchronized-BlinkUtils$unblink$32 = Unit.INSTANCE;
            }
            this.clear();
            EntityOtherPlayerMP entityOtherPlayerMP = fakePlayer;
            if (entityOtherPlayerMP == null) break block8;
            Object $this$unblink_u24lambda_u2419 = object = entityOtherPlayerMP;
            boolean bl = false;
            EntityOtherPlayerMP entityOtherPlayerMP2 = fakePlayer;
            if (entityOtherPlayerMP2 != null) {
                int it = entityOtherPlayerMP2.getEntityId();
                boolean bl2 = false;
                WorldClient worldClient = BlinkUtils.INSTANCE.getMc().theWorld;
                if (worldClient != null) {
                    worldClient.removeEntityFromWorld(it);
                }
            }
            fakePlayer = null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void clear() {
        List<Object> list = packetsReceived;
        synchronized (list) {
            boolean $i$a$-synchronized-BlinkUtils$clear$42 = false;
            packetsReceived.clear();
            Unit $i$a$-synchronized-BlinkUtils$clear$42 = Unit.INSTANCE;
        }
        list = packets;
        synchronized (list) {
            boolean $i$a$-synchronized-BlinkUtils$clear$52 = false;
            packets.clear();
            Unit $i$a$-synchronized-BlinkUtils$clear$52 = Unit.INSTANCE;
        }
        list = positions;
        synchronized (list) {
            boolean bl = false;
            positions.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void addFakePlayer() {
        EntityOtherPlayerMP entityOtherPlayerMP;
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
        EntityOtherPlayerMP $this$addFakePlayer_u24lambda_u2423 = entityOtherPlayerMP = new EntityOtherPlayerMP(world, player.getGameProfile());
        boolean bl = false;
        $this$addFakePlayer_u24lambda_u2423.copyLocationAndAnglesFrom(player);
        $this$addFakePlayer_u24lambda_u2423.rotationYaw = player.rotationYaw;
        $this$addFakePlayer_u24lambda_u2423.rotationPitch = player.rotationPitch;
        $this$addFakePlayer_u24lambda_u2423.rotationYawHead = player.rotationYawHead;
        $this$addFakePlayer_u24lambda_u2423.renderYawOffset = player.renderYawOffset;
        $this$addFakePlayer_u24lambda_u2423.inventory = player.inventory;
        EntityOtherPlayerMP faker = entityOtherPlayerMP;
        world.addEntityToWorld(RandomUtils.INSTANCE.nextInt(Integer.MIN_VALUE, Integer.MAX_VALUE), faker);
        fakePlayer = faker;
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

    private static final Unit onWorld$lambda$9(WorldEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getWorldClient() == null) {
            INSTANCE.clear();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new BlinkUtils();
        packets = new ArrayList();
        packetsReceived = new ArrayList();
        positions = new ArrayList();
        Listenable listenable = INSTANCE;
        Function1<WorldEvent, Unit> action$iv = BlinkUtils::onWorld$lambda$9;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<WorldEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

