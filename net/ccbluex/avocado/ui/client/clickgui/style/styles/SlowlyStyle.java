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

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J/\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0002\u0010\u0016\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/style/styles/SlowlyStyle;", "Lnet/ccbluex/avocado/ui/client/clickgui/style/Style;", "<init>", "()V", "drawPanel", "", "mouseX", "", "mouseY", "panel", "Lnet/ccbluex/avocado/ui/client/clickgui/Panel;", "drawHoverText", "text", "", "drawButtonElement", "buttonElement", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/ButtonElement;", "drawModuleElementAndClick", "", "moduleElement", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/ModuleElement;", "mouseButton", "(IILnet/ccbluex/avocado/ui/client/clickgui/elements/ModuleElement;Ljava/lang/Integer;)Z", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSlowlyStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlowlyStyle.kt\nnet/ccbluex/avocado/ui/client/clickgui/style/styles/SlowlyStyle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,976:1\n1#2:977\n1872#3,3:978\n774#3:981\n865#3,2:982\n1872#3,3:984\n*S KotlinDebug\n*F\n+ 1 SlowlyStyle.kt\nnet/ccbluex/avocado/ui/client/clickgui/style/styles/SlowlyStyle\n*L\n81#1:978,3\n132#1:981\n132#1:982,2\n638#1:984,3\n*E\n"})
public final class SlowlyStyle
extends Style {
    @NotNull
    public static final SlowlyStyle INSTANCE = new SlowlyStyle();

    private SlowlyStyle() {
    }

    @Override
    public void drawPanel(int mouseX, int mouseY, @NotNull Panel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        RenderUtils.INSTANCE.drawBorderedRect(panel.getX(), panel.getY() - 3, panel.getX() + panel.getWidth(), panel.getY() + 17, (Number)3, new Color(42, 57, 79).getRGB(), new Color(42, 57, 79).getRGB());
        if (panel.getFade() > 0) {
            RenderUtils.INSTANCE.drawBorderedRect(panel.getX(), panel.getY() + 17, panel.getX() + panel.getWidth(), panel.getY() + 19 + panel.getFade(), (Number)3, new Color(54, 71, 96).getRGB(), new Color(54, 71, 96).getRGB());
            RenderUtils.INSTANCE.drawBorderedRect(panel.getX(), panel.getY() + 17 + panel.getFade(), panel.getX() + panel.getWidth(), panel.getY() + 24 + panel.getFade(), (Number)3, new Color(42, 57, 79).getRGB(), new Color(42, 57, 79).getRGB());
        }
        int xPos = panel.getX() - (Fonts.INSTANCE.getFontProductSans40().getStringWidth("\u00a7f" + StringUtils.stripControlCodes(panel.getName())) - 100) / 2;
        Fonts.INSTANCE.getFontProductSans40().drawString(panel.getName(), xPos, panel.getY() + 2, Color.WHITE.getRGB());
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
                $i$a$-maxOfOrNull-SlowlyStyle$drawHoverText$width$1 = false;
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
        RenderUtils.INSTANCE.drawBorderedRect(x + 9, y, x + width, y + height, (Number)3, new Color(42, 57, 79).getRGB(), new Color(42, 57, 79).getRGB());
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
            Fonts.INSTANCE.getFontProductSans40().drawString((String)text2, x + 12, y + 3 + Fonts.INSTANCE.getFontProductSans40().getFontHeight() * index, Color.WHITE.getRGB());
        }
    }

    @Override
    public void drawButtonElement(int mouseX, int mouseY, @NotNull ButtonElement buttonElement) {
        Intrinsics.checkNotNullParameter(buttonElement, "buttonElement");
        RenderUtils.INSTANCE.drawRect(buttonElement.getX() - 1, buttonElement.getY() - 1, buttonElement.getX() + buttonElement.getWidth() + 1, buttonElement.getY() + buttonElement.getHeight() + 1, Style.getHoverColor$default(this, buttonElement.getColor() != Integer.MAX_VALUE ? new Color(7, 152, 252) : new Color(54, 71, 96), buttonElement.getHoverTime(), false, 4, null));
        Fonts.INSTANCE.getFontProductSans40().drawString(buttonElement.getDisplayName(), buttonElement.getX() + 5, buttonElement.getY() + 5, Color.WHITE.getRGB());
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean drawModuleElementAndClick(int mouseX, int mouseY, @NotNull ModuleElement moduleElement, @Nullable Integer mouseButton) {
        block102: {
            Intrinsics.checkNotNullParameter(moduleElement, "moduleElement");
            backgroundColor = new Color(7, 152, 252);
            RenderUtils.INSTANCE.drawRect(moduleElement.getX() - 1, moduleElement.getY() - 1, moduleElement.getX() + moduleElement.getWidth() + 1, moduleElement.getY() + moduleElement.getHeight() + 1, Style.getHoverColor$default(this, new Color(54, 71, 96), moduleElement.getHoverTime(), false, 4, null));
            RenderUtils.INSTANCE.drawRect(moduleElement.getX() - 1, moduleElement.getY() - 1, moduleElement.getX() + moduleElement.getWidth() + 1, moduleElement.getY() + moduleElement.getHeight() + 1, this.getHoverColor(new Color(7, 152, 252, moduleElement.getSlowlyFade()), moduleElement.getHoverTime(), moduleElement.getModule().isActive() == false));
            Fonts.INSTANCE.getFontProductSans40().drawString(moduleElement.getDisplayName(), moduleElement.getX() + 5, moduleElement.getY() + 5, moduleElement.getModule().getState() != false && moduleElement.getModule().isActive() == false ? new Color(255, 255, 255, 128).getRGB() : Color.WHITE.getRGB());
            $this$filter$iv = moduleElement.getModule().getValues();
            $i$f$filter = false;
            var9_9 = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (Value)element$iv$iv;
                $i$a$-filter-SlowlyStyle$drawModuleElementAndClick$moduleValues$1 = false;
                if (!it.shouldRender()) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            moduleValues = (List)destination$iv$iv;
            if (!(((Collection)moduleValues).isEmpty() == false)) break block102;
            Fonts.INSTANCE.getFontProductSans40().drawString(moduleElement.getShowSettings() != false ? "<" : ">", moduleElement.getX() + moduleElement.getWidth() - 8, moduleElement.getY() + 5, Color.WHITE.getRGB());
            if (!moduleElement.getShowSettings()) break block102;
            yPos = moduleElement.getY() + 6;
            minX = moduleElement.getX() + moduleElement.getWidth() + 4;
            maxX = moduleElement.getX() + moduleElement.getWidth() + moduleElement.getSettingsWidth();
            if (moduleElement.getSettingsWidth() > 0 && moduleElement.getSettingsHeight() > 0) {
                RenderUtils.INSTANCE.drawBorderedRect(minX, yPos, maxX, yPos + moduleElement.getSettingsHeight(), (Number)3, new Color(42, 57, 79).getRGB(), new Color(54, 71, 96).getRGB());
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
                                                                                                                        $i$a$-filter-SlowlyStyle$drawModuleElementAndClick$moduleValues$1 = false;
                                                                                                                        if (v1 != null && v1 == 0) {
                                                                                                                            v2 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                                                            if (v2) {
                                                                                                                                v3 = yPos <= mouseY ? mouseY <= yPos + 12 : false;
                                                                                                                                if (v3) {
                                                                                                                                    ((BoolValue)value).toggle();
                                                                                                                                    this.clickSound();
                                                                                                                                    return true;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 2, (Boolean)((BoolValue)value).get() != false ? Color.WHITE.getRGB() : 0x7FFFFFFF);
                                                                                                                        yPos += 11;
                                                                                                                        continue;
                                                                                                                    }
                                                                                                                    if (var13_16 instanceof ListValue) {
                                                                                                                        text = ((ListValue)value).getName();
                                                                                                                        moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 16);
                                                                                                                        v4 = mouseButton;
                                                                                                                        $i$a$-filter-SlowlyStyle$drawModuleElementAndClick$moduleValues$1 = false;
                                                                                                                        if (v4 != null && v4 == 0) {
                                                                                                                            v5 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                                                            if (v5) {
                                                                                                                                v6 = yPos <= mouseY ? mouseY <= yPos + Fonts.INSTANCE.getFontProductSans40().getFontHeight() : false;
                                                                                                                                if (v6) {
                                                                                                                                    ((ListValue)value).setOpenList(((ListValue)value).getOpenList() == false);
                                                                                                                                    this.clickSound();
                                                                                                                                    return true;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 2, Color.WHITE.getRGB());
                                                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(((ListValue)value).getOpenList() != false ? "-" : "+", maxX - (((ListValue)value).getOpenList() != false ? 5 : 6), yPos + 2, Color.WHITE.getRGB());
                                                                                                                        yPos += Fonts.INSTANCE.getFontProductSans40().getFontHeight() + 1;
                                                                                                                        for (String valueOfList : ((ListValue)value).getValues()) {
                                                                                                                            moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth("> " + valueOfList) + 12);
                                                                                                                            if (!((ListValue)value).getOpenList()) continue;
                                                                                                                            v7 = mouseButton;
                                                                                                                            var19_58 = false;
                                                                                                                            if (v7 != null && v7 == 0) {
                                                                                                                                v8 = minX <= mouseX ? mouseX <= maxX : false;
                                                                                                                                if (v8) {
                                                                                                                                    v9 = yPos <= mouseY ? mouseY <= yPos + 9 : false;
                                                                                                                                    if (v9) {
                                                                                                                                        Value.set$default(value, valueOfList, false, 2, null);
                                                                                                                                        this.clickSound();
                                                                                                                                        return true;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            Fonts.INSTANCE.getFontProductSans40().drawString("> " + valueOfList, minX + 2, yPos + 2, Intrinsics.areEqual(((ListValue)value).get(), valueOfList) != false ? Color.WHITE.getRGB() : 0x7FFFFFFF);
                                                                                                                            yPos += Fonts.INSTANCE.getFontProductSans40().getFontHeight() + 1;
                                                                                                                        }
                                                                                                                        if (((ListValue)value).getOpenList()) continue;
                                                                                                                        ++yPos;
                                                                                                                        continue;
                                                                                                                    }
                                                                                                                    if (!(var13_16 instanceof FloatValue)) break block103;
                                                                                                                    text = ((FloatValue)value).getName() + "\u00a7f: " + this.round(((Number)((FloatValue)value).get()).floatValue()) + " \u00a77" + suffix;
                                                                                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                                                                    x = minX + 4;
                                                                                                                    y = yPos + 14;
                                                                                                                    width = moduleElement.getSettingsWidth() - 12;
                                                                                                                    color = new Color(7, 152, 252);
                                                                                                                    displayValue = ((Number)RangesKt.coerceIn((Comparable)((FloatValue)value).get(), ((FloatValue)value).getRange())).floatValue();
                                                                                                                    sliderValue = MathKt.roundToInt((float)x + (float)width * (displayValue - ((FloatValue)value).getMinimum()) / (((FloatValue)value).getMaximum() - ((FloatValue)value).getMinimum()));
                                                                                                                    v10 = mouseButton;
                                                                                                                    var21_73 = 0;
                                                                                                                    if (v10 == null || v10 != 0) break block104;
                                                                                                                    v11 = x <= mouseX ? mouseX <= x + width : false;
                                                                                                                    if (!v11) break block104;
                                                                                                                    var21_73 = y - 2;
                                                                                                                    if (mouseY <= y + 5 ? var21_73 <= mouseY : false) break block105;
                                                                                                                }
                                                                                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block106;
                                                                                                            }
                                                                                                            percentage = (float)(mouseX - x) / (float)width;
                                                                                                            this.setAndSaveValueOnButtonRelease(value, RangesKt.coerceIn((Comparable)Float.valueOf(MathExtensionsKt.lerpWith((FloatValue)value, percentage)), ((FloatValue)value).getRange()));
                                                                                                            this.setSliderValueHeld(value);
                                                                                                            v12 = mouseButton;
                                                                                                            var22_84 = false;
                                                                                                            if (v12 != null && v12 == 0) {
                                                                                                                return true;
                                                                                                            }
                                                                                                        }
                                                                                                        RenderUtils.INSTANCE.drawRect(x, y, x + width, y + 2, 0x7FFFFFFF);
                                                                                                        RenderUtils.INSTANCE.drawRect(x, y, sliderValue, y + 2, color.getRGB());
                                                                                                        RenderUtils.INSTANCE.drawFilledCircle(sliderValue, y + 1, 3.0f, color);
                                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 3, Color.WHITE.getRGB());
                                                                                                        yPos += 19;
                                                                                                        continue;
                                                                                                    }
                                                                                                    if (!(var13_16 instanceof BlockValue)) break block107;
                                                                                                    text = ((BlockValue)value).getName() + "\u00a7f: " + BlockUtils.INSTANCE.getBlockName(((Number)((BlockValue)value).get()).intValue()) + " (" + ((BlockValue)value).get() + ") \u00a77" + suffix;
                                                                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                                                    x = minX + 4;
                                                                                                    y = yPos + 14;
                                                                                                    width = moduleElement.getSettingsWidth() - 12;
                                                                                                    color = new Color(7, 152, 252);
                                                                                                    displayValue = RangesKt.coerceIn(((Number)((BlockValue)value).get()).intValue(), ((BlockValue)value).getRange());
                                                                                                    sliderValue = x + width * (displayValue - ((BlockValue)value).getMinimum()) / (((BlockValue)value).getMaximum() - ((BlockValue)value).getMinimum());
                                                                                                    v13 = mouseButton;
                                                                                                    percentage = 0;
                                                                                                    if (v13 == null || v13 != 0) break block108;
                                                                                                    v14 = x <= mouseX ? mouseX <= x + width : false;
                                                                                                    if (!v14) break block108;
                                                                                                    percentage = y - 2;
                                                                                                    if (mouseY <= y + 5 ? percentage <= mouseY : false) break block109;
                                                                                                }
                                                                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block110;
                                                                                            }
                                                                                            percentage = (float)(mouseX - x) / (float)width;
                                                                                            this.setAndSaveValueOnButtonRelease(value, RangesKt.coerceIn(MathKt.roundToInt((float)((BlockValue)value).getMinimum() + (float)(((BlockValue)value).getMaximum() - ((BlockValue)value).getMinimum()) * percentage), ((BlockValue)value).getRange()));
                                                                                            this.setSliderValueHeld(value);
                                                                                            v15 = mouseButton;
                                                                                            var22_85 = false;
                                                                                            if (v15 != null && v15 == 0) {
                                                                                                return true;
                                                                                            }
                                                                                        }
                                                                                        RenderUtils.INSTANCE.drawRect(x, y, x + width, y + 2, 0x7FFFFFFF);
                                                                                        RenderUtils.INSTANCE.drawRect(x, y, sliderValue, y + 2, color.getRGB());
                                                                                        RenderUtils.INSTANCE.drawFilledCircle(sliderValue, y + 1, 3.0f, color);
                                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 3, Color.WHITE.getRGB());
                                                                                        yPos += 19;
                                                                                        continue;
                                                                                    }
                                                                                    if (!(var13_16 instanceof IntValue)) break block111;
                                                                                    text = ((IntValue)value).getName() + "\u00a7f: " + ((IntValue)value).get() + " \u00a77" + suffix;
                                                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                                    x = minX + 4;
                                                                                    y = yPos + 14;
                                                                                    width = moduleElement.getSettingsWidth() - 12;
                                                                                    color = new Color(7, 152, 252);
                                                                                    displayValue = RangesKt.coerceIn(((Number)((IntValue)value).get()).intValue(), ((IntValue)value).getRange());
                                                                                    sliderValue = x + width * (displayValue - ((IntValue)value).getMinimum()) / (((IntValue)value).getMaximum() - ((IntValue)value).getMinimum());
                                                                                    v16 = mouseButton;
                                                                                    percentage = 0;
                                                                                    if (v16 == null || v16 != 0) break block112;
                                                                                    v17 = x <= mouseX ? mouseX <= x + width : false;
                                                                                    if (!v17) break block112;
                                                                                    percentage = y - 2;
                                                                                    if (mouseY <= y + 5 ? percentage <= mouseY : false) break block113;
                                                                                }
                                                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block114;
                                                                            }
                                                                            percentage = (float)(mouseX - x) / (float)width;
                                                                            this.setAndSaveValueOnButtonRelease(value, RangesKt.coerceIn(MathKt.roundToInt((float)((IntValue)value).getMinimum() + (float)(((IntValue)value).getMaximum() - ((IntValue)value).getMinimum()) * percentage), ((IntValue)value).getRange()));
                                                                            this.setSliderValueHeld(value);
                                                                            v18 = mouseButton;
                                                                            var22_86 = false;
                                                                            if (v18 != null && v18 == 0) {
                                                                                return true;
                                                                            }
                                                                        }
                                                                        RenderUtils.INSTANCE.drawRect(x, y, x + width, y + 2, 0x7FFFFFFF);
                                                                        RenderUtils.INSTANCE.drawRect(x, y, sliderValue, y + 2, color.getRGB());
                                                                        RenderUtils.INSTANCE.drawFilledCircle(sliderValue, y + 1, 3.0f, color);
                                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 3, Color.WHITE.getRGB());
                                                                        yPos += 19;
                                                                        continue;
                                                                    }
                                                                    if (!(var13_16 instanceof IntRangeValue)) break block115;
                                                                    slider1 = ((IntRange)((IntRangeValue)value).get()).getFirst();
                                                                    slider2 = ((IntRange)((IntRangeValue)value).get()).getLast();
                                                                    text = ((IntRangeValue)value).getName() + "\u00a7f: " + slider1 + " - " + slider2 + " \u00a77" + suffix;
                                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                                    x = minX + 4;
                                                                    y = yPos + 14;
                                                                    width = moduleElement.getSettingsWidth() - 12;
                                                                    color = new Color(7, 152, 252);
                                                                    endX = x + width;
                                                                    currSlider = ((IntRangeValue)value).getLastChosenSlider();
                                                                    v19 = mouseButton;
                                                                    var23_93 = 0;
                                                                    if (v19 == null || v19 != 0) break block116;
                                                                    v20 = x <= mouseX ? mouseX <= endX : false;
                                                                    if (!v20) break block116;
                                                                    var23_93 = y - 2;
                                                                    if (mouseY <= y + 5 ? var23_93 <= mouseY : false) break block117;
                                                                }
                                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block118;
                                                            }
                                                            leftSliderPos = (float)x + (float)(slider1 - ((IntRangeValue)value).getMinimum()) / (float)(((IntRangeValue)value).getMaximum() - ((IntRangeValue)value).getMinimum()) * (float)(endX - x);
                                                            rightSliderPos = (float)x + (float)(slider2 - ((IntRangeValue)value).getMinimum()) / (float)(((IntRangeValue)value).getMaximum() - ((IntRangeValue)value).getMinimum()) * (float)(endX - x);
                                                            distToSlider1 = (float)mouseX - leftSliderPos;
                                                            distToSlider2 = (float)mouseX - rightSliderPos;
                                                            closerToLeft = Math.abs(distToSlider1) < Math.abs(distToSlider2);
                                                            var29_118 = x;
                                                            var30_122 = mouseX;
                                                            isOnLeftSlider = ((var29_118 <= var30_122 ? var30_122 <= leftSliderPos : false) != false || closerToLeft != false) && rightSliderPos > (float)x;
                                                            var30_122 = endX;
                                                            var31_127 = mouseX;
                                                            isOnRightSlider = ((rightSliderPos <= var31_127 ? var31_127 <= var30_122 : false) != false || closerToLeft == false) && leftSliderPos < (float)endX;
                                                            percentage = ((float)mouseX - (float)x) / (float)(endX - x);
                                                            if (isOnLeftSlider && currSlider == null || currSlider == RangeSlider.LEFT) {
                                                                this.withDelayedSave((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$3(net.ccbluex.avocado.config.Value float int ), ()Lkotlin/Unit;)((Value)value, (float)percentage, (int)slider2));
                                                            }
                                                            if (isOnRightSlider && currSlider == null || currSlider == RangeSlider.RIGHT) {
                                                                this.withDelayedSave((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$4(net.ccbluex.avocado.config.Value float int ), ()Lkotlin/Unit;)((Value)value, (float)percentage, (int)slider1));
                                                            }
                                                            this.setSliderValueHeld(value);
                                                            v21 = mouseButton;
                                                            var31_126 = false;
                                                            if (v21 != null && v21 == 0) {
                                                                ((IntRangeValue)value).setLastChosenSlider(isOnLeftSlider != false ? RangeSlider.LEFT : (isOnRightSlider != false ? RangeSlider.RIGHT : null));
                                                                return true;
                                                            }
                                                        }
                                                        sliderValue1 = x + width * (slider1 - ((IntRangeValue)value).getMinimum()) / (((IntRangeValue)value).getMaximum() - ((IntRangeValue)value).getMinimum());
                                                        sliderValue2 = x + width * (slider2 - ((IntRangeValue)value).getMinimum()) / (((IntRangeValue)value).getMaximum() - ((IntRangeValue)value).getMinimum());
                                                        RenderUtils.INSTANCE.drawRect(x, y, x + width, y + 2, 0x7FFFFFFF);
                                                        RenderUtils.INSTANCE.drawRect(sliderValue1, y, sliderValue2, y + 2, color.getRGB());
                                                        RenderUtils.INSTANCE.drawFilledCircle(sliderValue1, y + 1, 3.0f, color);
                                                        RenderUtils.INSTANCE.drawFilledCircle(sliderValue2, y + 1, 3.0f, color);
                                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                                        yPos += 19;
                                                        continue;
                                                    }
                                                    if (!(var13_16 instanceof FloatRangeValue)) break block119;
                                                    slider1 = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)value).get()).getStart()).floatValue();
                                                    slider2 = ((Number)((ClosedFloatingPointRange)((FloatRangeValue)value).get()).getEndInclusive()).floatValue();
                                                    text = ((FloatRangeValue)value).getName() + "\u00a7f: " + this.round(slider1) + " - " + this.round(slider2) + " \u00a77" + suffix;
                                                    moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(text) + 8);
                                                    x = minX + 4;
                                                    y = yPos + 14;
                                                    width = moduleElement.getSettingsWidth() - 12;
                                                    endX = x + width;
                                                    currSlider = ((FloatRangeValue)value).getLastChosenSlider();
                                                    v22 = mouseButton;
                                                    currSlider = 0;
                                                    if (v22 == null || v22 != 0) break block120;
                                                    v23 = x <= mouseX ? mouseX <= endX : false;
                                                    if (!v23) break block120;
                                                    currSlider = y - 2;
                                                    if (mouseY <= y + 5 ? currSlider <= mouseY : false) break block121;
                                                }
                                                if (!Intrinsics.areEqual(this.getSliderValueHeld(), value)) break block122;
                                            }
                                            leftSliderPos = (float)x + (slider1 - ((FloatRangeValue)value).getMinimum()) / (((FloatRangeValue)value).getMaximum() - ((FloatRangeValue)value).getMinimum()) * (float)(endX - x);
                                            rightSliderPos = (float)x + (slider2 - ((FloatRangeValue)value).getMinimum()) / (((FloatRangeValue)value).getMaximum() - ((FloatRangeValue)value).getMinimum()) * (float)(endX - x);
                                            distToSlider1 = (float)mouseX - leftSliderPos;
                                            distToSlider2 = (float)mouseX - rightSliderPos;
                                            closerToLeft = Math.abs(distToSlider1) < Math.abs(distToSlider2);
                                            isOnLeftSlider = x;
                                            isOnRightSlider = mouseX;
                                            isOnLeftSlider = ((isOnLeftSlider <= isOnRightSlider ? isOnRightSlider <= leftSliderPos : false) != false || closerToLeft != false) && rightSliderPos > (float)x;
                                            isOnRightSlider = endX;
                                            percentage = mouseX;
                                            isOnRightSlider = ((rightSliderPos <= percentage ? percentage <= isOnRightSlider : false) != false || closerToLeft == false) && leftSliderPos < (float)endX;
                                            percentage = ((float)mouseX - (float)x) / (float)(endX - x);
                                            if (isOnLeftSlider && currSlider == null || currSlider == RangeSlider.LEFT) {
                                                this.withDelayedSave((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$5(net.ccbluex.avocado.config.Value float float ), ()Lkotlin/Unit;)((Value)value, (float)percentage, (float)slider2));
                                            }
                                            if (isOnRightSlider && currSlider == null || currSlider == RangeSlider.RIGHT) {
                                                this.withDelayedSave((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$6(net.ccbluex.avocado.config.Value float float ), ()Lkotlin/Unit;)((Value)value, (float)percentage, (float)slider1));
                                            }
                                            this.setSliderValueHeld(value);
                                            v24 = mouseButton;
                                            percentage = false;
                                            if (v24 != null && v24 == 0) {
                                                ((FloatRangeValue)value).setLastChosenSlider(isOnLeftSlider != false ? RangeSlider.LEFT : (isOnRightSlider != false ? RangeSlider.RIGHT : null));
                                                return true;
                                            }
                                        }
                                        sliderValue1 = (float)x + (float)width * (slider1 - ((FloatRangeValue)value).getMinimum()) / (((FloatRangeValue)value).getMaximum() - ((FloatRangeValue)value).getMinimum());
                                        sliderValue2 = (float)x + (float)width * (slider2 - ((FloatRangeValue)value).getMinimum()) / (((FloatRangeValue)value).getMaximum() - ((FloatRangeValue)value).getMinimum());
                                        RenderUtils.INSTANCE.drawRect(x, y, x + width, y + 2, 0x7FFFFFFF);
                                        RenderUtils.INSTANCE.drawRect(sliderValue1, (float)y, sliderValue2, (float)y + 2.0f, backgroundColor.getRGB());
                                        RenderUtils.INSTANCE.drawFilledCircle(MathKt.roundToInt(sliderValue1), y + 1, 3.0f, backgroundColor);
                                        RenderUtils.INSTANCE.drawFilledCircle(MathKt.roundToInt(sliderValue2), y + 1, 3.0f, backgroundColor);
                                        Fonts.INSTANCE.getFontProductSans40().drawString(text, minX + 2, yPos + 4, Color.WHITE.getRGB());
                                        yPos += 19;
                                        continue;
                                    }
                                    if (var13_16 instanceof FontValue) {
                                        displayString = ((FontValue)value).getDisplayName();
                                        moduleElement.setSettingsWidth(Fonts.INSTANCE.getFontProductSans40().getStringWidth(displayString) + 8);
                                        Fonts.INSTANCE.getFontProductSans40().drawString(displayString, minX + 2, yPos + 2, Color.WHITE.getRGB());
                                        if (mouseButton != null) {
                                            v25 = minX <= mouseX ? mouseX <= maxX : false;
                                            if (v25) {
                                                v26 = yPos <= mouseY ? mouseY <= yPos + 12 : false;
                                                if (v26) {
                                                    slider2 = false;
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
                                    colorPreviewY1 = startY + 1;
                                    colorPreviewY2 = colorPreviewY1 + colorPreviewSize;
                                    rainbowPreviewX2 = colorPreviewX1 - MathKt.roundToInt((float)colorPreviewSize / 1.5f);
                                    rainbowPreviewX1 = rainbowPreviewX2 - colorPreviewSize;
                                    textX = (float)startX + 2.0f;
                                    textY = (float)startY + 3.0f;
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
                                    var43_139 = new Integer[]{0, 1};
                                    if (!ArraysKt.contains(var43_139, mouseButton)) break block124;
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
                                        var45_144 = 0;
                                        if (v33 != null && v33 == 0 && rainbow) {
                                            ((ColorValue)value).setRainbow(false);
                                        }
                                        v34 = mouseButton;
                                        var45_144 = 1;
                                        if (v34 != null && v34 == var45_144) {
                                            ((ColorValue)value).setShowPicker(((ColorValue)value).getShowPicker() == false);
                                        }
                                        this.clickSound();
                                        return true;
                                    }
                                    if (isRainbowPreview) {
                                        v35 = mouseButton;
                                        var45_145 = 0;
                                        if (v35 != null && v35 == 0) {
                                            ((ColorValue)value).setRainbow(true);
                                        }
                                        v36 = mouseButton;
                                        var45_145 = 1;
                                        if (v36 != null && v36 == var45_145) {
                                            ((ColorValue)value).setShowPicker(((ColorValue)value).getShowPicker() == false);
                                        }
                                        this.clickSound();
                                        return true;
                                    }
                                }
                                startText = ((ColorValue)value).getName() + ": ";
                                var45_143 = "#%08X";
                                var46_147 = new Object[]{currentColor.getRGB()};
                                Intrinsics.checkNotNullExpressionValue(String.format(var45_143, Arrays.copyOf(var46_147, var46_147.length)), "format(...)");
                                combinedText = startText + valueText;
                                combinedWidth = opacityEndX - colorPickerStartX;
                                optimalWidth = Math.max(Fonts.INSTANCE.getFontProductSans40().getStringWidth(combinedText), combinedWidth);
                                moduleElement.setSettingsWidth(optimalWidth + spacing * 4);
                                valueX = startX + Fonts.INSTANCE.getFontProductSans40().getStringWidth(startText);
                                valueWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(valueText);
                                v37 = mouseButton;
                                var50_151 = 1;
                                if (v37 != null && v37 == var50_151) {
                                    v38 = valueX <= mouseX ? mouseX <= valueX + valueWidth : false;
                                    if (v38) {
                                        var50_152 = textY - (float)2;
                                        var51_154 = textY + (float)Fonts.INSTANCE.getFontProductSans40().getHeight() - 3.0f;
                                        var52_156 = mouseY;
                                        v39 = var50_152 <= var52_156 ? var52_156 <= var51_154 : false;
                                        if (v39) {
                                            ((ColorValue)value).setShowOptions(((ColorValue)value).getShowOptions() == false);
                                            if (!((ColorValue)value).getShowOptions()) {
                                                this.resetChosenText(value);
                                            }
                                        }
                                    }
                                }
                                if (!(var52_157 = (var51_153 = (Iterable)this.getRgbaLabels()).iterator()).hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                it = (String)var52_157.next();
                                $i$a$-maxOf-SlowlyStyle$drawModuleElementAndClick$widestLabel$1 = false;
                                it = Fonts.INSTANCE.getFontProductSans40().getStringWidth(it);
                                while (var52_157.hasNext()) {
                                    it = (String)var52_157.next();
                                    $i$a$-maxOf-SlowlyStyle$drawModuleElementAndClick$widestLabel$1 = false;
                                    it = Fonts.INSTANCE.getFontProductSans40().getStringWidth(it);
                                    if (it >= it) continue;
                                    it = it;
                                }
                                widestLabel = it;
                                highlightCursor = null;
                                highlightCursor = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawModuleElementAndClick$lambda$8(), ()Lkotlin/Unit;)();
                                var52_157 = this.getChosenText();
                                if (var52_157 != null) {
                                    it = it;
                                    $i$a$-let-SlowlyStyle$drawModuleElementAndClick$5 = false;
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
                                    if ((var62_184 = index$iv++) < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    var63_186 = (String)item$iv;
                                    index = var62_184;
                                    $i$a$-forEachIndexed-SlowlyStyle$drawModuleElementAndClick$6 = false;
                                    rgbaValueText = String.valueOf(((Number)rgbaValues.get(index)).intValue());
                                    colorX = textX + (float)widestLabel + (float)4;
                                    yPosition = rgbaYStart + (float)(index * Fonts.INSTANCE.getFontProductSans40().getHeight());
                                    v47 = SlowlyStyle.INSTANCE.getChosenText();
                                    if (!Intrinsics.areEqual(v47 != null ? v47.getValue() : null, value) || ((ColorValue)value).getRgbaIndex() != index) ** GOTO lbl-1000
                                    v48 = SlowlyStyle.INSTANCE.getChosenText();
                                    var69_198 = v48 != null ? v48.getString() : null;
                                    if (var69_198 == null || var69_198.length() == 0) {
                                        v49 = true;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        v49 = false;
                                    }
                                    isEmpty = v49;
                                    extraSpacing = isEmpty != false ? maxWidth + 4 : 0;
                                    finalX = colorX + (float)extraSpacing;
                                    defaultText = isEmpty != false ? "(" + rgbaValueText + ")" : rgbaValueText;
                                    Fonts.INSTANCE.getFontProductSans40().drawString((String)label, textX, yPosition, Color.WHITE.getRGB());
                                    Fonts.INSTANCE.getFontProductSans40().drawString((String)defaultText, finalX, yPosition, Color.LIGHT_GRAY.getRGB());
                                    v50 = mouseButton;
                                    var73_202 = false;
                                    if (v50 == null || v50 != 0) continue;
                                    var73_203 = finalX + (float)maxWidth;
                                    var74_205 = mouseX;
                                    v51 = finalX <= var74_205 ? var74_205 <= var73_203 : false;
                                    if (v51) {
                                        var73_203 = yPosition - (float)2;
                                        var74_205 = yPosition + (float)6;
                                        var75_206 = mouseY;
                                        v52 = var73_203 <= var75_206 ? var75_206 <= var74_205 : false;
                                        if (v52) {
                                            SlowlyStyle.INSTANCE.setChosenText(EditableText.Companion.forRGBA((ColorValue)value, index));
                                            v53 = Unit.INSTANCE;
                                            continue;
                                        }
                                    }
                                    var73_204 = noClickAmount;
                                    noClickAmount = var73_204 + 1;
                                    v53 = var73_204;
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
                            var62_184 = opacityStartX - 1;
                            v61 = mouseX <= opacityEndX + 1 ? var62_184 <= mouseX : false;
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
                                var64_190 = false;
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
                    $i$a$-let-SlowlyStyle$drawModuleElementAndClick$13 = false;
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
                defaultColor = shouldPushToRight != false ? Color.LIGHT_GRAY : Color.WHITE;
                originalX = textX - 1;
                if (shouldPushToRight) {
                    valueText = "(" + (String)valueText + ")";
                    valueWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth((String)valueText);
                    moduleElement.setSettingsWidth(combinedWidth + valueWidth + 16);
                    v78 = Fonts.INSTANCE.getFontProductSans40();
                    v79 = this.getChosenText();
                    Intrinsics.checkNotNull(v79);
                    v78.drawString(v79.getString(), textX, textY, Color.WHITE.getRGB());
                    textX += valueWidth + 4;
                }
                Fonts.INSTANCE.getFontProductSans40().drawString((String)valueText, textX, textY, defaultColor.getRGB());
                highlightCursor.invoke(originalX);
                yPos += 12;
            }
            moduleElement.adjustWidth();
            moduleElement.setSettingsHeight(yPos - moduleElement.getY() - 6);
            if (mouseButton != null) {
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

