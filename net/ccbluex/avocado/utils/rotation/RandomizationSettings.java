/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.rotation;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ&\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b\"\u0010\u0015R!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u0017\u001a\u0004\b%\u0010\u0015R\u0014\u0010'\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b*\u0010(\u00a8\u00065"}, d2={"Lnet/ccbluex/avocado/utils/rotation/RandomizationSettings;", "Lnet/ccbluex/avocado/config/Configurable;", "owner", "Lnet/ccbluex/avocado/features/module/Module;", "generalApply", "Lkotlin/Function0;", "", "<init>", "(Lnet/ccbluex/avocado/features/module/Module;Lkotlin/jvm/functions/Function0;)V", "getGeneralApply", "()Lkotlin/jvm/functions/Function0;", "randomizationPattern", "", "getRandomizationPattern", "()Ljava/lang/String;", "randomizationPattern$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "yawRandomizationChance", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "getYawRandomizationChance", "()Lkotlin/ranges/ClosedFloatingPointRange;", "yawRandomizationChance$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "yawRandomizationRange", "getYawRandomizationRange", "yawRandomizationRange$delegate", "yawSpeedIncreaseMultiplier", "Lkotlin/ranges/IntRange;", "getYawSpeedIncreaseMultiplier", "()Lkotlin/ranges/IntRange;", "yawSpeedIncreaseMultiplier$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "pitchRandomizationChance", "getPitchRandomizationChance", "pitchRandomizationChance$delegate", "pitchRandomizationRange", "getPitchRandomizationRange", "pitchRandomizationRange$delegate", "isZizZagActive", "()Z", "randomizationChosen", "getRandomizationChosen", "processNextSpot", "", "box", "Lnet/minecraft/util/AxisAlignedBB;", "rotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "eyes", "Lnet/minecraft/util/Vec3;", "range", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRandomizationSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RandomizationSettings.kt\nnet/ccbluex/avocado/utils/rotation/RandomizationSettings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class RandomizationSettings
extends Configurable {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final Function0<Boolean> generalApply;
    @NotNull
    private final ListValue randomizationPattern$delegate;
    @NotNull
    private final FloatRangeValue yawRandomizationChance$delegate;
    @NotNull
    private final FloatRangeValue yawRandomizationRange$delegate;
    @NotNull
    private final IntRangeValue yawSpeedIncreaseMultiplier$delegate;
    @NotNull
    private final FloatRangeValue pitchRandomizationChance$delegate;
    @NotNull
    private final FloatRangeValue pitchRandomizationRange$delegate;

    public RandomizationSettings(@NotNull Module owner, @NotNull Function0<Boolean> generalApply) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(generalApply, "generalApply");
        super("Randomization");
        this.generalApply = generalApply;
        String[] stringArray = new String[]{"None", "Zig-Zag", "LazyFlick"};
        this.randomizationPattern$delegate = this.choices("RandomizationPattern", stringArray, "None", () -> RandomizationSettings.randomizationPattern_delegate$lambda$1(this));
        this.yawRandomizationChance$delegate = Configurable.floatRange$default(this, "YawRandomizationChance", RangesKt.rangeTo(0.8f, 1.0f), RangesKt.rangeTo(0.0f, 1.0f), null, () -> RandomizationSettings.yawRandomizationChance_delegate$lambda$2(this), 8, null);
        this.yawRandomizationRange$delegate = Configurable.floatRange$default(this, "YawRandomizationRange", RangesKt.rangeTo(5.0f, 10.0f), RangesKt.rangeTo(0.0f, 30.0f), null, () -> RandomizationSettings.yawRandomizationRange_delegate$lambda$3(this), 8, null);
        this.yawSpeedIncreaseMultiplier$delegate = this.intRange("YawSpeedIncreaseMultiplier", new IntRange(50, 120), new IntRange(0, 500), "%", () -> RandomizationSettings.yawSpeedIncreaseMultiplier_delegate$lambda$4(this));
        this.pitchRandomizationChance$delegate = Configurable.floatRange$default(this, "PitchRandomizationChance", RangesKt.rangeTo(0.8f, 1.0f), RangesKt.rangeTo(0.0f, 1.0f), null, () -> RandomizationSettings.pitchRandomizationChance_delegate$lambda$5(this), 8, null);
        this.pitchRandomizationRange$delegate = Configurable.floatRange$default(this, "PitchRandomizationRange", RangesKt.rangeTo(5.0f, 10.0f), RangesKt.rangeTo(0.0f, 30.0f), null, () -> RandomizationSettings.pitchRandomizationRange_delegate$lambda$6(this), 8, null);
        owner.addValues((Collection)this.getValues());
    }

    public /* synthetic */ RandomizationSettings(Module module, Function0 function0, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            function0 = RandomizationSettings::_init_$lambda$0;
        }
        this(module, function0);
    }

    @NotNull
    public final Function0<Boolean> getGeneralApply() {
        return this.generalApply;
    }

    private final String getRandomizationPattern() {
        return (String)this.randomizationPattern$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final ClosedFloatingPointRange<Float> getYawRandomizationChance() {
        return (ClosedFloatingPointRange)this.yawRandomizationChance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final ClosedFloatingPointRange<Float> getYawRandomizationRange() {
        return (ClosedFloatingPointRange)this.yawRandomizationRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final IntRange getYawSpeedIncreaseMultiplier() {
        return (IntRange)this.yawSpeedIncreaseMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final ClosedFloatingPointRange<Float> getPitchRandomizationChance() {
        return (ClosedFloatingPointRange)this.pitchRandomizationChance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final ClosedFloatingPointRange<Float> getPitchRandomizationRange() {
        return (ClosedFloatingPointRange)this.pitchRandomizationRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5]);
    }

    private final boolean isZizZagActive() {
        return Intrinsics.areEqual(this.getRandomizationPattern(), "Zig-Zag");
    }

    public final boolean getRandomizationChosen() {
        return !Intrinsics.areEqual(this.getRandomizationPattern(), "None") && this.generalApply.invoke() != false;
    }

    public final void processNextSpot(@NotNull AxisAlignedBB box, @NotNull Rotation rotation, @NotNull Vec3 eyes, double range) {
        block6: {
            float pitchIncrease;
            float yawIncrease;
            block5: {
                float yawSign;
                Intrinsics.checkNotNullParameter(box, "box");
                Intrinsics.checkNotNullParameter(rotation, "rotation");
                Intrinsics.checkNotNullParameter(eyes, "eyes");
                MovingObjectPosition intercept = box.calculateIntercept(eyes, MathExtensionsKt.plus(eyes, MathExtensionsKt.times(RotationUtils.INSTANCE.getVectorForRotation((Rotation)CollectionsKt.random((Collection)RotationUtils.INSTANCE.getLastRotations(), Random.Default)), range)));
                Float f = Float.valueOf(Math.signum(RotationUtils.INSTANCE.angleDifference(rotation.getPitch(), RotationUtils.INSTANCE.getLastRotations().get(2).getPitch())));
                float it = ((Number)f).floatValue();
                boolean $i$a$-takeIf-RandomizationSettings$processNextSpot$pitchMovement$22 = false;
                Float f2 = !(it == 0.0f) ? f : null;
                float pitchMovement = f2 != null ? f2.floatValue() : (float)RangesKt.random(new IntRange(-1, 1), (Random)Random.Default);
                float yawMovement = RotationUtils.INSTANCE.angleDifference(rotation.getYaw(), RotationUtils.INSTANCE.getLastRotations().get(2).getYaw());
                Float[] $i$a$-takeIf-RandomizationSettings$processNextSpot$pitchMovement$22 = Float.valueOf(Math.signum(yawMovement));
                float it2 = ((Number)$i$a$-takeIf-RandomizationSettings$processNextSpot$pitchMovement$22).floatValue();
                boolean bl = false;
                Object object = !(it2 == 0.0f) ? $i$a$-takeIf-RandomizationSettings$processNextSpot$pitchMovement$22 : null;
                if (object != null) {
                    v2 = object.floatValue();
                } else {
                    $i$a$-takeIf-RandomizationSettings$processNextSpot$pitchMovement$22 = new Float[]{Float.valueOf(-1.0f), Float.valueOf(1.0f)};
                    v2 = yawSign = ((Number)ArraysKt.random($i$a$-takeIf-RandomizationSettings$processNextSpot$pitchMovement$22, (Random)Random.Default)).floatValue();
                }
                float f3 = Math.random() > (double)MathExtensionsKt.random(this.getYawRandomizationChance()) ? (!this.isZizZagActive() ? (float)RangesKt.random(this.getYawSpeedIncreaseMultiplier(), (Random)Random.Default) / 100.0f * yawMovement : MathExtensionsKt.random(this.getYawRandomizationRange()) * yawSign) : (yawIncrease = 0.0f);
                float f4 = Math.random() > (double)MathExtensionsKt.random(this.getPitchRandomizationChance()) ? (!this.isZizZagActive() ? MathExtensionsKt.random(this.getPitchRandomizationRange()) + pitchMovement : MathExtensionsKt.random(this.getPitchRandomizationRange()) * pitchMovement) : (pitchIncrease = 0.0f);
                if (this.isZizZagActive()) break block5;
                MovingObjectPosition movingObjectPosition = intercept;
                if ((movingObjectPosition != null ? movingObjectPosition.hitVec : null) != null) break block6;
            }
            rotation.setYaw(rotation.getYaw() + yawIncrease);
            rotation.setPitch(rotation.getPitch() + pitchIncrease);
            Rotation.fixedSensitivity$default(rotation, 0.0f, 1, null);
        }
    }

    private static final boolean _init_$lambda$0() {
        return true;
    }

    private static final boolean randomizationPattern_delegate$lambda$1(RandomizationSettings this$0) {
        return this$0.generalApply.invoke();
    }

    private static final boolean yawRandomizationChance_delegate$lambda$2(RandomizationSettings this$0) {
        return this$0.getRandomizationChosen();
    }

    private static final boolean yawRandomizationRange_delegate$lambda$3(RandomizationSettings this$0) {
        return this$0.isZizZagActive() && this$0.getRandomizationChosen() && !(((Number)this$0.getYawRandomizationChance().getStart()).floatValue() == 1.0f);
    }

    private static final boolean yawSpeedIncreaseMultiplier_delegate$lambda$4(RandomizationSettings this$0) {
        return !this$0.isZizZagActive() && this$0.getRandomizationChosen() && !(((Number)this$0.getYawRandomizationChance().getStart()).floatValue() == 1.0f);
    }

    private static final boolean pitchRandomizationChance_delegate$lambda$5(RandomizationSettings this$0) {
        return this$0.getRandomizationChosen();
    }

    private static final boolean pitchRandomizationRange_delegate$lambda$6(RandomizationSettings this$0) {
        return this$0.getRandomizationChosen() && !(((Number)this$0.getPitchRandomizationChance().getStart()).floatValue() == 1.0f);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RandomizationSettings.class, "randomizationPattern", "getRandomizationPattern()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(RandomizationSettings.class, "yawRandomizationChance", "getYawRandomizationChance()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(RandomizationSettings.class, "yawRandomizationRange", "getYawRandomizationRange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(RandomizationSettings.class, "yawSpeedIncreaseMultiplier", "getYawSpeedIncreaseMultiplier()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(RandomizationSettings.class, "pitchRandomizationChance", "getPitchRandomizationChance()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(RandomizationSettings.class, "pitchRandomizationRange", "getPitchRandomizationRange()Lkotlin/ranges/ClosedFloatingPointRange;", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

