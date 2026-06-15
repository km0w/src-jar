/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.rotation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0016\u001a\u00020\b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/avocado/utils/rotation/RotationSettingsWithRotationModes;", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "owner", "Lnet/ccbluex/avocado/features/module/Module;", "listValue", "Lnet/ccbluex/avocado/config/ListValue;", "strafeModes", "", "", "generalApply", "Lkotlin/Function0;", "", "<init>", "(Lnet/ccbluex/avocado/features/module/Module;Lnet/ccbluex/avocado/config/ListValue;[Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "rotationsValue", "Lnet/ccbluex/avocado/config/BoolValue;", "getRotationsValue", "()Lnet/ccbluex/avocado/config/BoolValue;", "rotationModeValue", "Lnet/ccbluex/avocado/config/Value;", "getRotationModeValue", "()Lnet/ccbluex/avocado/config/Value;", "rotationMode", "getRotationMode", "()Ljava/lang/String;", "rotationMode$delegate", "Lnet/ccbluex/avocado/config/Value;", "rotationsActive", "getRotationsActive", "()Z", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRotationSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotationSettings.kt\nnet/ccbluex/avocado/utils/rotation/RotationSettingsWithRotationModes\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class RotationSettingsWithRotationModes
extends RotationSettings {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final BoolValue rotationsValue;
    @NotNull
    private final Value<String> rotationModeValue;
    @NotNull
    private final Value rotationMode$delegate;

    /*
     * WARNING - void declaration
     */
    public RotationSettingsWithRotationModes(@NotNull Module owner, @NotNull ListValue listValue, @NotNull String[] strafeModes, @NotNull Function0<Boolean> generalApply) {
        void $this$rotationsValue_u24lambda_u241;
        BoolValue boolValue;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(listValue, "listValue");
        Intrinsics.checkNotNullParameter(strafeModes, "strafeModes");
        Intrinsics.checkNotNullParameter(generalApply, "generalApply");
        super(owner, strafeModes, generalApply);
        BoolValue boolValue2 = boolValue = super.getRotationsValue();
        RotationSettingsWithRotationModes rotationSettingsWithRotationModes = this;
        boolean bl = false;
        Value.excludeWithState$default((Value)$this$rotationsValue_u24lambda_u241, null, 1, null);
        rotationSettingsWithRotationModes.rotationsValue = boolValue;
        this.rotationModeValue = listValue.setSupport(arg_0 -> RotationSettingsWithRotationModes.rotationModeValue$lambda$2(generalApply, arg_0));
        this.rotationMode$delegate = this.unaryPlus(this.rotationModeValue);
    }

    public /* synthetic */ RotationSettingsWithRotationModes(Module module, ListValue listValue, String[] stringArray, Function0 function0, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            String[] stringArray2 = new String[]{"Off", "Strict", "Silent"};
            stringArray = stringArray2;
        }
        if ((n & 8) != 0) {
            function0 = RotationSettingsWithRotationModes::_init_$lambda$0;
        }
        this(module, listValue, stringArray, function0);
    }

    @Override
    @NotNull
    public BoolValue getRotationsValue() {
        return this.rotationsValue;
    }

    @NotNull
    public final Value<String> getRotationModeValue() {
        return this.rotationModeValue;
    }

    @NotNull
    public final String getRotationMode() {
        return (String)this.rotationMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @Override
    public boolean getRotationsActive() {
        return !Intrinsics.areEqual(this.getRotationMode(), "Off");
    }

    private static final boolean _init_$lambda$0() {
        return true;
    }

    private static final boolean rotationModeValue$lambda$2(Function0 $generalApply, boolean it) {
        return (Boolean)$generalApply.invoke();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotationSettingsWithRotationModes.class, "rotationMode", "getRotationMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

