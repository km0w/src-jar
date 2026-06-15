/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.utils.attack.CooldownHelper;
import net.ccbluex.avocado.utils.render.RenderUtils;
import org.jetbrains.annotations.NotNull;

@ElementInfo(name="Cooldown")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Cooldown;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "Avocado"})
public final class Cooldown
extends Element {
    public Cooldown(double x, double y, float scale, @NotNull Side side) {
        Intrinsics.checkNotNullParameter(side, "side");
        super("Cooldown", x, y, scale, side);
    }

    public /* synthetic */ Cooldown(double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 0.0;
        }
        if ((n & 2) != 0) {
            d3 = -14.0;
        }
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        if ((n & 8) != 0) {
            side = new Side(Side.Horizontal.MIDDLE, Side.Vertical.MIDDLE);
        }
        this(d2, d3, f, side);
    }

    @Override
    @NotNull
    public Border drawElement() {
        double progress = CooldownHelper.INSTANCE.getAttackCooldownProgress();
        if (progress < 1.0) {
            RenderUtils.INSTANCE.drawRect(-25.0f, 0.0f, 25.0f, 3.0f, new Color(0, 0, 0, 150).getRGB());
            RenderUtils.INSTANCE.drawRect(-25.0f, 0.0f, 25.0f - 50.0f * (float)progress, 3.0f, new Color(255, 255, 255, 200).getRGB());
        }
        return new Border(-25.0f, 0.0f, 25.0f, 3.0f);
    }

    public Cooldown() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }
}

