/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module;

import java.util.Comparator;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.ModuleManagerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u001c\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0004"}, d2={"MODULE_REGISTRY", "Ljava/util/TreeSet;", "Lnet/ccbluex/avocado/features/module/Module;", "kotlin.jvm.PlatformType", "Avocado"})
public final class ModuleManagerKt {
    @NotNull
    private static final TreeSet<Module> MODULE_REGISTRY = new TreeSet<Object>(Comparator.comparing(arg_0 -> ModuleManagerKt.MODULE_REGISTRY$lambda$0(MODULE_REGISTRY.1.INSTANCE, arg_0)));

    private static final String MODULE_REGISTRY$lambda$0(Function1 $tmp0, Object p0) {
        return (String)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ TreeSet access$getMODULE_REGISTRY$p() {
        return MODULE_REGISTRY;
    }
}

