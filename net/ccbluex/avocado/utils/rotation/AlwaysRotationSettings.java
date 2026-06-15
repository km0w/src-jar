/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.rotation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0006X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/rotation/AlwaysRotationSettings;", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "owner", "Lnet/ccbluex/avocado/features/module/Module;", "generalApply", "Lkotlin/Function0;", "", "<init>", "(Lnet/ccbluex/avocado/features/module/Module;Lkotlin/jvm/functions/Function0;)V", "rotationsValue", "Lnet/ccbluex/avocado/config/BoolValue;", "getRotationsValue", "()Lnet/ccbluex/avocado/config/BoolValue;", "rotationsActive", "getRotationsActive", "()Z", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRotationSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotationSettings.kt\nnet/ccbluex/avocado/utils/rotation/AlwaysRotationSettings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class AlwaysRotationSettings
extends RotationSettings {
    @NotNull
    private final BoolValue rotationsValue;
    private final boolean rotationsActive;

    /*
     * WARNING - void declaration
     */
    public AlwaysRotationSettings(@NotNull Module owner, @NotNull Function0<Boolean> generalApply) {
        void $this$rotationsValue_u24lambda_u241;
        BoolValue boolValue;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(generalApply, "generalApply");
        super(owner, null, generalApply, 2, null);
        BoolValue boolValue2 = boolValue = super.getRotationsValue();
        AlwaysRotationSettings alwaysRotationSettings = this;
        boolean bl = false;
        $this$rotationsValue_u24lambda_u241.excludeWithState(true);
        alwaysRotationSettings.rotationsValue = boolValue;
        this.rotationsActive = true;
    }

    public /* synthetic */ AlwaysRotationSettings(Module module, Function0 function0, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            function0 = AlwaysRotationSettings::_init_$lambda$0;
        }
        this(module, function0);
    }

    @Override
    @NotNull
    public BoolValue getRotationsValue() {
        return this.rotationsValue;
    }

    @Override
    public boolean getRotationsActive() {
        return this.rotationsActive;
    }

    private static final boolean _init_$lambda$0() {
        return true;
    }
}

