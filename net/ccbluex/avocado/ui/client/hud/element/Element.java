/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\b&\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010=\u001a\u000202H\u0016J\b\u0010>\u001a\u00020?H\u0016J\n\u0010@\u001a\u0004\u0018\u00010,H&J\b\u0010A\u001a\u00020?H\u0016J\u0018\u0010B\u001a\u0002022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010C\u001a\u00020?2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010D\u001a\u00020EH\u0016J\u0018\u0010F\u001a\u00020?2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020EH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR&\u0010\b\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010\u0011R$\u0010(\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010\u0011R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\"\"\u0004\b9\u0010$R\u001a\u0010:\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$\u00a8\u0006K"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "Lnet/ccbluex/avocado/config/Configurable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "name", "", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(Ljava/lang/String;DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "getX", "()D", "setX", "(D)V", "getY", "setY", "getSide", "()Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "setSide", "(Lnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "blueRibbon", "Ljava/awt/Color;", "getBlueRibbon", "()Ljava/awt/Color;", "info", "Lnet/ccbluex/avocado/ui/client/hud/element/ElementInfo;", "getInfo", "()Lnet/ccbluex/avocado/ui/client/hud/element/ElementInfo;", "value", "getScale", "()F", "setScale", "(F)V", "renderX", "getRenderX", "setRenderX", "renderY", "getRenderY", "setRenderY", "border", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "getBorder", "()Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "setBorder", "(Lnet/ccbluex/avocado/ui/client/hud/element/Border;)V", "drag", "", "getDrag", "()Z", "setDrag", "(Z)V", "prevMouseX", "getPrevMouseX", "setPrevMouseX", "prevMouseY", "getPrevMouseY", "setPrevMouseY", "createElement", "destroyElement", "", "drawElement", "updateElement", "isInBorder", "handleMouseClick", "mouseButton", "", "handleKey", "c", "", "keyCode", "Companion", "Avocado"})
public abstract class Element
extends Configurable
implements MinecraftInstance {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private double x;
    private double y;
    @NotNull
    private Side side;
    @NotNull
    private final Color blueRibbon;
    @NotNull
    private final ElementInfo info;
    private float scale;
    @Nullable
    private Border border;
    private boolean drag;
    private float prevMouseX;
    private float prevMouseY;
    public static final int MAX_GRADIENT_COLORS = 9;

    public Element(@NotNull String name, double x, double y, float scale, @NotNull Side side) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(side, "side");
        super(name);
        this.x = x;
        this.y = y;
        this.side = side;
        this.blueRibbon = new Color(41, 75, 255);
        ElementInfo elementInfo = this.getClass().getAnnotation(ElementInfo.class);
        if (elementInfo == null) {
            throw new IllegalArgumentException("Passed element with missing element info");
        }
        this.info = elementInfo;
        this.scale = 1.0f;
        this.setScale(scale);
    }

    public /* synthetic */ Element(String string, double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            d2 = 2.0;
        }
        if ((n & 4) != 0) {
            d3 = 2.0;
        }
        if ((n & 8) != 0) {
            f = 1.0f;
        }
        if ((n & 0x10) != 0) {
            side = Side.Companion.default();
        }
        this(string, d2, d3, f, side);
    }

    public final double getX() {
        return this.x;
    }

    public final void setX(double d2) {
        this.x = d2;
    }

    public final double getY() {
        return this.y;
    }

    public final void setY(double d2) {
        this.y = d2;
    }

    @NotNull
    public final Side getSide() {
        return this.side;
    }

    public final void setSide(@NotNull Side side) {
        Intrinsics.checkNotNullParameter(side, "<set-?>");
        this.side = side;
    }

    @NotNull
    public final Color getBlueRibbon() {
        return this.blueRibbon;
    }

    @NotNull
    public final ElementInfo getInfo() {
        return this.info;
    }

    public final float getScale() {
        if (this.info.disableScale()) {
            return 1.0f;
        }
        return this.scale;
    }

    public final void setScale(float value) {
        if (this.info.disableScale()) {
            return;
        }
        this.scale = value;
    }

    public final double getRenderX() {
        return switch (WhenMappings.$EnumSwitchMapping$0[this.side.getHorizontal().ordinal()]) {
            case 1 -> this.x;
            case 2 -> (double)(new ScaledResolution(this.getMc()).getScaledWidth() / 2) - this.x;
            case 3 -> (double)new ScaledResolution(this.getMc()).getScaledWidth() - this.x;
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    public final void setRenderX(double value) {
        switch (WhenMappings.$EnumSwitchMapping$0[this.side.getHorizontal().ordinal()]) {
            case 1: {
                this.x += value;
                break;
            }
            case 2: 
            case 3: {
                this.x -= value;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final double getRenderY() {
        return switch (WhenMappings.$EnumSwitchMapping$1[this.side.getVertical().ordinal()]) {
            case 1 -> this.y;
            case 2 -> (double)(new ScaledResolution(this.getMc()).getScaledHeight() / 2) - this.y;
            case 3 -> (double)new ScaledResolution(this.getMc()).getScaledHeight() - this.y;
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    public final void setRenderY(double value) {
        switch (WhenMappings.$EnumSwitchMapping$1[this.side.getVertical().ordinal()]) {
            case 1: {
                this.y += value;
                break;
            }
            case 2: 
            case 3: {
                this.y -= value;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Nullable
    public final Border getBorder() {
        return this.border;
    }

    public final void setBorder(@Nullable Border border) {
        this.border = border;
    }

    public final boolean getDrag() {
        return this.drag;
    }

    public final void setDrag(boolean bl) {
        this.drag = bl;
    }

    public final float getPrevMouseX() {
        return this.prevMouseX;
    }

    public final void setPrevMouseX(float f) {
        this.prevMouseX = f;
    }

    public final float getPrevMouseY() {
        return this.prevMouseY;
    }

    public final void setPrevMouseY(float f) {
        this.prevMouseY = f;
    }

    public boolean createElement() {
        return true;
    }

    public void destroyElement() {
    }

    @Nullable
    public abstract Border drawElement();

    public void updateElement() {
    }

    public boolean isInBorder(double x, double y) {
        Border border = this.border;
        if (border == null) {
            return false;
        }
        Border border2 = border;
        float minX = Math.min(border2.getX(), border2.getX2());
        float minY = Math.min(border2.getY(), border2.getY2());
        float maxX = Math.max(border2.getX(), border2.getX2());
        float maxY = Math.max(border2.getY(), border2.getY2());
        return (double)minX <= x && (double)minY <= y && (double)maxX >= x && (double)maxY >= y;
    }

    public void handleMouseClick(double x, double y, int mouseButton) {
    }

    public void handleKey(char c2, int keyCode) {
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/Element$Companion;", "", "<init>", "()V", "MAX_GRADIENT_COLORS", "", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] nArray = new int[Side.Horizontal.values().length];
            try {
                nArray[Side.Horizontal.LEFT.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Horizontal.MIDDLE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Horizontal.RIGHT.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[Side.Vertical.values().length];
            try {
                nArray[Side.Vertical.UP.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Vertical.MIDDLE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Vertical.DOWN.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$1 = nArray;
        }
    }
}

