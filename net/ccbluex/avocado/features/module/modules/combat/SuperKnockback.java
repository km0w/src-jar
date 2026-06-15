/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.PostSprintUpdateEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020,H\u0016J\u0006\u0010R\u001a\u00020,J\u0006\u0010U\u001a\u00020,J\u0006\u0010V\u001a\u00020,R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001d\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u001b\u00101\u001a\u00020,8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u00100\u001a\u0004\b2\u0010.R\u001b\u00104\u001a\u00020,8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u00100\u001a\u0004\b5\u0010.R\u001b\u00107\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u00100\u001a\u0004\b8\u0010.R\u000e\u0010:\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020,X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020,X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010H\u001a\u00020F\u00a2\u0006\n\n\u0002\u0010K\u001a\u0004\bI\u0010JR\u0013\u0010L\u001a\u00020F\u00a2\u0006\n\n\u0002\u0010K\u001a\u0004\bM\u0010JR\u0013\u0010N\u001a\u00020F\u00a2\u0006\n\n\u0002\u0010K\u001a\u0004\bO\u0010JR\u0013\u0010P\u001a\u00020F\u00a2\u0006\n\n\u0002\u0010K\u001a\u0004\bQ\u0010JR\u0014\u0010S\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bT\u0010\u0013\u00a8\u0006W"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/SuperKnockback;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "chance", "", "getChance", "()I", "chance$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "delay", "getDelay", "delay$delegate", "hurtTime", "getHurtTime", "hurtTime$delegate", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "ticksUntilBlock", "Lkotlin/ranges/IntRange;", "getTicksUntilBlock", "()Lkotlin/ranges/IntRange;", "ticksUntilBlock$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "reSprintTicks", "getReSprintTicks", "reSprintTicks$delegate", "targetDistance", "getTargetDistance", "targetDistance$delegate", "stopTicks", "Lnet/ccbluex/avocado/config/Value;", "unSprintTicks", "minEnemyRotDiffToIgnore", "", "getMinEnemyRotDiffToIgnore", "()F", "minEnemyRotDiffToIgnore$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "onlyGround", "", "getOnlyGround", "()Z", "onlyGround$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onlyMove", "getOnlyMove", "onlyMove$delegate", "onlyMoveForward", "getOnlyMoveForward", "onlyMoveForward$delegate", "onlyWhenTargetGoesBack", "getOnlyWhenTargetGoesBack", "onlyWhenTargetGoesBack$delegate", "ticks", "forceSprintState", "timer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "blockInputTicks", "blockTicksElapsed", "startWaiting", "blockInput", "allowInputTicks", "ticksElapsed", "sprintTicks", "onToggle", "", "state", "onAttack", "getOnAttack", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPostSprintUpdate", "getOnPostSprintUpdate", "onUpdate", "getOnUpdate", "onPacket", "getOnPacket", "shouldBlockInput", "tag", "getTag", "breakSprint", "startSprint", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSuperKnockback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperKnockback.kt\nnet/ccbluex/avocado/features/module/modules/combat/SuperKnockback\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,253:1\n22#2,7:254\n22#2,7:261\n22#2,7:268\n22#2,7:275\n*S KotlinDebug\n*F\n+ 1 SuperKnockback.kt\nnet/ccbluex/avocado/features/module/modules/combat/SuperKnockback\n*L\n84#1:254,7\n186#1:261,7\n211#1:268,7\n231#1:275,7\n*E\n"})
public final class SuperKnockback
extends Module {
    @NotNull
    public static final SuperKnockback INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue chance$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final IntValue hurtTime$delegate;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final IntRangeValue ticksUntilBlock$delegate;
    @NotNull
    private static final IntRangeValue reSprintTicks$delegate;
    @NotNull
    private static final IntValue targetDistance$delegate;
    @NotNull
    private static final Value<Integer> stopTicks;
    @NotNull
    private static final Value<Integer> unSprintTicks;
    @NotNull
    private static final FloatValue minEnemyRotDiffToIgnore$delegate;
    @NotNull
    private static final BoolValue onlyGround$delegate;
    @NotNull
    private static final BoolValue onlyMove$delegate;
    @NotNull
    private static final BoolValue onlyMoveForward$delegate;
    @NotNull
    private static final BoolValue onlyWhenTargetGoesBack$delegate;
    private static int ticks;
    private static int forceSprintState;
    @NotNull
    private static final MSTimer timer;
    private static int blockInputTicks;
    private static int blockTicksElapsed;
    private static boolean startWaiting;
    private static boolean blockInput;
    private static int allowInputTicks;
    private static int ticksElapsed;
    private static int sprintTicks;
    @NotNull
    private static final Unit onAttack;
    @NotNull
    private static final Unit onPostSprintUpdate;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onPacket;

    private SuperKnockback() {
        super("SuperKnockback", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final int getChance() {
        return ((Number)chance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getHurtTime() {
        return ((Number)hurtTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final IntRange getTicksUntilBlock() {
        return (IntRange)ticksUntilBlock$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final IntRange getReSprintTicks() {
        return (IntRange)reSprintTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5]);
    }

    private final int getTargetDistance() {
        return ((Number)targetDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final float getMinEnemyRotDiffToIgnore() {
        return ((Number)minEnemyRotDiffToIgnore$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    private final boolean getOnlyGround() {
        return (Boolean)onlyGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    public final boolean getOnlyMove() {
        return (Boolean)onlyMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    public final boolean getOnlyMoveForward() {
        return (Boolean)onlyMoveForward$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getOnlyWhenTargetGoesBack() {
        return (Boolean)onlyWhenTargetGoesBack$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    @Override
    public void onToggle(boolean state) {
        blockInput = false;
        startWaiting = false;
        blockTicksElapsed = 0;
        ticksElapsed = 0;
        sprintTicks = 0;
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    @NotNull
    public final Unit getOnPostSprintUpdate() {
        return onPostSprintUpdate;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    public final boolean shouldBlockInput() {
        return this.handleEvents() && Intrinsics.areEqual(this.getMode(), "WTap") && blockInput;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    public final boolean breakSprint() {
        return this.handleEvents() && forceSprintState == 2 && Intrinsics.areEqual(this.getMode(), "SprintTap");
    }

    public final boolean startSprint() {
        return this.handleEvents() && forceSprintState == 1 && Intrinsics.areEqual(this.getMode(), "SprintTap");
    }

    private static final boolean ticksUntilBlock_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WTap");
    }

    private static final boolean reSprintTicks_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WTap");
    }

    private static final boolean targetDistance_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WTap");
    }

    private static final boolean stopTicks$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "SprintTap2");
    }

    private static final int stopTicks$lambda$4(int n, int n2) {
        return RangesKt.coerceAtMost(n2, ((Number)unSprintTicks.get()).intValue());
    }

    private static final boolean unSprintTicks$lambda$5() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "SprintTap2");
    }

    private static final int unSprintTicks$lambda$6(int n, int n2) {
        return RangesKt.coerceAtLeast(n2, ((Number)stopTicks.get()).intValue());
    }

    private static final boolean onlyMoveForward_delegate$lambda$7() {
        return INSTANCE.getOnlyMove();
    }

    private static final Unit onAttack$lambda$8(AttackEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = SuperKnockback.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Entity entity = event2.getTargetEntity();
        EntityLivingBase entityLivingBase = entity instanceof EntityLivingBase ? (EntityLivingBase)entity : null;
        if (entityLivingBase == null) {
            return Unit.INSTANCE;
        }
        EntityLivingBase target = entityLivingBase;
        double distance = PlayerExtensionKt.getDistanceToEntityBox(player, target);
        float rotationToPlayer = Rotation.fixedSensitivity$default(RotationUtils.INSTANCE.toRotation(MathExtensionsKt.getCenter(PlayerExtensionKt.getHitBox(player)), false, target), 0.0f, 1, null).getYaw();
        float angleDifferenceToPlayer = Math.abs(RotationUtils.INSTANCE.angleDifference(rotationToPlayer, target.rotationYaw));
        if (((EntityLivingBase)event2.getTargetEntity()).hurtTime > INSTANCE.getHurtTime() || !timer.hasTimePassed(INSTANCE.getDelay()) || INSTANCE.getOnlyGround() && !player.onGround || RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, 100, 1, null) > INSTANCE.getChance()) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getOnlyMove() && (!PlayerExtensionKt.isMoving(player) || INSTANCE.getOnlyMoveForward() && !(player.movementInput.moveStrafe == 0.0f))) {
            return Unit.INSTANCE;
        }
        if (angleDifferenceToPlayer > INSTANCE.getMinEnemyRotDiffToIgnore() && !PlayerExtensionKt.getHitBox(target).isVecInside(PlayerExtensionKt.getEyes(player))) {
            return Unit.INSTANCE;
        }
        Vec3 pos = MathExtensionsKt.minus(PlayerExtensionKt.getCurrPos(target), PlayerExtensionKt.getLastTickPos(target));
        Entity entity2 = player;
        AxisAlignedBB axisAlignedBB = MathExtensionsKt.offset(PlayerExtensionKt.getHitBox(target), pos);
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "offset(...)");
        double distanceBasedOnMotion = PlayerExtensionKt.getDistanceToBox(entity2, axisAlignedBB);
        if (INSTANCE.getOnlyWhenTargetGoesBack() && distanceBasedOnMotion >= PlayerExtensionKt.getDistanceToEntityBox(player, target)) {
            return Unit.INSTANCE;
        }
        switch (INSTANCE.getMode()) {
            case "Old": {
                if (player.isSprinting()) {
                    PacketUtils.sendPacket$default(new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.STOP_SPRINTING), false, 2, null);
                }
                Packet[] packetArray = new Packet[]{new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.START_SPRINTING), new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.STOP_SPRINTING), new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.START_SPRINTING)};
                PacketUtils.sendPackets$default(packetArray, false, 2, null);
                player.setSprinting(true);
                player.serverSprintState = true;
                break;
            }
            case "SprintTap": 
            case "Silent": {
                if (!player.isSprinting() || !player.serverSprintState) break;
                ticks = 2;
                break;
            }
            case "Packet": {
                Packet[] packetArray = new Packet[]{new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.STOP_SPRINTING), new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.START_SPRINTING)};
                PacketUtils.sendPackets$default(packetArray, false, 2, null);
                break;
            }
            case "SneakPacket": {
                Packet[] packetArray = new Packet[]{new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.STOP_SPRINTING), new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.START_SNEAKING), new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.START_SPRINTING), new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.STOP_SNEAKING)};
                PacketUtils.sendPackets$default(packetArray, false, 2, null);
                break;
            }
            case "WTap": {
                if (!player.isSprinting() || !player.serverSprintState || blockInput || startWaiting) break;
                double delayMultiplier = 1.0 / (Math.abs((double)INSTANCE.getTargetDistance() - distance) + 1.0);
                blockInputTicks = (int)((double)RangesKt.random(INSTANCE.getTicksUntilBlock(), (Random)Random.Default) * delayMultiplier);
                boolean bl = blockInput = blockInputTicks == 0;
                if (!blockInput) {
                    startWaiting = true;
                }
                allowInputTicks = (int)((double)RangesKt.random(INSTANCE.getReSprintTicks(), (Random)Random.Default) * delayMultiplier);
                break;
            }
            case "SprintTap2": {
                if (++sprintTicks == ((Number)stopTicks.get()).intValue()) {
                    if (player.isSprinting() && player.serverSprintState) {
                        player.setSprinting(false);
                        player.serverSprintState = false;
                    } else {
                        player.setSprinting(true);
                        player.serverSprintState = true;
                    }
                    EntityPlayerSP entityPlayerSP2 = SuperKnockback.INSTANCE.getMc().thePlayer;
                    Intrinsics.checkNotNullExpressionValue(entityPlayerSP2, "thePlayer");
                    PlayerExtensionKt.stopXZ(entityPlayerSP2);
                    break;
                }
                if (sprintTicks < ((Number)unSprintTicks.get()).intValue()) break;
                player.setSprinting(false);
                player.serverSprintState = false;
                sprintTicks = 0;
            }
        }
        timer.reset();
        return Unit.INSTANCE;
    }

    private static final Unit onPostSprintUpdate$lambda$9(PostSprintUpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = SuperKnockback.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Intrinsics.areEqual(INSTANCE.getMode(), "SprintTap")) {
            switch (ticks) {
                case 2: {
                    player.setSprinting(false);
                    forceSprintState = 2;
                    int n = ticks;
                    ticks = n + -1;
                    break;
                }
                case 1: {
                    if ((double)player.movementInput.moveForward > 0.8) {
                        player.setSprinting(true);
                    }
                    forceSprintState = 1;
                    int n = ticks;
                    ticks = n + -1;
                    break;
                }
                default: {
                    forceSprintState = 0;
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onUpdate$lambda$10(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(INSTANCE.getMode(), "WTap")) {
            if (blockInput) {
                int n = ticksElapsed;
                ticksElapsed = n + 1;
                if (n >= allowInputTicks) {
                    blockInput = false;
                    ticksElapsed = 0;
                }
            } else if (startWaiting) {
                int n = blockTicksElapsed;
                blockTicksElapsed = n + 1;
                boolean bl = blockInput = n >= blockInputTicks;
                if (blockInput) {
                    startWaiting = false;
                    blockTicksElapsed = 0;
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$11(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = SuperKnockback.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer && Intrinsics.areEqual(INSTANCE.getMode(), "Silent")) {
            if (ticks == 2) {
                PacketUtils.sendPacket$default(new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.STOP_SPRINTING), false, 2, null);
                int n = ticks;
                ticks = n + -1;
            } else if (ticks == 1 && player.isSprinting()) {
                PacketUtils.sendPacket$default(new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.START_SPRINTING), false, 2, null);
                int n = ticks;
                ticks = n + -1;
            }
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "chance", "getChance()I", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "hurtTime", "getHurtTime()I", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "ticksUntilBlock", "getTicksUntilBlock()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "reSprintTicks", "getReSprintTicks()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "targetDistance", "getTargetDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "minEnemyRotDiffToIgnore", "getMinEnemyRotDiffToIgnore()F", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "onlyGround", "getOnlyGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "onlyMove", "getOnlyMove()Z", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "onlyMoveForward", "getOnlyMoveForward()Z", 0)), Reflection.property1(new PropertyReference1Impl(SuperKnockback.class, "onlyWhenTargetGoesBack", "getOnlyWhenTargetGoesBack()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new SuperKnockback();
        chance$delegate = Configurable.int$default(INSTANCE, "Chance", 100, new IntRange(0, 100), null, null, 24, null);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 0, new IntRange(0, 500), null, null, 24, null);
        hurtTime$delegate = Configurable.int$default(INSTANCE, "HurtTime", 10, new IntRange(0, 10), null, null, 24, null);
        object = new String[]{"WTap", "SprintTap", "SprintTap2", "Old", "Silent", "Packet", "SneakPacket"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Old", null, 8, null);
        ticksUntilBlock$delegate = Configurable.intRange$default(INSTANCE, "TicksUntilBlock", new IntRange(0, 2), new IntRange(0, 5), null, SuperKnockback::ticksUntilBlock_delegate$lambda$0, 8, null);
        reSprintTicks$delegate = Configurable.intRange$default(INSTANCE, "ReSprintTicks", new IntRange(1, 2), new IntRange(1, 5), null, SuperKnockback::reSprintTicks_delegate$lambda$1, 8, null);
        targetDistance$delegate = Configurable.int$default(INSTANCE, "TargetDistance", 3, new IntRange(1, 5), null, SuperKnockback::targetDistance_delegate$lambda$2, 8, null);
        stopTicks = Configurable.int$default(INSTANCE, "PressBackTicks", 1, new IntRange(1, 5), null, SuperKnockback::stopTicks$lambda$3, 8, null).onChange(SuperKnockback::stopTicks$lambda$4);
        unSprintTicks = Configurable.int$default(INSTANCE, "ReleaseBackTicks", 2, new IntRange(1, 5), null, SuperKnockback::unSprintTicks$lambda$5, 8, null).onChange(SuperKnockback::unSprintTicks$lambda$6);
        minEnemyRotDiffToIgnore$delegate = Configurable.float$default(INSTANCE, "MinRotationDiffFromEnemyToIgnore", 180.0f, RangesKt.rangeTo(0.0f, 180.0f), null, null, 24, null);
        onlyGround$delegate = Configurable.boolean$default(INSTANCE, "OnlyGround", false, null, 4, null);
        onlyMove$delegate = Configurable.boolean$default(INSTANCE, "OnlyMove", true, null, 4, null);
        onlyMoveForward$delegate = INSTANCE.boolean("OnlyMoveForward", true, SuperKnockback::onlyMoveForward_delegate$lambda$7);
        onlyWhenTargetGoesBack$delegate = Configurable.boolean$default(INSTANCE, "OnlyWhenTargetGoesBack", false, null, 4, null);
        timer = new MSTimer();
        blockInputTicks = RangesKt.random(INSTANCE.getTicksUntilBlock(), (Random)Random.Default);
        allowInputTicks = RangesKt.random(INSTANCE.getReSprintTicks(), (Random)Random.Default);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = SuperKnockback::onAttack$lambda$8;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = SuperKnockback::onPostSprintUpdate$lambda$9;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PostSprintUpdateEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPostSprintUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = SuperKnockback::onUpdate$lambda$10;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = SuperKnockback::onPacket$lambda$11;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

