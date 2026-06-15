/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/NoSlowBreak;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "air", "", "getAir", "()Z", "air$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "water", "getWater", "water$delegate", "Avocado"})
public final class NoSlowBreak
extends Module {
    @NotNull
    public static final NoSlowBreak INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue air$delegate;
    @NotNull
    private static final BoolValue water$delegate;

    private NoSlowBreak() {
        super("NoSlowBreak", Category.WORLD, 0, false, null, null, false, false, false, false, 892, null);
    }

    public final boolean getAir() {
        return (Boolean)air$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getWater() {
        return (Boolean)water$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NoSlowBreak.class, "air", "getAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoSlowBreak.class, "water", "getWater()Z", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new NoSlowBreak();
        air$delegate = Configurable.boolean$default(INSTANCE, "Air", true, null, 4, null);
        water$delegate = Configurable.boolean$default(INSTANCE, "Water", false, null, 4, null);
    }
}

