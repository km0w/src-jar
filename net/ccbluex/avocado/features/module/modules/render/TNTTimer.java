/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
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
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u00109\u001a\u0002052\u0006\u0010:\u001a\u00020/2\u0006\u0010;\u001a\u00020\u001dH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b#\u0010\u0013R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001e\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020)@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b+\u0010,R!\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101R\u0013\u00104\u001a\u000205\u00a2\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107\u00a8\u0006<"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/TNTTimer;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "scale", "", "getScale", "()F", "scale$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "fontShadow", "", "getFontShadow", "()Z", "fontShadow$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "maxRenderDistance", "", "getMaxRenderDistance", "()I", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "onLook", "getOnLook", "onLook$delegate", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "tntEntities", "", "Lnet/minecraft/entity/item/EntityTNTPrimed;", "getTntEntities", "()Ljava/util/Collection;", "tntEntities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "renderTNTTimer", "tnt", "timeRemaining", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTNTTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TNTTimer.kt\nnet/ccbluex/avocado/features/module/modules/render/TNTTimer\n+ 2 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,96:1\n65#2,2:97\n22#3,7:99\n*S KotlinDebug\n*F\n+ 1 TNTTimer.kt\nnet/ccbluex/avocado/features/module/modules/render/TNTTimer\n*L\n44#1:97,2\n49#1:99,7\n*E\n"})
public final class TNTTimer
extends Module {
    @NotNull
    public static final TNTTimer INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue scale$delegate;
    @NotNull
    private static final FontValue font$delegate;
    @NotNull
    private static final BoolValue fontShadow$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final EntityLookup tntEntities$delegate;
    @NotNull
    private static final Unit onRender3D;

    private TNTTimer() {
        super("TNTTimer", Category.RENDER, 0, false, null, "TNT Timer", false, false, false, false, 988, null);
    }

    private final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final FontRenderer getFont() {
        return (FontRenderer)font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final boolean getFontShadow() {
        return (Boolean)fontShadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2) : value;
    }

    private final Collection<EntityTNTPrimed> getTntEntities() {
        return tntEntities$delegate.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private final void renderTNTTimer(EntityTNTPrimed tnt, int timeRemaining) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        RenderManager renderManager = this.getMc().getRenderManager();
        float rotateX = this.getMc().gameSettings.thirdPersonView == 2 ? -1.0f : 1.0f;
        GL11.glPushAttrib(8192);
        GL11.glPushMatrix();
        Vec3 vec3 = PlayerExtensionKt.interpolatedPosition$default(tnt, PlayerExtensionKt.getLastTickPos(tnt), null, 2, null);
        Intrinsics.checkNotNull(renderManager);
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1(vec32);
        double y = MathExtensionsKt.component2(vec32);
        double z = MathExtensionsKt.component3(vec32);
        GL11.glTranslated(x, y + (double)1.5f, z);
        GL11.glRotatef(-renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(renderManager.playerViewX * rotateX, 1.0f, 0.0f, 0.0f);
        int[] nArray = new int[]{2896, 2929};
        RenderUtils.INSTANCE.disableGlCap(nArray);
        RenderUtils.INSTANCE.enableGlCap(3042);
        GL11.glBlendFunc(770, 771);
        String text = "TNT Explodes in: " + timeRemaining;
        FontRenderer fontRenderer = this.getFont();
        float scale = RangesKt.coerceAtLeast(thePlayer.getDistanceToEntity(tnt) / 4.0f, 1.0f) / 150.0f * this.getScale();
        GL11.glScalef(-scale, -scale, scale);
        float width = (float)fontRenderer.getStringWidth(text) * 0.5f;
        fontRenderer.drawString(text, 1.0f + -width, Intrinsics.areEqual(fontRenderer, Fonts.INSTANCE.getMinecraftFont()) ? 1.0f : 1.5f, this.getColor().getRGB(), this.getFontShadow());
        RenderUtils.INSTANCE.resetCaps();
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    private static final Unit maxRenderDistance_delegate$lambda$0(int value) {
        INSTANCE.setMaxRenderDistanceSq(Math.pow(value, 2));
        return Unit.INSTANCE;
    }

    private static final boolean maxAngleDifference_delegate$lambda$1() {
        return INSTANCE.getOnLook();
    }

    private static final boolean tntEntities_delegate$lambda$2(EntityTNTPrimed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.fuse > 0;
    }

    private static final boolean tntEntities_delegate$lambda$3(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean tntEntities_delegate$lambda$4(EntityTNTPrimed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TNTTimer.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(it) <= maxRenderDistanceSq;
    }

    private static final boolean tntEntities_delegate$lambda$5(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean tntEntities_delegate$lambda$6(EntityTNTPrimed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !INSTANCE.getOnLook() || EntityUtils.INSTANCE.isLookingOnEntities(it, INSTANCE.getMaxAngleDifference());
    }

    private static final boolean tntEntities_delegate$lambda$7(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onRender3D$lambda$8(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        for (EntityTNTPrimed entity : INSTANCE.getTntEntities()) {
            INSTANCE.renderTNTTimer(entity, entity.fuse / 5);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TNTTimer.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(TNTTimer.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(TNTTimer.class, "fontShadow", "getFontShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(TNTTimer.class, "color", "getColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(TNTTimer.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(TNTTimer.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(TNTTimer.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(TNTTimer.class, "tntEntities", "getTntEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new TNTTimer();
        scale$delegate = Configurable.float$default(INSTANCE, "Scale", 3.0f, RangesKt.rangeTo(1.0f, 4.0f), null, null, 24, null);
        font$delegate = Configurable.font$default(INSTANCE, "Font", Fonts.INSTANCE.getFontProductSans45(), null, 4, null);
        fontShadow$delegate = Configurable.boolean$default(INSTANCE, "Shadow", true, null, 4, null);
        Configurable configurable = INSTANCE;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        color$delegate = Configurable.color$default(configurable, "Color", color, false, null, 12, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 50, new IntRange(1, 200), null, null, 24, null).onChanged(TNTTimer::maxRenderDistance_delegate$lambda$0);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 5.0f, RangesKt.rangeTo(5.0f, 90.0f), null, TNTTimer::maxAngleDifference_delegate$lambda$1, 8, null);
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        tntEntities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityTNTPrimed.class, updateCycle$iv, null, 8, null).filter(arg_0 -> TNTTimer.tntEntities_delegate$lambda$3(TNTTimer::tntEntities_delegate$lambda$2, arg_0)).filter(arg_0 -> TNTTimer.tntEntities_delegate$lambda$5(TNTTimer::tntEntities_delegate$lambda$4, arg_0)).filter(arg_0 -> TNTTimer.tntEntities_delegate$lambda$7(TNTTimer::tntEntities_delegate$lambda$6, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Render3DEvent, Unit> action$iv = TNTTimer::onRender3D$lambda$8;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

