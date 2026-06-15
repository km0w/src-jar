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

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/SilentHotbarModule;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "keepHighlightedName", "", "getKeepHighlightedName", "()Z", "keepHighlightedName$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "keepHotbarSlot", "getKeepHotbarSlot", "keepHotbarSlot$delegate", "keepItemInHandInFirstPerson", "getKeepItemInHandInFirstPerson", "keepItemInHandInFirstPerson$delegate", "keepItemInHandInThirdPerson", "getKeepItemInHandInThirdPerson", "keepItemInHandInThirdPerson$delegate", "Avocado"})
public final class SilentHotbarModule
extends Module {
    @NotNull
    public static final SilentHotbarModule INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue keepHighlightedName$delegate;
    @NotNull
    private static final BoolValue keepHotbarSlot$delegate;
    @NotNull
    private static final BoolValue keepItemInHandInFirstPerson$delegate;
    @NotNull
    private static final BoolValue keepItemInHandInThirdPerson$delegate;

    private SilentHotbarModule() {
        super("SilentHotbar", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final boolean getKeepHighlightedName() {
        return (Boolean)keepHighlightedName$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getKeepHotbarSlot() {
        return (Boolean)keepHotbarSlot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final boolean getKeepItemInHandInFirstPerson() {
        return (Boolean)keepItemInHandInFirstPerson$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    public final boolean getKeepItemInHandInThirdPerson() {
        return (Boolean)keepItemInHandInThirdPerson$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SilentHotbarModule.class, "keepHighlightedName", "getKeepHighlightedName()Z", 0)), Reflection.property1(new PropertyReference1Impl(SilentHotbarModule.class, "keepHotbarSlot", "getKeepHotbarSlot()Z", 0)), Reflection.property1(new PropertyReference1Impl(SilentHotbarModule.class, "keepItemInHandInFirstPerson", "getKeepItemInHandInFirstPerson()Z", 0)), Reflection.property1(new PropertyReference1Impl(SilentHotbarModule.class, "keepItemInHandInThirdPerson", "getKeepItemInHandInThirdPerson()Z", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new SilentHotbarModule();
        keepHighlightedName$delegate = Configurable.boolean$default(INSTANCE, "KeepHighlightedName", false, null, 4, null);
        keepHotbarSlot$delegate = Configurable.boolean$default(INSTANCE, "KeepHotbarSlot", false, null, 4, null);
        keepItemInHandInFirstPerson$delegate = Configurable.boolean$default(INSTANCE, "KeepItemInHandInFirstPerson", false, null, 4, null);
        keepItemInHandInThirdPerson$delegate = Configurable.boolean$default(INSTANCE, "KeepItemInHandInThirdPerson", false, null, 4, null);
    }
}

