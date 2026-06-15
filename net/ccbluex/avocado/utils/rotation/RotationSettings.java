/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.rotation;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0007\u0010\u00a5\u0001\u001a\u00020\u0000J\u0011\u0010\u00a6\u0001\u001a\u00030\u00a7\u00012\u0007\u0010\u00a8\u0001\u001a\u00020MJ\b\u0010\u00a9\u0001\u001a\u00030\u00a7\u0001J\u0007\u0010\u00aa\u0001\u001a\u00020\tR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010R\u0014\u0010'\u001a\u00020\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0014\u0010)\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0010R\u0014\u0010+\u001a\u00020,X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020,X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u0014\u00101\u001a\u00020\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0014\u00103\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0010R\u0014\u00105\u001a\u00020,X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010.R\u0014\u00107\u001a\u00020,X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010.R\u0014\u00109\u001a\u00020\u0016X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0018R\u0014\u0010;\u001a\u00020\u0016X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0018R\u0014\u0010=\u001a\u00020\u0016X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0018R\u0014\u0010?\u001a\u00020\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010$R\u001b\u0010A\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bB\u0010CR\u001b\u0010F\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010E\u001a\u0004\bG\u0010CR\u001b\u0010I\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010E\u001a\u0004\bJ\u0010CR\u001b\u0010L\u001a\u00020M8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bN\u0010OR\u001b\u0010R\u001a\u00020S8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bT\u0010UR\u001b\u0010X\u001a\u00020Y8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\bZ\u0010[R\u001b\u0010^\u001a\u00020\u00068FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\ba\u0010b\u001a\u0004\b_\u0010`R\u001b\u0010c\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\be\u0010E\u001a\u0004\bd\u0010CR\u001b\u0010f\u001a\u00020S8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bh\u0010W\u001a\u0004\bg\u0010UR\u001b\u0010i\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bk\u0010E\u001a\u0004\bj\u0010CR!\u0010l\u001a\b\u0012\u0004\u0012\u00020M0m8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bp\u0010q\u001a\u0004\bn\u0010oR!\u0010r\u001a\b\u0012\u0004\u0012\u00020M0m8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bt\u0010q\u001a\u0004\bs\u0010oR\u001b\u0010u\u001a\u00020M8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bw\u0010Q\u001a\u0004\bv\u0010OR\u001b\u0010x\u001a\u00020M8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bz\u0010Q\u001a\u0004\by\u0010OR\u001b\u0010{\u001a\u00020\u00068FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b}\u0010b\u001a\u0004\b|\u0010`R\u001c\u0010~\u001a\u00020\u00068FX\u0086\u0084\u0002\u00a2\u0006\r\n\u0005\b\u0080\u0001\u0010b\u001a\u0004\b\u007f\u0010`R\u001e\u0010\u0081\u0001\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0083\u0001\u0010E\u001a\u0005\b\u0082\u0001\u0010CR$\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020M0m8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0086\u0001\u0010q\u001a\u0005\b\u0085\u0001\u0010oR$\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020M0m8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0089\u0001\u0010q\u001a\u0005\b\u0088\u0001\u0010oR\u001e\u0010\u008a\u0001\u001a\u00020M8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008c\u0001\u0010Q\u001a\u0005\b\u008b\u0001\u0010OR\u001e\u0010\u008d\u0001\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u008e\u0001\u0010C\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001e\u0010\u0091\u0001\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u0092\u0001\u0010C\"\u0006\b\u0093\u0001\u0010\u0090\u0001R\u001e\u0010\u0094\u0001\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u0095\u0001\u0010C\"\u0006\b\u0096\u0001\u0010\u0090\u0001R\u001e\u0010\u0097\u0001\u001a\u00020MX\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u0098\u0001\u0010O\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001e\u0010\u009b\u0001\u001a\u00020SX\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u009c\u0001\u0010U\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u009f\u0001\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00a0\u0001\u0010CR\u0013\u0010\u00a1\u0001\u001a\u00020M8F\u00a2\u0006\u0007\u001a\u0005\b\u00a2\u0001\u0010OR\u0013\u0010\u00a3\u0001\u001a\u00020M8F\u00a2\u0006\u0007\u001a\u0005\b\u00a4\u0001\u0010O\u00a8\u0006\u00ab\u0001"}, d2={"Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "Lnet/ccbluex/avocado/config/Configurable;", "owner", "Lnet/ccbluex/avocado/features/module/Module;", "strafeModes", "", "", "generalApply", "Lkotlin/Function0;", "", "<init>", "(Lnet/ccbluex/avocado/features/module/Module;[Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "[Ljava/lang/String;", "rotationsValue", "Lnet/ccbluex/avocado/config/BoolValue;", "getRotationsValue", "()Lnet/ccbluex/avocado/config/BoolValue;", "applyServerSideValue", "getApplyServerSideValue", "simulateShortStopValue", "getSimulateShortStopValue", "rotationDiffBuildUpToStopValue", "Lnet/ccbluex/avocado/config/FloatValue;", "getRotationDiffBuildUpToStopValue", "()Lnet/ccbluex/avocado/config/FloatValue;", "maxThresholdAttemptsToStopValue", "Lnet/ccbluex/avocado/config/IntValue;", "getMaxThresholdAttemptsToStopValue", "()Lnet/ccbluex/avocado/config/IntValue;", "shortStopDurationValue", "Lnet/ccbluex/avocado/config/IntRangeValue;", "getShortStopDurationValue", "()Lnet/ccbluex/avocado/config/IntRangeValue;", "strafeValue", "Lnet/ccbluex/avocado/config/ListValue;", "getStrafeValue", "()Lnet/ccbluex/avocado/config/ListValue;", "keepRotationValue", "getKeepRotationValue", "resetTicksValue", "getResetTicksValue", "legitimizeValue", "getLegitimizeValue", "horizontalAngleChangeValue", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "getHorizontalAngleChangeValue", "()Lnet/ccbluex/avocado/config/FloatRangeValue;", "verticalAngleChangeValue", "getVerticalAngleChangeValue", "smoothModeValue", "getSmoothModeValue", "accelValue", "getAccelValue", "yawAccelFactorValue", "getYawAccelFactorValue", "pitchAccelFactorValue", "getPitchAccelFactorValue", "extraSmoothingFactorValue", "getExtraSmoothingFactorValue", "angleResetDifferenceValue", "getAngleResetDifferenceValue", "minRotationDifferenceValue", "getMinRotationDifferenceValue", "minRotationDifferenceResetTimingValue", "getMinRotationDifferenceResetTimingValue", "rotations", "getRotations", "()Z", "rotations$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "applyServerSide", "getApplyServerSide", "applyServerSide$delegate", "simulateShortStop", "getSimulateShortStop", "simulateShortStop$delegate", "rotationDiffBuildUpToStop", "", "getRotationDiffBuildUpToStop", "()F", "rotationDiffBuildUpToStop$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "maxThresholdAttemptsToStop", "", "getMaxThresholdAttemptsToStop", "()I", "maxThresholdAttemptsToStop$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "shortStopDuration", "Lkotlin/ranges/IntRange;", "getShortStopDuration", "()Lkotlin/ranges/IntRange;", "shortStopDuration$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "strafe", "getStrafe", "()Ljava/lang/String;", "strafe$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "keepRotation", "getKeepRotation", "keepRotation$delegate", "resetTicks", "getResetTicks", "resetTicks$delegate", "legitimize", "getLegitimize", "legitimize$delegate", "horizontalAngleChange", "Lkotlin/ranges/ClosedFloatingPointRange;", "getHorizontalAngleChange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "horizontalAngleChange$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "verticalAngleChange", "getVerticalAngleChange", "verticalAngleChange$delegate", "angleResetDifference", "getAngleResetDifference", "angleResetDifference$delegate", "minRotationDifference", "getMinRotationDifference", "minRotationDifference$delegate", "minRotationDifferenceResetTiming", "getMinRotationDifferenceResetTiming", "minRotationDifferenceResetTiming$delegate", "smoothMode", "getSmoothMode", "smoothMode$delegate", "accel", "getAccel", "accel$delegate", "yawAccelFactor", "getYawAccelFactor", "yawAccelFactor$delegate", "pitchAccelFactor", "getPitchAccelFactor", "pitchAccelFactor$delegate", "extraSmoothingFactor", "getExtraSmoothingFactor", "extraSmoothingFactor$delegate", "prioritizeRequest", "getPrioritizeRequest", "setPrioritizeRequest", "(Z)V", "immediate", "getImmediate", "setImmediate", "instant", "getInstant", "setInstant", "rotDiffBuildUp", "getRotDiffBuildUp", "setRotDiffBuildUp", "(F)V", "maxThresholdReachAttempts", "getMaxThresholdReachAttempts", "setMaxThresholdReachAttempts", "(I)V", "rotationsActive", "getRotationsActive", "horizontalSpeed", "getHorizontalSpeed", "verticalSpeed", "getVerticalSpeed", "withoutKeepRotation", "updateSimulateShortStopData", "", "diff", "resetSimulateShortStopData", "shouldPerformShortStop", "Avocado"})
public class RotationSettings
extends Configurable {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final String[] strafeModes;
    @NotNull
    private final BoolValue rotationsValue;
    @NotNull
    private final BoolValue applyServerSideValue;
    @NotNull
    private final BoolValue simulateShortStopValue;
    @NotNull
    private final FloatValue rotationDiffBuildUpToStopValue;
    @NotNull
    private final IntValue maxThresholdAttemptsToStopValue;
    @NotNull
    private final IntRangeValue shortStopDurationValue;
    @NotNull
    private final ListValue strafeValue;
    @NotNull
    private final BoolValue keepRotationValue;
    @NotNull
    private final IntValue resetTicksValue;
    @NotNull
    private final BoolValue legitimizeValue;
    @NotNull
    private final FloatRangeValue horizontalAngleChangeValue;
    @NotNull
    private final FloatRangeValue verticalAngleChangeValue;
    @NotNull
    private final ListValue smoothModeValue;
    @NotNull
    private final BoolValue accelValue;
    @NotNull
    private final FloatRangeValue yawAccelFactorValue;
    @NotNull
    private final FloatRangeValue pitchAccelFactorValue;
    @NotNull
    private final FloatValue extraSmoothingFactorValue;
    @NotNull
    private final FloatValue angleResetDifferenceValue;
    @NotNull
    private final FloatValue minRotationDifferenceValue;
    @NotNull
    private final ListValue minRotationDifferenceResetTimingValue;
    @NotNull
    private final BoolValue rotations$delegate;
    @NotNull
    private final BoolValue applyServerSide$delegate;
    @NotNull
    private final BoolValue simulateShortStop$delegate;
    @NotNull
    private final FloatValue rotationDiffBuildUpToStop$delegate;
    @NotNull
    private final IntValue maxThresholdAttemptsToStop$delegate;
    @NotNull
    private final IntRangeValue shortStopDuration$delegate;
    @NotNull
    private final ListValue strafe$delegate;
    @NotNull
    private final BoolValue keepRotation$delegate;
    @NotNull
    private final IntValue resetTicks$delegate;
    @NotNull
    private final BoolValue legitimize$delegate;
    @NotNull
    private final FloatRangeValue horizontalAngleChange$delegate;
    @NotNull
    private final FloatRangeValue verticalAngleChange$delegate;
    @NotNull
    private final FloatValue angleResetDifference$delegate;
    @NotNull
    private final FloatValue minRotationDifference$delegate;
    @NotNull
    private final ListValue minRotationDifferenceResetTiming$delegate;
    @NotNull
    private final ListValue smoothMode$delegate;
    @NotNull
    private final BoolValue accel$delegate;
    @NotNull
    private final FloatRangeValue yawAccelFactor$delegate;
    @NotNull
    private final FloatRangeValue pitchAccelFactor$delegate;
    @NotNull
    private final FloatValue extraSmoothingFactor$delegate;
    private boolean prioritizeRequest;
    private boolean immediate;
    private boolean instant;
    private float rotDiffBuildUp;
    private int maxThresholdReachAttempts;

    public RotationSettings(@NotNull Module owner, @NotNull String[] strafeModes, @NotNull Function0<Boolean> generalApply) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(strafeModes, "strafeModes");
        Intrinsics.checkNotNullParameter(generalApply, "generalApply");
        super("RotationSettings");
        this.strafeModes = strafeModes;
        this.rotationsValue = this.boolean("Rotations", true, () -> RotationSettings.rotationsValue$lambda$1(generalApply));
        this.applyServerSideValue = this.boolean("ApplyServerSide", true, () -> RotationSettings.applyServerSideValue$lambda$2(this, generalApply));
        this.simulateShortStopValue = this.boolean("SimulateShortStop", false, () -> RotationSettings.simulateShortStopValue$lambda$3(this, generalApply));
        this.rotationDiffBuildUpToStopValue = Configurable.float$default(this, "RotationDiffBuildUpToStop", 180.0f, RangesKt.rangeTo(50.0f, 720.0f), null, () -> RotationSettings.rotationDiffBuildUpToStopValue$lambda$4(this), 8, null);
        this.maxThresholdAttemptsToStopValue = Configurable.int$default(this, "MaxThresholdAttemptsToStop", 1, new IntRange(0, 5), null, () -> RotationSettings.maxThresholdAttemptsToStopValue$lambda$5(this), 8, null);
        this.shortStopDurationValue = Configurable.intRange$default(this, "ShortStopDuration", new IntRange(1, 2), new IntRange(1, 5), null, () -> RotationSettings.shortStopDurationValue$lambda$6(this), 8, null);
        this.strafeValue = this.choices("Strafe", this.strafeModes, ArraysKt.contains(this.strafeModes, "Off") ? "Off" : ArraysKt.first(this.strafeModes), () -> RotationSettings.strafeValue$lambda$7(this, generalApply));
        this.keepRotationValue = this.boolean("KeepRotation", true, () -> RotationSettings.keepRotationValue$lambda$8(this, generalApply));
        this.resetTicksValue = Configurable.int$default(this, "ResetTicks", 1, new IntRange(1, 20), null, () -> RotationSettings.resetTicksValue$lambda$9(this, generalApply), 8, null);
        this.legitimizeValue = this.boolean("Legitimize", false, () -> RotationSettings.legitimizeValue$lambda$10(this, generalApply));
        this.horizontalAngleChangeValue = Configurable.floatRange$default(this, "HorizontalAngleChange", RangesKt.rangeTo(180.0f, 180.0f), RangesKt.rangeTo(1.0f, 180.0f), null, () -> RotationSettings.horizontalAngleChangeValue$lambda$11(this, generalApply), 8, null);
        this.verticalAngleChangeValue = Configurable.floatRange$default(this, "VerticalAngleChange", RangesKt.rangeTo(180.0f, 180.0f), RangesKt.rangeTo(1.0f, 180.0f), null, () -> RotationSettings.verticalAngleChangeValue$lambda$12(this, generalApply), 8, null);
        String[] stringArray = new String[]{"Linear", "Relative"};
        this.smoothModeValue = this.choices("SmoothMode", stringArray, "Linear", () -> RotationSettings.smoothModeValue$lambda$13(this, generalApply));
        this.accelValue = this.boolean("Accel", false, () -> RotationSettings.accelValue$lambda$14(this, generalApply));
        this.yawAccelFactorValue = Configurable.floatRange$default(this, "YawAccelFactor", RangesKt.rangeTo(0.25f, 0.25f), RangesKt.rangeTo(0.01f, 0.9f), null, () -> RotationSettings.yawAccelFactorValue$lambda$15(this, generalApply), 8, null);
        this.pitchAccelFactorValue = Configurable.floatRange$default(this, "PitchAccelFactor", RangesKt.rangeTo(0.25f, 0.25f), RangesKt.rangeTo(0.01f, 0.9f), null, () -> RotationSettings.pitchAccelFactorValue$lambda$16(this, generalApply), 8, null);
        this.extraSmoothingFactorValue = Configurable.float$default(this, "ExtraSmoothingFactor", 1.0f, RangesKt.rangeTo(0.01f, 1.0f), null, () -> RotationSettings.extraSmoothingFactorValue$lambda$17(this, generalApply), 8, null);
        this.angleResetDifferenceValue = Configurable.float$default(this, "AngleResetDifference", MathExtensionsKt.withGCD(5.0f), RangesKt.rangeTo(0.0f, 180.0f), null, () -> RotationSettings.angleResetDifferenceValue$lambda$18(this, generalApply), 8, null);
        this.minRotationDifferenceValue = Configurable.float$default(this, "MinRotationDifference", 2.0f, RangesKt.rangeTo(0.0f, 4.0f), null, () -> RotationSettings.minRotationDifferenceValue$lambda$19(this, generalApply), 8, null);
        stringArray = new String[]{"OnStart", "OnSlowDown", "Always"};
        this.minRotationDifferenceResetTimingValue = this.choices("MinRotationDifferenceResetTiming", stringArray, "OnStart", () -> RotationSettings.minRotationDifferenceResetTimingValue$lambda$20(this, generalApply));
        this.rotations$delegate = this.getRotationsValue();
        this.applyServerSide$delegate = this.getApplyServerSideValue();
        this.simulateShortStop$delegate = this.getSimulateShortStopValue();
        this.rotationDiffBuildUpToStop$delegate = this.getRotationDiffBuildUpToStopValue();
        this.maxThresholdAttemptsToStop$delegate = this.getMaxThresholdAttemptsToStopValue();
        this.shortStopDuration$delegate = this.getShortStopDurationValue();
        this.strafe$delegate = this.getStrafeValue();
        this.keepRotation$delegate = this.getKeepRotationValue();
        this.resetTicks$delegate = this.getResetTicksValue();
        this.legitimize$delegate = this.getLegitimizeValue();
        this.horizontalAngleChange$delegate = this.getHorizontalAngleChangeValue();
        this.verticalAngleChange$delegate = this.getVerticalAngleChangeValue();
        this.angleResetDifference$delegate = this.getAngleResetDifferenceValue();
        this.minRotationDifference$delegate = this.getMinRotationDifferenceValue();
        this.minRotationDifferenceResetTiming$delegate = this.getMinRotationDifferenceResetTimingValue();
        this.smoothMode$delegate = this.getSmoothModeValue();
        this.accel$delegate = this.getAccelValue();
        this.yawAccelFactor$delegate = this.getYawAccelFactorValue();
        this.pitchAccelFactor$delegate = this.getPitchAccelFactorValue();
        this.extraSmoothingFactor$delegate = this.getExtraSmoothingFactorValue();
        owner.addValues((Collection)this.getValues());
    }

    public /* synthetic */ RotationSettings(Module module, String[] stringArray, Function0 function0, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            String[] stringArray2 = new String[]{"Off", "Strict", "Silent"};
            stringArray = stringArray2;
        }
        if ((n & 4) != 0) {
            function0 = RotationSettings::_init_$lambda$0;
        }
        this(module, stringArray, function0);
    }

    @NotNull
    public BoolValue getRotationsValue() {
        return this.rotationsValue;
    }

    @NotNull
    public BoolValue getApplyServerSideValue() {
        return this.applyServerSideValue;
    }

    @NotNull
    public BoolValue getSimulateShortStopValue() {
        return this.simulateShortStopValue;
    }

    @NotNull
    public FloatValue getRotationDiffBuildUpToStopValue() {
        return this.rotationDiffBuildUpToStopValue;
    }

    @NotNull
    public IntValue getMaxThresholdAttemptsToStopValue() {
        return this.maxThresholdAttemptsToStopValue;
    }

    @NotNull
    public IntRangeValue getShortStopDurationValue() {
        return this.shortStopDurationValue;
    }

    @NotNull
    public ListValue getStrafeValue() {
        return this.strafeValue;
    }

    @NotNull
    public BoolValue getKeepRotationValue() {
        return this.keepRotationValue;
    }

    @NotNull
    public IntValue getResetTicksValue() {
        return this.resetTicksValue;
    }

    @NotNull
    public BoolValue getLegitimizeValue() {
        return this.legitimizeValue;
    }

    @NotNull
    public FloatRangeValue getHorizontalAngleChangeValue() {
        return this.horizontalAngleChangeValue;
    }

    @NotNull
    public FloatRangeValue getVerticalAngleChangeValue() {
        return this.verticalAngleChangeValue;
    }

    @NotNull
    public ListValue getSmoothModeValue() {
        return this.smoothModeValue;
    }

    @NotNull
    public BoolValue getAccelValue() {
        return this.accelValue;
    }

    @NotNull
    public FloatRangeValue getYawAccelFactorValue() {
        return this.yawAccelFactorValue;
    }

    @NotNull
    public FloatRangeValue getPitchAccelFactorValue() {
        return this.pitchAccelFactorValue;
    }

    @NotNull
    public FloatValue getExtraSmoothingFactorValue() {
        return this.extraSmoothingFactorValue;
    }

    @NotNull
    public FloatValue getAngleResetDifferenceValue() {
        return this.angleResetDifferenceValue;
    }

    @NotNull
    public FloatValue getMinRotationDifferenceValue() {
        return this.minRotationDifferenceValue;
    }

    @NotNull
    public ListValue getMinRotationDifferenceResetTimingValue() {
        return this.minRotationDifferenceResetTimingValue;
    }

    public final boolean getRotations() {
        return (Boolean)this.rotations$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getApplyServerSide() {
        return (Boolean)this.applyServerSide$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final boolean getSimulateShortStop() {
        return (Boolean)this.simulateShortStop$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    public final float getRotationDiffBuildUpToStop() {
        return ((Number)this.rotationDiffBuildUpToStop$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    public final int getMaxThresholdAttemptsToStop() {
        return ((Number)this.maxThresholdAttemptsToStop$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    @NotNull
    public final IntRange getShortStopDuration() {
        return (IntRange)this.shortStopDuration$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5]);
    }

    @NotNull
    public final String getStrafe() {
        return (String)this.strafe$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    public final boolean getKeepRotation() {
        return (Boolean)this.keepRotation$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    public final int getResetTicks() {
        return ((Number)this.resetTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).intValue();
    }

    public final boolean getLegitimize() {
        return (Boolean)this.legitimize$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    @NotNull
    public final ClosedFloatingPointRange<Float> getHorizontalAngleChange() {
        return (ClosedFloatingPointRange)this.horizontalAngleChange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10]);
    }

    @NotNull
    public final ClosedFloatingPointRange<Float> getVerticalAngleChange() {
        return (ClosedFloatingPointRange)this.verticalAngleChange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    public final float getAngleResetDifference() {
        return ((Number)this.angleResetDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).floatValue();
    }

    public final float getMinRotationDifference() {
        return ((Number)this.minRotationDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).floatValue();
    }

    @NotNull
    public final String getMinRotationDifferenceResetTiming() {
        return (String)this.minRotationDifferenceResetTiming$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14]);
    }

    @NotNull
    public final String getSmoothMode() {
        return (String)this.smoothMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15]);
    }

    public final boolean getAccel() {
        return (Boolean)this.accel$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[16]);
    }

    @NotNull
    public final ClosedFloatingPointRange<Float> getYawAccelFactor() {
        return (ClosedFloatingPointRange)this.yawAccelFactor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17]);
    }

    @NotNull
    public final ClosedFloatingPointRange<Float> getPitchAccelFactor() {
        return (ClosedFloatingPointRange)this.pitchAccelFactor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18]);
    }

    public final float getExtraSmoothingFactor() {
        return ((Number)this.extraSmoothingFactor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[19])).floatValue();
    }

    public final boolean getPrioritizeRequest() {
        return this.prioritizeRequest;
    }

    public final void setPrioritizeRequest(boolean bl) {
        this.prioritizeRequest = bl;
    }

    public final boolean getImmediate() {
        return this.immediate;
    }

    public final void setImmediate(boolean bl) {
        this.immediate = bl;
    }

    public final boolean getInstant() {
        return this.instant;
    }

    public final void setInstant(boolean bl) {
        this.instant = bl;
    }

    public final float getRotDiffBuildUp() {
        return this.rotDiffBuildUp;
    }

    public final void setRotDiffBuildUp(float f) {
        this.rotDiffBuildUp = f;
    }

    public final int getMaxThresholdReachAttempts() {
        return this.maxThresholdReachAttempts;
    }

    public final void setMaxThresholdReachAttempts(int n) {
        this.maxThresholdReachAttempts = n;
    }

    public boolean getRotationsActive() {
        return this.getRotations();
    }

    public final float getHorizontalSpeed() {
        return MathExtensionsKt.random(this.getHorizontalAngleChange());
    }

    public final float getVerticalSpeed() {
        return MathExtensionsKt.random(this.getVerticalAngleChange());
    }

    @NotNull
    public final RotationSettings withoutKeepRotation() {
        RotationSettings rotationSettings;
        RotationSettings $this$withoutKeepRotation_u24lambda_u2421 = rotationSettings = this;
        boolean bl = false;
        Value.excludeWithState$default($this$withoutKeepRotation_u24lambda_u2421.getKeepRotationValue(), null, 1, null);
        return rotationSettings;
    }

    public final void updateSimulateShortStopData(float diff) {
        this.rotDiffBuildUp += diff;
    }

    public final void resetSimulateShortStopData() {
        this.rotDiffBuildUp = 0.0f;
        this.maxThresholdReachAttempts = 0;
    }

    public final boolean shouldPerformShortStop() {
        if (Math.abs(this.rotDiffBuildUp) < this.getRotationDiffBuildUpToStop() || !this.getSimulateShortStop()) {
            return false;
        }
        if (this.maxThresholdReachAttempts < this.getMaxThresholdAttemptsToStop()) {
            int n = this.maxThresholdReachAttempts;
            this.maxThresholdReachAttempts = n + 1;
            return false;
        }
        return true;
    }

    private static final boolean _init_$lambda$0() {
        return true;
    }

    private static final boolean rotationsValue$lambda$1(Function0 $generalApply) {
        return (Boolean)$generalApply.invoke();
    }

    private static final boolean applyServerSideValue$lambda$2(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean simulateShortStopValue$lambda$3(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean rotationDiffBuildUpToStopValue$lambda$4(RotationSettings this$0) {
        return this$0.getSimulateShortStop();
    }

    private static final boolean maxThresholdAttemptsToStopValue$lambda$5(RotationSettings this$0) {
        return this$0.getSimulateShortStop();
    }

    private static final boolean shortStopDurationValue$lambda$6(RotationSettings this$0) {
        return this$0.getSimulateShortStop();
    }

    private static final boolean strafeValue$lambda$7(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && this$0.getApplyServerSide() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean keepRotationValue$lambda$8(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && this$0.getApplyServerSide() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean resetTicksValue$lambda$9(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && this$0.getApplyServerSide() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean legitimizeValue$lambda$10(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean horizontalAngleChangeValue$lambda$11(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean verticalAngleChangeValue$lambda$12(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean smoothModeValue$lambda$13(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean accelValue$lambda$14(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && !Intrinsics.areEqual(this$0.getSmoothModeValue().get(), "None") && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean yawAccelFactorValue$lambda$15(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && this$0.getAccel() && this$0.getAccelValue().isActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean pitchAccelFactorValue$lambda$16(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && this$0.getAccel() && this$0.getAccelValue().isActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean extraSmoothingFactorValue$lambda$17(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean angleResetDifferenceValue$lambda$18(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && this$0.getApplyServerSide() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean minRotationDifferenceValue$lambda$19(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    private static final boolean minRotationDifferenceResetTimingValue$lambda$20(RotationSettings this$0, Function0 $generalApply) {
        return this$0.getRotationsActive() && (Boolean)$generalApply.invoke() != false;
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "rotations", "getRotations()Z", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "applyServerSide", "getApplyServerSide()Z", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "simulateShortStop", "getSimulateShortStop()Z", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "rotationDiffBuildUpToStop", "getRotationDiffBuildUpToStop()F", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "maxThresholdAttemptsToStop", "getMaxThresholdAttemptsToStop()I", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "shortStopDuration", "getShortStopDuration()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "strafe", "getStrafe()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "keepRotation", "getKeepRotation()Z", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "resetTicks", "getResetTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "legitimize", "getLegitimize()Z", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "horizontalAngleChange", "getHorizontalAngleChange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "verticalAngleChange", "getVerticalAngleChange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "angleResetDifference", "getAngleResetDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "minRotationDifference", "getMinRotationDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "minRotationDifferenceResetTiming", "getMinRotationDifferenceResetTiming()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "smoothMode", "getSmoothMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "accel", "getAccel()Z", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "yawAccelFactor", "getYawAccelFactor()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "pitchAccelFactor", "getPitchAccelFactor()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(RotationSettings.class, "extraSmoothingFactor", "getExtraSmoothingFactor()F", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

