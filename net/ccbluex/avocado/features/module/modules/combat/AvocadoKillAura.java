/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.GameLoopEvent;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u0017H\u0016J\b\u0010q\u001a\u00020iH\u0002J\u0010\u0010r\u001a\u00020i2\u0006\u0010s\u001a\u00020MH\u0002J2\u0010t\u001a\u0004\u0018\u00010T2\u0006\u0010u\u001a\u00020M2\u0006\u0010v\u001a\u00020\u00052\u0006\u0010w\u001a\u00020\u00052\u0006\u0010x\u001a\u00020\u00052\u0006\u0010y\u001a\u00020\u0005H\u0002J \u0010z\u001a\u00020\u00052\u0006\u0010{\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\u00052\u0006\u0010|\u001a\u00020\u0005H\u0002J*\u0010}\u001a\u00020T2\u0006\u0010~\u001a\u00020\u00052\u0006\u0010\u007f\u001a\u00020\u00052\u0007\u0010\u0080\u0001\u001a\u00020\u00052\u0007\u0010\u0081\u0001\u001a\u00020\u0005H\u0002J\t\u0010\u0082\u0001\u001a\u00020iH\u0002J\t\u0010\u0083\u0001\u001a\u00020iH\u0002J\u0011\u0010\u0084\u0001\u001a\u00020i2\u0006\u0010s\u001a\u00020MH\u0002J\t\u0010\u0085\u0001\u001a\u00020iH\u0002J\t\u0010\u0086\u0001\u001a\u00020iH\u0002J\t\u0010\u0087\u0001\u001a\u00020iH\u0002J\t\u0010\u0088\u0001\u001a\u00020iH\u0002J\t\u0010\u0089\u0001\u001a\u00020\u0017H\u0002J\t\u0010\u008a\u0001\u001a\u00020\u0017H\u0002J\t\u0010\u008b\u0001\u001a\u00020\u0017H\u0002J\u0014\u0010\u008c\u0001\u001a\u00020\u00172\t\u0010u\u001a\u0005\u0018\u00010\u008d\u0001H\u0002J\u0013\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010u\u001a\u00030\u008d\u0001H\u0002J\u0011\u0010\u0090\u0001\u001a\u00020\u00052\u0006\u0010u\u001a\u00020MH\u0002J\u0013\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020MH\u0002J\u0013\u0010\u0094\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020MH\u0002J\t\u0010\u0095\u0001\u001a\u00020\u0017H\u0002J\t\u0010\u0096\u0001\u001a\u00020\u0017H\u0002J\t\u0010\u0097\u0001\u001a\u00020aH\u0002J\u001b\u0010\u0098\u0001\u001a\u00020\u00052\u0007\u0010\u0099\u0001\u001a\u00020\u00052\u0007\u0010\u009a\u0001\u001a\u00020\u0005H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001d\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u001b\u00101\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b2\u0010\u0007R\u001b\u00104\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\u0015\u001a\u0004\b5\u0010\u0013R\u001b\u00107\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\u0015\u001a\u0004\b8\u0010\u0013R\u001b\u0010:\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\u0015\u001a\u0004\b;\u0010\u0013R\u001b\u0010=\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\t\u001a\u0004\b>\u0010\u0007R\u001b\u0010@\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\t\u001a\u0004\bA\u0010\u0007R\u001b\u0010C\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R\u001b\u0010F\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\u001b\u001a\u0004\bG\u0010\u0019R\u001b\u0010I\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010\u001b\u001a\u0004\bJ\u0010\u0019R\u001c\u0010L\u001a\u0004\u0018\u00010MX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0010\u0010R\u001a\u0004\u0018\u00010MX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010S\u001a\u00020TX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001a\u0010Y\u001a\u00020TX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010V\"\u0004\b[\u0010XR\u000e\u0010\\\u001a\u00020]X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020]X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020]X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010b\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0019\"\u0004\bd\u0010eR\u000e\u0010f\u001a\u00020gX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u00020iX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010lR\u0010\u0010m\u001a\u00020iX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010lR\u0010\u0010n\u001a\u00020iX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010lR\u0010\u0010o\u001a\u00020iX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010lR\u0010\u0010p\u001a\u00020iX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010l\u00a8\u0006\u009b\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AvocadoKillAura;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "preAimRange", "", "getPreAimRange", "()F", "preAimRange$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "rangeSetting", "getRangeSetting", "rangeSetting$delegate", "targetDelayVal", "getTargetDelayVal", "targetDelayVal$delegate", "sortMode", "", "getSortMode", "()Ljava/lang/String;", "sortMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "inInv", "", "getInInv", "()Z", "inInv$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "throughWalls", "getThroughWalls", "throughWalls$delegate", "yawSpeedMin", "getYawSpeedMin", "yawSpeedMin$delegate", "yawSpeedMax", "getYawSpeedMax", "yawSpeedMax$delegate", "pitchSpeedMin", "getPitchSpeedMin", "pitchSpeedMin$delegate", "pitchSpeedMax", "getPitchSpeedMax", "pitchSpeedMax$delegate", "minDelay", "getMinDelay", "minDelay$delegate", "maxDelay", "getMaxDelay", "maxDelay$delegate", "hitChancePct", "getHitChancePct", "hitChancePct$delegate", "attackMode", "getAttackMode", "attackMode$delegate", "rangeMode", "getRangeMode", "rangeMode$delegate", "blockMode", "getBlockMode", "blockMode$delegate", "startBlockVal", "getStartBlockVal", "startBlockVal$delegate", "endBlockVal", "getEndBlockVal", "endBlockVal$delegate", "endBlockHitOnly", "getEndBlockHitOnly", "endBlockHitOnly$delegate", "unblockHit", "getUnblockHit", "unblockHit$delegate", "unblockHitOnly", "getUnblockHitOnly", "unblockHitOnly$delegate", "target", "Lnet/minecraft/entity/EntityLivingBase;", "getTarget", "()Lnet/minecraft/entity/EntityLivingBase;", "setTarget", "(Lnet/minecraft/entity/EntityLivingBase;)V", "lastTarget", "rots", "", "getRots", "()[F", "setRots", "([F)V", "lastRots", "getLastRots", "setLastRots", "hitTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "hittedTimer", "targetDelayTimer", "randomDelay", "", "renderBlocking", "getRenderBlocking", "setRenderBlocking", "(Z)V", "rotOptions", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "onToggle", "", "state", "onMotionPre", "Lkotlin/Unit;", "onMotionPost", "onTick", "onGameLoop", "onWorld", "updateTarget", "computeAndSetRotation", "t", "faceEntity", "entity", "yawSpeed", "pitchSpeed", "curYaw", "curPitch", "updateRotation", "current", "maxDelta", "applyGCD", "yaw", "pitch", "lastYaw", "lastPitch", "applyRotation", "performAttack", "handleSwordAttack", "doNoBlockAttack", "doRawHit", "block", "unBlock", "shouldHit", "canSeeTarget", "canProceed", "canAttack", "Lnet/minecraft/entity/Entity;", "getBestHitVec", "Lnet/minecraft/util/Vec3;", "fovTo", "scoreTarget", "", "e", "ultimateScore", "scaffoldActive", "hitChanceCheck", "calcDelay", "randSpeed", "min", "max", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAvocadoKillAura.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvocadoKillAura.kt\nnet/ccbluex/avocado/features/module/modules/combat/AvocadoKillAura\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,424:1\n808#2,11:425\n774#2:436\n865#2,2:437\n1053#2:439\n1053#2:440\n1053#2:441\n1053#2:442\n1053#2:443\n22#3,7:444\n22#3,7:451\n22#3,7:458\n22#3,7:465\n22#3,7:472\n*S KotlinDebug\n*F\n+ 1 AvocadoKillAura.kt\nnet/ccbluex/avocado/features/module/modules/combat/AvocadoKillAura\n*L\n132#1:425,11\n133#1:436\n133#1:437,2\n136#1:439\n137#1:440\n138#1:441\n139#1:442\n140#1:443\n87#1:444,7\n101#1:451,7\n114#1:458,7\n119#1:465,7\n126#1:472,7\n*E\n"})
public final class AvocadoKillAura
extends Module {
    @NotNull
    public static final AvocadoKillAura INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue preAimRange$delegate;
    @NotNull
    private static final FloatValue rangeSetting$delegate;
    @NotNull
    private static final FloatValue targetDelayVal$delegate;
    @NotNull
    private static final ListValue sortMode$delegate;
    @NotNull
    private static final BoolValue inInv$delegate;
    @NotNull
    private static final BoolValue throughWalls$delegate;
    @NotNull
    private static final FloatValue yawSpeedMin$delegate;
    @NotNull
    private static final FloatValue yawSpeedMax$delegate;
    @NotNull
    private static final FloatValue pitchSpeedMin$delegate;
    @NotNull
    private static final FloatValue pitchSpeedMax$delegate;
    @NotNull
    private static final FloatValue minDelay$delegate;
    @NotNull
    private static final FloatValue maxDelay$delegate;
    @NotNull
    private static final FloatValue hitChancePct$delegate;
    @NotNull
    private static final ListValue attackMode$delegate;
    @NotNull
    private static final ListValue rangeMode$delegate;
    @NotNull
    private static final ListValue blockMode$delegate;
    @NotNull
    private static final FloatValue startBlockVal$delegate;
    @NotNull
    private static final FloatValue endBlockVal$delegate;
    @NotNull
    private static final FloatValue endBlockHitOnly$delegate;
    @NotNull
    private static final BoolValue unblockHit$delegate;
    @NotNull
    private static final BoolValue unblockHitOnly$delegate;
    @Nullable
    private static EntityLivingBase target;
    @Nullable
    private static EntityLivingBase lastTarget;
    @NotNull
    private static float[] rots;
    @NotNull
    private static float[] lastRots;
    @NotNull
    private static final MSTimer hitTimer;
    @NotNull
    private static final MSTimer hittedTimer;
    @NotNull
    private static final MSTimer targetDelayTimer;
    private static long randomDelay;
    private static boolean renderBlocking;
    @NotNull
    private static final RotationSettings rotOptions;
    @NotNull
    private static final Unit onMotionPre;
    @NotNull
    private static final Unit onMotionPost;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onGameLoop;
    @NotNull
    private static final Unit onWorld;

    private AvocadoKillAura() {
        super("AvocadoKillAura", Category.COMBAT, 19, false, null, null, false, false, false, false, 1016, null);
    }

    private final float getPreAimRange() {
        return ((Number)preAimRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final float getRangeSetting() {
        return ((Number)rangeSetting$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final float getTargetDelayVal() {
        return ((Number)targetDelayVal$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final String getSortMode() {
        return (String)sortMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final boolean getInInv() {
        return (Boolean)inInv$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getThroughWalls() {
        return (Boolean)throughWalls$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final float getYawSpeedMin() {
        return ((Number)yawSpeedMin$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final float getYawSpeedMax() {
        return ((Number)yawSpeedMax$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    private final float getPitchSpeedMin() {
        return ((Number)pitchSpeedMin$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final float getPitchSpeedMax() {
        return ((Number)pitchSpeedMax$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final float getMinDelay() {
        return ((Number)minDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final float getMaxDelay() {
        return ((Number)maxDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    private final float getHitChancePct() {
        return ((Number)hitChancePct$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).floatValue();
    }

    private final String getAttackMode() {
        return (String)attackMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13]);
    }

    private final String getRangeMode() {
        return (String)rangeMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14]);
    }

    private final String getBlockMode() {
        return (String)blockMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15]);
    }

    private final float getStartBlockVal() {
        return ((Number)startBlockVal$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).floatValue();
    }

    private final float getEndBlockVal() {
        return ((Number)endBlockVal$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17])).floatValue();
    }

    private final float getEndBlockHitOnly() {
        return ((Number)endBlockHitOnly$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18])).floatValue();
    }

    private final boolean getUnblockHit() {
        return (Boolean)unblockHit$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    private final boolean getUnblockHitOnly() {
        return (Boolean)unblockHitOnly$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    @Nullable
    public final EntityLivingBase getTarget() {
        return target;
    }

    public final void setTarget(@Nullable EntityLivingBase entityLivingBase) {
        target = entityLivingBase;
    }

    @NotNull
    public final float[] getRots() {
        return rots;
    }

    public final void setRots(@NotNull float[] fArray) {
        Intrinsics.checkNotNullParameter(fArray, "<set-?>");
        rots = fArray;
    }

    @NotNull
    public final float[] getLastRots() {
        return lastRots;
    }

    public final void setLastRots(@NotNull float[] fArray) {
        Intrinsics.checkNotNullParameter(fArray, "<set-?>");
        lastRots = fArray;
    }

    public final boolean getRenderBlocking() {
        return renderBlocking;
    }

    public final void setRenderBlocking(boolean bl) {
        renderBlocking = bl;
    }

    @Override
    public void onToggle(boolean state) {
        block0: {
            target = null;
            lastTarget = null;
            renderBlocking = false;
            randomDelay = this.calcDelay();
            hitTimer.zero();
            hittedTimer.zero();
            targetDelayTimer.zero();
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) break block0;
            EntityPlayerSP it = entityPlayerSP;
            boolean bl = false;
            float[] fArray = new float[]{it.rotationYaw, it.rotationPitch};
            rots = fArray;
            fArray = new float[]{it.prevRotationYaw, it.prevRotationPitch};
            lastRots = fArray;
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void updateTarget() {
        List sorted2;
        void $this$filterTo$iv$iv;
        Iterable $this$filterIsInstanceTo$iv$iv;
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return;
        }
        WorldClient world = worldClient;
        List list = world.loadedEntityList;
        Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
        Iterable $this$filterIsInstance$iv = list;
        boolean $i$f$filterIsInstance = false;
        Iterable iterable = $this$filterIsInstance$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterIsInstanceTo = false;
        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
            if (!(element$iv$iv instanceof EntityLivingBase)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$filter = false;
        $this$filterIsInstanceTo$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            EntityLivingBase it = (EntityLivingBase)element$iv$iv;
            boolean bl = false;
            if (!INSTANCE.canAttack(it)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List candidates = (List)destination$iv$iv;
        switch (this.getSortMode()) {
            case "FOV": {
                Iterable $this$sortedBy$iv = candidates;
                boolean $i$f$sortedBy = false;
                List list2 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(){

                    public final int compare(T a2, T b2) {
                        EntityLivingBase it = (EntityLivingBase)a2;
                        boolean bl = false;
                        Comparable comparable = Float.valueOf(AvocadoKillAura.access$fovTo(AvocadoKillAura.INSTANCE, it));
                        it = (EntityLivingBase)b2;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues(comparable2, (Comparable)Float.valueOf(AvocadoKillAura.access$fovTo(AvocadoKillAura.INSTANCE, it)));
                    }
                });
                break;
            }
            case "Health": {
                Iterable $this$sortedBy$iv = candidates;
                boolean $i$f$sortedBy = false;
                List list2 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(){

                    public final int compare(T a2, T b2) {
                        EntityLivingBase it = (EntityLivingBase)a2;
                        boolean bl = false;
                        Comparable comparable = Float.valueOf(it.getHealth());
                        it = (EntityLivingBase)b2;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues(comparable2, (Comparable)Float.valueOf(it.getHealth()));
                    }
                });
                break;
            }
            case "Best": {
                Iterable $this$sortedBy$iv = candidates;
                boolean $i$f$sortedBy = false;
                List list2 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(){

                    public final int compare(T a2, T b2) {
                        EntityLivingBase it = (EntityLivingBase)a2;
                        boolean bl = false;
                        Comparable comparable = Double.valueOf(AvocadoKillAura.access$scoreTarget(AvocadoKillAura.INSTANCE, it));
                        it = (EntityLivingBase)b2;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues(comparable2, AvocadoKillAura.access$scoreTarget(AvocadoKillAura.INSTANCE, it));
                    }
                });
                break;
            }
            case "UltimateSwitch": {
                Iterable $this$sortedBy$iv = candidates;
                boolean $i$f$sortedBy = false;
                List list2 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(){

                    public final int compare(T a2, T b2) {
                        EntityLivingBase it = (EntityLivingBase)a2;
                        boolean bl = false;
                        Comparable comparable = Double.valueOf(AvocadoKillAura.access$ultimateScore(AvocadoKillAura.INSTANCE, it));
                        it = (EntityLivingBase)b2;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues(comparable2, AvocadoKillAura.access$ultimateScore(AvocadoKillAura.INSTANCE, it));
                    }
                });
                break;
            }
            default: {
                Iterable $this$sortedBy$iv = candidates;
                boolean $i$f$sortedBy = false;
                List list2 = sorted2 = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(){

                    public final int compare(T a2, T b2) {
                        EntityLivingBase it = (EntityLivingBase)a2;
                        boolean bl = false;
                        Comparable comparable = Float.valueOf(AvocadoKillAura.INSTANCE.getMc().thePlayer.getDistanceToEntity(it));
                        it = (EntityLivingBase)b2;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues(comparable2, (Comparable)Float.valueOf(AvocadoKillAura.INSTANCE.getMc().thePlayer.getDistanceToEntity(it)));
                    }
                });
            }
        }
        if (!this.canAttack(target)) {
            target = null;
        }
        EntityLivingBase prevTarget = target;
        target = (EntityLivingBase)CollectionsKt.firstOrNull(sorted2);
        if (prevTarget != null && target != null) {
            EntityLivingBase entityLivingBase = target;
            Intrinsics.checkNotNull(entityLivingBase);
            if (entityLivingBase.getEntityId() != prevTarget.getEntityId() && this.getTargetDelayVal() > 0.0f) {
                long delay = (long)this.getTargetDelayVal() + ThreadLocalRandom.current().nextLong(0L, 60L);
                if (!targetDelayTimer.hasTimePassed(delay)) {
                    target = prevTarget;
                } else {
                    targetDelayTimer.reset();
                }
            }
        }
    }

    private final void computeAndSetRotation(EntityLivingBase t) {
        Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation == null) {
            rotation = RotationUtils.INSTANCE.getServerRotation();
        }
        Rotation base = rotation;
        float[] fArray = new float[]{base.getYaw(), base.getPitch()};
        rots = fArray;
        float[] fArray2 = Arrays.copyOf(rots, rots.length);
        Intrinsics.checkNotNullExpressionValue(fArray2, "copyOf(...)");
        lastRots = fArray2;
        float dY = this.randSpeed(this.getYawSpeedMin(), this.getYawSpeedMax());
        float dP = this.randSpeed(this.getPitchSpeedMin(), this.getPitchSpeedMax());
        float[] fArray3 = this.faceEntity(t, dY, dP, rots[0], rots[1]);
        if (fArray3 == null) {
            AvocadoKillAura $this$computeAndSetRotation_u24lambda_u2417 = this;
            boolean bl = false;
            float[] fArray4 = Arrays.copyOf(lastRots, lastRots.length);
            Intrinsics.checkNotNullExpressionValue(fArray4, "copyOf(...)");
            rots = fArray4;
            $this$computeAndSetRotation_u24lambda_u2417.applyRotation();
            float[] fArray5 = Arrays.copyOf(rots, rots.length);
            Intrinsics.checkNotNullExpressionValue(fArray5, "copyOf(...)");
            lastRots = fArray5;
            target = null;
            return;
        }
        float[] result2 = fArray3;
        float[] fArray6 = Arrays.copyOf(rots, rots.length);
        Intrinsics.checkNotNullExpressionValue(fArray6, "copyOf(...)");
        lastRots = fArray6;
        rots = result2;
        this.applyRotation();
    }

    private final float[] faceEntity(EntityLivingBase entity, float yawSpeed, float pitchSpeed, float curYaw, float curPitch) {
        if (this.getMc().thePlayer == null) {
            return null;
        }
        Vec3 target = this.getBestHitVec(entity);
        double ex = target.xCoord;
        double ey = target.yCoord;
        double ez = target.zCoord;
        Vec3 eyes = this.getMc().thePlayer.getPositionEyes(1.0f);
        double dx = ex - eyes.xCoord;
        double dy = ey - eyes.yCoord;
        double dz = ez - eyes.zCoord;
        float calcYaw = (float)(Math.atan2(dz, dx) * 180.0 / Math.PI - 90.0);
        float calcPitch = (float)(-(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)) * 180.0 / Math.PI));
        float yaw = this.updateRotation(curYaw, calcYaw, yawSpeed);
        float pitch = this.updateRotation(curPitch, calcPitch, pitchSpeed);
        return this.applyGCD(yaw, pitch, curYaw, curPitch);
    }

    private final float updateRotation(float current, float target, float maxDelta) {
        float delta = MathHelper.wrapAngleTo180_float(target - current);
        delta = RangesKt.coerceIn(delta, -maxDelta, maxDelta);
        return current + delta;
    }

    private final float[] applyGCD(float yaw, float pitch, float lastYaw, float lastPitch) {
        if (yaw == lastYaw && pitch == lastPitch) {
            float[] fArray = new float[]{yaw, pitch};
            return fArray;
        }
        float sens = this.getMc().gameSettings.mouseSensitivity;
        if (sens == 0.5f) {
            sens = 0.47887325f;
        }
        float f = sens * 0.6f + 0.2f;
        float gcd = f * f * f * 8.0f;
        int dx = (int)((6.667 * (double)yaw - 6.667 * (double)lastYaw) / (double)gcd);
        int dy = (int)((6.667 * (double)pitch - 6.667 * (double)lastPitch) / (double)gcd) * -1;
        float[] fArray = new float[]{(float)((double)lastYaw + (double)((float)dx * gcd) * 0.15), MathHelper.clamp_float((float)((double)lastPitch - (double)((float)dy * gcd) * 0.15), -90.0f, 90.0f)};
        return fArray;
    }

    private final void applyRotation() {
        rotOptions.setInstant(true);
        RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, new Rotation(rots[0], rots[1]), rotOptions, 0, 4, null);
    }

    private final void performAttack() {
        EntityLivingBase t = target;
        if (t != null && !this.scaffoldActive()) {
            if (this.shouldHit()) {
                ItemStack heldItem;
                InventoryPlayer inventoryPlayer = this.getMc().thePlayer.inventory;
                ItemStack itemStack = heldItem = inventoryPlayer != null ? inventoryPlayer.getCurrentItem() : null;
                if (heldItem != null && heldItem.getItem() instanceof ItemSword) {
                    this.handleSwordAttack(t);
                } else {
                    this.doRawHit();
                }
                randomDelay = this.calcDelay();
                hitTimer.reset();
            }
        } else {
            Object object = this.getMc().thePlayer.inventory;
            if ((object != null && (object = ((InventoryPlayer)object).getCurrentItem()) != null ? ((ItemStack)object).getItem() : null) instanceof ItemSword && !this.scaffoldActive()) {
                KeyBinding.setKeyBindState(this.getMc().gameSettings.keyBindUseItem.getKeyCode(), Mouse.isButtonDown(1));
                if (!Mouse.isButtonDown(1)) {
                    this.unBlock();
                }
            } else {
                this.unBlock();
            }
        }
        this.getMc().sendClickBlockToController(false);
    }

    private final void handleSwordAttack(EntityLivingBase t) {
        String string = this.getBlockMode();
        if (Intrinsics.areEqual(string, "Basic")) {
            this.unBlock();
            this.doRawHit();
            this.block();
        } else if (Intrinsics.areEqual(string, "Custom")) {
            if (!this.getUnblockHit()) {
                KeyBinding.setKeyBindState(this.getMc().gameSettings.keyBindUseItem.getKeyCode(), true);
                this.doRawHit();
            } else if (this.getUnblockHitOnly()) {
                if (t.hurtTime <= (int)this.getEndBlockHitOnly()) {
                    this.unBlock();
                    this.doRawHit();
                    this.getMc().rightClickMouse();
                    KeyBinding.setKeyBindState(this.getMc().gameSettings.keyBindUseItem.getKeyCode(), true);
                }
            } else if (t.hurtTime <= (int)this.getEndBlockVal()) {
                MovingObjectPosition movingObjectPosition = this.getMc().objectMouseOver;
                if ((movingObjectPosition != null ? movingObjectPosition.typeOfHit : null) != MovingObjectPosition.MovingObjectType.ENTITY) {
                    KeyBinding.setKeyBindState(this.getMc().gameSettings.keyBindUseItem.getKeyCode(), true);
                } else {
                    KeyBinding.setKeyBindState(this.getMc().gameSettings.keyBindUseItem.getKeyCode(), false);
                    if (t.hurtTime < (int)this.getEndBlockVal()) {
                        this.doRawHit();
                    }
                }
            } else if (t.hurtTime == (int)this.getStartBlockVal()) {
                this.getMc().rightClickMouse();
                KeyBinding.setKeyBindState(this.getMc().gameSettings.keyBindUseItem.getKeyCode(), true);
            }
        } else {
            this.doNoBlockAttack();
        }
    }

    private final void doNoBlockAttack() {
        if (this.getMc().thePlayer.isUsingItem()) {
            if (!this.getMc().gameSettings.keyBindUseItem.isKeyDown()) {
                this.getMc().playerController.onStoppedUsingItem(this.getMc().thePlayer);
            }
            while (this.getMc().gameSettings.keyBindAttack.isPressed()) {
            }
            while (this.getMc().gameSettings.keyBindUseItem.isPressed()) {
            }
            while (this.getMc().gameSettings.keyBindPickBlock.isPressed()) {
            }
        } else {
            while (this.getMc().gameSettings.keyBindAttack.isPressed()) {
            }
            this.doRawHit();
            while (this.getMc().gameSettings.keyBindUseItem.isPressed()) {
                this.getMc().rightClickMouse();
            }
            while (this.getMc().gameSettings.keyBindPickBlock.isPressed()) {
            }
        }
        if (this.getMc().gameSettings.keyBindUseItem.isKeyDown() && this.getMc().rightClickDelayTimer == 0 && !this.getMc().thePlayer.isUsingItem()) {
            this.getMc().rightClickMouse();
        }
    }

    private final void doRawHit() {
        MovingObjectPosition over;
        if (!this.hitChanceCheck()) {
            return;
        }
        if (Intrinsics.areEqual(this.getRangeMode(), "Normal")) {
            EntityLivingBase entityLivingBase = target;
            if (entityLivingBase == null) {
                return;
            }
            float dist = this.getMc().thePlayer.getDistanceToEntity(entityLivingBase);
            if (dist >= this.getRangeSetting()) {
                return;
            }
        }
        if ((over = this.getMc().objectMouseOver) == null || over.typeOfHit != MovingObjectPosition.MovingObjectType.ENTITY) {
            lastTarget = target;
            return;
        }
        this.getMc().clickMouse();
        hittedTimer.reset();
        if (over.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY) {
            lastTarget = target;
        }
    }

    private final void block() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP p = entityPlayerSP;
        Object object = p.inventory;
        if (object == null || (object = ((InventoryPlayer)object).getCurrentItem()) == null) {
            return;
        }
        Object held = object;
        if (!(((ItemStack)held).getItem() instanceof ItemSword)) {
            return;
        }
        renderBlocking = true;
        if (p.isUsingItem()) {
            return;
        }
        this.getMc().playerController.sendUseItem(p, this.getMc().theWorld, (ItemStack)held);
    }

    private final void unBlock() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP p = entityPlayerSP;
        renderBlocking = false;
        if (!p.isUsingItem()) {
            return;
        }
        this.getMc().playerController.onStoppedUsingItem(p);
    }

    private final boolean shouldHit() {
        MovingObjectPosition over = this.getMc().objectMouseOver;
        if (over != null && over.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && over.entityHit instanceof EntityLivingBase) {
            Entity entity = over.entityHit;
            Intrinsics.checkNotNull(entity, "null cannot be cast to non-null type net.minecraft.entity.EntityLivingBase");
            EntityLivingBase e2 = (EntityLivingBase)entity;
            if (e2.hurtTime == 0) {
                return true;
            }
        }
        return hitTimer.hasTimePassed(randomDelay) || hittedTimer.hasTimePassed(1200L);
    }

    private final boolean canSeeTarget() {
        MovingObjectPosition movingObjectPosition = this.getMc().objectMouseOver;
        if (movingObjectPosition == null) {
            return false;
        }
        MovingObjectPosition over = movingObjectPosition;
        return over.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY;
    }

    private final boolean canProceed() {
        if (this.scaffoldActive()) {
            return false;
        }
        return this.getMc().currentScreen == null || this.getInInv();
    }

    private final boolean canAttack(Entity entity) {
        if (!(entity instanceof EntityLivingBase)) {
            return false;
        }
        if (entity == this.getMc().thePlayer) {
            return false;
        }
        if (((EntityLivingBase)entity).isDead) {
            return false;
        }
        if (((EntityLivingBase)entity).deathTime > 1) {
            return false;
        }
        if (((EntityLivingBase)entity).ticksExisted < 2) {
            return false;
        }
        if (!EntityUtils.INSTANCE.isSelected(entity, true)) {
            return false;
        }
        float dist = this.getMc().thePlayer.getDistanceToEntity(entity);
        if (dist > this.getPreAimRange()) {
            return false;
        }
        return this.getThroughWalls() || this.getMc().thePlayer.canEntityBeSeen(entity);
    }

    private final Vec3 getBestHitVec(Entity entity) {
        Vec3 eyes = this.getMc().thePlayer.getPositionEyes(1.0f);
        AxisAlignedBB bb = entity.getEntityBoundingBox().expand(entity.getCollisionBorderSize(), entity.getCollisionBorderSize(), entity.getCollisionBorderSize());
        return new Vec3(MathHelper.clamp_double(eyes.xCoord, bb.minX, bb.maxX), MathHelper.clamp_double(eyes.yCoord, bb.minY, bb.maxY), MathHelper.clamp_double(eyes.zCoord, bb.minZ, bb.maxZ));
    }

    private final float fovTo(EntityLivingBase entity) {
        double dx = entity.posX - this.getMc().thePlayer.posX;
        double dy = entity.posY + (double)entity.getEyeHeight() - (this.getMc().thePlayer.posY + (double)this.getMc().thePlayer.getEyeHeight());
        double dz = entity.posZ - this.getMc().thePlayer.posZ;
        float ty = (float)(Math.atan2(dz, dx) * 180.0 / Math.PI - 90.0);
        float tp = (float)(-(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)) * 180.0 / Math.PI));
        return Math.abs(MathHelper.wrapAngleTo180_float(ty - rots[0])) + Math.abs(MathHelper.wrapAngleTo180_float(tp - rots[1]));
    }

    private final double scoreTarget(EntityLivingBase e2) {
        return (double)this.getMc().thePlayer.getDistanceToEntity(e2) * 2.0 + (double)e2.getHealth() + (e2 instanceof EntityPlayer ? (double)e2.hurtTime : 10.0) * 4.0;
    }

    private final double ultimateScore(EntityLivingBase e2) {
        return (double)e2.hurtTime * 6.0 + (double)this.getMc().thePlayer.getDistanceToEntity(e2);
    }

    private final boolean scaffoldActive() {
        return Scaffold.INSTANCE.handleEvents();
    }

    private final boolean hitChanceCheck() {
        return ThreadLocalRandom.current().nextInt(100) < (int)this.getHitChancePct();
    }

    private final long calcDelay() {
        if (this.getMinDelay() == this.getMaxDelay()) {
            return (long)this.getMinDelay();
        }
        return ThreadLocalRandom.current().nextLong(RangesKt.coerceAtMost((long)this.getMinDelay(), (long)this.getMaxDelay()), RangesKt.coerceAtLeast((long)this.getMaxDelay(), (long)this.getMinDelay()) + 1L);
    }

    private final float randSpeed(float min, float max) {
        if (min == max) {
            return min;
        }
        double a2 = Math.min(min, max);
        double b2 = Math.max(min, max);
        double r1 = new SecureRandom().nextDouble() * (b2 - a2) + a2;
        double r2 = ThreadLocalRandom.current().nextDouble(a2, b2);
        return (float)((r1 + r2) / 2.0);
    }

    private static final boolean startBlockVal_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getBlockMode(), "Custom");
    }

    private static final boolean endBlockVal_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getBlockMode(), "Custom");
    }

    private static final boolean endBlockHitOnly_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getBlockMode(), "Custom");
    }

    private static final boolean unblockHit_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getBlockMode(), "Custom");
    }

    private static final boolean unblockHitOnly_delegate$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getBlockMode(), "Custom");
    }

    private static final Unit onMotionPre$lambda$6(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getEventState() != EventState.PRE) {
            return Unit.INSTANCE;
        }
        if (!INSTANCE.canProceed()) {
            return Unit.INSTANCE;
        }
        INSTANCE.updateTarget();
        EntityLivingBase t = target;
        if (t != null) {
            INSTANCE.computeAndSetRotation(t);
        }
        if (Intrinsics.areEqual(INSTANCE.getAttackMode(), "Pre")) {
            INSTANCE.performAttack();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onMotionPost$lambda$7(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getEventState() != EventState.POST) {
            return Unit.INSTANCE;
        }
        if (!INSTANCE.canProceed()) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(INSTANCE.getAttackMode(), "Post")) {
            INSTANCE.performAttack();
        }
        EntityLivingBase entityLivingBase = target;
        if (entityLivingBase == null) {
            return Unit.INSTANCE;
        }
        EntityLivingBase t = entityLivingBase;
        Object object = AvocadoKillAura.INSTANCE.getMc().thePlayer;
        if (object == null || (object = ((EntityPlayer)object).getHeldItem()) == null) {
            return Unit.INSTANCE;
        }
        Object held = object;
        if (((ItemStack)held).getItem() instanceof ItemSword && Intrinsics.areEqual(INSTANCE.getBlockMode(), "Basic") && INSTANCE.canSeeTarget() && !hittedTimer.hasTimePassed(1200L)) {
            INSTANCE.block();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$8(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!INSTANCE.canProceed()) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(INSTANCE.getAttackMode(), "Legit")) {
            INSTANCE.performAttack();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onGameLoop$lambda$9(GameLoopEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!INSTANCE.canProceed()) {
            return Unit.INSTANCE;
        }
        if (target != null && AvocadoKillAura.INSTANCE.getMc().gameSettings.keyBindAttack.isKeyDown()) {
            while (AvocadoKillAura.INSTANCE.getMc().gameSettings.keyBindAttack.isPressed()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$10(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        target = null;
        lastTarget = null;
        renderBlocking = false;
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$fovTo(AvocadoKillAura $this, EntityLivingBase entity) {
        return $this.fovTo(entity);
    }

    public static final /* synthetic */ double access$scoreTarget(AvocadoKillAura $this, EntityLivingBase e2) {
        return $this.scoreTarget(e2);
    }

    public static final /* synthetic */ double access$ultimateScore(AvocadoKillAura $this, EntityLivingBase e2) {
        return $this.ultimateScore(e2);
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "preAimRange", "getPreAimRange()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "rangeSetting", "getRangeSetting()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "targetDelayVal", "getTargetDelayVal()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "sortMode", "getSortMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "inInv", "getInInv()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "throughWalls", "getThroughWalls()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "yawSpeedMin", "getYawSpeedMin()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "yawSpeedMax", "getYawSpeedMax()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "pitchSpeedMin", "getPitchSpeedMin()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "pitchSpeedMax", "getPitchSpeedMax()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "minDelay", "getMinDelay()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "maxDelay", "getMaxDelay()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "hitChancePct", "getHitChancePct()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "attackMode", "getAttackMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "rangeMode", "getRangeMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "blockMode", "getBlockMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "startBlockVal", "getStartBlockVal()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "endBlockVal", "getEndBlockVal()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "endBlockHitOnly", "getEndBlockHitOnly()F", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "unblockHit", "getUnblockHit()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvocadoKillAura.class, "unblockHitOnly", "getUnblockHitOnly()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AvocadoKillAura();
        preAimRange$delegate = Configurable.float$default(INSTANCE, "PreAimRange", 4.5f, RangesKt.rangeTo(0.0f, 15.0f), null, null, 24, null);
        rangeSetting$delegate = Configurable.float$default(INSTANCE, "Range", 3.2f, RangesKt.rangeTo(1.0f, 6.0f), null, null, 24, null);
        targetDelayVal$delegate = Configurable.float$default(INSTANCE, "TargetDelay", 400.0f, RangesKt.rangeTo(0.0f, 1000.0f), null, null, 24, null);
        object = new String[]{"Distance", "FOV", "Health", "Best", "UltimateSwitch"};
        sortMode$delegate = Configurable.choices$default(INSTANCE, "TargetSort", (String[])object, "Distance", null, 8, null);
        inInv$delegate = Configurable.boolean$default(INSTANCE, "InInventory", false, null, 4, null);
        throughWalls$delegate = Configurable.boolean$default(INSTANCE, "ThroughWalls", false, null, 4, null);
        yawSpeedMin$delegate = Configurable.float$default(INSTANCE, "YawSpeedMin", 60.0f, RangesKt.rangeTo(1.0f, 180.0f), null, null, 24, null);
        yawSpeedMax$delegate = Configurable.float$default(INSTANCE, "YawSpeedMax", 90.0f, RangesKt.rangeTo(1.0f, 180.0f), null, null, 24, null);
        pitchSpeedMin$delegate = Configurable.float$default(INSTANCE, "PitchSpeedMin", 50.0f, RangesKt.rangeTo(1.0f, 180.0f), null, null, 24, null);
        pitchSpeedMax$delegate = Configurable.float$default(INSTANCE, "PitchSpeedMax", 80.0f, RangesKt.rangeTo(1.0f, 180.0f), null, null, 24, null);
        minDelay$delegate = Configurable.float$default(INSTANCE, "MinDelay", 50.0f, RangesKt.rangeTo(0.0f, 500.0f), null, null, 24, null);
        maxDelay$delegate = Configurable.float$default(INSTANCE, "MaxDelay", 100.0f, RangesKt.rangeTo(0.0f, 500.0f), null, null, 24, null);
        hitChancePct$delegate = Configurable.float$default(INSTANCE, "HitChance", 100.0f, RangesKt.rangeTo(0.0f, 100.0f), null, null, 24, null);
        object = new String[]{"Legit", "Pre", "Post"};
        attackMode$delegate = Configurable.choices$default(INSTANCE, "AttackMode", (String[])object, "Legit", null, 8, null);
        object = new String[]{"Legit", "Normal"};
        rangeMode$delegate = Configurable.choices$default(INSTANCE, "RangeMode", (String[])object, "Legit", null, 8, null);
        object = new String[]{"None", "Basic", "Custom"};
        blockMode$delegate = Configurable.choices$default(INSTANCE, "BlockMode", (String[])object, "Basic", null, 8, null);
        startBlockVal$delegate = Configurable.float$default(INSTANCE, "StartBlock", 9.0f, RangesKt.rangeTo(0.0f, 10.0f), null, AvocadoKillAura::startBlockVal_delegate$lambda$0, 8, null);
        endBlockVal$delegate = Configurable.float$default(INSTANCE, "EndBlock", 8.0f, RangesKt.rangeTo(0.0f, 10.0f), null, AvocadoKillAura::endBlockVal_delegate$lambda$1, 8, null);
        endBlockHitOnly$delegate = Configurable.float$default(INSTANCE, "Unblock", 8.0f, RangesKt.rangeTo(0.0f, 10.0f), null, AvocadoKillAura::endBlockHitOnly_delegate$lambda$2, 8, null);
        unblockHit$delegate = INSTANCE.boolean("UnblockHit", true, AvocadoKillAura::unblockHit_delegate$lambda$3);
        unblockHitOnly$delegate = INSTANCE.boolean("UnblockHitOnly", false, AvocadoKillAura::unblockHitOnly_delegate$lambda$4);
        object = new float[2];
        object[0] = 0.0f;
        object[1] = 0.0f;
        rots = (float[])object;
        object = new float[2];
        object[0] = 0.0f;
        object[1] = 0.0f;
        lastRots = (float[])object;
        hitTimer = new MSTimer();
        hittedTimer = new MSTimer();
        targetDelayTimer = new MSTimer();
        randomDelay = 100L;
        rotOptions = new RotationSettings(INSTANCE, null, null, 6, null).withoutKeepRotation();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AvocadoKillAura::onMotionPre$lambda$6;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotionPre = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AvocadoKillAura::onMotionPost$lambda$7;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotionPost = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AvocadoKillAura::onTick$lambda$8;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AvocadoKillAura::onGameLoop$lambda$9;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameLoopEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameLoop = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AvocadoKillAura::onWorld$lambda$10;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

