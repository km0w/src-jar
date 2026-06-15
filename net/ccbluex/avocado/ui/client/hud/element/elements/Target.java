/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import co.uk.hexeption.utils.OutlineUtils;
import java.awt.Color;
import java.util.Arrays;
import kotlin.Metadata;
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
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.features.module.modules.combat.AvocadoKillAura;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.GlowUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.animation.AnimationUtil;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Target")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020P2\u0006\u0010]\u001a\u00020PH\u0002J\b\u0010^\u001a\u00020_H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0013R\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001d\u0010\u0013R\u001b\u0010\u001f\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b \u0010\u0013R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b)\u0010%R\u001b\u0010+\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u000f\u001a\u0004\b,\u0010\rR\u001b\u0010.\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b/\u0010\u0013R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b5\u00106\u001a\u0004\b3\u00104R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u00106\u001a\u0004\b8\u00104R\u001b\u0010:\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\t\u001a\u0004\b;\u0010\u0007R\u001b\u0010=\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010'\u001a\u0004\b>\u0010%R\u001b\u0010@\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010'\u001a\u0004\bA\u0010%R\u001b\u0010C\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R\u001b\u0010F\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\u000f\u001a\u0004\bG\u0010\rR\u000e\u0010I\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020PX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020PX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006`"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Target;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "<init>", "()V", "roundedRectRadius", "", "getRoundedRectRadius", "()F", "roundedRectRadius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "backgroundAlpha", "", "getBackgroundAlpha", "()I", "backgroundAlpha$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "accentColor1", "Ljava/awt/Color;", "getAccentColor1", "()Ljava/awt/Color;", "accentColor1$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "accentColor2", "getAccentColor2", "accentColor2$delegate", "healthBarColor1", "getHealthBarColor1", "healthBarColor1$delegate", "healthBarColor2", "getHealthBarColor2", "healthBarColor2$delegate", "textColor", "getTextColor", "textColor$delegate", "textShadow", "", "getTextShadow", "()Z", "textShadow$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "glow", "getGlow", "glow$delegate", "glowRadius", "getGlowRadius", "glowRadius$delegate", "glowColor", "getGlowColor", "glowColor$delegate", "titleFont", "Lnet/minecraft/client/gui/FontRenderer;", "getTitleFont", "()Lnet/minecraft/client/gui/FontRenderer;", "titleFont$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "labelFont", "getLabelFont", "labelFont$delegate", "fadeSpeed", "getFadeSpeed", "fadeSpeed$delegate", "absorption", "getAbsorption", "absorption$delegate", "healthFromSb", "getHealthFromSb", "healthFromSb$delegate", "animationSpeed", "getAnimationSpeed", "animationSpeed$delegate", "vanishDelay", "getVanishDelay", "vanishDelay$delegate", "easingHealth", "easingAlpha", "easingHurtTime", "lastTarget", "Lnet/minecraft/entity/EntityLivingBase;", "delayCounter", "springPos", "", "springVel", "lastTimeMs", "", "PANEL_W", "PANEL_H", "FACE_SIZE", "EDGE", "PAD", "BAR_H", "stepSpring", "", "target", "dt", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Target.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Target\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n+ 4 RenderUtils.kt\nnet/ccbluex/avocado/utils/render/RenderUtils\n*L\n1#1,218:1\n1#2:219\n47#3,5:220\n52#3,2:279\n59#4,27:225\n59#4,27:252\n*S KotlinDebug\n*F\n+ 1 Target.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Target\n*L\n92#1:220,5\n92#1:279,2\n171#1:225,27\n192#1:252,27\n*E\n"})
public final class Target
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final FloatValue roundedRectRadius$delegate = Configurable.float$default(this, "Rounded-Radius", 11.0f, RangesKt.rangeTo(0.0f, 16.0f), null, null, 24, null);
    @NotNull
    private final IntValue backgroundAlpha$delegate = Configurable.int$default(this, "Background-Alpha", 140, new IntRange(0, 255), null, null, 24, null);
    @NotNull
    private final ColorValue accentColor1$delegate = Configurable.color$default((Configurable)this, "Accent-Color1", new Color(0, 120, 255), false, null, 12, null);
    @NotNull
    private final ColorValue accentColor2$delegate = Configurable.color$default((Configurable)this, "Accent-Color2", new Color(80, 220, 255), false, null, 12, null);
    @NotNull
    private final ColorValue healthBarColor1$delegate = Configurable.color$default((Configurable)this, "HealthBar-Color1", new Color(80, 220, 255), false, null, 12, null);
    @NotNull
    private final ColorValue healthBarColor2$delegate = Configurable.color$default((Configurable)this, "HealthBar-Color2", new Color(0, 120, 255), false, null, 12, null);
    @NotNull
    private final ColorValue textColor$delegate;
    @NotNull
    private final BoolValue textShadow$delegate;
    @NotNull
    private final BoolValue glow$delegate;
    @NotNull
    private final IntValue glowRadius$delegate;
    @NotNull
    private final ColorValue glowColor$delegate;
    @NotNull
    private final FontValue titleFont$delegate;
    @NotNull
    private final FontValue labelFont$delegate;
    @NotNull
    private final FloatValue fadeSpeed$delegate;
    @NotNull
    private final BoolValue absorption$delegate;
    @NotNull
    private final BoolValue healthFromSb$delegate;
    @NotNull
    private final FloatValue animationSpeed$delegate;
    @NotNull
    private final IntValue vanishDelay$delegate;
    private float easingHealth;
    private float easingAlpha;
    private float easingHurtTime;
    @Nullable
    private EntityLivingBase lastTarget;
    private int delayCounter;
    private double springPos;
    private double springVel;
    private long lastTimeMs;
    private final float PANEL_W;
    private final float PANEL_H;
    private final float FACE_SIZE;
    private final float EDGE;
    private final float PAD;
    private final float BAR_H;

    public Target() {
        super("Target", 0.0, 0.0, 0.0f, null, 30, null);
        Configurable configurable = this;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.textColor$delegate = Configurable.color$default(configurable, "TextColor", color, false, null, 12, null);
        this.textShadow$delegate = Configurable.boolean$default(this, "TextShadow", false, null, 4, null);
        this.glow$delegate = Configurable.boolean$default(this, "Glow", true, null, 4, null);
        this.glowRadius$delegate = Configurable.int$default(this, "GlowRadius", 20, new IntRange(4, 40), null, () -> Target.glowRadius_delegate$lambda$0(this), 8, null);
        this.glowColor$delegate = Configurable.color$default((Configurable)this, "GlowColor", new Color(0, 0, 0, 160), false, () -> Target.glowColor_delegate$lambda$1(this), 4, null);
        this.titleFont$delegate = Configurable.font$default(this, "TitleFont", Fonts.INSTANCE.getGoogleSansBold35(), null, 4, null);
        this.labelFont$delegate = Configurable.font$default(this, "LabelFont", Fonts.INSTANCE.getFontRegular30(), null, 4, null);
        this.fadeSpeed$delegate = Configurable.float$default(this, "FadeSpeed", 4.0f, RangesKt.rangeTo(1.0f, 9.0f), null, null, 24, null);
        this.absorption$delegate = Configurable.boolean$default(this, "Absorption", true, null, 4, null);
        this.healthFromSb$delegate = Configurable.boolean$default(this, "HealthFromScoreboard", true, null, 4, null);
        this.animationSpeed$delegate = Configurable.float$default(this, "AnimationSpeed", 0.18f, RangesKt.rangeTo(0.05f, 1.0f), null, null, 24, null);
        this.vanishDelay$delegate = Configurable.int$default(this, "VanishDelay", 300, new IntRange(0, 500), null, null, 24, null);
        this.lastTimeMs = System.currentTimeMillis();
        this.PANEL_W = 164.0f;
        this.PANEL_H = 50.0f;
        this.FACE_SIZE = 34.0f;
        this.EDGE = 10.0f;
        this.PAD = 8.0f;
        this.BAR_H = 5.0f;
    }

    private final float getRoundedRectRadius() {
        return ((Number)this.roundedRectRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final int getBackgroundAlpha() {
        return ((Number)this.backgroundAlpha$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final Color getAccentColor1() {
        return this.accentColor1$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final Color getAccentColor2() {
        return this.accentColor2$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final Color getHealthBarColor1() {
        return this.healthBarColor1$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final Color getHealthBarColor2() {
        return this.healthBarColor2$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final Color getTextColor() {
        return this.textColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final boolean getTextShadow() {
        return (Boolean)this.textShadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getGlow() {
        return (Boolean)this.glow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final int getGlowRadius() {
        return ((Number)this.glowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).intValue();
    }

    private final Color getGlowColor() {
        return this.glowColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final FontRenderer getTitleFont() {
        return (FontRenderer)this.titleFont$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    private final FontRenderer getLabelFont() {
        return (FontRenderer)this.labelFont$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12]);
    }

    private final float getFadeSpeed() {
        return ((Number)this.fadeSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).floatValue();
    }

    private final boolean getAbsorption() {
        return (Boolean)this.absorption$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final boolean getHealthFromSb() {
        return (Boolean)this.healthFromSb$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[15]);
    }

    private final float getAnimationSpeed() {
        return ((Number)this.animationSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).floatValue();
    }

    private final int getVanishDelay() {
        return ((Number)this.vanishDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17])).intValue();
    }

    private final void stepSpring(double target, double dt) {
        double k = 280.0;
        double c2 = 28.0;
        double f = -k * (this.springPos - target) - c2 * this.springVel;
        this.springVel += f * dt;
        this.springPos += this.springVel * dt;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @NotNull
    public Border drawElement() {
        EntityLivingBase entityLivingBase;
        EntityLivingBase entityLivingBase2 = KillAura.INSTANCE.getTarget();
        if (entityLivingBase2 == null) {
            entityLivingBase2 = AvocadoKillAura.INSTANCE.getTarget();
        }
        EntityLivingBase it = entityLivingBase = entityLivingBase2;
        boolean bl = false;
        EntityLivingBase killAuraTarget = it instanceof EntityPlayer ? entityLivingBase : null;
        boolean shouldRender = KillAura.INSTANCE.handleEvents() && KillAura.INSTANCE.getTarget() != null || AvocadoKillAura.INSTANCE.handleEvents() && AvocadoKillAura.INSTANCE.getTarget() != null || this.getMc().currentScreen instanceof GuiChat;
        EntityLivingBase entityLivingBase3 = killAuraTarget;
        if (entityLivingBase3 == null) {
            if (this.delayCounter >= this.getVanishDelay()) {
                entityLivingBase3 = this.getMc().thePlayer;
            } else {
                entityLivingBase3 = this.lastTarget;
                if (entityLivingBase3 == null) {
                    entityLivingBase3 = this.getMc().thePlayer;
                }
            }
        }
        EntityLivingBase target = entityLivingBase3;
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            ResourceLocation tex;
            boolean bl2 = false;
            long nowMs = System.currentTimeMillis();
            double dt = RangesKt.coerceIn((double)(nowMs - this.lastTimeMs) / 1000.0, 0.0, 0.05);
            this.lastTimeMs = nowMs;
            if (shouldRender) {
                this.delayCounter = 0;
            } else if (this.easingAlpha > 0.0f || this.delayCounter < this.getVanishDelay()) {
                int n = this.delayCounter;
                this.delayCounter = n + 1;
            }
            double targetAlpha = shouldRender ? 1.0 : (this.delayCounter >= this.getVanishDelay() ? 0.0 : (double)this.easingAlpha);
            this.easingAlpha = (float)AnimationUtil.INSTANCE.base(this.easingAlpha, targetAlpha, this.getAnimationSpeed());
            double springTarget = shouldRender ? 1.0 : 0.0;
            this.stepSpring(springTarget, dt);
            float sp = (float)RangesKt.coerceIn(this.springPos, -0.3, 1.3);
            if (this.easingAlpha < 0.01f && sp < 0.01f) {
                this.lastTarget = target;
                Border border = new Border(0.0f, 0.0f, this.PANEL_W, this.PANEL_H);
                return border;
            }
            EntityLivingBase entityLivingBase4 = target;
            Intrinsics.checkNotNull(entityLivingBase4);
            float targetHealth = EntityUtils.INSTANCE.getHealth(entityLivingBase4, this.getHealthFromSb(), this.getAbsorption());
            float maxHealth = target.getMaxHealth() + (this.getAbsorption() ? target.getAbsorptionAmount() : 0.0f);
            this.easingHealth += (targetHealth - this.easingHealth) / (float)Math.pow(2.0f, 10.0f - this.getFadeSpeed()) * (float)RenderUtils.INSTANCE.getDeltaTime();
            this.easingHealth = RangesKt.coerceIn(this.easingHealth, 0.0f, maxHealth);
            if (!Intrinsics.areEqual(target, this.lastTarget) || Math.abs(this.easingHealth - targetHealth) < 0.01f) {
                this.easingHealth = targetHealth;
            }
            float rawHurt = target.isEntityAlive() ? (float)target.hurtTime : 0.0f;
            this.easingHurtTime = MathExtensionsKt.lerpWith(RangesKt.rangeTo(this.easingHurtTime, rawHurt), (Number)RenderUtils.deltaTimeNormalized$default(RenderUtils.INSTANCE, 0, 1, null));
            float hurtOff = this.easingHurtTime * 0.7f;
            float alpha = this.easingAlpha;
            float faceLeft = this.EDGE;
            float faceTop = (this.PANEL_H - this.FACE_SIZE) / 2.0f;
            float textLeft = faceLeft + this.FACE_SIZE + this.PAD;
            float nameY = faceTop + 2.0f;
            float nameFontH = this.getTitleFont().FONT_HEIGHT;
            float barTop = nameY + nameFontH + 5.0f;
            float barLeft = textLeft;
            float barRight = this.PANEL_W - this.EDGE;
            float barWidth = barRight - barLeft;
            float cx = this.PANEL_W / 2.0f;
            float cy = this.PANEL_H / 2.0f;
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glTranslatef(cx, cy, 0.0f);
            GL11.glScalef(sp, sp, 1.0f);
            GL11.glTranslatef(-cx, -cy, 0.0f);
            float drawAlpha = RangesKt.coerceIn(this.easingAlpha * RangesKt.coerceIn(sp, 0.0f, 1.0f), 0.0f, 1.0f);
            if (this.getGlow() && drawAlpha > 0.01f) {
                GlowUtils.INSTANCE.drawGlow(3.0f, 3.0f, this.PANEL_W - 6.0f, this.PANEL_H - 2.0f, this.getGlowRadius(), ColorUtils.INSTANCE.withAlpha(this.getGlowColor(), RangesKt.coerceIn((int)((float)this.getGlowColor().getAlpha() * drawAlpha), 0, 255)));
            }
            Color a1 = this.getAccentColor1();
            Color bgColor = new Color(a1.getRed() / 6, a1.getGreen() / 6, a1.getBlue() / 6, RangesKt.coerceIn((int)((float)this.getBackgroundAlpha() * drawAlpha), 0, 255));
            RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, 3.0f, 3.0f, this.PANEL_W - 3.0f, this.PANEL_H - 3.0f, bgColor.getRGB(), this.getRoundedRectRadius(), null, 64, null);
            Render<Entity> renderer = this.getMc().getRenderManager().getEntityRenderObject(target);
            if (renderer != null && (tex = renderer.getEntityTexture(target)) != null) {
                Color hurtTint = new Color(255, RangesKt.coerceIn((int)((float)255 * (1.0f - this.easingHurtTime / 10.0f)), 0, 255), RangesKt.coerceIn((int)((float)255 * (1.0f - this.easingHurtTime / 10.0f)), 0, 255), RangesKt.coerceIn((int)((float)255 * drawAlpha), 0, 255));
                float fl = faceLeft + hurtOff;
                float ft = faceTop + hurtOff;
                float fs = this.FACE_SIZE - hurtOff * (float)2;
                RenderUtils this_$iv2 = RenderUtils.INSTANCE;
                boolean $i$f$withClipping = false;
                ClientUtils.INSTANCE.disableFastRender();
                OutlineUtils.checkSetupFBO();
                GL11.glPushMatrix();
                GlStateManager.disableAlpha();
                GL11.glEnable(2960);
                GL11.glStencilFunc(519, 1, 1);
                GL11.glStencilOp(7681, 7681, 7681);
                GL11.glStencilMask(1);
                GL11.glClear(1024);
                boolean bl3 = false;
                RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, fl, ft, fl + fs, ft + fs, 0, 8.0f, null, 64, null);
                GL11.glStencilFunc(514, 1, 1);
                GL11.glStencilOp(7680, 7680, 7680);
                GL11.glStencilMask(0);
                boolean bl4 = false;
                RenderUtils.INSTANCE.drawHead(tex, (int)fl, (int)ft, 8.0f, 8.0f, 8, 8, (int)fs, (int)fs, 64.0f, 64.0f, hurtTint);
                GL11.glStencilMask(255);
                GL11.glDisable(2960);
                GlStateManager.enableAlpha();
                GL11.glPopMatrix();
            }
            int accentRgb = ColorUtils.INSTANCE.withAlpha(this.getAccentColor2(), RangesKt.coerceIn((int)((float)this.getAccentColor2().getAlpha() * drawAlpha), 0, 255)).getRGB();
            int textRgb = ColorUtils.INSTANCE.withAlpha(this.getTextColor(), RangesKt.coerceIn((int)((float)this.getTextColor().getAlpha() * drawAlpha), 0, 255)).getRGB();
            String string = target.getName();
            if (string == null) {
                string = "";
            }
            String name = string;
            int maxNameW = (int)(barRight - textLeft);
            int nameW = RangesKt.coerceAtMost(this.getTitleFont().getStringWidth(name), maxNameW);
            this.getTitleFont().drawString(name, textLeft, nameY, accentRgb, this.getTextShadow());
            Color barBgColor = new Color(0, 0, 0, RangesKt.coerceIn((int)((float)90 * drawAlpha), 0, 255));
            RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, barLeft, barTop, barLeft + barWidth, barTop + this.BAR_H, barBgColor.getRGB(), 3.0f, null, 64, null);
            float ratio = RangesKt.coerceIn(this.easingHealth / maxHealth, 0.0f, 1.0f);
            float fillW = RangesKt.coerceAtLeast(ratio * barWidth, 0.0f);
            if (fillW > 0.0f) {
                Color c1 = ColorUtils.INSTANCE.withAlpha(this.getHealthBarColor1(), RangesKt.coerceIn((int)((float)this.getHealthBarColor1().getAlpha() * drawAlpha), 0, 255));
                Color c2 = ColorUtils.INSTANCE.withAlpha(this.getHealthBarColor2(), RangesKt.coerceIn((int)((float)this.getHealthBarColor2().getAlpha() * drawAlpha), 0, 255));
                RenderUtils this_$iv3 = RenderUtils.INSTANCE;
                boolean $i$f$withClipping = false;
                ClientUtils.INSTANCE.disableFastRender();
                OutlineUtils.checkSetupFBO();
                GL11.glPushMatrix();
                GlStateManager.disableAlpha();
                GL11.glEnable(2960);
                GL11.glStencilFunc(519, 1, 1);
                GL11.glStencilOp(7681, 7681, 7681);
                GL11.glStencilMask(1);
                GL11.glClear(1024);
                boolean bl5 = false;
                RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, barLeft, barTop, barLeft + fillW, barTop + this.BAR_H, 0, 3.0f, null, 64, null);
                GL11.glStencilFunc(514, 1, 1);
                GL11.glStencilOp(7680, 7680, 7680);
                GL11.glStencilMask(0);
                boolean bl6 = false;
                RenderUtils.INSTANCE.drawGradientRect((int)barLeft, (int)barTop, (int)(barLeft + fillW), (int)(barTop + this.BAR_H), c1.getRGB(), c2.getRGB(), 0.0f);
                GL11.glStencilMask(255);
                GL11.glDisable(2960);
                GlStateManager.enableAlpha();
                GL11.glPopMatrix();
            }
            String string2 = "%.1f";
            Object[] objectArray = new Object[]{Float.valueOf(this.easingHealth)};
            String string3 = String.format(string2, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue(string3, "format(...)");
            String healthStr = string3;
            int healthStrW = this.getLabelFont().getStringWidth(healthStr);
            this.getLabelFont().drawString(healthStr, barLeft + barWidth - (float)healthStrW, barTop - (float)this.getLabelFont().FONT_HEIGHT - 1.0f, accentRgb, this.getTextShadow());
            GL11.glPopMatrix();
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        this.lastTarget = target;
        return new Border(0.0f, 0.0f, this.PANEL_W, this.PANEL_H);
    }

    private static final boolean glowRadius_delegate$lambda$0(Target this$0) {
        return this$0.getGlow();
    }

    private static final boolean glowColor_delegate$lambda$1(Target this$0) {
        return this$0.getGlow();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Target.class, "roundedRectRadius", "getRoundedRectRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "backgroundAlpha", "getBackgroundAlpha()I", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "accentColor1", "getAccentColor1()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "accentColor2", "getAccentColor2()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "healthBarColor1", "getHealthBarColor1()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "healthBarColor2", "getHealthBarColor2()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "textColor", "getTextColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "textShadow", "getTextShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "glow", "getGlow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "glowRadius", "getGlowRadius()I", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "glowColor", "getGlowColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "titleFont", "getTitleFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "labelFont", "getLabelFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "fadeSpeed", "getFadeSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "absorption", "getAbsorption()Z", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "healthFromSb", "getHealthFromSb()Z", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "animationSpeed", "getAnimationSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Target.class, "vanishDelay", "getVanishDelay()I", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

