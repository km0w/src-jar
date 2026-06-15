/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ElementInfo(name="Notifications", single=true, priority=-1)
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00015B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\b\u00101\u001a\u000202H\u0016J\n\u00103\u001a\u0004\u0018\u000104H\u0016R\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00068FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u001d8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020#8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u001b\u0010(\u001a\u00020\u001d8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b)\u0010\u001fR\u001b\u0010+\u001a\u00020\u00068FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u001b\u001a\u0004\b,\u0010\u0019R\u000e\u0010.\u001a\u00020/X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00066"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notifications;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "horizontalFade", "", "getHorizontalFade", "()Ljava/lang/String;", "horizontalFade$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "padding", "", "getPadding", "()I", "padding$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "roundRadius", "getRoundRadius", "()F", "roundRadius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "renderBorder", "", "getRenderBorder", "()Z", "renderBorder$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "borderColor", "getBorderColor", "borderColor$delegate", "borderWidth", "getBorderWidth", "borderWidth$delegate", "exampleNotification", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notification;", "index", "updateElement", "", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "SeverityType", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNotifications.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Notifications.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Notifications\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,237:1\n1#2:238\n*E\n"})
public final class Notifications
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ListValue horizontalFade$delegate;
    @NotNull
    private final IntValue padding$delegate;
    @NotNull
    private final FloatValue roundRadius$delegate;
    @NotNull
    private final ColorValue color$delegate;
    @NotNull
    private final BoolValue renderBorder$delegate;
    @NotNull
    private final ColorValue borderColor$delegate;
    @NotNull
    private final FloatValue borderWidth$delegate;
    @NotNull
    private final Notification exampleNotification;
    private int index;

    public Notifications(double x, double y, float scale, @NotNull Side side) {
        Intrinsics.checkNotNullParameter(side, "side");
        super("Notifications", x, y, scale, side);
        String[] stringArray = new String[]{"InOnly", "OutOnly", "Both", "None"};
        this.horizontalFade$delegate = Configurable.choices$default(this, "HorizontalFade", stringArray, "OutOnly", null, 8, null);
        this.padding$delegate = Configurable.int$default(this, "Padding", 5, new IntRange(1, 20), null, null, 24, null);
        this.roundRadius$delegate = Configurable.float$default(this, "RoundRadius", 3.0f, RangesKt.rangeTo(0.0f, 10.0f), null, null, 24, null);
        Configurable configurable = this;
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        this.color$delegate = Configurable.color$default(configurable, "BackgroundColor", ColorUtils.INSTANCE.withAlpha(color, 128), false, null, 12, null);
        this.renderBorder$delegate = Configurable.boolean$default(this, "RenderBorder", false, null, 4, null);
        Configurable configurable2 = this;
        Color color2 = Color.BLUE;
        Intrinsics.checkNotNullExpressionValue(color2, "BLUE");
        this.borderColor$delegate = Configurable.color$default(configurable2, "BorderColor", ColorUtils.INSTANCE.withAlpha(color2, 255), false, () -> Notifications.borderColor_delegate$lambda$0(this), 4, null);
        this.borderWidth$delegate = Configurable.float$default(this, "BorderWidth", 2.0f, RangesKt.rangeTo(0.5f, 5.0f), null, () -> Notifications.borderWidth_delegate$lambda$1(this), 8, null);
        this.exampleNotification = new Notification("Example Title", "Example Description", 0L, null, 12, null);
    }

    public /* synthetic */ Notifications(double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 0.0;
        }
        if ((n & 2) != 0) {
            d3 = 30.0;
        }
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        if ((n & 8) != 0) {
            side = new Side(Side.Horizontal.RIGHT, Side.Vertical.DOWN);
        }
        this(d2, d3, f, side);
    }

    @NotNull
    public final String getHorizontalFade() {
        return (String)this.horizontalFade$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final int getPadding() {
        return ((Number)this.padding$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    public final float getRoundRadius() {
        return ((Number)this.roundRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    @NotNull
    public final Color getColor() {
        return this.color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    public final boolean getRenderBorder() {
        return (Boolean)this.renderBorder$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    @NotNull
    public final Color getBorderColor() {
        return this.borderColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    public final float getBorderWidth() {
        return ((Number)this.borderWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    @Override
    public void updateElement() {
        if (this.getMc().currentScreen instanceof GuiHudDesigner && ClientUtils.INSTANCE.getRunTimeTicks() % 60 == 0) {
            ++this.index;
            this.exampleNotification.setSeverityType((SeverityType)((Object)SeverityType.getEntries().get(this.index % SeverityType.getEntries().size())));
        }
    }

    @Override
    @Nullable
    public Border drawElement() {
        Comparable comparable;
        Ref.FloatRef verticalOffset = new Ref.FloatRef();
        int n = 100;
        Iterable iterable = HUD.INSTANCE.getNotifications();
        Notification.Companion companion = Notification.Companion;
        Iterator iterator2 = iterable.iterator();
        if (!iterator2.hasNext()) {
            comparable = null;
        } else {
            Notification it = (Notification)iterator2.next();
            boolean bl = false;
            Comparable comparable2 = Integer.valueOf(it.getTextLength());
            while (iterator2.hasNext()) {
                Notification it2 = (Notification)iterator2.next();
                $i$a$-maxOfOrNull-Notifications$drawElement$1 = false;
                Comparable comparable3 = Integer.valueOf(it2.getTextLength());
                if (comparable2.compareTo(comparable3) >= 0) continue;
                comparable2 = comparable3;
            }
            comparable = comparable2;
        }
        Integer n2 = (Integer)comparable;
        int n3 = n2 != null ? n2 : 0;
        companion.setMaxTextLength(Math.max(n, n3));
        HUD.INSTANCE.getNotifications().removeIf(arg_0 -> Notifications.drawElement$lambda$5(arg_0 -> Notifications.drawElement$lambda$4(this, verticalOffset, arg_0), arg_0));
        if (this.getMc().currentScreen instanceof GuiHudDesigner) {
            if (!HUD.INSTANCE.getNotifications().contains(this.exampleNotification)) {
                this.index = 0;
                HUD.INSTANCE.addNotification(this.exampleNotification);
            }
            this.exampleNotification.setFadeState(Notification.FadeState.STAY);
            this.exampleNotification.setTextLength(Fonts.INSTANCE.getFontProductSans45().getStringWidth(this.exampleNotification.getLongestString()));
            int notificationHeight = 32;
            this.exampleNotification.setY(0.0f);
            return new Border(-((float)Notification.Companion.getMaxTextLength() + (float)24 + (float)20), -((float)notificationHeight), 0.0f, 0.0f);
        }
        return null;
    }

    private static final boolean borderColor_delegate$lambda$0(Notifications this$0) {
        return this$0.getRenderBorder();
    }

    private static final boolean borderWidth_delegate$lambda$1(Notifications this$0) {
        return this$0.getRenderBorder();
    }

    private static final boolean drawElement$lambda$4(Notifications this$0, Ref.FloatRef $verticalOffset, Notification notification) {
        boolean bl;
        if (!Intrinsics.areEqual(notification, this$0.exampleNotification)) {
            notification.setY(MathExtensionsKt.lerpWith(RangesKt.rangeTo(notification.getY(), $verticalOffset.element), (Number)RenderUtils.deltaTimeNormalized$default(RenderUtils.INSTANCE, 0, 1, null)));
        }
        boolean it = bl = notification.drawNotification(this$0);
        boolean bl2 = false;
        if (!it) {
            $verticalOffset.element += (float)(32 + this$0.getPadding());
        }
        return bl;
    }

    private static final boolean drawElement$lambda$5(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    public Notifications() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Notifications.class, "horizontalFade", "getHorizontalFade()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Notifications.class, "padding", "getPadding()I", 0)), Reflection.property1(new PropertyReference1Impl(Notifications.class, "roundRadius", "getRoundRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(Notifications.class, "color", "getColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Notifications.class, "renderBorder", "getRenderBorder()Z", 0)), Reflection.property1(new PropertyReference1Impl(Notifications.class, "borderColor", "getBorderColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Notifications.class, "borderWidth", "getBorderWidth()F", 0))};
        $$delegatedProperties = kPropertyArray;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notifications$SeverityType;", "", "path", "Lnet/minecraft/util/ResourceLocation;", "<init>", "(Ljava/lang/String;ILnet/minecraft/util/ResourceLocation;)V", "getPath", "()Lnet/minecraft/util/ResourceLocation;", "SUCCESS", "RED_SUCCESS", "INFO", "WARNING", "ERROR", "Avocado"})
    public static final class SeverityType
    extends Enum<SeverityType> {
        @NotNull
        private final ResourceLocation path;
        public static final /* enum */ SeverityType SUCCESS = new SeverityType(new ResourceLocation("avocado/notifications/success.png"));
        public static final /* enum */ SeverityType RED_SUCCESS = new SeverityType(new ResourceLocation("avocado/notifications/redsuccess.png"));
        public static final /* enum */ SeverityType INFO = new SeverityType(new ResourceLocation("avocado/notifications/info.png"));
        public static final /* enum */ SeverityType WARNING = new SeverityType(new ResourceLocation("avocado/notifications/warning.png"));
        public static final /* enum */ SeverityType ERROR = new SeverityType(new ResourceLocation("avocado/notifications/error.png"));
        private static final /* synthetic */ SeverityType[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        private SeverityType(ResourceLocation path) {
            this.path = path;
        }

        @NotNull
        public final ResourceLocation getPath() {
            return this.path;
        }

        public static SeverityType[] values() {
            return (SeverityType[])$VALUES.clone();
        }

        public static SeverityType valueOf(String value) {
            return Enum.valueOf(SeverityType.class, value);
        }

        @NotNull
        public static EnumEntries<SeverityType> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = severityTypeArray = new SeverityType[]{SeverityType.SUCCESS, SeverityType.RED_SUCCESS, SeverityType.INFO, SeverityType.WARNING, SeverityType.ERROR};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

