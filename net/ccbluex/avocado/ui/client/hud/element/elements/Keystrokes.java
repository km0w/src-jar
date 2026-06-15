/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import co.uk.hexeption.utils.OutlineUtils;
import java.awt.Color;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Keystrokes")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001HB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010F\u001a\u00020GH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0016\u0010\u0007R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b%\u0010!R+\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b,\u0010\u0013\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b1\u00102\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u0002048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00107\u001a\u0002048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b8\u00106R\u0014\u00109\u001a\u0002048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b:\u00106R\u0014\u0010;\u001a\u0002048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b<\u00106R\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00190>X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010?R\u0018\u0010@\u001a\u00020\u001f*\u00020A8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bB\u0010CR\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020A0>X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010E\u00a8\u0006I"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "<init>", "()V", "radius", "", "getRadius", "()F", "radius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "textColors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "rectColors", "pressColors", "renderBorder", "", "getRenderBorder", "()Z", "renderBorder$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "borderColors", "borderWidth", "getBorderWidth", "borderWidth$delegate", "onPressAnimation", "", "getOnPressAnimation", "()Ljava/lang/String;", "onPressAnimation$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "shrinkPercentage", "", "getShrinkPercentage", "()I", "shrinkPercentage$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "shrinkSpeed", "getShrinkSpeed", "shrinkSpeed$delegate", "<set-?>", "shadow", "getShadow", "setShadow", "(Z)V", "shadow$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "textColor", "Ljava/awt/Color;", "getTextColor", "()Ljava/awt/Color;", "rectColor", "getRectColor", "pressColor", "getPressColor", "borderColor", "getBorderColor", "nonFillModes", "", "[Ljava/lang/String;", "textWidth", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes$GridKey;", "getTextWidth", "(Lnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes$GridKey;)I", "gridLayout", "[Lnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes$GridKey;", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "GridKey", "Avocado"})
@SourceDebugExtension(value={"SMAP\nKeystrokes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Keystrokes.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 RenderUtils.kt\nnet/ccbluex/avocado/utils/render/RenderUtils\n*L\n1#1,190:1\n1#2:191\n13409#3:192\n13410#3:221\n88#4,28:193\n*S KotlinDebug\n*F\n+ 1 Keystrokes.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes\n*L\n113#1:192\n113#1:221\n141#1:193,28\n*E\n"})
public final class Keystrokes
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final FloatValue radius$delegate = Configurable.float$default(this, "RectangleRound-Radius", 0.0f, RangesKt.rangeTo(0.0f, 10.0f), null, null, 24, null);
    @NotNull
    private final ColorSettingsInteger textColors = new ColorSettingsInteger(this, "Text", null, true, null, 20, null);
    @NotNull
    private final ColorSettingsInteger rectColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(this, "Rectangle", null, false, null, 28, null), 0, 0, 0, 150, 7, null);
    @NotNull
    private final ColorSettingsInteger pressColors;
    @NotNull
    private final BoolValue renderBorder$delegate;
    @NotNull
    private final ColorSettingsInteger borderColors;
    @NotNull
    private final FloatValue borderWidth$delegate;
    @NotNull
    private final ListValue onPressAnimation$delegate;
    @NotNull
    private final IntValue shrinkPercentage$delegate;
    @NotNull
    private final IntValue shrinkSpeed$delegate;
    @NotNull
    private final BoolValue shadow$delegate;
    @NotNull
    private final FontValue font$delegate;
    @NotNull
    private final String[] nonFillModes;
    @NotNull
    private final GridKey[] gridLayout;

    public Keystrokes() {
        super("Keystrokes", 2.0, 180.0, 0.0f, null, 24, null);
        ColorSettingsInteger colorSettingsInteger = new ColorSettingsInteger(this, "Press", null, false, null, 28, null);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.pressColors = colorSettingsInteger.with(color);
        this.renderBorder$delegate = Configurable.boolean$default(this, "RenderBorder", false, null, 4, null);
        ColorSettingsInteger colorSettingsInteger2 = new ColorSettingsInteger(this, "Border", null, false, () -> Keystrokes.borderColors$lambda$0(this), 12, null);
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.borderColors = colorSettingsInteger2.with(color2);
        this.borderWidth$delegate = Configurable.float$default(this, "BorderWidth", 1.5f, RangesKt.rangeTo(0.5f, 5.0f), null, () -> Keystrokes.borderWidth_delegate$lambda$1(this), 8, null);
        Object[] objectArray = new String[]{"None", "Shrink", "Fill", "ReverseFill"};
        this.onPressAnimation$delegate = Configurable.choices$default(this, "OnPressAnimationMode", (String[])objectArray, "None", null, 8, null);
        this.shrinkPercentage$delegate = this.int("ShrinkPercentage", 90, new IntRange(50, 100), "%", () -> Keystrokes.shrinkPercentage_delegate$lambda$2(this));
        this.shrinkSpeed$delegate = this.int("ShrinkSpeed", 2, new IntRange(0, 5), "Ticks", () -> Keystrokes.shrinkSpeed_delegate$lambda$3(this));
        this.shadow$delegate = Configurable.boolean$default(this, "Text-Shadow", true, null, 4, null);
        Configurable configurable = this;
        FontRenderer fontRenderer = Fonts.INSTANCE.getMc().fontRendererObj;
        Intrinsics.checkNotNullExpressionValue(fontRenderer, "fontRendererObj");
        this.font$delegate = Configurable.font$default(configurable, "Font", fontRenderer, null, 4, null);
        objectArray = new String[]{"None", "Shrink"};
        this.nonFillModes = objectArray;
        objectArray = new GridKey[]{new GridKey(1, 1, "W", 0.0f, this, null, 0.0f, 104, null), new GridKey(2, 0, "A", 0.0f, this, null, 0.0f, 104, null), new GridKey(2, 1, "S", 0.0f, this, null, 0.0f, 104, null), new GridKey(2, 2, "D", 0.0f, this, null, 0.0f, 104, null), new GridKey(3, 1, "Space", 0.0f, this, null, 0.0f, 104, null)};
        this.gridLayout = objectArray;
    }

    private final float getRadius() {
        return ((Number)this.radius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final boolean getRenderBorder() {
        return (Boolean)this.renderBorder$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final float getBorderWidth() {
        return ((Number)this.borderWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final String getOnPressAnimation() {
        return (String)this.onPressAnimation$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final int getShrinkPercentage() {
        return ((Number)this.shrinkPercentage$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final int getShrinkSpeed() {
        return ((Number)this.shrinkSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final boolean getShadow() {
        return (Boolean)this.shadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final void setShadow(boolean bl) {
        this.shadow$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[6], bl);
    }

    private final FontRenderer getFont() {
        return (FontRenderer)this.font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7]);
    }

    private final Color getTextColor() {
        return this.textColors.color();
    }

    private final Color getRectColor() {
        return this.rectColors.color();
    }

    private final Color getPressColor() {
        return this.pressColors.color();
    }

    private final Color getBorderColor() {
        return this.borderColors.color();
    }

    private final int getTextWidth(GridKey $this$textWidth) {
        return this.getFont().getStringWidth($this$textWidth.getText());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public Border drawElement() {
        int n;
        GameSettings options = this.getMc().gameSettings;
        Pair[] pairArray = new Pair[]{TuplesKt.to("Space", options.keyBindJump), TuplesKt.to("W", options.keyBindForward), TuplesKt.to("A", options.keyBindLeft), TuplesKt.to("S", options.keyBindBack), TuplesKt.to("D", options.keyBindRight)};
        Map movementKeys = MapsKt.mapOf(pairArray);
        float padding = 3.0f;
        GridKey[] gridKeyArray = this.getFont();
        GameFontRenderer gameFontRenderer = gridKeyArray instanceof GameFontRenderer ? (GameFontRenderer)gridKeyArray : null;
        int fontHeight = gameFontRenderer != null ? gameFontRenderer.getHeight() : this.getFont().FONT_HEIGHT;
        gridKeyArray = this.gridLayout;
        if (gridKeyArray.length == 0) {
            throw new NoSuchElementException();
        }
        GridKey it22 = gridKeyArray[0];
        int n2 = 0;
        int it22 = this.getTextWidth(it22);
        n2 = 1;
        int n3 = ArraysKt.getLastIndex(gridKeyArray);
        if (n2 <= n3) {
            while (true) {
                GridKey it = gridKeyArray[n2];
                boolean bl = false;
                n = this.getTextWidth(it);
                if (it22 < n) {
                    it22 = n;
                }
                if (n2 == n3) break;
                ++n2;
            }
        }
        int maxCharWidth = it22;
        int boxSize = Math.max(fontHeight, maxCharWidth);
        GridKey[] $this$forEach$iv = this.gridLayout;
        boolean $i$f$forEach = false;
        n = $this$forEach$iv.length;
        for (n3 = 0; n3 < n; ++n3) {
            GridKey element$iv;
            GridKey gridKey = element$iv = $this$forEach$iv[n3];
            boolean bl = false;
            int row = gridKey.component1();
            int col = gridKey.component2();
            String key = gridKey.component3();
            float scale = gridKey.component4();
            Color color = gridKey.component6();
            float currentX = (float)col * ((float)boxSize + padding);
            float currentY = (float)row * ((float)boxSize + padding);
            Pair<Float, Float> pair = row == 3 ? TuplesKt.to(Float.valueOf(0.0f), Float.valueOf((float)2 * ((float)boxSize + padding) + (float)boxSize)) : TuplesKt.to(Float.valueOf(currentX), Float.valueOf(currentX + (float)boxSize));
            float startX = ((Number)pair.component1()).floatValue();
            float endX = ((Number)pair.component2()).floatValue();
            KeyBinding keyBinding = (KeyBinding)movementKeys.get(key);
            boolean isPressed = keyBinding != null ? keyBinding.isKeyDown() : false;
            gridKey.updateState(isPressed);
            float scaledBoxSize = (float)boxSize * (Intrinsics.areEqual(this.getOnPressAnimation(), "None") ? 1.0f : scale);
            float scaledPadding = ((float)boxSize - scaledBoxSize) / (float)2;
            float adjustedStartX = startX + scaledPadding;
            float adjustedEndX = endX - scaledPadding;
            float adjustedY = currentY + scaledPadding;
            RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, adjustedStartX, adjustedY, adjustedEndX, adjustedY + scaledBoxSize, color.getRGB(), this.getRadius(), null, 64, null);
            if (!ArraysKt.contains(this.nonFillModes, this.getOnPressAnimation())) {
                void it;
                boolean reverse = !Intrinsics.areEqual(this.getOnPressAnimation(), "Fill");
                RenderUtils this_$iv = RenderUtils.INSTANCE;
                boolean $i$f$withOutline = false;
                ClientUtils.INSTANCE.disableFastRender();
                OutlineUtils.checkSetupFBO();
                GL11.glPushMatrix();
                GlStateManager.disableAlpha();
                GL11.glEnable(2960);
                GL11.glClear(1024);
                GL11.glStencilFunc(519, 1, 1);
                GL11.glStencilOp(7680, 7680, 7681);
                GL11.glStencilMask(1);
                boolean bl2 = false;
                float f = gridKey.getNormalT();
                float f2 = boxSize;
                boolean bl3 = false;
                void var37_46 = !reverse ? 1.0f - it : it;
                float size = f2 * var37_46;
                float padding1 = ((float)boxSize - size) / (float)2;
                float adjustedStartX1 = startX + padding1;
                float adjustedEndX1 = endX - padding1;
                float adjustedY1 = currentY + padding1;
                RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, adjustedStartX1, adjustedY1, adjustedEndX1, adjustedY1 + size, reverse ? 0 : this.getPressColor().getRGB(), this.getRadius(), null, 64, null);
                GL11.glStencilFunc(514, 0, 1);
                GL11.glStencilOp(7680, 7680, 7680);
                GL11.glStencilMask(0);
                boolean bl4 = false;
                RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, adjustedStartX, adjustedY, adjustedEndX, adjustedY + scaledBoxSize, reverse ? this.getPressColor().getRGB() : 0, this.getRadius(), null, 64, null);
                GL11.glStencilMask(255);
                GL11.glDisable(2960);
                GlStateManager.enableAlpha();
                GL11.glPopMatrix();
            }
            if (this.getRenderBorder()) {
                RenderUtils.INSTANCE.drawRoundedBorder(adjustedStartX, adjustedY, adjustedEndX, adjustedY + scaledBoxSize, this.getBorderWidth(), this.getBorderColor().getRGB(), this.getRadius());
            }
            float textX = (adjustedStartX + adjustedEndX) / (float)2 - (float)(this.getFont().getStringWidth(key) / 2);
            float textY = adjustedY + scaledBoxSize / (float)2 - (float)(fontHeight / 2);
            this.getFont().drawString(key, textX, textY + (float)(Intrinsics.areEqual(this.getFont(), this.getMc().fontRendererObj) ? 0 : 2), this.getTextColor().getRGB(), this.getShadow());
        }
        return new Border(0.0f, (float)boxSize + padding, (float)(boxSize * 3) + padding * (float)2, (float)(boxSize * 4) + padding * (float)3);
    }

    private static final boolean borderColors$lambda$0(Keystrokes this$0) {
        return this$0.getRenderBorder();
    }

    private static final boolean borderWidth_delegate$lambda$1(Keystrokes this$0) {
        return this$0.getRenderBorder();
    }

    private static final boolean shrinkPercentage_delegate$lambda$2(Keystrokes this$0) {
        return Intrinsics.areEqual(this$0.getOnPressAnimation(), "Shrink");
    }

    private static final boolean shrinkSpeed_delegate$lambda$3(Keystrokes this$0) {
        return Intrinsics.areEqual(this$0.getOnPressAnimation(), "Shrink");
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Keystrokes.class, "radius", "getRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(Keystrokes.class, "renderBorder", "getRenderBorder()Z", 0)), Reflection.property1(new PropertyReference1Impl(Keystrokes.class, "borderWidth", "getBorderWidth()F", 0)), Reflection.property1(new PropertyReference1Impl(Keystrokes.class, "onPressAnimation", "getOnPressAnimation()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Keystrokes.class, "shrinkPercentage", "getShrinkPercentage()I", 0)), Reflection.property1(new PropertyReference1Impl(Keystrokes.class, "shrinkSpeed", "getShrinkSpeed()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Keystrokes.class, "shadow", "getShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Keystrokes.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0))};
        $$delegatedProperties = kPropertyArray;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0006H\u00c6\u0003J\t\u0010(\u001a\u00020\bH\u00c6\u0003J\t\u0010)\u001a\u00020\nH\u00c6\u0003J\t\u0010*\u001a\u00020\fH\u00c6\u0003J\t\u0010+\u001a\u00020\bH\u00c6\u0003JO\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\bH\u00c6\u0001J\u0013\u0010-\u001a\u00020$2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001J\t\u00100\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018\u00a8\u00061"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes$GridKey;", "", "row", "", "column", "text", "", "scale", "", "keystrokes", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes;", "color", "Ljava/awt/Color;", "normalT", "<init>", "(IILjava/lang/String;FLnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes;Ljava/awt/Color;F)V", "getRow", "()I", "getColumn", "getText", "()Ljava/lang/String;", "getScale", "()F", "setScale", "(F)V", "getKeystrokes", "()Lnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes;", "getColor", "()Ljava/awt/Color;", "setColor", "(Ljava/awt/Color;)V", "getNormalT", "setNormalT", "updateState", "", "isPressed", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "Avocado"})
    @SourceDebugExtension(value={"SMAP\nKeystrokes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Keystrokes.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Keystrokes$GridKey\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n"})
    public static final class GridKey {
        private final int row;
        private final int column;
        @NotNull
        private final String text;
        private float scale;
        @NotNull
        private final Keystrokes keystrokes;
        @NotNull
        private Color color;
        private float normalT;

        public GridKey(int row, int column, @NotNull String text, float scale, @NotNull Keystrokes keystrokes, @NotNull Color color, float normalT) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(keystrokes, "keystrokes");
            Intrinsics.checkNotNullParameter(color, "color");
            this.row = row;
            this.column = column;
            this.text = text;
            this.scale = scale;
            this.keystrokes = keystrokes;
            this.color = color;
            this.normalT = normalT;
        }

        public /* synthetic */ GridKey(int n, int n2, String string, float f, Keystrokes keystrokes, Color color, float f2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n3 & 8) != 0) {
                f = 1.0f;
            }
            if ((n3 & 0x20) != 0) {
                color = keystrokes.getRectColor();
            }
            if ((n3 & 0x40) != 0) {
                f2 = 0.0f;
            }
            this(n, n2, string, f, keystrokes, color, f2);
        }

        public final int getRow() {
            return this.row;
        }

        public final int getColumn() {
            return this.column;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final float getScale() {
            return this.scale;
        }

        public final void setScale(float f) {
            this.scale = f;
        }

        @NotNull
        public final Keystrokes getKeystrokes() {
            return this.keystrokes;
        }

        @NotNull
        public final Color getColor() {
            return this.color;
        }

        public final void setColor(@NotNull Color color) {
            Intrinsics.checkNotNullParameter(color, "<set-?>");
            this.color = color;
        }

        public final float getNormalT() {
            return this.normalT;
        }

        public final void setNormalT(float f) {
            this.normalT = f;
        }

        public final void updateState(boolean isPressed) {
            float min = Math.nextAfter((float)this.keystrokes.getShrinkPercentage() / 100.0f, Double.NEGATIVE_INFINITY);
            float targetScale = isPressed && ArraysKt.contains(this.keystrokes.nonFillModes, this.keystrokes.getOnPressAnimation()) ? min : 1.0f;
            Double d2 = RenderUtils.INSTANCE.deltaTimeNormalized(this.keystrokes.getShrinkSpeed());
            double it = ((Number)d2).doubleValue();
            boolean bl = false;
            Number number = !(it == 0.0) ? d2 : null;
            if (number == null) {
                number = Float.valueOf(1.0f);
            }
            Double deltaTime = number;
            this.normalT = MathExtensionsKt.lerpWith(RangesKt.rangeTo(this.normalT, isPressed ? 0.0f : 1.0f), (Number)RenderUtils.deltaTimeNormalized$default(RenderUtils.INSTANCE, 0, 1, null));
            this.scale = MathExtensionsKt.lerpWith(RangesKt.rangeTo(this.scale, targetScale), (Number)deltaTime);
            float t = 1.0f - MathExtensionsKt.safeDiv(this.scale - min, 1.0f - min);
            this.color = !ArraysKt.contains(this.keystrokes.nonFillModes, this.keystrokes.getOnPressAnimation()) ? this.keystrokes.getRectColor() : ColorUtils.INSTANCE.interpolateColor(this.keystrokes.getRectColor(), this.keystrokes.getPressColor(), t);
        }

        public final int component1() {
            return this.row;
        }

        public final int component2() {
            return this.column;
        }

        @NotNull
        public final String component3() {
            return this.text;
        }

        public final float component4() {
            return this.scale;
        }

        @NotNull
        public final Keystrokes component5() {
            return this.keystrokes;
        }

        @NotNull
        public final Color component6() {
            return this.color;
        }

        public final float component7() {
            return this.normalT;
        }

        @NotNull
        public final GridKey copy(int row, int column, @NotNull String text, float scale, @NotNull Keystrokes keystrokes, @NotNull Color color, float normalT) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(keystrokes, "keystrokes");
            Intrinsics.checkNotNullParameter(color, "color");
            return new GridKey(row, column, text, scale, keystrokes, color, normalT);
        }

        public static /* synthetic */ GridKey copy$default(GridKey gridKey, int n, int n2, String string, float f, Keystrokes keystrokes, Color color, float f2, int n3, Object object) {
            if ((n3 & 1) != 0) {
                n = gridKey.row;
            }
            if ((n3 & 2) != 0) {
                n2 = gridKey.column;
            }
            if ((n3 & 4) != 0) {
                string = gridKey.text;
            }
            if ((n3 & 8) != 0) {
                f = gridKey.scale;
            }
            if ((n3 & 0x10) != 0) {
                keystrokes = gridKey.keystrokes;
            }
            if ((n3 & 0x20) != 0) {
                color = gridKey.color;
            }
            if ((n3 & 0x40) != 0) {
                f2 = gridKey.normalT;
            }
            return gridKey.copy(n, n2, string, f, keystrokes, color, f2);
        }

        @NotNull
        public String toString() {
            return "GridKey(row=" + this.row + ", column=" + this.column + ", text=" + this.text + ", scale=" + this.scale + ", keystrokes=" + this.keystrokes + ", color=" + this.color + ", normalT=" + this.normalT + ")";
        }

        public int hashCode() {
            int result2 = Integer.hashCode(this.row);
            result2 = result2 * 31 + Integer.hashCode(this.column);
            result2 = result2 * 31 + this.text.hashCode();
            result2 = result2 * 31 + Float.hashCode(this.scale);
            result2 = result2 * 31 + this.keystrokes.hashCode();
            result2 = result2 * 31 + this.color.hashCode();
            result2 = result2 * 31 + Float.hashCode(this.normalT);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GridKey)) {
                return false;
            }
            GridKey gridKey = (GridKey)other;
            if (this.row != gridKey.row) {
                return false;
            }
            if (this.column != gridKey.column) {
                return false;
            }
            if (!Intrinsics.areEqual(this.text, gridKey.text)) {
                return false;
            }
            if (Float.compare(this.scale, gridKey.scale) != 0) {
                return false;
            }
            if (!Intrinsics.areEqual(this.keystrokes, gridKey.keystrokes)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.color, gridKey.color)) {
                return false;
            }
            return Float.compare(this.normalT, gridKey.normalT) == 0;
        }
    }
}

