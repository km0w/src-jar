/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.augustus;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.ModuleManager;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AbstractAugustusValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusBoolValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusFloatRangeValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusFloatValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusIntRangeValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusIntValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusListValueComponent;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u001a\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0(2\u0006\u0010,\u001a\u00020\"H\u0002J\b\u00101\u001a\u00020\u0014H\u0016J \u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\u0005H\u0016J(\u00106\u001a\u00020\u00142\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u000209H\u0014J \u0010:\u001a\u00020\u00142\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u0010;\u001a\u00020\bH\u0014J \u0010<\u001a\u00020\u00142\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u0010=\u001a\u00020\bH\u0014J\b\u0010>\u001a\u00020\u0014H\u0016J\b\u0010?\u001a\u00020\u000fH\u0016J\u0018\u0010@\u001a\b\u0012\u0002\b\u0003\u0018\u00010)2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030AJ8\u0010B\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0005H\u0002J7\u0010G\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u00052\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001400H\u0082\bJ\f\u0010I\u001a\u00020\b*\u00020JH\u0002JZ\u0010K\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00052\b\b\u0002\u0010O\u001a\u00020\u0005H\u0002J\u0018\u0010P\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b \u0010!R\"\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\"@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b$\u0010%R>\u0010&\u001a2\u0012\u0004\u0012\u00020\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0(0'j\u0018\u0012\u0004\u0012\u00020\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0(`*X\u0082\u0004\u00a2\u0006\u0002\n\u0000R2\u0010-\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020/\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f00\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0014000.0(X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006S"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/augustus/AugustusClickGUI;", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "()V", "clickGuiStartX", "", "clickGuiStartY", "clickGuiWidth", "", "clickGuiHeight", "moduleScroll", "moduleScrollTarget", "valueScroll", "valueScrollTarget", "isHoverOnSlide", "", "isDragging", "dragOffsetX", "dragOffsetY", "resetInteractionState", "", "hudIcon", "Lnet/minecraft/util/ResourceLocation;", "fontSmall", "Lnet/ccbluex/avocado/ui/font/GameFontRenderer;", "getFontSmall", "()Lnet/ccbluex/avocado/ui/font/GameFontRenderer;", "fontLarge", "getFontLarge", "value", "Lnet/ccbluex/avocado/features/module/Category;", "currentCategory", "setCurrentCategory", "(Lnet/ccbluex/avocado/features/module/Category;)V", "Lnet/ccbluex/avocado/features/module/Module;", "currentModule", "setCurrentModule", "(Lnet/ccbluex/avocado/features/module/Module;)V", "componentCache", "Ljava/util/HashMap;", "", "Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AbstractAugustusValueComponent;", "Lkotlin/collections/HashMap;", "getComponents", "module", "targetEntries", "Lkotlin/Triple;", "", "Lkotlin/Function0;", "initGui", "drawScreen", "mouseX", "mouseY", "partialTicks", "mouseClickMove", "clickedMouseButton", "timeSinceLastClick", "", "mouseClicked", "mouseButton", "mouseReleased", "state", "onGuiClosed", "doesGuiPauseGame", "getAugustusComponent", "Lnet/ccbluex/avocado/config/Value;", "isHover", "x", "y", "x2", "y2", "renderScissorBox", "block", "toArgb", "Ljava/awt/Color;", "handleWheelScroll", "wheel", "maxScroll", "currentTarget", "step", "smoothScroll", "current", "target", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAugustusClickGUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AugustusClickGUI.kt\nnet/ccbluex/avocado/ui/client/clickgui/augustus/AugustusClickGUI\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n403#1,5:456\n403#1,5:461\n403#1,3:466\n406#1,2:472\n1863#2,2:434\n1611#2,9:439\n1863#2:448\n1864#2:450\n1620#2:451\n774#2:469\n865#2,2:470\n774#2:474\n865#2,2:475\n774#2:477\n865#2,2:478\n1863#2,2:481\n381#3,3:436\n384#3,4:452\n1#4:449\n1#4:480\n*S KotlinDebug\n*F\n+ 1 AugustusClickGUI.kt\nnet/ccbluex/avocado/ui/client/clickgui/augustus/AugustusClickGUI\n*L\n154#1:456,5\n216#1:461,5\n233#1:466,3\n233#1:472,2\n49#1:434,2\n79#1:439,9\n79#1:448\n79#1:450\n79#1:451\n235#1:469\n235#1:470,2\n272#1:474\n272#1:475,2\n366#1:477\n366#1:478,2\n379#1:481,2\n78#1:436,3\n78#1:452,4\n79#1:449\n*E\n"})
public final class AugustusClickGUI
extends GuiScreen {
    @NotNull
    public static final AugustusClickGUI INSTANCE = new AugustusClickGUI();
    private static float clickGuiStartX = 50.0f;
    private static float clickGuiStartY = 20.0f;
    private static final int clickGuiWidth = 600;
    private static final int clickGuiHeight = 350;
    private static float moduleScroll;
    private static float moduleScrollTarget;
    private static float valueScroll;
    private static float valueScrollTarget;
    private static boolean isHoverOnSlide;
    private static boolean isDragging;
    private static float dragOffsetX;
    private static float dragOffsetY;
    @NotNull
    private static final ResourceLocation hudIcon;
    @Nullable
    private static Category currentCategory;
    @Nullable
    private static Module currentModule;
    @NotNull
    private static final HashMap<Module, List<AbstractAugustusValueComponent<?>>> componentCache;
    @NotNull
    private static final List<Triple<String, Function0<Boolean>, Function0<Unit>>> targetEntries;

    private AugustusClickGUI() {
    }

    private final void resetInteractionState() {
        isDragging = false;
        dragOffsetX = 0.0f;
        dragOffsetY = 0.0f;
        isHoverOnSlide = false;
        Collection<List<AbstractAugustusValueComponent<?>>> collection = componentCache.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        Iterable $this$forEach$iv = CollectionsKt.flatten((Iterable)collection);
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            AbstractAugustusValueComponent component = (AbstractAugustusValueComponent)element$iv;
            boolean bl = false;
            component.mouseReleased(0, 0, 0);
        }
    }

    private final GameFontRenderer getFontSmall() {
        return Fonts.INSTANCE.getFontRegular40();
    }

    private final GameFontRenderer getFontLarge() {
        return Fonts.INSTANCE.getFontAugustus64();
    }

    private final void setCurrentCategory(Category value) {
        currentCategory = value;
        moduleScroll = 0.0f;
        moduleScrollTarget = 0.0f;
        valueScroll = 0.0f;
        valueScrollTarget = 0.0f;
        this.setCurrentModule(null);
    }

    private final void setCurrentModule(Module value) {
        currentModule = value;
        valueScroll = 0.0f;
        valueScrollTarget = 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    private final List<AbstractAugustusValueComponent<?>> getComponents(Module module) {
        Object object;
        Map $this$getOrPut$iv = componentCache;
        boolean $i$f$getOrPut = false;
        Object value$iv = $this$getOrPut$iv.get(module);
        if (value$iv == null) {
            void $this$mapNotNullTo$iv$iv;
            boolean bl = false;
            Iterable $this$mapNotNull$iv = module.getValues();
            boolean $i$f$mapNotNull = false;
            Iterable iterable = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator2 = $this$forEach$iv$iv$iv.iterator();
            while (iterator2.hasNext()) {
                AbstractAugustusValueComponent<?> it$iv$iv;
                Object element$iv$iv$iv;
                Object element$iv$iv = element$iv$iv$iv = iterator2.next();
                boolean bl2 = false;
                Value it = (Value)element$iv$iv;
                boolean bl3 = false;
                if (INSTANCE.getAugustusComponent(it) == null) continue;
                boolean bl4 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            List answer$iv = (List)destination$iv$iv;
            $this$getOrPut$iv.put(module, answer$iv);
            object = answer$iv;
        } else {
            object = value$iv;
        }
        return (List)object;
    }

    @Override
    public void initGui() {
        this.resetInteractionState();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        if (isDragging) {
            clickGuiStartX = (float)mouseX - dragOffsetX;
            clickGuiStartY = (float)mouseY - dragOffsetY;
        }
        float endX = clickGuiStartX + (float)clickGuiWidth;
        float endY = clickGuiStartY + (float)clickGuiHeight;
        int titleHeight = this.getFontLarge().getFontHeight() + 10;
        RenderUtils.drawImage$default(RenderUtils.INSTANCE, hudIcon, 9, this.height - 41, 32, 32, null, 0.0f, 96, null);
        RenderUtils.drawRoundedRect3$default(RenderUtils.INSTANCE, clickGuiStartX, clickGuiStartY, endX, endY, this.toArgb(new Color(25, 25, 25, 180)), 5.0f, null, 64, null);
        RenderUtils.INSTANCE.drawRoundedRect3(clickGuiStartX, clickGuiStartY, endX, clickGuiStartY + (float)titleHeight, this.toArgb(new Color(20, 20, 20)), 5.0f, RenderUtils.RoundedCorners.TOP_ONLY);
        this.getFontLarge().drawString("CLICKGUI", clickGuiStartX + (float)5, clickGuiStartY + (float)5, new Color(200, 200, 200).getRGB());
        float categoryPanelPosY = clickGuiStartY + (float)titleHeight + (float)10;
        float categoryPanelPosX = clickGuiStartX + (float)130;
        float categoryPanelPosEndY = categoryPanelPosY + (float)this.getFontSmall().getFontHeight() + 1.0f;
        float categoryPos = 0.0f;
        for (Category category : Category.values()) {
            int sw = this.getFontSmall().getStringWidth(category.getDisplayName());
            float startPos = categoryPanelPosX + categoryPos;
            this.getFontSmall().drawString(category.getDisplayName(), startPos, categoryPanelPosY, new Color(200, 200, 200).getRGB());
            if (currentCategory == category) {
                RenderUtils.INSTANCE.drawRect(startPos, categoryPanelPosEndY, startPos + (float)sw, categoryPanelPosEndY + 1.0f, new Color(200, 200, 200));
            }
            categoryPos += (float)sw + 15.0f;
        }
        String targetsLabel = "Targets";
        int tsw = this.getFontSmall().getStringWidth(targetsLabel);
        float targetsStartPos = categoryPanelPosX + categoryPos;
        this.getFontSmall().drawString(targetsLabel, targetsStartPos, categoryPanelPosY, new Color(200, 200, 200).getRGB());
        if (currentCategory == null) {
            RenderUtils.INSTANCE.drawRect(targetsStartPos, categoryPanelPosEndY, targetsStartPos + (float)tsw, categoryPanelPosEndY + 1.0f, new Color(200, 200, 200));
        }
        RenderUtils.INSTANCE.drawRect(clickGuiStartX + (float)110, categoryPanelPosEndY + (float)8, endX, categoryPanelPosEndY + (float)10, new Color(20, 20, 20));
        float modulePanelStartY = clickGuiStartY + (float)titleHeight + (float)5;
        int wheel = Mouse.getDWheel();
        if (currentCategory == null) {
            void x$iv;
            RenderUtils.INSTANCE.drawRect(clickGuiStartX + (float)108, clickGuiStartY + (float)titleHeight, clickGuiStartX + (float)110, endY, new Color(20, 20, 20));
            this.getFontSmall().drawString("Targets", clickGuiStartX + (float)10, modulePanelStartY + (float)5, new Color(200, 200, 200).getRGB());
            this.getFontLarge().drawString("Targets", clickGuiStartX + (float)115, categoryPanelPosEndY + (float)16, new Color(200, 200, 200).getRGB());
            float valueStartY = categoryPanelPosEndY + (float)this.getFontLarge().getFontHeight() + (float)23;
            isHoverOnSlide = false;
            AugustusClickGUI augustusClickGUI = this;
            float f = clickGuiStartX + (float)112;
            float y2$iv = endY - (float)6;
            boolean $i$f$renderScissorBox = false;
            GL11.glEnable(3089);
            RenderUtils.INSTANCE.makeScissorBox((float)x$iv, valueStartY, endX, y2$iv);
            boolean bl = false;
            float offsetY = 0.0f;
            float itemHeight = (float)INSTANCE.getFontSmall().getFontHeight() + 10.0f;
            float valueMaxScroll = -RangesKt.coerceAtLeast((float)targetEntries.size() * itemHeight - endY + valueStartY + (float)6, 0.0f);
            valueScroll = RangesKt.coerceIn(valueScroll, valueMaxScroll, 0.0f);
            valueScrollTarget = RangesKt.coerceIn(valueScrollTarget, valueMaxScroll, 0.0f);
            valueScrollTarget = INSTANCE.handleWheelScroll(wheel, mouseX, mouseY, clickGuiStartX + (float)115, valueStartY, endX, endY, valueMaxScroll, valueScrollTarget, 30.0f);
            valueScroll = INSTANCE.smoothScroll(valueScroll, valueScrollTarget);
            for (Triple<String, Function0<Boolean>, Function0<Unit>> triple : targetEntries) {
                String label = triple.component1();
                Function0<Boolean> stateGetter = triple.component2();
                float y = valueStartY + valueScroll + offsetY;
                boolean active = stateGetter.invoke();
                Color bg = active ? new Color(252, 186, 3, 180) : new Color(35, 35, 35, 180);
                Color fg = active ? new Color(255, 255, 255) : new Color(180, 180, 180);
                RenderUtils.drawRoundedRect3$default(RenderUtils.INSTANCE, clickGuiStartX + (float)115, y, endX - (float)12, y + itemHeight, INSTANCE.toArgb(bg), 4.0f, null, 64, null);
                INSTANCE.getFontSmall().drawString(label, clickGuiStartX + (float)123, y + (float)4, fg.getRGB());
                String stateText = active ? "ON" : "OFF";
                int stateWidth = INSTANCE.getFontSmall().getStringWidth(stateText);
                INSTANCE.getFontSmall().drawString(stateText, endX - (float)20 - (float)stateWidth, y + (float)4, fg.getRGB());
                offsetY += itemHeight + 5.0f;
            }
            GL11.glDisable(3089);
        } else {
            void $this$filterTo$iv$iv;
            void x$iv;
            void x2$iv22;
            void x$iv2;
            ModuleManager moduleManager = Avocado.INSTANCE.getModuleManager();
            Category category = currentCategory;
            Intrinsics.checkNotNull((Object)category);
            List<Module> filteredModules = moduleManager.get(category);
            int moduleItemHeight = this.getFontSmall().getFontHeight() + 5;
            float moduleMaxScroll = -RangesKt.coerceAtLeast((float)(filteredModules.size() * moduleItemHeight) - endY + modulePanelStartY + (float)6, 0.0f);
            moduleScroll = RangesKt.coerceIn(moduleScroll, moduleMaxScroll, 0.0f);
            moduleScrollTarget = RangesKt.coerceIn(moduleScrollTarget, moduleMaxScroll, 0.0f);
            moduleScrollTarget = this.handleWheelScroll(wheel, mouseX, mouseY, clickGuiStartX, modulePanelStartY, clickGuiStartX + (float)108, endY, moduleMaxScroll, moduleScrollTarget, 14.0f);
            moduleScroll = this.smoothScroll(moduleScroll, moduleScrollTarget);
            AugustusClickGUI y2$iv = this;
            float $i$f$renderScissorBox = clickGuiStartX;
            float bl = clickGuiStartX + (float)108;
            float y2$iv2 = endY - (float)6;
            boolean $i$f$renderScissorBox2 = false;
            GL11.glEnable(3089);
            RenderUtils.INSTANCE.makeScissorBox((float)x$iv2, modulePanelStartY, (float)x2$iv22, y2$iv2);
            boolean bl2 = false;
            Iterator iterator2 = ((Iterable)filteredModules).iterator();
            int n = 0;
            while (iterator2.hasNext()) {
                int index = n++;
                Module module = (Module)iterator2.next();
                float msx = clickGuiStartX + (float)10;
                float msy = modulePanelStartY + (float)5 + moduleScroll + (float)(moduleItemHeight * index);
                Color colorState = module.getState() ? new Color(252, 186, 3) : new Color(200, 200, 200);
                INSTANCE.getFontSmall().drawString(module.getSpacedName(), msx, msy, colorState.getRGB());
            }
            GL11.glDisable(3089);
            RenderUtils.INSTANCE.drawRect(clickGuiStartX + (float)108, clickGuiStartY + (float)titleHeight, clickGuiStartX + (float)110, endY, new Color(20, 20, 20));
            Module module = currentModule;
            if (module == null) {
                return;
            }
            Module module2 = module;
            this.getFontLarge().drawString(module2.getSpacedName(), clickGuiStartX + (float)115, categoryPanelPosEndY + (float)16, new Color(200, 200, 200).getRGB());
            float valueStartY = categoryPanelPosEndY + (float)this.getFontLarge().getFontHeight() + (float)23;
            isHoverOnSlide = false;
            AugustusClickGUI x2$iv22 = this;
            y2$iv2 = clickGuiStartX + (float)112;
            float y2$iv3 = endY - (float)6;
            boolean $i$f$renderScissorBox3 = false;
            GL11.glEnable(3089);
            RenderUtils.INSTANCE.makeScissorBox((float)x$iv, valueStartY, endX, y2$iv3);
            boolean bl3 = false;
            float totalValueElementsY = 0.0f;
            Iterable $this$filter$iv = INSTANCE.getComponents(module2);
            boolean $i$f$filter = false;
            Iterable msx = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                AbstractAugustusValueComponent it = (AbstractAugustusValueComponent)element$iv$iv;
                boolean bl4 = false;
                if (!((Value)it.getValue()).shouldRender()) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List filteredComponents = (List)destination$iv$iv;
            for (AbstractAugustusValueComponent component : filteredComponents) {
                float valueY = valueStartY + valueScroll + (float)4 + totalValueElementsY;
                component.drawValueName(clickGuiStartX + (float)115, valueY);
                totalValueElementsY += component.drawValue(mouseX, mouseY, clickGuiStartX + (float)115, valueY, endX, endY - (float)6);
            }
            if (!isHoverOnSlide) {
                float valueMaxScroll = -RangesKt.coerceAtLeast(totalValueElementsY - endY + valueStartY + (float)6, 0.0f);
                valueScroll = RangesKt.coerceIn(valueScroll, valueMaxScroll, 0.0f);
                valueScrollTarget = RangesKt.coerceIn(valueScrollTarget, valueMaxScroll, 0.0f);
                valueScrollTarget = INSTANCE.handleWheelScroll(wheel, mouseX, mouseY, clickGuiStartX + (float)115, valueStartY, endX, endY, valueMaxScroll, valueScrollTarget, 30.0f);
            }
            valueScroll = INSTANCE.smoothScroll(valueScroll, valueScrollTarget);
            GL11.glDisable(3089);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        void $this$filterTo$iv$iv;
        if (currentCategory == null) {
            return;
        }
        float endX = clickGuiStartX + (float)clickGuiWidth;
        float endY = clickGuiStartY + (float)clickGuiHeight;
        int titleHeight = this.getFontLarge().getFontHeight() + 10;
        float categoryPanelPosY = clickGuiStartY + (float)titleHeight + (float)10;
        float categoryPanelPosEndY = categoryPanelPosY + (float)this.getFontSmall().getFontHeight() + 1.0f;
        Module module = currentModule;
        if (module == null) {
            return;
        }
        Module module2 = module;
        float valueStartY = categoryPanelPosEndY + (float)this.getFontLarge().getFontHeight() + (float)23;
        Iterable $this$filter$iv = this.getComponents(module2);
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            AbstractAugustusValueComponent it = (AbstractAugustusValueComponent)element$iv$iv;
            boolean bl = false;
            if (!((Value)it.getValue()).shouldRender()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List filteredComponents = (List)destination$iv$iv;
        float totalValueElementsY = 0.0f;
        for (AbstractAugustusValueComponent component : filteredComponents) {
            float valueY;
            float inc = component.mouseClickMove(mouseX, mouseY, clickGuiStartX + (float)115, valueY = valueStartY + valueScroll + (float)4 + totalValueElementsY, endX, endY - (float)6, clickedMouseButton, timeSinceLastClick);
            if (inc == 0.0f) {
                return;
            }
            totalValueElementsY += inc;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        void $this$filterTo$iv$iv;
        float tey;
        if (mouseButton == 0) {
            boolean bl = 5 <= mouseX ? mouseX < 51 : false;
            if (bl) {
                int n = this.height - 50;
                boolean bl2 = mouseY <= this.height - 5 ? n <= mouseY : false;
                if (bl2) {
                    this.resetInteractionState();
                    this.mc.displayGuiScreen(new GuiHudDesigner());
                    return;
                }
            }
        }
        float endX = clickGuiStartX + (float)clickGuiWidth;
        float endY = clickGuiStartY + (float)clickGuiHeight;
        int titleHeight = this.getFontLarge().getFontHeight() + 10;
        if (mouseButton == 0 && this.isHover(mouseX, mouseY, clickGuiStartX, clickGuiStartY, endX, clickGuiStartY + (float)titleHeight)) {
            isDragging = true;
            dragOffsetX = (float)mouseX - clickGuiStartX;
            dragOffsetY = (float)mouseY - clickGuiStartY;
            return;
        }
        float categoryPanelPosY = clickGuiStartY + (float)titleHeight + (float)10;
        float categoryPanelPosX = clickGuiStartX + (float)130;
        float categoryPanelPosEndY = categoryPanelPosY + (float)this.getFontSmall().getFontHeight() + 1.0f;
        float categoryPos = 0.0f;
        for (Category category : Category.values()) {
            float ey;
            float sx = categoryPanelPosX + categoryPos - (float)4;
            int sw = this.getFontSmall().getStringWidth(category.getDisplayName());
            float ex = sx + (float)sw;
            if (this.isHover(mouseX, mouseY, sx, categoryPanelPosY - (float)4, ex, ey = categoryPanelPosY + (float)this.getFontSmall().getFontHeight() + (float)4) && mouseButton == 0) {
                this.setCurrentCategory(category);
                return;
            }
            categoryPos += (float)sw + 15.0f;
        }
        float tsx = categoryPanelPosX + categoryPos - (float)4;
        float tex = tsx + (float)this.getFontSmall().getStringWidth("Targets");
        if (this.isHover(mouseX, mouseY, tsx, categoryPanelPosY - (float)4, tex, tey = categoryPanelPosY + (float)this.getFontSmall().getFontHeight() + (float)4) && mouseButton == 0) {
            this.setCurrentCategory(null);
            return;
        }
        if (currentCategory == null) {
            float valueStartY = categoryPanelPosEndY + (float)this.getFontLarge().getFontHeight() + (float)23;
            float offsetY = 0.0f;
            float itemHeight = (float)this.getFontSmall().getFontHeight() + 10.0f;
            Iterator<Triple<String, Function0<Boolean>, Function0<Unit>>> ex = targetEntries.iterator();
            while (ex.hasNext()) {
                Function0<Unit> toggle = ex.next().component3();
                float y = valueStartY + valueScroll + offsetY;
                if (this.isHover(mouseX, mouseY, clickGuiStartX + (float)115, y, endX - (float)12, y + itemHeight) && mouseButton == 0) {
                    toggle.invoke();
                    return;
                }
                offsetY += itemHeight + 5.0f;
            }
            return;
        }
        ModuleManager moduleManager = Avocado.INSTANCE.getModuleManager();
        Category category = currentCategory;
        Intrinsics.checkNotNull((Object)category);
        List<Module> filteredModules = moduleManager.get(category);
        float modulePanelStartY = clickGuiStartY + (float)titleHeight + (float)5;
        int moduleItemHeight = this.getFontSmall().getFontHeight() + 5;
        Iterator ex = ((Iterable)filteredModules).iterator();
        int ey = 0;
        while (ex.hasNext()) {
            int index = ey++;
            Module module = (Module)ex.next();
            float msx = clickGuiStartX + (float)10;
            float msy = modulePanelStartY + (float)5 + moduleScroll + (float)(moduleItemHeight * index);
            float mex = clickGuiStartX + (float)108;
            float mey = msy + (float)this.getFontSmall().getFontHeight();
            if (!this.isHover(mouseX, mouseY, msx, msy, mex, mey)) continue;
            switch (mouseButton) {
                case 0: {
                    module.toggle();
                    break;
                }
                case 1: {
                    this.setCurrentModule(module);
                }
            }
            return;
        }
        Module module = currentModule;
        if (module == null) {
            return;
        }
        Module module2 = module;
        float valueStartY = categoryPanelPosEndY + (float)this.getFontLarge().getFontHeight() + (float)23;
        Iterable $this$filter$iv = this.getComponents(module2);
        boolean $i$f$filter = false;
        Iterable msy = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            AbstractAugustusValueComponent it = (AbstractAugustusValueComponent)element$iv$iv;
            boolean bl = false;
            if (!((Value)it.getValue()).shouldRender()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List filteredComponents = (List)destination$iv$iv;
        float totalValueElementsY = 0.0f;
        for (AbstractAugustusValueComponent component : filteredComponents) {
            float valueY;
            float inc = component.mouseClicked(mouseX, mouseY, clickGuiStartX + (float)115, valueY = valueStartY + valueScroll + (float)4 + totalValueElementsY, endX, endY - (float)6, mouseButton);
            if (inc == 0.0f) {
                return;
            }
            totalValueElementsY += inc;
        }
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        block2: {
            if (state == 0) {
                isDragging = false;
            }
            Module module = currentModule;
            if (module == null) break block2;
            Module it = module;
            boolean bl = false;
            Iterable $this$forEach$iv = INSTANCE.getComponents(it);
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                AbstractAugustusValueComponent c2 = (AbstractAugustusValueComponent)element$iv;
                boolean bl2 = false;
                c2.mouseReleased(mouseX, mouseY, state);
            }
        }
    }

    @Override
    public void onGuiClosed() {
        this.resetInteractionState();
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Nullable
    public final AbstractAugustusValueComponent<?> getAugustusComponent(@NotNull Value<?> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Value<?> value2 = value;
        return value2 instanceof IntValue ? (AbstractAugustusValueComponent)new AugustusIntValueComponent((IntValue)value) : (value2 instanceof FloatValue ? (AbstractAugustusValueComponent)new AugustusFloatValueComponent((FloatValue)value) : (value2 instanceof BoolValue ? (AbstractAugustusValueComponent)new AugustusBoolValueComponent((BoolValue)value) : (value2 instanceof ListValue ? (AbstractAugustusValueComponent)new AugustusListValueComponent((ListValue)value) : (value2 instanceof IntRangeValue ? (AbstractAugustusValueComponent)new AugustusIntRangeValueComponent((IntRangeValue)value) : (value2 instanceof FloatRangeValue ? (AbstractAugustusValueComponent)new AugustusFloatRangeValueComponent((FloatRangeValue)value) : null)))));
    }

    private final boolean isHover(int mouseX, int mouseY, float x, float y, float x2, float y2) {
        return (float)mouseX >= x && (float)mouseX <= x2 && (float)mouseY >= y && (float)mouseY <= y2;
    }

    private final void renderScissorBox(float x, float y, float x2, float y2, Function0<Unit> block) {
        boolean $i$f$renderScissorBox = false;
        GL11.glEnable(3089);
        RenderUtils.INSTANCE.makeScissorBox(x, y, x2, y2);
        block.invoke();
        GL11.glDisable(3089);
    }

    private final int toArgb(Color $this$toArgb) {
        return $this$toArgb.getAlpha() << 24 | $this$toArgb.getRed() << 16 | $this$toArgb.getGreen() << 8 | $this$toArgb.getBlue();
    }

    private final float handleWheelScroll(int wheel, int mouseX, int mouseY, float x, float y, float x2, float y2, float maxScroll, float currentTarget, float step) {
        if (!this.isHover(mouseX, mouseY, x, y, x2, y2)) {
            return currentTarget;
        }
        if (wheel == 0) {
            return currentTarget;
        }
        float direction = (float)wheel / 120.0f;
        return RangesKt.coerceIn(currentTarget + direction * step, maxScroll, 0.0f);
    }

    static /* synthetic */ float handleWheelScroll$default(AugustusClickGUI augustusClickGUI, int n, int n2, int n3, float f, float f2, float f3, float f4, float f5, float f6, float f7, int n4, Object object) {
        if ((n4 & 0x200) != 0) {
            f7 = 16.0f;
        }
        return augustusClickGUI.handleWheelScroll(n, n2, n3, f, f2, f3, f4, f5, f6, f7);
    }

    private final float smoothScroll(float current, float target) {
        float next = current + (target - current) * 0.22f;
        return Math.abs(target - next) < 0.35f ? target : next;
    }

    private static final boolean targetEntries$lambda$3() {
        return EntityUtils.Targets.INSTANCE.getPlayer();
    }

    private static final Unit targetEntries$lambda$4() {
        EntityUtils.Targets.INSTANCE.setPlayer(!EntityUtils.Targets.INSTANCE.getPlayer());
        return Unit.INSTANCE;
    }

    private static final boolean targetEntries$lambda$5() {
        return EntityUtils.Targets.INSTANCE.getMob();
    }

    private static final Unit targetEntries$lambda$6() {
        EntityUtils.Targets.INSTANCE.setMob(!EntityUtils.Targets.INSTANCE.getMob());
        return Unit.INSTANCE;
    }

    private static final boolean targetEntries$lambda$7() {
        return EntityUtils.Targets.INSTANCE.getAnimal();
    }

    private static final Unit targetEntries$lambda$8() {
        EntityUtils.Targets.INSTANCE.setAnimal(!EntityUtils.Targets.INSTANCE.getAnimal());
        return Unit.INSTANCE;
    }

    private static final boolean targetEntries$lambda$9() {
        return EntityUtils.Targets.INSTANCE.getInvisible();
    }

    private static final Unit targetEntries$lambda$10() {
        EntityUtils.Targets.INSTANCE.setInvisible(!EntityUtils.Targets.INSTANCE.getInvisible());
        return Unit.INSTANCE;
    }

    private static final boolean targetEntries$lambda$11() {
        return EntityUtils.Targets.INSTANCE.getDead();
    }

    private static final Unit targetEntries$lambda$12() {
        EntityUtils.Targets.INSTANCE.setDead(!EntityUtils.Targets.INSTANCE.getDead());
        return Unit.INSTANCE;
    }

    static {
        String string = "Avocado".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        hudIcon = new ResourceLocation(string + "/custom_hud_icon.png");
        currentCategory = Category.RENDER;
        componentCache = new HashMap();
        Triple[] tripleArray = new Triple[]{new Triple<String, Function0<Boolean>, Function0<Unit>>("Players", AugustusClickGUI::targetEntries$lambda$3, AugustusClickGUI::targetEntries$lambda$4), new Triple<String, Function0<Boolean>, Function0<Unit>>("Mobs", AugustusClickGUI::targetEntries$lambda$5, AugustusClickGUI::targetEntries$lambda$6), new Triple<String, Function0<Boolean>, Function0<Unit>>("Animals", AugustusClickGUI::targetEntries$lambda$7, AugustusClickGUI::targetEntries$lambda$8), new Triple<String, Function0<Boolean>, Function0<Unit>>("Invisible", AugustusClickGUI::targetEntries$lambda$9, AugustusClickGUI::targetEntries$lambda$10), new Triple<String, Function0<Boolean>, Function0<Unit>>("Dead", AugustusClickGUI::targetEntries$lambda$11, AugustusClickGUI::targetEntries$lambda$12)};
        targetEntries = CollectionsKt.listOf(tripleArray);
    }
}

