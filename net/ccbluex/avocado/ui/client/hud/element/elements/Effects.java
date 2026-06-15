/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

@ElementInfo(name="Effects")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Effects;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "shadow", "", "getShadow", "()Z", "shadow$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Effects\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,78:1\n47#2,7:79\n*S KotlinDebug\n*F\n+ 1 Effects.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Effects\n*L\n41#1:79,7\n*E\n"})
public final class Effects
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final FontValue font$delegate;
    @NotNull
    private final BoolValue shadow$delegate;

    public Effects(double x, double y, float scale, @NotNull Side side) {
        Intrinsics.checkNotNullParameter(side, "side");
        super("Effects", x, y, scale, side);
        this.font$delegate = Configurable.font$default(this, "Font", Fonts.INSTANCE.getFontProductSans40(), null, 4, null);
        this.shadow$delegate = Configurable.boolean$default(this, "Shadow", true, null, 4, null);
    }

    public /* synthetic */ Effects(double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 2.0;
        }
        if ((n & 2) != 0) {
            d3 = 10.0;
        }
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        if ((n & 8) != 0) {
            side = new Side(Side.Horizontal.RIGHT, Side.Vertical.DOWN);
        }
        this(d2, d3, f, side);
    }

    private final FontRenderer getFont() {
        return (FontRenderer)this.font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getShadow() {
        return (Boolean)this.shadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @NotNull
    public Border drawElement() {
        float y = 0.0f;
        float width = 0.0f;
        FontRenderer fontRenderer = this.getFont();
        GameFontRenderer gameFontRenderer = fontRenderer instanceof GameFontRenderer ? (GameFontRenderer)fontRenderer : null;
        float height = gameFontRenderer != null ? gameFontRenderer.getHeight() : this.getFont().FONT_HEIGHT;
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            boolean bl = false;
            for (PotionEffect effect : this.getMc().thePlayer.getActivePotionEffects()) {
                Potion potion = Potion.potionTypes[effect.getPotionID()];
                String number = effect.getAmplifier() == 1 ? "II" : (effect.getAmplifier() == 2 ? "III" : (effect.getAmplifier() == 3 ? "IV" : (effect.getAmplifier() == 4 ? "V" : (effect.getAmplifier() == 5 ? "VI" : (effect.getAmplifier() == 6 ? "VII" : (effect.getAmplifier() == 7 ? "VIII" : (effect.getAmplifier() == 8 ? "IX" : (effect.getAmplifier() == 9 ? "X" : (effect.getAmplifier() > 10 ? "X+" : "I")))))))));
                String name = I18n.format(potion.getName(), new Object[0]) + " " + number + "\u00a7f: \u00a77" + Potion.getDurationString(effect);
                float stringWidth = this.getFont().getStringWidth(name);
                if (width < stringWidth) {
                    width = stringWidth;
                }
                this.getFont().drawString(name, -stringWidth, y, potion.getLiquidColor(), this.getShadow());
                y -= height;
            }
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        if (width == 0.0f) {
            width = 40.0f;
        }
        if (y == 0.0f) {
            y = -10.0f;
        }
        return new Border(2.0f, height, -width - 2.0f, y + height - 2.0f);
    }

    public Effects() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Effects.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(Effects.class, "shadow", "getShadow()Z", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

