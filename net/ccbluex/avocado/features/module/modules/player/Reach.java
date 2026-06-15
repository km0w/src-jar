/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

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

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\r\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/Reach;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "combatReach", "", "getCombatReach", "()F", "combatReach$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "buildReach", "getBuildReach", "buildReach$delegate", "maxRange", "getMaxRange", "Avocado"})
public final class Reach
extends Module {
    @NotNull
    public static final Reach INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue combatReach$delegate;
    @NotNull
    private static final FloatValue buildReach$delegate;

    private Reach() {
        super("Reach", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final float getCombatReach() {
        return ((Number)combatReach$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    public final float getBuildReach() {
        return ((Number)buildReach$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    public final float getMaxRange() {
        return Math.max(this.getCombatReach(), this.getBuildReach());
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reach.class, "combatReach", "getCombatReach()F", 0)), Reflection.property1(new PropertyReference1Impl(Reach.class, "buildReach", "getBuildReach()F", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new Reach();
        combatReach$delegate = Configurable.float$default(INSTANCE, "CombatReach", 3.5f, RangesKt.rangeTo(3.0f, 7.0f), null, null, 24, null);
        buildReach$delegate = Configurable.float$default(INSTANCE, "BuildReach", 5.0f, RangesKt.rangeTo(4.5f, 7.0f), null, null, 24, null);
    }
}

