/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.AutoClicker;
import net.ccbluex.avocado.features.module.modules.combat.Backtrack;
import net.ccbluex.avocado.features.module.modules.player.Reach;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010f\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001d\u0010\rR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020*8BX\u0082\u0084\u0002\u00a2\u0006\f\u001a\u0004\b.\u0010/*\u0004\b,\u0010-R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u00101\u001a\u00020*8BX\u0082\u0084\u0002\u00a2\u0006\f\u001a\u0004\b3\u0010/*\u0004\b2\u0010-R!\u00104\u001a\b\u0012\u0004\u0012\u00020\u0005058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u00109\u001a\u0004\b6\u00107R\u001b\u0010:\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\t\u001a\u0004\b;\u0010\u0007R\u001b\u0010=\u001a\u00020*8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b>\u0010/R\u001b\u0010A\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bC\u0010\t\u001a\u0004\bB\u0010\u0007R\u001b\u0010D\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bF\u0010\u000f\u001a\u0004\bE\u0010\rR\u001b\u0010G\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u0010\u000f\u001a\u0004\bH\u0010\rR\u001b\u0010J\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bL\u0010\u000f\u001a\u0004\bK\u0010\rR\u001b\u0010M\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010\t\u001a\u0004\bN\u0010\u0007R\u001b\u0010P\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bR\u0010\t\u001a\u0004\bQ\u0010\u0007R\u001b\u0010S\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bU\u0010\u000f\u001a\u0004\bT\u0010\rR\u001b\u0010V\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bX\u0010\u000f\u001a\u0004\bW\u0010\rR\u001b\u0010Y\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b[\u0010\t\u001a\u0004\bZ\u0010\u0007R\u001b\u0010\\\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b^\u0010\u000f\u001a\u0004\b]\u0010\rR\u000e\u0010_\u001a\u00020`X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010a\u001a\u00020b\u00a2\u0006\n\n\u0002\u0010e\u001a\u0004\bc\u0010d\u00a8\u0006k"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/Aimbot;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "horizontalAim", "", "getHorizontalAim", "()Z", "horizontalAim$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "verticalAim", "getVerticalAim", "verticalAim$delegate", "legitimize", "getLegitimize", "legitimize$delegate", "maxAngleChange", "getMaxAngleChange", "maxAngleChange$delegate", "inViewMaxAngleChange", "getInViewMaxAngleChange", "inViewMaxAngleChange$delegate", "generateSpotBasedOnDistance", "getGenerateSpotBasedOnDistance", "generateSpotBasedOnDistance$delegate", "predictClientMovement", "", "getPredictClientMovement", "()I", "predictClientMovement$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "predictEnemyPosition", "getPredictEnemyPosition", "predictEnemyPosition$delegate", "highestBodyPointToTargetValue", "Lnet/ccbluex/avocado/config/Value;", "", "highestBodyPointToTarget", "getHighestBodyPointToTarget$delegate", "(Lnet/ccbluex/avocado/features/module/modules/combat/Aimbot;)Ljava/lang/Object;", "getHighestBodyPointToTarget", "()Ljava/lang/String;", "lowestBodyPointToTargetValue", "lowestBodyPointToTarget", "getLowestBodyPointToTarget$delegate", "getLowestBodyPointToTarget", "horizontalBodySearchRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "getHorizontalBodySearchRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "horizontalBodySearchRange$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "minRotationDifference", "getMinRotationDifference", "minRotationDifference$delegate", "minRotationDifferenceResetTiming", "getMinRotationDifferenceResetTiming", "minRotationDifferenceResetTiming$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "fov", "getFov", "fov$delegate", "lock", "getLock", "lock$delegate", "onClick", "getOnClick", "onClick$delegate", "jitter", "getJitter", "jitter$delegate", "yawJitterMultiplier", "getYawJitterMultiplier", "yawJitterMultiplier$delegate", "pitchJitterMultiplier", "getPitchJitterMultiplier", "pitchJitterMultiplier$delegate", "center", "getCenter", "center$delegate", "headLock", "getHeadLock", "headLock$delegate", "headLockBlockHeight", "getHeadLockBlockHeight", "headLockBlockHeight$delegate", "breakBlocks", "getBreakBlocks", "breakBlocks$delegate", "clickTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onMotion", "", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "findRotation", "entity", "Lnet/minecraft/entity/Entity;", "random", "Ljava/util/Random;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAimbot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Aimbot.kt\nnet/ccbluex/avocado/features/module/modules/combat/Aimbot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,218:1\n774#2:219\n865#2,2:220\n2341#2,14:222\n22#3,7:236\n*S KotlinDebug\n*F\n+ 1 Aimbot.kt\nnet/ccbluex/avocado/features/module/modules/combat/Aimbot\n*L\n103#1:219\n103#1:220,2\n110#1:222,14\n89#1:236,7\n*E\n"})
public final class Aimbot
extends Module {
    @NotNull
    public static final Aimbot INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final BoolValue horizontalAim$delegate;
    @NotNull
    private static final BoolValue verticalAim$delegate;
    @NotNull
    private static final BoolValue legitimize$delegate;
    @NotNull
    private static final FloatValue maxAngleChange$delegate;
    @NotNull
    private static final FloatValue inViewMaxAngleChange$delegate;
    @NotNull
    private static final BoolValue generateSpotBasedOnDistance$delegate;
    @NotNull
    private static final IntValue predictClientMovement$delegate;
    @NotNull
    private static final FloatValue predictEnemyPosition$delegate;
    @NotNull
    private static final Value<String> highestBodyPointToTargetValue;
    @NotNull
    private static final Value<String> lowestBodyPointToTargetValue;
    @NotNull
    private static final FloatRangeValue horizontalBodySearchRange$delegate;
    @NotNull
    private static final FloatValue minRotationDifference$delegate;
    @NotNull
    private static final ListValue minRotationDifferenceResetTiming$delegate;
    @NotNull
    private static final FloatValue fov$delegate;
    @NotNull
    private static final BoolValue lock$delegate;
    @NotNull
    private static final BoolValue onClick$delegate;
    @NotNull
    private static final BoolValue jitter$delegate;
    @NotNull
    private static final FloatValue yawJitterMultiplier$delegate;
    @NotNull
    private static final FloatValue pitchJitterMultiplier$delegate;
    @NotNull
    private static final BoolValue center$delegate;
    @NotNull
    private static final BoolValue headLock$delegate;
    @NotNull
    private static final FloatValue headLockBlockHeight$delegate;
    @NotNull
    private static final BoolValue breakBlocks$delegate;
    @NotNull
    private static final MSTimer clickTimer;
    @NotNull
    private static final Unit onMotion;

    private Aimbot() {
        super("Aimbot", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final boolean getHorizontalAim() {
        return (Boolean)horizontalAim$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getVerticalAim() {
        return (Boolean)verticalAim$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getLegitimize() {
        return (Boolean)legitimize$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final float getMaxAngleChange() {
        return ((Number)maxAngleChange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final float getInViewMaxAngleChange() {
        return ((Number)inViewMaxAngleChange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final boolean getGenerateSpotBasedOnDistance() {
        return (Boolean)generateSpotBasedOnDistance$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final int getPredictClientMovement() {
        return ((Number)predictClientMovement$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final float getPredictEnemyPosition() {
        return ((Number)predictEnemyPosition$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final String getHighestBodyPointToTarget() {
        return highestBodyPointToTargetValue.getValue(this, $$delegatedProperties[9]);
    }

    private static Object getHighestBodyPointToTarget$delegate(Aimbot aimbot) {
        return highestBodyPointToTargetValue;
    }

    private final String getLowestBodyPointToTarget() {
        return lowestBodyPointToTargetValue.getValue(this, $$delegatedProperties[10]);
    }

    private static Object getLowestBodyPointToTarget$delegate(Aimbot aimbot) {
        return lowestBodyPointToTargetValue;
    }

    private final ClosedFloatingPointRange<Float> getHorizontalBodySearchRange() {
        return (ClosedFloatingPointRange)horizontalBodySearchRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    private final float getMinRotationDifference() {
        return ((Number)minRotationDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).floatValue();
    }

    private final String getMinRotationDifferenceResetTiming() {
        return (String)minRotationDifferenceResetTiming$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13]);
    }

    private final float getFov() {
        return ((Number)fov$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14])).floatValue();
    }

    private final boolean getLock() {
        return (Boolean)lock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[15]);
    }

    private final boolean getOnClick() {
        return (Boolean)onClick$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[16]);
    }

    private final boolean getJitter() {
        return (Boolean)jitter$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final float getYawJitterMultiplier() {
        return ((Number)yawJitterMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18])).floatValue();
    }

    private final float getPitchJitterMultiplier() {
        return ((Number)pitchJitterMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[19])).floatValue();
    }

    private final boolean getCenter() {
        return (Boolean)center$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    private final boolean getHeadLock() {
        return (Boolean)headLock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[21]);
    }

    private final float getHeadLockBlockHeight() {
        return ((Number)headLockBlockHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[22])).floatValue();
    }

    private final boolean getBreakBlocks() {
        return (Boolean)breakBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[23]);
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    private final boolean findRotation(Entity entity, Random random) {
        float rotationDiff;
        Rotation destinationRotation;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (this.getMc().playerController.getIsHittingBlock() && this.getBreakBlocks()) {
            return false;
        }
        Vec3 vec3 = PlayerExtensionKt.getCurrPos(entity).subtract(PlayerExtensionKt.getPrevPos(entity));
        Intrinsics.checkNotNullExpressionValue(vec3, "subtract(...)");
        Vec3 prediction = MathExtensionsKt.times(vec3, (double)2 + (double)this.getPredictEnemyPosition());
        AxisAlignedBB boundingBox = MathExtensionsKt.offset(PlayerExtensionKt.getHitBox(entity), prediction);
        Pair<Vec3, Vec3> pair = TuplesKt.to(PlayerExtensionKt.getCurrPos(player), PlayerExtensionKt.getPrevPos(player));
        Vec3 currPos = pair.component1();
        Vec3 oldPos = pair.component2();
        SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(RotationUtils.INSTANCE.getModifiedInput());
        Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation == null) {
            rotation = PlayerExtensionKt.getRotation(player);
        }
        simPlayer.setRotationYaw(rotation.getYaw());
        int n = this.getPredictClientMovement();
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            simPlayer.tick();
        }
        PlayerExtensionKt.setPosAndPrevPos$default(player, simPlayer.getPos(), null, null, 6, null);
        Rotation playerRotation = PlayerExtensionKt.getRotation(player);
        if (this.getCenter()) {
            Intrinsics.checkNotNull(boundingBox);
            v3 = RotationUtils.toRotation$default(RotationUtils.INSTANCE, MathExtensionsKt.getCenter(boundingBox), true, null, 4, null);
        } else {
            Intrinsics.checkNotNull(boundingBox);
            String[] it = new String[]{this.getHighestBodyPointToTarget(), this.getLowestBodyPointToTarget()};
            v3 = destinationRotation = RotationUtils.searchCenter$default(RotationUtils.INSTANCE, boundingBox, this.getGenerateSpotBasedOnDistance(), false, null, true, this.getRange(), Reach.INSTANCE.handleEvents() ? Reach.INSTANCE.getCombatReach() : 3.0f, 0.0f, CollectionsKt.listOf(it), this.getHorizontalBodySearchRange(), 136, null);
        }
        if (destinationRotation == null) {
            PlayerExtensionKt.setPosAndPrevPos$default(player, currPos, oldPos, null, 4, null);
            return false;
        }
        if (this.getHeadLock() && this.getCenter() && this.getLock()) {
            double distance = PlayerExtensionKt.getDistanceToEntityBox(player, entity);
            float playerEyeHeight = player.getEyeHeight();
            float blockHeight = this.getHeadLockBlockHeight();
            float pitchOffset = (float)Math.toDegrees(Math.atan((double)(blockHeight + playerEyeHeight) / distance));
            destinationRotation.setPitch(destinationRotation.getPitch() - pitchOffset);
        }
        float supposedTurnSpeed = (rotationDiff = RotationUtils.INSTANCE.rotationDifference(playerRotation, destinationRotation)) < this.getMc().gameSettings.fovSetting ? this.getInViewMaxAngleChange() : this.getMaxAngleChange();
        double gaussian = random.nextGaussian();
        double realisticTurnSpeed = (double)rotationDiff * (((double)supposedTurnSpeed + (gaussian - 0.5)) / (double)180);
        Rotation rotation2 = RotationUtils.performAngleChange$default(RotationUtils.INSTANCE, PlayerExtensionKt.getRotation(player), destinationRotation, (float)realisticTurnSpeed, 0.0f, this.getLegitimize(), this.getMinRotationDifference(), this.getMinRotationDifferenceResetTiming(), null, false, 0.0f, 0.0f, 0.0f, 3976, null);
        rotation2.toPlayer(player, this.getHorizontalAim(), this.getVerticalAim());
        PlayerExtensionKt.setPosAndPrevPos$default(player, currPos, oldPos, null, 4, null);
        return true;
    }

    private static final boolean legitimize_delegate$lambda$0() {
        return INSTANCE.getHorizontalAim() || INSTANCE.getVerticalAim();
    }

    private static final boolean maxAngleChange_delegate$lambda$1() {
        return INSTANCE.getHorizontalAim() || INSTANCE.getVerticalAim();
    }

    private static final boolean inViewMaxAngleChange_delegate$lambda$2() {
        return INSTANCE.getHorizontalAim() || INSTANCE.getVerticalAim();
    }

    private static final boolean generateSpotBasedOnDistance_delegate$lambda$3() {
        return INSTANCE.getHorizontalAim() || INSTANCE.getVerticalAim();
    }

    private static final boolean highestBodyPointToTargetValue$lambda$4() {
        return INSTANCE.getVerticalAim();
    }

    private static final String highestBodyPointToTargetValue$lambda$5(String string, String string2) {
        Intrinsics.checkNotNullParameter(string, "<unused var>");
        Intrinsics.checkNotNullParameter(string2, "new");
        RotationUtils.BodyPoint newPoint = RotationUtils.BodyPoint.Companion.fromString(string2);
        RotationUtils.BodyPoint lowestPoint = RotationUtils.BodyPoint.Companion.fromString(INSTANCE.getLowestBodyPointToTarget());
        RotationUtils.BodyPoint coercedPoint = RotationUtils.INSTANCE.coerceBodyPoint(newPoint, lowestPoint, RotationUtils.BodyPoint.HEAD);
        return coercedPoint.getDisplayName();
    }

    private static final boolean lowestBodyPointToTargetValue$lambda$6() {
        return INSTANCE.getVerticalAim();
    }

    private static final String lowestBodyPointToTargetValue$lambda$7(String string, String string2) {
        Intrinsics.checkNotNullParameter(string, "<unused var>");
        Intrinsics.checkNotNullParameter(string2, "new");
        RotationUtils.BodyPoint newPoint = RotationUtils.BodyPoint.Companion.fromString(string2);
        RotationUtils.BodyPoint highestPoint = RotationUtils.BodyPoint.Companion.fromString(INSTANCE.getHighestBodyPointToTarget());
        RotationUtils.BodyPoint coercedPoint = RotationUtils.INSTANCE.coerceBodyPoint(newPoint, RotationUtils.BodyPoint.FEET, highestPoint);
        return coercedPoint.getDisplayName();
    }

    private static final boolean horizontalBodySearchRange_delegate$lambda$8() {
        return INSTANCE.getHorizontalAim();
    }

    private static final boolean minRotationDifference_delegate$lambda$9() {
        return INSTANCE.getVerticalAim() || INSTANCE.getHorizontalAim();
    }

    private static final boolean minRotationDifferenceResetTiming_delegate$lambda$10() {
        return INSTANCE.getVerticalAim() || INSTANCE.getHorizontalAim();
    }

    private static final boolean lock_delegate$lambda$11() {
        return INSTANCE.getHorizontalAim() || INSTANCE.getVerticalAim();
    }

    private static final boolean onClick_delegate$lambda$12() {
        return INSTANCE.getHorizontalAim() || INSTANCE.getVerticalAim();
    }

    private static final boolean headLock_delegate$lambda$13() {
        return INSTANCE.getCenter() && INSTANCE.getLock();
    }

    private static final boolean headLockBlockHeight_delegate$lambda$14() {
        return INSTANCE.getHeadLock() && INSTANCE.getCenter() && INSTANCE.getLock();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean onMotion$lambda$19$lambda$16$lambda$15(Entity $it, EntityPlayerSP $player) {
        if (!EntityUtils.INSTANCE.isSelected($it, true)) return false;
        if (!$player.canEntityBeSeen($it)) return false;
        Entity entity = $player;
        Intrinsics.checkNotNull($it);
        if (!(PlayerExtensionKt.getDistanceToEntityBox(entity, $it) <= (double)INSTANCE.getRange())) return false;
        if (!(RotationUtils.INSTANCE.rotationDifference($it) <= INSTANCE.getFov())) return false;
        return true;
    }

    private static final boolean onMotion$lambda$19$lambda$18(Entity $entity, Random $random) {
        return !INSTANCE.findRotation($entity, $random);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onMotion$lambda$19(MotionEvent event2) {
        Object v3;
        void $this$minByOrNull$iv;
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getEventState() != EventState.POST) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP entityPlayerSP = Aimbot.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = Aimbot.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        if (Aimbot.INSTANCE.getMc().gameSettings.keyBindAttack.isKeyDown()) {
            clickTimer.reset();
        }
        if (INSTANCE.getOnClick() && (clickTimer.hasTimePassed(150) || !Aimbot.INSTANCE.getMc().gameSettings.keyBindAttack.isKeyDown() && AutoClicker.INSTANCE.handleEvents())) {
            return Unit.INSTANCE;
        }
        List list = world.loadedEntityList;
        Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
        Iterable $this$filter$iv = list;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Entity it = (Entity)element$iv$iv;
            boolean bl = false;
            Intrinsics.checkNotNull(it);
            if (!Backtrack.INSTANCE.runWithNearestTrackedDistance(it, () -> Aimbot.onMotion$lambda$19$lambda$16$lambda$15(it, player)).booleanValue()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$minByOrNull = false;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v3 = null;
        } else {
            Object minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v3 = minElem$iv;
            } else {
                Entity it = (Entity)minElem$iv;
                boolean bl = false;
                Entity entity = player;
                Intrinsics.checkNotNull(it);
                double minValue$iv = PlayerExtensionKt.getDistanceToEntityBox(entity, it);
                do {
                    Object e$iv = iterator$iv.next();
                    Entity it2 = (Entity)e$iv;
                    $i$a$-minByOrNull-Aimbot$onMotion$1$entity$2 = false;
                    Entity entity2 = player;
                    Intrinsics.checkNotNull(it2);
                    double v$iv = PlayerExtensionKt.getDistanceToEntityBox(entity2, it2);
                    if (Double.compare(minValue$iv, v$iv) <= 0) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v3 = minElem$iv;
            }
        }
        Entity entity = v3;
        if (entity == null) {
            return Unit.INSTANCE;
        }
        Entity entity3 = entity;
        if (!INSTANCE.getLock() && RotationUtils.INSTANCE.isFaced(entity3, INSTANCE.getRange())) {
            return Unit.INSTANCE;
        }
        Random random = new Random();
        if (Backtrack.INSTANCE.runWithNearestTrackedDistance(entity3, () -> Aimbot.onMotion$lambda$19$lambda$18(entity3, random)).booleanValue()) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getJitter()) {
            if (random.nextBoolean()) {
                PlayerExtensionKt.setFixedSensitivityYaw(player, PlayerExtensionKt.getFixedSensitivityYaw(player) + (float)((random.nextGaussian() - (double)0.5f) * (double)INSTANCE.getYawJitterMultiplier()));
            }
            if (random.nextBoolean()) {
                PlayerExtensionKt.setFixedSensitivityPitch(player, PlayerExtensionKt.getFixedSensitivityPitch(player) + (float)((random.nextGaussian() - (double)0.5f) * (double)INSTANCE.getPitchJitterMultiplier()));
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Aimbot.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "horizontalAim", "getHorizontalAim()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "verticalAim", "getVerticalAim()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "legitimize", "getLegitimize()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "maxAngleChange", "getMaxAngleChange()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "inViewMaxAngleChange", "getInViewMaxAngleChange()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "generateSpotBasedOnDistance", "getGenerateSpotBasedOnDistance()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "predictClientMovement", "getPredictClientMovement()I", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "predictEnemyPosition", "getPredictEnemyPosition()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "highestBodyPointToTarget", "getHighestBodyPointToTarget()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "lowestBodyPointToTarget", "getLowestBodyPointToTarget()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "horizontalBodySearchRange", "getHorizontalBodySearchRange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "minRotationDifference", "getMinRotationDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "minRotationDifferenceResetTiming", "getMinRotationDifferenceResetTiming()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "fov", "getFov()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "lock", "getLock()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "onClick", "getOnClick()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "jitter", "getJitter()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "yawJitterMultiplier", "getYawJitterMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "pitchJitterMultiplier", "getPitchJitterMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "center", "getCenter()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "headLock", "getHeadLock()Z", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "headLockBlockHeight", "getHeadLockBlockHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(Aimbot.class, "breakBlocks", "getBreakBlocks()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Aimbot();
        range$delegate = Configurable.float$default(INSTANCE, "Range", 4.4f, RangesKt.rangeTo(1.0f, 8.0f), null, null, 24, null);
        horizontalAim$delegate = Configurable.boolean$default(INSTANCE, "HorizontalAim", true, null, 4, null);
        verticalAim$delegate = Configurable.boolean$default(INSTANCE, "VerticalAim", true, null, 4, null);
        legitimize$delegate = INSTANCE.boolean("Legitimize", true, Aimbot::legitimize_delegate$lambda$0);
        maxAngleChange$delegate = Configurable.float$default(INSTANCE, "MaxAngleChange", 10.0f, RangesKt.rangeTo(1.0f, 180.0f), null, Aimbot::maxAngleChange_delegate$lambda$1, 8, null);
        inViewMaxAngleChange$delegate = Configurable.float$default(INSTANCE, "InViewMaxAngleChange", 35.0f, RangesKt.rangeTo(1.0f, 180.0f), null, Aimbot::inViewMaxAngleChange_delegate$lambda$2, 8, null);
        generateSpotBasedOnDistance$delegate = INSTANCE.boolean("GenerateSpotBasedOnDistance", false, Aimbot::generateSpotBasedOnDistance_delegate$lambda$3);
        predictClientMovement$delegate = Configurable.int$default(INSTANCE, "PredictClientMovement", 2, new IntRange(0, 5), null, null, 24, null);
        predictEnemyPosition$delegate = Configurable.float$default(INSTANCE, "PredictEnemyPosition", 1.5f, RangesKt.rangeTo(-1.0f, 2.0f), null, null, 24, null);
        object = new String[]{"Head", "Body", "Feet"};
        highestBodyPointToTargetValue = INSTANCE.choices("HighestBodyPointToTarget", (String[])object, "Head", Aimbot::highestBodyPointToTargetValue$lambda$4).onChange(Aimbot::highestBodyPointToTargetValue$lambda$5);
        object = new String[]{"Head", "Body", "Feet"};
        lowestBodyPointToTargetValue = INSTANCE.choices("LowestBodyPointToTarget", (String[])object, "Feet", Aimbot::lowestBodyPointToTargetValue$lambda$6).onChange(Aimbot::lowestBodyPointToTargetValue$lambda$7);
        horizontalBodySearchRange$delegate = Configurable.floatRange$default(INSTANCE, "HorizontalBodySearchRange", RangesKt.rangeTo(0.0f, 1.0f), RangesKt.rangeTo(0.0f, 1.0f), null, Aimbot::horizontalBodySearchRange_delegate$lambda$8, 8, null);
        minRotationDifference$delegate = Configurable.float$default(INSTANCE, "MinRotationDifference", 0.0f, RangesKt.rangeTo(0.0f, 2.0f), null, Aimbot::minRotationDifference_delegate$lambda$9, 8, null);
        object = new String[]{"OnStart", "Always"};
        minRotationDifferenceResetTiming$delegate = INSTANCE.choices("MinRotationDifferenceResetTiming", (String[])object, "OnStart", Aimbot::minRotationDifferenceResetTiming_delegate$lambda$10);
        fov$delegate = Configurable.float$default(INSTANCE, "FOV", 180.0f, RangesKt.rangeTo(1.0f, 180.0f), null, null, 24, null);
        lock$delegate = INSTANCE.boolean("Lock", true, Aimbot::lock_delegate$lambda$11);
        onClick$delegate = INSTANCE.boolean("OnClick", false, Aimbot::onClick_delegate$lambda$12);
        jitter$delegate = Configurable.boolean$default(INSTANCE, "Jitter", false, null, 4, null);
        yawJitterMultiplier$delegate = Configurable.float$default(INSTANCE, "JitterYawMultiplier", 1.0f, RangesKt.rangeTo(0.1f, 2.5f), null, null, 24, null);
        pitchJitterMultiplier$delegate = Configurable.float$default(INSTANCE, "JitterPitchMultiplier", 1.0f, RangesKt.rangeTo(0.1f, 2.5f), null, null, 24, null);
        center$delegate = Configurable.boolean$default(INSTANCE, "Center", false, null, 4, null);
        headLock$delegate = INSTANCE.boolean("Headlock", false, Aimbot::headLock_delegate$lambda$13);
        headLockBlockHeight$delegate = Configurable.float$default(INSTANCE, "HeadBlockHeight", -1.0f, RangesKt.rangeTo(-2.0f, 0.0f), null, Aimbot::headLockBlockHeight_delegate$lambda$14, 8, null);
        breakBlocks$delegate = Configurable.boolean$default(INSTANCE, "BreakBlocks", true, null, 4, null);
        clickTimer = new MSTimer();
        object = INSTANCE;
        Function1<MotionEvent, Unit> action$iv = Aimbot::onMotion$lambda$19;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
    }
}

