/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.shader.shaders.GlowShader;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u000209J\b\u0010E\u001a\u00020CH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001a\u0010\rR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0013R\u001e\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020'@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b)\u0010*R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u001b\u00101\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\u000f\u001a\u0004\b2\u0010\rR\u001b\u00104\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u00100\u001a\u0004\b5\u0010.R\u001a\u00107\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:08X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b>\u0010?R\u0013\u0010F\u001a\u00020C\u00a2\u0006\n\n\u0002\u0010I\u001a\u0004\bG\u0010HR\u0013\u0010J\u001a\u00020C\u00a2\u0006\n\n\u0002\u0010I\u001a\u0004\bK\u0010HR\u0013\u0010L\u001a\u00020C\u00a2\u0006\n\n\u0002\u0010I\u001a\u0004\bM\u0010H\u00a8\u0006N"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/ProphuntESP;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "glowRenderScale", "", "getGlowRenderScale", "()F", "glowRenderScale$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "glowRadius", "", "getGlowRadius", "()I", "glowRadius$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "glowFade", "getGlowFade", "glowFade$delegate", "glowTargetAlpha", "getGlowTargetAlpha", "glowTargetAlpha$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "maxRenderDistance", "getMaxRenderDistance", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "onLook", "", "getOnLook", "()Z", "onLook$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "thruBlocks", "getThruBlocks", "thruBlocks$delegate", "blocks", "Ljava/util/concurrent/ConcurrentHashMap;", "Lnet/minecraft/util/BlockPos;", "", "entities", "", "Lnet/minecraft/entity/item/EntityFallingBlock;", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "recordBlock", "", "blockPos", "onDisable", "handleFallingBlocks", "getHandleFallingBlocks", "()Lkotlin/Unit;", "Lkotlin/Unit;", "handleUpdateBlocks", "getHandleUpdateBlocks", "onRender2D", "getOnRender2D", "Avocado"})
@SourceDebugExtension(value={"SMAP\nProphuntESP.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProphuntESP.kt\nnet/ccbluex/avocado/features/module/modules/render/ProphuntESP\n+ 2 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,105:1\n65#2,2:106\n22#3,7:108\n22#3,7:115\n22#3,7:122\n*S KotlinDebug\n*F\n+ 1 ProphuntESP.kt\nnet/ccbluex/avocado/features/module/modules/render/ProphuntESP\n*L\n51#1:106,2\n64#1:108,7\n72#1:115,7\n89#1:122,7\n*E\n"})
public final class ProphuntESP
extends Module {
    @NotNull
    public static final ProphuntESP INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue glowRenderScale$delegate;
    @NotNull
    private static final IntValue glowRadius$delegate;
    @NotNull
    private static final IntValue glowFade$delegate;
    @NotNull
    private static final FloatValue glowTargetAlpha$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final BoolValue thruBlocks$delegate;
    @NotNull
    private static final ConcurrentHashMap<BlockPos, Long> blocks;
    @NotNull
    private static final EntityLookup entities$delegate;
    @NotNull
    private static final Unit handleFallingBlocks;
    @NotNull
    private static final Unit handleUpdateBlocks;
    @NotNull
    private static final Unit onRender2D;

    private ProphuntESP() {
        super("ProphuntESP", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getGlowRenderScale() {
        return ((Number)glowRenderScale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final int getGlowRadius() {
        return ((Number)glowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final int getGlowFade() {
        return ((Number)glowFade$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final float getGlowTargetAlpha() {
        return ((Number)glowTargetAlpha$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2.0) : value;
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final boolean getThruBlocks() {
        return (Boolean)thruBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final Collection<EntityFallingBlock> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[10]);
    }

    public final void recordBlock(@NotNull BlockPos blockPos) {
        Intrinsics.checkNotNullParameter(blockPos, "blockPos");
        ((Map)blocks).put(blockPos, System.currentTimeMillis());
    }

    @Override
    public void onDisable() {
        blocks.clear();
    }

    @NotNull
    public final Unit getHandleFallingBlocks() {
        return handleFallingBlocks;
    }

    @NotNull
    public final Unit getHandleUpdateBlocks() {
        return handleUpdateBlocks;
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    private static final boolean glowRenderScale_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowRadius_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowFade_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowTargetAlpha_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final Unit maxRenderDistance_delegate$lambda$4(int value) {
        INSTANCE.setMaxRenderDistanceSq(Math.pow(value, 2));
        return Unit.INSTANCE;
    }

    private static final boolean maxAngleDifference_delegate$lambda$5() {
        return INSTANCE.getOnLook();
    }

    private static final boolean entities_delegate$lambda$6(EntityFallingBlock it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !INSTANCE.getOnLook() || EntityUtils.INSTANCE.isLookingOnEntities(it, INSTANCE.getMaxAngleDifference());
    }

    private static final boolean entities_delegate$lambda$7(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$8(EntityFallingBlock it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getThruBlocks() || RotationUtils.INSTANCE.isEntityHeightVisible(it);
    }

    private static final boolean entities_delegate$lambda$9(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$10(EntityFallingBlock it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ProphuntESP.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(it) <= maxRenderDistanceSq;
    }

    private static final boolean entities_delegate$lambda$11(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit handleFallingBlocks$lambda$12(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(INSTANCE.getMode(), "Box") && !Intrinsics.areEqual(INSTANCE.getMode(), "OtherBox")) {
            return Unit.INSTANCE;
        }
        for (EntityFallingBlock entity : INSTANCE.getEntities()) {
            RenderUtils.INSTANCE.drawEntityBox(entity, INSTANCE.getColor(), Intrinsics.areEqual(INSTANCE.getMode(), "Box"));
        }
        return Unit.INSTANCE;
    }

    private static final Unit handleUpdateBlocks$lambda$14(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long now = System.currentTimeMillis();
        Iterator<Map.Entry<BlockPos, Long>> $this$handleUpdateBlocks_u24lambda_u2414_u24lambda_u2413 = blocks.entrySet().iterator();
        boolean bl = false;
        while ($this$handleUpdateBlocks_u24lambda_u2414_u24lambda_u2413.hasNext()) {
            Map.Entry<BlockPos, Long> entry = $this$handleUpdateBlocks_u24lambda_u2414_u24lambda_u2413.next();
            BlockPos pos = entry.getKey();
            long time = ((Number)entry.getValue()).longValue();
            if (now - time > 2000L) {
                $this$handleUpdateBlocks_u24lambda_u2414_u24lambda_u2413.remove();
                continue;
            }
            RenderUtils.INSTANCE.drawBlockBox(pos, INSTANCE.getColor(), Intrinsics.areEqual(INSTANCE.getMode(), "Box"));
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRender2D$lambda$15(Render2DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (ProphuntESP.INSTANCE.getMc().theWorld == null || !Intrinsics.areEqual(INSTANCE.getMode(), "Glow")) {
            return Unit.INSTANCE;
        }
        GlowShader.INSTANCE.startDraw(event2.getPartialTicks(), INSTANCE.getGlowRenderScale());
        for (EntityFallingBlock entity : INSTANCE.getEntities()) {
            try {
                INSTANCE.getMc().getRenderManager().renderEntityStatic(entity, ProphuntESP.INSTANCE.getMc().timer.renderPartialTicks, true);
            }
            catch (Exception ex) {
                ClientUtils.INSTANCE.getLOGGER().error("An error occurred while rendering all entities for shader esp", (Throwable)ex);
            }
        }
        GlowShader.INSTANCE.stopDraw(INSTANCE.getColor(), INSTANCE.getGlowRadius(), INSTANCE.getGlowFade(), INSTANCE.getGlowTargetAlpha());
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "glowRenderScale", "getGlowRenderScale()F", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "glowRadius", "getGlowRadius()I", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "glowFade", "getGlowFade()I", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "glowTargetAlpha", "getGlowTargetAlpha()F", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "color", "getColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "thruBlocks", "getThruBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProphuntESP.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new ProphuntESP();
        objectArray = new String[]{"Box", "OtherBox", "Glow"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])objectArray, "OtherBox", null, 8, null);
        glowRenderScale$delegate = Configurable.float$default(INSTANCE, "Glow-Renderscale", 1.0f, RangesKt.rangeTo(0.5f, 2.0f), null, ProphuntESP::glowRenderScale_delegate$lambda$0, 8, null);
        glowRadius$delegate = Configurable.int$default(INSTANCE, "Glow-Radius", 4, new IntRange(1, 5), null, ProphuntESP::glowRadius_delegate$lambda$1, 8, null);
        glowFade$delegate = Configurable.int$default(INSTANCE, "Glow-Fade", 10, new IntRange(0, 30), null, ProphuntESP::glowFade_delegate$lambda$2, 8, null);
        glowTargetAlpha$delegate = Configurable.float$default(INSTANCE, "Glow-Target-Alpha", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), null, ProphuntESP::glowTargetAlpha_delegate$lambda$3, 8, null);
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(0, 90, 255), false, null, 12, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 50, new IntRange(1, 200), null, null, 24, null).onChanged(ProphuntESP::maxRenderDistance_delegate$lambda$4);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 90.0f, RangesKt.rangeTo(5.0f, 90.0f), null, ProphuntESP::maxAngleDifference_delegate$lambda$5, 8, null);
        thruBlocks$delegate = Configurable.boolean$default(INSTANCE, "ThruBlocks", true, null, 4, null);
        blocks = new ConcurrentHashMap();
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        entities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityFallingBlock.class, updateCycle$iv, null, 8, null).filter(arg_0 -> ProphuntESP.entities_delegate$lambda$7(ProphuntESP::entities_delegate$lambda$6, arg_0)).filter(arg_0 -> ProphuntESP.entities_delegate$lambda$9(ProphuntESP::entities_delegate$lambda$8, arg_0)).filter(arg_0 -> ProphuntESP.entities_delegate$lambda$11(ProphuntESP::entities_delegate$lambda$10, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Event, Unit> action$iv = ProphuntESP::handleFallingBlocks$lambda$12;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        handleFallingBlocks = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ProphuntESP::handleUpdateBlocks$lambda$14;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        handleUpdateBlocks = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ProphuntESP::onRender2D$lambda$15;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
    }
}

