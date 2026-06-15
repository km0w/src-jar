/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import co.uk.hexeption.utils.OutlineUtils;
import java.awt.Color;
import java.io.Closeable;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.ModuleManager;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowShader;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="TabGUI")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0003\u007f\u0080\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\b\u0010p\u001a\u00020qH\u0016J\u0018\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020eH\u0016J\b\u0010w\u001a\u00020sH\u0002J\u0010\u0010x\u001a\u00020s2\u0006\u0010y\u001a\u00020zH\u0002J\u000e\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\fR\u001b\u0010\u001d\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b\u001e\u0010\u0010R\u000e\u0010 \u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\fR\u001b\u0010#\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b$\u0010\u0010R\u001b\u0010&\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010\u0012\u001a\u0004\b'\u0010\u0010R\u001b\u0010)\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b*\u0010\fR\u001b\u0010,\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b.\u0010\u0018\u001a\u0004\b-\u0010\u0016R\u001b\u0010/\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b0\u0010\fR\u001b\u00102\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b4\u0010\u0018\u001a\u0004\b3\u0010\u0016R\u001b\u00105\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b7\u0010\u0018\u001a\u0004\b6\u0010\u0016R\u001b\u00108\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b:\u0010\u001c\u001a\u0004\b9\u0010\fR\u001b\u0010;\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b=\u0010\u0012\u001a\u0004\b<\u0010\u0010R\u001b\u0010>\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u0010\u0012\u001a\u0004\b?\u0010\u0010R\u001b\u0010A\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bC\u0010\u0018\u001a\u0004\bB\u0010\u0016R\u001b\u0010D\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bF\u0010\u001c\u001a\u0004\bE\u0010\fR\u001b\u0010G\u001a\u00020H8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bI\u0010JR\u001b\u0010M\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010\u001c\u001a\u0004\bN\u0010\fR\u001b\u0010P\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bR\u0010\u001c\u001a\u0004\bQ\u0010\fR\u001b\u0010S\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bU\u0010\u0012\u001a\u0004\bT\u0010\u0010R\u001b\u0010V\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bX\u0010\u0012\u001a\u0004\bW\u0010\u0010R\u001b\u0010Y\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b[\u0010\u0012\u001a\u0004\bZ\u0010\u0010R\u001b\u0010\\\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b^\u0010\u001c\u001a\u0004\b]\u0010\fR\u001a\u0010_\u001a\f\u0012\b\u0012\u00060aR\u00020\u00000`X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010bR\u000e\u0010c\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010f\u001a\u00020e2\u0006\u0010d\u001a\u00020e@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\bg\u0010hR\u001e\u0010i\u001a\u00020e2\u0006\u0010d\u001a\u00020e@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\bj\u0010hR\u000e\u0010k\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010m\u001a\b\u0012\u0004\u0012\u00020n0`X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010o\u00a8\u0006\u0081\u0001"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "<init>", "(DD)V", "rectColor", "Lnet/ccbluex/avocado/config/ColorValue;", "rectRainbow", "", "getRectRainbow", "()Z", "roundedRectRadius", "", "getRoundedRectRadius", "()F", "roundedRectRadius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "bgColor", "Ljava/awt/Color;", "getBgColor", "()Ljava/awt/Color;", "bgColor$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "borderValue", "getBorderValue", "borderValue$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "borderStrength", "getBorderStrength", "borderStrength$delegate", "borderColor", "borderRainbow", "getBorderRainbow", "rainbowX", "getRainbowX", "rainbowX$delegate", "rainbowY", "getRainbowY", "rainbowY$delegate", "displayIcons", "getDisplayIcons", "displayIcons$delegate", "iconRectColor", "getIconRectColor", "iconRectColor$delegate", "useRectangleColorForChosenIconColor", "getUseRectangleColorForChosenIconColor", "useRectangleColorForChosenIconColor$delegate", "iconCategoryChosenColor", "getIconCategoryChosenColor", "iconCategoryChosenColor$delegate", "iconNonChosenCategoryColor", "getIconNonChosenCategoryColor", "iconNonChosenCategoryColor$delegate", "iconShadows", "getIconShadows", "iconShadows$delegate", "xDistance", "getXDistance", "xDistance$delegate", "yDistance", "getYDistance", "yDistance$delegate", "shadowColor", "getShadowColor", "shadowColor$delegate", "arrows", "getArrows", "arrows$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "textShadow", "getTextShadow", "textShadow$delegate", "textFade", "getTextFade", "textFade$delegate", "textPositionY", "getTextPositionY", "textPositionY$delegate", "width", "getWidth", "width$delegate", "tabHeight", "getTabHeight", "tabHeight$delegate", "upperCase", "getUpperCase", "upperCase$delegate", "tabs", "", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI$Tab;", "[Lnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI$Tab;", "categoryMenu", "value", "", "selectedCategory", "setSelectedCategory", "(I)V", "selectedModule", "setSelectedModule", "tabY", "itemY", "corners", "Lnet/ccbluex/avocado/utils/render/RenderUtils$RoundedCorners;", "[Lnet/ccbluex/avocado/utils/render/RenderUtils$RoundedCorners;", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "handleKey", "", "c", "", "keyCode", "updateAnimation", "parseAction", "action", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI$Action;", "getDisplayName", "", "module", "Lnet/ccbluex/avocado/features/module/Module;", "Tab", "Action", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTabGUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabGUI.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n+ 3 RenderUtils.kt\nnet/ccbluex/avocado/utils/render/RenderUtils\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,438:1\n47#2,3:439\n51#2,3:473\n59#3,27:442\n13474#4,2:469\n13476#4:472\n13474#4,3:476\n1#5:471\n*S KotlinDebug\n*F\n+ 1 TabGUI.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI\n*L\n134#1:439,3\n134#1:473,3\n137#1:442,27\n171#1:469,2\n171#1:472\n296#1:476,3\n*E\n"})
public final class TabGUI
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ColorValue rectColor;
    @NotNull
    private final FloatValue roundedRectRadius$delegate;
    @NotNull
    private final ColorValue bgColor$delegate;
    @NotNull
    private final BoolValue borderValue$delegate;
    @NotNull
    private final FloatValue borderStrength$delegate;
    @NotNull
    private final ColorValue borderColor;
    @NotNull
    private final FloatValue rainbowX$delegate;
    @NotNull
    private final FloatValue rainbowY$delegate;
    @NotNull
    private final BoolValue displayIcons$delegate;
    @NotNull
    private final ColorValue iconRectColor$delegate;
    @NotNull
    private final BoolValue useRectangleColorForChosenIconColor$delegate;
    @NotNull
    private final ColorValue iconCategoryChosenColor$delegate;
    @NotNull
    private final ColorValue iconNonChosenCategoryColor$delegate;
    @NotNull
    private final BoolValue iconShadows$delegate;
    @NotNull
    private final FloatValue xDistance$delegate;
    @NotNull
    private final FloatValue yDistance$delegate;
    @NotNull
    private final ColorValue shadowColor$delegate;
    @NotNull
    private final BoolValue arrows$delegate;
    @NotNull
    private final FontValue font$delegate;
    @NotNull
    private final BoolValue textShadow$delegate;
    @NotNull
    private final BoolValue textFade$delegate;
    @NotNull
    private final FloatValue textPositionY$delegate;
    @NotNull
    private final FloatValue width$delegate;
    @NotNull
    private final FloatValue tabHeight$delegate;
    @NotNull
    private final BoolValue upperCase$delegate;
    @NotNull
    private final Tab[] tabs;
    private boolean categoryMenu;
    private int selectedCategory;
    private int selectedModule;
    private float tabY;
    private float itemY;
    @NotNull
    private final RenderUtils.RoundedCorners[] corners;

    public TabGUI(double x, double y) {
        super("TabGUI", x, y, 0.0f, null, 24, null);
        this.rectColor = Configurable.color$default((Configurable)this, "RectangleColor", new Color(0, 0, 0, 140), false, null, 12, null);
        this.roundedRectRadius$delegate = Configurable.float$default(this, "Rounded-Radius", 3.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, null);
        Configurable configurable = this;
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        this.bgColor$delegate = Configurable.color$default(configurable, "BackgroundColor", ColorUtils.INSTANCE.withAlpha(color, 150), false, null, 12, null);
        this.borderValue$delegate = Configurable.boolean$default(this, "Border", false, null, 4, null);
        this.borderStrength$delegate = Configurable.float$default(this, "Border-Strength", 2.0f, RangesKt.rangeTo(1.0f, 5.0f), null, () -> TabGUI.borderStrength_delegate$lambda$0(this), 8, null);
        Configurable configurable2 = this;
        Color color2 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color2, "BLACK");
        this.borderColor = Configurable.color$default(configurable2, "BorderColor", ColorUtils.INSTANCE.withAlpha(color2, 150), false, () -> TabGUI.borderColor$lambda$1(this), 4, null);
        this.rainbowX$delegate = Configurable.float$default(this, "Rainbow-X", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> TabGUI.rainbowX_delegate$lambda$2(this), 8, null);
        this.rainbowY$delegate = Configurable.float$default(this, "Rainbow-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> TabGUI.rainbowY_delegate$lambda$3(this), 8, null);
        this.displayIcons$delegate = Configurable.boolean$default(this, "DisplayIcons", true, null, 4, null);
        Configurable configurable3 = this;
        Color color3 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color3, "BLACK");
        this.iconRectColor$delegate = Configurable.color$default(configurable3, "IconRectColor", ColorUtils.INSTANCE.withAlpha(color3, 200), false, () -> TabGUI.iconRectColor_delegate$lambda$4(this), 4, null);
        this.useRectangleColorForChosenIconColor$delegate = this.boolean("UseRectangleColorForChosenIconColor", true, () -> TabGUI.useRectangleColorForChosenIconColor_delegate$lambda$5(this));
        this.iconCategoryChosenColor$delegate = Configurable.color$default((Configurable)this, "IconChosenCategoryColor", this.rectColor.selectedColor(), false, () -> TabGUI.iconCategoryChosenColor_delegate$lambda$6(this), 4, null);
        Configurable configurable4 = this;
        Color color4 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color4, "WHITE");
        this.iconNonChosenCategoryColor$delegate = Configurable.color$default(configurable4, "IconNonChosenCategoryColor", color4, false, () -> TabGUI.iconNonChosenCategoryColor_delegate$lambda$7(this), 4, null);
        this.iconShadows$delegate = this.boolean("IconShadows", true, () -> TabGUI.iconShadows_delegate$lambda$8(this));
        this.xDistance$delegate = Configurable.float$default(this, "ShadowXDistance", 1.0f, RangesKt.rangeTo(-2.0f, 2.0f), null, () -> TabGUI.xDistance_delegate$lambda$9(this), 8, null);
        this.yDistance$delegate = Configurable.float$default(this, "ShadowYDistance", 1.0f, RangesKt.rangeTo(-2.0f, 2.0f), null, () -> TabGUI.yDistance_delegate$lambda$10(this), 8, null);
        Configurable configurable5 = this;
        Color color5 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color5, "BLACK");
        this.shadowColor$delegate = Configurable.color$default(configurable5, "ShadowColor", ColorUtils.INSTANCE.withAlpha(color5, 128), false, () -> TabGUI.shadowColor_delegate$lambda$11(this), 4, null);
        this.arrows$delegate = Configurable.boolean$default(this, "Arrows", false, null, 4, null);
        Configurable configurable6 = this;
        FontRenderer fontRenderer = Fonts.INSTANCE.getMc().fontRendererObj;
        Intrinsics.checkNotNullExpressionValue(fontRenderer, "fontRendererObj");
        this.font$delegate = Configurable.font$default(configurable6, "Font", fontRenderer, null, 4, null);
        this.textShadow$delegate = Configurable.boolean$default(this, "TextShadow", false, null, 4, null);
        this.textFade$delegate = Configurable.boolean$default(this, "TextFade", true, null, 4, null);
        this.textPositionY$delegate = Configurable.float$default(this, "TextPosition-Y", 2.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, null);
        this.width$delegate = Configurable.float$default(this, "Width", 60.0f, RangesKt.rangeTo(55.0f, 100.0f), null, null, 24, null);
        this.tabHeight$delegate = Configurable.float$default(this, "TabHeight", 13.0f, RangesKt.rangeTo(10.0f, 15.0f), null, null, 24, null);
        this.upperCase$delegate = Configurable.boolean$default(this, "UpperCase", false, null, 4, null);
        int n = 0;
        int n2 = Category.getEntries().size();
        Tab[] tabArray = new Tab[n2];
        TabGUI tabGUI = this;
        while (n < n2) {
            int n3 = n++;
            Category category = (Category)((Object)Category.getEntries().get(n3));
            tabArray[n3] = new Tab(category, category.getDisplayName());
        }
        tabGUI.tabs = tabArray;
        this.categoryMenu = true;
        RenderUtils.RoundedCorners[] roundedCornersArray = new RenderUtils.RoundedCorners[]{RenderUtils.RoundedCorners.RIGHT_ONLY, RenderUtils.RoundedCorners.LEFT_ONLY};
        this.corners = roundedCornersArray;
    }

    public /* synthetic */ TabGUI(double d2, double d3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 16.0;
        }
        if ((n & 2) != 0) {
            d3 = 43.0;
        }
        this(d2, d3);
    }

    private final boolean getRectRainbow() {
        return this.rectColor.getRainbow() && this.rectColor.isSupported();
    }

    private final float getRoundedRectRadius() {
        return ((Number)this.roundedRectRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final Color getBgColor() {
        return this.bgColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getBorderValue() {
        return (Boolean)this.borderValue$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final float getBorderStrength() {
        return ((Number)this.borderStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final boolean getBorderRainbow() {
        return this.borderColor.getRainbow() && this.borderColor.isSupported();
    }

    private final float getRainbowX() {
        return ((Number)this.rainbowX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final float getRainbowY() {
        return ((Number)this.rainbowY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final boolean getDisplayIcons() {
        return (Boolean)this.displayIcons$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final Color getIconRectColor() {
        return this.iconRectColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getUseRectangleColorForChosenIconColor() {
        return (Boolean)this.useRectangleColorForChosenIconColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final Color getIconCategoryChosenColor() {
        return this.iconCategoryChosenColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final Color getIconNonChosenCategoryColor() {
        return this.iconNonChosenCategoryColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getIconShadows() {
        return (Boolean)this.iconShadows$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final float getXDistance() {
        return ((Number)this.xDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).floatValue();
    }

    private final float getYDistance() {
        return ((Number)this.yDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).floatValue();
    }

    private final Color getShadowColor() {
        return this.shadowColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final boolean getArrows() {
        return (Boolean)this.arrows$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[15]);
    }

    private final FontRenderer getFont() {
        return (FontRenderer)this.font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16]);
    }

    private final boolean getTextShadow() {
        return (Boolean)this.textShadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final boolean getTextFade() {
        return (Boolean)this.textFade$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[18]);
    }

    private final float getTextPositionY() {
        return ((Number)this.textPositionY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[19])).floatValue();
    }

    private final float getWidth() {
        return ((Number)this.width$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[20])).floatValue();
    }

    private final float getTabHeight() {
        return ((Number)this.tabHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[21])).floatValue();
    }

    private final boolean getUpperCase() {
        return (Boolean)this.upperCase$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[22]);
    }

    private final void setSelectedCategory(int value) {
        this.selectedCategory = value < 0 ? ArraysKt.getLastIndex(this.tabs) : (value > ArraysKt.getLastIndex(this.tabs) ? 0 : value);
    }

    private final void setSelectedModule(int value) {
        this.selectedModule = value < 0 ? CollectionsKt.getLastIndex(this.tabs[this.selectedCategory].getModules()) : (value > CollectionsKt.getLastIndex(this.tabs[this.selectedCategory].getModules()) ? 0 : value);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public Border drawElement() {
        Pair<Float, Float> iconSideX;
        this.updateAnimation();
        Color borderColor = this.getBorderRainbow() ? Color.black : this.borderColor.selectedColor();
        float guiHeight = (float)this.tabs.length * this.getTabHeight();
        float arrowPadding = this.getArrows() ? 4.0f : 0.0f;
        float iconPadding = this.getDisplayIcons() ? 17.0f : 0.0f;
        float widthWithPadding = Math.max((float)this.getFont().getStringWidth("Movement") + arrowPadding, this.getWidth() + arrowPadding);
        float xWithPadding = 2.0f - iconPadding;
        Pair<Float, Float> pair = iconSideX = this.getSide().getHorizontal() == Side.Horizontal.RIGHT ? TuplesKt.to(Float.valueOf(widthWithPadding + Math.abs(xWithPadding)), Float.valueOf(widthWithPadding)) : TuplesKt.to(Float.valueOf(xWithPadding), Float.valueOf(2.0f));
        Pair<Float, Float> pair2 = this.getDisplayIcons() ? TuplesKt.to(iconSideX.getFirst(), Float.valueOf(this.getSide().getHorizontal() != Side.Horizontal.RIGHT ? widthWithPadding : 2.0f)) : TuplesKt.to(Float.valueOf(xWithPadding), Float.valueOf(widthWithPadding));
        float borderX1 = ((Number)pair2.component1()).floatValue();
        float borderX2 = ((Number)pair2.component2()).floatValue();
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            boolean bl = false;
            Color rectColor = this.getRectRainbow() ? Color.black : this.rectColor.selectedColor();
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
            boolean bl2 = false;
            RenderUtils.INSTANCE.drawRoundedRect(2.0f, 0.0f, widthWithPadding, guiHeight, this.getBgColor().getRGB(), this.getRoundedRectRadius(), this.getDisplayIcons() ? this.corners[this.getSide().getHorizontal() != Side.Horizontal.RIGHT ? 0 : 1] : RenderUtils.RoundedCorners.ALL);
            if (this.getDisplayIcons()) {
                RenderUtils.INSTANCE.drawRoundedRect(((Number)iconSideX.getFirst()).floatValue(), 0.0f, ((Number)iconSideX.getSecond()).floatValue(), guiHeight, this.getIconRectColor().getRGB(), this.getRoundedRectRadius(), this.corners[this.getSide().getHorizontal() != Side.Horizontal.RIGHT ? 1 : 0]);
            }
            GL11.glStencilFunc(514, 1, 1);
            GL11.glStencilOp(7680, 7680, 7680);
            GL11.glStencilMask(0);
            boolean bl3 = false;
            Closeable closeable = RainbowShader.begin(this.getRectRainbow(), this.getRainbowX() == 0.0f ? 0.0f : 1.0f / this.getRainbowX(), this.getRainbowY() == 0.0f ? 0.0f : 1.0f / this.getRainbowY(), (float)(System.currentTimeMillis() % (long)10000) / 10000.0f);
            Throwable throwable = null;
            try {
                RainbowShader it = (RainbowShader)closeable;
                boolean bl4 = false;
                float f = 1.0f + this.tabY - 1.0f;
                float f2 = this.tabY + this.getTabHeight();
                Intrinsics.checkNotNull(rectColor);
                RenderUtils.INSTANCE.drawRect(2.0f, f, widthWithPadding, f2, rectColor);
                Unit unit = Unit.INSTANCE;
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                CloseableKt.closeFinally(closeable, throwable);
            }
            GL11.glStencilMask(255);
            GL11.glDisable(2960);
            GlStateManager.enableAlpha();
            GL11.glPopMatrix();
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            float y = 0.0f;
            y = 1.0f;
            Tab[] $this$forEachIndexed$iv = this.tabs;
            boolean $i$f$forEachIndexed = false;
            int index$iv = 0;
            for (Tab item$iv : $this$forEachIndexed$iv) {
                String string;
                void tab;
                int n = index$iv++;
                Tab tab2 = item$iv;
                int index = n;
                boolean bl5 = false;
                String it = tab.getTabName();
                boolean bl6 = false;
                if (this.getUpperCase()) {
                    String string2 = it.toUpperCase(Locale.ROOT);
                    string = string2;
                    Intrinsics.checkNotNullExpressionValue(string2, "toUpperCase(...)");
                } else {
                    string = it;
                }
                String tabName = string;
                float textX = this.getSide().getHorizontal() == Side.Horizontal.RIGHT ? widthWithPadding - (float)this.getFont().getStringWidth(tabName) - tab.getTextFade() - (float)3 : tab.getTextFade() + (float)5;
                float textY = y + this.getTextPositionY();
                int textColor = this.selectedCategory == index ? 0xFFFFFF : new Color(210, 210, 210).getRGB();
                this.getFont().drawString(tabName, textX, textY, textColor, this.getTextShadow());
                if (this.getArrows()) {
                    int n2 = this.getSide().getHorizontal() == Side.Horizontal.RIGHT ? this.getFont().drawString(!this.categoryMenu && this.selectedCategory == index ? ">" : "<", 3.0f, y + 2.0f, 0xFFFFFF, this.getTextShadow()) : this.getFont().drawString(!this.categoryMenu && this.selectedCategory == index ? "<" : ">", widthWithPadding - arrowPadding - 2.0f, y + 2.0f, 0xFFFFFF, this.getTextShadow());
                }
                if (index == this.selectedCategory && !this.categoryMenu) {
                    float tabX = this.getSide().getHorizontal() == Side.Horizontal.RIGHT ? 1.0f - (float)tab.getMenuWidth() : widthWithPadding + (float)5;
                    tab.drawTab(tabX, y, rectColor.getRGB(), this.getBgColor().getRGB(), borderColor.getRGB(), this.getBorderStrength(), this.getFont(), this.getBorderRainbow(), this.getRectRainbow());
                }
                if (this.getBorderValue()) {
                    Closeable tabX = RainbowShader.begin(this.getBorderRainbow(), this.getRainbowX() == 0.0f ? 0.0f : 1.0f / this.getRainbowX(), this.getRainbowY() == 0.0f ? 0.0f : 1.0f / this.getRainbowY(), (float)(System.currentTimeMillis() % (long)10000) / 10000.0f);
                    Throwable throwable3 = null;
                    try {
                        Object it2 = (RainbowShader)tabX;
                        boolean bl7 = false;
                        RenderUtils.INSTANCE.drawRoundedBorder(borderX1, 0.0f, borderX2, guiHeight, this.getBorderStrength(), borderColor.getRGB(), this.getRoundedRectRadius());
                        it2 = Unit.INSTANCE;
                    }
                    catch (Throwable it2) {
                        throwable3 = it2;
                        throw it2;
                    }
                    finally {
                        CloseableKt.closeFinally(tabX, throwable3);
                    }
                }
                if (this.getDisplayIcons()) {
                    float iconX = this.getSide().getHorizontal() == Side.Horizontal.RIGHT ? ((Number)iconSideX.getSecond()).floatValue() + 1.0f : ((Number)iconSideX.getFirst()).floatValue() + (float)2;
                    ResourceLocation resource = tab.getCategory().getIconResourceLocation();
                    float iconY = y - 1.0f;
                    if (this.getIconShadows()) {
                        RenderUtils.drawImage$default(RenderUtils.INSTANCE, resource, Float.valueOf(iconX + this.getXDistance()), Float.valueOf(iconY + this.getYDistance()), 12, 12, this.getShadowColor(), 0.0f, 64, null);
                    }
                    Color colorToUse = index == this.selectedCategory ? this.getIconCategoryChosenColor() : this.getIconNonChosenCategoryColor();
                    RenderUtils.drawImage$default(RenderUtils.INSTANCE, resource, Float.valueOf(iconX), Float.valueOf(iconY), 12, 12, colorToUse, 0.0f, 64, null);
                }
                y += this.getTabHeight();
            }
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        return new Border(borderX1, 0.0f, borderX2, guiHeight);
    }

    @Override
    public void handleKey(char c2, int keyCode) {
        switch (keyCode) {
            case 200: {
                this.parseAction(Action.UP);
                break;
            }
            case 208: {
                this.parseAction(Action.DOWN);
                break;
            }
            case 205: {
                this.parseAction(this.getSide().getHorizontal() == Side.Horizontal.RIGHT ? Action.LEFT : Action.RIGHT);
                break;
            }
            case 203: {
                this.parseAction(this.getSide().getHorizontal() == Side.Horizontal.RIGHT ? Action.RIGHT : Action.LEFT);
                break;
            }
            case 28: {
                this.parseAction(Action.TOGGLE);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void updateAnimation() {
        float xPos = this.getTabHeight() * (float)this.selectedCategory;
        this.tabY = (int)this.tabY != (int)xPos ? (xPos > this.tabY ? (this.tabY += 0.1f * (float)RenderUtils.INSTANCE.getDeltaTime()) : (this.tabY -= 0.1f * (float)RenderUtils.INSTANCE.getDeltaTime())) : xPos;
        float xPos2 = this.getTabHeight() * (float)this.selectedModule;
        this.itemY = (int)this.itemY != (int)xPos2 ? (xPos2 > this.itemY ? (this.itemY += 0.1f * (float)RenderUtils.INSTANCE.getDeltaTime()) : (this.itemY -= 0.1f * (float)RenderUtils.INSTANCE.getDeltaTime())) : xPos2;
        if (this.categoryMenu) {
            this.itemY = 0.0f;
        }
        if (this.getTextFade()) {
            Tab[] $this$forEachIndexed$iv = this.tabs;
            boolean $i$f$forEachIndexed = false;
            int index$iv = 0;
            for (Tab item$iv : $this$forEachIndexed$iv) {
                void tab;
                int n = index$iv++;
                Tab tab2 = item$iv;
                int index = n;
                boolean bl = false;
                if (index == this.selectedCategory) {
                    tab.setTextFade(tab.getTextFade() + 0.05f * (float)RenderUtils.INSTANCE.getDeltaTime());
                    continue;
                }
                tab.setTextFade(tab.getTextFade() - 0.05f * (float)RenderUtils.INSTANCE.getDeltaTime());
            }
        } else {
            for (Tab tab : this.tabs) {
                tab.setTextFade(tab.getTextFade() - 0.05f * (float)RenderUtils.INSTANCE.getDeltaTime());
            }
        }
    }

    private final void parseAction(Action action) {
        boolean toggle = false;
        switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case 1: {
                if (this.categoryMenu) {
                    this.setSelectedCategory(this.selectedCategory + -1);
                    this.tabY = this.getTabHeight() * (float)this.selectedCategory;
                    break;
                }
                this.setSelectedModule(this.selectedModule + -1);
                this.itemY = this.getTabHeight() * (float)this.selectedModule;
                break;
            }
            case 2: {
                if (this.categoryMenu) {
                    this.setSelectedCategory(this.selectedCategory + 1);
                    this.tabY = this.getTabHeight() * (float)this.selectedCategory;
                    break;
                }
                this.setSelectedModule(this.selectedModule + 1);
                this.itemY = this.getTabHeight() * (float)this.selectedModule;
                break;
            }
            case 3: {
                if (this.categoryMenu) break;
                this.categoryMenu = true;
                break;
            }
            case 4: {
                if (!this.categoryMenu) {
                    toggle = true;
                    break;
                }
                this.categoryMenu = false;
                this.setSelectedModule(0);
                break;
            }
            case 5: {
                if (this.categoryMenu) break;
                toggle = true;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (toggle) {
            int sel = this.selectedModule;
            this.tabs[this.selectedCategory].getModules().get(sel).toggle();
        }
    }

    @NotNull
    public final String getDisplayName(@NotNull Module module) {
        String string;
        Intrinsics.checkNotNullParameter(module, "module");
        if (this.getUpperCase()) {
            String string2 = Module.getName$default(module, false, 1, null).toUpperCase(Locale.ROOT);
            string = string2;
            Intrinsics.checkNotNullExpressionValue(string2, "toUpperCase(...)");
        } else {
            string = Module.getName$default(module, false, 1, null);
        }
        return string;
    }

    private static final boolean borderStrength_delegate$lambda$0(TabGUI this$0) {
        return this$0.getBorderValue();
    }

    private static final boolean borderColor$lambda$1(TabGUI this$0) {
        return this$0.getBorderValue();
    }

    private static final boolean rainbowX_delegate$lambda$2(TabGUI this$0) {
        return this$0.getRectRainbow() || this$0.getBorderValue() && this$0.getBorderRainbow();
    }

    private static final boolean rainbowY_delegate$lambda$3(TabGUI this$0) {
        return this$0.getRectRainbow() || this$0.getBorderValue() && this$0.getBorderRainbow();
    }

    private static final boolean iconRectColor_delegate$lambda$4(TabGUI this$0) {
        return this$0.getDisplayIcons();
    }

    private static final boolean useRectangleColorForChosenIconColor_delegate$lambda$5(TabGUI this$0) {
        return this$0.getDisplayIcons();
    }

    private static final boolean iconCategoryChosenColor_delegate$lambda$6(TabGUI this$0) {
        return this$0.getDisplayIcons() && !this$0.getUseRectangleColorForChosenIconColor();
    }

    private static final boolean iconNonChosenCategoryColor_delegate$lambda$7(TabGUI this$0) {
        return this$0.getDisplayIcons();
    }

    private static final boolean iconShadows_delegate$lambda$8(TabGUI this$0) {
        return this$0.getDisplayIcons();
    }

    private static final boolean xDistance_delegate$lambda$9(TabGUI this$0) {
        return this$0.getIconShadows();
    }

    private static final boolean yDistance_delegate$lambda$10(TabGUI this$0) {
        return this$0.getIconShadows();
    }

    private static final boolean shadowColor_delegate$lambda$11(TabGUI this$0) {
        return this$0.getIconShadows();
    }

    public TabGUI() {
        this(0.0, 0.0, 3, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TabGUI.class, "roundedRectRadius", "getRoundedRectRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "bgColor", "getBgColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "borderValue", "getBorderValue()Z", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "borderStrength", "getBorderStrength()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "rainbowX", "getRainbowX()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "rainbowY", "getRainbowY()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "displayIcons", "getDisplayIcons()Z", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "iconRectColor", "getIconRectColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "useRectangleColorForChosenIconColor", "getUseRectangleColorForChosenIconColor()Z", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "iconCategoryChosenColor", "getIconCategoryChosenColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "iconNonChosenCategoryColor", "getIconNonChosenCategoryColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "iconShadows", "getIconShadows()Z", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "xDistance", "getXDistance()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "yDistance", "getYDistance()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "shadowColor", "getShadowColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "arrows", "getArrows()Z", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "textShadow", "getTextShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "textFade", "getTextFade()Z", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "textPositionY", "getTextPositionY()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "width", "getWidth()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "tabHeight", "getTabHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(TabGUI.class, "upperCase", "getUpperCase()Z", 0))};
        $$delegatedProperties = kPropertyArray;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI$Action;", "", "<init>", "(Ljava/lang/String;I)V", "UP", "DOWN", "LEFT", "RIGHT", "TOGGLE", "Avocado"})
    public static final class Action
    extends Enum<Action> {
        public static final /* enum */ Action UP = new Action();
        public static final /* enum */ Action DOWN = new Action();
        public static final /* enum */ Action LEFT = new Action();
        public static final /* enum */ Action RIGHT = new Action();
        public static final /* enum */ Action TOGGLE = new Action();
        private static final /* synthetic */ Action[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static Action[] values() {
            return (Action[])$VALUES.clone();
        }

        public static Action valueOf(String value) {
            return Enum.valueOf(Action.class, value);
        }

        @NotNull
        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = actionArray = new Action[]{Action.UP, Action.DOWN, Action.LEFT, Action.RIGHT, Action.TOGGLE};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007JN\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\f\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u00a8\u0006,"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI$Tab;", "", "category", "Lnet/ccbluex/avocado/features/module/Category;", "tabName", "", "<init>", "(Lnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI;Lnet/ccbluex/avocado/features/module/Category;Ljava/lang/String;)V", "getCategory", "()Lnet/ccbluex/avocado/features/module/Category;", "getTabName", "()Ljava/lang/String;", "modules", "", "Lnet/ccbluex/avocado/features/module/Module;", "kotlin.jvm.PlatformType", "getModules", "()Ljava/util/List;", "menuWidth", "", "getMenuWidth", "()I", "setMenuWidth", "(I)V", "value", "", "textFade", "getTextFade", "()F", "setTextFade", "(F)V", "drawTab", "", "x", "y", "color", "backgroundColor", "borderColor", "borderStrength", "fontRenderer", "Lnet/minecraft/client/gui/FontRenderer;", "borderRainbow", "", "rectRainbow", "Avocado"})
    @SourceDebugExtension(value={"SMAP\nTabGUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabGUI.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI$Tab\n+ 2 RenderUtils.kt\nnet/ccbluex/avocado/utils/render/RenderUtils\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,438:1\n59#2,27:439\n1872#3,3:466\n*S KotlinDebug\n*F\n+ 1 TabGUI.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/TabGUI$Tab\n*L\n380#1:439,27\n403#1:466,3\n*E\n"})
    private final class Tab {
        @NotNull
        private final Category category;
        @NotNull
        private final String tabName;
        @NotNull
        private final List<Module> modules;
        private int menuWidth;
        private float textFade;

        public Tab(@NotNull Category category, String tabName) {
            Intrinsics.checkNotNullParameter((Object)category, "category");
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            this.category = category;
            this.tabName = tabName;
            this.modules = ModuleManager.INSTANCE.get(this.category);
        }

        @NotNull
        public final Category getCategory() {
            return this.category;
        }

        @NotNull
        public final String getTabName() {
            return this.tabName;
        }

        @NotNull
        public final List<Module> getModules() {
            return this.modules;
        }

        public final int getMenuWidth() {
            return this.menuWidth;
        }

        public final void setMenuWidth(int n) {
            this.menuWidth = n;
        }

        public final float getTextFade() {
            return this.textFade;
        }

        public final void setTextFade(float value) {
            this.textFade = RangesKt.coerceIn(value, 0.0f, 4.0f);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         * WARNING - void declaration
         */
        public final void drawTab(float x, float y, int color, int backgroundColor, int borderColor, float borderStrength, @NotNull FontRenderer fontRenderer, boolean borderRainbow, boolean rectRainbow) {
            void $this$forEachIndexed$iv;
            Object it2;
            MinecraftInstance module2;
            Intrinsics.checkNotNullParameter(fontRenderer, "fontRenderer");
            int maxWidth = 0;
            for (MinecraftInstance module2 : this.modules) {
                Intrinsics.checkNotNull(module2);
                int width = fontRenderer.getStringWidth(TabGUI.this.getDisplayName((Module)module2));
                if (width + 4 <= maxWidth) continue;
                maxWidth = width + 7;
            }
            this.menuWidth = maxWidth;
            float menuHeight = (float)this.modules.size() * TabGUI.this.getTabHeight();
            module2 = RenderUtils.INSTANCE;
            TabGUI tabGUI = TabGUI.this;
            TabGUI tabGUI2 = TabGUI.this;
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
            boolean bl = false;
            RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, x - 1.0f, y - 1.0f, x + (float)this.menuWidth - 2.0f, y + menuHeight - 1.0f, backgroundColor, tabGUI.getRoundedRectRadius(), null, 64, null);
            GL11.glStencilFunc(514, 1, 1);
            GL11.glStencilOp(7680, 7680, 7680);
            GL11.glStencilMask(0);
            boolean bl2 = false;
            Closeable closeable = RainbowShader.begin(rectRainbow, tabGUI2.getRainbowX() == 0.0f ? 0.0f : 1.0f / tabGUI2.getRainbowX(), tabGUI2.getRainbowY() == 0.0f ? 0.0f : 1.0f / tabGUI2.getRainbowY(), (float)(System.currentTimeMillis() % (long)10000) / 10000.0f);
            Throwable throwable = null;
            try {
                it2 = (RainbowShader)closeable;
                boolean bl3 = false;
                RenderUtils.INSTANCE.drawRect(x - (float)(!tabGUI2.getBorderValue() ? 1 : 0), y + tabGUI2.itemY - 1.0f, x + (float)this.menuWidth - 2.0f, y + tabGUI2.itemY + tabGUI2.getTabHeight() - 1.0f, color);
                it2 = Unit.INSTANCE;
            }
            catch (Throwable it2) {
                throwable = it2;
                throw it2;
            }
            finally {
                CloseableKt.closeFinally(closeable, throwable);
            }
            GL11.glStencilMask(255);
            GL11.glDisable(2960);
            GlStateManager.enableAlpha();
            GL11.glPopMatrix();
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            Iterable this_$iv = this.modules;
            tabGUI = TabGUI.this;
            boolean $i$f$forEachIndexed = false;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                void module3;
                int n;
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                it2 = (Module)item$iv;
                int index = n;
                boolean bl4 = false;
                int moduleColor = module3.getState() ? 0xFFFFFF : new Color(205, 205, 205).getRGB();
                Intrinsics.checkNotNull(module3);
                fontRenderer.drawString(tabGUI.getDisplayName((Module)module3), x + 2.0f, y + tabGUI.getTabHeight() * (float)index + tabGUI.getTextPositionY(), moduleColor, tabGUI.getTextShadow());
            }
            if (TabGUI.this.getBorderValue()) {
                Closeable closeable2 = RainbowShader.begin(borderRainbow, TabGUI.this.getRainbowX() == 0.0f ? 0.0f : 1.0f / TabGUI.this.getRainbowX(), TabGUI.this.getRainbowY() == 0.0f ? 0.0f : 1.0f / TabGUI.this.getRainbowY(), (float)(System.currentTimeMillis() % (long)10000) / 10000.0f);
                tabGUI = TabGUI.this;
                Throwable throwable2 = null;
                try {
                    RainbowShader it3 = (RainbowShader)closeable2;
                    boolean bl5 = false;
                    RenderUtils.INSTANCE.drawRoundedBorder(x, y - 1.0f, x + (float)this.menuWidth - 2.0f, y + menuHeight - 1.0f, borderStrength, borderColor, tabGUI.getRoundedRectRadius());
                    Unit unit = Unit.INSTANCE;
                }
                catch (Throwable throwable3) {
                    throwable2 = throwable3;
                    throw throwable3;
                }
                finally {
                    CloseableKt.closeFinally(closeable2, throwable2);
                }
            }
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[Action.values().length];
            try {
                nArray[Action.UP.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Action.DOWN.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Action.LEFT.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Action.RIGHT.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Action.TOGGLE.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

