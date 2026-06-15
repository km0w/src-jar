/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\r\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/FastPlace;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "speed", "", "getSpeed", "()I", "speed$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "onlyBlocks", "", "getOnlyBlocks", "()Z", "onlyBlocks$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "facingBlocks", "getFacingBlocks", "facingBlocks$delegate", "Avocado"})
public final class FastPlace
extends Module {
    @NotNull
    public static final FastPlace INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue speed$delegate;
    @NotNull
    private static final BoolValue onlyBlocks$delegate;
    @NotNull
    private static final BoolValue facingBlocks$delegate;

    private FastPlace() {
        super("FastPlace", Category.WORLD, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final int getSpeed() {
        return ((Number)speed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    public final boolean getOnlyBlocks() {
        return (Boolean)onlyBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final boolean getFacingBlocks() {
        return (Boolean)facingBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FastPlace.class, "speed", "getSpeed()I", 0)), Reflection.property1(new PropertyReference1Impl(FastPlace.class, "onlyBlocks", "getOnlyBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(FastPlace.class, "facingBlocks", "getFacingBlocks()Z", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new FastPlace();
        speed$delegate = Configurable.int$default(INSTANCE, "Speed", 0, new IntRange(0, 4), null, null, 24, null);
        onlyBlocks$delegate = Configurable.boolean$default(INSTANCE, "OnlyBlocks", true, null, 4, null);
        facingBlocks$delegate = Configurable.boolean$default(INSTANCE, "OnlyWhenFacingBlocks", true, null, 4, null);
    }
}

