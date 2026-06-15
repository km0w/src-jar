/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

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
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\r\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/ItemPhysics;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "realistic", "", "getRealistic", "()Z", "realistic$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "weight", "", "getWeight", "()F", "weight$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "rotationSpeed", "getRotationSpeed", "rotationSpeed$delegate", "Avocado"})
public final class ItemPhysics
extends Module {
    @NotNull
    public static final ItemPhysics INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue realistic$delegate;
    @NotNull
    private static final FloatValue weight$delegate;
    @NotNull
    private static final FloatValue rotationSpeed$delegate;

    private ItemPhysics() {
        super("ItemPhysics", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final boolean getRealistic() {
        return (Boolean)realistic$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final float getWeight() {
        return ((Number)weight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    public final float getRotationSpeed() {
        return ((Number)rotationSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ItemPhysics.class, "realistic", "getRealistic()Z", 0)), Reflection.property1(new PropertyReference1Impl(ItemPhysics.class, "weight", "getWeight()F", 0)), Reflection.property1(new PropertyReference1Impl(ItemPhysics.class, "rotationSpeed", "getRotationSpeed()F", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new ItemPhysics();
        realistic$delegate = Configurable.boolean$default(INSTANCE, "Realistic", false, null, 4, null);
        weight$delegate = Configurable.float$default(INSTANCE, "Weight", 0.5f, RangesKt.rangeTo(0.1f, 3.0f), null, null, 24, null);
        rotationSpeed$delegate = Configurable.float$default(INSTANCE, "RotationSpeed", 1.0f, RangesKt.rangeTo(0.01f, 3.0f), null, null, 24, null);
    }
}

