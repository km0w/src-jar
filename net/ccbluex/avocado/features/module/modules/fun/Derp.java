/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.fun;

import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/features/module/modules/fun/Derp;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "headless", "", "getHeadless", "()Z", "headless$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "spinny", "getSpinny", "spinny$delegate", "increment", "", "getIncrement", "()F", "increment$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "onDisable", "", "rotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "getRotation", "()Lnet/ccbluex/avocado/utils/rotation/Rotation;", "Avocado"})
public final class Derp
extends Module {
    @NotNull
    public static final Derp INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue headless$delegate;
    @NotNull
    private static final BoolValue spinny$delegate;
    @NotNull
    private static final FloatValue increment$delegate;

    private Derp() {
        super("Derp", Category.FUN, 0, false, null, null, true, false, false, false, 956, null);
    }

    private final boolean getHeadless() {
        return (Boolean)headless$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getSpinny() {
        return (Boolean)spinny$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final float getIncrement() {
        return ((Number)increment$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    @Override
    public void onDisable() {
        RotationUtils.INSTANCE.syncSpecialModuleRotations();
    }

    @NotNull
    public final Rotation getRotation() {
        Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation == null) {
            rotation = RotationUtils.INSTANCE.getServerRotation();
        }
        Rotation rotationToUse = rotation;
        Rotation rot = new Rotation(rotationToUse.getYaw(), RandomUtils.INSTANCE.nextFloat(-90.0f, 90.0f));
        if (this.getHeadless()) {
            rot.setPitch(180.0f);
        }
        rot.setYaw(rot.getYaw() + (this.getSpinny() ? this.getIncrement() : RandomUtils.INSTANCE.nextFloat(-180.0f, 180.0f)));
        return Rotation.fixedSensitivity$default(rot, 0.0f, 1, null);
    }

    private static final boolean increment_delegate$lambda$0() {
        return INSTANCE.getSpinny();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Derp.class, "headless", "getHeadless()Z", 0)), Reflection.property1(new PropertyReference1Impl(Derp.class, "spinny", "getSpinny()Z", 0)), Reflection.property1(new PropertyReference1Impl(Derp.class, "increment", "getIncrement()F", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new Derp();
        headless$delegate = Configurable.boolean$default(INSTANCE, "Headless", false, null, 4, null);
        spinny$delegate = Configurable.boolean$default(INSTANCE, "Spinny", false, null, 4, null);
        increment$delegate = Configurable.float$default(INSTANCE, "Increment", 1.0f, RangesKt.rangeTo(0.0f, 50.0f), null, Derp::increment_delegate$lambda$0, 8, null);
    }
}

