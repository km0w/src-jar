/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.features.module.modules.render.ESP;
import net.ccbluex.avocado.features.module.modules.render.FreeCam;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010|\u001a\u00020x2\u0006\u0010}\u001a\u00020r2\u0006\u0010~\u001a\u00020\u00052\u0006\u0010\u007f\u001a\u00020\u001aH\u0002J\u0011\u0010\u0080\u0001\u001a\u00020\u001a2\u0006\u0010}\u001a\u00020rH\u0002J\u0010\u0010\u0081\u0001\u001a\u00020\u00052\u0007\u0010}\u001a\u00030\u0082\u0001R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001cR\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u001b\u00101\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b2\u0010\u0007R\u001b\u00104\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b5\u0010\u0007R\u001b\u00107\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b8\u0010\u0007R\u001b\u0010:\u001a\u00020;8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b<\u0010=R\u001b\u0010@\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bB\u0010CR\u001b\u0010F\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\t\u001a\u0004\bG\u0010\u0007R\u001b\u0010I\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010\t\u001a\u0004\bJ\u0010\u0007R\u001b\u0010L\u001a\u00020M8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bN\u0010OR\u001b\u0010R\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bT\u0010\t\u001a\u0004\bS\u0010\u0007R\u001b\u0010U\u001a\u00020M8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bW\u0010Q\u001a\u0004\bV\u0010OR\u001b\u0010X\u001a\u00020Y8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\bZ\u0010[R\u001b\u0010^\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b`\u0010\t\u001a\u0004\b_\u0010\u0007R\u001b\u0010a\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bc\u0010E\u001a\u0004\bb\u0010CR\u001b\u0010d\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bf\u0010\t\u001a\u0004\be\u0010\u0007R\u001e\u0010i\u001a\u00020h2\u0006\u0010g\u001a\u00020h@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\bj\u0010kR\u000e\u0010l\u001a\u00020mX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020oX\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010p\u001a\b\u0012\u0004\u0012\u00020r0q8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bs\u0010tR\u0013\u0010w\u001a\u00020x\u00a2\u0006\n\n\u0002\u0010{\u001a\u0004\by\u0010z\u00a8\u0006\u0083\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/NameTags;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "renderSelf", "", "getRenderSelf", "()Z", "renderSelf$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "health", "getHealth", "health$delegate", "healthFromScoreboard", "getHealthFromScoreboard", "healthFromScoreboard$delegate", "absorption", "getAbsorption", "absorption$delegate", "roundedHealth", "getRoundedHealth", "roundedHealth$delegate", "healthPrefix", "getHealthPrefix", "healthPrefix$delegate", "healthPrefixText", "", "getHealthPrefixText", "()Ljava/lang/String;", "healthPrefixText$delegate", "Lnet/ccbluex/avocado/config/TextValue;", "healthSuffix", "getHealthSuffix", "healthSuffix$delegate", "healthSuffixText", "getHealthSuffixText", "healthSuffixText$delegate", "ping", "getPing", "ping$delegate", "healthBar", "getHealthBar", "healthBar$delegate", "distance", "getDistance", "distance$delegate", "armor", "getArmor", "armor$delegate", "bot", "getBot", "bot$delegate", "potion", "getPotion", "potion$delegate", "clearNames", "getClearNames", "clearNames$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "scale", "", "getScale", "()F", "scale$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "fontShadow", "getFontShadow", "fontShadow$delegate", "background", "getBackground", "background$delegate", "backgroundColor", "Ljava/awt/Color;", "getBackgroundColor", "()Ljava/awt/Color;", "backgroundColor$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "border", "getBorder", "border$delegate", "borderColor", "getBorderColor", "borderColor$delegate", "maxRenderDistance", "", "getMaxRenderDistance", "()I", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "onLook", "getOnLook", "onLook$delegate", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "thruBlocks", "getThruBlocks", "thruBlocks$delegate", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "inventoryBackground", "Lnet/minecraft/util/ResourceLocation;", "decimalFormat", "Ljava/text/DecimalFormat;", "entities", "", "Lnet/minecraft/entity/EntityLivingBase;", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "renderNameTag", "entity", "isRenderingSelf", "name", "getHealthString", "shouldRenderNameTags", "Lnet/minecraft/entity/Entity;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNameTags.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NameTags.kt\nnet/ccbluex/avocado/features/module/modules/render/NameTags\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,343:1\n1557#2:344\n1628#2,3:345\n774#2:348\n865#2,2:349\n65#3,2:351\n22#4,7:353\n*S KotlinDebug\n*F\n+ 1 NameTags.kt\nnet/ccbluex/avocado/features/module/modules/render/NameTags\n*L\n264#1:344\n264#1:345,3\n264#1:348\n264#1:349,2\n91#1:351,2\n96#1:353,7\n*E\n"})
public final class NameTags
extends Module {
    @NotNull
    public static final NameTags INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue renderSelf$delegate;
    @NotNull
    private static final BoolValue health$delegate;
    @NotNull
    private static final BoolValue healthFromScoreboard$delegate;
    @NotNull
    private static final BoolValue absorption$delegate;
    @NotNull
    private static final BoolValue roundedHealth$delegate;
    @NotNull
    private static final BoolValue healthPrefix$delegate;
    @NotNull
    private static final TextValue healthPrefixText$delegate;
    @NotNull
    private static final BoolValue healthSuffix$delegate;
    @NotNull
    private static final TextValue healthSuffixText$delegate;
    @NotNull
    private static final BoolValue ping$delegate;
    @NotNull
    private static final BoolValue healthBar$delegate;
    @NotNull
    private static final BoolValue distance$delegate;
    @NotNull
    private static final BoolValue armor$delegate;
    @NotNull
    private static final BoolValue bot$delegate;
    @NotNull
    private static final BoolValue potion$delegate;
    @NotNull
    private static final BoolValue clearNames$delegate;
    @NotNull
    private static final FontValue font$delegate;
    @NotNull
    private static final FloatValue scale$delegate;
    @NotNull
    private static final BoolValue fontShadow$delegate;
    @NotNull
    private static final BoolValue background$delegate;
    @NotNull
    private static final ColorValue backgroundColor$delegate;
    @NotNull
    private static final BoolValue border$delegate;
    @NotNull
    private static final ColorValue borderColor$delegate;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final BoolValue thruBlocks$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final ResourceLocation inventoryBackground;
    @NotNull
    private static final DecimalFormat decimalFormat;
    @NotNull
    private static final EntityLookup entities$delegate;
    @NotNull
    private static final Unit onRender3D;

    private NameTags() {
        super("NameTags", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getRenderSelf() {
        return (Boolean)renderSelf$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getHealth() {
        return (Boolean)health$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getHealthFromScoreboard() {
        return (Boolean)healthFromScoreboard$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getAbsorption() {
        return (Boolean)absorption$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getRoundedHealth() {
        return (Boolean)roundedHealth$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getHealthPrefix() {
        return (Boolean)healthPrefix$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final String getHealthPrefixText() {
        return (String)healthPrefixText$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    private final boolean getHealthSuffix() {
        return (Boolean)healthSuffix$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final String getHealthSuffixText() {
        return (String)healthSuffixText$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8]);
    }

    private final boolean getPing() {
        return (Boolean)ping$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getHealthBar() {
        return (Boolean)healthBar$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getDistance() {
        return (Boolean)distance$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getArmor() {
        return (Boolean)armor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final boolean getBot() {
        return (Boolean)bot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    private final boolean getPotion() {
        return (Boolean)potion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final boolean getClearNames() {
        return (Boolean)clearNames$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[15]);
    }

    private final FontRenderer getFont() {
        return (FontRenderer)font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16]);
    }

    private final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17])).floatValue();
    }

    private final boolean getFontShadow() {
        return (Boolean)fontShadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[18]);
    }

    private final boolean getBackground() {
        return (Boolean)background$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    private final Color getBackgroundColor() {
        return backgroundColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    private final boolean getBorder() {
        return (Boolean)border$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[21]);
    }

    private final Color getBorderColor() {
        return borderColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[22]);
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[23])).intValue();
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[24]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[25])).floatValue();
    }

    private final boolean getThruBlocks() {
        return (Boolean)thruBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[26]);
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2.0) : value;
    }

    private final Collection<EntityLivingBase> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[27]);
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    /*
     * WARNING - void declaration
     */
    private final void renderNameTag(EntityLivingBase entity, boolean isRenderingSelf, String name) {
        Color bgColor;
        Color color;
        String distanceText;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        FontRenderer fontRenderer = this.getFont();
        GL11.glPushMatrix();
        RenderManager renderManager = this.getMc().getRenderManager();
        float rotateX = this.getMc().gameSettings.thirdPersonView == 2 ? -1.0f : 1.0f;
        Vec3 vec3 = PlayerExtensionKt.interpolatedPosition$default(entity, PlayerExtensionKt.getLastTickPos(entity), null, 2, null);
        Intrinsics.checkNotNull(renderManager);
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1(vec32);
        double y = MathExtensionsKt.component2(vec32);
        double z = MathExtensionsKt.component3(vec32);
        GL11.glTranslated(x, y + (double)entity.getEyeHeight() + 0.55, z);
        GL11.glRotatef(-renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(renderManager.playerViewX * rotateX, 1.0f, 0.0f, 0.0f);
        int[] nArray = new int[]{2896, 2929};
        RenderUtils.INSTANCE.disableGlCap(nArray);
        RenderUtils.INSTANCE.enableGlCap(3042);
        GL11.glBlendFunc(770, 771);
        boolean bot = AntiBot.INSTANCE.isBot(entity);
        String nameColor = bot ? "\u00a73" : (entity.isInvisible() ? "\u00a76" : (entity.isSneaking() ? "\u00a74" : "\u00a77"));
        int playerPing = entity instanceof EntityPlayer ? PlayerExtensionKt.getPing((EntityPlayer)entity) : 0;
        float playerDistance = thePlayer.getDistanceToEntity(entity);
        String string = distanceText = this.getDistance() && !isRenderingSelf ? "\u00a77" + MathKt.roundToInt(playerDistance) + " m " : "";
        String pingText = this.getPing() && entity instanceof EntityPlayer ? "\u00a77[" + (playerPing > 200 ? "\u00a7c" : (playerPing > 100 ? "\u00a7e" : "\u00a7a")) + playerPing + "ms\u00a77] " : "";
        String healthText = this.getHealth() ? " " + this.getHealthString(entity) : "";
        String botText = bot ? " \u00a7c\u00a7lBot" : "";
        String text = distanceText + pingText + nameColor + name + healthText + botText;
        if (entity.getHealth() <= 0.0f) {
            color = new Color(255, 0, 0);
        } else {
            float healthRatio = RangesKt.coerceIn(EntityUtils.getHealth$default(EntityUtils.INSTANCE, entity, this.getHealthFromScoreboard(), false, 4, null) / entity.getMaxHealth(), 0.0f, 1.0f);
            int red = (int)((float)255 * (1.0f - healthRatio));
            int green = (int)((float)255 * healthRatio);
            color = new Color(red, green, 0);
        }
        Color healthColor = color;
        float scale = RangesKt.coerceAtLeast(playerDistance / 4.0f, 1.0f) / 150.0f * this.getScale();
        GL11.glScalef(-scale, -scale, scale);
        float width = (float)fontRenderer.getStringWidth(text) * 0.5f;
        fontRenderer.drawString(text, 1.0f + -width, Intrinsics.areEqual(fontRenderer, Fonts.INSTANCE.getMinecraftFont()) ? 1.0f : 1.5f, 0xFFFFFF, this.getFontShadow());
        float dist = width + 4.0f - (-width - 2.0f);
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        Color color2 = bgColor = this.getBackground() ? this.getBackgroundColor() : new Color(0, 0, 0, 0);
        if (this.getBorder()) {
            RenderUtils.INSTANCE.quickDrawBorderedRect(-width - 2.0f, -2.0f, width + 4.0f, (float)fontRenderer.FONT_HEIGHT + 2.0f + (this.getHealthBar() ? 2.0f : 0.0f), 2.0f, this.getBorderColor().getRGB(), bgColor.getRGB());
        } else {
            RenderUtils.INSTANCE.quickDrawRect(-width - 2.0f, -2.0f, width + 4.0f, (float)fontRenderer.FONT_HEIGHT + 2.0f + (this.getHealthBar() ? 2.0f : 0.0f), bgColor.getRGB());
        }
        if (this.getHealthBar()) {
            RenderUtils.INSTANCE.quickDrawRect(-width - 2.0f, (float)fontRenderer.FONT_HEIGHT + 3.0f, -width - 2.0f + dist, (float)fontRenderer.FONT_HEIGHT + 4.0f, new Color(50, 50, 50).getRGB());
            RenderUtils.INSTANCE.quickDrawRect(-width - 2.0f, (float)fontRenderer.FONT_HEIGHT + 3.0f, -width - 2.0f + dist * RangesKt.coerceIn(EntityUtils.getHealth$default(EntityUtils.INSTANCE, entity, this.getHealthFromScoreboard(), false, 4, null) / entity.getMaxHealth(), 0.0f, 1.0f), (float)fontRenderer.FONT_HEIGHT + 4.0f, healthColor.getRGB());
        }
        GL11.glEnable(3553);
        fontRenderer.drawString(text, 1.0f + -width, Intrinsics.areEqual(fontRenderer, Fonts.INSTANCE.getMinecraftFont()) ? 1.0f : 1.5f, Color.white.getRGB(), this.getFontShadow());
        boolean foundPotion = false;
        if (this.getPotion() && entity instanceof EntityPlayer) {
            void $this$filterTo$iv$iv;
            void $this$filter$iv;
            Potion it;
            void $this$mapTo$iv$iv;
            Collection<PotionEffect> collection = ((EntityPlayer)entity).getActivePotionEffects();
            Intrinsics.checkNotNullExpressionValue(collection, "getActivePotionEffects(...)");
            Iterable $this$map$iv = collection;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                PotionEffect potionEffect = (PotionEffect)item$iv$iv;
                Collection collection2 = destination$iv$iv;
                boolean bl = false;
                collection2.add(Potion.potionTypes[((PotionEffect)((Object)it)).getPotionID()]);
            }
            $this$map$iv = (List)destination$iv$iv;
            boolean $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                it = (Potion)element$iv$iv;
                boolean bl = false;
                if (!it.hasStatusIcon()) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List potions = (List)destination$iv$iv;
            if (!((Collection)potions).isEmpty()) {
                foundPotion = true;
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.disableLighting();
                GlStateManager.enableTexture2D();
                int minX = potions.size() * -20 / 2;
                GL11.glPushMatrix();
                GlStateManager.enableRescaleNormal();
                Iterator iterator2 = ((Iterable)potions).iterator();
                int n = 0;
                while (iterator2.hasNext()) {
                    int index = n++;
                    Potion potion = (Potion)iterator2.next();
                    GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                    this.getMc().getTextureManager().bindTexture(inventoryBackground);
                    int i1 = potion.getStatusIconIndex();
                    RenderUtils.INSTANCE.drawTexturedModalRect(minX + index * 20, -22, 0 + i1 % 8 * 18, 198 + i1 / 8 * 18, 18, 18, 0.0f);
                }
                GlStateManager.disableRescaleNormal();
                GL11.glPopMatrix();
                GlStateManager.enableAlpha();
                GlStateManager.disableBlend();
                GlStateManager.enableTexture2D();
            }
        }
        if (this.getArmor() && entity instanceof EntityPlayer) {
            RenderHelper.enableGUIStandardItemLighting();
            for (int index = 0; index < 5; ++index) {
                ItemStack itemStack;
                if (((EntityPlayer)entity).getEquipmentInSlot(index) == null) continue;
                this.getMc().getRenderItem().zLevel = -147.0f;
                this.getMc().getRenderItem().renderItemAndEffectIntoGUI(itemStack, -50 + index * 20, this.getPotion() && foundPotion ? -42 : -22);
            }
            RenderHelper.disableStandardItemLighting();
            GlStateManager.enableAlpha();
            GlStateManager.disableBlend();
            GlStateManager.enableTexture2D();
        }
        RenderUtils.INSTANCE.resetCaps();
        GlStateManager.resetColor();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
    }

    private final String getHealthString(EntityLivingBase entity) {
        String prefix = this.getHealthPrefix() ? this.getHealthPrefixText() : "";
        String suffix = this.getHealthSuffix() ? this.getHealthSuffixText() : "";
        float result2 = EntityUtils.INSTANCE.getHealth(entity, this.getHealthFromScoreboard(), this.getAbsorption());
        float healthPercentage = RangesKt.coerceIn(EntityUtils.getHealth$default(EntityUtils.INSTANCE, entity, this.getHealthFromScoreboard(), false, 4, null) / entity.getMaxHealth(), 0.0f, 1.0f);
        String healthColor = entity.getHealth() <= 0.0f ? "\u00a74" : ((double)healthPercentage >= 0.75 ? "\u00a7a" : ((double)healthPercentage >= 0.5 ? "\u00a7e" : ((double)healthPercentage >= 0.25 ? "\u00a76" : "\u00a7c")));
        return healthColor + prefix + (this.getRoundedHealth() ? Integer.valueOf(MathKt.roundToInt(result2)) : decimalFormat.format(Float.valueOf(result2))) + suffix;
    }

    public final boolean shouldRenderNameTags(@NotNull Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return this.handleEvents() && entity instanceof EntityLivingBase && (ESP.INSTANCE.handleEvents() && ESP.INSTANCE.getRenderNameTags() || EntityUtils.INSTANCE.isSelected(entity, false) && (this.getBot() || !AntiBot.INSTANCE.isBot((EntityLivingBase)entity)));
    }

    private static final boolean healthFromScoreboard_delegate$lambda$0() {
        return INSTANCE.getHealth();
    }

    private static final boolean absorption_delegate$lambda$1() {
        return INSTANCE.getHealth() || INSTANCE.getHealthBar();
    }

    private static final boolean roundedHealth_delegate$lambda$2() {
        return INSTANCE.getHealth();
    }

    private static final boolean healthPrefix_delegate$lambda$3() {
        return INSTANCE.getHealth();
    }

    private static final boolean healthPrefixText_delegate$lambda$4() {
        return INSTANCE.getHealth() && INSTANCE.getHealthPrefix();
    }

    private static final boolean healthSuffix_delegate$lambda$5() {
        return INSTANCE.getHealth();
    }

    private static final boolean healthSuffixText_delegate$lambda$6() {
        return INSTANCE.getHealth() && INSTANCE.getHealthSuffix();
    }

    private static final boolean backgroundColor_delegate$lambda$7() {
        return INSTANCE.getBackground();
    }

    private static final boolean borderColor_delegate$lambda$8() {
        return INSTANCE.getBorder();
    }

    private static final Unit maxRenderDistance_delegate$lambda$9(int value) {
        INSTANCE.setMaxRenderDistanceSq(Math.pow(value, 2));
        return Unit.INSTANCE;
    }

    private static final boolean maxAngleDifference_delegate$lambda$10() {
        return INSTANCE.getOnLook();
    }

    private static final boolean entities_delegate$lambda$11(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getBot() || !AntiBot.INSTANCE.isBot(it);
    }

    private static final boolean entities_delegate$lambda$12(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$13(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !INSTANCE.getOnLook() || EntityUtils.INSTANCE.isLookingOnEntities(it, INSTANCE.getMaxAngleDifference());
    }

    private static final boolean entities_delegate$lambda$14(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$15(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getThruBlocks() || RotationUtils.INSTANCE.isEntityHeightVisible(it);
    }

    private static final boolean entities_delegate$lambda$16(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onRender3D$lambda$17(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (NameTags.INSTANCE.getMc().theWorld == null || NameTags.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        GL11.glPushAttrib(8192);
        GL11.glPushMatrix();
        GL11.glDisable(2896);
        GL11.glDisable(2929);
        GL11.glEnable(2848);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        for (EntityLivingBase entity : INSTANCE.getEntities()) {
            boolean isRenderingSelf;
            boolean bl = isRenderingSelf = entity instanceof EntityPlayerSP && (NameTags.INSTANCE.getMc().gameSettings.thirdPersonView != 0 || FreeCam.INSTANCE.handleEvents());
            if ((!isRenderingSelf || !INSTANCE.getRenderSelf()) && !EntityUtils.INSTANCE.isSelected(entity, false) || entity.getDisplayName().getUnformattedText() == null) continue;
            double distanceSquared = NameTags.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(entity);
            if (isRenderingSelf) {
                FreeCam.INSTANCE.restoreOriginalPosition();
            }
            if (distanceSquared <= maxRenderDistanceSq) {
                String name;
                INSTANCE.renderNameTag(entity, isRenderingSelf, INSTANCE.getClearNames() ? ColorUtils.INSTANCE.stripColor(name) : name);
            }
            if (!isRenderingSelf) continue;
            FreeCam.INSTANCE.useModifiedPosition();
        }
        GL11.glDisable(3042);
        GL11.glDisable(2848);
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
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NameTags.class, "renderSelf", "getRenderSelf()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "health", "getHealth()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "healthFromScoreboard", "getHealthFromScoreboard()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "absorption", "getAbsorption()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "roundedHealth", "getRoundedHealth()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "healthPrefix", "getHealthPrefix()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "healthPrefixText", "getHealthPrefixText()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "healthSuffix", "getHealthSuffix()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "healthSuffixText", "getHealthSuffixText()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "ping", "getPing()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "healthBar", "getHealthBar()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "distance", "getDistance()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "armor", "getArmor()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "bot", "getBot()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "potion", "getPotion()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "clearNames", "getClearNames()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "fontShadow", "getFontShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "background", "getBackground()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "backgroundColor", "getBackgroundColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "border", "getBorder()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "borderColor", "getBorderColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "thruBlocks", "getThruBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameTags.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new NameTags();
        renderSelf$delegate = Configurable.boolean$default(INSTANCE, "RenderSelf", false, null, 4, null);
        health$delegate = Configurable.boolean$default(INSTANCE, "Health", true, null, 4, null);
        healthFromScoreboard$delegate = INSTANCE.boolean("HealthFromScoreboard", false, NameTags::healthFromScoreboard_delegate$lambda$0);
        absorption$delegate = INSTANCE.boolean("Absorption", false, NameTags::absorption_delegate$lambda$1);
        roundedHealth$delegate = INSTANCE.boolean("RoundedHealth", true, NameTags::roundedHealth_delegate$lambda$2);
        healthPrefix$delegate = INSTANCE.boolean("HealthPrefix", false, NameTags::healthPrefix_delegate$lambda$3);
        healthPrefixText$delegate = INSTANCE.text("HealthPrefixText", "", NameTags::healthPrefixText_delegate$lambda$4);
        healthSuffix$delegate = INSTANCE.boolean("HealthSuffix", true, NameTags::healthSuffix_delegate$lambda$5);
        healthSuffixText$delegate = INSTANCE.text("HealthSuffixText", " HP", NameTags::healthSuffixText_delegate$lambda$6);
        ping$delegate = Configurable.boolean$default(INSTANCE, "Ping", false, null, 4, null);
        healthBar$delegate = Configurable.boolean$default(INSTANCE, "Bar", true, null, 4, null);
        distance$delegate = Configurable.boolean$default(INSTANCE, "Distance", false, null, 4, null);
        armor$delegate = Configurable.boolean$default(INSTANCE, "Armor", true, null, 4, null);
        bot$delegate = Configurable.boolean$default(INSTANCE, "Bots", true, null, 4, null);
        potion$delegate = Configurable.boolean$default(INSTANCE, "Potions", true, null, 4, null);
        clearNames$delegate = Configurable.boolean$default(INSTANCE, "ClearNames", false, null, 4, null);
        font$delegate = Configurable.font$default(INSTANCE, "Font", Fonts.INSTANCE.getFontRegular40(), null, 4, null);
        scale$delegate = Configurable.float$default(INSTANCE, "Scale", 1.0f, RangesKt.rangeTo(1.0f, 4.0f), null, null, 24, null);
        fontShadow$delegate = Configurable.boolean$default(INSTANCE, "Shadow", true, null, 4, null);
        background$delegate = Configurable.boolean$default(INSTANCE, "Background", true, null, 4, null);
        Configurable configurable = INSTANCE;
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        backgroundColor$delegate = Configurable.color$default(configurable, "BackgroundColor", ColorUtils.INSTANCE.withAlpha(color, 70), false, NameTags::backgroundColor_delegate$lambda$7, 4, null);
        border$delegate = Configurable.boolean$default(INSTANCE, "Border", true, null, 4, null);
        Configurable configurable2 = INSTANCE;
        Color color2 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color2, "BLACK");
        borderColor$delegate = Configurable.color$default(configurable2, "BorderColor", ColorUtils.INSTANCE.withAlpha(color2, 100), false, NameTags::borderColor_delegate$lambda$8, 4, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 50, new IntRange(1, 200), null, null, 24, null).onChanged(NameTags::maxRenderDistance_delegate$lambda$9);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 90.0f, RangesKt.rangeTo(5.0f, 90.0f), null, NameTags::maxAngleDifference_delegate$lambda$10, 8, null);
        thruBlocks$delegate = Configurable.boolean$default(INSTANCE, "ThruBlocks", true, null, 4, null);
        inventoryBackground = new ResourceLocation("textures/gui/container/inventory.png");
        decimalFormat = new DecimalFormat("##0.00", new DecimalFormatSymbols(Locale.ENGLISH));
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        entities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityLivingBase.class, updateCycle$iv, null, 8, null).filter(arg_0 -> NameTags.entities_delegate$lambda$12(NameTags::entities_delegate$lambda$11, arg_0)).filter(arg_0 -> NameTags.entities_delegate$lambda$14(NameTags::entities_delegate$lambda$13, arg_0)).filter(arg_0 -> NameTags.entities_delegate$lambda$16(NameTags::entities_delegate$lambda$15, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Render3DEvent, Unit> action$iv = NameTags::onRender3D$lambda$17;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

