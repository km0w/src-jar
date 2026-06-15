/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
import java.util.Locale;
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
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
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
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.features.module.modules.misc.Teams;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010T\u001a\u00020N2\u0006\u0010U\u001a\u00020\u000eH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0016\u0010\u0007R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001cR\u001b\u0010\"\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001cR\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b,\u0010(R\u001e\u00101\u001a\u0002002\u0006\u0010/\u001a\u000200@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b2\u00103R\u001b\u00104\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b5\u0010(R\u001b\u00107\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b8\u0010(R\u001b\u0010:\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\u0012\u001a\u0004\b;\u0010\u0010R\u001b\u0010=\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\u001e\u001a\u0004\b>\u0010\u001cR\u001b\u0010@\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\u001e\u001a\u0004\bA\u0010\u001cR\u001b\u0010C\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\u001e\u001a\u0004\bD\u0010\u001cR!\u0010F\u001a\b\u0012\u0004\u0012\u00020H0G8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bI\u0010JR\u0013\u0010M\u001a\u00020N\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\bO\u0010PR\u0013\u0010R\u001a\u00020N\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\bS\u0010P\u00a8\u0006V"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/PointerESP;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "dimension", "", "getDimension", "()Ljava/lang/String;", "dimension$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "mode", "getMode", "mode$delegate", "thickness", "", "getThickness", "()F", "thickness$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "colors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "healthMode", "getHealthMode", "healthMode$delegate", "healthColors", "absorption", "", "getAbsorption", "()Z", "absorption$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "healthFromScoreboard", "getHealthFromScoreboard", "healthFromScoreboard$delegate", "distanceAlpha", "getDistanceAlpha", "distanceAlpha$delegate", "alphaMin", "", "getAlphaMin", "()I", "alphaMin$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "maxRenderDistance", "getMaxRenderDistance", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "arrowSize", "getArrowSize", "arrowSize$delegate", "arrowAngle", "getArrowAngle", "arrowAngle$delegate", "arrowRadius", "getArrowRadius", "arrowRadius$delegate", "team", "getTeam", "team$delegate", "colorTeam", "getColorTeam", "colorTeam$delegate", "bot", "getBot", "bot$delegate", "entities", "", "Lnet/minecraft/entity/EntityLivingBase;", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onRender2D", "", "getOnRender2D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "draw", "ticks", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPointerESP.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerESP.kt\nnet/ccbluex/avocado/features/module/modules/render/PointerESP\n+ 2 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,215:1\n65#2,2:216\n22#3,7:218\n22#3,7:225\n*S KotlinDebug\n*F\n+ 1 PointerESP.kt\nnet/ccbluex/avocado/features/module/modules/render/PointerESP\n*L\n62#1:216,2\n67#1:218,7\n82#1:225,7\n*E\n"})
public final class PointerESP
extends Module {
    @NotNull
    public static final PointerESP INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue dimension$delegate;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue thickness$delegate;
    @NotNull
    private static final ColorSettingsInteger colors;
    @NotNull
    private static final ListValue healthMode$delegate;
    @NotNull
    private static final ColorSettingsInteger healthColors;
    @NotNull
    private static final BoolValue absorption$delegate;
    @NotNull
    private static final BoolValue healthFromScoreboard$delegate;
    @NotNull
    private static final BoolValue distanceAlpha$delegate;
    @NotNull
    private static final IntValue alphaMin$delegate;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final IntValue arrowSize$delegate;
    @NotNull
    private static final IntValue arrowAngle$delegate;
    @NotNull
    private static final FloatValue arrowRadius$delegate;
    @NotNull
    private static final BoolValue team$delegate;
    @NotNull
    private static final BoolValue colorTeam$delegate;
    @NotNull
    private static final BoolValue bot$delegate;
    @NotNull
    private static final EntityLookup entities$delegate;
    @NotNull
    private static final Unit onRender2D;
    @NotNull
    private static final Unit onRender3D;

    private PointerESP() {
        super("PointerESP", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getDimension() {
        return (String)dimension$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final float getThickness() {
        return ((Number)thickness$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final String getHealthMode() {
        return (String)healthMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final boolean getAbsorption() {
        return (Boolean)absorption$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getHealthFromScoreboard() {
        return (Boolean)healthFromScoreboard$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getDistanceAlpha() {
        return (Boolean)distanceAlpha$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final int getAlphaMin() {
        return ((Number)alphaMin$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).intValue();
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2.0) : value;
    }

    private final int getArrowSize() {
        return ((Number)arrowSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).intValue();
    }

    private final int getArrowAngle() {
        return ((Number)arrowAngle$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).intValue();
    }

    private final float getArrowRadius() {
        return ((Number)arrowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    private final boolean getTeam() {
        return (Boolean)team$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final boolean getColorTeam() {
        return (Boolean)colorTeam$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    private final boolean getBot() {
        return (Boolean)bot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final Collection<EntityLivingBase> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[15]);
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private final void draw(float ticks) {
        if (this.getEntities().isEmpty()) {
            return;
        }
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        float arrowRadius = -this.getArrowRadius();
        int halfAngle = this.getArrowAngle() / 2;
        double playerPosX = player.lastTickPosX + (player.posX - player.lastTickPosX) * (double)ticks;
        double playerPosZ = player.lastTickPosZ + (player.posZ - player.lastTickPosZ) * (double)ticks;
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        for (EntityLivingBase entity : this.getEntities()) {
            String string;
            Color color;
            double interpolatedPosX = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * (double)ticks;
            double interpolatedPosZ = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * (double)ticks;
            double pos1 = (interpolatedPosX - playerPosX) * 0.2;
            double pos2 = (interpolatedPosZ - playerPosZ) * 0.2;
            double cos = Math.cos((double)player.rotationYaw * (Math.PI / 180));
            double sin = Math.sin((double)player.rotationYaw * (Math.PI / 180));
            double rotY = -(pos2 * cos - pos1 * sin);
            double rotX = -(pos1 * cos + pos2 * sin);
            float arrowAngle = (float)(Math.atan2(rotY, rotX) * (double)180 / Math.PI) + 90.0f;
            if (player.getDistanceSqToEntity(entity) > maxRenderDistanceSq) continue;
            int colorAlpha = colors.color().getAlpha();
            int alpha = this.getDistanceAlpha() ? (int)((double)colorAlpha - RangesKt.coerceAtMost(Math.sqrt(Math.pow(playerPosX - interpolatedPosX, 2) + Math.pow(playerPosZ - interpolatedPosZ, 2)) / (double)this.getMaxRenderDistance(), 1.0) * (double)(colorAlpha - this.getAlphaMin())) : colorAlpha;
            float targetHealth = EntityUtils.INSTANCE.getHealth(entity, this.getHealthFromScoreboard(), this.getAbsorption());
            if (targetHealth <= 0.0f) {
                color = new Color(255, 0, 0, alpha);
            } else if (this.getColorTeam()) {
                color = EntityUtils.INSTANCE.colorFromDisplayName(entity);
                if (color == null) {
                    continue;
                }
            } else {
                color = Intrinsics.areEqual(this.getHealthMode(), "Custom") ? ColorUtils.INSTANCE.interpolateHealthColor(entity, healthColors.color().getRed(), healthColors.color().getGreen(), healthColors.color().getBlue(), alpha, this.getHealthFromScoreboard(), this.getAbsorption()) : colors.color(alpha);
            }
            Color arrowsColor = color;
            RenderUtils.INSTANCE.glColor(arrowsColor);
            GL11.glRotatef(arrowAngle, 0.0f, 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(this.getMode().toLowerCase(Locale.ROOT), "toLowerCase(...)");
            int n = -1;
            switch (string.hashCode()) {
                case -2036759400: {
                    if (string.equals("loopline")) {
                        n = 1;
                    }
                    break;
                }
                case 109618859: {
                    if (string.equals("solid")) {
                        n = 2;
                    }
                    break;
                }
                case 3321844: {
                    if (string.equals("line")) {
                        n = 1;
                    }
                    break;
                }
            }
            switch (n) {
                case 2: {
                    GL11.glBegin(4);
                    GL11.glVertex2f(0.0f, arrowRadius);
                    GL11.glVertex2d(Math.sin((double)(-halfAngle) * Math.PI / (double)180) * (double)this.getArrowSize(), (double)arrowRadius + Math.cos((double)(-halfAngle) * Math.PI / (double)180) * (double)this.getArrowSize());
                    GL11.glVertex2d(Math.sin((double)halfAngle * Math.PI / (double)180) * (double)this.getArrowSize(), (double)arrowRadius + Math.cos((double)halfAngle * Math.PI / (double)180) * (double)this.getArrowSize());
                    GL11.glEnd();
                    break;
                }
                case 1: {
                    GL11.glLineWidth(this.getThickness());
                    GL11.glBegin(3);
                    GL11.glVertex2d(Math.sin((double)(-halfAngle) * Math.PI / (double)180) * (double)this.getArrowSize(), (double)arrowRadius + Math.cos((double)(-halfAngle) * Math.PI / (double)180) * (double)this.getArrowSize());
                    GL11.glVertex2f(0.0f, arrowRadius);
                    GL11.glVertex2d(Math.sin((double)halfAngle * Math.PI / (double)180) * (double)this.getArrowSize(), (double)arrowRadius + Math.cos((double)halfAngle * Math.PI / (double)180) * (double)this.getArrowSize());
                    if (Intrinsics.areEqual(this.getMode(), "LoopLine")) {
                        GL11.glVertex2d(Math.sin((double)(-halfAngle) * Math.PI / (double)180) * (double)this.getArrowSize(), (double)arrowRadius + Math.cos((double)(-halfAngle) * Math.PI / (double)180) * (double)this.getArrowSize());
                    }
                    GL11.glEnd();
                }
            }
            GL11.glRotatef(-arrowAngle, 0.0f, 0.0f, 1.0f);
        }
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private static final boolean thickness_delegate$lambda$0() {
        return StringsKt.contains$default((CharSequence)INSTANCE.getMode(), "Line", false, 2, null);
    }

    private static final boolean colors$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getHealthMode(), "None");
    }

    private static final boolean healthColors$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getHealthMode(), "Custom");
    }

    private static final boolean absorption_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getHealthMode(), "Custom");
    }

    private static final boolean healthFromScoreboard_delegate$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getHealthMode(), "Custom");
    }

    private static final boolean alphaMin_delegate$lambda$5() {
        return INSTANCE.getDistanceAlpha();
    }

    private static final Unit maxRenderDistance_delegate$lambda$6(int value) {
        INSTANCE.setMaxRenderDistanceSq(Math.pow(value, 2));
        return Unit.INSTANCE;
    }

    private static final boolean entities_delegate$lambda$7(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getBot() || !AntiBot.INSTANCE.isBot(it);
    }

    private static final boolean entities_delegate$lambda$8(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$9(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getTeam() || !Teams.INSTANCE.isInYourTeam(it);
    }

    private static final boolean entities_delegate$lambda$10(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$11(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return EntityUtils.INSTANCE.isSelected(it, false);
    }

    private static final boolean entities_delegate$lambda$12(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onRender2D$lambda$13(Render2DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!Intrinsics.areEqual(INSTANCE.getDimension(), "2d")) {
            return Unit.INSTANCE;
        }
        ScaledResolution scaledResolution = new ScaledResolution(INSTANCE.getMc());
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)scaledResolution.getScaledWidth() / 2.0f, (float)scaledResolution.getScaledHeight() / 2.0f, 0.0f);
        INSTANCE.draw(event2.getPartialTicks());
        GL11.glPopMatrix();
        GL11.glPopAttrib();
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$14(Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Intrinsics.areEqual(INSTANCE.getDimension(), "2d")) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP entityPlayerSP = PointerESP.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        GL11.glDisable(2884);
        GL11.glEnable(32823);
        GL11.glPolygonOffset(1.0f, -1000000.0f);
        GL11.glPushMatrix();
        GL11.glScaled(0.01, 0.01, 0.01);
        GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
        GL11.glRotatef(180.0f + player.rotationYaw, 0.0f, 0.0f, 1.0f);
        INSTANCE.draw(event2.getPartialTicks());
        GL11.glPopMatrix();
        GL11.glPolygonOffset(1.0f, 1000000.0f);
        GL11.glDisable(32823);
        GL11.glEnable(2884);
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PointerESP.class, "dimension", "getDimension()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "thickness", "getThickness()F", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "healthMode", "getHealthMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "absorption", "getAbsorption()Z", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "healthFromScoreboard", "getHealthFromScoreboard()Z", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "distanceAlpha", "getDistanceAlpha()Z", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "alphaMin", "getAlphaMin()I", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "arrowSize", "getArrowSize()I", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "arrowAngle", "getArrowAngle()I", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "arrowRadius", "getArrowRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "team", "getTeam()Z", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "colorTeam", "getColorTeam()Z", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "bot", "getBot()Z", 0)), Reflection.property1(new PropertyReference1Impl(PointerESP.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new PointerESP();
        objectArray = new String[]{"2d", "3d"};
        dimension$delegate = Configurable.choices$default(INSTANCE, "Dimension", (String[])objectArray, "2d", null, 8, null);
        objectArray = new String[]{"Solid", "Line", "LoopLine"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])objectArray, "Solid", null, 8, null);
        thickness$delegate = Configurable.float$default(INSTANCE, "Thickness", 3.0f, RangesKt.rangeTo(1.0f, 5.0f), null, PointerESP::thickness_delegate$lambda$0, 8, null);
        colors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "Colors", null, false, PointerESP::colors$lambda$1, 12, null), 255, 111, 255, 0, 8, null);
        objectArray = new String[]{"None", "Custom"};
        healthMode$delegate = Configurable.choices$default(INSTANCE, "Health-Mode", (String[])objectArray, "Custom", null, 8, null);
        healthColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "Health", null, false, PointerESP::healthColors$lambda$2, 12, null), 255, 255, 0, 0, 8, null);
        absorption$delegate = INSTANCE.boolean("Absorption", true, PointerESP::absorption_delegate$lambda$3);
        healthFromScoreboard$delegate = INSTANCE.boolean("HealthFromScoreboard", true, PointerESP::healthFromScoreboard_delegate$lambda$4);
        distanceAlpha$delegate = Configurable.boolean$default(INSTANCE, "DistanceAlpha", true, null, 4, null);
        alphaMin$delegate = Configurable.int$default(INSTANCE, "AlphaMin", 100, new IntRange(-50, 255), null, PointerESP::alphaMin_delegate$lambda$5, 8, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 50, new IntRange(1, 200), null, null, 24, null).onChanged(PointerESP::maxRenderDistance_delegate$lambda$6);
        arrowSize$delegate = Configurable.int$default(INSTANCE, "ArrowSize", 10, new IntRange(1, 30), null, null, 24, null);
        arrowAngle$delegate = Configurable.int$default(INSTANCE, "ArrowAngle", 50, new IntRange(10, 90), null, null, 24, null);
        arrowRadius$delegate = Configurable.float$default(INSTANCE, "ArrowRadius", 50.0f, RangesKt.rangeTo(10.0f, 100.0f), null, null, 24, null);
        team$delegate = Configurable.boolean$default(INSTANCE, "Team", true, null, 4, null);
        colorTeam$delegate = Configurable.boolean$default(INSTANCE, "TeamColor", false, null, 4, null);
        bot$delegate = Configurable.boolean$default(INSTANCE, "Bots", true, null, 4, null);
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        entities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityLivingBase.class, updateCycle$iv, null, 8, null).filter(arg_0 -> PointerESP.entities_delegate$lambda$8(PointerESP::entities_delegate$lambda$7, arg_0)).filter(arg_0 -> PointerESP.entities_delegate$lambda$10(PointerESP::entities_delegate$lambda$9, arg_0)).filter(arg_0 -> PointerESP.entities_delegate$lambda$12(PointerESP::entities_delegate$lambda$11, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Event, Unit> action$iv = PointerESP::onRender2D$lambda$13;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = PointerESP::onRender3D$lambda$14;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

