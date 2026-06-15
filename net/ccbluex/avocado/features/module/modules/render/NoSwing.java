/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/NoSwing;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "serverSide", "", "getServerSide", "()Z", "serverSide$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "Avocado"})
public final class NoSwing
extends Module {
    @NotNull
    public static final NoSwing INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue serverSide$delegate;

    private NoSwing() {
        super("NoSwing", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final boolean getServerSide() {
        return (Boolean)serverSide$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NoSwing.class, "serverSide", "getServerSide()Z", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new NoSwing();
        serverSide$delegate = Configurable.boolean$default(INSTANCE, "ServerSide", true, null, 4, null);
    }
}

