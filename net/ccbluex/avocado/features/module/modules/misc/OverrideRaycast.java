/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u0005R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/OverrideRaycast;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "alwaysActive", "", "getAlwaysActive", "()Z", "alwaysActive$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "shouldOverride", "Avocado"})
public final class OverrideRaycast
extends Module {
    @NotNull
    public static final OverrideRaycast INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue alwaysActive$delegate;

    private OverrideRaycast() {
        super("OverrideRaycast", Category.MISC, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final boolean getAlwaysActive() {
        return (Boolean)alwaysActive$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean shouldOverride() {
        return this.handleEvents() || this.getAlwaysActive();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(OverrideRaycast.class, "alwaysActive", "getAlwaysActive()Z", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new OverrideRaycast();
        alwaysActive$delegate = Configurable.boolean$default(INSTANCE, "AlwaysActive", true, null, 4, null);
    }
}

