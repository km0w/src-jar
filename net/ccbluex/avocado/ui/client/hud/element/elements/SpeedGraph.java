/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="SpeedGraph")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010%\u001a\u00020&H\u0016R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001a\u0010\rR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/SpeedGraph;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "yMultiplier", "getYMultiplier", "()F", "yMultiplier$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "height", "", "getHeight", "()I", "height$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "width", "getWidth", "width$delegate", "thickness", "getThickness", "thickness$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "speedList", "", "lastTick", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSpeedGraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeedGraph.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/SpeedGraph\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,95:1\n47#2,7:96\n*S KotlinDebug\n*F\n+ 1 SpeedGraph.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/SpeedGraph\n*L\n40#1:96,7\n*E\n"})
public final class SpeedGraph
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final FloatValue yMultiplier$delegate;
    @NotNull
    private final IntValue height$delegate;
    @NotNull
    private final IntValue width$delegate;
    @NotNull
    private final FloatValue thickness$delegate;
    @NotNull
    private final ColorValue color$delegate;
    @NotNull
    private final List<Double> speedList;
    private int lastTick;

    public SpeedGraph(double x, double y, float scale, @NotNull Side side) {
        Intrinsics.checkNotNullParameter(side, "side");
        super("SpeedGraph", x, y, scale, side);
        this.yMultiplier$delegate = Configurable.float$default(this, "yMultiplier", 7.0f, RangesKt.rangeTo(1.0f, 20.0f), null, null, 24, null);
        this.height$delegate = Configurable.int$default(this, "Height", 50, new IntRange(30, 150), null, null, 24, null);
        this.width$delegate = Configurable.int$default(this, "Width", 150, new IntRange(100, 300), null, null, 24, null);
        this.thickness$delegate = Configurable.float$default(this, "Thickness", 2.0f, RangesKt.rangeTo(1.0f, 3.0f), null, null, 24, null);
        this.color$delegate = Configurable.color$default((Configurable)this, "Color", new Color(255, 255, 255), false, null, 12, null);
        this.speedList = new ArrayList();
        this.lastTick = -1;
    }

    public /* synthetic */ SpeedGraph(double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 75.0;
        }
        if ((n & 2) != 0) {
            d3 = 110.0;
        }
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        if ((n & 8) != 0) {
            side = new Side(Side.Horizontal.MIDDLE, Side.Vertical.DOWN);
        }
        this(d2, d3, f, side);
    }

    private final float getYMultiplier() {
        return ((Number)this.yMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final int getHeight() {
        return ((Number)this.height$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getWidth() {
        return ((Number)this.width$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final float getThickness() {
        return ((Number)this.thickness$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final Color getColor() {
        return this.color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @NotNull
    public Border drawElement() {
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            int start;
            boolean bl = false;
            int width = this.getWidth();
            EntityPlayerSP player = this.getMc().thePlayer;
            if (this.lastTick != player.ticksExisted) {
                this.lastTick = player.ticksExisted;
                double z2 = player.posZ;
                double z1 = player.prevPosZ;
                double x2 = player.posX;
                double x1 = player.prevPosX;
                double speed = Math.sqrt((z2 - z1) * (z2 - z1) + (x2 - x1) * (x2 - x1));
                if (speed < 0.0) {
                    speed = -speed;
                }
                Double d2 = speed;
                ((Collection)this.speedList).add(d2);
                while (this.speedList.size() > width) {
                    this.speedList.remove(0);
                }
            }
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(3042);
            GL11.glEnable(2848);
            GL11.glLineWidth(this.getThickness());
            GL11.glDisable(3553);
            GL11.glDisable(2929);
            GL11.glDepthMask(false);
            GL11.glBegin(1);
            int size = this.speedList.size();
            int n = size - 1;
            for (int i2 = start = size > width ? size - width : 0; i2 < n; ++i2) {
                double y = ((Number)this.speedList.get(i2)).doubleValue() * (double)10 * (double)this.getYMultiplier();
                double y1 = ((Number)this.speedList.get(i2 + 1)).doubleValue() * (double)10 * (double)this.getYMultiplier();
                RenderUtils.INSTANCE.glColor(this.getColor());
                GL11.glVertex2d((double)i2 - (double)start, (double)(this.getHeight() + 1) - RangesKt.coerceAtMost(y, (double)this.getHeight()));
                GL11.glVertex2d((double)i2 + 1.0 - (double)start, (double)(this.getHeight() + 1) - RangesKt.coerceAtMost(y1, (double)this.getHeight()));
            }
            GL11.glEnd();
            GL11.glEnable(3553);
            GL11.glDisable(2848);
            GL11.glEnable(2929);
            GL11.glDepthMask(true);
            GL11.glDisable(3042);
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        GlStateManager.resetColor();
        return new Border(0.0f, 0.0f, this.getWidth(), (float)this.getHeight() + (float)2);
    }

    public SpeedGraph() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SpeedGraph.class, "yMultiplier", "getYMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(SpeedGraph.class, "height", "getHeight()I", 0)), Reflection.property1(new PropertyReference1Impl(SpeedGraph.class, "width", "getWidth()I", 0)), Reflection.property1(new PropertyReference1Impl(SpeedGraph.class, "thickness", "getThickness()F", 0)), Reflection.property1(new PropertyReference1Impl(SpeedGraph.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

