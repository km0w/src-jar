/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.Backtrack;
import net.ccbluex.avocado.features.module.modules.player.Reach;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.BlinkUtils;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010s\u001a\u00020tH\u0016J\u0010\u0010{\u001a\u00020\u000f2\u0006\u0010|\u001a\u00020}H\u0002J\t\u0010\u0086\u0001\u001a\u00020\u000fH\u0002J\u000b\u0010\u0087\u0001\u001a\u0004\u0018\u00010}H\u0002J\t\u0010\u0088\u0001\u001a\u00020tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R!\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0%8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u001b\u0010*\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b+\u0010!R!\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0%8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b.\u0010'R\u001b\u00100\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b1\u0010!R\u001b\u00103\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b5\u0010\u001e\u001a\u0004\b4\u0010\u001cR!\u00106\u001a\b\u0012\u0004\u0012\u00020\t0%8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u0010)\u001a\u0004\b7\u0010'R\u001b\u00109\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b:\u0010!R\u001b\u0010=\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b?\u0010@R\u001b\u0010C\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bD\u0010ER\u001b\u0010H\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bJ\u0010\u001e\u001a\u0004\bI\u0010\u001cR\u001b\u0010K\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bM\u0010#\u001a\u0004\bL\u0010!R\u001b\u0010N\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bP\u0010#\u001a\u0004\bO\u0010!R\u001b\u0010Q\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bS\u0010\u0019\u001a\u0004\bR\u0010\u0017R\u001b\u0010T\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bV\u0010G\u001a\u0004\bU\u0010ER\u001b\u0010W\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bY\u0010G\u001a\u0004\bX\u0010ER\u001b\u0010Z\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\\\u0010G\u001a\u0004\b[\u0010ER\u001b\u0010]\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b_\u0010G\u001a\u0004\b^\u0010ER\u001b\u0010`\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bb\u0010G\u001a\u0004\ba\u0010ER\u001b\u0010c\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\be\u0010G\u001a\u0004\bd\u0010ER\u001b\u0010f\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bh\u0010G\u001a\u0004\bg\u0010ER\u001b\u0010i\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bk\u0010G\u001a\u0004\bj\u0010ER!\u0010l\u001a\b\u0012\u0004\u0012\u00020n0m8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bo\u0010pR\u0013\u0010u\u001a\u00020t\u00a2\u0006\n\n\u0002\u0010x\u001a\u0004\bv\u0010wR\u0013\u0010y\u001a\u00020t\u00a2\u0006\n\n\u0002\u0010x\u001a\u0004\bz\u0010wR\u0013\u0010~\u001a\u00020t\u00a2\u0006\n\n\u0002\u0010x\u001a\u0004\b\u007f\u0010wR\u0015\u0010\u0080\u0001\u001a\u00020t\u00a2\u0006\u000b\n\u0002\u0010x\u001a\u0005\b\u0081\u0001\u0010wR\u0015\u0010\u0082\u0001\u001a\u00020t\u00a2\u0006\u000b\n\u0002\u0010x\u001a\u0005\b\u0083\u0001\u0010wR\u0015\u0010\u0084\u0001\u001a\u00020t\u00a2\u0006\u000b\n\u0002\u0010x\u001a\u0005\b\u0085\u0001\u0010wR\u0015\u0010\u0089\u0001\u001a\u00020t\u00a2\u0006\u000b\n\u0002\u0010x\u001a\u0005\b\u008a\u0001\u0010wR\u0016\u0010\u008b\u0001\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0017\u00a8\u0006\u008d\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/TimerRange;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "playerTicks", "", "smartTick", "cooldownTick", "randomRange", "", "packets", "", "Lnet/minecraft/network/Packet;", "packetsReceived", "blinked", "", "shouldReset", "confirmTick", "confirmStop", "confirmAttack", "timerBoostMode", "", "getTimerBoostMode", "()Ljava/lang/String;", "timerBoostMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "ticksValue", "getTicksValue", "()I", "ticksValue$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "timerBoostValue", "getTimerBoostValue", "()F", "timerBoostValue$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "boostDelay", "Lkotlin/ranges/ClosedFloatingPointRange;", "getBoostDelay", "()Lkotlin/ranges/ClosedFloatingPointRange;", "boostDelay$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "timerChargedValue", "getTimerChargedValue", "timerChargedValue$delegate", "chargedDelay", "getChargedDelay", "chargedDelay$delegate", "rangeValue", "getRangeValue", "rangeValue$delegate", "cooldownTickValue", "getCooldownTickValue", "cooldownTickValue$delegate", "range", "getRange", "range$delegate", "scanRange", "getScanRange", "scanRange$delegate", "Lnet/ccbluex/avocado/config/Value;", "tickDelay", "Lkotlin/ranges/IntRange;", "getTickDelay", "()Lkotlin/ranges/IntRange;", "tickDelay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "blink", "getBlink", "()Z", "blink$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "predictClientMovement", "getPredictClientMovement", "predictClientMovement$delegate", "predictEnemyPosition", "getPredictEnemyPosition", "predictEnemyPosition$delegate", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "markMode", "getMarkMode", "markMode$delegate", "outline", "getOutline", "outline$delegate", "onWeb", "getOnWeb", "onWeb$delegate", "onLiquid", "getOnLiquid", "onLiquid$delegate", "onForwardOnly", "getOnForwardOnly", "onForwardOnly$delegate", "resetOnlagBack", "getResetOnlagBack", "resetOnlagBack$delegate", "resetOnKnockback", "getResetOnKnockback", "resetOnKnockback$delegate", "chatDebug", "getChatDebug", "chatDebug$delegate", "notificationDebug", "getNotificationDebug", "notificationDebug$delegate", "entities", "", "Lnet/minecraft/entity/EntityLivingBase;", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onDisable", "", "onAttack", "getOnAttack", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onMove", "getOnMove", "updateDistance", "entity", "Lnet/minecraft/entity/Entity;", "onMotion", "getOnMotion", "onWorld", "getOnWorld", "onUpdate", "getOnUpdate", "onRender3D", "getOnRender3D", "isPlayerMoving", "getNearestEntityInRange", "shouldResetTimer", "onPacket", "getOnPacket", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTimerRange.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerRange.kt\nnet/ccbluex/avocado/features/module/modules/combat/TimerRange\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,464:1\n2341#2,14:465\n1#3:479\n65#4,2:480\n22#5,7:482\n22#5,7:489\n22#5,7:496\n22#5,7:503\n22#5,7:510\n22#5,7:517\n22#5,7:524\n*S KotlinDebug\n*F\n+ 1 TimerRange.kt\nnet/ccbluex/avocado/features/module/modules/combat/TimerRange\n*L\n359#1:465,14\n104#1:480,2\n135#1:482,7\n178#1:489,7\n259#1:496,7\n272#1:503,7\n282#1:510,7\n320#1:517,7\n387#1:524,7\n*E\n"})
public final class TimerRange
extends Module {
    @NotNull
    public static final TimerRange INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    private static int playerTicks;
    private static int smartTick;
    private static int cooldownTick;
    private static float randomRange;
    @NotNull
    private static final List<Packet<?>> packets;
    @NotNull
    private static final List<Packet<?>> packetsReceived;
    private static boolean blinked;
    private static boolean shouldReset;
    private static boolean confirmTick;
    private static boolean confirmStop;
    private static boolean confirmAttack;
    @NotNull
    private static final ListValue timerBoostMode$delegate;
    @NotNull
    private static final IntValue ticksValue$delegate;
    @NotNull
    private static final FloatValue timerBoostValue$delegate;
    @NotNull
    private static final FloatRangeValue boostDelay$delegate;
    @NotNull
    private static final FloatValue timerChargedValue$delegate;
    @NotNull
    private static final FloatRangeValue chargedDelay$delegate;
    @NotNull
    private static final FloatValue rangeValue$delegate;
    @NotNull
    private static final IntValue cooldownTickValue$delegate;
    @NotNull
    private static final FloatRangeValue range$delegate;
    @NotNull
    private static final Value scanRange$delegate;
    @NotNull
    private static final IntRangeValue tickDelay$delegate;
    @NotNull
    private static final BoolValue blink$delegate;
    @NotNull
    private static final IntValue predictClientMovement$delegate;
    @NotNull
    private static final FloatValue predictEnemyPosition$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final ListValue markMode$delegate;
    @NotNull
    private static final BoolValue outline$delegate;
    @NotNull
    private static final BoolValue onWeb$delegate;
    @NotNull
    private static final BoolValue onLiquid$delegate;
    @NotNull
    private static final BoolValue onForwardOnly$delegate;
    @NotNull
    private static final BoolValue resetOnlagBack$delegate;
    @NotNull
    private static final BoolValue resetOnKnockback$delegate;
    @NotNull
    private static final BoolValue chatDebug$delegate;
    @NotNull
    private static final BoolValue notificationDebug$delegate;
    @NotNull
    private static final EntityLookup entities$delegate;
    @NotNull
    private static final Unit onAttack;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onWorld;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onPacket;

    private TimerRange() {
        super("TimerRange", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getTimerBoostMode() {
        return (String)timerBoostMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getTicksValue() {
        return ((Number)ticksValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final float getTimerBoostValue() {
        return ((Number)timerBoostValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final ClosedFloatingPointRange<Float> getBoostDelay() {
        return (ClosedFloatingPointRange)boostDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final float getTimerChargedValue() {
        return ((Number)timerChargedValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final ClosedFloatingPointRange<Float> getChargedDelay() {
        return (ClosedFloatingPointRange)chargedDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5]);
    }

    private final float getRangeValue() {
        return ((Number)rangeValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final int getCooldownTickValue() {
        return ((Number)cooldownTickValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final ClosedFloatingPointRange<Float> getRange() {
        return (ClosedFloatingPointRange)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8]);
    }

    private final float getScanRange() {
        return ((Number)scanRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final IntRange getTickDelay() {
        return (IntRange)tickDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10]);
    }

    private final boolean getBlink() {
        return (Boolean)blink$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final int getPredictClientMovement() {
        return ((Number)predictClientMovement$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).intValue();
    }

    private final float getPredictEnemyPosition() {
        return ((Number)predictEnemyPosition$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).floatValue();
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14])).floatValue();
    }

    private final String getMarkMode() {
        return (String)markMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15]);
    }

    private final boolean getOutline() {
        return (Boolean)outline$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[16]);
    }

    private final boolean getOnWeb() {
        return (Boolean)onWeb$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final boolean getOnLiquid() {
        return (Boolean)onLiquid$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[18]);
    }

    private final boolean getOnForwardOnly() {
        return (Boolean)onForwardOnly$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    private final boolean getResetOnlagBack() {
        return (Boolean)resetOnlagBack$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    private final boolean getResetOnKnockback() {
        return (Boolean)resetOnKnockback$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[21]);
    }

    private final boolean getChatDebug() {
        return (Boolean)chatDebug$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[22]);
    }

    private final boolean getNotificationDebug() {
        return (Boolean)notificationDebug$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[23]);
    }

    private final Collection<EntityLivingBase> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[24]);
    }

    @Override
    public void onDisable() {
        this.shouldResetTimer();
        BlinkUtils.INSTANCE.unblink();
        smartTick = 0;
        cooldownTick = 0;
        playerTicks = 0;
        shouldReset = false;
        blinked = false;
        confirmTick = false;
        confirmStop = false;
        confirmAttack = false;
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    private final boolean updateDistance(Entity entity) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        Vec3 vec3 = PlayerExtensionKt.getCurrPos(entity).subtract(PlayerExtensionKt.getPrevPos(entity));
        Intrinsics.checkNotNullExpressionValue(vec3, "subtract(...)");
        Vec3 prediction = MathExtensionsKt.times(vec3, (double)2 + (double)this.getPredictEnemyPosition());
        AxisAlignedBB boundingBox = MathExtensionsKt.offset(PlayerExtensionKt.getHitBox(entity), prediction);
        Pair<Vec3, Vec3> pair = TuplesKt.to(PlayerExtensionKt.getCurrPos(player), PlayerExtensionKt.getPrevPos(player));
        Vec3 currPos = pair.component1();
        Vec3 oldPos = pair.component2();
        MovementInput movementInput = player.movementInput;
        Intrinsics.checkNotNullExpressionValue(movementInput, "movementInput");
        SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(movementInput);
        int n = this.getPredictClientMovement() + 1;
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            simPlayer.tick();
        }
        PlayerExtensionKt.setPosAndPrevPos$default(player, simPlayer.getPos(), null, null, 6, null);
        Intrinsics.checkNotNull(boundingBox);
        Rotation distance = RotationUtils.searchCenter$default(RotationUtils.INSTANCE, boundingBox, false, false, null, true, Intrinsics.areEqual(this.getTimerBoostMode(), "Normal") ? this.getRangeValue() : randomRange, Reach.INSTANCE.handleEvents() ? Reach.INSTANCE.getCombatReach() : 3.0f, 0.0f, null, null, 906, null);
        if (distance == null) {
            PlayerExtensionKt.setPosAndPrevPos$default(player, currPos, oldPos, null, 4, null);
            return false;
        }
        PlayerExtensionKt.setPosAndPrevPos$default(player, currPos, oldPos, null, 4, null);
        return true;
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isPlayerMoving() {
        if (!this.getOnForwardOnly()) {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) return false;
            if (!PlayerExtensionKt.isMoving(entityPlayerSP)) return false;
            return true;
        }
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (Intrinsics.areEqual(entityPlayerSP != null ? Float.valueOf(entityPlayerSP.moveForward) : null, 0.0f)) return false;
        EntityPlayerSP entityPlayerSP2 = this.getMc().thePlayer;
        if (!Intrinsics.areEqual(entityPlayerSP2 != null ? Float.valueOf(entityPlayerSP2.moveStrafing) : null, 0.0f)) return false;
        return true;
    }

    private final Entity getNearestEntityInRange() {
        Object v1;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP player = entityPlayerSP;
        Iterable $this$minByOrNull$iv = this.getEntities();
        boolean $i$f$minByOrNull = false;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v1 = null;
        } else {
            Object minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v1 = minElem$iv;
            } else {
                EntityLivingBase it = (EntityLivingBase)minElem$iv;
                boolean bl = false;
                double minValue$iv = PlayerExtensionKt.getDistanceToEntityBox(player, it);
                do {
                    Object e$iv = iterator$iv.next();
                    EntityLivingBase it2 = (EntityLivingBase)e$iv;
                    $i$a$-minByOrNull-TimerRange$getNearestEntityInRange$1 = false;
                    double v$iv = PlayerExtensionKt.getDistanceToEntityBox(player, it2);
                    if (Double.compare(minValue$iv, v$iv) <= 0) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v1 = minElem$iv;
            }
        }
        return v1;
    }

    private final void shouldResetTimer() {
        Entity nearestEntity = this.getNearestEntityInRange();
        if (nearestEntity == null || nearestEntity.isDead) {
            if (!shouldReset) {
                this.getMc().timer.timerSpeed = 1.0f;
                shouldReset = true;
            }
        } else if (!shouldReset && !(this.getMc().timer.timerSpeed == 1.0f)) {
            this.getMc().timer.timerSpeed = 1.0f;
            shouldReset = true;
        } else {
            shouldReset = false;
        }
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getTimerBoostMode();
    }

    private static final boolean rangeValue_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Normal");
    }

    private static final boolean cooldownTickValue_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Normal");
    }

    private static final boolean range_delegate$lambda$2() {
        return !Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Normal");
    }

    private static final boolean scanRange_delegate$lambda$3() {
        return !Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Normal");
    }

    private static final float scanRange_delegate$lambda$4(float f, float f2) {
        return RangesKt.coerceAtLeast(f2, ((Number)INSTANCE.getRange().getEndInclusive()).floatValue());
    }

    private static final boolean tickDelay_delegate$lambda$5() {
        return !Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Normal");
    }

    private static final boolean maxAngleDifference_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Modern");
    }

    private static final boolean markMode_delegate$lambda$7() {
        return Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Modern");
    }

    private static final boolean outline_delegate$lambda$8() {
        return Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Modern") && Intrinsics.areEqual(INSTANCE.getMarkMode(), "Box");
    }

    private static final boolean chatDebug_delegate$lambda$9() {
        return INSTANCE.getResetOnlagBack() || INSTANCE.getResetOnKnockback();
    }

    private static final boolean notificationDebug_delegate$lambda$10() {
        return INSTANCE.getResetOnlagBack() || INSTANCE.getResetOnKnockback();
    }

    private static final boolean entities_delegate$lambda$11(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return EntityUtils.INSTANCE.isSelected(it, true);
    }

    private static final boolean entities_delegate$lambda$12(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$14$lambda$13(EntityLivingBase $entity) {
        EntityPlayerSP entityPlayerSP = TimerRange.INSTANCE.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        Entity entity = entityPlayerSP;
        Intrinsics.checkNotNull($entity);
        double distance = PlayerExtensionKt.getDistanceToEntityBox(entity, $entity);
        String string = INSTANCE.getTimerBoostMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        return switch (string) {
            case "normal" -> {
                if (distance <= (double)INSTANCE.getRangeValue()) {
                    yield true;
                }
                yield false;
            }
            case "modern", "smart" -> {
                if (distance <= (double)(INSTANCE.getScanRange() + randomRange)) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }

    private static final boolean entities_delegate$lambda$14(EntityLivingBase entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return Backtrack.INSTANCE.runWithNearestTrackedDistance(entity, () -> TimerRange.entities_delegate$lambda$14$lambda$13(entity));
    }

    private static final boolean entities_delegate$lambda$15(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean onAttack$lambda$18$lambda$17(Entity $targetEntity) {
        return !INSTANCE.updateDistance($targetEntity);
    }

    private static final Unit onAttack$lambda$18(AttackEvent event2) {
        boolean shouldSlowed;
        Entity targetEntity;
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = TimerRange.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!(event2.getTargetEntity() instanceof EntityLivingBase) && playerTicks >= 1) {
            INSTANCE.shouldResetTimer();
            return Unit.INSTANCE;
        }
        confirmAttack = true;
        Entity entity = event2.getTargetEntity();
        if (entity == null) {
            return Unit.INSTANCE;
        }
        Entity it = targetEntity = entity;
        int n = 0;
        double entityDistance = PlayerExtensionKt.getDistanceToEntityBox(player, it);
        int randomTickDelay = RangesKt.random(INSTANCE.getTickDelay(), (Random)Random.Default);
        boolean shouldReturn = Backtrack.INSTANCE.runWithNearestTrackedDistance(targetEntity, () -> TimerRange.onAttack$lambda$18$lambda$17(targetEntity));
        if (shouldReturn || player.isInWeb && !INSTANCE.getOnWeb() || PlayerExtensionKt.isInLiquid(player) && !INSTANCE.getOnLiquid()) {
            return Unit.INSTANCE;
        }
        n = smartTick;
        smartTick = n + 1;
        n = cooldownTick;
        cooldownTick = n + 1;
        String string = INSTANCE.getTimerBoostMode();
        boolean bl = Intrinsics.areEqual(string, "Normal") ? cooldownTick >= INSTANCE.getCooldownTickValue() && entityDistance <= (double)INSTANCE.getRangeValue() : (Intrinsics.areEqual(string, "Smart") ? smartTick >= randomTickDelay && entityDistance <= (double)randomRange : (shouldSlowed = false));
        if (shouldSlowed && confirmAttack) {
            if (INSTANCE.updateDistance(targetEntity)) {
                confirmAttack = false;
                playerTicks = INSTANCE.getTicksValue();
                cooldownTick = 0;
                smartTick = 0;
            }
        } else {
            INSTANCE.shouldResetTimer();
        }
        return Unit.INSTANCE;
    }

    private static final boolean onMove$lambda$20$lambda$19(Entity $nearbyEntity) {
        return !INSTANCE.updateDistance($nearbyEntity);
    }

    private static final Unit onMove$lambda$20(MoveEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = TimerRange.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!Intrinsics.areEqual(INSTANCE.getTimerBoostMode(), "Modern")) {
            return Unit.INSTANCE;
        }
        Entity entity = INSTANCE.getNearestEntityInRange();
        if (entity == null) {
            return Unit.INSTANCE;
        }
        Entity nearbyEntity = entity;
        int randomTickDelay = RangesKt.random(INSTANCE.getTickDelay(), (Random)Random.Default);
        boolean shouldReturn = Backtrack.INSTANCE.runWithNearestTrackedDistance(nearbyEntity, () -> TimerRange.onMove$lambda$20$lambda$19(nearbyEntity));
        if (shouldReturn || player.isInWeb && !INSTANCE.getOnWeb() || PlayerExtensionKt.isInLiquid(player) && !INSTANCE.getOnLiquid()) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.isPlayerMoving()) {
            int n = smartTick;
            smartTick = n + 1;
            if (smartTick >= randomTickDelay) {
                confirmTick = true;
                smartTick = 0;
            }
        } else {
            smartTick = 0;
        }
        if (INSTANCE.isPlayerMoving() && !confirmStop) {
            if (EntityUtils.INSTANCE.isLookingOnEntities(nearbyEntity, INSTANCE.getMaxAngleDifference())) {
                double entityDistance = PlayerExtensionKt.getDistanceToEntityBox(player, nearbyEntity);
                if (confirmTick) {
                    float f = randomRange;
                    boolean bl = entityDistance <= (double)((Number)INSTANCE.getRange().getEndInclusive()).floatValue() ? (double)f <= entityDistance : false;
                    if (bl && INSTANCE.updateDistance(nearbyEntity)) {
                        playerTicks = INSTANCE.getTicksValue();
                        confirmTick = false;
                    }
                }
            } else {
                INSTANCE.shouldResetTimer();
            }
        } else {
            INSTANCE.shouldResetTimer();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onMotion$lambda$23(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (INSTANCE.getBlink() && event2.getEventState() == EventState.POST) {
            List<Packet<?>> list = packetsReceived;
            synchronized (list) {
                boolean bl = false;
                boolean bl2 = PacketUtils.INSTANCE.schedulePacketProcess((Collection)packetsReceived);
            }
            packetsReceived.clear();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$24(WorldEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (INSTANCE.getBlink() && event2.getWorldClient() == null) {
            packets.clear();
            packetsReceived.clear();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onUpdate$lambda$25(UpdateEvent it) {
        float adjustedTimerSpeed;
        Intrinsics.checkNotNullParameter(it, "it");
        float timerBoost = MathExtensionsKt.random(INSTANCE.getBoostDelay());
        float charged = MathExtensionsKt.random(INSTANCE.getChargedDelay());
        if (TimerRange.INSTANCE.getMc().thePlayer != null && TimerRange.INSTANCE.getMc().theWorld != null) {
            randomRange = MathExtensionsKt.random(INSTANCE.getRange());
        }
        if (playerTicks <= 0 || confirmStop) {
            INSTANCE.shouldResetTimer();
            if (INSTANCE.getBlink() && blinked) {
                BlinkUtils.INSTANCE.unblink();
                blinked = false;
            }
            return Unit.INSTANCE;
        }
        double tickProgress = (double)playerTicks / (double)INSTANCE.getTicksValue();
        float playerSpeed = tickProgress < (double)timerBoost ? INSTANCE.getTimerBoostValue() : (tickProgress < (double)charged ? INSTANCE.getTimerChargedValue() : 1.0f);
        float speedAdjustment = playerSpeed >= 0.0f ? playerSpeed : 1.0f + (float)INSTANCE.getTicksValue() - (float)playerTicks;
        TimerRange.INSTANCE.getMc().timer.timerSpeed = adjustedTimerSpeed = Math.max(speedAdjustment, 0.0f);
        int n = playerTicks;
        playerTicks = n + -1;
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$27(Render3DEvent it) {
        block2: {
            String string;
            Color color;
            Entity nearbyEntity;
            block3: {
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP entityPlayerSP = TimerRange.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return Unit.INSTANCE;
                }
                EntityPlayerSP player = entityPlayerSP;
                String string2 = INSTANCE.getTimerBoostMode().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                if (!Intrinsics.areEqual(string2, "modern")) {
                    return Unit.INSTANCE;
                }
                Entity entity = INSTANCE.getNearestEntityInRange();
                if (entity == null) break block2;
                nearbyEntity = entity;
                boolean bl = false;
                double entityDistance = PlayerExtensionKt.getDistanceToEntityBox(player, nearbyEntity);
                if (entityDistance > (double)INSTANCE.getScanRange()) break block2;
                Color color2 = color = EntityUtils.INSTANCE.isLookingOnEntities(nearbyEntity, INSTANCE.getMaxAngleDifference()) ? new Color(37, 126, 255, 70) : new Color(210, 60, 60, 70);
                if (Intrinsics.areEqual(INSTANCE.getMarkMode(), "Off")) break block2;
                string = INSTANCE.getMarkMode();
                if (!Intrinsics.areEqual(string, "Box")) break block3;
                RenderUtils.INSTANCE.drawEntityBox(nearbyEntity, color, INSTANCE.getOutline());
                break block2;
            }
            if (!Intrinsics.areEqual(string, "Platform")) break block2;
            RenderUtils.INSTANCE.drawPlatform(nearbyEntity, color);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$29(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (TimerRange.INSTANCE.getMc().thePlayer == null || TimerRange.INSTANCE.getMc().thePlayer.isDead) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getBlink()) {
            if (playerTicks > 0 && !blinked) {
                BlinkUtils.INSTANCE.blink(packet, event2, false, true);
                blinked = true;
            }
            if (INSTANCE.getBlink() && blinked) {
                Packet<?> packet2 = packet;
                if (packet2 instanceof S08PacketPlayerPosLook || packet2 instanceof C07PacketPlayerDigging || packet2 instanceof C12PacketUpdateSign || packet2 instanceof C19PacketResourcePackStatus) {
                    BlinkUtils.INSTANCE.unblink();
                    return Unit.INSTANCE;
                }
                if (packet2 instanceof S27PacketExplosion) {
                    if (!(((S27PacketExplosion)packet).field_149153_g == 0.0f && ((S27PacketExplosion)packet).field_149152_f == 0.0f && ((S27PacketExplosion)packet).field_149159_h == 0.0f)) {
                        BlinkUtils.INSTANCE.unblink();
                        return Unit.INSTANCE;
                    }
                } else if (packet2 instanceof S06PacketUpdateHealth && ((S06PacketUpdateHealth)packet).getHealth() < TimerRange.INSTANCE.getMc().thePlayer.getHealth()) {
                    BlinkUtils.INSTANCE.unblink();
                    return Unit.INSTANCE;
                }
            }
        }
        if (INSTANCE.getResetOnlagBack() && packet instanceof S08PacketPlayerPosLook) {
            INSTANCE.shouldResetTimer();
            if (shouldReset) {
                if (INSTANCE.getChatDebug()) {
                    ClientUtilsKt.chat("Lagback Received | Timer Reset");
                }
                if (INSTANCE.getNotificationDebug()) {
                    Avocado.INSTANCE.getHud().addNotification(Notification.Companion.informative(INSTANCE, "Lagback Received - Resetting Timer", 1000L));
                }
                shouldReset = false;
            }
        }
        if (INSTANCE.getResetOnKnockback() && packet instanceof S12PacketEntityVelocity) {
            EntityPlayerSP entityPlayerSP = TimerRange.INSTANCE.getMc().thePlayer;
            boolean bl = entityPlayerSP != null ? entityPlayerSP.getEntityId() == ((S12PacketEntityVelocity)packet).entityID : false;
            if (bl) {
                INSTANCE.shouldResetTimer();
                if (shouldReset) {
                    if (INSTANCE.getChatDebug()) {
                        ClientUtilsKt.chat("Knockback Received | Timer Reset");
                    }
                    if (INSTANCE.getNotificationDebug()) {
                        Avocado.INSTANCE.getHud().addNotification(Notification.Companion.informative(INSTANCE, "Knockback Received - Resetting Timer", 1000L));
                    }
                    shouldReset = false;
                }
            }
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TimerRange.class, "timerBoostMode", "getTimerBoostMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "ticksValue", "getTicksValue()I", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "timerBoostValue", "getTimerBoostValue()F", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "boostDelay", "getBoostDelay()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "timerChargedValue", "getTimerChargedValue()F", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "chargedDelay", "getChargedDelay()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "rangeValue", "getRangeValue()F", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "cooldownTickValue", "getCooldownTickValue()I", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "range", "getRange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "scanRange", "getScanRange()F", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "tickDelay", "getTickDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "blink", "getBlink()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "predictClientMovement", "getPredictClientMovement()I", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "predictEnemyPosition", "getPredictEnemyPosition()F", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "markMode", "getMarkMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "outline", "getOutline()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "onWeb", "getOnWeb()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "onLiquid", "getOnLiquid()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "onForwardOnly", "getOnForwardOnly()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "resetOnlagBack", "getResetOnlagBack()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "resetOnKnockback", "getResetOnKnockback()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "chatDebug", "getChatDebug()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "notificationDebug", "getNotificationDebug()Z", 0)), Reflection.property1(new PropertyReference1Impl(TimerRange.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new TimerRange();
        packets = new ArrayList();
        packetsReceived = new ArrayList();
        objectArray = new String[]{"Normal", "Smart", "Modern"};
        timerBoostMode$delegate = Configurable.choices$default(INSTANCE, "TimerMode", (String[])objectArray, "Modern", null, 8, null);
        ticksValue$delegate = Configurable.int$default(INSTANCE, "Ticks", 10, new IntRange(1, 20), null, null, 24, null);
        timerBoostValue$delegate = Configurable.float$default(INSTANCE, "TimerBoost", 1.5f, RangesKt.rangeTo(0.01f, 35.0f), null, null, 24, null);
        boostDelay$delegate = Configurable.floatRange$default(INSTANCE, "BoostDelay", RangesKt.rangeTo(0.5f, 0.55f), RangesKt.rangeTo(0.1f, 1.0f), null, null, 24, null);
        timerChargedValue$delegate = Configurable.float$default(INSTANCE, "TimerCharged", 0.45f, RangesKt.rangeTo(0.05f, 5.0f), null, null, 24, null);
        chargedDelay$delegate = Configurable.floatRange$default(INSTANCE, "ChargedDelay", RangesKt.rangeTo(0.75f, 0.9f), RangesKt.rangeTo(0.1f, 1.0f), null, null, 24, null);
        rangeValue$delegate = Configurable.float$default(INSTANCE, "Range", 3.5f, RangesKt.rangeTo(1.0f, 5.0f), null, TimerRange::rangeValue_delegate$lambda$0, 8, null);
        cooldownTickValue$delegate = Configurable.int$default(INSTANCE, "CooldownTick", 10, new IntRange(1, 50), null, TimerRange::cooldownTickValue_delegate$lambda$1, 8, null);
        range$delegate = Configurable.floatRange$default(INSTANCE, "Range", RangesKt.rangeTo(2.5f, 3.0f), RangesKt.rangeTo(2.0f, 8.0f), null, TimerRange::range_delegate$lambda$2, 8, null);
        scanRange$delegate = Configurable.float$default(INSTANCE, "ScanRange", 8.0f, RangesKt.rangeTo(2.0f, 12.0f), null, TimerRange::scanRange_delegate$lambda$3, 8, null).onChange(TimerRange::scanRange_delegate$lambda$4);
        tickDelay$delegate = Configurable.intRange$default(INSTANCE, "TickDelay", new IntRange(30, 60), new IntRange(1, 200), null, TimerRange::tickDelay_delegate$lambda$5, 8, null);
        blink$delegate = Configurable.boolean$default(INSTANCE, "Blink", false, null, 4, null);
        predictClientMovement$delegate = Configurable.int$default(INSTANCE, "PredictClientMovement", 2, new IntRange(0, 5), null, null, 24, null);
        predictEnemyPosition$delegate = Configurable.float$default(INSTANCE, "PredictEnemyPosition", 1.5f, RangesKt.rangeTo(-1.0f, 2.0f), null, null, 24, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 5.0f, RangesKt.rangeTo(5.0f, 90.0f), null, TimerRange::maxAngleDifference_delegate$lambda$6, 8, null);
        objectArray = new String[]{"Off", "Box", "Platform"};
        markMode$delegate = INSTANCE.choices("Mark", (String[])objectArray, "Off", TimerRange::markMode_delegate$lambda$7);
        outline$delegate = INSTANCE.boolean("Outline", false, TimerRange::outline_delegate$lambda$8);
        onWeb$delegate = Configurable.boolean$default(INSTANCE, "OnWeb", false, null, 4, null);
        onLiquid$delegate = Configurable.boolean$default(INSTANCE, "onLiquid", false, null, 4, null);
        onForwardOnly$delegate = Configurable.boolean$default(INSTANCE, "OnForwardOnly", true, null, 4, null);
        resetOnlagBack$delegate = Configurable.boolean$default(INSTANCE, "ResetOnLagback", false, null, 4, null);
        resetOnKnockback$delegate = Configurable.boolean$default(INSTANCE, "ResetOnKnockback", false, null, 4, null);
        chatDebug$delegate = INSTANCE.boolean("ChatDebug", true, TimerRange::chatDebug_delegate$lambda$9);
        notificationDebug$delegate = INSTANCE.boolean("NotificationDebug", false, TimerRange::notificationDebug_delegate$lambda$10);
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        entities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityLivingBase.class, updateCycle$iv, null, 8, null).filter(arg_0 -> TimerRange.entities_delegate$lambda$12(TimerRange::entities_delegate$lambda$11, arg_0)).filter(arg_0 -> TimerRange.entities_delegate$lambda$15(TimerRange::entities_delegate$lambda$14, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Event, Unit> action$iv = TimerRange::onAttack$lambda$18;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TimerRange::onMove$lambda$20;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TimerRange::onMotion$lambda$23;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TimerRange::onWorld$lambda$24;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TimerRange::onUpdate$lambda$25;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TimerRange::onRender3D$lambda$27;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TimerRange::onPacket$lambda$29;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

