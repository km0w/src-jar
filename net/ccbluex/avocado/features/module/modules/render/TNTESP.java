/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityTNTPrimed;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001b\u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e\u00a8\u0006 "}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/TNTESP;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "dangerZoneDome", "", "getDangerZoneDome", "()Z", "dangerZoneDome$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "lineWidth", "", "getLineWidth", "()F", "lineWidth$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "colors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "renderModes", "", "", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTNTESP.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TNTESP.kt\nnet/ccbluex/avocado/features/module/modules/render/TNTESP\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,46:1\n1#2:47\n1863#3,2:48\n22#4,7:50\n*S KotlinDebug\n*F\n+ 1 TNTESP.kt\nnet/ccbluex/avocado/features/module/modules/render/TNTESP\n*L\n36#1:48,2\n30#1:50,7\n*E\n"})
public final class TNTESP
extends Module {
    @NotNull
    public static final TNTESP INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue dangerZoneDome$delegate;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue lineWidth$delegate;
    @NotNull
    private static final ColorSettingsInteger colors;
    @NotNull
    private static final Map<String, Integer> renderModes;
    @NotNull
    private static final Unit onRender3D;

    private TNTESP() {
        super("TNTESP", Category.RENDER, 0, false, null, "TNT ESP", false, false, false, false, 988, null);
    }

    private final boolean getDangerZoneDome() {
        return (Boolean)dangerZoneDome$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final float getLineWidth() {
        return ((Number)lineWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private static final boolean mode_delegate$lambda$0() {
        return INSTANCE.getDangerZoneDome();
    }

    private static final boolean lineWidth_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Lines");
    }

    private static final boolean colors$lambda$2() {
        return INSTANCE.getDangerZoneDome();
    }

    private static final Unit onRender3D$lambda$5(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer n = renderModes.get(INSTANCE.getMode());
        if (n == null) {
            return Unit.INSTANCE;
        }
        int renderMode = n;
        Color color = colors.color();
        Float f = Float.valueOf(INSTANCE.getLineWidth());
        float it2 = ((Number)f).floatValue();
        boolean bl = false;
        Float width = Intrinsics.areEqual(INSTANCE.getMode(), "Lines") ? f : null;
        List list = TNTESP.INSTANCE.getMc().theWorld.loadedEntityList;
        Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
        Iterable $this$forEach$iv = list;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Entity it3 = (Entity)element$iv;
            boolean bl2 = false;
            if (!(it3 instanceof EntityTNTPrimed)) continue;
            if (INSTANCE.getDangerZoneDome()) {
                RenderUtils.INSTANCE.drawDome(PlayerExtensionKt.interpolatedPosition$default(it3, PlayerExtensionKt.getPrevPos(it3), null, 2, null), 8.0, 8.0, width, color, renderMode);
            }
            Color color2 = Color.RED;
            Intrinsics.checkNotNullExpressionValue(color2, "RED");
            RenderUtils.INSTANCE.drawEntityBox(it3, color2, false);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TNTESP.class, "dangerZoneDome", "getDangerZoneDome()Z", 0)), Reflection.property1(new PropertyReference1Impl(TNTESP.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(TNTESP.class, "lineWidth", "getLineWidth()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new TNTESP();
        dangerZoneDome$delegate = Configurable.boolean$default(INSTANCE, "DangerZoneDome", false, null, 4, null);
        object = new String[]{"Lines", "Triangles", "Filled"};
        mode$delegate = INSTANCE.choices("Mode", (String[])object, "Lines", TNTESP::mode_delegate$lambda$0);
        lineWidth$delegate = Configurable.float$default(INSTANCE, "LineWidth", 1.0f, RangesKt.rangeTo(0.5f, 5.0f), null, TNTESP::lineWidth_delegate$lambda$1, 8, null);
        colors = new ColorSettingsInteger(INSTANCE, "Dome", null, false, TNTESP::colors$lambda$2, 12, null);
        object = new Pair[]{TuplesKt.to("Lines", 1), TuplesKt.to("Triangles", 4), TuplesKt.to("Filled", 7)};
        renderModes = MapsKt.mapOf(object);
        object = INSTANCE;
        Function1<Render3DEvent, Unit> action$iv = TNTESP::onRender3D$lambda$5;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

