/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.awt.Color;
import java.io.Closeable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.attack.CPSCounter;
import net.ccbluex.avocado.utils.client.PPSCounter;
import net.ccbluex.avocado.utils.client.ServerUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.movement.BPSUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.movement.TimerBalanceUtils;
import net.ccbluex.avocado.utils.render.ColorSettingsFloat;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorSettingsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.GlowUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.shader.shaders.GradientFontShader;
import net.ccbluex.avocado.utils.render.shader.shaders.GradientShader;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowFontShader;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowShader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Text")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0088\u00012\u00020\u0001:\u0002\u0088\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020\u0018H\u0002J\u0012\u0010z\u001a\u0004\u0018\u00010{2\u0006\u0010|\u001a\u00020\u0018H\u0002J\u0010\u0010}\u001a\u00020\u00182\u0006\u0010|\u001a\u00020\u0018H\u0002J\b\u0010~\u001a\u00020\u007fH\u0016J\n\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0016J#\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0007\u0010\u0083\u0001\u001a\u00020,H\u0016J\u001d\u0010\u0084\u0001\u001a\u00030\u0081\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020,H\u0016R+\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u00188B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010 \u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u001bR\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020302X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u00104\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b5\u0010(R+\u00107\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00068B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b;\u0010*\u001a\u0004\b8\u0010(\"\u0004\b9\u0010:R\u001b\u0010<\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b>\u0010#\u001a\u0004\b=\u0010\u001bR\u000e\u0010?\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010@\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010*\u001a\u0004\bA\u0010(R\u001b\u0010C\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u00100\u001a\u0004\bD\u0010.R\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020302X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010G\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u0010*\u001a\u0004\bH\u0010(R\u000e\u0010J\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010M\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010*\u001a\u0004\bN\u0010(R\u001b\u0010P\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bR\u0010*\u001a\u0004\bQ\u0010(R\u001b\u0010S\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bU\u0010*\u001a\u0004\bT\u0010(R\u001b\u0010V\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bX\u0010*\u001a\u0004\bW\u0010(R+\u0010Y\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\\\u0010\u0013\u001a\u0004\bZ\u0010\u000f\"\u0004\b[\u0010\u0011R\u000e\u0010]\u001a\u00020^X\u0082\u0004\u00a2\u0006\u0002\n\u0000R+\u0010_\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\bb\u0010\u0013\u001a\u0004\b`\u0010\u000f\"\u0004\ba\u0010\u0011R+\u0010c\u001a\u00020,2\u0006\u0010\u000b\u001a\u00020,8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\bg\u00100\u001a\u0004\bd\u0010.\"\u0004\be\u0010fR+\u0010i\u001a\u00020h2\u0006\u0010\u000b\u001a\u00020h8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u000e\u0010p\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020,X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020sX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010u\u001a\u00020\u00188BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bv\u0010\u001bR$\u0010w\u001a\u00020h2\u0006\u0010L\u001a\u00020h8B@BX\u0082\u000e\u00a2\u0006\f\u001a\u0004\bx\u0010k\"\u0004\by\u0010m\u00a8\u0006\u0089\u0001"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Text;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "<set-?>", "", "onScaffold", "getOnScaffold", "()Z", "setOnScaffold", "(Z)V", "onScaffold$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "showBlock", "getShowBlock", "setShowBlock", "showBlock$delegate", "", "displayString", "getDisplayString", "()Ljava/lang/String;", "setDisplayString", "(Ljava/lang/String;)V", "displayString$delegate", "Lnet/ccbluex/avocado/config/TextValue;", "textColorMode", "getTextColorMode", "textColorMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "colors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "gradientTextSpeed", "getGradientTextSpeed", "()F", "gradientTextSpeed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "maxTextGradientColors", "", "getMaxTextGradientColors", "()I", "maxTextGradientColors$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "textGradColors", "", "Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat;", "roundedBackgroundRadius", "getRoundedBackgroundRadius", "roundedBackgroundRadius$delegate", "backgroundScale", "getBackgroundScale", "setBackgroundScale", "(F)V", "backgroundScale$delegate", "backgroundMode", "getBackgroundMode", "backgroundMode$delegate", "bgColors", "gradientBackgroundSpeed", "getGradientBackgroundSpeed", "gradientBackgroundSpeed$delegate", "maxBackgroundGradientColors", "getMaxBackgroundGradientColors", "maxBackgroundGradientColors$delegate", "bgGradColors", "backgroundBorder", "getBackgroundBorder", "backgroundBorder$delegate", "bgBorderColors", "isColorModeUsed", "value", "rainbowX", "getRainbowX", "rainbowX$delegate", "rainbowY", "getRainbowY", "rainbowY$delegate", "gradientX", "getGradientX", "gradientX$delegate", "gradientY", "getGradientY", "gradientY$delegate", "shadow", "getShadow", "setShadow", "shadow$delegate", "font", "Lnet/ccbluex/avocado/config/FontValue;", "glowEnabled", "getGlowEnabled", "setGlowEnabled", "glowEnabled$delegate", "glowRadius", "getGlowRadius", "setGlowRadius", "(I)V", "glowRadius$delegate", "Ljava/awt/Color;", "glowColor", "getGlowColor", "()Ljava/awt/Color;", "setGlowColor", "(Ljava/awt/Color;)V", "glowColor$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "editMode", "editTicks", "prevClick", "", "displayText", "display", "getDisplay", "color", "getColor", "setColor", "getReplacement", "", "str", "multiReplace", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "updateElement", "", "handleMouseClick", "mouseButton", "handleKey", "c", "", "keyCode", "Companion", "Avocado"})
@SourceDebugExtension(value={"SMAP\nText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Text.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Text\n+ 2 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsFloat$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,458:1\n33#2,4:459\n33#2,4:467\n1557#3:463\n1628#3,3:464\n1557#3:471\n1628#3,3:472\n47#4,7:475\n*S KotlinDebug\n*F\n+ 1 Text.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Text\n*L\n143#1:459,4\n160#1:467,4\n143#1:463\n143#1:464,3\n160#1:471\n160#1:472,3\n316#1:475,7\n*E\n"})
public final class Text
extends Element {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final BoolValue onScaffold$delegate;
    @NotNull
    private final BoolValue showBlock$delegate;
    @NotNull
    private final TextValue displayString$delegate;
    @NotNull
    private final ListValue textColorMode$delegate;
    @NotNull
    private final ColorSettingsInteger colors;
    @NotNull
    private final FloatValue gradientTextSpeed$delegate;
    @NotNull
    private final IntValue maxTextGradientColors$delegate;
    @NotNull
    private final List<ColorSettingsFloat> textGradColors;
    @NotNull
    private final FloatValue roundedBackgroundRadius$delegate;
    @NotNull
    private final FloatValue backgroundScale$delegate;
    @NotNull
    private final ListValue backgroundMode$delegate;
    @NotNull
    private final ColorSettingsInteger bgColors;
    @NotNull
    private final FloatValue gradientBackgroundSpeed$delegate;
    @NotNull
    private final IntValue maxBackgroundGradientColors$delegate;
    @NotNull
    private final List<ColorSettingsFloat> bgGradColors;
    @NotNull
    private final FloatValue backgroundBorder$delegate;
    @NotNull
    private final ColorSettingsInteger bgBorderColors;
    @NotNull
    private final FloatValue rainbowX$delegate;
    @NotNull
    private final FloatValue rainbowY$delegate;
    @NotNull
    private final FloatValue gradientX$delegate;
    @NotNull
    private final FloatValue gradientY$delegate;
    @NotNull
    private final BoolValue shadow$delegate;
    @NotNull
    private final FontValue font;
    @NotNull
    private final BoolValue glowEnabled$delegate;
    @NotNull
    private final IntValue glowRadius$delegate;
    @NotNull
    private final ColorValue glowColor$delegate;
    private boolean editMode;
    private int editTicks;
    private long prevClick;
    @NotNull
    private String displayText;
    @NotNull
    private static final SimpleDateFormat DATE_FORMAT;
    @NotNull
    private static final SimpleDateFormat HOUR_FORMAT;
    @NotNull
    private static final DecimalFormat DECIMAL_FORMAT;

    public Text(double x, double y, float scale, @NotNull Side side) {
        int it$iv;
        String name$iv;
        boolean bl;
        Collection collection;
        int item$iv$iv$iv;
        Iterable $this$mapTo$iv$iv$iv;
        Intrinsics.checkNotNullParameter(side, "side");
        super("Text", x, y, scale, side);
        this.onScaffold$delegate = Configurable.boolean$default(this, "ScaffoldOnly", false, null, 4, null);
        this.showBlock$delegate = Configurable.boolean$default(this, "ShowBlock", false, null, 4, null);
        this.displayString$delegate = Configurable.text$default(this, "DisplayText", "", null, 4, null);
        Object object = new String[]{"Custom", "Rainbow", "Gradient"};
        this.textColorMode$delegate = Configurable.choices$default(this, "Text-ColorMode", object, "Gradient", null, 8, null);
        this.colors = new ColorSettingsInteger(this, "TextColor", null, true, () -> Text.colors$lambda$0(this), 4, null);
        this.gradientTextSpeed$delegate = Configurable.float$default(this, "Text-Gradient-Speed", 1.0f, RangesKt.rangeTo(0.5f, 10.0f), null, () -> Text.gradientTextSpeed_delegate$lambda$1(this), 8, null);
        this.maxTextGradientColors$delegate = Configurable.int$default(this, "Max-Text-Gradient-Colors", 4, new IntRange(1, 9), null, () -> Text.maxTextGradientColors_delegate$lambda$2(this), 8, null);
        object = ColorSettingsFloat.Companion;
        String string = "Text-Gradient";
        Text text = this;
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
                final /* synthetic */ Text this$0;
                {
                    this.$it = $it;
                    this.this$0 = text;
                }

                public final Boolean invoke() {
                    int it = this.$it;
                    boolean bl = false;
                    return Intrinsics.areEqual(Text.access$getTextColorMode(this.this$0), "Gradient") && it <= Text.access$getMaxTextGradientColors(this.this$0);
                }
            }));
        }
        text.textGradColors = (List)destination$iv$iv$iv;
        this.roundedBackgroundRadius$delegate = Configurable.float$default(this, "RoundedBackGround-Radius", 3.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, null);
        this.backgroundScale$delegate = Configurable.float$default(this, "Background-Scale", 1.0f, RangesKt.rangeTo(1.0f, 3.0f), null, null, 24, null);
        Object $this$iv = new String[]{"Custom", "Rainbow", "Gradient"};
        this.backgroundMode$delegate = Configurable.choices$default(this, "Background-ColorMode", $this$iv, "Custom", null, 8, null);
        this.bgColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(this, "BackgroundColor", null, false, () -> Text.bgColors$lambda$4(this), 12, null), 0, 0, 0, 0, 7, null);
        this.gradientBackgroundSpeed$delegate = Configurable.float$default(this, "Background-Gradient-Speed", 1.0f, RangesKt.rangeTo(0.5f, 10.0f), null, () -> Text.gradientBackgroundSpeed_delegate$lambda$5(this), 8, null);
        this.maxBackgroundGradientColors$delegate = Configurable.int$default(this, "Max-Background-Gradient-Colors", 4, new IntRange(1, 9), null, () -> Text.maxBackgroundGradientColors_delegate$lambda$6(this), 8, null);
        $this$iv = ColorSettingsFloat.Companion;
        name$iv = "Background-Gradient";
        text = this;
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
                final /* synthetic */ Text this$0;
                {
                    this.$it = $it;
                    this.this$0 = text;
                }

                public final Boolean invoke() {
                    int it = this.$it;
                    boolean bl = false;
                    return Intrinsics.areEqual(Text.access$getBackgroundMode(this.this$0), "Gradient") && it <= Text.access$getMaxBackgroundGradientColors(this.this$0);
                }
            }));
        }
        text.bgGradColors = (List)destination$iv$iv$iv;
        this.backgroundBorder$delegate = Configurable.float$default(this, "BackgroundBorder-Width", 0.5f, RangesKt.rangeTo(0.5f, 5.0f), null, null, 24, null);
        this.bgBorderColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(this, "BackgroundBorderColor", null, false, null, 28, null), 0, 0, 0, 0, 7, null);
        this.rainbowX$delegate = Configurable.float$default(this, "Rainbow-X", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Text.rainbowX_delegate$lambda$8(this), 8, null);
        this.rainbowY$delegate = Configurable.float$default(this, "Rainbow-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Text.rainbowY_delegate$lambda$9(this), 8, null);
        this.gradientX$delegate = Configurable.float$default(this, "Gradient-X", -500.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Text.gradientX_delegate$lambda$10(this), 8, null);
        this.gradientY$delegate = Configurable.float$default(this, "Gradient-Y", -1500.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Text.gradientY_delegate$lambda$11(this), 8, null);
        this.shadow$delegate = Configurable.boolean$default(this, "Shadow", false, null, 4, null);
        this.font = Configurable.font$default(this, "Font", Fonts.INSTANCE.getFontProductSans45(), null, 4, null);
        this.glowEnabled$delegate = Configurable.boolean$default(this, "Glow", true, null, 4, null);
        this.glowRadius$delegate = Configurable.int$default(this, "GlowRadius", 20, new IntRange(4, 40), null, () -> Text.glowRadius_delegate$lambda$12(this), 8, null);
        this.glowColor$delegate = Configurable.color$default((Configurable)this, "GlowColor", new Color(0, 0, 0, 160), false, () -> Text.glowColor_delegate$lambda$13(this), 4, null);
        this.displayText = this.getDisplay();
    }

    public /* synthetic */ Text(double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 10.0;
        }
        if ((n & 2) != 0) {
            d3 = 10.0;
        }
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        if ((n & 8) != 0) {
            side = Side.Companion.default();
        }
        this(d2, d3, f, side);
    }

    private final boolean getOnScaffold() {
        return (Boolean)this.onScaffold$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final void setOnScaffold(boolean bl) {
        this.onScaffold$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[0], bl);
    }

    private final boolean getShowBlock() {
        return (Boolean)this.showBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final void setShowBlock(boolean bl) {
        this.showBlock$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[1], bl);
    }

    private final String getDisplayString() {
        return (String)this.displayString$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final void setDisplayString(String string) {
        this.displayString$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[2], string);
    }

    private final String getTextColorMode() {
        return (String)this.textColorMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final float getGradientTextSpeed() {
        return ((Number)this.gradientTextSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final int getMaxTextGradientColors() {
        return ((Number)this.maxTextGradientColors$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final float getRoundedBackgroundRadius() {
        return ((Number)this.roundedBackgroundRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final float getBackgroundScale() {
        return ((Number)this.backgroundScale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    private final void setBackgroundScale(float f) {
        this.backgroundScale$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[7], Float.valueOf(f));
    }

    private final String getBackgroundMode() {
        return (String)this.backgroundMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8]);
    }

    private final float getGradientBackgroundSpeed() {
        return ((Number)this.gradientBackgroundSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final int getMaxBackgroundGradientColors() {
        return ((Number)this.maxBackgroundGradientColors$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).intValue();
    }

    private final float getBackgroundBorder() {
        return ((Number)this.backgroundBorder$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    private final boolean isColorModeUsed(String value) {
        return Intrinsics.areEqual(this.getTextColorMode(), value) || Intrinsics.areEqual(this.getBackgroundMode(), value);
    }

    private final float getRainbowX() {
        return ((Number)this.rainbowX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).floatValue();
    }

    private final float getRainbowY() {
        return ((Number)this.rainbowY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).floatValue();
    }

    private final float getGradientX() {
        return ((Number)this.gradientX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14])).floatValue();
    }

    private final float getGradientY() {
        return ((Number)this.gradientY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).floatValue();
    }

    private final boolean getShadow() {
        return (Boolean)this.shadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[16]);
    }

    private final void setShadow(boolean bl) {
        this.shadow$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[16], bl);
    }

    private final boolean getGlowEnabled() {
        return (Boolean)this.glowEnabled$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final void setGlowEnabled(boolean bl) {
        this.glowEnabled$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[17], bl);
    }

    private final int getGlowRadius() {
        return ((Number)this.glowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18])).intValue();
    }

    private final void setGlowRadius(int n) {
        this.glowRadius$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[18], n);
    }

    private final Color getGlowColor() {
        return this.glowColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    private final void setGlowColor(Color color) {
        this.glowColor$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[19], color);
    }

    private final String getDisplay() {
        String textContent = ((CharSequence)this.getDisplayString()).length() == 0 && !this.editMode ? "Text Element" : this.getDisplayString();
        return this.multiReplace(textContent);
    }

    private final Color getColor() {
        return this.colors.color();
    }

    private final void setColor(Color value) {
        this.colors.with(value);
    }

    /*
     * WARNING - bad return control flow
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final Object getReplacement(String str) {
        Object object;
        block121: {
            block122: {
                block118: {
                    block120: {
                        block119: {
                            block116: {
                                EntityPlayerSP thePlayer = this.getMc().thePlayer;
                                if (thePlayer == null) break block116;
                                String string = str.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                                switch (string) {
                                    case "x": {
                                        return DECIMAL_FORMAT.format(thePlayer.posX);
                                    }
                                    case "y": {
                                        return DECIMAL_FORMAT.format(thePlayer.posY);
                                    }
                                    case "z": {
                                        return DECIMAL_FORMAT.format(thePlayer.posZ);
                                    }
                                    case "xdp": {
                                        return thePlayer.posX;
                                    }
                                    case "ydp": {
                                        return thePlayer.posY;
                                    }
                                    case "zdp": {
                                        return thePlayer.posZ;
                                    }
                                    case "velocity": {
                                        return DECIMAL_FORMAT.format(Float.valueOf(MovementUtils.INSTANCE.getSpeed()));
                                    }
                                    case "ping": {
                                        return PlayerExtensionKt.getPing(thePlayer);
                                    }
                                    case "health": {
                                        return DECIMAL_FORMAT.format(Float.valueOf(thePlayer.getHealth()));
                                    }
                                    case "maxhealth": {
                                        return DECIMAL_FORMAT.format(Float.valueOf(thePlayer.getMaxHealth()));
                                    }
                                    case "yaw": {
                                        return DECIMAL_FORMAT.format(Float.valueOf(thePlayer.rotationYaw));
                                    }
                                    case "pitch": {
                                        return DECIMAL_FORMAT.format(Float.valueOf(thePlayer.rotationPitch));
                                    }
                                    case "yawint": {
                                        String string2 = DECIMAL_FORMAT.format(Float.valueOf(thePlayer.rotationYaw));
                                        Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
                                        return Integer.parseInt(string2);
                                    }
                                    case "pitchint": {
                                        String string3 = DECIMAL_FORMAT.format(Float.valueOf(thePlayer.rotationPitch));
                                        Intrinsics.checkNotNullExpressionValue(string3, "format(...)");
                                        return Integer.parseInt(string3);
                                    }
                                    case "food": {
                                        return thePlayer.getFoodStats().getFoodLevel();
                                    }
                                    case "onground": {
                                        return thePlayer.onGround;
                                    }
                                    case "timerbalance": 
                                    case "tbalance": {
                                        return TimerBalanceUtils.INSTANCE.getBalance() + "ms";
                                    }
                                    case "blocking": 
                                    case "block": {
                                        ItemStack itemStack = thePlayer.getHeldItem();
                                        return (itemStack != null ? itemStack.getItem() : null) instanceof ItemSword && (KillAura.INSTANCE.getBlockStatus() || thePlayer.isUsingItem() || thePlayer.isBlocking());
                                    }
                                    case "sneak": 
                                    case "sneaking": {
                                        return thePlayer.isSneaking() || this.getMc().gameSettings.keyBindSneak.isKeyDown();
                                    }
                                    case "sprint": 
                                    case "sprinting": {
                                        return thePlayer.serverSprintState || thePlayer.isSprinting() || this.getMc().gameSettings.keyBindSprint.isKeyDown();
                                    }
                                    case "inventory": 
                                    case "inv": {
                                        return this.getMc().currentScreen instanceof GuiInventory || this.getMc().currentScreen instanceof GuiContainer;
                                    }
                                    case "serverslot": {
                                        return SilentHotbar.INSTANCE.getCurrentSlot();
                                    }
                                    case "clientslot": {
                                        InventoryPlayer inventoryPlayer = thePlayer.inventory;
                                        if (inventoryPlayer == null) return null;
                                        Integer n = inventoryPlayer.currentItem;
                                        return n;
                                    }
                                    case "blockpersecond": 
                                    case "bps": {
                                        return DECIMAL_FORMAT.format(BPSUtils.INSTANCE.getBPS());
                                    }
                                    case "blockcount": 
                                    case "blockamount": {
                                        return InventoryUtils.INSTANCE.blocksAmount();
                                    }
                                }
                            }
                            String string = str.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                            String string4 = string;
                            switch (string4.hashCode()) {
                                case 3076014: {
                                    if (!string4.equals("date")) {
                                        return null;
                                    }
                                    break block118;
                                }
                                case 3494900: {
                                    if (string4.equals("rcps")) return CPSCounter.getCPS$default(CPSCounter.INSTANCE, CPSCounter.MouseButton.RIGHT, 0, 2, null);
                                    return null;
                                }
                                case -979314494: {
                                    if (!string4.equals("clientcommit")) {
                                        return null;
                                    }
                                    break block119;
                                }
                                case -215825919: {
                                    if (string4.equals("clientcreator")) return "CCBlueX, BPM";
                                    return null;
                                }
                                case -892772691: {
                                    if (string4.equals("clientversion")) break;
                                    return null;
                                }
                                case 98726: {
                                    if (string4.equals("cps")) return CPSCounter.getCPS$default(CPSCounter.INSTANCE, CPSCounter.MouseButton.LEFT, 0, 2, null);
                                    return null;
                                }
                                case 101609: {
                                    if (!string4.equals("fps")) {
                                        return null;
                                    }
                                    break block120;
                                }
                                case 3316154: {
                                    if (string4.equals("lcps")) return CPSCounter.getCPS$default(CPSCounter.INSTANCE, CPSCounter.MouseButton.LEFT, 0, 2, null);
                                    return null;
                                }
                                case 3345945: {
                                    if (string4.equals("mcps")) return CPSCounter.getCPS$default(CPSCounter.INSTANCE, CPSCounter.MouseButton.MIDDLE, 0, 2, null);
                                    return null;
                                }
                                case 1626039780: {
                                    if (string4.equals("pps_sent")) return PPSCounter.INSTANCE.getPPS(PPSCounter.PacketType.SEND);
                                    return null;
                                }
                                case 1103204566: {
                                    if (string4.equals("clientname")) return "Avocado";
                                    return null;
                                }
                                case -1030827754: {
                                    if (string4.equals("clientauthor")) return "CCBlueX, BPM";
                                    return null;
                                }
                                case 334854701: {
                                    if (string4.equals("pps_received")) return PPSCounter.INSTANCE.getPPS(PPSCounter.PacketType.RECEIVED);
                                    return null;
                                }
                                case 1379104682: {
                                    if (!string4.equals("serverip")) {
                                        return null;
                                    }
                                    break block121;
                                }
                                case 3560141: {
                                    if (!string4.equals("time")) {
                                        return null;
                                    }
                                    break block122;
                                }
                                case -265713450: {
                                    if (!string4.equals("username")) return null;
                                    object = this.getMc().session.getUsername();
                                    return object;
                                }
                            }
                            object = Avocado.INSTANCE.getClientVersionText();
                            return object;
                        }
                        object = Avocado.INSTANCE.getClientCommit();
                        return object;
                    }
                    object = Minecraft.getDebugFPS();
                    return object;
                }
                object = DATE_FORMAT.format(System.currentTimeMillis());
                return object;
            }
            object = HOUR_FORMAT.format(System.currentTimeMillis());
            return object;
        }
        object = ServerUtils.INSTANCE.getRemoteIp();
        return object;
        return null;
    }

    private final String multiReplace(String str) {
        int lastPercent = -1;
        StringBuilder result2 = new StringBuilder();
        int n = ((CharSequence)str).length();
        for (int i2 = 0; i2 < n; ++i2) {
            if (str.charAt(i2) == '%') {
                if (lastPercent != -1) {
                    if (lastPercent + 1 != i2) {
                        String string = str.substring(lastPercent + 1, i2);
                        Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                        Object replacement = this.getReplacement(string);
                        if (replacement != null) {
                            result2.append(replacement);
                            lastPercent = -1;
                            continue;
                        }
                    }
                    result2.append(str, lastPercent, i2);
                }
                lastPercent = i2;
                continue;
            }
            if (lastPercent != -1) continue;
            result2.append(str.charAt(i2));
        }
        if (lastPercent != -1) {
            result2.append(str, lastPercent, str.length());
        }
        String string = result2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Override
    @NotNull
    public Border drawElement() {
        v0 = this.getMc().thePlayer;
        v1 = v0 != null && (v0 = v0.inventory) != null ? v0.getStackInSlot(SilentHotbar.INSTANCE.getCurrentSlot()) : (stack = null);
        if (!this.getShowBlock()) ** GOTO lbl-1000
        v2 = stack;
        if ((v2 != null ? v2.getItem() : null) instanceof ItemBlock) {
            v3 = true;
        } else lbl-1000:
        // 2 sources

        {
            v3 = false;
        }
        shouldRender = v3;
        blockScale = shouldRender != false ? 2.5f : 1.0f;
        fontRenderer = (FontRenderer)this.font.get();
        v4 = fontRenderer instanceof GameFontRenderer != false ? (GameFontRenderer)fontRenderer : null;
        fontHeight = (v4 != null ? v4.getHeight() : fontRenderer.FONT_HEIGHT) + 2;
        underscore = this.editMode != false && this.getMc().currentScreen instanceof GuiHudDesigner != false && this.editTicks <= 40 ? "_" : "";
        underscoreWidth = fontRenderer.getStringWidth(underscore);
        width = (float)fontRenderer.getStringWidth(this.displayText) + underscoreWidth;
        heightPadding = Intrinsics.areEqual(fontRenderer, this.getMc().fontRendererObj) != false ? 1.0f : 0.0f;
        bgScale = Math.max(this.getBackgroundScale(), 1.0f);
        horizontalPadding = (shouldRender != false ? 16.0f : 2.0f) + blockScale;
        verticalPadding = (shouldRender != false ? 3.0f : 2.0f + heightPadding) + (blockScale - 1.0f);
        scaledWidth = width + horizontalPadding * bgScale;
        scaledHeight = (float)fontHeight + verticalPadding * bgScale - 1.0f;
        var16_15 = new float[]{-horizontalPadding * bgScale, -verticalPadding * bgScale, scaledWidth - (shouldRender != false ? 16.0f : 0.0f), scaledHeight};
        rectPos = var16_15;
        this_$iv = AWTFontRenderer.Companion;
        $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            $i$a$-assumeNonVolatile-Text$drawElement$1 = false;
            if (Scaffold.INSTANCE.handleEvents() && this.getOnScaffold() || !this.getOnScaffold() || this.getMc().currentScreen instanceof GuiHudDesigner) {
                rainbow = Intrinsics.areEqual(this.getTextColorMode(), "Rainbow");
                gradient = Intrinsics.areEqual(this.getTextColorMode(), "Gradient");
                gradientOffset = (float)(System.currentTimeMillis() % (long)10000) / 10000.0f;
                gradientX = this.getGradientX() == 0.0f != false ? 0.0f : 1.0f / this.getGradientX();
                gradientY = this.getGradientY() == 0.0f != false ? 0.0f : 1.0f / this.getGradientY();
                rainbowOffset = (float)(System.currentTimeMillis() % (long)10000) / 10000.0f;
                rainbowX = this.getRainbowX() == 0.0f != false ? 0.0f : 1.0f / this.getRainbowX();
                v5 = rainbowY = this.getRainbowY() == 0.0f != false ? 0.0f : 1.0f / this.getRainbowY();
                if (this.getGlowEnabled()) {
                    GlowUtils.INSTANCE.drawGlow(rectPos[0], rectPos[1], rectPos[2] - rectPos[0], rectPos[3] - rectPos[1], this.getGlowRadius(), this.getGlowColor());
                }
                var27_27 = GradientShader.begin(Intrinsics.areEqual(this.getBackgroundMode(), "Gradient"), gradientX, gradientY, ColorSettingsKt.toColorArray(this.bgGradColors, this.getMaxBackgroundGradientColors()), this.getGradientBackgroundSpeed(), gradientOffset);
                var28_29 = null;
                try {
                    it = (GradientShader)var27_27;
                    $i$a$-use-Text$drawElement$1$1 = false;
                    var31_37 = RainbowShader.begin(Intrinsics.areEqual(this.getBackgroundMode(), "Rainbow"), rainbowX, rainbowY, rainbowOffset);
                    var32_39 = null;
                    try {
                        it = (RainbowShader)var31_37;
                        $i$a$-use-Text$drawElement$1$1$1 = false;
                        var35_47 = this.getBackgroundMode();
                        RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, rectPos[0], rectPos[1], rectPos[2], rectPos[3], Intrinsics.areEqual(var35_47, "Gradient") != false ? 0 : (Intrinsics.areEqual(var35_47, "Rainbow") != false ? 0 : this.bgColors.color().getRGB()), this.getRoundedBackgroundRadius(), null, 64, null);
                        var33_40 = Unit.INSTANCE;
                    }
                    catch (Throwable var33_41) {
                        var32_39 = var33_41;
                        throw var33_41;
                    }
                    finally {
                        CloseableKt.closeFinally(var31_37, (Throwable)var32_39);
                    }
                    var29_30 = Unit.INSTANCE;
                }
                catch (Throwable var29_31) {
                    var28_29 = var29_31;
                    throw var29_31;
                }
                finally {
                    CloseableKt.closeFinally(var27_27, (Throwable)var28_29);
                }
                if (this.bgBorderColors.color().getAlpha() > 0) {
                    RenderUtils.INSTANCE.drawRoundedBorder(rectPos[0], rectPos[1], rectPos[2], rectPos[3], this.getBackgroundBorder(), this.bgBorderColors.color().getRGB(), this.getRoundedBackgroundRadius());
                }
                if (this.getShowBlock()) {
                    GL11.glPushMatrix();
                    RenderHelper.enableGUIStandardItemLighting();
                    if (this.getMc().currentScreen instanceof GuiHudDesigner) {
                        GL11.glDisable(2929);
                    }
                    if (shouldRender) {
                        this.getMc().getRenderItem().renderItemAndEffectIntoGUI(stack, -18, -3);
                    }
                    RenderHelper.disableStandardItemLighting();
                    GlStateManager.enableAlpha();
                    GlStateManager.disableBlend();
                    GlStateManager.disableLighting();
                    if (this.getMc().currentScreen instanceof GuiHudDesigner) {
                        GL11.glEnable(2929);
                    }
                    GL11.glPopMatrix();
                }
                colorToUse = rainbow != false || gradient != false ? 0 : this.getColor().getRGB();
                var28_29 = GradientFontShader.INSTANCE.begin(gradient, gradientX, gradientY, ColorSettingsKt.toColorArray(this.textGradColors, this.getMaxTextGradientColors()), this.getGradientTextSpeed(), gradientOffset);
                var29_30 = null;
                try {
                    it = (GradientFontShader)var28_29;
                    $i$a$-use-Text$drawElement$1$2 = false;
                    var32_39 = RainbowFontShader.INSTANCE.begin(rainbow, rainbowX, rainbowY, rainbowOffset);
                    var33_40 = null;
                    try {
                        it = (RainbowFontShader)var32_39;
                        $i$a$-use-Text$drawElement$1$2$1 = false;
                        fontRenderer.drawString(this.displayText, 0.0f, (float)2 - heightPadding, colorToUse, this.getShadow());
                        if (this.editMode && this.getMc().currentScreen instanceof GuiHudDesigner && this.editTicks <= 40) {
                            fontRenderer.drawString("_", width - underscoreWidth, 0.0f, colorToUse, this.getShadow());
                        }
                        var34_44 = Unit.INSTANCE;
                    }
                    catch (Throwable var34_45) {
                        var33_40 = var34_45;
                        throw var34_45;
                    }
                    finally {
                        CloseableKt.closeFinally((Closeable)var32_39, (Throwable)var33_40);
                    }
                    var30_34 = Unit.INSTANCE;
                }
                catch (Throwable var30_35) {
                    var29_30 = var30_35;
                    throw var30_35;
                }
                finally {
                    CloseableKt.closeFinally((Closeable)var28_29, (Throwable)var29_30);
                }
            }
            if (this.editMode && !(this.getMc().currentScreen instanceof GuiHudDesigner)) {
                this.editMode = false;
                this.updateElement();
            }
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        return new Border(rectPos[0], rectPos[1], rectPos[2], rectPos[3]);
    }

    @Override
    public void updateElement() {
        this.editTicks += 5;
        if (this.editTicks > 80) {
            this.editTicks = 0;
        }
        this.displayText = this.editMode ? this.getDisplayString() : this.getDisplay();
    }

    @Override
    public void handleMouseClick(double x, double y, int mouseButton) {
        if (this.isInBorder(x, y) && mouseButton == 0) {
            if (System.currentTimeMillis() - this.prevClick <= 250L) {
                this.editMode = true;
            }
            this.prevClick = System.currentTimeMillis();
        } else {
            this.editMode = false;
        }
    }

    @Override
    public void handleKey(char c2, int keyCode) {
        if (this.editMode && this.getMc().currentScreen instanceof GuiHudDesigner) {
            if (keyCode == 14) {
                if (((CharSequence)this.getDisplayString()).length() > 0) {
                    this.setDisplayString(StringsKt.dropLast(this.getDisplayString(), 1));
                }
                this.updateElement();
                return;
            }
            if (ColorUtils.INSTANCE.isAllowedCharacter(c2) || c2 == '\u00a7') {
                this.setDisplayString(this.getDisplayString() + c2);
            }
            this.updateElement();
        }
    }

    private static final boolean colors$lambda$0(Text this$0) {
        return Intrinsics.areEqual(this$0.getTextColorMode(), "Custom");
    }

    private static final boolean gradientTextSpeed_delegate$lambda$1(Text this$0) {
        return Intrinsics.areEqual(this$0.getTextColorMode(), "Gradient");
    }

    private static final boolean maxTextGradientColors_delegate$lambda$2(Text this$0) {
        return Intrinsics.areEqual(this$0.getTextColorMode(), "Gradient");
    }

    private static final boolean bgColors$lambda$4(Text this$0) {
        return Intrinsics.areEqual(this$0.getBackgroundMode(), "Custom");
    }

    private static final boolean gradientBackgroundSpeed_delegate$lambda$5(Text this$0) {
        return Intrinsics.areEqual(this$0.getBackgroundMode(), "Gradient");
    }

    private static final boolean maxBackgroundGradientColors_delegate$lambda$6(Text this$0) {
        return Intrinsics.areEqual(this$0.getBackgroundMode(), "Gradient");
    }

    private static final boolean rainbowX_delegate$lambda$8(Text this$0) {
        return this$0.isColorModeUsed("Rainbow");
    }

    private static final boolean rainbowY_delegate$lambda$9(Text this$0) {
        return this$0.isColorModeUsed("Rainbow");
    }

    private static final boolean gradientX_delegate$lambda$10(Text this$0) {
        return this$0.isColorModeUsed("Gradient");
    }

    private static final boolean gradientY_delegate$lambda$11(Text this$0) {
        return this$0.isColorModeUsed("Gradient");
    }

    private static final boolean glowRadius_delegate$lambda$12(Text this$0) {
        return this$0.getGlowEnabled();
    }

    private static final boolean glowColor_delegate$lambda$13(Text this$0) {
        return this$0.getGlowEnabled();
    }

    public Text() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    public static final /* synthetic */ String access$getTextColorMode(Text $this) {
        return $this.getTextColorMode();
    }

    public static final /* synthetic */ int access$getMaxTextGradientColors(Text $this) {
        return $this.getMaxTextGradientColors();
    }

    public static final /* synthetic */ String access$getBackgroundMode(Text $this) {
        return $this.getBackgroundMode();
    }

    public static final /* synthetic */ int access$getMaxBackgroundGradientColors(Text $this) {
        return $this.getMaxBackgroundGradientColors();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(Text.class, "onScaffold", "getOnScaffold()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Text.class, "showBlock", "getShowBlock()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Text.class, "displayString", "getDisplayString()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "textColorMode", "getTextColorMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "gradientTextSpeed", "getGradientTextSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "maxTextGradientColors", "getMaxTextGradientColors()I", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "roundedBackgroundRadius", "getRoundedBackgroundRadius()F", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Text.class, "backgroundScale", "getBackgroundScale()F", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "backgroundMode", "getBackgroundMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "gradientBackgroundSpeed", "getGradientBackgroundSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "maxBackgroundGradientColors", "getMaxBackgroundGradientColors()I", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "backgroundBorder", "getBackgroundBorder()F", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "rainbowX", "getRainbowX()F", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "rainbowY", "getRainbowY()F", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "gradientX", "getGradientX()F", 0)), Reflection.property1(new PropertyReference1Impl(Text.class, "gradientY", "getGradientY()F", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Text.class, "shadow", "getShadow()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Text.class, "glowEnabled", "getGlowEnabled()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Text.class, "glowRadius", "getGlowRadius()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Text.class, "glowColor", "getGlowColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
        DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
        HOUR_FORMAT = new SimpleDateFormat("HH:mm");
        DECIMAL_FORMAT = new DecimalFormat("0.00");
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Text$Companion;", "", "<init>", "()V", "DATE_FORMAT", "Ljava/text/SimpleDateFormat;", "getDATE_FORMAT", "()Ljava/text/SimpleDateFormat;", "HOUR_FORMAT", "getHOUR_FORMAT", "DECIMAL_FORMAT", "Ljava/text/DecimalFormat;", "getDECIMAL_FORMAT", "()Ljava/text/DecimalFormat;", "defaultClientTitle", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/Text;", "defaultClientVersion", "defaultBlockCount", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final SimpleDateFormat getDATE_FORMAT() {
            return DATE_FORMAT;
        }

        @NotNull
        public final SimpleDateFormat getHOUR_FORMAT() {
            return HOUR_FORMAT;
        }

        @NotNull
        public final DecimalFormat getDECIMAL_FORMAT() {
            return DECIMAL_FORMAT;
        }

        @NotNull
        public final Text defaultClientTitle() {
            Text text = new Text(2.0, 1.0, 2.0f, null, 8, null);
            text.setDisplayString("%clientName%");
            text.setShadow(false);
            text.setColor(new Color(255, 255, 255));
            Value.set$default(text.font, Fonts.INSTANCE.getFontProductSans45(), false, 2, null);
            text.setGlowEnabled(true);
            text.setGlowColor(new Color(0, 0, 0, 160));
            return text;
        }

        @NotNull
        public final Text defaultClientVersion() {
            Text text = new Text(94.0, 25.0, 1.0f, null, 8, null);
            text.setDisplayString("%clientversion%");
            text.setShadow(false);
            text.setColor(Color.WHITE);
            Value value = text.font;
            FontRenderer fontRenderer = Fonts.INSTANCE.getMc().fontRendererObj;
            Intrinsics.checkNotNullExpressionValue(fontRenderer, "fontRendererObj");
            Value.set$default(value, fontRenderer, false, 2, null);
            text.setGlowEnabled(true);
            text.setGlowColor(new Color(0, 0, 0, 160));
            return text;
        }

        @NotNull
        public final Text defaultBlockCount() {
            Text text = new Text(520.0, 245.0, 1.0f, null, 8, null);
            text.setDisplayString("%blockamount%");
            text.setShadow(true);
            text.setOnScaffold(true);
            text.setShowBlock(true);
            text.setBackgroundScale(1.0f);
            Value value = text.font;
            FontRenderer fontRenderer = Fonts.INSTANCE.getMc().fontRendererObj;
            Intrinsics.checkNotNullExpressionValue(fontRenderer, "fontRendererObj");
            Value.set$default(value, fontRenderer, false, 2, null);
            text.setGlowEnabled(true);
            text.setGlowColor(new Color(0, 0, 0, 160));
            return text;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

