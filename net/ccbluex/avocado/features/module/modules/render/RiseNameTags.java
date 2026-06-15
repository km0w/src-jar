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
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.features.module.modules.render.FreeCam;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.GlowUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010=\u001a\u0002092\u0006\u0010>\u001a\u000203H\u0002J\b\u0010?\u001a\u000209H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0007R\u001b\u0010\u001f\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0010R\u001b\u0010#\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b$\u0010\u0007R\u001b\u0010&\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b'\u0010\u0010R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,R\u000e\u0010/\u001a\u000200X\u0082\u000e\u00a2\u0006\u0002\n\u0000R!\u00101\u001a\b\u0012\u0004\u0012\u000203028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u00107\u001a\u0004\b4\u00105R\u0013\u00108\u001a\u000209\u00a2\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;\u00a8\u0006@"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/RiseNameTags;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "renderSelf", "", "getRenderSelf", "()Z", "renderSelf$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "bot", "getBot", "bot$delegate", "maxRenderDistance", "", "getMaxRenderDistance", "()I", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "onLook", "getOnLook", "onLook$delegate", "maxAngleDifference", "", "getMaxAngleDifference", "()F", "maxAngleDifference$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "thruBlocks", "getThruBlocks", "thruBlocks$delegate", "backgroundAlpha", "getBackgroundAlpha", "backgroundAlpha$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "glow", "getGlow", "glow$delegate", "glowRadius", "getGlowRadius", "glowRadius$delegate", "glowColor", "Ljava/awt/Color;", "getGlowColor", "()Ljava/awt/Color;", "glowColor$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "maxRenderDistanceSq", "", "entities", "", "Lnet/minecraft/entity/EntityLivingBase;", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "renderNameTag", "entity", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRiseNameTags.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RiseNameTags.kt\nnet/ccbluex/avocado/features/module/modules/render/RiseNameTags\n+ 2 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,174:1\n65#2,2:175\n22#3,7:177\n*S KotlinDebug\n*F\n+ 1 RiseNameTags.kt\nnet/ccbluex/avocado/features/module/modules/render/RiseNameTags\n*L\n53#1:175,2\n58#1:177,7\n*E\n"})
public final class RiseNameTags
extends Module {
    @NotNull
    public static final RiseNameTags INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue renderSelf$delegate;
    @NotNull
    private static final BoolValue bot$delegate;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final BoolValue thruBlocks$delegate;
    @NotNull
    private static final IntValue backgroundAlpha$delegate;
    @NotNull
    private static final BoolValue glow$delegate;
    @NotNull
    private static final IntValue glowRadius$delegate;
    @NotNull
    private static final ColorValue glowColor$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final EntityLookup entities$delegate;
    @NotNull
    private static final Unit onRender3D;

    private RiseNameTags() {
        super("RiseNameTags", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getRenderSelf() {
        return (Boolean)renderSelf$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getBot() {
        return (Boolean)bot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final boolean getThruBlocks() {
        return (Boolean)thruBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final int getBackgroundAlpha() {
        return ((Number)backgroundAlpha$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final boolean getGlow() {
        return (Boolean)glow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final int getGlowRadius() {
        return ((Number)glowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).intValue();
    }

    private final Color getGlowColor() {
        return glowColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final Collection<EntityLivingBase> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private final void renderNameTag(EntityLivingBase entity) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        RenderManager renderManager = this.getMc().getRenderManager();
        GameFontRenderer font = Fonts.INSTANCE.getGoogleSansBold35();
        String string = entity.getDisplayName().getUnformattedText();
        if (string == null) {
            return;
        }
        String name = string;
        String healthText = String.valueOf((int)EntityUtils.getHealth$default(EntityUtils.INSTANCE, entity, false, false, 6, null));
        GL11.glPushMatrix();
        Object object = new int[]{2896, 2929};
        RenderUtils.INSTANCE.disableGlCap((int)object);
        RenderUtils.INSTANCE.enableGlCap(3042);
        GL11.glBlendFunc(770, 771);
        Vec3 vec3 = PlayerExtensionKt.interpolatedPosition$default(entity, PlayerExtensionKt.getLastTickPos(entity), null, 2, null);
        Intrinsics.checkNotNull(renderManager);
        object = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1((Vec3)object);
        double y = MathExtensionsKt.component2((Vec3)object);
        double z = MathExtensionsKt.component3((Vec3)object);
        GL11.glTranslated(x, y + (double)entity.getEyeHeight() + 0.55, z);
        GL11.glRotatef(-renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(renderManager.playerViewX * (this.getMc().gameSettings.thirdPersonView == 2 ? -1.0f : 1.0f), 1.0f, 0.0f, 0.0f);
        float distance = player.getDistanceToEntity(entity);
        float scale = RangesKt.coerceAtLeast(distance / 4.0f, 1.0f) / 150.0f * 2.0f;
        GL11.glScalef(-scale, -scale, scale);
        int nameWidth = font.getStringWidth(name);
        int healthWidth = font.getStringWidth(healthText);
        int maxWidth = Math.max(nameWidth, healthWidth) + 10;
        int height = font.FONT_HEIGHT * 2 + 6;
        float left = (float)(-maxWidth) / 2.0f;
        float top = (float)(-height) / 2.0f;
        if (this.getGlow()) {
            GL11.glDisable(3553);
            GlowUtils.INSTANCE.drawGlow(left, top, maxWidth, height, this.getGlowRadius(), this.getGlowColor());
            GL11.glEnable(3553);
        }
        GL11.glDisable(3553);
        RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, left, top, -left, -top, new Color(0, 0, 0, this.getBackgroundAlpha()).getRGB(), 5.0f, null, 64, null);
        GL11.glEnable(3553);
        font.drawString(name, (float)(-nameWidth) / 2.0f, top + 2.0f, new Color(103, 216, 230).getRGB(), false);
        font.drawString(healthText, (float)(-healthWidth) / 2.0f, top + (float)font.FONT_HEIGHT + 4.0f, Color.WHITE.getRGB(), false);
        RenderUtils.INSTANCE.resetCaps();
        GL11.glPopMatrix();
    }

    @Override
    public void onDisable() {
        GlowUtils.INSTANCE.clearCache();
    }

    private static final Unit maxRenderDistance_delegate$lambda$0(int value) {
        maxRenderDistanceSq = (double)value * (double)value;
        return Unit.INSTANCE;
    }

    private static final boolean maxAngleDifference_delegate$lambda$1() {
        return INSTANCE.getOnLook();
    }

    private static final boolean glowRadius_delegate$lambda$2() {
        return INSTANCE.getGlow();
    }

    private static final boolean glowColor_delegate$lambda$3() {
        return INSTANCE.getGlow();
    }

    private static final boolean entities_delegate$lambda$4(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getBot() || !AntiBot.INSTANCE.isBot(it);
    }

    private static final boolean entities_delegate$lambda$5(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$6(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !INSTANCE.getOnLook() || EntityUtils.INSTANCE.isLookingOnEntities(it, INSTANCE.getMaxAngleDifference());
    }

    private static final boolean entities_delegate$lambda$7(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$8(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getThruBlocks() || RotationUtils.INSTANCE.isEntityHeightVisible(it);
    }

    private static final boolean entities_delegate$lambda$9(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onRender3D$lambda$10(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (RiseNameTags.INSTANCE.getMc().theWorld == null || RiseNameTags.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        GL11.glPushAttrib(8192);
        GL11.glPushMatrix();
        GL11.glDisable(2896);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        for (EntityLivingBase entity : INSTANCE.getEntities()) {
            boolean renderingSelf;
            boolean bl = renderingSelf = entity instanceof EntityPlayerSP && (RiseNameTags.INSTANCE.getMc().gameSettings.thirdPersonView != 0 || FreeCam.INSTANCE.handleEvents());
            if ((!renderingSelf || !INSTANCE.getRenderSelf()) && !EntityUtils.INSTANCE.isSelected(entity, false)) continue;
            double distanceSq = RiseNameTags.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(entity);
            if (renderingSelf) {
                FreeCam.INSTANCE.restoreOriginalPosition();
            }
            if (distanceSq <= maxRenderDistanceSq) {
                INSTANCE.renderNameTag(entity);
            }
            if (!renderingSelf) continue;
            FreeCam.INSTANCE.useModifiedPosition();
        }
        GL11.glPopMatrix();
        GL11.glPopAttrib();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "renderSelf", "getRenderSelf()Z", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "bot", "getBot()Z", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "thruBlocks", "getThruBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "backgroundAlpha", "getBackgroundAlpha()I", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "glow", "getGlow()Z", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "glowRadius", "getGlowRadius()I", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "glowColor", "getGlowColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(RiseNameTags.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new RiseNameTags();
        renderSelf$delegate = Configurable.boolean$default(INSTANCE, "RenderSelf", false, null, 4, null);
        bot$delegate = Configurable.boolean$default(INSTANCE, "Bots", true, null, 4, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 50, new IntRange(1, 200), null, null, 24, null).onChanged(RiseNameTags::maxRenderDistance_delegate$lambda$0);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 90.0f, RangesKt.rangeTo(5.0f, 90.0f), null, RiseNameTags::maxAngleDifference_delegate$lambda$1, 8, null);
        thruBlocks$delegate = Configurable.boolean$default(INSTANCE, "ThruBlocks", true, null, 4, null);
        backgroundAlpha$delegate = Configurable.int$default(INSTANCE, "BackgroundAlpha", 100, new IntRange(0, 255), null, null, 24, null);
        glow$delegate = Configurable.boolean$default(INSTANCE, "Glow", true, null, 4, null);
        glowRadius$delegate = Configurable.int$default(INSTANCE, "GlowRadius", 12, new IntRange(4, 40), null, RiseNameTags::glowRadius_delegate$lambda$2, 8, null);
        glowColor$delegate = Configurable.color$default((Configurable)INSTANCE, "GlowColor", new Color(0, 0, 0, 160), false, RiseNameTags::glowColor_delegate$lambda$3, 4, null);
        maxRenderDistanceSq = (double)INSTANCE.getMaxRenderDistance() * (double)INSTANCE.getMaxRenderDistance();
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        entities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityLivingBase.class, updateCycle$iv, null, 8, null).filter(arg_0 -> RiseNameTags.entities_delegate$lambda$5(RiseNameTags::entities_delegate$lambda$4, arg_0)).filter(arg_0 -> RiseNameTags.entities_delegate$lambda$7(RiseNameTags::entities_delegate$lambda$6, arg_0)).filter(arg_0 -> RiseNameTags.entities_delegate$lambda$9(RiseNameTags::entities_delegate$lambda$8, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Render3DEvent, Unit> action$iv = RiseNameTags::onRender3D$lambda$10;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

