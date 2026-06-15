/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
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
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.render.PositionData;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010$\u001a\u00020\u001eH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0018\u0010\u000bR\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001d\u001a\u00020\u001e\u00a2\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\"\u001a\u00020\u001e\u00a2\u0006\n\n\u0002\u0010!\u001a\u0004\b#\u0010 \u00a8\u0006%"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/Breadcrumbs;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "colors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "getColors", "()Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "lineHeight", "", "getLineHeight", "()F", "lineHeight$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "temporary", "", "getTemporary", "()Z", "temporary$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "fade", "getFade", "fade$delegate", "lifeTime", "getLifeTime", "lifeTime$delegate", "positions", "Lkotlin/collections/ArrayDeque;", "Lnet/ccbluex/avocado/features/module/modules/render/PositionData;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onWorld", "getOnWorld", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBreadcrumbs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Breadcrumbs.kt\nnet/ccbluex/avocado/features/module/modules/render/Breadcrumbs\n+ 2 CollectionExtension.kt\nnet/ccbluex/avocado/utils/kotlin/CollectionExtensionKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,110:1\n3#2,15:111\n22#3,7:126\n22#3,7:133\n*S KotlinDebug\n*F\n+ 1 Breadcrumbs.kt\nnet/ccbluex/avocado/features/module/modules/render/Breadcrumbs\n*L\n68#1:111,15\n30#1:126,7\n101#1:133,7\n*E\n"})
public final class Breadcrumbs
extends Module {
    @NotNull
    public static final Breadcrumbs INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ColorSettingsInteger colors;
    @NotNull
    private static final FloatValue lineHeight$delegate;
    @NotNull
    private static final BoolValue temporary$delegate;
    @NotNull
    private static final BoolValue fade$delegate;
    @NotNull
    private static final FloatValue lifeTime$delegate;
    @NotNull
    private static final ArrayDeque<PositionData> positions;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onWorld;

    private Breadcrumbs() {
        super("Breadcrumbs", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final ColorSettingsInteger getColors() {
        return colors;
    }

    private final float getLineHeight() {
        return ((Number)lineHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final boolean getTemporary() {
        return (Boolean)temporary$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getFade() {
        return (Boolean)fade$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final float getLifeTime() {
        return ((Number)lifeTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @Override
    public void onDisable() {
        positions.clear();
    }

    private static final boolean fade_delegate$lambda$0() {
        return INSTANCE.getTemporary();
    }

    private static final boolean lifeTime_delegate$lambda$1() {
        return INSTANCE.getTemporary();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Unit onRender3D$lambda$4(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        v0 = Breadcrumbs.INSTANCE.getMc().thePlayer;
        if (v0 == null) {
            return Unit.INSTANCE;
        }
        player = v0;
        if (Breadcrumbs.positions.isEmpty() && !PlayerExtensionKt.isMoving(player)) {
            return Unit.INSTANCE;
        }
        currentTime = System.currentTimeMillis();
        fadeSeconds = Breadcrumbs.INSTANCE.getLifeTime() * (float)1000L;
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDisable(2884);
        GL11.glEnable(3008);
        GL11.glAlphaFunc(516, 0.0f);
        pos = PlayerExtensionKt.interpolatedPosition$default(player, PlayerExtensionKt.getPrevPos(player), null, 2, null);
        $i$a$-let-Breadcrumbs$onRender3D$1$1 = false;
        data = new PositionData(MathExtensionsKt.toDoubleArray(pos), currentTime);
        v1 = Breadcrumbs.positions.lastOrNull();
        v2 /* !! */  = lastData = (double[])(v1 != null ? v1.getArray() : null);
        if (lastData == null || !Arrays.equals(lastData, data.getArray())) {
            ((Collection)Breadcrumbs.positions).add(data);
        }
        Breadcrumbs.INSTANCE.getMc().entityRenderer.disableLightmap();
        GL11.glBegin(7);
        renderPosX = Breadcrumbs.INSTANCE.getMc().getRenderManager().viewerPosX;
        renderPosY = Breadcrumbs.INSTANCE.getMc().getRenderManager().viewerPosY;
        renderPosZ = Breadcrumbs.INSTANCE.getMc().getRenderManager().viewerPosZ;
        $this$removeEach_u24default$iv = Breadcrumbs.positions;
        max$iv = $this$removeEach_u24default$iv.size();
        $i$f$removeEach = false;
        i$iv = 0;
        iterator$iv = $this$removeEach_u24default$iv.iterator();
        while (iterator$iv.hasNext() && i$iv <= max$iv) {
            next$iv = iterator$iv.next();
            it = (PositionData)next$iv;
            $i$a$-removeEach$default-Breadcrumbs$onRender3D$1$2 = false;
            timestamp = System.currentTimeMillis() - it.getTime();
            transparency = Breadcrumbs.INSTANCE.getFade() != false ? MathExtensionsKt.lerpWith(RangesKt.rangeTo(0.0f, 150.0f), (Number)Float.valueOf((float)true - RangesKt.coerceAtMost((float)timestamp / fadeSeconds, 1.0f))) : 150.0f;
            startPos = it.getArray();
            v3 = (PositionData)CollectionsKt.getOrNull((List)Breadcrumbs.positions, Breadcrumbs.positions.indexOf(it) + 1);
            if (v3 == null) ** GOTO lbl-1000
            v4 = v3.getArray();
            v3 = v4;
            if (v4 == null) lbl-1000:
            // 2 sources

            {
                v5 = Breadcrumbs.INSTANCE.getTemporary() && (float)timestamp > fadeSeconds;
            } else {
                endPos = v3;
                RenderUtils.INSTANCE.glColor(ColorUtils.INSTANCE.withAlpha(Breadcrumbs.colors.color(), (int)transparency));
                GL11.glVertex3d(startPos[0] - renderPosX, startPos[1] - renderPosY, startPos[2] - renderPosZ);
                GL11.glVertex3d(startPos[0] - renderPosX, startPos[1] - renderPosY + (double)Breadcrumbs.INSTANCE.getLineHeight(), startPos[2] - renderPosZ);
                GL11.glVertex3d((double)(endPos[0] - renderPosX), (double)(endPos[1] - renderPosY + (double)Breadcrumbs.INSTANCE.getLineHeight()), (double)(endPos[2] - renderPosZ));
                GL11.glVertex3d((double)(endPos[0] - renderPosX), (double)(endPos[1] - renderPosY), (double)(endPos[2] - renderPosZ));
                v5 = Breadcrumbs.INSTANCE.getTemporary() != false && (float)timestamp > fadeSeconds;
            }
            if (!v5) continue;
            iterator$iv.remove();
            ++i$iv;
        }
        GL11.glEnd();
        v6 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v6, "WHITE");
        RenderUtils.INSTANCE.glColor(v6);
        GL11.glEnable(2884);
        GL11.glEnable(2929);
        GL11.glDisable(3008);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glEnable(3553);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$5(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        positions.clear();
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Breadcrumbs.class, "lineHeight", "getLineHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(Breadcrumbs.class, "temporary", "getTemporary()Z", 0)), Reflection.property1(new PropertyReference1Impl(Breadcrumbs.class, "fade", "getFade()Z", 0)), Reflection.property1(new PropertyReference1Impl(Breadcrumbs.class, "lifeTime", "getLifeTime()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Breadcrumbs();
        colors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "Color", null, false, null, 28, null), 132, 102, 255, 0, 8, null);
        lineHeight$delegate = Configurable.float$default(INSTANCE, "LineHeight", 0.25f, RangesKt.rangeTo(0.25f, 2.0f), null, null, 24, null);
        temporary$delegate = Configurable.boolean$default(INSTANCE, "Temporary", true, null, 4, null);
        fade$delegate = INSTANCE.boolean("Fade", true, Breadcrumbs::fade_delegate$lambda$0);
        lifeTime$delegate = Configurable.float$default(INSTANCE, "LifeTime", 1.0f, RangesKt.rangeTo(0.0f, 10.0f), null, Breadcrumbs::lifeTime_delegate$lambda$1, 8, null);
        positions = new ArrayDeque();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Breadcrumbs::onRender3D$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Breadcrumbs::onWorld$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

