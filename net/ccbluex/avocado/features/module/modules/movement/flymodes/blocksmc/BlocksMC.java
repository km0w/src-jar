/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.blocksmc;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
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
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u00020\u000b\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/blocksmc/BlocksMC;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "isFlying", "", "isNotUnder", "isTeleported", "jumped", "onUpdate", "", "onDisable", "onWorld", "getOnWorld", "()Lkotlin/Unit;", "Lkotlin/Unit;", "handleTimerSlow", "player", "Lnet/minecraft/client/entity/EntityPlayerSP;", "shouldFly", "world", "Lnet/minecraft/world/World;", "handlePlayerFlying", "handleTeleport", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBlocksMC.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlocksMC.kt\nnet/ccbluex/avocado/features/module/modules/movement/flymodes/blocksmc/BlocksMC\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,163:1\n22#2,7:164\n*S KotlinDebug\n*F\n+ 1 BlocksMC.kt\nnet/ccbluex/avocado/features/module/modules/movement/flymodes/blocksmc/BlocksMC\n*L\n97#1:164,7\n*E\n"})
public final class BlocksMC
extends FlyMode
implements Listenable {
    @NotNull
    public static final BlocksMC INSTANCE;
    private static boolean isFlying;
    private static boolean isNotUnder;
    private static boolean isTeleported;
    private static boolean jumped;
    @NotNull
    private static final Unit onWorld;

    private BlocksMC() {
        super("BlocksMC");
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
            if (isTeleported) {
                if (Fly.INSTANCE.getStable()) {
                    player.motionY = 0.0;
                }
                this.handleTimerSlow(player);
                this.handlePlayerFlying(player);
            } else if (Fly.INSTANCE.getDebugFly()) {
                ClientUtilsKt.chat("Waiting to be Teleported.. Please ensure you're below a block.");
            }
        } else {
            this.handleTeleport(player);
        }
        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
    }

    @Override
    public void onDisable() {
        isNotUnder = false;
        isFlying = false;
        isTeleported = false;
        jumped = false;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    private final void handleTimerSlow(EntityPlayerSP player) {
        this.getMc().timer.timerSpeed = !player.onGround && Fly.INSTANCE.getTimerSlowed() ? (player.ticksExisted % 7 == 0 ? 0.415f : 0.35f) : 1.0f;
    }

    private final boolean shouldFly(EntityPlayerSP player, World world) {
        return world.getCollidingBoundingBoxes(player, player.getEntityBoundingBox().offset(0.0, 1.0, 0.0)).isEmpty() || isFlying;
    }

    private final void handlePlayerFlying(EntityPlayerSP player) {
        switch (PlayerExtensionKt.getAirTicks(player)) {
            case 0: {
                if (!isNotUnder || !isTeleported) break;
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

    private final void handleTeleport(EntityPlayerSP player) {
        isNotUnder = true;
        if (!isTeleported) {
            Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(player.posX, player.posY - 0.05, player.posZ, false)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
            packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(player.posX, player.posY, player.posZ, false)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
            isTeleported = true;
            if (Fly.INSTANCE.getDebugFly()) {
                ClientUtilsKt.chat("Teleported.. Fly Now!");
            }
        }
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

    private static final Unit onWorld$lambda$0(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Fly.INSTANCE.setState(false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new BlocksMC();
        Listenable listenable = INSTANCE;
        Function1<WorldEvent, Unit> action$iv = BlocksMC::onWorld$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<WorldEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

