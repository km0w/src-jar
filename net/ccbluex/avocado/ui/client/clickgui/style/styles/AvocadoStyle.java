/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.style.styles;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BlockValue;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.RangeSlider;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.modules.render.ClickGUI;
import net.ccbluex.avocado.ui.client.clickgui.ClickGui;
import net.ccbluex.avocado.ui.client.clickgui.Panel;
import net.ccbluex.avocado.ui.client.clickgui.elements.ButtonElement;
import net.ccbluex.avocado.ui.client.clickgui.elements.ModuleElement;
import net.ccbluex.avocado.ui.client.clickgui.style.Style;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.ui.EditableText;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J/\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0002\u0010\u0016\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/style/styles/AvocadoStyle;", "Lnet/ccbluex/avocado/ui/client/clickgui/style/Style;", "<init>", "()V", "drawPanel", "", "mouseX", "", "mouseY", "panel", "Lnet/ccbluex/avocado/ui/client/clickgui/Panel;", "drawHoverText", "text", "", "drawButtonElement", "buttonElement", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/ButtonElement;", "drawModuleElementAndClick", "", "moduleElement", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/ModuleElement;", "mouseButton", "(IILnet/ccbluex/avocado/ui/client/clickgui/elements/ModuleElement;Ljava/lang/Integer;)Z", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAvocadoStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvocadoStyle.kt\nnet/ccbluex/avocado/ui/client/clickgui/style/styles/AvocadoStyle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,950:1\n1#2:951\n1872#3,3:952\n774#3:955\n865#3,2:956\n1872#3,3:958\n*S KotlinDebug\n*F\n+ 1 AvocadoStyle.kt\nnet/ccbluex/avocado/ui/client/clickgui/style/styles/AvocadoStyle\n*L\n81#1:952,3\n103#1:955\n103#1:956,2\n604#1:958,3\n*E\n"})
public final class AvocadoStyle
extends Style {
    @NotNull
    public static final AvocadoStyle INSTANCE = new AvocadoStyle();

    private AvocadoStyle() {
    }

    @Override
    public void drawPanel(int mouseX, int mouseY, @NotNull Panel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        RenderUtils.INSTANCE.drawBorderedRect(panel.getX(), panel.getY(), panel.getX() + panel.getWidth(), panel.getY() + panel.getHeight() + panel.getFade(), (Number)1, Color.GRAY.getRGB(), Integer.MIN_VALUE);
        int xPos = panel.getX() - (Fonts.INSTANCE.getFontProductSans40().getStringWidth(StringUtils.stripControlCodes(panel.getName())) - 100) / 2;
        Fonts.INSTANCE.getFontProductSans40().drawString(panel.getName(), xPos, panel.getY() + 6, Color.WHITE.getRGB());
        if (panel.getScrollbar() && panel.getFade() > 0) {
            RenderUtils.INSTANCE.drawRect(panel.getX() - 2, panel.getY() + 21, panel.getX(), panel.getY() + 16 + panel.getFade(), Color.DARK_GRAY.getRGB());
            IntRange visibleRange = panel.getVisibleRange();
            float minY = (float)(panel.getY() + 21) + (float)panel.getFade() * (visibleRange.getFirst() > 0 ? (float)visibleRange.getFirst() / (float)CollectionsKt.getLastIndex(panel.getElements()) : 0.0f);
            float maxY = (float)(panel.getY() + 16) + (float)panel.getFade() * (visibleRange.getLast() > 0 ? (float)visibleRange.getLast() / (float)CollectionsKt.getLastIndex(panel.getElements()) : 0.0f);
            RenderUtils.INSTANCE.drawRect(panel.getX() - 2, MathKt.roundToInt(minY), panel.getX(), MathKt.roundToInt(maxY), Color.GRAY.getRGB());
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawHoverText(int mouseX, int mouseY, @NotNull String text) {
        Object object;
        Intrinsics.checkNotNullParameter(text, "text");
        List<String> lines = StringsKt.lines(text);
        Iterator iterator2 = ((Iterable)lines).iterator();
        if (!iterator2.hasNext()) {
            object = null;
        } else {
            Object it = (String)iterator2.next();
            boolean bl = false;
            it = Fonts.INSTANCE.getFontProductSans40().getStringWidth((String)it) + 14;
            while (iterator2.hasNext()) {
                Object it2 = (String)iterator2.next();
                $i$a$-maxOfOrNull-AvocadoStyle$drawHoverText$width$1 = false;
                it2 = Fonts.INSTANCE.getFontProductSans40().getStringWidth((String)it2) + 14;
                if (it.compareTo(it2) >= 0) continue;
                it = it2;
            }
            object = it;
        }
        Integer n = (Integer)object;
        if (n == null) {
            return;
        }
        int width = n;
        int height = Fonts.INSTANCE.getFontProductSans40().getFontHeight() * lines.size() + 3;
        ScaledResolution scaledResolution = new ScaledResolution(this.getMc());
        int scaledWidth = MathExtensionsKt.component1(scaledResolution);
        int scaledHeight = MathExtensionsKt.component2(scaledResolution);
        int x = ClickGui.INSTANCE.clamp(mouseX, 0, MathKt.roundToInt((float)scaledWidth / ClickGUI.INSTANCE.getScale() - (float)width));
        int y = ClickGui.INSTANCE.clamp(mouseY, 0, MathKt.roundToInt((float)scaledHeight / ClickGUI.INSTANCE.getScale() - (float)height));
        RenderUtils.INSTANCE.drawBorderedRect(x + 9, y, x + width, y + height, (Number)1, Color.GRAY.getRGB(), Integer.MIN_VALUE);
        Iterable $this$forEachIndexed$iv = lines;
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            void text2;
            int n2;
            if ((n2 = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String string = (String)item$iv;
            int index = n2;
            boolean bl = false;
            Fonts.INSTANCE.getFontProductSans40().drawString((String)text2, x + 12, y + 3 + Fonts.INSTANCE.getFontProductSans40().getFontHeight() * index, Integer.MAX_VALUE);
        }
    }

    @Override
    public void drawButtonElement(int mouseX, int mouseY, @NotNull ButtonElement buttonElement) {
        Intrinsics.checkNotNullParameter(buttonElement, "buttonElement");
        int xPos = buttonElement.getX() - (Fonts.INSTANCE.getFontProductSans40().getStringWidth(buttonElement.getDisplayName()) - 100) / 2;
        Fonts.INSTANCE.getFontProductSans40().drawString(buttonElement.getDisplayName(), xPos, buttonElement.getY() + 6, buttonElement.getColor());
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean drawModuleElementAndClick(int mouseX, int mouseY, @NotNull ModuleElement moduleElement, @Nullable Integer mouseButton) {
        block102: {
            Intrinsics.checkNotNullParameter(moduleElement, "moduleElement");
            xPos = moduleElement.getX() - (Fonts.INSTANCE.getFontProductSans40().getStringWidth(moduleElement.getDisplayName()) - 100) / 2;
            Fonts.INSTANCE.getFontProductSans40().drawString(moduleElement.getDisplayName(), xPos, moduleElement.getY() + 6, moduleElement.getModule().getState() ? (moduleElement.getModule().isActive() ? ClickGUI.INSTANCE.getGuiColor() : ClickGUI.INSTANCE.getGuiColor() & 0xFFFFFF | 0x64000000) : 0x7FFFFFFF);
            $this$filter$iv = moduleElement.getModule().getValues();
            $i$f$filter = false;
            var9_9 = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (Value)element$iv$iv;
                $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 = false;
                if (!it.shouldRender()) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            moduleValues = (List)destination$iv$iv;
            if (!(((Collection)moduleValues).isEmpty() == false)) break block102;
            Fonts.INSTANCE.getFontProductSans40().drawString(moduleElement.getShowSettings() != false ? "-" : "+", moduleElement.getX() + moduleElement.getWidth() - 8, moduleElement.getY() + moduleElement.getHeight() / 2, Color.WHITE.getRGB());
            if (!moduleElement.getShowSettings()) break block102;
            yPos = moduleElement.getY() + 4;
            minX = moduleElement.getX() + moduleElement.getWidth() + 4;
            maxX = moduleElement.getX() + moduleElement.getWidth() + moduleElement.getSettingsWidth();
            if (moduleElement.getSettingsWidth() > 0 && moduleElement.getSettingsHeight() > 0) {
                RenderUtils.INSTANCE.drawBorderedRect(minX, yPos, maxX, yPos + moduleElement.getSettingsHeight(), (Number)1, Color.GRAY.getRGB(), -2147483648);
            }
            for (Value value : moduleValues) {
                block127: {
                    block123: {
                        block126: {
                            block125: {
                                block124: {
                                    block119: {
                                        block122: {
                                            block121: {
                                                block120: {
                                                    block115: {
                                                        block118: {
                                                            block117: {
                                                                block116: {
                                                                    block111: {
                                                                        block114: {
                                                                            block113: {
                                                                                block112: {
                                                                                    block107: {
                                                                                        block110: {
                                                                                            block109: {
                                                                                                block108: {
                                                                                                    block103: {
                                                                                                        block106: {
                                                                                                            block105: {
                                                                                                                block104: {
                                                                                                                    AWTFontRenderer.Companion.setAssumeNonVolatile(value.get() instanceof Number);
                                                                                                                    var13_16 = value.getSuffix();
                                                                                                                    v0 = var13_16;
                                                                                                                    if (v0 == null) {
                                                                                                                        v0 = suffix = "";
                                                                                                                    }
                                                                                                                    if ((var13_16 = value) instanceof BoolValue) {
                                                                                                                        text = ((BoolValue)value).getName();
                                                                                                                        moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                                                                        v1 = mouseButton;
                                                                                                                        $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 = 0;
                                                                                                                        if (v1 != null && v1 == 0) {
                                                                                                                            v2 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                                                            if (v2) {
                                                                                                                                $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 = yPos + 2;
                                                                                                                                v3 = mouseY <= yPos + 14 ? $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 <= mouseY : false;
                                                                                                                                if (v3) {
                                                                                                                                    ((BoolValue)value).toggle();
                                                                                                                                    this.clickSound();
                                                                                                                                    return true;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 4, (Boolean)((BoolValue)value).get() != false ? ClickGUI.INSTANCE.getGuiColor() : 0x7FFFFFFF);
                                                                                                                        yPos += 12;
                                                                                                                        continue;
                                                                                                                    }
                                                                                                                    if (var13_16 instanceof ListValue) {
                                                                                                                        text = ((ListValue)value).getName();
                                                                                                                        moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 16);
                                                                                                                        v4 = mouseButton;
                                                                                                                        $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 = 0;
                                                                                                                        if (v4 != null && v4 == 0) {
                                                                                                                            v5 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                                                            if (v5) {
                                                                                                                                $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 = yPos + 2;
                                                                                                                                v6 = mouseY <= yPos + 14 ? $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 <= mouseY : false;
                                                                                                                                if (v6) {
                                                                                                                                    ((ListValue)value).setOpenList(((ListValue)value).getOpenList() == false);
                                                                                                                                    this.clickSound();
                                                                                                                                    return true;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString("\u00a7c" + text, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(((ListValue)value).getOpenList() != false ? "-" : "+", maxX - (((ListValue)value).getOpenList() != false ? 5 : 6), yPos + 4, Color.WHITE.getRGB());
                                                                                                                        yPos += 12;
                                                                                                                        for (String valueOfList : ((ListValue)value).getValues()) {
                                                                                                                            moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(valueOfList) + 16);
                                                                                                                            if (!((ListValue)value).getOpenList()) continue;
                                                                                                                            v7 = mouseButton;
                                                                                                                            var19_61 = 0;
                                                                                                                            if (v7 != null && v7 == 0) {
                                                                                                                                v8 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                                                                if (v8) {
                                                                                                                                    var19_61 = yPos + 2;
                                                                                                                                    v9 = mouseY <= yPos + 14 ? var19_61 <= mouseY : false;
                                                                                                                                    if (v9) {
                                                                                                                                        Value.set$default(value, valueOfList, false, 2, null);
                                                                                                                                        this.clickSound();
                                                                                                                                        return true;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            Fonts.INSTANCE.getFontProductSans40().drawString(">", minX + 2, yPos + 4, Intrinsics.areEqual(((ListValue)value).get(), valueOfList) != false ? ClickGUI.INSTANCE.getGuiColor() : 0x7FFFFFFF);
                                                                                                                            Fonts.INSTANCE.getFontProductSans40().drawString(valueOfList, minX + 10, yPos + 4, Intrinsics.areEqual(((ListValue)value).get(), valueOfList) != false ? ClickGUI.INSTANCE.getGuiColor() : 0x7FFFFFFF);
                                                                                                                            yPos += 12;
                                                                                                                        }
                                                                                                                        continue;
                                                                                                                    }
                                                                                                                    if (!(var13_16 instanceof FloatValue)) break block103;
                                                                                                                    text = ((FloatValue)value).getName() + "\u00a7f: \u00a7c" + this.round(((Number)((FloatValue)value).get()).floatValue()) + " \u00a78" + suffix + "\u00a7c";
                                                                                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                                                                    v10 = mouseButton;
                                                                                                                    $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 = 0;
                                                                                                                    if (v10 == null || v10 != 0) break block104;
                                                                                                                    v11 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                                                    if (!v11) break block104;
                                                                                                                    $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 = yPos + 15;
                                                                                                                    if (mouseY <= yPos + 21 ? $i$a$-filter-AvocadoStyle$drawModuleElementAndClick$moduleValues$1 <= mouseY : false) break block105;
                                                                                                                }
                                                                                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block106;
                                                                                                            }
                                                                                                            percentage = (float)(mouseX - minX - 4) / (float)(maxX - minX - 8);
                                                                                                            this.setAndSaveValueOnButtonRelease(value, RangesKt.coerceIn((Comparable)Float.valueOf(this.round(((FloatValue)value).getMinimum() + (((FloatValue)value).getMaximum() - ((FloatValue)value).getMinimum()) * percentage)), ((FloatValue)value).getRange()));
                                                                                                            this.setSliderValueHeld(value);
                                                                                                            v12 = mouseButton;
                                                                                                            var16_48 = false;
                                                                                                            if (v12 != null && v12 == 0) {
                                                                                                                return true;
                                                                                                            }
                                                                                                        }
                                                                                                        RenderUtils.INSTANCE.drawRect(minX + 4, yPos + 18, maxX - 4, yPos + 19, 0x7FFFFFFF);
                                                                                                        displayValue = ((Number)RangesKt.coerceIn((Comparable)((FloatValue)value).get(), ((FloatValue)value).getRange())).floatValue();
                                                                                                        sliderValue = MathKt.roundToInt((float)(moduleElement.getX() + moduleElement.getWidth()) + (float)(moduleElement.getSettingsWidth() - 12) * (displayValue - ((FloatValue)value).getMinimum()) / (((FloatValue)value).getMaximum() - ((FloatValue)value).getMinimum()));
                                                                                                        RenderUtils.INSTANCE.drawRect(8 + sliderValue, yPos + 15, sliderValue + 11, yPos + 21, ClickGUI.INSTANCE.getGuiColor());
                                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                                                                                        yPos += 22;
                                                                                                        continue;
                                                                                                    }
                                                                                                    if (!(var13_16 instanceof BlockValue)) break block107;
                                                                                                    text = ((BlockValue)value).getName() + "\u00a7f: \u00a7c" + BlockUtils.INSTANCE.getBlockName(((Number)((BlockValue)value).get()).intValue()) + " (" + ((BlockValue)value).get() + ") \u00a78" + suffix;
                                                                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                                                    v13 = mouseButton;
                                                                                                    displayValue = 0;
                                                                                                    if (v13 == null || v13 != 0) break block108;
                                                                                                    v14 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                                    if (!v14) break block108;
                                                                                                    displayValue = yPos + 15;
                                                                                                    if (mouseY <= yPos + 21 ? displayValue <= mouseY : false) break block109;
                                                                                                }
                                                                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block110;
                                                                                            }
                                                                                            percentage = (float)(mouseX - minX - 4) / (float)(maxX - minX - 8);
                                                                                            this.setAndSaveValueOnButtonRelease(value, RangesKt.coerceIn(MathKt.roundToInt((float)((BlockValue)value).getMinimum() + (float)(((BlockValue)value).getMaximum() - ((BlockValue)value).getMinimum()) * percentage), ((BlockValue)value).getRange()));
                                                                                            this.setSliderValueHeld(value);
                                                                                            v15 = mouseButton;
                                                                                            sliderValue = false;
                                                                                            if (v15 != null && v15 == 0) {
                                                                                                return true;
                                                                                            }
                                                                                        }
                                                                                        RenderUtils.INSTANCE.drawRect(minX + 4, yPos + 18, maxX - 4, yPos + 19, 0x7FFFFFFF);
                                                                                        displayValue = RangesKt.coerceIn(((Number)((BlockValue)value).get()).intValue(), ((BlockValue)value).getRange());
                                                                                        sliderValue = moduleElement.getX() + moduleElement.getWidth() + (moduleElement.getSettingsWidth() - 12) * (displayValue - ((BlockValue)value).getMinimum()) / (((BlockValue)value).getMaximum() - ((BlockValue)value).getMinimum());
                                                                                        RenderUtils.INSTANCE.drawRect(8 + sliderValue, yPos + 15, sliderValue + 11, yPos + 21, ClickGUI.INSTANCE.getGuiColor());
                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                                                                        yPos += 22;
                                                                                        continue;
                                                                                    }
                                                                                    if (!(var13_16 instanceof IntValue)) break block111;
                                                                                    text = ((IntValue)value).getName() + "\u00a7f: \u00a7c" + ((IntValue)value).get() + " \u00a78" + suffix;
                                                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                                    v16 = mouseButton;
                                                                                    displayValue = 0;
                                                                                    if (v16 == null || v16 != 0) break block112;
                                                                                    v17 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                    if (!v17) break block112;
                                                                                    displayValue = yPos + 15;
                                                                                    if (mouseY <= yPos + 21 ? displayValue <= mouseY : false) break block113;
                                                                                }
                                                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block114;
                                                                            }
                                                                            percentage = (float)(mouseX - minX - 4) / (float)(maxX - minX - 8);
                                                                            this.setAndSaveValueOnButtonRelease(value, RangesKt.coerceIn(MathKt.roundToInt((float)((IntValue)value).getMinimum() + (float)(((IntValue)value).getMaximum() - ((IntValue)value).getMinimum()) * percentage), ((IntValue)value).getRange()));
                                                                            this.setSliderValueHeld(value);
                                                                            v18 = mouseButton;
                                                                            sliderValue = false;
                                                                            if (v18 != null && v18 == 0) {
                                                                                return true;
                                                                            }
                                                                        }
                                                                        RenderUtils.INSTANCE.drawRect(minX + 4, yPos + 18, maxX - 4, yPos + 19, 0x7FFFFFFF);
                                                                        displayValue = RangesKt.coerceIn(((Number)((IntValue)value).get()).intValue(), ((IntValue)value).getRange());
                                                                        sliderValue = moduleElement.getX() + moduleElement.getWidth() + (moduleElement.getSettingsWidth() - 12) * (displayValue - ((IntValue)value).getMinimum()) / (((IntValue)value).getMaximum() - ((IntValue)value).getMinimum());
                                                                        RenderUtils.INSTANCE.drawRect(8 + sliderValue, yPos + 15, sliderValue + 11, yPos + 21, ClickGUI.INSTANCE.getGuiColor());
                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                                                        yPos += 22;
                                                                        continue;
                                                                    }
                                                                    if (!(var13_16 instanceof IntRangeValue)) break block115;
                                                                    slider1 = ((IntRange)((IntRangeValue)value).get()).getFirst();
                                                                    slider2 = ((IntRange)((IntRangeValue)value).get()).getLast();
                                                                    text = ((IntRangeValue)value).getName() + "\u00a7f: \u00a7c" + slider1 + " \u00a7f- \u00a7c" + slider2 + " \u00a78" + suffix;
                                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                    startX = minX + 4;
                                                                    startY = yPos + 14;
                                                                    width = moduleElement.getSettingsWidth() - 12;
                                                                    endX = startX + width;
                                                                    currSlider = ((IntRangeValue)value).getLastChosenSlider();
                                                                    v19 = mouseButton;
                                                                    var22_68 = 0;
                                                                    if (v19 == null || v19 != 0) break block116;
                                                                    v20 = startX <= mouseX ? mouseX <= endX : false;
                                                                    if (!v20) break block116;
                                                                    var22_68 = startY - 2;
                                                                    if (mouseY <= startY + 7 ? var22_68 <= mouseY : false) break block117;
                                                                }
                                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block118;
                                                            }
                                                            leftSliderPos = (float)startX + (float)(slider1 - ((IntRangeValue)value).getMinimum()) / (float)(((IntRangeValue)value).getMaximum() - ((IntRangeValue)value).getMinimum()) * (float)(endX - startX);
                                                            rightSliderPos = (float)startX + (float)(slider2 - ((IntRangeValue)value).getMinimum()) / (float)(((IntRangeValue)value).getMaximum() - ((IntRangeValue)value).getMinimum()) * (float)(endX - startX);
                                                            distToSlider1 = (float)mouseX - leftSliderPos;
                                                            distToSlider2 = (float)mouseX - rightSliderPos;
                                                            closerToLeft = Math.abs(distToSlider1) < Math.abs(distToSlider2);
                                                            var28_102 = startX;
                                                            var29_104 = mouseX;
                                                            isOnLeftSlider = ((var28_102 <= var29_104 ? var29_104 <= leftSliderPos : false) != false || closerToLeft != false) && rightSliderPos > (float)startX;
                                                            var29_104 = endX;
                                                            var30_108 = mouseX;
                                                            isOnRightSlider = ((rightSliderPos <= var30_108 ? var30_108 <= var29_104 : false) != false || closerToLeft == false) && leftSliderPos < (float)endX;
                                                            percentage = ((float)mouseX - (float)startX) / (float)(endX - startX);
                                                            if (isOnLeftSlider && currSlider == null || currSlider == RangeSlider.LEFT) {
                                                                this.withDelayedSave((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$3(net.ccbluex.avocado.config.Value float int ), ()Lkotlin/Unit;)((Value)value, (float)percentage, (int)slider2));
                                                            }
                                                            if (isOnRightSlider && currSlider == null || currSlider == RangeSlider.RIGHT) {
                                                                this.withDelayedSave((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$4(net.ccbluex.avocado.config.Value float int ), ()Lkotlin/Unit;)((Value)value, (float)percentage, (int)slider1));
                                                            }
                                                            this.setSliderValueHeld(value);
                                                            v21 = mouseButton;
                                                            var30_107 = false;
                                                            if (v21 != null && v21 == 0) {
                                                                ((IntRangeValue)value).setLastChosenSlider(isOnLeftSlider != false ? RangeSlider.LEFT : (isOnRightSlider != false ? RangeSlider.RIGHT : null));
                                                                return true;
                                                            }
                                                        }
                                                        RenderUtils.INSTANCE.drawRect(minX + 4, yPos + 18, maxX - 4, yPos + 19, 0x7FFFFFFF);
                                                        displayValue1 = ((IntRange)((IntRangeValue)value).get()).getFirst();
                                                        displayValue2 = ((IntRange)((IntRangeValue)value).get()).getLast();
                                                        sliderValue1 = minX - 4 + (moduleElement.getSettingsWidth() - 12) * (displayValue1 - ((IntRangeValue)value).getMinimum()) / (((IntRangeValue)value).getMaximum() - ((IntRangeValue)value).getMinimum());
                                                        sliderValue2 = minX - 4 + (moduleElement.getSettingsWidth() - 12) * (displayValue2 - ((IntRangeValue)value).getMinimum()) / (((IntRangeValue)value).getMaximum() - ((IntRangeValue)value).getMinimum());
                                                        RenderUtils.INSTANCE.drawRect(8 + sliderValue1, yPos + 15, sliderValue1 + 11, yPos + 21, ClickGUI.INSTANCE.getGuiColor());
                                                        RenderUtils.INSTANCE.drawRect(8 + sliderValue2, yPos + 15, sliderValue2 + 11, yPos + 21, ClickGUI.INSTANCE.getGuiColor());
                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                                        yPos += 22;
                                                        continue;
                                                    }
                                                    if (!(var13_16 instanceof FloatRangeValue)) break block119;
                                                    slider1 = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)value).get()).getStart()).floatValue();
                                                    slider2 = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)value).get()).getEndInclusive()).floatValue();
                                                    text = ((FloatRangeValue)value).getName() + "\u00a7f: \u00a7c" + this.round(slider1) + " \u00a7f- \u00a7c" + this.round(slider2) + " \u00a78" + suffix;
                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                    startX = minX + 4;
                                                    startY = yPos + 14;
                                                    width = moduleElement.getSettingsWidth() - 12;
                                                    endX = startX + width;
                                                    currSlider = ((FloatRangeValue)value).getLastChosenSlider();
                                                    v22 = mouseButton;
                                                    displayValue1 = 0;
                                                    if (v22 == null || v22 != 0) break block120;
                                                    v23 = startX <= mouseX ? mouseX <= endX : false;
                                                    if (!v23) break block120;
                                                    displayValue1 = startY - 2;
                                                    if (mouseY <= startY + 7 ? displayValue1 <= mouseY : false) break block121;
                                                }
                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block122;
                                            }
                                            leftSliderPos = (float)startX + (slider1 - ((FloatRangeValue)value).getMinimum()) / (((FloatRangeValue)value).getMaximum() - ((FloatRangeValue)value).getMinimum()) * (float)(endX - startX);
                                            rightSliderPos = (float)startX + (slider2 - ((FloatRangeValue)value).getMinimum()) / (((FloatRangeValue)value).getMaximum() - ((FloatRangeValue)value).getMinimum()) * (float)(endX - startX);
                                            distToSlider1 = (float)mouseX - leftSliderPos;
                                            distToSlider2 = (float)mouseX - rightSliderPos;
                                            closerToLeft = Math.abs(distToSlider1) < Math.abs(distToSlider2);
                                            isOnRightSlider = startX;
                                            percentage = mouseX;
                                            isOnLeftSlider = ((isOnRightSlider <= percentage ? percentage <= leftSliderPos : false) != false || closerToLeft != false) && rightSliderPos > (float)startX;
                                            percentage = endX;
                                            var30_109 = mouseX;
                                            isOnRightSlider = ((rightSliderPos <= var30_109 ? var30_109 <= percentage : false) != false || closerToLeft == false) && leftSliderPos < (float)endX;
                                            percentage = ((float)mouseX - (float)startX) / (float)(endX - startX);
                                            if (isOnLeftSlider && currSlider == null || currSlider == RangeSlider.LEFT) {
                                                this.withDelayedSave((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$5(net.ccbluex.avocado.config.Value float float ), ()Lkotlin/Unit;)((Value)value, (float)percentage, (float)slider2));
                                            }
                                            if (isOnRightSlider && currSlider == null || currSlider == RangeSlider.RIGHT) {
                                                this.withDelayedSave((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$6(net.ccbluex.avocado.config.Value float float ), ()Lkotlin/Unit;)((Value)value, (float)percentage, (float)slider1));
                                            }
                                            this.setSliderValueHeld(value);
                                            v24 = mouseButton;
                                            var30_107 = false;
                                            if (v24 != null && v24 == 0) {
                                                ((FloatRangeValue)value).setLastChosenSlider(isOnLeftSlider != false ? RangeSlider.LEFT : (isOnRightSlider != false ? RangeSlider.RIGHT : null));
                                                return true;
                                            }
                                        }
                                        RenderUtils.INSTANCE.drawRect(minX + 4, yPos + 18, maxX - 4, yPos + 19, 0x7FFFFFFF);
                                        displayValue1 = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)value).get()).getStart()).floatValue();
                                        displayValue2 = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)value).get()).getEndInclusive()).floatValue();
                                        sliderValue1 = (float)(minX - 4) + (float)(moduleElement.getSettingsWidth() - 12) * (displayValue1 - ((FloatRangeValue)value).getMinimum()) / (((FloatRangeValue)value).getMaximum() - ((FloatRangeValue)value).getMinimum());
                                        sliderValue2 = (float)(minX - 4) + (float)(moduleElement.getSettingsWidth() - 12) * (displayValue2 - ((FloatRangeValue)value).getMinimum()) / (((FloatRangeValue)value).getMaximum() - ((FloatRangeValue)value).getMinimum());
                                        RenderUtils.INSTANCE.drawRect(8.0f + sliderValue1, (float)yPos + 15.0f, sliderValue1 + 11.0f, (float)yPos + 21.0f, ClickGUI.INSTANCE.getGuiColor());
                                        RenderUtils.INSTANCE.drawRect(8.0f + sliderValue2, (float)yPos + 15.0f, sliderValue2 + 11.0f, (float)yPos + 21.0f, ClickGUI.INSTANCE.getGuiColor());
                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                        yPos += 22;
                                        continue;
                                    }
                                    if (var13_16 instanceof FontValue) {
                                        displayString = ((FontValue)value).getDisplayName();
                                        moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(displayString) + 8);
                                        if (mouseButton != null) {
                                            v25 = minX <= mouseX ? mouseX <= maxX : false;
                                            if (v25) {
                                                slider2 = yPos + 4;
                                                v26 = mouseY <= yPos + 12 ? slider2 <= mouseY : false;
                                                if (v26) {
                                                    slider2 = 0;
                                                    if (mouseButton == 0) {
                                                        ((FontValue)value).next();
                                                    } else {
                                                        ((FontValue)value).previous();
                                                    }
                                                    this.clickSound();
                                                    return true;
                                                }
                                            }
                                        }
                                        Fonts.INSTANCE.getFontProductSans40().drawString(displayString, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                        yPos += 11;
                                        continue;
                                    }
                                    if (!(var13_16 instanceof ColorValue)) break block123;
                                    currentColor = ((ColorValue)value).selectedColor();
                                    spacing = 12;
                                    startX = moduleElement.getX() + moduleElement.getWidth() + 4;
                                    startY = yPos - 1;
                                    colorPreviewSize = 9;
                                    colorPreviewX2 = maxX - colorPreviewSize;
                                    colorPreviewX1 = colorPreviewX2 - colorPreviewSize;
                                    colorPreviewY1 = startY + 2;
                                    colorPreviewY2 = colorPreviewY1 + colorPreviewSize;
                                    rainbowPreviewX2 = colorPreviewX1 - colorPreviewSize;
                                    rainbowPreviewX1 = rainbowPreviewX2 - colorPreviewSize;
                                    textX = (float)startX + 2.0f;
                                    textY = (float)startY + 4.0f;
                                    hueSliderWidth = 7;
                                    hueSliderHeight = 50;
                                    colorPickerWidth = 75;
                                    colorPickerHeight = 50;
                                    spacingBetweenSliders = 5;
                                    rgbaOptionHeight = ((ColorValue)value).getShowOptions() != false ? Fonts.INSTANCE.getFontProductSans40().getHeight() * 4 : 0;
                                    colorPickerStartX = (int)textX;
                                    colorPickerEndX = colorPickerStartX + colorPickerWidth;
                                    colorPickerStartY = rgbaOptionHeight + colorPreviewY2 + spacing / 3;
                                    colorPickerEndY = colorPickerStartY + colorPickerHeight;
                                    hueSliderStartY = colorPickerStartY;
                                    hueSliderEndY = colorPickerStartY + hueSliderHeight;
                                    hueSliderX = colorPickerEndX + spacingBetweenSliders;
                                    opacityStartX = hueSliderX + hueSliderWidth + spacingBetweenSliders;
                                    opacityEndX = opacityStartX + hueSliderWidth;
                                    rainbow = ((ColorValue)value).getRainbow();
                                    var43_122 = new Integer[]{0, 1};
                                    if (!ArraysKt.contains(var43_122, mouseButton)) break block124;
                                    v27 = colorPreviewX1 <= mouseX ? mouseX <= colorPreviewX2 : false;
                                    if (!v27) ** GOTO lbl-1000
                                    v28 = colorPreviewY1 <= mouseY ? mouseY <= colorPreviewY2 : false;
                                    if (v28) {
                                        v29 = true;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        v29 = isColorPreview = false;
                                    }
                                    v30 = rainbowPreviewX1 <= mouseX ? mouseX <= rainbowPreviewX2 : false;
                                    if (!v30) ** GOTO lbl-1000
                                    v31 = colorPreviewY1 <= mouseY ? mouseY <= colorPreviewY2 : false;
                                    if (v31) {
                                        v32 = true;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        v32 = false;
                                    }
                                    isRainbowPreview = v32;
                                    if (isColorPreview) {
                                        v33 = mouseButton;
                                        var45_127 = 0;
                                        if (v33 != null && v33 == 0 && rainbow) {
                                            ((ColorValue)value).setRainbow(false);
                                        }
                                        v34 = mouseButton;
                                        var45_127 = 1;
                                        if (v34 != null && v34 == var45_127) {
                                            ((ColorValue)value).setShowPicker(((ColorValue)value).getShowPicker() == false);
                                        }
                                        this.clickSound();
                                        return true;
                                    }
                                    if (isRainbowPreview) {
                                        v35 = mouseButton;
                                        var45_128 = 0;
                                        if (v35 != null && v35 == 0) {
                                            ((ColorValue)value).setRainbow(true);
                                        }
                                        v36 = mouseButton;
                                        var45_128 = 1;
                                        if (v36 != null && v36 == var45_128) {
                                            ((ColorValue)value).setShowPicker(((ColorValue)value).getShowPicker() == false);
                                        }
                                        this.clickSound();
                                        return true;
                                    }
                                }
                                startText = ((ColorValue)value).getName() + ": ";
                                var45_126 = "#%08X";
                                var46_130 = new Object[]{currentColor.getRGB()};
                                Intrinsics.checkNotNullExpressionValue(String.format(var45_126, Arrays.copyOf(var46_130, var46_130.length)), "format(...)");
                                combinedText = startText + valueText;
                                combinedWidth = opacityEndX - colorPickerStartX;
                                optimalWidth = Math.max(Fonts.INSTANCE.getFontProductSans40().getStringWidth(combinedText), combinedWidth);
                                moduleElement.setSettingsWidth(optimalWidth + spacing * 4);
                                valueX = startX + Fonts.INSTANCE.getFontProductSans40().getStringWidth(startText);
                                valueWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(valueText);
                                v37 = mouseButton;
                                var50_134 = 1;
                                if (v37 != null && v37 == var50_134) {
                                    v38 = valueX <= mouseX ? mouseX <= valueX + valueWidth : false;
                                    if (v38) {
                                        var50_135 = textY - (float)2;
                                        var51_137 = textY + (float)Fonts.INSTANCE.getFontProductSans40().getHeight() - 3.0f;
                                        var52_139 = mouseY;
                                        v39 = var50_135 <= var52_139 ? var52_139 <= var51_137 : false;
                                        if (v39) {
                                            ((ColorValue)value).setShowOptions(((ColorValue)value).getShowOptions() == false);
                                            if (!((ColorValue)value).getShowOptions()) {
                                                this.resetChosenText(value);
                                            }
                                        }
                                    }
                                }
                                if (!(var52_140 = (var51_136 = (Iterable)this.getRgbaLabels()).iterator()).hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                it = (String)var52_140.next();
                                $i$a$-maxOf-AvocadoStyle$drawModuleElementAndClick$widestLabel$1 = false;
                                it = Fonts.INSTANCE.getFontProductSans40().getStringWidth(it);
                                while (var52_140.hasNext()) {
                                    it = (String)var52_140.next();
                                    $i$a$-maxOf-AvocadoStyle$drawModuleElementAndClick$widestLabel$1 = false;
                                    it = Fonts.INSTANCE.getFontProductSans40().getStringWidth(it);
                                    if (it >= it) continue;
                                    it = it;
                                }
                                widestLabel = it;
                                highlightCursor = null;
                                highlightCursor = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$8(), ()Lkotlin/Unit;)();
                                var52_140 = this.getChosenText();
                                if (var52_140 != null) {
                                    it = it;
                                    $i$a$-let-AvocadoStyle$drawModuleElementAndClick$5 = false;
                                    if (Intrinsics.areEqual(it.getValue(), value)) {
                                        startValueX = textX + (float)widestLabel + (float)3;
                                        cursorY = textY + (float)(((ColorValue)value).getRgbaIndex() * Fonts.INSTANCE.getFontProductSans40().getHeight()) + (float)10;
                                        if (it.selectionActive()) {
                                            v40 = Fonts.INSTANCE.getFontProductSans40();
                                            v41 = it.getString();
                                            v42 = it.getSelectionStart();
                                            Intrinsics.checkNotNull(v42);
                                            start = startValueX + (float)v40.getStringWidth(StringsKt.take(v41, (int)v42));
                                            v43 = Fonts.INSTANCE.getFontProductSans40();
                                            v44 = it.getString();
                                            v45 = it.getSelectionEnd();
                                            Intrinsics.checkNotNull(v45);
                                            end = startValueX + (float)v43.getStringWidth(StringsKt.take(v44, (int)v45));
                                            RenderUtils.INSTANCE.drawRect(start, cursorY - 3.0f, end, cursorY + (float)Fonts.INSTANCE.getFontProductSans40().getFontHeight() - (float)2, new Color(7, 152, 252).getRGB());
                                        }
                                        highlightCursor = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$10$lambda$9(float net.ccbluex.avocado.utils.ui.EditableText float ), ()Lkotlin/Unit;)((float)startValueX, (EditableText)it, (float)cursorY);
                                    }
                                    v46 = Unit.INSTANCE;
                                } else {
                                    v46 = null;
                                }
                                if (!((ColorValue)value).getShowOptions()) break block125;
                                mainColor = (Color)((ColorValue)value).get();
                                it = new Integer[]{mainColor.getRed(), mainColor.getGreen(), mainColor.getBlue(), mainColor.getAlpha()};
                                rgbaValues = CollectionsKt.listOf(it);
                                rgbaYStart = textY + (float)10;
                                noClickAmount = 0;
                                maxWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth("255");
                                $this$forEachIndexed$iv = this.getRgbaLabels();
                                $i$f$forEachIndexed = false;
                                index$iv = 0;
                                for (T item$iv : $this$forEachIndexed$iv) {
                                    if ((var62_167 = index$iv++) < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    var63_169 = (String)item$iv;
                                    index = var62_167;
                                    $i$a$-forEachIndexed-AvocadoStyle$drawModuleElementAndClick$6 = false;
                                    rgbaValueText = String.valueOf(((Number)rgbaValues.get(index)).intValue());
                                    colorX = textX + (float)widestLabel + (float)4;
                                    yPosition = rgbaYStart + (float)(index * Fonts.INSTANCE.getFontProductSans40().getHeight());
                                    v47 = AvocadoStyle.INSTANCE.getChosenText();
                                    if (!Intrinsics.areEqual(v47 != null ? v47.getValue() : null, value) || ((ColorValue)value).getRgbaIndex() != index) ** GOTO lbl-1000
                                    v48 = AvocadoStyle.INSTANCE.getChosenText();
                                    var69_181 = v48 != null ? v48.getString() : null;
                                    if (var69_181 == null || var69_181.length() == 0) {
                                        v49 = true;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        v49 = false;
                                    }
                                    isEmpty = v49;
                                    extraSpacing = isEmpty != false ? maxWidth + 4 : 0;
                                    finalX = colorX + (float)extraSpacing;
                                    defaultColor = isEmpty != false ? Color.LIGHT_GRAY : ColorUtils.INSTANCE.getMinecraftRed();
                                    defaultText = isEmpty != false ? "(" + rgbaValueText + ")" : rgbaValueText;
                                    Fonts.INSTANCE.getFontProductSans40().drawString((String)label, textX, yPosition, Color.WHITE.getRGB());
                                    Fonts.INSTANCE.getFontProductSans40().drawString((String)defaultText, finalX, yPosition, defaultColor.getRGB());
                                    v50 = mouseButton;
                                    var74_186 = false;
                                    if (v50 == null || v50 != 0) continue;
                                    var74_187 = finalX + (float)maxWidth;
                                    var75_189 = mouseX;
                                    v51 = finalX <= var75_189 ? var75_189 <= var74_187 : false;
                                    if (v51) {
                                        var74_187 = yPosition - (float)2;
                                        var75_189 = yPosition + (float)6;
                                        var76_190 = mouseY;
                                        v52 = var74_187 <= var76_190 ? var76_190 <= var75_189 : false;
                                        if (v52) {
                                            AvocadoStyle.INSTANCE.setChosenText(EditableText.Companion.forRGBA((ColorValue)value, index));
                                            v53 = Unit.INSTANCE;
                                            continue;
                                        }
                                    }
                                    var74_188 = noClickAmount;
                                    noClickAmount = var74_188 + 1;
                                    v53 = var74_188;
                                }
                                if (noClickAmount == this.getRgbaLabels().size()) {
                                    this.resetChosenText(value);
                                }
                            }
                            Fonts.INSTANCE.getFontProductSans40().drawString(combinedText, textX, textY, Color.WHITE.getRGB());
                            highlightCursor.invoke();
                            normalBorderColor = rainbow != false ? 0 : Color.BLUE.getRGB();
                            rainbowBorderColor = rainbow != false ? Color.BLUE.getRGB() : 0;
                            v54 = hue = rainbow != false ? Color.RGBtoHSB(currentColor.getRed(), currentColor.getGreen(), currentColor.getBlue(), null)[0] : ((ColorValue)value).getHueSliderY();
                            if (!((ColorValue)value).getShowPicker()) break block126;
                            RenderUtils.INSTANCE.updateTextureCache((ColorValue)value, 0, hue, colorPickerWidth, colorPickerHeight, (Function2<BufferedImage, Graphics2D, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, drawModuleElementAndClick$lambda$12(int int float java.awt.image.BufferedImage java.awt.Graphics2D ), (Ljava/awt/image/BufferedImage;Ljava/awt/Graphics2D;)Lkotlin/Unit;)((int)colorPickerWidth, (int)colorPickerHeight, (float)hue), (Function1<Integer, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawModuleElementAndClick$lambda$13(int int int int int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((int)colorPickerStartX, (int)colorPickerStartY, (int)colorPickerWidth, (int)colorPickerHeight));
                            markerX = MathExtensionsKt.lerpWith(new IntRange(colorPickerStartX, colorPickerEndX), ((ColorValue)value).getColorPickerPos().x);
                            markerY = MathExtensionsKt.lerpWith(new IntRange(colorPickerStartY, colorPickerEndY), ((ColorValue)value).getColorPickerPos().y);
                            if (!rainbow) {
                                RenderUtils.INSTANCE.drawBorder(markerX - 2.0f, markerY - 2.0f, markerX + 3.0f, markerY + 3.0f, 1.5f, Color.WHITE.getRGB());
                            }
                            RenderUtils.INSTANCE.updateTextureCache((ColorValue)value, 1, hue, hueSliderWidth, hueSliderHeight, (Function2<BufferedImage, Graphics2D, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, drawModuleElementAndClick$lambda$14(int int java.awt.image.BufferedImage java.awt.Graphics2D ), (Ljava/awt/image/BufferedImage;Ljava/awt/Graphics2D;)Lkotlin/Unit;)((int)hueSliderHeight, (int)hueSliderWidth), (Function1<Integer, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawModuleElementAndClick$lambda$15(int int int int int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((int)hueSliderX, (int)colorPickerStartY, (int)hueSliderWidth, (int)hueSliderHeight));
                            RenderUtils.INSTANCE.updateTextureCache((ColorValue)value, 2, currentColor.getRGB(), hueSliderWidth, hueSliderHeight, (Function2<BufferedImage, Graphics2D, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, drawModuleElementAndClick$lambda$16(int int java.awt.Color java.awt.image.BufferedImage java.awt.Graphics2D ), (Ljava/awt/image/BufferedImage;Ljava/awt/Graphics2D;)Lkotlin/Unit;)((int)hueSliderHeight, (int)hueSliderWidth, (Color)currentColor), (Function1<Integer, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawModuleElementAndClick$lambda$17(int int int int int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((int)opacityStartX, (int)colorPickerStartY, (int)hueSliderWidth, (int)hueSliderHeight));
                            opacityMarkerY = MathExtensionsKt.lerpWith(new IntRange(hueSliderStartY, hueSliderEndY), (float)true - ((ColorValue)value).getOpacitySliderY());
                            hueMarkerY = MathExtensionsKt.lerpWith(new IntRange(hueSliderStartY, hueSliderEndY), hue);
                            RenderUtils.INSTANCE.drawBorder((float)hueSliderX - (float)true, hueMarkerY - 1.0f, (float)(hueSliderX + hueSliderWidth) + 1.0f, hueMarkerY + 1.0f, 1.5f, Color.WHITE.getRGB());
                            RenderUtils.INSTANCE.drawBorder((float)opacityStartX - (float)true, opacityMarkerY - 1.0f, (float)opacityEndX + 1.0f, opacityMarkerY + 1.0f, 1.5f, Color.WHITE.getRGB());
                            v55 = colorPickerStartX <= mouseX ? mouseX < colorPickerEndX : false;
                            if (!v55) ** GOTO lbl-1000
                            v56 = colorPickerStartY <= mouseY ? mouseY < colorPickerEndY : false;
                            if (v56 && !rainbow) {
                                v57 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v57 = false;
                            }
                            inColorPicker = v57;
                            item$iv = hueSliderX - 1;
                            v58 = mouseX <= hueSliderX + hueSliderWidth + 1 ? item$iv <= mouseX : false;
                            if (!v58) ** GOTO lbl-1000
                            v59 = hueSliderStartY <= mouseY ? mouseY < hueSliderEndY : false;
                            if (v59 && !rainbow) {
                                v60 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v60 = false;
                            }
                            inHueSlider = v60;
                            var62_167 = opacityStartX - 1;
                            v61 = mouseX <= opacityEndX + 1 ? var62_167 <= mouseX : false;
                            if (!v61) ** GOTO lbl-1000
                            v62 = hueSliderStartY <= mouseY ? mouseY < hueSliderEndY : false;
                            if (v62) {
                                v63 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v63 = false;
                            }
                            inOpacitySlider = v63;
                            sliderType = ((ColorValue)value).getLastChosenSlider();
                            v64 = mouseButton;
                            label = false;
                            if (v64 != null && v64 == 0 && (inColorPicker || inHueSlider || inOpacitySlider) || Intrinsics.areEqual(this.getSliderValueHeld(), value) && ((ColorValue)value).getLastChosenSlider() != null) {
                                if (inColorPicker && sliderType == null || sliderType == ColorValue.SliderType.COLOR) {
                                    newS = RangesKt.coerceIn((float)(mouseX - colorPickerStartX) / (float)colorPickerWidth, 0.0f, 1.0f);
                                    newB = RangesKt.coerceIn(1.0f - (float)(mouseY - colorPickerStartY) / (float)colorPickerHeight, 0.0f, 1.0f);
                                    ((ColorValue)value).getColorPickerPos().x = newS;
                                    ((ColorValue)value).getColorPickerPos().y = (float)true - newB;
                                }
                                finalColor = new Color(Color.HSBtoRGB(((ColorValue)value).getHueSliderY(), ((ColorValue)value).getColorPickerPos().x, (float)true - ((ColorValue)value).getColorPickerPos().y));
                                if (inHueSlider && sliderType == null || sliderType == ColorValue.SliderType.HUE) {
                                    ((ColorValue)value).setHueSliderY(RangesKt.coerceIn((float)(mouseY - hueSliderStartY) / (float)hueSliderHeight, 0.0f, 1.0f));
                                    finalColor = new Color(Color.HSBtoRGB(((ColorValue)value).getHueSliderY(), ((ColorValue)value).getColorPickerPos().x, (float)true - ((ColorValue)value).getColorPickerPos().y));
                                }
                                if (inOpacitySlider && sliderType == null || sliderType == ColorValue.SliderType.OPACITY) {
                                    ((ColorValue)value).setOpacitySliderY((float)true - RangesKt.coerceIn((float)(mouseY - hueSliderStartY) / (float)hueSliderHeight, 0.0f, 1.0f));
                                }
                                finalColor = ColorUtils.INSTANCE.withAlpha(finalColor, MathKt.roundToInt(((ColorValue)value).getOpacitySliderY() * (float)255));
                                this.setSliderValueHeld(value);
                                this.setAndSaveValueOnButtonRelease(value, finalColor);
                                v65 = mouseButton;
                                var64_173 = false;
                                if (v65 != null && v65 == 0) {
                                    ((ColorValue)value).setLastChosenSlider(inColorPicker != false && rainbow == false ? ColorValue.SliderType.COLOR : (inHueSlider != false && rainbow == false ? ColorValue.SliderType.HUE : (inOpacitySlider != false ? ColorValue.SliderType.OPACITY : null)));
                                    return true;
                                }
                            }
                            yPos += colorPickerHeight + colorPreviewSize - 6;
                        }
                        RenderUtils.INSTANCE.drawBorderedRect(colorPreviewX1, colorPreviewY1, colorPreviewX2, colorPreviewY2, Float.valueOf(1.5f), normalBorderColor, ((Color)((ColorValue)value).get()).getRGB());
                        RenderUtils.INSTANCE.drawBorderedRect(rainbowPreviewX1, colorPreviewY1, rainbowPreviewX2, colorPreviewY2, Float.valueOf(1.5f), rainbowBorderColor, ColorUtils.rainbow$default(ColorUtils.INSTANCE, 0L, ((ColorValue)value).getOpacitySliderY(), 1, null).getRGB());
                        yPos += spacing + rgbaOptionHeight;
                        continue;
                    }
                    startText = value.getName() + "\u00a7f: ";
                    valueText = String.valueOf(value.get());
                    combinedWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(startText + (String)valueText);
                    moduleElement.setSettingsWidth(combinedWidth + 8);
                    textY = yPos + 4;
                    startX = minX + 2;
                    textX = 0;
                    textX = startX + Fonts.INSTANCE.getFontProductSans40().getStringWidth(startText);
                    v66 = mouseButton;
                    colorPreviewX1 = 0;
                    if (v66 == null || v66 != 0) break block127;
                    v67 = textX <= mouseX ? mouseX <= maxX : false;
                    if (!v67) ** GOTO lbl-1000
                    colorPreviewX1 = textY - 2;
                    v68 = mouseY <= textY + 6 ? colorPreviewX1 <= mouseY : false;
                    if (v68 && value instanceof TextValue) {
                        v69 = EditableText.Companion.forTextValue((TextValue)value);
                    } else lbl-1000:
                    // 2 sources

                    {
                        v69 = null;
                    }
                    this.setChosenText(v69);
                }
                if (!(value instanceof TextValue)) ** GOTO lbl-1000
                v70 = colorPreviewY1 = this.getChosenText();
                if (!Intrinsics.areEqual(v70 != null ? v70.getValue() : null, value)) ** GOTO lbl-1000
                v71 = colorPreviewY1 = this.getChosenText();
                if (!Intrinsics.areEqual(v71 != null ? v71.getString() : null, ((TextValue)value).get())) {
                    v72 = true;
                } else lbl-1000:
                // 3 sources

                {
                    v72 = false;
                }
                shouldPushToRight = v72;
                highlightCursor = null;
                highlightCursor = (Function1<Integer, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawModuleElementAndClick$lambda$18(int ), (Ljava/lang/Integer;)Lkotlin/Unit;)();
                colorPreviewY2 = this.getChosenText();
                if (colorPreviewY2 != null) {
                    it = rainbowPreviewX2;
                    $i$a$-let-AvocadoStyle$drawModuleElementAndClick$13 = false;
                    if (Intrinsics.areEqual(it.getValue(), value)) {
                        input = it.getString();
                        if (it.selectionActive()) {
                            v73 = Fonts.INSTANCE.getFontProductSans40();
                            v74 = it.getSelectionStart();
                            Intrinsics.checkNotNull(v74);
                            start = textX - 1 + v73.getStringWidth(StringsKt.take(input, (int)v74));
                            v75 = Fonts.INSTANCE.getFontProductSans40();
                            v76 = it.getSelectionEnd();
                            Intrinsics.checkNotNull(v76);
                            end = textX - 1 + v75.getStringWidth(StringsKt.take(input, (int)v76));
                            RenderUtils.INSTANCE.drawRect(start, textY - 3, end, textY + Fonts.INSTANCE.getFontProductSans40().getFontHeight() - 2, new Color(7, 152, 252).getRGB());
                        }
                        highlightCursor = (Function1<Integer, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawModuleElementAndClick$lambda$20$lambda$19(java.lang.String net.ccbluex.avocado.utils.ui.EditableText int int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((String)input, (EditableText)it, (int)textY);
                    }
                    v77 = Unit.INSTANCE;
                } else {
                    v77 = null;
                }
                Fonts.INSTANCE.getFontProductSans40().drawString(startText, startX, textY, Color.WHITE.getRGB());
                defaultColor = shouldPushToRight != false ? Color.LIGHT_GRAY : ColorUtils.INSTANCE.getMinecraftRed();
                originalX = textX - 1;
                if (shouldPushToRight) {
                    valueText = "(" + (String)valueText + ")";
                    valueWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth((String)valueText);
                    moduleElement.setSettingsWidth(combinedWidth + valueWidth + 12);
                    v78 = Fonts.INSTANCE.getFontProductSans40();
                    v79 = this.getChosenText();
                    Intrinsics.checkNotNull(v79);
                    v78.drawString(v79.getString(), textX, textY, ColorUtils.INSTANCE.getMinecraftRed().getRGB());
                    textX += valueWidth + 4;
                }
                Fonts.INSTANCE.getFontProductSans40().drawString((String)valueText, textX, textY, defaultColor.getRGB());
                highlightCursor.invoke(originalX);
                yPos += 12;
            }
            moduleElement.adjustWidth();
            moduleElement.setSettingsHeight(yPos - moduleElement.getY() - 4);
            if (moduleElement.getSettingsWidth() > 0 && yPos > moduleElement.getY() + 4 && mouseButton != null) {
                v80 = minX <= mouseX ? mouseX <= maxX : false;
                if (v80) {
                    var10_12 = moduleElement.getY() + 6;
                    v81 = mouseY <= yPos + 2 ? var10_12 <= mouseY : false;
                    if (v81) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static final Unit drawModuleElementAndClick$lambda$3(Value $value, float $percentage, int $slider2) {
        ((IntRangeValue)$value).setFirst(RangesKt.coerceIn(MathExtensionsKt.lerpWith((IntRangeValue)$value, $percentage), ((IntRangeValue)$value).getMinimum(), $slider2), false);
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$4(Value $value, float $percentage, int $slider1) {
        ((IntRangeValue)$value).setLast(RangesKt.coerceIn(MathExtensionsKt.lerpWith((IntRangeValue)$value, $percentage), $slider1, ((IntRangeValue)$value).getMaximum()), false);
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$5(Value $value, float $percentage, float $slider2) {
        ((FloatRangeValue)$value).setFirst(RangesKt.coerceIn(MathExtensionsKt.lerpWith((FloatRangeValue)$value, $percentage), ((FloatRangeValue)$value).getMinimum(), $slider2), false);
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$6(Value $value, float $percentage, float $slider1) {
        ((FloatRangeValue)$value).setLast(RangesKt.coerceIn(MathExtensionsKt.lerpWith((FloatRangeValue)$value, $percentage), $slider1, ((FloatRangeValue)$value).getMaximum()), false);
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$8() {
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$10$lambda$9(float $startValueX, EditableText $it, float $cursorY) {
        float cursorX = $startValueX + (float)Fonts.INSTANCE.getFontProductSans40().getStringWidth($it.getCursorString());
        RenderUtils.INSTANCE.drawRect(cursorX, $cursorY - 3.0f, cursorX + 1.0f, $cursorY + (float)Fonts.INSTANCE.getFontProductSans40().getFontHeight() - (float)2, Color.WHITE.getRGB());
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$12(int $colorPickerWidth, int $colorPickerHeight, float $hue, BufferedImage image, Graphics2D graphics2D) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(graphics2D, "<unused var>");
        for (int px = 0; px < $colorPickerWidth; ++px) {
            for (int py = 0; py < $colorPickerHeight; ++py) {
                float localS = (float)px / (float)$colorPickerWidth;
                float localB = 1.0f - (float)py / (float)$colorPickerHeight;
                int rgb = Color.HSBtoRGB($hue, localS, localB);
                image.setRGB(px, py, rgb);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$13(int $colorPickerStartX, int $colorPickerStartY, int $colorPickerWidth, int $colorPickerHeight, int id) {
        RenderUtils.INSTANCE.drawTexture(id, $colorPickerStartX, $colorPickerStartY, $colorPickerWidth, $colorPickerHeight);
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$14(int $hueSliderHeight, int $hueSliderWidth, BufferedImage image, Graphics2D graphics2D) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(graphics2D, "<unused var>");
        for (int y = 0; y < $hueSliderHeight; ++y) {
            for (int x = 0; x < $hueSliderWidth; ++x) {
                float localHue = (float)y / (float)$hueSliderHeight;
                int rgb = Color.HSBtoRGB(localHue, 1.0f, 1.0f);
                image.setRGB(x, y, rgb);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$15(int $hueSliderX, int $colorPickerStartY, int $hueSliderWidth, int $hueSliderHeight, int id) {
        RenderUtils.INSTANCE.drawTexture(id, $hueSliderX, $colorPickerStartY, $hueSliderWidth, $hueSliderHeight);
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$16(int $hueSliderHeight, int $hueSliderWidth, Color $currentColor, BufferedImage image, Graphics2D graphics2D) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(graphics2D, "<unused var>");
        int gridSize = 1;
        for (int y = 0; y < $hueSliderHeight; ++y) {
            for (int x = 0; x < $hueSliderWidth; ++x) {
                int gridY = y / gridSize;
                int gridX = x / gridSize;
                int checkerboardColor = (gridY + gridX) % 2 == 0 ? Color.WHITE.getRGB() : Color.BLACK.getRGB();
                int alpha = MathKt.roundToInt((1.0f - (float)y / (float)$hueSliderHeight) * (float)255);
                Color finalColor = ColorUtils.INSTANCE.blendColors(new Color(checkerboardColor), ColorUtils.INSTANCE.withAlpha($currentColor, alpha));
                image.setRGB(x, y, finalColor.getRGB());
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$17(int $opacityStartX, int $colorPickerStartY, int $hueSliderWidth, int $hueSliderHeight, int id) {
        RenderUtils.INSTANCE.drawTexture(id, $opacityStartX, $colorPickerStartY, $hueSliderWidth, $hueSliderHeight);
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$18(int it) {
        return Unit.INSTANCE;
    }

    private static final Unit drawModuleElementAndClick$lambda$20$lambda$19(String $input, EditableText $it, int $textY, int textX) {
        int cursorX = textX + Fonts.INSTANCE.getFontProductSans40().getStringWidth(StringsKt.take($input, $it.getCursorIndex()));
        RenderUtils.INSTANCE.drawRect(cursorX, $textY - 3, cursorX + 1, $textY + Fonts.INSTANCE.getFontProductSans40().getFontHeight() - 2, Color.WHITE.getRGB());
        return Unit.INSTANCE;
    }
}

