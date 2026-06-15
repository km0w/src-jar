/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.awt.Color;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.misc.GameDetector;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.AnimationUtils;
import net.ccbluex.avocado.utils.render.ArraylistGlowUtils;
import net.ccbluex.avocado.utils.render.ColorSettingsFloat;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorSettingsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.animation.AnimationUtil;
import net.ccbluex.avocado.utils.render.shader.shaders.GradientFontShader;
import net.ccbluex.avocado.utils.render.shader.shaders.GradientShader;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowFontShader;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowShader;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ElementInfo(name="Arraylist", single=true)
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00b2\u00012\u00020\u0001:\u0002\u00b2\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010Z\u001a\u00020A2\u0006\u0010[\u001a\u00020\fH\u0002J\b\u0010\u00a9\u0001\u001a\u00030\u00aa\u0001J\u0012\u0010\u00ab\u0001\u001a\u0002052\u0007\u0010\u00ac\u0001\u001a\u00020AH\u0002J\u0013\u0010\u00ad\u0001\u001a\u00020\f2\b\u0010\u00ae\u0001\u001a\u00030\u00a7\u0001H\u0002J\f\u0010\u00af\u0001\u001a\u0005\u0018\u00010\u00b0\u0001H\u0016J\n\u0010\u00b1\u0001\u001a\u00030\u00aa\u0001H\u0016R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b \u0010\u0017R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u0010\u001a\u0004\b&\u0010\u000eR\u000e\u0010(\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010*\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010\u0019\u001a\u0004\b+\u0010\u0017R\u001b\u0010-\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b.\u0010\u001cR\u001b\u00100\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010\u0019\u001a\u0004\b1\u0010\u0017R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u00104\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u00109\u001a\u0004\b6\u00107R\u001b\u0010:\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\u001e\u001a\u0004\b;\u0010\u001cR\u001b\u0010=\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\u001e\u001a\u0004\b>\u0010\u001cR\u001b\u0010@\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bB\u0010CR\u001b\u0010F\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\u0019\u001a\u0004\bG\u0010\u0017R\u001b\u0010I\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010\u0010\u001a\u0004\bJ\u0010\u000eR\u001b\u0010L\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bN\u00109\u001a\u0004\bM\u00107R\u000e\u0010O\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010P\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bR\u0010\u0019\u001a\u0004\bQ\u0010\u0017R\u001b\u0010S\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bU\u0010\u001e\u001a\u0004\bT\u0010\u001cR\u001b\u0010V\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bX\u0010\u0019\u001a\u0004\bW\u0010\u0017R\u0014\u0010Y\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\\\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b^\u0010\u001e\u001a\u0004\b]\u0010\u001cR\u001b\u0010_\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\ba\u0010\u001e\u001a\u0004\b`\u0010\u001cR\u001b\u0010b\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bd\u0010\u001e\u001a\u0004\bc\u0010\u001cR\u001b\u0010e\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bg\u0010\u001e\u001a\u0004\bf\u0010\u001cR\u001b\u0010h\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bj\u0010\u001e\u001a\u0004\bi\u0010\u001cR\u001b\u0010k\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bm\u0010\u001e\u001a\u0004\bl\u0010\u001cR\u001b\u0010n\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bp\u0010E\u001a\u0004\bo\u0010CR\u001b\u0010q\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bs\u0010t\u001a\u0004\br\u0010\u000eR\u001b\u0010u\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bw\u0010\u0010\u001a\u0004\bv\u0010\u000eR\u001b\u0010x\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bz\u0010t\u001a\u0004\by\u0010CR\u001c\u0010{\u001a\u00020|8BX\u0082\u0084\u0002\u00a2\u0006\r\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0004\b}\u0010~R\u001e\u0010\u0081\u0001\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0083\u0001\u0010E\u001a\u0005\b\u0082\u0001\u0010CR\u001e\u0010\u0084\u0001\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0086\u0001\u0010\u0010\u001a\u0005\b\u0085\u0001\u0010\u000eR\u001e\u0010\u0087\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u001e\u001a\u0005\b\u0088\u0001\u0010\u001cR\u001e\u0010\u008a\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u001e\u001a\u0005\b\u008b\u0001\u0010\u001cR\u001e\u0010\u008d\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u001e\u001a\u0005\b\u008e\u0001\u0010\u001cR\u001e\u0010\u0090\u0001\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0092\u0001\u0010\u0010\u001a\u0005\b\u0091\u0001\u0010\u000eR\u001e\u0010\u0093\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0095\u0001\u0010\u001e\u001a\u0005\b\u0094\u0001\u0010\u001cR\u001e\u0010\u0096\u0001\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0098\u0001\u0010E\u001a\u0005\b\u0097\u0001\u0010CR\u001e\u0010\u0099\u0001\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u009b\u0001\u0010t\u001a\u0005\b\u009a\u0001\u00107R\u001e\u0010\u009c\u0001\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u009e\u0001\u0010E\u001a\u0005\b\u009d\u0001\u0010CR\u001e\u0010\u009f\u0001\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00a1\u0001\u0010\u0010\u001a\u0005\b\u00a0\u0001\u0010\u000eR\u000f\u0010\u00a2\u0001\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a3\u0001\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a4\u0001\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a5\u0001\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u00a6\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a7\u00010#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a8\u0001\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u00b3\u0001"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Arraylist;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "textColorMode", "", "getTextColorMode", "()Ljava/lang/String;", "textColorMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "textColors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "textFadeColors", "textFadeDistance", "", "getTextFadeDistance", "()I", "textFadeDistance$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "gradientTextSpeed", "getGradientTextSpeed", "()F", "gradientTextSpeed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "maxTextGradientColors", "getMaxTextGradientColors", "maxTextGradientColors$delegate", "textGradColors", "", "Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat;", "backgroundMode", "getBackgroundMode", "backgroundMode$delegate", "bgColors", "bgFadeColors", "bgFadeDistance", "getBgFadeDistance", "bgFadeDistance$delegate", "gradientBackgroundSpeed", "getGradientBackgroundSpeed", "gradientBackgroundSpeed$delegate", "maxBackgroundGradientColors", "getMaxBackgroundGradientColors", "maxBackgroundGradientColors$delegate", "bgGradColors", "lizzColor", "Ljava/awt/Color;", "getLizzColor", "()Ljava/awt/Color;", "lizzColor$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "lizzBarWidth", "getLizzBarWidth", "lizzBarWidth$delegate", "lizzBarOffset", "getLizzBarOffset", "lizzBarOffset$delegate", "lizzBackground", "", "getLizzBackground", "()Z", "lizzBackground$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "lizzBackgroundAlpha", "getLizzBackgroundAlpha", "lizzBackgroundAlpha$delegate", "lizzBarColorMode", "getLizzBarColorMode", "lizzBarColorMode$delegate", "lizzBarCustomColor", "getLizzBarCustomColor", "lizzBarCustomColor$delegate", "lizzBarFadeColors", "lizzBarFadeDistance", "getLizzBarFadeDistance", "lizzBarFadeDistance$delegate", "lizzBarGradientSpeed", "getLizzBarGradientSpeed", "lizzBarGradientSpeed$delegate", "maxLizzBarGradientColors", "getMaxLizzBarGradientColors", "maxLizzBarGradientColors$delegate", "lizzBarGradColors", "isColorModeUsed", "value", "saturation", "getSaturation", "saturation$delegate", "brightness", "getBrightness", "brightness$delegate", "rainbowX", "getRainbowX", "rainbowX$delegate", "rainbowY", "getRainbowY", "rainbowY$delegate", "gradientX", "getGradientX", "gradientX$delegate", "gradientY", "getGradientY", "gradientY$delegate", "tags", "getTags", "tags$delegate", "tagsStyle", "getTagsStyle", "tagsStyle$delegate", "Lnet/ccbluex/avocado/config/Value;", "tagsCase", "getTagsCase", "tagsCase$delegate", "tagsArrayColor", "getTagsArrayColor", "tagsArrayColor$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "textShadow", "getTextShadow", "textShadow$delegate", "moduleCase", "getModuleCase", "moduleCase$delegate", "space", "getSpace", "space$delegate", "textHeight", "getTextHeight", "textHeight$delegate", "textY", "getTextY", "textY$delegate", "animation", "getAnimation", "animation$delegate", "animationSpeed", "getAnimationSpeed", "animationSpeed$delegate", "glow", "getGlow", "glow$delegate", "glowCustomColor", "getGlowCustomColor", "glowCustomColor$delegate", "spacedModules", "getSpacedModules", "spacedModules$delegate", "inactiveStyle", "getInactiveStyle", "inactiveStyle$delegate", "x2", "y2", "tagPrefix", "tagSuffix", "modules", "Lnet/ccbluex/avocado/features/module/Module;", "inactiveColor", "updateTagDetails", "", "getGlowColor", "inactive", "getDisplayString", "module", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "updateElement", "Companion", "Avocado"})
@SourceDebugExtension(value={"SMAP\nArraylist.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arraylist.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Arraylist\n+ 2 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsFloat$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,661:1\n33#2,4:662\n33#2,4:670\n33#2,4:678\n1557#3:666\n1628#3,3:667\n1557#3:674\n1628#3,3:675\n1557#3:682\n1628#3,3:683\n1872#3,3:689\n774#3:695\n865#3,2:696\n1053#3:698\n47#4,3:686\n51#4,3:692\n*S KotlinDebug\n*F\n+ 1 Arraylist.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Arraylist\n*L\n57#1:662,4\n72#1:670,4\n100#1:678,4\n57#1:666\n57#1:667,3\n72#1:674\n72#1:675,3\n100#1:682\n100#1:683,3\n254#1:689,3\n658#1:695\n658#1:696,2\n659#1:698\n210#1:686,3\n210#1:692,3\n*E\n"})
public final class Arraylist
extends Element {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ListValue textColorMode$delegate;
    @NotNull
    private final ColorSettingsInteger textColors;
    @NotNull
    private final ColorSettingsInteger textFadeColors;
    @NotNull
    private final IntValue textFadeDistance$delegate;
    @NotNull
    private final FloatValue gradientTextSpeed$delegate;
    @NotNull
    private final IntValue maxTextGradientColors$delegate;
    @NotNull
    private final List<ColorSettingsFloat> textGradColors;
    @NotNull
    private final ListValue backgroundMode$delegate;
    @NotNull
    private final ColorSettingsInteger bgColors;
    @NotNull
    private final ColorSettingsInteger bgFadeColors;
    @NotNull
    private final IntValue bgFadeDistance$delegate;
    @NotNull
    private final FloatValue gradientBackgroundSpeed$delegate;
    @NotNull
    private final IntValue maxBackgroundGradientColors$delegate;
    @NotNull
    private final List<ColorSettingsFloat> bgGradColors;
    @NotNull
    private final ColorValue lizzColor$delegate;
    @NotNull
    private final FloatValue lizzBarWidth$delegate;
    @NotNull
    private final FloatValue lizzBarOffset$delegate;
    @NotNull
    private final BoolValue lizzBackground$delegate;
    @NotNull
    private final IntValue lizzBackgroundAlpha$delegate;
    @NotNull
    private final ListValue lizzBarColorMode$delegate;
    @NotNull
    private final ColorValue lizzBarCustomColor$delegate;
    @NotNull
    private final ColorSettingsInteger lizzBarFadeColors;
    @NotNull
    private final IntValue lizzBarFadeDistance$delegate;
    @NotNull
    private final FloatValue lizzBarGradientSpeed$delegate;
    @NotNull
    private final IntValue maxLizzBarGradientColors$delegate;
    @NotNull
    private final List<ColorSettingsFloat> lizzBarGradColors;
    @NotNull
    private final FloatValue saturation$delegate;
    @NotNull
    private final FloatValue brightness$delegate;
    @NotNull
    private final FloatValue rainbowX$delegate;
    @NotNull
    private final FloatValue rainbowY$delegate;
    @NotNull
    private final FloatValue gradientX$delegate;
    @NotNull
    private final FloatValue gradientY$delegate;
    @NotNull
    private final BoolValue tags$delegate;
    @NotNull
    private final Value tagsStyle$delegate;
    @NotNull
    private final ListValue tagsCase$delegate;
    @NotNull
    private final Value tagsArrayColor$delegate;
    @NotNull
    private final FontValue font$delegate;
    @NotNull
    private final BoolValue textShadow$delegate;
    @NotNull
    private final ListValue moduleCase$delegate;
    @NotNull
    private final FloatValue space$delegate;
    @NotNull
    private final FloatValue textHeight$delegate;
    @NotNull
    private final FloatValue textY$delegate;
    @NotNull
    private final ListValue animation$delegate;
    @NotNull
    private final FloatValue animationSpeed$delegate;
    @NotNull
    private final BoolValue glow$delegate;
    @NotNull
    private final Value glowCustomColor$delegate;
    @NotNull
    private final BoolValue spacedModules$delegate;
    @NotNull
    private final ListValue inactiveStyle$delegate;
    private int x2;
    private float y2;
    private String tagPrefix;
    private String tagSuffix;
    @NotNull
    private List<? extends Module> modules;
    private final int inactiveColor;
    @NotNull
    private static final BoolValue spacedModulesValue;
    private static final int DEFAULT_GLOW_RADIUS = 10;
    private static final int DEFAULT_GLOW_ALPHA = 255;
    private static final float DEFAULT_GLOW_LINE_SIZE = 2.0f;
    private static final float DEFAULT_GLOW_OFFSET_X = -1.5f;
    private static final float DEFAULT_GLOW_OFFSET_Y = 0.0f;

    public Arraylist(double x, double y, float scale, @NotNull Side side) {
        int it$iv;
        String name$iv;
        boolean bl;
        Collection collection;
        int item$iv$iv$iv;
        Iterable $this$mapTo$iv$iv$iv;
        Intrinsics.checkNotNullParameter(side, "side");
        super("Arraylist", x, y, scale, side);
        String[] stringArray = new String[]{"Custom", "Fade", "Random", "Rainbow", "Gradient"};
        this.textColorMode$delegate = Configurable.choices$default(this, "Text-Mode", stringArray, "Gradient", null, 8, null);
        this.textColors = new ColorSettingsInteger(this, "TextColor", null, false, () -> Arraylist.textColors$lambda$0(this), 12, null).with(new Color(255, 255, 255));
        this.textFadeColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(this, "Text-Fade", null, false, () -> Arraylist.textFadeColors$lambda$1(this), 12, null), 0, 111, 255, 0, 8, null);
        this.textFadeDistance$delegate = Configurable.int$default(this, "Text-Fade-Distance", 50, new IntRange(0, 100), null, () -> Arraylist.textFadeDistance_delegate$lambda$2(this), 8, null);
        this.gradientTextSpeed$delegate = Configurable.float$default(this, "Text-Gradient-Speed", 2.0f, RangesKt.rangeTo(0.5f, 10.0f), null, () -> Arraylist.gradientTextSpeed_delegate$lambda$3(this), 8, null);
        this.maxTextGradientColors$delegate = Configurable.int$default(this, "Max-Text-Gradient-Colors", 4, new IntRange(1, 9), null, () -> Arraylist.maxTextGradientColors_delegate$lambda$4(this), 8, null);
        stringArray = ColorSettingsFloat.Companion;
        String string = "Text-Gradient";
        Arraylist arraylist = this;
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
            collection.add(new ColorSettingsFloat(this, name$iv, it$iv, new Function0<Boolean>(it$iv, this){
                final /* synthetic */ int $it;
                final /* synthetic */ Arraylist this$0;
                {
                    this.$it = $it;
                    this.this$0 = arraylist;
                }

                public final Boolean invoke() {
                    int it = this.$it;
                    boolean bl = false;
                    return Intrinsics.areEqual(Arraylist.access$getTextColorMode(this.this$0), "Gradient") && it <= Arraylist.access$getMaxTextGradientColors(this.this$0);
                }
            }));
        }
        arraylist.textGradColors = (List)destination$iv$iv$iv;
        Object $this$iv = new String[]{"Custom", "Fade", "Random", "Rainbow", "Gradient"};
        this.backgroundMode$delegate = Configurable.choices$default(this, "Background-Mode", $this$iv, "Custom", null, 8, null);
        ColorSettingsInteger colorSettingsInteger = new ColorSettingsInteger(this, "BackgroundColor", null, false, () -> Arraylist.bgColors$lambda$6(this), 12, null);
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        this.bgColors = colorSettingsInteger.with(ColorUtils.INSTANCE.withAlpha(color, 150));
        this.bgFadeColors = new ColorSettingsInteger(this, "Background-Fade", null, false, () -> Arraylist.bgFadeColors$lambda$7(this), 12, null);
        this.bgFadeDistance$delegate = Configurable.int$default(this, "Background-Fade-Distance", 50, new IntRange(0, 100), null, () -> Arraylist.bgFadeDistance_delegate$lambda$8(this), 8, null);
        this.gradientBackgroundSpeed$delegate = Configurable.float$default(this, "Background-Gradient-Speed", 1.0f, RangesKt.rangeTo(0.5f, 10.0f), null, () -> Arraylist.gradientBackgroundSpeed_delegate$lambda$9(this), 8, null);
        this.maxBackgroundGradientColors$delegate = Configurable.int$default(this, "Max-Background-Gradient-Colors", 4, new IntRange(1, 9), null, () -> Arraylist.maxBackgroundGradientColors_delegate$lambda$10(this), 8, null);
        $this$iv = ColorSettingsFloat.Companion;
        name$iv = "Background-Gradient";
        arraylist = this;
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
            collection.add(new ColorSettingsFloat(this, name$iv, it$iv, new Function0<Boolean>(it$iv, this){
                final /* synthetic */ int $it;
                final /* synthetic */ Arraylist this$0;
                {
                    this.$it = $it;
                    this.this$0 = arraylist;
                }

                public final Boolean invoke() {
                    int it = this.$it;
                    boolean bl = false;
                    return Intrinsics.areEqual(Arraylist.access$getBackgroundMode(this.this$0), "Gradient") && it <= Arraylist.access$getMaxBackgroundGradientColors(this.this$0);
                }
            }));
        }
        arraylist.bgGradColors = (List)destination$iv$iv$iv;
        this.lizzColor$delegate = Configurable.color$default((Configurable)this, "LizzColor", new Color(255, 255, 255), false, null, 12, null);
        this.lizzBarWidth$delegate = Configurable.float$default(this, "Lizz-Bar-Width", 2.5f, RangesKt.rangeTo(1.0f, 5.0f), null, null, 24, null);
        this.lizzBarOffset$delegate = Configurable.float$default(this, "Lizz-Bar-Offset", 2.5f, RangesKt.rangeTo(0.0f, 10.0f), null, null, 24, null);
        this.lizzBackground$delegate = Configurable.boolean$default(this, "Lizz-Background", true, null, 4, null);
        this.lizzBackgroundAlpha$delegate = Configurable.int$default(this, "Lizz-Background-Alpha", 140, new IntRange(0, 255), null, () -> Arraylist.lizzBackgroundAlpha_delegate$lambda$12(this), 8, null);
        $this$iv = new String[]{"Module", "Custom", "Fade", "Random", "Rainbow", "Gradient"};
        this.lizzBarColorMode$delegate = Configurable.choices$default(this, "Lizz-Bar-ColorMode", $this$iv, "Gradient", null, 8, null);
        this.lizzBarCustomColor$delegate = Configurable.color$default((Configurable)this, "Lizz-Bar-CustomColor", new Color(255, 255, 255), false, () -> Arraylist.lizzBarCustomColor_delegate$lambda$13(this), 4, null);
        this.lizzBarFadeColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(this, "Lizz-Bar-Fade", null, false, () -> Arraylist.lizzBarFadeColors$lambda$14(this), 12, null), 0, 111, 255, 0, 8, null);
        this.lizzBarFadeDistance$delegate = Configurable.int$default(this, "Lizz-Bar-Fade-Distance", 50, new IntRange(0, 100), null, () -> Arraylist.lizzBarFadeDistance_delegate$lambda$15(this), 8, null);
        this.lizzBarGradientSpeed$delegate = Configurable.float$default(this, "Lizz-Bar-Gradient-Speed", 2.0f, RangesKt.rangeTo(0.5f, 10.0f), null, () -> Arraylist.lizzBarGradientSpeed_delegate$lambda$16(this), 8, null);
        this.maxLizzBarGradientColors$delegate = Configurable.int$default(this, "Max-Lizz-Bar-Gradient-Colors", 4, new IntRange(1, 9), null, () -> Arraylist.maxLizzBarGradientColors_delegate$lambda$17(this), 8, null);
        $this$iv = ColorSettingsFloat.Companion;
        name$iv = "Lizz-Bar-Gradient";
        arraylist = this;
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
            collection.add(new ColorSettingsFloat(this, name$iv, it$iv, new Function0<Boolean>(it$iv, this){
                final /* synthetic */ int $it;
                final /* synthetic */ Arraylist this$0;
                {
                    this.$it = $it;
                    this.this$0 = arraylist;
                }

                public final Boolean invoke() {
                    int it = this.$it;
                    boolean bl = false;
                    return Intrinsics.areEqual(Arraylist.access$getLizzBarColorMode(this.this$0), "Gradient") && it <= Arraylist.access$getMaxLizzBarGradientColors(this.this$0);
                }
            }));
        }
        arraylist.lizzBarGradColors = (List)destination$iv$iv$iv;
        this.saturation$delegate = Configurable.float$default(this, "Random-Saturation", 0.9f, RangesKt.rangeTo(0.0f, 1.0f), null, () -> Arraylist.saturation_delegate$lambda$19(this), 8, null);
        this.brightness$delegate = Configurable.float$default(this, "Random-Brightness", 1.0f, RangesKt.rangeTo(0.0f, 1.0f), null, () -> Arraylist.brightness_delegate$lambda$20(this), 8, null);
        this.rainbowX$delegate = Configurable.float$default(this, "Rainbow-X", -590.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Arraylist.rainbowX_delegate$lambda$21(this), 8, null);
        this.rainbowY$delegate = Configurable.float$default(this, "Rainbow-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Arraylist.rainbowY_delegate$lambda$22(this), 8, null);
        this.gradientX$delegate = Configurable.float$default(this, "Gradient-X", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Arraylist.gradientX_delegate$lambda$23(this), 8, null);
        this.gradientY$delegate = Configurable.float$default(this, "Gradient-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Arraylist.gradientY_delegate$lambda$24(this), 8, null);
        this.tags$delegate = Configurable.boolean$default(this, "Tags", true, null, 4, null);
        stringArray = new String[]{"[]", "()", "<>", "-", "|", "Space"};
        this.tagsStyle$delegate = this.choices("TagsStyle", stringArray, "Space", () -> Arraylist.tagsStyle_delegate$lambda$25(this)).onChanged(arg_0 -> Arraylist.tagsStyle_delegate$lambda$26(this, arg_0));
        stringArray = new String[]{"Normal", "Uppercase", "Lowercase"};
        this.tagsCase$delegate = this.choices("TagsCase", stringArray, "Normal", () -> Arraylist.tagsCase_delegate$lambda$27(this));
        this.tagsArrayColor$delegate = this.boolean("TagsArrayColor", false, () -> Arraylist.tagsArrayColor_delegate$lambda$28(this)).onChanged(arg_0 -> Arraylist.tagsArrayColor_delegate$lambda$29(this, arg_0));
        this.font$delegate = Configurable.font$default(this, "Font", Fonts.INSTANCE.getFontProductSans35(), null, 4, null);
        this.textShadow$delegate = Configurable.boolean$default(this, "ShadowText", false, null, 4, null);
        stringArray = new String[]{"Normal", "Uppercase", "Lowercase"};
        this.moduleCase$delegate = Configurable.choices$default(this, "ModuleCase", stringArray, "Normal", null, 8, null);
        this.space$delegate = Configurable.float$default(this, "Space", 1.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, null);
        this.textHeight$delegate = Configurable.float$default(this, "TextHeight", 11.0f, RangesKt.rangeTo(1.0f, 20.0f), null, null, 24, null);
        this.textY$delegate = Configurable.float$default(this, "TextY", 3.25f, RangesKt.rangeTo(0.0f, 20.0f), null, null, 24, null);
        stringArray = new String[]{"Slide", "Smooth"};
        this.animation$delegate = Configurable.choices$default(this, "Animation", stringArray, "Smooth", null, 8, null);
        this.animationSpeed$delegate = Configurable.float$default(this, "AnimationSpeed", 0.2f, RangesKt.rangeTo(0.01f, 1.0f), null, () -> Arraylist.animationSpeed_delegate$lambda$30(this), 8, null);
        this.glow$delegate = Configurable.boolean$default(this, "Glow", true, null, 4, null);
        this.glowCustomColor$delegate = Configurable.color$default((Configurable)this, "Glow-CustomColor", new Color(0, 0, 0), false, () -> Arraylist.glowCustomColor_delegate$lambda$31(this), 4, null).onChanged(Arraylist::glowCustomColor_delegate$lambda$32);
        this.spacedModules$delegate = (BoolValue)this.unaryPlus((Value)spacedModulesValue);
        stringArray = new String[]{"Normal", "Color", "Hide"};
        this.inactiveStyle$delegate = this.choices("InactiveModulesStyle", stringArray, "Color", Arraylist::inactiveStyle_delegate$lambda$33);
        this.modules = CollectionsKt.emptyList();
        this.inactiveColor = new Color(255, 255, 255, 100).getRGB();
        this.updateTagDetails();
    }

    public /* synthetic */ Arraylist(double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 5.0;
        }
        if ((n & 2) != 0) {
            d3 = 5.0;
        }
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        if ((n & 8) != 0) {
            side = new Side(Side.Horizontal.RIGHT, Side.Vertical.UP);
        }
        this(d2, d3, f, side);
    }

    private final String getTextColorMode() {
        return (String)this.textColorMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getTextFadeDistance() {
        return ((Number)this.textFadeDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final float getGradientTextSpeed() {
        return ((Number)this.gradientTextSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final int getMaxTextGradientColors() {
        return ((Number)this.maxTextGradientColors$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final String getBackgroundMode() {
        return (String)this.backgroundMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final int getBgFadeDistance() {
        return ((Number)this.bgFadeDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final float getGradientBackgroundSpeed() {
        return ((Number)this.gradientBackgroundSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final int getMaxBackgroundGradientColors() {
        return ((Number)this.maxBackgroundGradientColors$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final Color getLizzColor() {
        return this.lizzColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final float getLizzBarWidth() {
        return ((Number)this.lizzBarWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final float getLizzBarOffset() {
        return ((Number)this.lizzBarOffset$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final boolean getLizzBackground() {
        return (Boolean)this.lizzBackground$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final int getLizzBackgroundAlpha() {
        return ((Number)this.lizzBackgroundAlpha$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).intValue();
    }

    private final String getLizzBarColorMode() {
        return (String)this.lizzBarColorMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13]);
    }

    private final Color getLizzBarCustomColor() {
        return this.lizzBarCustomColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final int getLizzBarFadeDistance() {
        return ((Number)this.lizzBarFadeDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).intValue();
    }

    private final float getLizzBarGradientSpeed() {
        return ((Number)this.lizzBarGradientSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).floatValue();
    }

    private final int getMaxLizzBarGradientColors() {
        return ((Number)this.maxLizzBarGradientColors$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17])).intValue();
    }

    private final boolean isColorModeUsed(String value) {
        String[] stringArray = new String[]{this.getTextColorMode(), this.getBackgroundMode(), this.getLizzBarColorMode()};
        return CollectionsKt.listOf(stringArray).contains(value);
    }

    private final float getSaturation() {
        return ((Number)this.saturation$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18])).floatValue();
    }

    private final float getBrightness() {
        return ((Number)this.brightness$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[19])).floatValue();
    }

    private final float getRainbowX() {
        return ((Number)this.rainbowX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[20])).floatValue();
    }

    private final float getRainbowY() {
        return ((Number)this.rainbowY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[21])).floatValue();
    }

    private final float getGradientX() {
        return ((Number)this.gradientX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[22])).floatValue();
    }

    private final float getGradientY() {
        return ((Number)this.gradientY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[23])).floatValue();
    }

    private final boolean getTags() {
        return (Boolean)this.tags$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[24]);
    }

    private final String getTagsStyle() {
        return (String)this.tagsStyle$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[25]);
    }

    private final String getTagsCase() {
        return (String)this.tagsCase$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[26]);
    }

    private final boolean getTagsArrayColor() {
        return (Boolean)this.tagsArrayColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[27]);
    }

    private final FontRenderer getFont() {
        return (FontRenderer)this.font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[28]);
    }

    private final boolean getTextShadow() {
        return (Boolean)this.textShadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[29]);
    }

    private final String getModuleCase() {
        return (String)this.moduleCase$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[30]);
    }

    private final float getSpace() {
        return ((Number)this.space$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[31])).floatValue();
    }

    private final float getTextHeight() {
        return ((Number)this.textHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[32])).floatValue();
    }

    private final float getTextY() {
        return ((Number)this.textY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[33])).floatValue();
    }

    private final String getAnimation() {
        return (String)this.animation$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[34]);
    }

    private final float getAnimationSpeed() {
        return ((Number)this.animationSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[35])).floatValue();
    }

    private final boolean getGlow() {
        return (Boolean)this.glow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[36]);
    }

    private final Color getGlowCustomColor() {
        return (Color)this.glowCustomColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[37]);
    }

    private final boolean getSpacedModules() {
        return (Boolean)this.spacedModules$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[38]);
    }

    private final String getInactiveStyle() {
        return (String)this.inactiveStyle$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[39]);
    }

    public final void updateTagDetails() {
        Pair<String, String> pair = switch (this.getTagsStyle()) {
            case "()", "[]", "<>" -> TuplesKt.to(String.valueOf(this.getTagsStyle().charAt(0)), String.valueOf(this.getTagsStyle().charAt(1)));
            case "|", "-" -> {
                char var3_2 = this.getTagsStyle().charAt(0);
                String var4_3 = " ";
                yield TuplesKt.to(var3_2 + var4_3, "");
            }
            default -> TuplesKt.to("", "");
        };
        this.tagPrefix = (this.getTagsArrayColor() ? " " : " \u00a77") + pair.getFirst();
        this.tagSuffix = pair.getSecond();
    }

    private final Color getGlowColor(boolean inactive) {
        if (inactive) {
            return new Color(255, 255, 255, 0);
        }
        return new Color(this.getGlowCustomColor().getRed(), this.getGlowCustomColor().getGreen(), this.getGlowCustomColor().getBlue(), 255);
    }

    private final String getDisplayString(Module module) {
        Object object;
        CharSequence charSequence;
        String string;
        String tag;
        String string2;
        String moduleName;
        String string3 = this.getModuleCase();
        if (Intrinsics.areEqual(string3, "Uppercase")) {
            String string4 = Module.getName$default(module, false, 1, null).toUpperCase(Locale.ROOT);
            v1 = string4;
            Intrinsics.checkNotNullExpressionValue(string4, "toUpperCase(...)");
        } else if (Intrinsics.areEqual(string3, "Lowercase")) {
            String string5 = Module.getName$default(module, false, 1, null).toLowerCase(Locale.ROOT);
            v1 = string5;
            Intrinsics.checkNotNullExpressionValue(string5, "toLowerCase(...)");
        } else {
            v1 = moduleName = Module.getName$default(module, false, 1, null);
        }
        if ((string2 = module.getTag()) == null) {
            string2 = tag = "";
        }
        if (Intrinsics.areEqual(string = this.getTagsCase(), "Uppercase")) {
            String string6 = tag.toUpperCase(Locale.ROOT);
            v5 = string6;
            Intrinsics.checkNotNullExpressionValue(string6, "toUpperCase(...)");
        } else if (Intrinsics.areEqual(string, "Lowercase")) {
            String string7 = tag.toLowerCase(Locale.ROOT);
            v5 = string7;
            Intrinsics.checkNotNullExpressionValue(string7, "toLowerCase(...)");
        } else {
            v5 = tag = tag;
        }
        if (this.getTags() && !((charSequence = (CharSequence)module.getTag()) == null || charSequence.length() == 0)) {
            String string8;
            String string9 = this.tagPrefix;
            if (string9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagPrefix");
                string9 = null;
            }
            if ((string8 = this.tagSuffix) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagSuffix");
                string8 = null;
            }
            object = string9 + tag + string8;
        } else {
            object = "";
        }
        String moduleTag = object;
        return moduleName + moduleTag;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Border drawElement() {
        this_$iv = AWTFontRenderer.Companion;
        $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            $i$a$-assumeNonVolatile-Arraylist$drawElement$1 = false;
            delta = RenderUtils.INSTANCE.getDeltaTime();
            for (Module module : Avocado.INSTANCE.getModuleManager()) {
                v0 = shouldShow = module.isHidden() == false && module.getState() != false && (Intrinsics.areEqual(this.getInactiveStyle(), "Hide") == false || module.isActive() != false);
                if (!shouldShow && module.getSlide() <= 0.0f) continue;
                displayString = this.getDisplayString(module);
                width = this.getFont().getStringWidth(displayString);
                var10_15 = this.getAnimation();
                if (Intrinsics.areEqual(var10_15, "Slide")) {
                    module.setSlideStep(module.getSlideStep() + (shouldShow != false ? (float)delta / 4.0f : (float)(-delta) / 4.0f));
                    if (shouldShow) {
                        if (module.getSlide() < (float)width) {
                            module.setSlide(AnimationUtils.INSTANCE.easeOut(module.getSlideStep(), width) * (float)width);
                        }
                    } else {
                        module.setSlide(AnimationUtils.INSTANCE.easeOut(module.getSlideStep(), width) * (float)width);
                    }
                    module.setSlide(RangesKt.coerceIn(module.getSlide(), 0.0f, (float)width));
                    module.setSlideStep(RangesKt.coerceIn(module.getSlideStep(), 0.0f, (float)width));
                    continue;
                }
                if (!Intrinsics.areEqual(var10_15, "Smooth")) continue;
                target = shouldShow != false ? (double)width : (double)(-width) / 5.0;
                module.setSlide((float)AnimationUtil.INSTANCE.base(module.getSlide(), target, this.getAnimationSpeed()));
            }
            textSpacer = this.getTextHeight() + this.getSpace();
            rainbowOffset = (float)(System.currentTimeMillis() % (long)10000) / 10000.0f;
            rainbowX = MathExtensionsKt.safeDiv(1.0f, this.getRainbowX());
            rainbowY = MathExtensionsKt.safeDiv(1.0f, this.getRainbowY());
            gradientOffset = (float)(System.currentTimeMillis() % (long)10000) / 10000.0f;
            gradientX = MathExtensionsKt.safeDiv(1.0f, this.getGradientX());
            gradientY = MathExtensionsKt.safeDiv(1.0f, this.getGradientY());
            $this$forEachIndexed$iv = this.modules;
            $i$f$forEachIndexed = false;
            index$iv = 0;
            for (T item$iv : $this$forEachIndexed$iv) {
                if ((var19_26 = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                var20_27 = (Module)item$iv;
                index = var19_26;
                $i$a$-forEachIndexed-Arraylist$drawElement$1$1 = false;
                yPos = 0.0f;
                yPos = (this.getSide().getVertical() == Side.Vertical.DOWN ? -textSpacer : textSpacer) * (float)(this.getSide().getVertical() == Side.Vertical.DOWN ? index + 1 : index);
                if (Intrinsics.areEqual(this.getAnimation(), "Smooth")) {
                    module.setYAnim((float)AnimationUtil.INSTANCE.base(module.getYAnim(), yPos, 0.2));
                    yPos = module.getYAnim();
                }
                lizzColorRGB = this.getLizzColor().getRGB();
                moduleColor = Color.getHSBColor(module.getHue(), this.getSaturation(), this.getBrightness()).getRGB();
                textFadeColor = ColorUtils.INSTANCE.fade(this.textFadeColors, index * this.getTextFadeDistance(), 100).getRGB();
                bgFadeColor = ColorUtils.INSTANCE.fade(this.bgFadeColors, index * this.getBgFadeDistance(), 100).getRGB();
                lizzBarFadeColor = ColorUtils.INSTANCE.fade(this.lizzBarFadeColors, index * this.getLizzBarFadeDistance(), 100).getRGB();
                markAsInactive = Intrinsics.areEqual(this.getInactiveStyle(), "Color") != false && module.isActive() == false;
                displayString = this.getDisplayString((Module)module);
                displayStringWidth = this.getFont().getStringWidth(displayString);
                width = displayStringWidth;
                switch (WhenMappings.$EnumSwitchMapping$0[this.getSide().getHorizontal().ordinal()]) {
                    case 1: 
                    case 2: {
                        xPos = -module.getSlide() - (float)3;
                        if (this.getGlow() && !markAsInactive) {
                            glowColor = this.getGlowColor(false);
                            left = xPos - 2.0f;
                            right = xPos + width + 4.0f + this.getLizzBarWidth();
                            top = yPos;
                            bottom = yPos + textSpacer;
                            next = CollectionsKt.getOrNull(this.modules, index + 1);
                            nextLeft = next != null ? -next.getSlide() - 3.0f - 2.0f : left;
                            ArraylistGlowUtils.INSTANCE.drawLineGlow(left + -1.5f, top + 0.0f, 2.0f, textSpacer, 10, glowColor);
                            ArraylistGlowUtils.INSTANCE.drawLineGlow(right + -1.5f, top + 0.0f, 2.0f, textSpacer, 10, glowColor);
                            if (index == 0) {
                                ArraylistGlowUtils.INSTANCE.drawLineGlow(left + -1.5f, top + 0.0f, right - left, 2.0f, 10, glowColor);
                            }
                            if (index == CollectionsKt.getLastIndex(this.modules)) {
                                ArraylistGlowUtils.INSTANCE.drawLineGlow(left + -1.5f, bottom - 2.0f + 0.0f, right - left, 2.0f, 10, glowColor);
                            }
                            if (next != null && nextLeft > left) {
                                ArraylistGlowUtils.INSTANCE.drawLineGlow(left + -1.5f, bottom - 2.0f + 0.0f, nextLeft - left, 2.0f, 10, glowColor);
                            }
                        }
                        if (!this.getLizzBackground()) ** GOTO lbl151
                        if (!markAsInactive) ** GOTO lbl81
                        v1 = new Color(0, 0, 0, 100).getRGB();
                        ** GOTO lbl120
lbl81:
                        // 1 sources

                        left = this.getBackgroundMode();
                        tmp = -1;
                        switch (left.hashCode()) {
                            case 154295120: {
                                if (left.equals("Gradient")) {
                                    tmp = 1;
                                }
                                break;
                            }
                            case -1854418717: {
                                if (left.equals("Random")) {
                                    tmp = 2;
                                }
                                break;
                            }
                            case -1656737386: {
                                if (left.equals("Rainbow")) {
                                    tmp = 3;
                                }
                                break;
                            }
                            case 2181788: {
                                if (left.equals("Fade")) {
                                    tmp = 4;
                                }
                                break;
                            }
                        }
                        switch (tmp) {
                            case 1: {
                                v1 = 0;
                                break;
                            }
                            case 3: {
                                v1 = 0;
                                break;
                            }
                            case 2: {
                                v1 = moduleColor;
                                break;
                            }
                            case 4: {
                                v1 = bgFadeColor;
                                break;
                            }
                            default: {
                                v1 = ColorUtils.INSTANCE.withAlpha(this.bgColors.color(), this.getLizzBackgroundAlpha()).getRGB();
                            }
                        }
lbl120:
                        // 6 sources

                        bgColor = v1;
                        left = GradientShader.begin(markAsInactive == false && Intrinsics.areEqual(this.getBackgroundMode(), "Gradient") != false, gradientX, gradientY, ColorSettingsKt.toColorArray(this.bgGradColors, this.getMaxBackgroundGradientColors()), this.getGradientBackgroundSpeed(), gradientOffset);
                        right = null;
                        try {
                            it = (GradientShader)left;
                            $i$a$-use-Arraylist$drawElement$1$1$1 = false;
                            next = RainbowShader.begin(Intrinsics.areEqual(this.getBackgroundMode(), "Rainbow"), rainbowX, rainbowY, rainbowOffset);
                            nextLeft = null;
                            try {
                                it = (RainbowShader)next;
                                $i$a$-use-Arraylist$drawElement$1$1$1$1 = false;
                                RenderUtils.INSTANCE.drawRect(xPos - 2.0f, yPos, xPos + width + 4.0f, yPos + textSpacer, bgColor);
                                it = Unit.INSTANCE;
                            }
                            catch (Throwable it) {
                                nextLeft = it;
                                throw it;
                            }
                            finally {
                                CloseableKt.closeFinally((Closeable)next, nextLeft);
                            }
                            it = Unit.INSTANCE;
                        }
                        catch (Throwable it) {
                            right = it;
                            throw it;
                        }
                        finally {
                            CloseableKt.closeFinally(left, right);
                        }
lbl151:
                        // 2 sources

                        bgColor = GradientFontShader.INSTANCE.begin(markAsInactive == false && Intrinsics.areEqual(this.getTextColorMode(), "Gradient") != false, gradientX, gradientY, ColorSettingsKt.toColorArray(this.textGradColors, this.getMaxTextGradientColors()), this.getGradientTextSpeed(), gradientOffset);
                        left = null;
                        try {
                            it = (GradientFontShader)bgColor;
                            $i$a$-use-Arraylist$drawElement$1$1$2 = false;
                            $i$a$-use-Arraylist$drawElement$1$1$1 = RainbowFontShader.INSTANCE.begin(markAsInactive == false && Intrinsics.areEqual(this.getTextColorMode(), "Rainbow") != false, rainbowX, rainbowY, rainbowOffset);
                            next = null;
                            try {
                                it = (RainbowFontShader)$i$a$-use-Arraylist$drawElement$1$1$1;
                                $i$a$-use-Arraylist$drawElement$1$1$2$1 = false;
                                v2 = this.getFont();
                                v3 = xPos + (float)2;
                                v4 = yPos + this.getTextY();
                                if (!markAsInactive) ** GOTO lbl169
                                v5 = this.inactiveColor;
                                ** GOTO lbl209
lbl169:
                                // 1 sources

                                $i$a$-use-Arraylist$drawElement$1$1$1$1 = this.getTextColorMode();
                                tmp = -1;
                                switch ($i$a$-use-Arraylist$drawElement$1$1$1$1.hashCode()) {
                                    case 154295120: {
                                        if ($i$a$-use-Arraylist$drawElement$1$1$1$1.equals("Gradient")) {
                                            tmp = 1;
                                        }
                                        break;
                                    }
                                    case -1854418717: {
                                        if ($i$a$-use-Arraylist$drawElement$1$1$1$1.equals("Random")) {
                                            tmp = 2;
                                        }
                                        break;
                                    }
                                    case -1656737386: {
                                        if ($i$a$-use-Arraylist$drawElement$1$1$1$1.equals("Rainbow")) {
                                            tmp = 3;
                                        }
                                        break;
                                    }
                                    case 2181788: {
                                        if ($i$a$-use-Arraylist$drawElement$1$1$1$1.equals("Fade")) {
                                            tmp = 4;
                                        }
                                        break;
                                    }
                                }
                                switch (tmp) {
                                    case 1: {
                                        v5 = 0;
                                        break;
                                    }
                                    case 3: {
                                        v5 = 0;
                                        break;
                                    }
                                    case 2: {
                                        v5 = moduleColor;
                                        break;
                                    }
                                    case 4: {
                                        v5 = textFadeColor;
                                        break;
                                    }
                                    default: {
                                        v5 = Intrinsics.areEqual(this.getTextColorMode(), "Custom") != false ? this.textColors.color().getRGB() : lizzColorRGB;
                                    }
                                }
lbl209:
                                // 2 sources

                                it = v2.drawString(displayString, v3, v4, v5, this.getTextShadow());
                            }
                            catch (Throwable it) {
                                next = it;
                                throw it;
                            }
                            finally {
                                CloseableKt.closeFinally($i$a$-use-Arraylist$drawElement$1$1$1, (Throwable)next);
                            }
                            it = it;
                        }
                        catch (Throwable it) {
                            left = it;
                            throw it;
                        }
                        finally {
                            CloseableKt.closeFinally(bgColor, (Throwable)left);
                        }
                        if (!markAsInactive) ** GOTO lbl228
                        v6 = this.inactiveColor;
                        ** GOTO lbl283
lbl228:
                        // 1 sources

                        left = this.getLizzBarColorMode();
                        tmp = -1;
                        switch (left.hashCode()) {
                            case 154295120: {
                                if (left.equals("Gradient")) {
                                    tmp = 1;
                                }
                                break;
                            }
                            case -1854418717: {
                                if (left.equals("Random")) {
                                    tmp = 2;
                                }
                                break;
                            }
                            case -1656737386: {
                                if (left.equals("Rainbow")) {
                                    tmp = 3;
                                }
                                break;
                            }
                            case 2029746065: {
                                if (left.equals("Custom")) {
                                    tmp = 4;
                                }
                                break;
                            }
                            case -1984916852: {
                                if (left.equals("Module")) {
                                    tmp = 5;
                                }
                                break;
                            }
                            case 2181788: {
                                if (left.equals("Fade")) {
                                    tmp = 6;
                                }
                                break;
                            }
                        }
                        switch (tmp) {
                            case 5: {
                                v6 = moduleColor;
                                break;
                            }
                            case 4: {
                                v6 = this.getLizzBarCustomColor().getRGB();
                                break;
                            }
                            case 2: {
                                v6 = moduleColor;
                                break;
                            }
                            case 6: {
                                v6 = lizzBarFadeColor;
                                break;
                            }
                            case 3: {
                                v6 = 0;
                                break;
                            }
                            case 1: {
                                v6 = 0;
                                break;
                            }
                            default: {
                                v6 = this.getLizzBarCustomColor().getRGB();
                            }
                        }
lbl283:
                        // 8 sources

                        barColor = v6;
                        left = GradientShader.begin(markAsInactive == false && Intrinsics.areEqual(this.getLizzBarColorMode(), "Gradient") != false, gradientX, gradientY, ColorSettingsKt.toColorArray(this.lizzBarGradColors, this.getMaxLizzBarGradientColors()), this.getLizzBarGradientSpeed(), gradientOffset);
                        it = null;
                        try {
                            it = (GradientShader)left;
                            $i$a$-use-Arraylist$drawElement$1$1$3 = false;
                            next = RainbowShader.begin(markAsInactive == false && Intrinsics.areEqual(this.getLizzBarColorMode(), "Rainbow") != false, rainbowX, rainbowY, rainbowOffset);
                            it = null;
                            try {
                                it = (RainbowShader)next;
                                $i$a$-use-Arraylist$drawElement$1$1$3$1 = false;
                                RenderUtils.INSTANCE.drawRect(xPos + width + 4.0f, yPos + 1.0f, xPos + width + 4.0f + this.getLizzBarWidth(), yPos + textSpacer - 1.0f, barColor);
                                it = Unit.INSTANCE;
                            }
                            catch (Throwable it) {
                                it = it;
                                throw it;
                            }
                            finally {
                                CloseableKt.closeFinally((Closeable)next, it);
                            }
                            it = Unit.INSTANCE;
                        }
                        catch (Throwable it) {
                            it = it;
                            throw it;
                        }
                        finally {
                            CloseableKt.closeFinally((Closeable)left, it);
                        }
                        v7 = Unit.INSTANCE;
                        break;
                    }
                    case 3: {
                        xPos = -(width - module.getSlide()) + (float)3;
                        if (this.getGlow() && !markAsInactive) {
                            glowColor = this.getGlowColor(false);
                            left = xPos - this.getLizzBarOffset() - this.getLizzBarWidth();
                            right = xPos + width + 2.0f;
                            top = yPos;
                            bottom = yPos + textSpacer;
                            next = CollectionsKt.getOrNull(this.modules, index + 1);
                            if (next != null) {
                                nextWidth = this.getFont().getStringWidth(this.getDisplayString((Module)next));
                                v8 = -(nextWidth - next.getSlide()) + 3.0f + nextWidth + 2.0f;
                            } else {
                                v8 = right;
                            }
                            nextRight = v8;
                            ArraylistGlowUtils.INSTANCE.drawLineGlow(left + -1.5f, top + 0.0f, 2.0f, textSpacer, 10, glowColor);
                            ArraylistGlowUtils.INSTANCE.drawLineGlow(right + -1.5f, top + 0.0f, 2.0f, textSpacer, 10, glowColor);
                            if (index == 0) {
                                ArraylistGlowUtils.INSTANCE.drawLineGlow(left + -1.5f, top + 0.0f, right - left, 2.0f, 10, glowColor);
                            }
                            if (index == CollectionsKt.getLastIndex(this.modules)) {
                                ArraylistGlowUtils.INSTANCE.drawLineGlow(left + -1.5f, bottom - 2.0f + 0.0f, right - left, 2.0f, 10, glowColor);
                            }
                            if (next != null && nextRight < right) {
                                ArraylistGlowUtils.INSTANCE.drawLineGlow(nextRight + -1.5f, bottom - 2.0f + 0.0f, right - nextRight, 2.0f, 10, glowColor);
                            }
                        }
                        if (!this.getLizzBackground()) ** GOTO lbl413
                        if (!markAsInactive) ** GOTO lbl343
                        v9 = new Color(0, 0, 0, 100).getRGB();
                        ** GOTO lbl382
lbl343:
                        // 1 sources

                        var35_52 = this.getBackgroundMode();
                        tmp = -1;
                        switch (var35_52.hashCode()) {
                            case 154295120: {
                                if (var35_52.equals("Gradient")) {
                                    tmp = 1;
                                }
                                break;
                            }
                            case -1854418717: {
                                if (var35_52.equals("Random")) {
                                    tmp = 2;
                                }
                                break;
                            }
                            case -1656737386: {
                                if (var35_52.equals("Rainbow")) {
                                    tmp = 3;
                                }
                                break;
                            }
                            case 2181788: {
                                if (var35_52.equals("Fade")) {
                                    tmp = 4;
                                }
                                break;
                            }
                        }
                        switch (tmp) {
                            case 1: {
                                v9 = 0;
                                break;
                            }
                            case 3: {
                                v9 = 0;
                                break;
                            }
                            case 2: {
                                v9 = moduleColor;
                                break;
                            }
                            case 4: {
                                v9 = bgFadeColor;
                                break;
                            }
                            default: {
                                v9 = ColorUtils.INSTANCE.withAlpha(this.bgColors.color(), this.getLizzBackgroundAlpha()).getRGB();
                            }
                        }
lbl382:
                        // 6 sources

                        bgColor = v9;
                        var35_53 = GradientShader.begin(markAsInactive == false && Intrinsics.areEqual(this.getBackgroundMode(), "Gradient") != false, gradientX, gradientY, ColorSettingsKt.toColorArray(this.bgGradColors, this.getMaxBackgroundGradientColors()), this.getGradientBackgroundSpeed(), gradientOffset);
                        right = null;
                        try {
                            it = (GradientShader)var35_53;
                            $i$a$-use-Arraylist$drawElement$1$1$4 = false;
                            var39_89 = RainbowShader.begin(Intrinsics.areEqual(this.getBackgroundMode(), "Rainbow"), rainbowX, rainbowY, rainbowOffset);
                            nextRight = null;
                            try {
                                it = (RainbowShader)var39_89;
                                $i$a$-use-Arraylist$drawElement$1$1$4$1 = false;
                                RenderUtils.INSTANCE.drawRect(xPos - 4.0f, yPos, xPos + width + 2.0f, yPos + textSpacer, bgColor);
                                it = Unit.INSTANCE;
                            }
                            catch (Throwable it) {
                                nextRight = it;
                                throw it;
                            }
                            finally {
                                CloseableKt.closeFinally((Closeable)var39_89, nextRight);
                            }
                            it = Unit.INSTANCE;
                        }
                        catch (Throwable it) {
                            right = it;
                            throw it;
                        }
                        finally {
                            CloseableKt.closeFinally(var35_53, right);
                        }
lbl413:
                        // 2 sources

                        bgColor = GradientFontShader.INSTANCE.begin(markAsInactive == false && Intrinsics.areEqual(this.getTextColorMode(), "Gradient") != false, gradientX, gradientY, ColorSettingsKt.toColorArray(this.textGradColors, this.getMaxTextGradientColors()), this.getGradientTextSpeed(), gradientOffset);
                        var35_47 = null;
                        try {
                            it = (GradientFontShader)bgColor;
                            $i$a$-use-Arraylist$drawElement$1$1$5 = false;
                            $i$a$-use-Arraylist$drawElement$1$1$4 = RainbowFontShader.INSTANCE.begin(markAsInactive == false && Intrinsics.areEqual(this.getTextColorMode(), "Rainbow") != false, rainbowX, rainbowY, rainbowOffset);
                            var39_89 = null;
                            try {
                                it = (RainbowFontShader)$i$a$-use-Arraylist$drawElement$1$1$4;
                                $i$a$-use-Arraylist$drawElement$1$1$5$1 = false;
                                v10 = this.getFont();
                                v11 = yPos + this.getTextY();
                                if (!markAsInactive) ** GOTO lbl430
                                v12 = this.inactiveColor;
                                ** GOTO lbl470
lbl430:
                                // 1 sources

                                $i$a$-use-Arraylist$drawElement$1$1$4$1 = this.getTextColorMode();
                                tmp = -1;
                                switch ($i$a$-use-Arraylist$drawElement$1$1$4$1.hashCode()) {
                                    case 154295120: {
                                        if ($i$a$-use-Arraylist$drawElement$1$1$4$1.equals("Gradient")) {
                                            tmp = 1;
                                        }
                                        break;
                                    }
                                    case -1854418717: {
                                        if ($i$a$-use-Arraylist$drawElement$1$1$4$1.equals("Random")) {
                                            tmp = 2;
                                        }
                                        break;
                                    }
                                    case -1656737386: {
                                        if ($i$a$-use-Arraylist$drawElement$1$1$4$1.equals("Rainbow")) {
                                            tmp = 3;
                                        }
                                        break;
                                    }
                                    case 2181788: {
                                        if ($i$a$-use-Arraylist$drawElement$1$1$4$1.equals("Fade")) {
                                            tmp = 4;
                                        }
                                        break;
                                    }
                                }
                                switch (tmp) {
                                    case 1: {
                                        v12 = 0;
                                        break;
                                    }
                                    case 3: {
                                        v12 = 0;
                                        break;
                                    }
                                    case 2: {
                                        v12 = moduleColor;
                                        break;
                                    }
                                    case 4: {
                                        v12 = textFadeColor;
                                        break;
                                    }
                                    default: {
                                        v12 = Intrinsics.areEqual(this.getTextColorMode(), "Custom") != false ? this.textColors.color().getRGB() : lizzColorRGB;
                                    }
                                }
lbl470:
                                // 2 sources

                                var40_100 = v10.drawString(displayString, xPos, v11, v12, this.getTextShadow());
                            }
                            catch (Throwable var40_101) {
                                var39_89 = var40_101;
                                throw var40_101;
                            }
                            finally {
                                CloseableKt.closeFinally($i$a$-use-Arraylist$drawElement$1$1$4, (Throwable)var39_89);
                            }
                            var36_64 = var40_100;
                        }
                        catch (Throwable var36_65) {
                            var35_47 = var36_65;
                            throw var36_65;
                        }
                        finally {
                            CloseableKt.closeFinally(bgColor, (Throwable)var35_47);
                        }
                        if (!markAsInactive) ** GOTO lbl489
                        v13 = this.inactiveColor;
                        ** GOTO lbl544
lbl489:
                        // 1 sources

                        var35_47 = this.getLizzBarColorMode();
                        tmp = -1;
                        switch (var35_47.hashCode()) {
                            case 154295120: {
                                if (var35_47.equals("Gradient")) {
                                    tmp = 1;
                                }
                                break;
                            }
                            case -1854418717: {
                                if (var35_47.equals("Random")) {
                                    tmp = 2;
                                }
                                break;
                            }
                            case -1656737386: {
                                if (var35_47.equals("Rainbow")) {
                                    tmp = 3;
                                }
                                break;
                            }
                            case 2029746065: {
                                if (var35_47.equals("Custom")) {
                                    tmp = 4;
                                }
                                break;
                            }
                            case -1984916852: {
                                if (var35_47.equals("Module")) {
                                    tmp = 5;
                                }
                                break;
                            }
                            case 2181788: {
                                if (var35_47.equals("Fade")) {
                                    tmp = 6;
                                }
                                break;
                            }
                        }
                        switch (tmp) {
                            case 5: {
                                v13 = moduleColor;
                                break;
                            }
                            case 4: {
                                v13 = this.getLizzBarCustomColor().getRGB();
                                break;
                            }
                            case 2: {
                                v13 = moduleColor;
                                break;
                            }
                            case 6: {
                                v13 = lizzBarFadeColor;
                                break;
                            }
                            case 3: {
                                v13 = 0;
                                break;
                            }
                            case 1: {
                                v13 = 0;
                                break;
                            }
                            default: {
                                v13 = this.getLizzBarCustomColor().getRGB();
                            }
                        }
lbl544:
                        // 8 sources

                        barColor = v13;
                        var35_47 = GradientShader.begin(markAsInactive == false && Intrinsics.areEqual(this.getLizzBarColorMode(), "Gradient") != false, gradientX, gradientY, ColorSettingsKt.toColorArray(this.lizzBarGradColors, this.getMaxLizzBarGradientColors()), this.getLizzBarGradientSpeed(), gradientOffset);
                        var36_54 = null;
                        try {
                            it = (GradientShader)var35_47;
                            $i$a$-use-Arraylist$drawElement$1$1$6 = false;
                            var39_89 = RainbowShader.begin(markAsInactive == false && Intrinsics.areEqual(this.getLizzBarColorMode(), "Rainbow") != false, rainbowX, rainbowY, rainbowOffset);
                            var40_90 = null;
                            try {
                                it = (RainbowShader)var39_89;
                                $i$a$-use-Arraylist$drawElement$1$1$6$1 = false;
                                RenderUtils.INSTANCE.drawRect(xPos - this.getLizzBarOffset() - this.getLizzBarWidth(), yPos + 1.0f, xPos - this.getLizzBarOffset(), yPos + textSpacer - 1.0f, barColor);
                                var41_103 = Unit.INSTANCE;
                            }
                            catch (Throwable var41_115) {
                                var40_90 = var41_115;
                                throw var41_115;
                            }
                            finally {
                                CloseableKt.closeFinally((Closeable)var39_89, var40_90);
                            }
                            var37_67 = Unit.INSTANCE;
                        }
                        catch (Throwable var37_80) {
                            var36_54 = var37_80;
                            throw var37_80;
                        }
                        finally {
                            CloseableKt.closeFinally((Closeable)var35_47, var36_54);
                        }
                        v7 = Unit.INSTANCE;
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if (this.getMc().currentScreen instanceof GuiHudDesigner) {
                this.x2 = -2147483648;
                if (this.modules.isEmpty()) {
                    var45_121 = this.getSide().getHorizontal() == Side.Horizontal.LEFT ? new Border(0.0f, -1.0f, 20.0f, 20.0f) : new Border(0.0f, -1.0f, -20.0f, 20.0f);
                    return var45_121;
                }
                for (Module module : this.modules) {
                    switch (WhenMappings.$EnumSwitchMapping$0[this.getSide().getHorizontal().ordinal()]) {
                        case 1: 
                        case 2: {
                            xPos = -((int)module.getSlide()) - 2;
                            if (this.x2 == -2147483648 || xPos < this.x2) {
                                this.x2 = xPos;
                            }
                            v14 = Unit.INSTANCE;
                            break;
                        }
                        case 3: {
                            xPos = (int)module.getSlide() + 16;
                            if (this.x2 == -2147483648 || xPos > this.x2) {
                                this.x2 = xPos;
                            }
                            v14 = Unit.INSTANCE;
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                this.y2 = (this.getSide().getVertical() == Side.Vertical.DOWN ? -textSpacer : textSpacer) * (float)this.modules.size();
                var44_122 = new Border(0.0f, 0.0f, (float)this.x2 - 7.0f, this.y2 - (this.getSide().getVertical() == Side.Vertical.DOWN ? 1.0f : 0.0f));
                return var44_122;
            }
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        GlStateManager.resetColor();
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void updateElement() {
        void $this$filterTo$iv$iv;
        void $this$filter$iv;
        Iterable iterable = Avocado.INSTANCE.getModuleManager();
        Arraylist arraylist = this;
        boolean $i$f$filter = false;
        void var3_4 = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Module it = (Module)element$iv$iv;
            boolean bl = false;
            if (!(it.getSlide() > 0.0f && !it.isHidden())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$sortedBy$iv = (List)destination$iv$iv;
        boolean $i$f$sortedBy = false;
        arraylist.modules = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(this){
            final /* synthetic */ Arraylist this$0;
            {
                this.this$0 = arraylist;
            }

            public final int compare(T a2, T b2) {
                Module it = (Module)a2;
                boolean bl = false;
                Comparable comparable = Integer.valueOf(-Arraylist.access$getFont(this.this$0).getStringWidth(Arraylist.access$getDisplayString(this.this$0, it)));
                it = (Module)b2;
                Comparable comparable2 = comparable;
                bl = false;
                return ComparisonsKt.compareValues(comparable2, -Arraylist.access$getFont(this.this$0).getStringWidth(Arraylist.access$getDisplayString(this.this$0, it)));
            }
        });
    }

    private static final boolean textColors$lambda$0(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getTextColorMode(), "Custom");
    }

    private static final boolean textFadeColors$lambda$1(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getTextColorMode(), "Fade");
    }

    private static final boolean textFadeDistance_delegate$lambda$2(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getTextColorMode(), "Fade");
    }

    private static final boolean gradientTextSpeed_delegate$lambda$3(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getTextColorMode(), "Gradient");
    }

    private static final boolean maxTextGradientColors_delegate$lambda$4(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getTextColorMode(), "Gradient");
    }

    private static final boolean bgColors$lambda$6(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getBackgroundMode(), "Custom");
    }

    private static final boolean bgFadeColors$lambda$7(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getBackgroundMode(), "Fade");
    }

    private static final boolean bgFadeDistance_delegate$lambda$8(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getBackgroundMode(), "Fade");
    }

    private static final boolean gradientBackgroundSpeed_delegate$lambda$9(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getBackgroundMode(), "Gradient");
    }

    private static final boolean maxBackgroundGradientColors_delegate$lambda$10(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getBackgroundMode(), "Gradient");
    }

    private static final boolean lizzBackgroundAlpha_delegate$lambda$12(Arraylist this$0) {
        return this$0.getLizzBackground();
    }

    private static final boolean lizzBarCustomColor_delegate$lambda$13(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getLizzBarColorMode(), "Custom");
    }

    private static final boolean lizzBarFadeColors$lambda$14(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getLizzBarColorMode(), "Fade");
    }

    private static final boolean lizzBarFadeDistance_delegate$lambda$15(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getLizzBarColorMode(), "Fade");
    }

    private static final boolean lizzBarGradientSpeed_delegate$lambda$16(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getLizzBarColorMode(), "Gradient");
    }

    private static final boolean maxLizzBarGradientColors_delegate$lambda$17(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getLizzBarColorMode(), "Gradient");
    }

    private static final boolean saturation_delegate$lambda$19(Arraylist this$0) {
        return this$0.isColorModeUsed("Random");
    }

    private static final boolean brightness_delegate$lambda$20(Arraylist this$0) {
        return this$0.isColorModeUsed("Random");
    }

    private static final boolean rainbowX_delegate$lambda$21(Arraylist this$0) {
        return this$0.isColorModeUsed("Rainbow");
    }

    private static final boolean rainbowY_delegate$lambda$22(Arraylist this$0) {
        return this$0.isColorModeUsed("Rainbow");
    }

    private static final boolean gradientX_delegate$lambda$23(Arraylist this$0) {
        return this$0.isColorModeUsed("Gradient");
    }

    private static final boolean gradientY_delegate$lambda$24(Arraylist this$0) {
        return this$0.isColorModeUsed("Gradient");
    }

    private static final boolean tagsStyle_delegate$lambda$25(Arraylist this$0) {
        return this$0.getTags();
    }

    private static final Unit tagsStyle_delegate$lambda$26(Arraylist this$0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.updateTagDetails();
        return Unit.INSTANCE;
    }

    private static final boolean tagsCase_delegate$lambda$27(Arraylist this$0) {
        return this$0.getTags();
    }

    private static final boolean tagsArrayColor_delegate$lambda$28(Arraylist this$0) {
        return this$0.getTags();
    }

    private static final Unit tagsArrayColor_delegate$lambda$29(Arraylist this$0, boolean it) {
        this$0.updateTagDetails();
        return Unit.INSTANCE;
    }

    private static final boolean animationSpeed_delegate$lambda$30(Arraylist this$0) {
        return Intrinsics.areEqual(this$0.getAnimation(), "Smooth");
    }

    private static final boolean glowCustomColor_delegate$lambda$31(Arraylist this$0) {
        return this$0.getGlow();
    }

    private static final Unit glowCustomColor_delegate$lambda$32(Color it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArraylistGlowUtils.INSTANCE.clearCache();
        return Unit.INSTANCE;
    }

    private static final boolean inactiveStyle_delegate$lambda$33() {
        return GameDetector.INSTANCE.getState();
    }

    public Arraylist() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    public static final /* synthetic */ String access$getTextColorMode(Arraylist $this) {
        return $this.getTextColorMode();
    }

    public static final /* synthetic */ int access$getMaxTextGradientColors(Arraylist $this) {
        return $this.getMaxTextGradientColors();
    }

    public static final /* synthetic */ String access$getBackgroundMode(Arraylist $this) {
        return $this.getBackgroundMode();
    }

    public static final /* synthetic */ int access$getMaxBackgroundGradientColors(Arraylist $this) {
        return $this.getMaxBackgroundGradientColors();
    }

    public static final /* synthetic */ String access$getLizzBarColorMode(Arraylist $this) {
        return $this.getLizzBarColorMode();
    }

    public static final /* synthetic */ int access$getMaxLizzBarGradientColors(Arraylist $this) {
        return $this.getMaxLizzBarGradientColors();
    }

    public static final /* synthetic */ FontRenderer access$getFont(Arraylist $this) {
        return $this.getFont();
    }

    public static final /* synthetic */ String access$getDisplayString(Arraylist $this, Module module) {
        return $this.getDisplayString(module);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Arraylist.class, "textColorMode", "getTextColorMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "textFadeDistance", "getTextFadeDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "gradientTextSpeed", "getGradientTextSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "maxTextGradientColors", "getMaxTextGradientColors()I", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "backgroundMode", "getBackgroundMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "bgFadeDistance", "getBgFadeDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "gradientBackgroundSpeed", "getGradientBackgroundSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "maxBackgroundGradientColors", "getMaxBackgroundGradientColors()I", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzColor", "getLizzColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzBarWidth", "getLizzBarWidth()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzBarOffset", "getLizzBarOffset()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzBackground", "getLizzBackground()Z", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzBackgroundAlpha", "getLizzBackgroundAlpha()I", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzBarColorMode", "getLizzBarColorMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzBarCustomColor", "getLizzBarCustomColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzBarFadeDistance", "getLizzBarFadeDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "lizzBarGradientSpeed", "getLizzBarGradientSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "maxLizzBarGradientColors", "getMaxLizzBarGradientColors()I", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "saturation", "getSaturation()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "brightness", "getBrightness()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "rainbowX", "getRainbowX()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "rainbowY", "getRainbowY()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "gradientX", "getGradientX()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "gradientY", "getGradientY()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "tags", "getTags()Z", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "tagsStyle", "getTagsStyle()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "tagsCase", "getTagsCase()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "tagsArrayColor", "getTagsArrayColor()Z", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "textShadow", "getTextShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "moduleCase", "getModuleCase()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "space", "getSpace()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "textHeight", "getTextHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "textY", "getTextY()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "animation", "getAnimation()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "animationSpeed", "getAnimationSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "glow", "getGlow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "glowCustomColor", "getGlowCustomColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "spacedModules", "getSpacedModules()Z", 0)), Reflection.property1(new PropertyReference1Impl(Arraylist.class, "inactiveStyle", "getInactiveStyle()Ljava/lang/String;", 0))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
        spacedModulesValue = Configurable.boolean$default(Companion, "SpacedModules", false, null, 4, null);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Arraylist$Companion;", "Lnet/ccbluex/avocado/config/Configurable;", "<init>", "()V", "spacedModulesValue", "Lnet/ccbluex/avocado/config/BoolValue;", "getSpacedModulesValue", "()Lnet/ccbluex/avocado/config/BoolValue;", "DEFAULT_GLOW_RADIUS", "", "DEFAULT_GLOW_ALPHA", "DEFAULT_GLOW_LINE_SIZE", "", "DEFAULT_GLOW_OFFSET_X", "DEFAULT_GLOW_OFFSET_Y", "Avocado"})
    public static final class Companion
    extends Configurable {
        private Companion() {
            super("StandaloneArraylist");
        }

        @NotNull
        public final BoolValue getSpacedModulesValue() {
            return spacedModulesValue;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[Side.Horizontal.values().length];
            try {
                nArray[Side.Horizontal.RIGHT.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Horizontal.MIDDLE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Horizontal.LEFT.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

