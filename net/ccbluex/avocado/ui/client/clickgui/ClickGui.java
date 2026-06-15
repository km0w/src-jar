/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.render.ClickGUI;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.clickgui.Panel;
import net.ccbluex.avocado.ui.client.clickgui.elements.ButtonElement;
import net.ccbluex.avocado.ui.client.clickgui.elements.Element;
import net.ccbluex.avocado.ui.client.clickgui.elements.ModuleElement;
import net.ccbluex.avocado.ui.client.clickgui.style.Style;
import net.ccbluex.avocado.ui.client.clickgui.style.styles.AvocadoStyle;
import net.ccbluex.avocado.ui.client.clickgui.style.styles.BlackStyle;
import net.ccbluex.avocado.ui.client.clickgui.style.styles.SlowlyStyle;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.ui.EditableText;
import net.ccbluex.avocado.utils.ui.GuiExtensionsKt;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\f\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001d\u001a\u00020\u001eJ*\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0002J \u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u0013H\u0002J \u0010+\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0013H\u0016J \u0010-\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H\u0016J\b\u0010/\u001a\u00020\u001eH\u0016J\u0018\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0013H\u0014J\b\u00104\u001a\u00020\u001eH\u0016J\b\u00105\u001a\u00020\u001eH\u0016J\u001a\u00106\u001a\u00020\u0013*\u00020\u00132\u0006\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u0013J\b\u00109\u001a\u00020\u001cH\u0016R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b\u0018\u0010\u0016R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006:"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/ClickGui;", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "()V", "panels", "Ljava/util/LinkedHashSet;", "Lnet/ccbluex/avocado/ui/client/clickgui/Panel;", "Lkotlin/collections/LinkedHashSet;", "getPanels", "()Ljava/util/LinkedHashSet;", "hudIcon", "Lnet/minecraft/util/ResourceLocation;", "style", "Lnet/ccbluex/avocado/ui/client/clickgui/style/Style;", "getStyle", "()Lnet/ccbluex/avocado/ui/client/clickgui/style/Style;", "setStyle", "(Lnet/ccbluex/avocado/ui/client/clickgui/style/Style;)V", "value", "", "mouseX", "setMouseX", "(I)V", "mouseY", "setMouseY", "autoScrollY", "Ljava/lang/Integer;", "ignoreClosing", "", "setDefault", "", "setupTargetsPanel", "xPos", "yPos", "width", "height", "drawScreen", "x", "y", "partialTicks", "", "handleScroll", "wheel", "mouseClicked", "mouseButton", "mouseReleased", "button", "updateScreen", "keyTyped", "typedChar", "", "keyCode", "onGuiClosed", "initGui", "clamp", "min", "max", "doesGuiPauseGame", "Avocado"})
@SourceDebugExtension(value={"SMAP\nClickGui.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClickGui.kt\nnet/ccbluex/avocado/ui/client/clickgui/ClickGui\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 GuiExtensions.kt\nnet/ccbluex/avocado/utils/ui/EditableText\n*L\n1#1,272:1\n1557#2:273\n1628#2,3:274\n1872#2,3:284\n47#3,3:277\n51#3,3:281\n1#4:280\n130#5,38:287\n*S KotlinDebug\n*F\n+ 1 ClickGui.kt\nnet/ccbluex/avocado/ui/client/clickgui/ClickGui\n*L\n73#1:273\n73#1:274,3\n191#1:284,3\n104#1:277,3\n104#1:281,3\n253#1:287,38\n*E\n"})
public final class ClickGui
extends GuiScreen {
    @NotNull
    public static final ClickGui INSTANCE = new ClickGui();
    @NotNull
    private static final LinkedHashSet<Panel> panels = new LinkedHashSet();
    @NotNull
    private static final ResourceLocation hudIcon;
    @NotNull
    private static Style style;
    private static int mouseX;
    private static int mouseY;
    @Nullable
    private static Integer autoScrollY;
    private static boolean ignoreClosing;

    private ClickGui() {
    }

    @NotNull
    public final LinkedHashSet<Panel> getPanels() {
        return panels;
    }

    @NotNull
    public final Style getStyle() {
        return style;
    }

    public final void setStyle(@NotNull Style style) {
        Intrinsics.checkNotNullParameter(style, "<set-?>");
        ClickGui.style = style;
    }

    private final void setMouseX(int value) {
        mouseX = RangesKt.coerceAtLeast(value, 0);
    }

    private final void setMouseY(int value) {
        mouseY = RangesKt.coerceAtLeast(value, 0);
    }

    /*
     * WARNING - void declaration
     */
    public final void setDefault() {
        panels.clear();
        int width = 100;
        int height = 18;
        int yPos = 5;
        for (Category category : Category.getEntries()) {
            Collection<ModuleElement> collection;
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            Collection collection2 = panels;
            Iterable iterable = Avocado.INSTANCE.getModuleManager().get(category);
            boolean bl = false;
            int n = height;
            int n2 = width;
            int n3 = yPos;
            int n4 = 100;
            String string = category.getDisplayName();
            boolean $i$f$map = false;
            void var9_9 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void p0;
                Module module = (Module)item$iv$iv;
                collection = destination$iv$iv;
                boolean $i$f$setDefault$stub_for_inlining = false;
                boolean bl2 = false;
                collection.add(new ModuleElement((Module)p0));
            }
            Collection<ModuleElement> collection3 = collection = (List)destination$iv$iv;
            boolean bl3 = bl;
            int n5 = n;
            int n6 = n2;
            int n7 = n3;
            int n8 = n4;
            String string2 = string;
            collection2.add(new Panel(string2, n8, n7, n6, n5, bl3, (List<? extends Element>)collection3));
            yPos += 20;
        }
        ((Collection)panels).add(this.setupTargetsPanel(100, yPos += 20, width, height));
    }

    private final Panel setupTargetsPanel(int xPos, int yPos, int width, int height) {
        ButtonElement[] buttonElementArray = new ButtonElement[]{new ButtonElement("Players", ClickGui::setupTargetsPanel$lambda$0, ClickGui::setupTargetsPanel$lambda$1), new ButtonElement("Mobs", ClickGui::setupTargetsPanel$lambda$2, ClickGui::setupTargetsPanel$lambda$3), new ButtonElement("Animals", ClickGui::setupTargetsPanel$lambda$4, ClickGui::setupTargetsPanel$lambda$5), new ButtonElement("Invisible", ClickGui::setupTargetsPanel$lambda$6, ClickGui::setupTargetsPanel$lambda$7), new ButtonElement("Dead", ClickGui::setupTargetsPanel$lambda$8, ClickGui::setupTargetsPanel$lambda$9)};
        return new Panel("Targets", xPos, yPos, width, height, false, CollectionsKt.listOf(buttonElementArray));
    }

    static /* synthetic */ Panel setupTargetsPanel$default(ClickGui clickGui, int n, int n2, int n3, int n4, int n5, Object object) {
        if ((n5 & 1) != 0) {
            n = 100;
        }
        return clickGui.setupTargetsPanel(n, n2, n3, n4);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void drawScreen(int x, int y, float partialTicks) {
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            Panel panel;
            boolean bl = false;
            INSTANCE.setMouseX(MathKt.roundToInt((float)x / ClickGUI.INSTANCE.getScale()));
            INSTANCE.setMouseY(MathKt.roundToInt((float)y / ClickGUI.INSTANCE.getScale()));
            INSTANCE.drawDefaultBackground();
            RenderUtils.drawImage$default(RenderUtils.INSTANCE, hudIcon, 9, ClickGui.INSTANCE.height - 41, 32, 32, null, 0.0f, 96, null);
            double scale = ClickGUI.INSTANCE.getScale();
            GL11.glScaled(scale, scale, scale);
            Iterator iterator2 = panels.iterator();
            Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
            Iterator<Object> iterator3 = iterator2;
            while (iterator3.hasNext()) {
                Object e2 = iterator3.next();
                Intrinsics.checkNotNullExpressionValue(e2, "next(...)");
                panel = (Panel)e2;
                panel.updateFade(RenderUtils.INSTANCE.getDeltaTime());
                Panel.drawScreenAndClick$default(panel, mouseX, mouseY, null, 4, null);
            }
            iterator3 = CollectionsKt.reversed((Iterable)panels).iterator();
            block4: while (iterator3.hasNext() && !(panel = (Panel)iterator3.next()).isHovered(mouseX, mouseY)) {
                for (Element element : panel.getElements()) {
                    if (!(element instanceof ButtonElement) || !element.isVisible() || !(!StringsKt.isBlank(((ButtonElement)element).getHoverText())) || !element.isHovered(mouseX, mouseY) || element.getY() > panel.getY() + panel.getFade()) continue;
                    style.drawHoverText(mouseX, mouseY, ((ButtonElement)element).getHoverText());
                    break block4;
                }
            }
            if (Mouse.hasWheel()) {
                int wheel;
                Integer n = autoScrollY;
                if (n != null) {
                    int it = ((Number)n).intValue();
                    boolean bl2 = false;
                    v3 = it - y;
                } else {
                    v3 = wheel = Mouse.getDWheel();
                }
                if (wheel != 0) {
                    boolean handledScroll = false;
                    for (Panel panel2 : CollectionsKt.reversed((Iterable)panels)) {
                        if (!panel2.handleScroll(mouseX, mouseY, wheel)) continue;
                        handledScroll = true;
                        break;
                    }
                    if (!handledScroll) {
                        INSTANCE.handleScroll(wheel);
                    }
                }
            }
            GlStateManager.disableLighting();
            RenderHelper.disableStandardItemLighting();
            GL11.glScaled(1.0, 1.0, 1.0);
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private final void handleScroll(int wheel) {
        block3: {
            block2: {
                if (!Keyboard.isKeyDown(29)) break block2;
                ClickGUI.INSTANCE.setScale(ClickGUI.INSTANCE.getScale() + (float)wheel * 1.0E-4f);
                Iterator iterator2 = panels.iterator();
                Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
                Iterator iterator3 = iterator2;
                while (iterator3.hasNext()) {
                    Object e2 = iterator3.next();
                    Intrinsics.checkNotNullExpressionValue(e2, "next(...)");
                    Panel panel = (Panel)e2;
                    panel.setX(Panel.parseX$default(panel, 0, 1, null));
                    panel.setY(Panel.parseY$default(panel, 0, 1, null));
                }
                break block3;
            }
            if (!ClickGUI.INSTANCE.getScrolls()) break block3;
            Iterator iterator4 = panels.iterator();
            Intrinsics.checkNotNullExpressionValue(iterator4, "iterator(...)");
            Iterator iterator5 = iterator4;
            while (iterator5.hasNext()) {
                Object e3 = iterator5.next();
                Intrinsics.checkNotNullExpressionValue(e3, "next(...)");
                Panel panel = (Panel)e3;
                panel.setY(panel.parseY(panel.getY() + wheel / 10));
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void mouseClicked(int x, int y, int mouseButton) {
        if (mouseButton == 0) {
            boolean bl = 5 <= x ? x < 51 : false;
            if (bl) {
                int n = this.height - 50;
                boolean bl2 = y <= this.height - 5 ? n <= y : false;
                if (bl2) {
                    this.mc.displayGuiScreen(new GuiHudDesigner());
                    return;
                }
            }
        }
        if (mouseButton == 2) {
            autoScrollY = y;
        }
        this.setMouseX(MathKt.roundToInt((float)x / ClickGUI.INSTANCE.getScale()));
        this.setMouseY(MathKt.roundToInt((float)y / ClickGUI.INSTANCE.getScale()));
        Iterable $this$forEachIndexed$iv = CollectionsKt.reversed((Iterable)panels);
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            void panel;
            int n;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Panel panel2 = (Panel)item$iv;
            int index = n;
            boolean bl = false;
            if (panel.mouseClicked(mouseX, mouseY, mouseButton)) {
                return;
            }
            panel.setDrag(false);
            if (mouseButton != 0 || !panel.isHovered(mouseX, mouseY)) continue;
            panel.setX2(panel.getX() - mouseX);
            panel.setY2(panel.getY() - mouseY);
            panel.setDrag(true);
            panels.remove(panel);
            ((Collection)panels).add(panel);
            return;
        }
    }

    @Override
    public void mouseReleased(int x, int y, int button) {
        this.setMouseX(MathKt.roundToInt((float)x / ClickGUI.INSTANCE.getScale()));
        this.setMouseY(MathKt.roundToInt((float)y / ClickGUI.INSTANCE.getScale()));
        if (button == 2) {
            autoScrollY = null;
        }
        Iterator iterator2 = panels.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator iterator3 = iterator2;
        while (iterator3.hasNext()) {
            Object e2 = iterator3.next();
            Intrinsics.checkNotNullExpressionValue(e2, "next(...)");
            Panel panel = (Panel)e2;
            panel.mouseReleased(mouseX, mouseY, button);
        }
    }

    @Override
    public void updateScreen() {
        if (style instanceof SlowlyStyle || style instanceof BlackStyle) {
            Iterator iterator2 = panels.iterator();
            Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
            Iterator iterator3 = iterator2;
            while (iterator3.hasNext()) {
                Object e2 = iterator3.next();
                Intrinsics.checkNotNullExpressionValue(e2, "next(...)");
                Panel panel = (Panel)e2;
                for (Element element : panel.getElements()) {
                    ButtonElement buttonElement;
                    if (element instanceof ButtonElement) {
                        buttonElement = (ButtonElement)element;
                        buttonElement.setHoverTime(buttonElement.getHoverTime() + (element.isHovered(mouseX, mouseY) ? 1 : -1));
                    }
                    if (!(element instanceof ModuleElement)) continue;
                    buttonElement = (ModuleElement)element;
                    ((ModuleElement)buttonElement).setSlowlyFade(((ModuleElement)buttonElement).getSlowlyFade() + (((ModuleElement)element).getModule().getState() ? 20 : -20));
                }
            }
        }
        super.updateScreen();
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        Integer[] integerArray = new Integer[]{ClickGUI.INSTANCE.getKeyBind(), 1};
        if (ArraysKt.contains(integerArray, Integer.valueOf(keyCode))) {
            if (style.getChosenText() != null) {
                style.setChosenText(null);
                return;
            }
            if (keyCode != 1) {
                if (ignoreClosing) {
                    ignoreClosing = false;
                } else {
                    this.mc.displayGuiScreen(null);
                }
                return;
            }
        }
        EditableText editableText = style.getChosenText();
        if (editableText != null) {
            EditableText this_$iv = editableText;
            boolean $i$f$processInput = false;
            if (keyCode == 14) {
                this_$iv.deleteAtCursor(1);
            } else {
                int[] nArray = new int[]{203, 205};
                if (ArraysKt.contains(nArray, keyCode)) {
                    this_$iv.moveCursorBy(keyCode == 203 ? -1 : 1);
                } else {
                    nArray = new int[]{208, 200};
                    if (ArraysKt.contains(nArray, keyCode)) {
                        int it = keyCode == 208 ? 1 : -1;
                        boolean bl = false;
                        style.moveRGBAIndexBy(it);
                    } else if (keyCode == 46 && GuiExtensionsKt.isCtrlPressed() && this_$iv.selectionActive()) {
                        Integer n = this_$iv.getSelectionStart();
                        Intrinsics.checkNotNull(n);
                        int n2 = n;
                        Integer n3 = this_$iv.getSelectionEnd();
                        Intrinsics.checkNotNull(n3);
                        int start$iv = Math.min(n2, n3);
                        Integer n4 = this_$iv.getSelectionStart();
                        Intrinsics.checkNotNull(n4);
                        int n5 = n4;
                        Integer n6 = this_$iv.getSelectionEnd();
                        Intrinsics.checkNotNull(n6);
                        int end$iv = Math.max(n5, n6);
                        String string = this_$iv.getString().substring(start$iv, end$iv);
                        Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                        GuiScreen.setClipboardString(string);
                    } else if (keyCode == 47 && GuiExtensionsKt.isCtrlPressed()) {
                        String string = GuiScreen.getClipboardString();
                        if (string != null) {
                            String pastedText$iv = string;
                            boolean bl = false;
                            this_$iv.insertAtCursor(pastedText$iv);
                        }
                    } else if (keyCode == 30 && GuiExtensionsKt.isCtrlPressed()) {
                        this_$iv.selectAll();
                    } else if (GuiExtensionsKt.isValidInput(typedChar, this_$iv)) {
                        this_$iv.insertAtCursor(String.valueOf(typedChar));
                    }
                }
            }
            this_$iv.updateText(this_$iv.getString());
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public void onGuiClosed() {
        autoScrollY = null;
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getClickGuiConfig(), false, 2, null);
        Keyboard.enableRepeatEvents(false);
        Iterator iterator2 = panels.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator iterator3 = iterator2;
        while (iterator3.hasNext()) {
            Object e2 = iterator3.next();
            Intrinsics.checkNotNullExpressionValue(e2, "next(...)");
            Panel panel = (Panel)e2;
            panel.setFade(0);
        }
    }

    @Override
    public void initGui() {
        ignoreClosing = true;
    }

    public final int clamp(int $this$clamp, int min, int max) {
        return RangesKt.coerceIn($this$clamp, min, RangesKt.coerceAtLeast(max, 0));
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static final int setupTargetsPanel$lambda$0() {
        return EntityUtils.Targets.INSTANCE.getPlayer() ? ClickGUI.INSTANCE.getGuiColor() : Integer.MAX_VALUE;
    }

    private static final Unit setupTargetsPanel$lambda$1() {
        EntityUtils.Targets.INSTANCE.setPlayer(!EntityUtils.Targets.INSTANCE.getPlayer());
        return Unit.INSTANCE;
    }

    private static final int setupTargetsPanel$lambda$2() {
        return EntityUtils.Targets.INSTANCE.getMob() ? ClickGUI.INSTANCE.getGuiColor() : Integer.MAX_VALUE;
    }

    private static final Unit setupTargetsPanel$lambda$3() {
        EntityUtils.Targets.INSTANCE.setMob(!EntityUtils.Targets.INSTANCE.getMob());
        return Unit.INSTANCE;
    }

    private static final int setupTargetsPanel$lambda$4() {
        return EntityUtils.Targets.INSTANCE.getAnimal() ? ClickGUI.INSTANCE.getGuiColor() : Integer.MAX_VALUE;
    }

    private static final Unit setupTargetsPanel$lambda$5() {
        EntityUtils.Targets.INSTANCE.setAnimal(!EntityUtils.Targets.INSTANCE.getAnimal());
        return Unit.INSTANCE;
    }

    private static final int setupTargetsPanel$lambda$6() {
        return EntityUtils.Targets.INSTANCE.getInvisible() ? ClickGUI.INSTANCE.getGuiColor() : Integer.MAX_VALUE;
    }

    private static final Unit setupTargetsPanel$lambda$7() {
        EntityUtils.Targets.INSTANCE.setInvisible(!EntityUtils.Targets.INSTANCE.getInvisible());
        return Unit.INSTANCE;
    }

    private static final int setupTargetsPanel$lambda$8() {
        return EntityUtils.Targets.INSTANCE.getDead() ? ClickGUI.INSTANCE.getGuiColor() : Integer.MAX_VALUE;
    }

    private static final Unit setupTargetsPanel$lambda$9() {
        EntityUtils.Targets.INSTANCE.setDead(!EntityUtils.Targets.INSTANCE.getDead());
        return Unit.INSTANCE;
    }

    static {
        String string = "Avocado".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        hudIcon = new ResourceLocation(string + "/custom_hud_icon.png");
        style = AvocadoStyle.INSTANCE;
    }
}

