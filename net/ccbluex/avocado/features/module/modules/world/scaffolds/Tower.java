/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world.scaffolds;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010<\u001a\u000206H\u0002J\b\u0010=\u001a\u000206H\u0002J\b\u0010@\u001a\u00020-H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u001e\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0011\u0010 \u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\"\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0011\u0010$\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u0011\u0010&\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010(\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\rR\u0011\u0010*\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\rR\u001a\u0010,\u001a\u00020-X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u000202X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u00105\u001a\u000206\u00a2\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108R\u0013\u0010:\u001a\u000206\u00a2\u0006\n\n\u0002\u00109\u001a\u0004\b;\u00108R\u0013\u0010>\u001a\u000206\u00a2\u0006\n\n\u0002\u00109\u001a\u0004\b?\u00108\u00a8\u0006A"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/scaffolds/Tower;", "Lnet/ccbluex/avocado/config/Configurable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "towerModeValues", "Lnet/ccbluex/avocado/config/ListValue;", "getTowerModeValues", "()Lnet/ccbluex/avocado/config/ListValue;", "stopWhenBlockAboveValues", "Lnet/ccbluex/avocado/config/BoolValue;", "getStopWhenBlockAboveValues", "()Lnet/ccbluex/avocado/config/BoolValue;", "onJumpValues", "getOnJumpValues", "notOnMoveValues", "getNotOnMoveValues", "jumpMotionValues", "Lnet/ccbluex/avocado/config/FloatValue;", "getJumpMotionValues", "()Lnet/ccbluex/avocado/config/FloatValue;", "jumpDelayValues", "Lnet/ccbluex/avocado/config/IntValue;", "getJumpDelayValues", "()Lnet/ccbluex/avocado/config/IntValue;", "constantMotionValues", "getConstantMotionValues", "constantMotionJumpGroundValues", "getConstantMotionJumpGroundValues", "constantMotionJumpPacketValues", "getConstantMotionJumpPacketValues", "triggerMotionValues", "getTriggerMotionValues", "dragMotionValues", "getDragMotionValues", "teleportHeightValues", "getTeleportHeightValues", "teleportDelayValues", "getTeleportDelayValues", "teleportGroundValues", "getTeleportGroundValues", "teleportNoMotionValues", "getTeleportNoMotionValues", "isTowering", "", "()Z", "setTowering", "(Z)V", "tickTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "jumpGround", "", "onMotion", "", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onJump", "getOnJump", "fakeJump", "move", "onPacket", "getOnPacket", "handleEvents", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTower.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tower.kt\nnet/ccbluex/avocado/features/module/modules/world/scaffolds/Tower\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,300:1\n22#2,7:301\n22#2,7:308\n22#2,7:315\n*S KotlinDebug\n*F\n+ 1 Tower.kt\nnet/ccbluex/avocado/features/module/modules/world/scaffolds/Tower\n*L\n91#1:301,7\n122#1:308,7\n285#1:315,7\n*E\n"})
public final class Tower
extends Configurable
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final Tower INSTANCE;
    @NotNull
    private static final ListValue towerModeValues;
    @NotNull
    private static final BoolValue stopWhenBlockAboveValues;
    @NotNull
    private static final BoolValue onJumpValues;
    @NotNull
    private static final BoolValue notOnMoveValues;
    @NotNull
    private static final FloatValue jumpMotionValues;
    @NotNull
    private static final IntValue jumpDelayValues;
    @NotNull
    private static final FloatValue constantMotionValues;
    @NotNull
    private static final FloatValue constantMotionJumpGroundValues;
    @NotNull
    private static final BoolValue constantMotionJumpPacketValues;
    @NotNull
    private static final FloatValue triggerMotionValues;
    @NotNull
    private static final FloatValue dragMotionValues;
    @NotNull
    private static final FloatValue teleportHeightValues;
    @NotNull
    private static final IntValue teleportDelayValues;
    @NotNull
    private static final BoolValue teleportGroundValues;
    @NotNull
    private static final BoolValue teleportNoMotionValues;
    private static boolean isTowering;
    @NotNull
    private static final TickTimer tickTimer;
    private static double jumpGround;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onPacket;

    private Tower() {
        super("Tower");
    }

    @NotNull
    public final ListValue getTowerModeValues() {
        return towerModeValues;
    }

    @NotNull
    public final BoolValue getStopWhenBlockAboveValues() {
        return stopWhenBlockAboveValues;
    }

    @NotNull
    public final BoolValue getOnJumpValues() {
        return onJumpValues;
    }

    @NotNull
    public final BoolValue getNotOnMoveValues() {
        return notOnMoveValues;
    }

    @NotNull
    public final FloatValue getJumpMotionValues() {
        return jumpMotionValues;
    }

    @NotNull
    public final IntValue getJumpDelayValues() {
        return jumpDelayValues;
    }

    @NotNull
    public final FloatValue getConstantMotionValues() {
        return constantMotionValues;
    }

    @NotNull
    public final FloatValue getConstantMotionJumpGroundValues() {
        return constantMotionJumpGroundValues;
    }

    @NotNull
    public final BoolValue getConstantMotionJumpPacketValues() {
        return constantMotionJumpPacketValues;
    }

    @NotNull
    public final FloatValue getTriggerMotionValues() {
        return triggerMotionValues;
    }

    @NotNull
    public final FloatValue getDragMotionValues() {
        return dragMotionValues;
    }

    @NotNull
    public final FloatValue getTeleportHeightValues() {
        return teleportHeightValues;
    }

    @NotNull
    public final IntValue getTeleportDelayValues() {
        return teleportDelayValues;
    }

    @NotNull
    public final BoolValue getTeleportGroundValues() {
        return teleportGroundValues;
    }

    @NotNull
    public final BoolValue getTeleportNoMotionValues() {
        return teleportNoMotionValues;
    }

    public final boolean isTowering() {
        return isTowering;
    }

    public final void setTowering(boolean bl) {
        isTowering = bl;
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    private final void fakeJump() {
        block1: {
            if (this.getMc().thePlayer != null) {
                this.getMc().thePlayer.isAirBorne = true;
            }
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) break block1;
            entityPlayerSP.triggerAchievement(StatList.jumpStat);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void move() {
        EntityPlayerSP player;
        block43: {
            block36: {
                block41: {
                    block44: {
                        block40: {
                            block39: {
                                block42: {
                                    block37: {
                                        block38: {
                                            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                                            if (entityPlayerSP == null) {
                                                return;
                                            }
                                            player = entityPlayerSP;
                                            if (InventoryUtils.INSTANCE.blocksAmount() <= 0) {
                                                return;
                                            }
                                            String string = ((String)towerModeValues.get()).toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                                            String string2 = string;
                                            switch (string2.hashCode()) {
                                                case 325228192: {
                                                    if (!string2.equals("aac3.3.9")) {
                                                        return;
                                                    }
                                                    break block36;
                                                }
                                                case -157173582: {
                                                    if (!string2.equals("motiontp")) {
                                                        return;
                                                    }
                                                    break block37;
                                                }
                                                case -1068318794: {
                                                    if (string2.equals("motion")) break;
                                                    return;
                                                }
                                                case -720246556: {
                                                    if (!string2.equals("motionjump")) {
                                                        return;
                                                    }
                                                    break block38;
                                                }
                                                case -1360201941: {
                                                    if (!string2.equals("teleport")) {
                                                        return;
                                                    }
                                                    break block39;
                                                }
                                                case 792877146: {
                                                    if (!string2.equals("constantmotion")) {
                                                        return;
                                                    }
                                                    break block40;
                                                }
                                                case -910808388: {
                                                    if (!string2.equals("vulcan2.9.0")) {
                                                        return;
                                                    }
                                                    break block41;
                                                }
                                                case -995865464: {
                                                    if (!string2.equals("packet")) {
                                                        return;
                                                    }
                                                    break block42;
                                                }
                                                case 325231070: {
                                                    if (!string2.equals("aac3.6.4")) {
                                                        return;
                                                    }
                                                    break block43;
                                                }
                                                case 1579755623: {
                                                    if (!string2.equals("pulldown")) {
                                                        return;
                                                    }
                                                    break block44;
                                                }
                                                case 3273774: {
                                                    if (!string2.equals("jump")) return;
                                                    if (player.onGround && tickTimer.hasTimePassed(((Number)jumpDelayValues.get()).intValue())) {
                                                        this.fakeJump();
                                                        PlayerExtensionKt.tryJump(player);
                                                        return;
                                                    }
                                                    if (player.onGround) return;
                                                    player.isAirBorne = false;
                                                    tickTimer.reset();
                                                    return;
                                                }
                                            }
                                            if (player.onGround) {
                                                this.fakeJump();
                                                player.motionY = 0.42;
                                                return;
                                            }
                                            if (!(player.motionY < 0.1)) return;
                                            player.motionY = -0.3;
                                            return;
                                        }
                                        if (!player.onGround || !tickTimer.hasTimePassed(((Number)jumpDelayValues.get()).intValue())) return;
                                        this.fakeJump();
                                        player.motionY = ((Number)jumpMotionValues.get()).floatValue();
                                        tickTimer.reset();
                                        return;
                                    }
                                    if (player.onGround) {
                                        this.fakeJump();
                                        player.motionY = 0.42;
                                        return;
                                    }
                                    if (!(player.motionY < 0.23)) return;
                                    player.setPosition(player.posX, MathKt.truncate(player.posY), player.posZ);
                                    return;
                                }
                                if (!player.onGround || !tickTimer.hasTimePassed(2)) return;
                                this.fakeJump();
                                Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(player.posX, player.posY + 0.42, player.posZ, false), new C03PacketPlayer.C04PacketPlayerPosition(player.posX, player.posY + 0.753, player.posZ, false)};
                                PacketUtils.sendPackets$default(packetArray, false, 2, null);
                                player.setPosition(player.posX, player.posY + 1.0, player.posZ);
                                tickTimer.reset();
                                return;
                            }
                            if (((Boolean)teleportNoMotionValues.get()).booleanValue()) {
                                player.motionY = 0.0;
                            }
                            if (!player.onGround && ((Boolean)teleportGroundValues.get()).booleanValue() || !tickTimer.hasTimePassed(((Number)teleportDelayValues.get()).intValue())) return;
                            this.fakeJump();
                            player.setPositionAndUpdate(player.posX, player.posY + ((Number)teleportHeightValues.get()).doubleValue(), player.posZ);
                            tickTimer.reset();
                            return;
                        }
                        if (player.onGround) {
                            if (((Boolean)constantMotionJumpPacketValues.get()).booleanValue()) {
                                this.fakeJump();
                            }
                            jumpGround = player.posY;
                            player.motionY = ((Number)constantMotionValues.get()).floatValue();
                        }
                        if (!(player.posY > jumpGround + ((Number)constantMotionJumpGroundValues.get()).doubleValue())) return;
                        if (((Boolean)constantMotionJumpPacketValues.get()).booleanValue()) {
                            this.fakeJump();
                        }
                        player.setPosition(player.posX, MathKt.truncate(player.posY), player.posZ);
                        player.motionY = ((Number)constantMotionValues.get()).floatValue();
                        jumpGround = player.posY;
                        return;
                    }
                    if (!player.onGround && player.motionY < (double)((Number)triggerMotionValues.get()).floatValue()) {
                        player.motionY = -((double)((Number)dragMotionValues.get()).floatValue());
                        return;
                    }
                    this.fakeJump();
                    return;
                }
                if (player.ticksExisted % 10 == 0) {
                    player.motionY = -0.1;
                    return;
                }
                this.fakeJump();
                if (player.ticksExisted % 2 == 0) {
                    player.motionY = 0.7;
                    return;
                }
                player.motionY = PlayerExtensionKt.isMoving(player) ? 0.42 : 0.6;
                return;
            }
            if (player.onGround) {
                this.fakeJump();
                player.motionY = 0.4001;
            }
            this.getMc().timer.timerSpeed = 1.0f;
            if (!(player.motionY < 0.0)) return;
            player.motionY -= 9.45E-6;
            this.getMc().timer.timerSpeed = 1.6f;
            return;
        }
        if (player.ticksExisted % 4 == 1) {
            player.motionY = 0.4195464;
            player.setPosition(player.posX - 0.035, player.posY, player.posZ);
            return;
        }
        if (player.ticksExisted % 4 != 0) return;
        player.motionY = -0.5;
        player.setPosition(player.posX + 0.035, player.posY, player.posZ);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    public boolean handleEvents() {
        return Scaffold.INSTANCE.handleEvents();
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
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

    private static final boolean stopWhenBlockAboveValues$lambda$0() {
        return !Intrinsics.areEqual(towerModeValues.get(), "None");
    }

    private static final boolean onJumpValues$lambda$1() {
        return !Intrinsics.areEqual(towerModeValues.get(), "None");
    }

    private static final boolean notOnMoveValues$lambda$2() {
        return !Intrinsics.areEqual(towerModeValues.get(), "None");
    }

    private static final boolean jumpMotionValues$lambda$3() {
        return Intrinsics.areEqual(towerModeValues.get(), "MotionJump");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean jumpDelayValues$lambda$4() {
        if (Intrinsics.areEqual(towerModeValues.get(), "MotionJump")) return true;
        if (!Intrinsics.areEqual(towerModeValues.get(), "Jump")) return false;
        return true;
    }

    private static final boolean constantMotionValues$lambda$5() {
        return Intrinsics.areEqual(towerModeValues.get(), "ConstantMotion");
    }

    private static final boolean constantMotionJumpGroundValues$lambda$6() {
        return Intrinsics.areEqual(towerModeValues.get(), "ConstantMotion");
    }

    private static final boolean constantMotionJumpPacketValues$lambda$7() {
        return Intrinsics.areEqual(towerModeValues.get(), "ConstantMotion");
    }

    private static final boolean triggerMotionValues$lambda$8() {
        return Intrinsics.areEqual(towerModeValues.get(), "Pulldown");
    }

    private static final boolean dragMotionValues$lambda$9() {
        return Intrinsics.areEqual(towerModeValues.get(), "Pulldown");
    }

    private static final boolean teleportHeightValues$lambda$10() {
        return Intrinsics.areEqual(towerModeValues.get(), "Teleport");
    }

    private static final boolean teleportDelayValues$lambda$11() {
        return Intrinsics.areEqual(towerModeValues.get(), "Teleport");
    }

    private static final boolean teleportGroundValues$lambda$12() {
        return Intrinsics.areEqual(towerModeValues.get(), "Teleport");
    }

    private static final boolean teleportNoMotionValues$lambda$13() {
        return Intrinsics.areEqual(towerModeValues.get(), "Teleport");
    }

    private static final Unit onMotion$lambda$14(MotionEvent event2) {
        block10: {
            EntityPlayerSP player;
            block12: {
                block11: {
                    EventState eventState;
                    block9: {
                        block8: {
                            Intrinsics.checkNotNullParameter(event2, "event");
                            eventState = event2.getEventState();
                            EntityPlayerSP entityPlayerSP = Tower.INSTANCE.getMc().thePlayer;
                            if (entityPlayerSP == null) {
                                return Unit.INSTANCE;
                            }
                            player = entityPlayerSP;
                            isTowering = false;
                            if (Intrinsics.areEqual(towerModeValues.get(), "None")) break block8;
                            if (((Boolean)notOnMoveValues.get()).booleanValue() && PlayerExtensionKt.isMoving(player)) break block8;
                            if (!((Boolean)onJumpValues.get()).booleanValue() || Tower.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown()) break block9;
                        }
                        return Unit.INSTANCE;
                    }
                    isTowering = true;
                    if (eventState != EventState.POST) break block10;
                    tickTimer.update();
                    if (!((Boolean)stopWhenBlockAboveValues.get()).booleanValue()) break block11;
                    BlockPos blockPos = new BlockPos(player).up(2);
                    Intrinsics.checkNotNullExpressionValue(blockPos, "up(...)");
                    if (!Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos), Blocks.air)) break block12;
                }
                INSTANCE.move();
            }
            BlockPos blockPos = new BlockPos(player).down();
            Intrinsics.checkNotNull(blockPos);
            if (Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos), Blocks.air)) {
                Scaffold.search$default(Scaffold.INSTANCE, blockPos, !Scaffold.INSTANCE.getShouldGoDown(), Intrinsics.areEqual(Scaffold.INSTANCE.getSearchMode(), "Area"), false, 8, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$15(JumpEvent event2) {
        block6: {
            block8: {
                block7: {
                    Intrinsics.checkNotNullParameter(event2, "event");
                    if (!((Boolean)onJumpValues.get()).booleanValue()) break block6;
                    if (Intrinsics.areEqual(Scaffold.INSTANCE.getScaffoldMode(), "GodBridge") && Scaffold.INSTANCE.getJumpAutomatically() || !Scaffold.INSTANCE.getShouldJumpOnInput()) {
                        return Unit.INSTANCE;
                    }
                    if (Intrinsics.areEqual(towerModeValues.get(), "None")) break block7;
                    if (!Intrinsics.areEqual(towerModeValues.get(), "Jump")) break block8;
                }
                return Unit.INSTANCE;
            }
            if (((Boolean)notOnMoveValues.get()).booleanValue() && PlayerExtensionKt.isMoving(Tower.INSTANCE.getMc().thePlayer)) {
                return Unit.INSTANCE;
            }
            if (Speed.INSTANCE.getState() || Fly.INSTANCE.getState()) {
                return Unit.INSTANCE;
            }
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$16(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Tower.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Packet<?> packet = event2.getPacket();
        if (Intrinsics.areEqual(towerModeValues.get(), "Vulcan2.9.0") && packet instanceof C03PacketPlayer.C04PacketPlayerPosition && !PlayerExtensionKt.isMoving(player) && player.ticksExisted % 2 == 0) {
            C03PacketPlayer.C04PacketPlayerPosition c04PacketPlayerPosition = (C03PacketPlayer.C04PacketPlayerPosition)packet;
            c04PacketPlayerPosition.x += 0.1;
            c04PacketPlayerPosition = (C03PacketPlayer.C04PacketPlayerPosition)packet;
            c04PacketPlayerPosition.z += 0.1;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        INSTANCE = new Tower();
        Object object = new String[]{"None", "Jump", "MotionJump", "Motion", "ConstantMotion", "MotionTP", "Packet", "Teleport", "AAC3.3.9", "AAC3.6.4", "Vulcan2.9.0", "Pulldown"};
        towerModeValues = Configurable.choices$default(INSTANCE, "TowerMode", object, "None", null, 8, null);
        stopWhenBlockAboveValues = INSTANCE.boolean("StopWhenBlockAbove", false, Tower::stopWhenBlockAboveValues$lambda$0);
        onJumpValues = INSTANCE.boolean("TowerOnJump", true, Tower::onJumpValues$lambda$1);
        notOnMoveValues = INSTANCE.boolean("TowerNotOnMove", false, Tower::notOnMoveValues$lambda$2);
        jumpMotionValues = Configurable.float$default(INSTANCE, "JumpMotion", 0.42f, RangesKt.rangeTo(0.3681289f, 0.79f), null, Tower::jumpMotionValues$lambda$3, 8, null);
        jumpDelayValues = Configurable.int$default(INSTANCE, "JumpDelay", 0, new IntRange(0, 20), null, Tower::jumpDelayValues$lambda$4, 8, null);
        constantMotionValues = Configurable.float$default(INSTANCE, "ConstantMotion", 0.42f, RangesKt.rangeTo(0.1f, 1.0f), null, Tower::constantMotionValues$lambda$5, 8, null);
        constantMotionJumpGroundValues = Configurable.float$default(INSTANCE, "ConstantMotionJumpGround", 0.79f, RangesKt.rangeTo(0.76f, 1.0f), null, Tower::constantMotionJumpGroundValues$lambda$6, 8, null);
        constantMotionJumpPacketValues = INSTANCE.boolean("JumpPacket", true, Tower::constantMotionJumpPacketValues$lambda$7);
        triggerMotionValues = Configurable.float$default(INSTANCE, "TriggerMotion", 0.1f, RangesKt.rangeTo(0.0f, 0.2f), null, Tower::triggerMotionValues$lambda$8, 8, null);
        dragMotionValues = Configurable.float$default(INSTANCE, "DragMotion", 1.0f, RangesKt.rangeTo(0.1f, 1.0f), null, Tower::dragMotionValues$lambda$9, 8, null);
        teleportHeightValues = Configurable.float$default(INSTANCE, "TeleportHeight", 1.15f, RangesKt.rangeTo(0.1f, 5.0f), null, Tower::teleportHeightValues$lambda$10, 8, null);
        teleportDelayValues = Configurable.int$default(INSTANCE, "TeleportDelay", 0, new IntRange(0, 20), null, Tower::teleportDelayValues$lambda$11, 8, null);
        teleportGroundValues = INSTANCE.boolean("TeleportGround", true, Tower::teleportGroundValues$lambda$12);
        teleportNoMotionValues = INSTANCE.boolean("TeleportNoMotion", false, Tower::teleportNoMotionValues$lambda$13);
        tickTimer = new TickTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Tower::onMotion$lambda$14;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Tower::onJump$lambda$15;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Tower::onPacket$lambda$16;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

