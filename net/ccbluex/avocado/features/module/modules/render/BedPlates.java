/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.render.BedPlates;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorSettingsFloat;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorSettingsKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.shader.shaders.GradientFontShader;
import net.ccbluex.avocado.utils.render.shader.shaders.GradientShader;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowFontShader;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowShader;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002bcB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010`\u001a\u00020X2\u0006\u0010a\u001a\u00020VH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\rR\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\t\u001a\u0004\b%\u0010\u0007R\u001b\u0010'\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\u0018\u001a\u0004\b(\u0010\rR\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010\t\u001a\u0004\b.\u0010\u0007R\u001b\u00100\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010!\u001a\u0004\b1\u0010\u001fR\u000e\u00103\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u00104\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b5\u0010\u0007R\u001b\u00107\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b8\u0010\rR\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010;\u001a\u00020<8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b=\u0010>R\u001b\u0010A\u001a\u00020B8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bC\u0010DR\u001b\u0010G\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u0010\t\u001a\u0004\bH\u0010\u0007R\u001b\u0010J\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bL\u0010\t\u001a\u0004\bK\u0010\u0007R\u001b\u0010M\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010\t\u001a\u0004\bN\u0010\u0007R\u001b\u0010P\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bR\u0010\t\u001a\u0004\bQ\u0010\u0007R\u001a\u0010S\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0TX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010W\u001a\u00020X\u00a2\u0006\n\n\u0002\u0010[\u001a\u0004\bY\u0010ZR\u0013\u0010\\\u001a\u00020X\u00a2\u0006\n\n\u0002\u0010[\u001a\u0004\b]\u0010ZR\u0013\u0010^\u001a\u00020X\u00a2\u0006\n\n\u0002\u0010[\u001a\u0004\b_\u0010Z\u00a8\u0006d"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/BedPlates;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "renderYOffset", "", "getRenderYOffset", "()F", "renderYOffset$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "maxRenderDistance", "", "getMaxRenderDistance", "()I", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "maxLayers", "getMaxLayers", "maxLayers$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "scale", "getScale", "scale$delegate", "textMode", "", "getTextMode", "()Ljava/lang/String;", "textMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "textColors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "gradientTextSpeed", "getGradientTextSpeed", "gradientTextSpeed$delegate", "maxTextGradientColors", "getMaxTextGradientColors", "maxTextGradientColors$delegate", "textGradColors", "", "Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat;", "roundedRectRadius", "getRoundedRectRadius", "roundedRectRadius$delegate", "backgroundMode", "getBackgroundMode", "backgroundMode$delegate", "bgColors", "gradientBackgroundSpeed", "getGradientBackgroundSpeed", "gradientBackgroundSpeed$delegate", "maxBackgroundGradientColors", "getMaxBackgroundGradientColors", "maxBackgroundGradientColors$delegate", "bgGradColors", "textFont", "Lnet/minecraft/client/gui/FontRenderer;", "getTextFont", "()Lnet/minecraft/client/gui/FontRenderer;", "textFont$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "textShadow", "", "getTextShadow", "()Z", "textShadow$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "rainbowX", "getRainbowX", "rainbowX$delegate", "rainbowY", "getRainbowY", "rainbowY$delegate", "gradientX", "getGradientX", "gradientX$delegate", "gradientY", "getGradientY", "gradientY$delegate", "bedStates", "Ljava/util/concurrent/ConcurrentHashMap;", "Lnet/minecraft/util/BlockPos;", "Lnet/ccbluex/avocado/features/module/modules/render/BedPlates$BedState;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onWorld", "getOnWorld", "onRender3D", "getOnRender3D", "drawPlate", "bedState", "SurroundingBlock", "BedState", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBedPlates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BedPlates.kt\nnet/ccbluex/avocado/features/module/modules/render/BedPlates\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsFloat$Companion\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,311:1\n1628#2,3:312\n1863#2,2:315\n1863#2,2:317\n1557#2:323\n1628#2,3:324\n1557#2:331\n1628#2,3:332\n33#3,4:319\n33#3,4:327\n22#4,7:335\n22#4,7:342\n*S KotlinDebug\n*F\n+ 1 BedPlates.kt\nnet/ccbluex/avocado/features/module/modules/render/BedPlates\n*L\n227#1:312,3\n288#1:315,2\n188#1:317,2\n72#1:323\n72#1:324,3\n85#1:331\n85#1:332,3\n72#1:319,4\n85#1:327,4\n181#1:335,7\n185#1:342,7\n*E\n"})
public final class BedPlates
extends Module {
    @NotNull
    public static final BedPlates INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue renderYOffset$delegate;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final IntValue maxLayers$delegate;
    @NotNull
    private static final FloatValue scale$delegate;
    @NotNull
    private static final ListValue textMode$delegate;
    @NotNull
    private static final ColorSettingsInteger textColors;
    @NotNull
    private static final FloatValue gradientTextSpeed$delegate;
    @NotNull
    private static final IntValue maxTextGradientColors$delegate;
    @NotNull
    private static final List<ColorSettingsFloat> textGradColors;
    @NotNull
    private static final FloatValue roundedRectRadius$delegate;
    @NotNull
    private static final ListValue backgroundMode$delegate;
    @NotNull
    private static final ColorSettingsInteger bgColors;
    @NotNull
    private static final FloatValue gradientBackgroundSpeed$delegate;
    @NotNull
    private static final IntValue maxBackgroundGradientColors$delegate;
    @NotNull
    private static final List<ColorSettingsFloat> bgGradColors;
    @NotNull
    private static final FontValue textFont$delegate;
    @NotNull
    private static final BoolValue textShadow$delegate;
    @NotNull
    private static final FloatValue rainbowX$delegate;
    @NotNull
    private static final FloatValue rainbowY$delegate;
    @NotNull
    private static final FloatValue gradientX$delegate;
    @NotNull
    private static final FloatValue gradientY$delegate;
    @NotNull
    private static final ConcurrentHashMap<BlockPos, BedState> bedStates;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onWorld;
    @NotNull
    private static final Unit onRender3D;

    private BedPlates() {
        super("BedPlates", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final float getRenderYOffset() {
        return ((Number)renderYOffset$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2) : value;
    }

    private final int getMaxLayers() {
        return ((Number)maxLayers$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final String getTextMode() {
        return (String)textMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final float getGradientTextSpeed() {
        return ((Number)gradientTextSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final int getMaxTextGradientColors() {
        return ((Number)maxTextGradientColors$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final float getRoundedRectRadius() {
        return ((Number)roundedRectRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    private final String getBackgroundMode() {
        return (String)backgroundMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8]);
    }

    private final float getGradientBackgroundSpeed() {
        return ((Number)gradientBackgroundSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final int getMaxBackgroundGradientColors() {
        return ((Number)maxBackgroundGradientColors$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).intValue();
    }

    private final FontRenderer getTextFont() {
        return (FontRenderer)textFont$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    private final boolean getTextShadow() {
        return (Boolean)textShadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final float getRainbowX() {
        return ((Number)rainbowX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).floatValue();
    }

    private final float getRainbowY() {
        return ((Number)rainbowY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14])).floatValue();
    }

    private final float getGradientX() {
        return ((Number)gradientX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).floatValue();
    }

    private final float getGradientY() {
        return ((Number)gradientY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).floatValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    private final void drawPlate(BedState bedState) {
        String string;
        Object it4;
        Throwable throwable;
        Closeable closeable;
        Object it22;
        void destination$iv;
        void $this$mapTo$iv;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        RenderManager renderManager = this.getMc().getRenderManager();
        if (renderManager == null) {
            return;
        }
        RenderManager renderManager2 = renderManager;
        float rotateX = this.getMc().gameSettings.thirdPersonView == 2 ? -1.0f : 1.0f;
        float rainbowOffset = (float)(System.currentTimeMillis() % (long)10000) / 10000.0f;
        float rainbowX = this.getRainbowX() == 0.0f ? 0.0f : 1.0f / this.getRainbowX();
        float rainbowY = this.getRainbowY() == 0.0f ? 0.0f : 1.0f / this.getRainbowY();
        float gradientOffset = (float)(System.currentTimeMillis() % (long)10000) / 10000.0f;
        float gradientX = this.getGradientX() == 0.0f ? 0.0f : 1.0f / this.getGradientX();
        float gradientY = this.getGradientY() == 0.0f ? 0.0f : 1.0f / this.getGradientY();
        double distance = bedState.getPos().distanceTo(player.getPositionVector());
        double scale = RangesKt.coerceAtLeast(distance / (double)4.0f, 1.0) / (double)150.0f * (double)this.getScale();
        GL11.glPushMatrix();
        GL11.glEnable(2848);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        GL11.glTranslated(bedState.getPos().xCoord - renderManager2.viewerPosX, bedState.getPos().yCoord - renderManager2.viewerPosY + (double)this.getRenderYOffset() + 1.0, bedState.getPos().zCoord - renderManager2.viewerPosZ);
        GL11.glRotatef(-renderManager2.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(renderManager2.playerViewX * rotateX, 1.0f, 0.0f, 0.0f);
        GL11.glScalef(-((float)scale), -((float)scale), (float)scale);
        Iterable iterable = bedState.getSurrounding();
        Collection collection = new LinkedHashSet();
        boolean $i$f$mapTo = false;
        for (Object item$iv : $this$mapTo$iv) {
            void it3;
            SurroundingBlock surroundingBlock = (SurroundingBlock)item$iv;
            void var33_19 = destination$iv;
            boolean bl = false;
            var33_19.add(it3.getBlock());
        }
        LinkedHashSet blocks = (LinkedHashSet)destination$iv;
        String text = "Bed (" + MathKt.roundToInt(distance) + "m)";
        int offset = 0;
        offset = blocks.size() * -13 / 2;
        int textWidth = this.getTextFont().getStringWidth(text);
        int textHeight = this.getTextFont().FONT_HEIGHT;
        double rectWidth = Math.max(30.0, (double)textWidth + (double)(offset / 2));
        double rectHeight = Math.max(26.5, (double)textHeight);
        Closeable closeable2 = GradientShader.begin(Intrinsics.areEqual(this.getBackgroundMode(), "Gradient"), gradientX, gradientY, ColorSettingsKt.toColorArray(bgGradColors, this.getMaxBackgroundGradientColors()), this.getGradientBackgroundSpeed(), gradientOffset);
        Throwable throwable2 = null;
        try {
            it22 = (GradientShader)closeable2;
            boolean bl = false;
            closeable = RainbowShader.begin(Intrinsics.areEqual(INSTANCE.getBackgroundMode(), "Rainbow"), rainbowX, rainbowY, rainbowOffset);
            throwable = null;
            try {
                it4 = (RainbowShader)closeable;
                boolean bl2 = false;
                string = INSTANCE.getBackgroundMode();
                RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, (float)(-rectWidth / 1.5 + scale + (double)(offset / 2)), (float)(-rectHeight / (double)3 - scale), (float)(rectWidth / 1.5 - scale - (double)(offset / 2)), (float)(rectHeight / 1.05 + scale), Intrinsics.areEqual(string, "Gradient") ? 0 : (Intrinsics.areEqual(string, "Rainbow") ? 0 : bgColors.color().getRGB()), INSTANCE.getRoundedRectRadius(), null, 64, null);
                it4 = Unit.INSTANCE;
            }
            catch (Throwable it4) {
                throwable = it4;
                throw it4;
            }
            finally {
                CloseableKt.closeFinally(closeable, throwable);
            }
            it22 = Unit.INSTANCE;
        }
        catch (Throwable it22) {
            throwable2 = it22;
            throw it22;
        }
        finally {
            CloseableKt.closeFinally(closeable2, throwable2);
        }
        closeable2 = GradientFontShader.INSTANCE.begin(Intrinsics.areEqual(this.getTextMode(), "Gradient"), gradientX, gradientY, ColorSettingsKt.toColorArray(textGradColors, this.getMaxTextGradientColors()), this.getGradientTextSpeed(), gradientOffset);
        throwable2 = null;
        try {
            it22 = (GradientFontShader)closeable2;
            boolean bl = false;
            closeable = RainbowFontShader.INSTANCE.begin(Intrinsics.areEqual(INSTANCE.getTextMode(), "Rainbow"), rainbowX, rainbowY, rainbowOffset);
            throwable = null;
            try {
                it4 = (RainbowFontShader)closeable;
                boolean bl3 = false;
                string = INSTANCE.getTextMode();
                int it23 = INSTANCE.getTextFont().drawString(text, (float)(-textWidth) / 2.15f, 1.0f - (float)textHeight / 2.15f, Intrinsics.areEqual(string, "Gradient") ? 0 : (Intrinsics.areEqual(string, "Rainbow") ? 0 : textColors.color(1).getRGB()), INSTANCE.getTextShadow());
            }
            catch (Throwable it23) {
                throwable = it23;
                throw it23;
            }
            finally {
                CloseableKt.closeFinally(closeable, throwable);
            }
            int n = it23;
        }
        catch (Throwable throwable3) {
            throwable2 = throwable3;
            throw throwable3;
        }
        finally {
            CloseableKt.closeFinally(closeable2, throwable2);
        }
        Iterable $this$forEach$iv = blocks;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Block block = (Block)element$iv;
            boolean bl = false;
            ResourceLocation texture = BlockUtils.INSTANCE.getBlockTexture(block);
            INSTANCE.getMc().getTextureManager().bindTexture(texture);
            Gui.drawModalRectWithCustomSizedTexture(offset, 10, 0.0f, 0.0f, 12, 12, 12.0f, 12.0f);
            offset += 13 + (int)scale;
        }
        GL11.glEnable(2929);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glEnable(3553);
        GL11.glDepthMask(true);
        GlStateManager.resetColor();
        GL11.glPopMatrix();
    }

    private static final Unit maxRenderDistance_delegate$lambda$0(int value) {
        INSTANCE.setMaxRenderDistanceSq(Math.pow(value, 2));
        return Unit.INSTANCE;
    }

    private static final boolean textColors$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getTextMode(), "Custom");
    }

    private static final boolean gradientTextSpeed_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getTextMode(), "Gradient");
    }

    private static final boolean maxTextGradientColors_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getTextMode(), "Gradient");
    }

    private static final boolean bgColors$lambda$5() {
        return Intrinsics.areEqual(INSTANCE.getBackgroundMode(), "Custom");
    }

    private static final boolean gradientBackgroundSpeed_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getBackgroundMode(), "Gradient");
    }

    private static final boolean maxBackgroundGradientColors_delegate$lambda$7() {
        return Intrinsics.areEqual(INSTANCE.getBackgroundMode(), "Gradient");
    }

    private static final boolean rainbowX_delegate$lambda$9() {
        return Intrinsics.areEqual(INSTANCE.getBackgroundMode(), "Rainbow");
    }

    private static final boolean rainbowY_delegate$lambda$10() {
        return Intrinsics.areEqual(INSTANCE.getBackgroundMode(), "Rainbow");
    }

    private static final boolean gradientX_delegate$lambda$11() {
        return Intrinsics.areEqual(INSTANCE.getBackgroundMode(), "Gradient");
    }

    private static final boolean gradientY_delegate$lambda$12() {
        return Intrinsics.areEqual(INSTANCE.getBackgroundMode(), "Gradient");
    }

    private static final Unit onWorld$lambda$13(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        bedStates.clear();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onRender3D$lambda$14(Render3DEvent it) {
        void $this$forEach$iv;
        Intrinsics.checkNotNullParameter(it, "it");
        if (BedPlates.INSTANCE.getMc().thePlayer == null || BedPlates.INSTANCE.getMc().theWorld == null || bedStates.isEmpty()) {
            return Unit.INSTANCE;
        }
        Collection<BedState> collection = bedStates.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        Iterable iterable = collection;
        BedPlates bedPlates = INSTANCE;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            BedState p0 = (BedState)element$iv;
            boolean bl = false;
            boolean $i$f$onRender3D$lambda$14$stub_for_inlining = false;
            bedPlates.drawPlate(p0);
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ String access$getTextMode(BedPlates $this) {
        return $this.getTextMode();
    }

    public static final /* synthetic */ int access$getMaxTextGradientColors(BedPlates $this) {
        return $this.getMaxTextGradientColors();
    }

    public static final /* synthetic */ String access$getBackgroundMode(BedPlates $this) {
        return $this.getBackgroundMode();
    }

    public static final /* synthetic */ int access$getMaxBackgroundGradientColors(BedPlates $this) {
        return $this.getMaxBackgroundGradientColors();
    }

    public static final /* synthetic */ int access$getMaxRenderDistance(BedPlates $this) {
        return $this.getMaxRenderDistance();
    }

    public static final /* synthetic */ ConcurrentHashMap access$getBedStates$p() {
        return bedStates;
    }

    public static final /* synthetic */ int access$getMaxLayers(BedPlates $this) {
        return $this.getMaxLayers();
    }

    static {
        Listenable $this$handler_u24default$iv;
        int it$iv;
        Configurable owner$iv;
        boolean bl;
        Collection collection;
        int item$iv$iv$iv;
        Iterable $this$mapTo$iv$iv$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BedPlates.class, "renderYOffset", "getRenderYOffset()F", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "maxLayers", "getMaxLayers()I", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "textMode", "getTextMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "gradientTextSpeed", "getGradientTextSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "maxTextGradientColors", "getMaxTextGradientColors()I", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "roundedRectRadius", "getRoundedRectRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "backgroundMode", "getBackgroundMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "gradientBackgroundSpeed", "getGradientBackgroundSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "maxBackgroundGradientColors", "getMaxBackgroundGradientColors()I", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "textFont", "getTextFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "textShadow", "getTextShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "rainbowX", "getRainbowX()F", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "rainbowY", "getRainbowY()F", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "gradientX", "getGradientX()F", 0)), Reflection.property1(new PropertyReference1Impl(BedPlates.class, "gradientY", "getGradientY()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new BedPlates();
        renderYOffset$delegate = Configurable.float$default(INSTANCE, "RenderYOffset", 1.0f, RangesKt.rangeTo(-5.0f, 5.0f), null, null, 24, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 50, new IntRange(1, 200), null, null, 24, null).onChanged(BedPlates::maxRenderDistance_delegate$lambda$0);
        maxLayers$delegate = Configurable.int$default(INSTANCE, "MaxLayers", 5, new IntRange(1, 10), null, null, 24, null);
        scale$delegate = Configurable.float$default(INSTANCE, "Scale", 3.0f, RangesKt.rangeTo(1.0f, 5.0f), null, null, 24, null);
        object = new String[]{"Custom", "Rainbow", "Gradient"};
        textMode$delegate = Configurable.choices$default(INSTANCE, "Text-ColorMode", (String[])object, "Custom", null, 8, null);
        textColors = new ColorSettingsInteger(INSTANCE, "TextColor", null, true, BedPlates::textColors$lambda$1, 4, null);
        gradientTextSpeed$delegate = Configurable.float$default(INSTANCE, "Text-Gradient-Speed", 1.0f, RangesKt.rangeTo(0.5f, 10.0f), null, BedPlates::gradientTextSpeed_delegate$lambda$2, 8, null);
        maxTextGradientColors$delegate = Configurable.int$default(INSTANCE, "Max-Text-Gradient-Colors", 4, new IntRange(1, 9), null, BedPlates::maxTextGradientColors_delegate$lambda$3, 8, null);
        object = ColorSettingsFloat.Companion;
        Configurable configurable = INSTANCE;
        String name$iv = "Text-Gradient";
        int colors$iv = 9;
        boolean $i$f$create = false;
        Iterable $this$map$iv$iv = new IntRange(1, colors$iv);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv$iv;
        Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
        boolean $i$f$mapTo = false;
        Iterator iterator2 = $this$mapTo$iv$iv$iv.iterator();
        while (iterator2.hasNext()) {
            int n = item$iv$iv$iv = ((IntIterator)iterator2).nextInt();
            collection = destination$iv$iv$iv;
            bl = false;
            collection.add(new ColorSettingsFloat(owner$iv, name$iv, it$iv, new Function0<Boolean>(it$iv){
                final /* synthetic */ int $it;
                {
                    this.$it = $it;
                }

                public final Boolean invoke() {
                    int it = this.$it;
                    boolean bl = false;
                    return Intrinsics.areEqual(BedPlates.access$getTextMode(BedPlates.INSTANCE), "Gradient") && it <= BedPlates.access$getMaxTextGradientColors(BedPlates.INSTANCE);
                }
            }));
        }
        textGradColors = (List)destination$iv$iv$iv;
        roundedRectRadius$delegate = Configurable.float$default(INSTANCE, "Rounded-Radius", 3.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, null);
        Object $this$iv = new String[]{"Custom", "Rainbow", "Gradient"};
        backgroundMode$delegate = Configurable.choices$default(INSTANCE, "Background-Mode", $this$iv, "Custom", null, 8, null);
        bgColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "BackgroundColor", null, false, BedPlates::bgColors$lambda$5, 12, null), 0, 0, 0, 100, 7, null);
        gradientBackgroundSpeed$delegate = Configurable.float$default(INSTANCE, "Background-Gradient-Speed", 1.0f, RangesKt.rangeTo(0.5f, 10.0f), null, BedPlates::gradientBackgroundSpeed_delegate$lambda$6, 8, null);
        maxBackgroundGradientColors$delegate = Configurable.int$default(INSTANCE, "Max-Background-Gradient-Colors", 4, new IntRange(1, 9), null, BedPlates::maxBackgroundGradientColors_delegate$lambda$7, 8, null);
        $this$iv = ColorSettingsFloat.Companion;
        owner$iv = INSTANCE;
        name$iv = "Background-Gradient";
        colors$iv = 9;
        $i$f$create = false;
        $this$map$iv$iv = new IntRange(1, colors$iv);
        $i$f$map = false;
        $this$mapTo$iv$iv$iv = $this$map$iv$iv;
        destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
        $i$f$mapTo = false;
        iterator2 = $this$mapTo$iv$iv$iv.iterator();
        while (iterator2.hasNext()) {
            it$iv = item$iv$iv$iv = ((IntIterator)iterator2).nextInt();
            collection = destination$iv$iv$iv;
            bl = false;
            collection.add(new ColorSettingsFloat(owner$iv, name$iv, it$iv, new Function0<Boolean>(it$iv){
                final /* synthetic */ int $it;
                {
                    this.$it = $it;
                }

                public final Boolean invoke() {
                    int it = this.$it;
                    boolean bl = false;
                    return Intrinsics.areEqual(BedPlates.access$getBackgroundMode(BedPlates.INSTANCE), "Gradient") && it <= BedPlates.access$getMaxBackgroundGradientColors(BedPlates.INSTANCE);
                }
            }));
        }
        bgGradColors = (List)destination$iv$iv$iv;
        textFont$delegate = Configurable.font$default(INSTANCE, "Font", Fonts.INSTANCE.getFontProductSans40(), null, 4, null);
        textShadow$delegate = Configurable.boolean$default(INSTANCE, "ShadowText", true, null, 4, null);
        rainbowX$delegate = Configurable.float$default(INSTANCE, "Rainbow-X", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, BedPlates::rainbowX_delegate$lambda$9, 8, null);
        rainbowY$delegate = Configurable.float$default(INSTANCE, "Rainbow-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, BedPlates::rainbowY_delegate$lambda$10, 8, null);
        gradientX$delegate = Configurable.float$default(INSTANCE, "Gradient-X", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, BedPlates::gradientX_delegate$lambda$11, 8, null);
        gradientY$delegate = Configurable.float$default(INSTANCE, "Gradient-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, BedPlates::gradientY_delegate$lambda$12, 8, null);
        bedStates = new ConcurrentHashMap();
        ExtensionsKt.loopSequence$default(INSTANCE, Dispatchers.getDefault(), false, (byte)0, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        WorldClient worldClient = BedPlates.INSTANCE.getMc().theWorld;
                        if (worldClient == null) {
                            return Unit.INSTANCE;
                        }
                        WorldClient world = worldClient;
                        Object object3 = BedPlates.INSTANCE.getMc().thePlayer;
                        if (object3 == null || (object3 = ((EntityPlayerSP)object3).getPosition()) == null) {
                            return Unit.INSTANCE;
                        }
                        Object searchCenter = object3;
                        int radius = BedPlates.access$getMaxRenderDistance(BedPlates.INSTANCE);
                        int radiusSq = radius * radius;
                        ((ConcurrentHashMap.KeySetView)BedPlates.access$getBedStates$p().keySet()).removeIf(arg_0 -> onUpdate.1.invokeSuspend$lambda$1(arg_0 -> onUpdate.1.invokeSuspend$lambda$0((BlockPos)searchCenter, radiusSq, arg_0), arg_0));
                        int maxLayers = BedPlates.access$getMaxLayers(BedPlates.INSTANCE);
                        BlockPos.MutableBlockPos from = new BlockPos.MutableBlockPos();
                        BlockPos.MutableBlockPos to = new BlockPos.MutableBlockPos();
                        Iterable<BlockPos> $this$forEach$iv = BlockExtensionKt.getAllInBoxMutable((BlockPos)searchCenter, radius);
                        boolean $i$f$forEach = false;
                        Iterator<BlockPos> iterator2 = $this$forEach$iv.iterator();
                        while (iterator2.hasNext()) {
                            Block layer2;
                            EnumFacing facing;
                            BlockPos headPos;
                            IBlockState blockState;
                            BlockPos element$iv;
                            BlockPos it = element$iv = iterator2.next();
                            boolean bl = false;
                            if (((Vec3i)searchCenter).distanceSq(it) > (double)radiusSq || !Intrinsics.areEqual((blockState = world.getBlockState(it)).getBlock(), Blocks.bed) || blockState.getValue(BlockBed.PART) != BlockBed.EnumPartType.FOOT || !Intrinsics.areEqual(world.getBlockState(headPos = it.offset(facing = (EnumFacing)blockState.getValue(BlockBed.FACING))).getBlock(), Blocks.bed)) continue;
                            int n = 0;
                            IdentityHashMap[] identityHashMapArray = new IdentityHashMap[maxLayers];
                            while (n < maxLayers) {
                                int n2 = n++;
                                identityHashMapArray[n2] = new IdentityHashMap<K, V>();
                            }
                            IdentityHashMap[] layers = identityHashMapArray;
                            BlockExtensionKt.set(from, it, -maxLayers - 1, 0, -maxLayers - 1);
                            BlockExtensionKt.set(to, it, maxLayers + 1, maxLayers + 1, maxLayers + 1);
                            for (BlockPos.MutableBlockPos mutableBlockPos : BlockPos.getAllInBoxMutable(from, to)) {
                                Intrinsics.checkNotNull(mutableBlockPos);
                                int n3 = MathExtensionsKt.manhattanDistance(mutableBlockPos, it);
                                Vec3i vec3i = mutableBlockPos;
                                Intrinsics.checkNotNull(headPos);
                                int layer2 = Math.min(n3, MathExtensionsKt.manhattanDistance(vec3i, headPos));
                                if (layer2 > maxLayers) continue;
                                Block block = world.getBlockState(mutableBlockPos).getBlock();
                                if (!BlockUtils.INSTANCE.getBEDWARS_BLOCKS().contains(block)) continue;
                                IdentityHashMap blockCount = layers[layer2 - 1];
                                ((Map)blockCount).put(block, Boxing.boxInt(((Number)blockCount.getOrDefault(block, Boxing.boxInt(0))).intValue() + 1));
                            }
                            ArrayList<E> surrounding = new ArrayList<E>();
                            Collection collection = surrounding;
                            Intrinsics.checkNotNullExpressionValue(Blocks.bed, "bed");
                            collection.add(new SurroundingBlock(layer2, 1, 0));
                            IdentityHashMap[] identityHashMapArray2 = layers;
                            boolean $i$f$forEachIndexed = false;
                            int index$iv = 0;
                            for (IdentityHashMap item$iv : identityHashMapArray2) {
                                void blockCount;
                                int n4 = index$iv++;
                                IdentityHashMap identityHashMap = item$iv;
                                int index = n4;
                                boolean bl2 = false;
                                Map $this$forEach$iv2 = (Map)blockCount;
                                boolean $i$f$forEach2 = false;
                                Iterator<Map.Entry<K, V>> iterator3 = $this$forEach$iv2.entrySet().iterator();
                                while (iterator3.hasNext()) {
                                    Map.Entry<K, V> element$iv2;
                                    Map.Entry<K, V> entry = element$iv2 = iterator3.next();
                                    boolean bl3 = false;
                                    Block block = (Block)entry.getKey();
                                    Integer count2 = (Integer)entry.getValue();
                                    Collection collection2 = surrounding;
                                    Intrinsics.checkNotNull(block);
                                    Block block2 = block;
                                    int n5 = index + 1;
                                    Intrinsics.checkNotNull(count2);
                                    int n6 = count2;
                                    collection2.add(new SurroundingBlock(block2, n6, n5));
                                }
                            }
                            CollectionsKt.sort((List)surrounding);
                            Map map2 = BedPlates.access$getBedStates$p();
                            BlockPos blockPos = MathExtensionsKt.immutableCopy(it);
                            Vec3 vec3 = BlockExtensionKt.getCenter(it);
                            Intrinsics.checkNotNull(facing);
                            map2.put(blockPos, new BedState(MathExtensionsKt.offset(vec3, facing, 0.5), (Collection<SurroundingBlock>)surrounding));
                        }
                        this.label = 1;
                        Object object4 = DelayKt.delay(1000L, this);
                        if (object4 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure($result);
                        Object object4 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }

            private static final boolean invokeSuspend$lambda$0(BlockPos $searchCenter, int $radiusSq, BlockPos it) {
                Intrinsics.checkNotNull(it);
                return !Intrinsics.areEqual(BlockExtensionKt.getBlock(it), Blocks.bed) || $searchCenter.distanceSq(it) > (double)$radiusSq;
            }

            private static final boolean invokeSuspend$lambda$1(Function1 $tmp0, Object p0) {
                return (Boolean)$tmp0.invoke(p0);
            }
        }, 6, null);
        onUpdate = Unit.INSTANCE;
        $this$iv = INSTANCE;
        Function1<Event, Unit> action$iv = BedPlates::onWorld$lambda$13;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<WorldEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = BedPlates::onRender3D$lambda$14;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<WorldEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/BedPlates$BedState;", "", "pos", "Lnet/minecraft/util/Vec3;", "surrounding", "", "Lnet/ccbluex/avocado/features/module/modules/render/BedPlates$SurroundingBlock;", "<init>", "(Lnet/minecraft/util/Vec3;Ljava/util/Collection;)V", "getPos", "()Lnet/minecraft/util/Vec3;", "getSurrounding", "()Ljava/util/Collection;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
    private static final class BedState {
        @NotNull
        private final Vec3 pos;
        @NotNull
        private final Collection<SurroundingBlock> surrounding;

        public BedState(@NotNull Vec3 pos, @NotNull Collection<SurroundingBlock> surrounding) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            Intrinsics.checkNotNullParameter(surrounding, "surrounding");
            this.pos = pos;
            this.surrounding = surrounding;
        }

        @NotNull
        public final Vec3 getPos() {
            return this.pos;
        }

        @NotNull
        public final Collection<SurroundingBlock> getSurrounding() {
            return this.surrounding;
        }

        @NotNull
        public final Vec3 component1() {
            return this.pos;
        }

        @NotNull
        public final Collection<SurroundingBlock> component2() {
            return this.surrounding;
        }

        @NotNull
        public final BedState copy(@NotNull Vec3 pos, @NotNull Collection<SurroundingBlock> surrounding) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            Intrinsics.checkNotNullParameter(surrounding, "surrounding");
            return new BedState(pos, surrounding);
        }

        public static /* synthetic */ BedState copy$default(BedState bedState, Vec3 vec3, Collection collection, int n, Object object) {
            if ((n & 1) != 0) {
                vec3 = bedState.pos;
            }
            if ((n & 2) != 0) {
                collection = bedState.surrounding;
            }
            return bedState.copy(vec3, collection);
        }

        @NotNull
        public String toString() {
            return "BedState(pos=" + this.pos + ", surrounding=" + this.surrounding + ")";
        }

        public int hashCode() {
            int result2 = this.pos.hashCode();
            result2 = result2 * 31 + ((Object)this.surrounding).hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BedState)) {
                return false;
            }
            BedState bedState = (BedState)other;
            if (!Intrinsics.areEqual(this.pos, bedState.pos)) {
                return false;
            }
            return Intrinsics.areEqual(this.surrounding, bedState.surrounding);
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0000H\u0096\u0002J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u001aH\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/BedPlates$SurroundingBlock;", "", "block", "Lnet/minecraft/block/Block;", "count", "", "layer", "<init>", "(Lnet/minecraft/block/Block;II)V", "getBlock", "()Lnet/minecraft/block/Block;", "getCount", "()I", "getLayer", "itemStack", "Lnet/minecraft/item/ItemStack;", "getItemStack", "()Lnet/minecraft/item/ItemStack;", "compareTo", "other", "component1", "component2", "component3", "copy", "equals", "", "", "hashCode", "toString", "", "Avocado"})
    private static final class SurroundingBlock
    implements Comparable<SurroundingBlock> {
        @NotNull
        private final Block block;
        private final int count;
        private final int layer;
        @NotNull
        private final ItemStack itemStack;

        public SurroundingBlock(@NotNull Block block, int count2, int layer) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.block = block;
            this.count = count2;
            this.layer = layer;
            this.itemStack = new ItemStack(this.block, this.count);
        }

        @NotNull
        public final Block getBlock() {
            return this.block;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getLayer() {
            return this.layer;
        }

        @NotNull
        public final ItemStack getItemStack() {
            return this.itemStack;
        }

        @Override
        public int compareTo(@NotNull SurroundingBlock other) {
            Intrinsics.checkNotNullParameter(other, "other");
            Function1[] function1Array = new Function1[]{SurroundingBlock::compareTo$lambda$0, SurroundingBlock::compareTo$lambda$1, SurroundingBlock::compareTo$lambda$2};
            return ComparisonsKt.compareValuesBy(this, other, function1Array);
        }

        @NotNull
        public final Block component1() {
            return this.block;
        }

        public final int component2() {
            return this.count;
        }

        public final int component3() {
            return this.layer;
        }

        @NotNull
        public final SurroundingBlock copy(@NotNull Block block, int count2, int layer) {
            Intrinsics.checkNotNullParameter(block, "block");
            return new SurroundingBlock(block, count2, layer);
        }

        public static /* synthetic */ SurroundingBlock copy$default(SurroundingBlock surroundingBlock, Block block, int n, int n2, int n3, Object object) {
            if ((n3 & 1) != 0) {
                block = surroundingBlock.block;
            }
            if ((n3 & 2) != 0) {
                n = surroundingBlock.count;
            }
            if ((n3 & 4) != 0) {
                n2 = surroundingBlock.layer;
            }
            return surroundingBlock.copy(block, n, n2);
        }

        @NotNull
        public String toString() {
            return "SurroundingBlock(block=" + this.block + ", count=" + this.count + ", layer=" + this.layer + ")";
        }

        public int hashCode() {
            int result2 = this.block.hashCode();
            result2 = result2 * 31 + Integer.hashCode(this.count);
            result2 = result2 * 31 + Integer.hashCode(this.layer);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SurroundingBlock)) {
                return false;
            }
            SurroundingBlock surroundingBlock = (SurroundingBlock)other;
            if (!Intrinsics.areEqual(this.block, surroundingBlock.block)) {
                return false;
            }
            if (this.count != surroundingBlock.count) {
                return false;
            }
            return this.layer == surroundingBlock.layer;
        }

        private static final Comparable compareTo$lambda$0(SurroundingBlock it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Integer.valueOf(it.layer);
        }

        private static final Comparable compareTo$lambda$1(SurroundingBlock it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Integer.valueOf(-it.count);
        }

        private static final Comparable compareTo$lambda$2(SurroundingBlock it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return (Comparable)((Object)it.block.getUnlocalizedName());
        }
    }
}

