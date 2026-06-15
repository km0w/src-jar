/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.KeyEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.ScreenEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.utils.render.ColorSettingsFloat;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010W\u001a\u00020\u0005R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b \u0010\u0010R\u001b\u0010\"\u001a\u00020#8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001b\u0010-\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010\u0012\u001a\u0004\b.\u0010\u0010R\u0011\u00100\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001cR\u001b\u00102\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b4\u0010\u0012\u001a\u0004\b3\u0010\u0010R\u0011\u00105\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001cR\u001b\u00107\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\u0012\u001a\u0004\b8\u0010\u0010R\u001b\u0010:\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\u0012\u001a\u0004\b;\u0010\u0010R\u001b\u0010=\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\u0012\u001a\u0004\b>\u0010\u0010R\u001b\u0010@\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\u0012\u001a\u0004\bA\u0010\u0010R\u001b\u0010C\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R\u001b\u0010F\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\t\u001a\u0004\bG\u0010\u0007R\u001b\u0010I\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010\t\u001a\u0004\bJ\u0010\u0007R\u0013\u0010L\u001a\u00020M\u00a2\u0006\n\n\u0002\u0010P\u001a\u0004\bN\u0010OR\u0013\u0010Q\u001a\u00020M\u00a2\u0006\n\n\u0002\u0010P\u001a\u0004\bR\u0010OR\u0013\u0010S\u001a\u00020M\u00a2\u0006\n\n\u0002\u0010P\u001a\u0004\bT\u0010OR\u0013\u0010U\u001a\u00020M\u00a2\u0006\n\n\u0002\u0010P\u001a\u0004\bV\u0010O\u00a8\u0006X"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/HUD;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "customHotbar", "", "getCustomHotbar", "()Z", "customHotbar$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "smoothHotbarSlot", "getSmoothHotbarSlot", "smoothHotbarSlot$delegate", "roundedHotbarRadius", "", "getRoundedHotbarRadius", "()F", "roundedHotbarRadius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "hotbarMode", "", "getHotbarMode", "()Ljava/lang/String;", "hotbarMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "hbHighlightColors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "getHbHighlightColors", "()Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "hbBackgroundColors", "getHbBackgroundColors", "gradientHotbarSpeed", "getGradientHotbarSpeed", "gradientHotbarSpeed$delegate", "maxHotbarGradientColors", "", "getMaxHotbarGradientColors", "()I", "maxHotbarGradientColors$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "bgGradColors", "", "Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat;", "getBgGradColors", "()Ljava/util/List;", "hbHighlightBorder", "getHbHighlightBorder", "hbHighlightBorder$delegate", "hbHighlightBorderColors", "getHbHighlightBorderColors", "hbBackgroundBorder", "getHbBackgroundBorder", "hbBackgroundBorder$delegate", "hbBackgroundBorderColors", "getHbBackgroundBorderColors", "rainbowX", "getRainbowX", "rainbowX$delegate", "rainbowY", "getRainbowY", "rainbowY$delegate", "gradientX", "getGradientX", "gradientX$delegate", "gradientY", "getGradientY", "gradientY$delegate", "inventoryParticle", "getInventoryParticle", "inventoryParticle$delegate", "blur", "getBlur", "blur$delegate", "fontChat", "getFontChat", "fontChat$delegate", "onRender2D", "", "getOnRender2D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onUpdate", "getOnUpdate", "onKey", "getOnKey", "onScreen", "getOnScreen", "shouldModifyChatFont", "Avocado"})
@SourceDebugExtension(value={"SMAP\nHUD.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HUD.kt\nnet/ccbluex/avocado/features/module/modules/render/HUD\n+ 2 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsFloat$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,81:1\n33#2,4:82\n1557#3:86\n1628#3,3:87\n22#4,7:90\n22#4,7:97\n22#4,7:104\n22#4,7:111\n*S KotlinDebug\n*F\n+ 1 HUD.kt\nnet/ccbluex/avocado/features/module/modules/render/HUD\n*L\n36#1:82,4\n36#1:86\n36#1:87,3\n54#1:90,7\n61#1:97,7\n65#1:104,7\n69#1:111,7\n*E\n"})
public final class HUD
extends Module {
    @NotNull
    public static final HUD INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue customHotbar$delegate;
    @NotNull
    private static final BoolValue smoothHotbarSlot$delegate;
    @NotNull
    private static final FloatValue roundedHotbarRadius$delegate;
    @NotNull
    private static final ListValue hotbarMode$delegate;
    @NotNull
    private static final ColorSettingsInteger hbHighlightColors;
    @NotNull
    private static final ColorSettingsInteger hbBackgroundColors;
    @NotNull
    private static final FloatValue gradientHotbarSpeed$delegate;
    @NotNull
    private static final IntValue maxHotbarGradientColors$delegate;
    @NotNull
    private static final List<ColorSettingsFloat> bgGradColors;
    @NotNull
    private static final FloatValue hbHighlightBorder$delegate;
    @NotNull
    private static final ColorSettingsInteger hbHighlightBorderColors;
    @NotNull
    private static final FloatValue hbBackgroundBorder$delegate;
    @NotNull
    private static final ColorSettingsInteger hbBackgroundBorderColors;
    @NotNull
    private static final FloatValue rainbowX$delegate;
    @NotNull
    private static final FloatValue rainbowY$delegate;
    @NotNull
    private static final FloatValue gradientX$delegate;
    @NotNull
    private static final FloatValue gradientY$delegate;
    @NotNull
    private static final BoolValue inventoryParticle$delegate;
    @NotNull
    private static final BoolValue blur$delegate;
    @NotNull
    private static final BoolValue fontChat$delegate;
    @NotNull
    private static final Unit onRender2D;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onKey;
    @NotNull
    private static final Unit onScreen;

    private HUD() {
        super("HUD", Category.RENDER, 0, false, null, null, false, false, true, true, 124, null);
    }

    public final boolean getCustomHotbar() {
        return (Boolean)customHotbar$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getSmoothHotbarSlot() {
        return (Boolean)smoothHotbarSlot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final float getRoundedHotbarRadius() {
        return ((Number)roundedHotbarRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    @NotNull
    public final String getHotbarMode() {
        return (String)hotbarMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    @NotNull
    public final ColorSettingsInteger getHbHighlightColors() {
        return hbHighlightColors;
    }

    @NotNull
    public final ColorSettingsInteger getHbBackgroundColors() {
        return hbBackgroundColors;
    }

    public final float getGradientHotbarSpeed() {
        return ((Number)gradientHotbarSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    public final int getMaxHotbarGradientColors() {
        return ((Number)maxHotbarGradientColors$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    @NotNull
    public final List<ColorSettingsFloat> getBgGradColors() {
        return bgGradColors;
    }

    public final float getHbHighlightBorder() {
        return ((Number)hbHighlightBorder$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    @NotNull
    public final ColorSettingsInteger getHbHighlightBorderColors() {
        return hbHighlightBorderColors;
    }

    public final float getHbBackgroundBorder() {
        return ((Number)hbBackgroundBorder$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    @NotNull
    public final ColorSettingsInteger getHbBackgroundBorderColors() {
        return hbBackgroundBorderColors;
    }

    public final float getRainbowX() {
        return ((Number)rainbowX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    public final float getRainbowY() {
        return ((Number)rainbowY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    public final float getGradientX() {
        return ((Number)gradientX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    public final float getGradientY() {
        return ((Number)gradientY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    public final boolean getInventoryParticle() {
        return (Boolean)inventoryParticle$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final boolean getBlur() {
        return (Boolean)blur$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    private final boolean getFontChat() {
        return (Boolean)fontChat$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnKey() {
        return onKey;
    }

    @NotNull
    public final Unit getOnScreen() {
        return onScreen;
    }

    public final boolean shouldModifyChatFont() {
        return this.handleEvents() && this.getFontChat();
    }

    private static final boolean smoothHotbarSlot_delegate$lambda$0() {
        return INSTANCE.getCustomHotbar();
    }

    private static final boolean roundedHotbarRadius_delegate$lambda$1() {
        return INSTANCE.getCustomHotbar();
    }

    private static final boolean hotbarMode_delegate$lambda$2() {
        return INSTANCE.getCustomHotbar();
    }

    private static final boolean hbHighlightColors$lambda$3() {
        return INSTANCE.getCustomHotbar();
    }

    private static final boolean hbBackgroundColors$lambda$4() {
        return INSTANCE.getCustomHotbar() && Intrinsics.areEqual(INSTANCE.getHotbarMode(), "Custom");
    }

    private static final boolean gradientHotbarSpeed_delegate$lambda$5() {
        return INSTANCE.getCustomHotbar() && Intrinsics.areEqual(INSTANCE.getHotbarMode(), "Gradient");
    }

    private static final boolean maxHotbarGradientColors_delegate$lambda$6() {
        return INSTANCE.getCustomHotbar() && Intrinsics.areEqual(INSTANCE.getHotbarMode(), "Gradient");
    }

    private static final boolean hbHighlightBorder_delegate$lambda$8() {
        return INSTANCE.getCustomHotbar();
    }

    private static final boolean hbHighlightBorderColors$lambda$9() {
        return INSTANCE.getCustomHotbar();
    }

    private static final boolean hbBackgroundBorder_delegate$lambda$10() {
        return INSTANCE.getCustomHotbar();
    }

    private static final boolean hbBackgroundBorderColors$lambda$11() {
        return INSTANCE.getCustomHotbar();
    }

    private static final boolean rainbowX_delegate$lambda$12() {
        return INSTANCE.getCustomHotbar() && Intrinsics.areEqual(INSTANCE.getHotbarMode(), "Rainbow");
    }

    private static final boolean rainbowY_delegate$lambda$13() {
        return INSTANCE.getCustomHotbar() && Intrinsics.areEqual(INSTANCE.getHotbarMode(), "Rainbow");
    }

    private static final boolean gradientX_delegate$lambda$14() {
        return INSTANCE.getCustomHotbar() && Intrinsics.areEqual(INSTANCE.getHotbarMode(), "Gradient");
    }

    private static final boolean gradientY_delegate$lambda$15() {
        return INSTANCE.getCustomHotbar() && Intrinsics.areEqual(INSTANCE.getHotbarMode(), "Gradient");
    }

    private static final Unit onRender2D$lambda$16(Render2DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (HUD.INSTANCE.getMc().currentScreen instanceof GuiHudDesigner) {
            return Unit.INSTANCE;
        }
        Avocado.INSTANCE.getHud().render(false);
        return Unit.INSTANCE;
    }

    private static final Unit onUpdate$lambda$17(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Avocado.INSTANCE.getHud().update();
        return Unit.INSTANCE;
    }

    private static final Unit onKey$lambda$18(KeyEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Avocado.INSTANCE.getHud().handleKey('a', event2.getKey());
        return Unit.INSTANCE;
    }

    private static final Unit onScreen$lambda$19(ScreenEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (HUD.INSTANCE.getMc().theWorld == null || HUD.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getState() && INSTANCE.getBlur() && !HUD.INSTANCE.getMc().entityRenderer.isShaderActive() && event2.getGuiScreen() != null && !(event2.getGuiScreen() instanceof GuiChat) && !(event2.getGuiScreen() instanceof GuiHudDesigner)) {
            EntityRenderer entityRenderer = HUD.INSTANCE.getMc().entityRenderer;
            String string = "Avocado".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            entityRenderer.loadShader(new ResourceLocation(string + "/blur.json"));
        } else if (HUD.INSTANCE.getMc().entityRenderer.getShaderGroup() != null) {
            String string = HUD.INSTANCE.getMc().entityRenderer.getShaderGroup().getShaderGroupName();
            Intrinsics.checkNotNullExpressionValue(string, "getShaderGroupName(...)");
            if (StringsKt.contains$default((CharSequence)string, "avocado/blur.json", false, 2, null)) {
                HUD.INSTANCE.getMc().entityRenderer.stopUseShader();
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        Listenable $this$handler_u24default$iv;
        void $this$mapTo$iv$iv$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(HUD.class, "customHotbar", "getCustomHotbar()Z", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "smoothHotbarSlot", "getSmoothHotbarSlot()Z", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "roundedHotbarRadius", "getRoundedHotbarRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "hotbarMode", "getHotbarMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "gradientHotbarSpeed", "getGradientHotbarSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "maxHotbarGradientColors", "getMaxHotbarGradientColors()I", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "hbHighlightBorder", "getHbHighlightBorder()F", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "hbBackgroundBorder", "getHbBackgroundBorder()F", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "rainbowX", "getRainbowX()F", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "rainbowY", "getRainbowY()F", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "gradientX", "getGradientX()F", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "gradientY", "getGradientY()F", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "inventoryParticle", "getInventoryParticle()Z", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "blur", "getBlur()Z", 0)), Reflection.property1(new PropertyReference1Impl(HUD.class, "fontChat", "getFontChat()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new HUD();
        customHotbar$delegate = Configurable.boolean$default(INSTANCE, "CustomHotbar", true, null, 4, null);
        smoothHotbarSlot$delegate = INSTANCE.boolean("SmoothHotbarSlot", false, HUD::smoothHotbarSlot_delegate$lambda$0);
        roundedHotbarRadius$delegate = Configurable.float$default(INSTANCE, "RoundedHotbar-Radius", 3.0f, RangesKt.rangeTo(0.0f, 5.0f), null, HUD::roundedHotbarRadius_delegate$lambda$1, 8, null);
        object = new String[]{"Custom", "Rainbow", "Gradient"};
        hotbarMode$delegate = INSTANCE.choices("Hotbar-Color", (String[])object, "Custom", HUD::hotbarMode_delegate$lambda$2);
        hbHighlightColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "Hotbar-Highlight-Colors", null, true, HUD::hbHighlightColors$lambda$3, 4, null), 0, 0, 0, 0, 7, null);
        hbBackgroundColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "Hotbar-Background-Colors", null, false, HUD::hbBackgroundColors$lambda$4, 12, null), 0, 0, 0, 190, 7, null);
        gradientHotbarSpeed$delegate = Configurable.float$default(INSTANCE, "Hotbar-Gradient-Speed", 1.0f, RangesKt.rangeTo(0.5f, 10.0f), null, HUD::gradientHotbarSpeed_delegate$lambda$5, 8, null);
        maxHotbarGradientColors$delegate = Configurable.int$default(INSTANCE, "Max-Hotbar-Gradient-Colors", 4, new IntRange(1, 9), null, HUD::maxHotbarGradientColors_delegate$lambda$6, 8, null);
        object = ColorSettingsFloat.Companion;
        Configurable configurable = INSTANCE;
        String name$iv = "Hotbar-Gradient";
        int colors$iv = 9;
        boolean $i$f$create = false;
        Iterable $this$map$iv$iv = new IntRange(1, colors$iv);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv$iv;
        Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv, 10));
        boolean $i$f$mapTo = false;
        Iterator iterator2 = $this$mapTo$iv$iv$iv.iterator();
        while (iterator2.hasNext()) {
            void it$iv;
            void owner$iv;
            int item$iv$iv$iv;
            int n = item$iv$iv$iv = ((IntIterator)iterator2).nextInt();
            Collection collection = destination$iv$iv$iv;
            boolean bl = false;
            collection.add(new ColorSettingsFloat((Configurable)owner$iv, name$iv, (int)it$iv, new Function0<Boolean>((int)it$iv){
                final /* synthetic */ int $it;
                {
                    this.$it = $it;
                }

                public final Boolean invoke() {
                    int it = this.$it;
                    boolean bl = false;
                    return HUD.INSTANCE.getCustomHotbar() && Intrinsics.areEqual(HUD.INSTANCE.getHotbarMode(), "Gradient") && it <= HUD.INSTANCE.getMaxHotbarGradientColors();
                }
            }));
        }
        bgGradColors = (List)destination$iv$iv$iv;
        hbHighlightBorder$delegate = Configurable.float$default(INSTANCE, "HotbarBorder-Highlight-Width", 2.0f, RangesKt.rangeTo(0.5f, 5.0f), null, HUD::hbHighlightBorder_delegate$lambda$8, 8, null);
        hbHighlightBorderColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "HotbarBorder-Highlight-Colors", null, false, HUD::hbHighlightBorderColors$lambda$9, 12, null), 0, 255, 255, 255, 1, null);
        hbBackgroundBorder$delegate = Configurable.float$default(INSTANCE, "HotbarBorder-Background-Width", 0.5f, RangesKt.rangeTo(0.5f, 5.0f), null, HUD::hbBackgroundBorder_delegate$lambda$10, 8, null);
        hbBackgroundBorderColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "HotbarBorder-Background-Colors", null, false, HUD::hbBackgroundBorderColors$lambda$11, 12, null), 0, 0, 0, 0, 7, null);
        rainbowX$delegate = Configurable.float$default(INSTANCE, "Rainbow-X", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, HUD::rainbowX_delegate$lambda$12, 8, null);
        rainbowY$delegate = Configurable.float$default(INSTANCE, "Rainbow-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, HUD::rainbowY_delegate$lambda$13, 8, null);
        gradientX$delegate = Configurable.float$default(INSTANCE, "Gradient-X", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, HUD::gradientX_delegate$lambda$14, 8, null);
        gradientY$delegate = Configurable.float$default(INSTANCE, "Gradient-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, HUD::gradientY_delegate$lambda$15, 8, null);
        inventoryParticle$delegate = Configurable.boolean$default(INSTANCE, "InventoryParticle", false, null, 4, null);
        blur$delegate = Configurable.boolean$default(INSTANCE, "Blur", false, null, 4, null);
        fontChat$delegate = Configurable.boolean$default(INSTANCE, "FontChat", false, null, 4, null);
        Listenable $this$iv = INSTANCE;
        Function1<Event, Unit> action$iv = HUD::onRender2D$lambda$16;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = HUD::onUpdate$lambda$17;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = HUD::onKey$lambda$18;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(KeyEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onKey = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = HUD::onScreen$lambda$19;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(ScreenEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onScreen = Unit.INSTANCE;
    }
}

