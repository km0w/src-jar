/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\r\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/KeepSprint;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "motionAfterAttackOnGround", "", "getMotionAfterAttackOnGround", "()F", "motionAfterAttackOnGround$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "motionAfterAttackInAir", "getMotionAfterAttackInAir", "motionAfterAttackInAir$delegate", "motionAfterAttack", "getMotionAfterAttack", "Avocado"})
public final class KeepSprint
extends Module {
    @NotNull
    public static final KeepSprint INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue motionAfterAttackOnGround$delegate;
    @NotNull
    private static final FloatValue motionAfterAttackInAir$delegate;

    private KeepSprint() {
        super("KeepSprint", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final float getMotionAfterAttackOnGround() {
        return ((Number)motionAfterAttackOnGround$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    public final float getMotionAfterAttackInAir() {
        return ((Number)motionAfterAttackInAir$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    public final float getMotionAfterAttack() {
        return this.getMc().thePlayer.onGround ? this.getMotionAfterAttackOnGround() : this.getMotionAfterAttackInAir();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(KeepSprint.class, "motionAfterAttackOnGround", "getMotionAfterAttackOnGround()F", 0)), Reflection.property1(new PropertyReference1Impl(KeepSprint.class, "motionAfterAttackInAir", "getMotionAfterAttackInAir()F", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new KeepSprint();
        motionAfterAttackOnGround$delegate = Configurable.float$default(INSTANCE, "MotionAfterAttackOnGround", 0.6f, RangesKt.rangeTo(0.0f, 1.0f), null, null, 24, null);
        motionAfterAttackInAir$delegate = Configurable.float$default(INSTANCE, "MotionAfterAttackInAir", 0.6f, RangesKt.rangeTo(0.0f, 1.0f), null, null, 24, null);
    }
}

