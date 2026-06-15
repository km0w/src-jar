/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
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
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.ui.client.clickgui.ClickGui;
import net.ccbluex.avocado.ui.client.clickgui.augustus.AugustusClickGUI;
import net.ccbluex.avocado.ui.client.clickgui.style.Style;
import net.ccbluex.avocado.ui.client.clickgui.style.styles.AvocadoStyle;
import net.ccbluex.avocado.ui.client.clickgui.style.styles.BlackStyle;
import net.ccbluex.avocado.ui.client.clickgui.style.styles.NullStyle;
import net.ccbluex.avocado.ui.client.clickgui.style.styles.SlowlyStyle;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u000201H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001a\u0010\u000eR\u001b\u0010\u001c\u001a\u00020\u001d8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u001d8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b#\u0010\u001fR\u001b\u0010%\u001a\u00020\u001d8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b&\u0010\u001fR\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u0011\u0010.\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\b/\u0010\u0016R\u0013\u00103\u001a\u000201\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105\u00a8\u00067"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/ClickGUI;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "style", "", "getStyle", "()Ljava/lang/String;", "style$delegate", "Lnet/ccbluex/avocado/config/Value;", "<set-?>", "", "scale", "getScale", "()F", "setScale", "(F)V", "scale$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "maxElements", "", "getMaxElements", "()I", "maxElements$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "fadeSpeed", "getFadeSpeed", "fadeSpeed$delegate", "scrolls", "", "getScrolls", "()Z", "scrolls$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "spacedModules", "getSpacedModules", "spacedModules$delegate", "panelsForcedInBoundaries", "getPanelsForcedInBoundaries", "panelsForcedInBoundaries$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "guiColor", "getGuiColor", "onEnable", "", "updateStyle", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nClickGUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClickGUI.kt\nnet/ccbluex/avocado/features/module/modules/render/ClickGUI\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,71:1\n22#2,7:72\n*S KotlinDebug\n*F\n+ 1 ClickGUI.kt\nnet/ccbluex/avocado/features/module/modules/render/ClickGUI\n*L\n65#1:72,7\n*E\n"})
public final class ClickGUI
extends Module {
    @NotNull
    public static final ClickGUI INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final Value style$delegate;
    @NotNull
    private static final FloatValue scale$delegate;
    @NotNull
    private static final IntValue maxElements$delegate;
    @NotNull
    private static final FloatValue fadeSpeed$delegate;
    @NotNull
    private static final BoolValue scrolls$delegate;
    @NotNull
    private static final BoolValue spacedModules$delegate;
    @NotNull
    private static final BoolValue panelsForcedInBoundaries$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    @NotNull
    private static final Unit onPacket;

    private ClickGUI() {
        super("ClickGUI", Category.RENDER, 54, false, null, null, false, false, false, false, 1008, null);
    }

    private final String getStyle() {
        return (String)style$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    public final void setScale(float f) {
        scale$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[1], Float.valueOf(f));
    }

    public final int getMaxElements() {
        return ((Number)maxElements$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    public final float getFadeSpeed() {
        return ((Number)fadeSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    public final boolean getScrolls() {
        return (Boolean)scrolls$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    public final boolean getSpacedModules() {
        return (Boolean)spacedModules$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    public final boolean getPanelsForcedInBoundaries() {
        return (Boolean)panelsForcedInBoundaries$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    public final int getGuiColor() {
        return this.getColor().getRGB();
    }

    @Override
    public void onEnable() {
        if (Intrinsics.areEqual(this.getStyle(), "Augustus")) {
            this.getMc().displayGuiScreen(AugustusClickGUI.INSTANCE);
            Keyboard.enableRepeatEvents(true);
            return;
        }
        this.updateStyle();
        this.getMc().displayGuiScreen(Avocado.INSTANCE.getClickGui());
        Keyboard.enableRepeatEvents(true);
    }

    private final void updateStyle() {
        Style style;
        if (Intrinsics.areEqual(this.getStyle(), "Augustus")) {
            return;
        }
        ClickGui clickGui = Avocado.INSTANCE.getClickGui();
        switch (this.getStyle()) {
            case "Avocado": {
                style = AvocadoStyle.INSTANCE;
                break;
            }
            case "Null": {
                style = NullStyle.INSTANCE;
                break;
            }
            case "Slowly": {
                style = SlowlyStyle.INSTANCE;
                break;
            }
            case "Black": {
                style = BlackStyle.INSTANCE;
                break;
            }
            default: {
                return;
            }
        }
        clickGui.setStyle(style);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private static final Unit style_delegate$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.updateStyle();
        return Unit.INSTANCE;
    }

    private static final boolean color_delegate$lambda$1() {
        String[] stringArray = new String[]{"Slowly", "Black", "Augustus"};
        return !ArraysKt.contains(stringArray, INSTANCE.getStyle());
    }

    private static final Unit onPacket$lambda$2(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getPacket() instanceof S2EPacketCloseWindow && (ClickGUI.INSTANCE.getMc().currentScreen instanceof ClickGui || ClickGUI.INSTANCE.getMc().currentScreen instanceof AugustusClickGUI)) {
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void always$iv;
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ClickGUI.class, "style", "getStyle()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClickGUI.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(ClickGUI.class, "maxElements", "getMaxElements()I", 0)), Reflection.property1(new PropertyReference1Impl(ClickGUI.class, "fadeSpeed", "getFadeSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(ClickGUI.class, "scrolls", "getScrolls()Z", 0)), Reflection.property1(new PropertyReference1Impl(ClickGUI.class, "spacedModules", "getSpacedModules()Z", 0)), Reflection.property1(new PropertyReference1Impl(ClickGUI.class, "panelsForcedInBoundaries", "getPanelsForcedInBoundaries()Z", 0)), Reflection.property1(new PropertyReference1Impl(ClickGUI.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new ClickGUI();
        object = new String[]{"Avocado", "Null", "Slowly", "Black", "Augustus"};
        style$delegate = Configurable.choices$default(INSTANCE, "Style", (String[])object, "Augustus", null, 8, null).onChanged(ClickGUI::style_delegate$lambda$0);
        scale$delegate = Configurable.float$default(INSTANCE, "Scale", 0.8f, RangesKt.rangeTo(0.5f, 1.5f), null, null, 24, null);
        maxElements$delegate = Configurable.int$default(INSTANCE, "MaxElements", 15, new IntRange(1, 30), null, null, 24, null);
        fadeSpeed$delegate = Configurable.float$default(INSTANCE, "FadeSpeed", 1.0f, RangesKt.rangeTo(0.5f, 4.0f), null, null, 24, null);
        scrolls$delegate = Configurable.boolean$default(INSTANCE, "Scrolls", true, null, 4, null);
        spacedModules$delegate = Configurable.boolean$default(INSTANCE, "SpacedModules", false, null, 4, null);
        panelsForcedInBoundaries$delegate = Configurable.boolean$default(INSTANCE, "PanelsForcedInBoundaries", false, null, 4, null);
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(0, 160, 255), false, ClickGUI::color_delegate$lambda$1, 4, null);
        object = INSTANCE;
        boolean bl = true;
        Function1<PacketEvent, Unit> action$iv = ClickGUI::onPacket$lambda$2;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, (boolean)always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

