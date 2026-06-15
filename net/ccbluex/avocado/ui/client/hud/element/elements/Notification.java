/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notifications;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.render.RenderUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 42\u00020\u0001:\u000245B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\u001e\u0010.\u001a\u00020/2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u000203R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b%\u0010\fR\u000e\u0010&\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020)X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-\u00a8\u00066"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notification;", "", "title", "", "description", "delay", "", "severityType", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notifications$SeverityType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLnet/ccbluex/avocado/ui/client/hud/element/elements/Notifications$SeverityType;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getSeverityType", "()Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notifications$SeverityType;", "setSeverityType", "(Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notifications$SeverityType;)V", "x", "", "getX", "()F", "setX", "(F)V", "y", "getY", "setY", "textLength", "", "getTextLength", "()I", "setTextLength", "(I)V", "longestString", "getLongestString", "stay", "fadeStep", "fadeState", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notification$FadeState;", "getFadeState", "()Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notification$FadeState;", "setFadeState", "(Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notification$FadeState;)V", "replaceModuleNotification", "", "drawNotification", "", "element", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notifications;", "Companion", "FadeState", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNotifications.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Notifications.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Notification\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,237:1\n13757#2,14:238\n1010#3,2:252\n*S KotlinDebug\n*F\n+ 1 Notifications.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/Notification\n*L\n110#1:238,14\n133#1:252,2\n*E\n"})
public final class Notification {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private String title;
    @NotNull
    private String description;
    private final long delay;
    @NotNull
    private Notifications.SeverityType severityType;
    private float x;
    private float y;
    private int textLength;
    private long stay;
    private float fadeStep;
    @NotNull
    private FadeState fadeState;
    private static int maxTextLength;
    public static final int MAX_HEIGHT = 32;
    public static final int ICON_SIZE = 24;

    public Notification(@NotNull String title, @NotNull String description, long delay, @NotNull Notifications.SeverityType severityType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter((Object)severityType, "severityType");
        this.title = title;
        this.description = description;
        this.delay = delay;
        this.severityType = severityType;
        Notification notification = (Notification)CollectionsKt.lastOrNull((List)HUD.INSTANCE.getNotifications());
        this.y = (notification != null ? notification.y : 0.0f) + (float)64;
        this.stay = this.delay;
        this.fadeState = FadeState.IN;
        this.textLength = Fonts.INSTANCE.getFontProductSans45().getStringWidth(this.getLongestString());
        maxTextLength = Math.max(maxTextLength, this.textLength);
    }

    public /* synthetic */ Notification(String string, String string2, long l, Notifications.SeverityType severityType, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            l = 2000L;
        }
        if ((n & 8) != 0) {
            severityType = Notifications.SeverityType.INFO;
        }
        this(string, string2, l, severityType);
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.title = string;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.description = string;
    }

    @NotNull
    public final Notifications.SeverityType getSeverityType() {
        return this.severityType;
    }

    public final void setSeverityType(@NotNull Notifications.SeverityType severityType) {
        Intrinsics.checkNotNullParameter((Object)severityType, "<set-?>");
        this.severityType = severityType;
    }

    public final float getX() {
        return this.x;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final float getY() {
        return this.y;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final int getTextLength() {
        return this.textLength;
    }

    public final void setTextLength(int n) {
        this.textLength = n;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String getLongestString() {
        void v0;
        void $this$maxBy$iv;
        String[] stringArray = new String[]{this.title, this.description};
        boolean $i$f$maxByOrThrow = false;
        if (((void)$this$maxBy$iv).length == 0) {
            throw new NoSuchElementException();
        }
        void maxElem$iv = $this$maxBy$iv[0];
        int lastIndex$iv = ArraysKt.getLastIndex($this$maxBy$iv);
        if (lastIndex$iv == 0) {
            v0 = maxElem$iv;
        } else {
            void var3_3;
            void it = maxElem$iv;
            boolean bl = false;
            int maxValue$iv = Fonts.INSTANCE.getFontProductSans45().getStringWidth((String)it);
            int i$iv = 1;
            if (i$iv <= lastIndex$iv) {
                while (true) {
                    void e$iv;
                    void it2 = e$iv = $this$maxBy$iv[i$iv];
                    $i$a$-maxByOrThrow-Notification$longestString$1 = false;
                    int v$iv = Fonts.INSTANCE.getFontProductSans45().getStringWidth((String)it2);
                    if (maxValue$iv < v$iv) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                    if (i$iv == lastIndex$iv) break;
                    ++i$iv;
                }
            }
            v0 = var3_3;
        }
        return v0;
    }

    @NotNull
    public final FadeState getFadeState() {
        return this.fadeState;
    }

    public final void setFadeState(@NotNull FadeState fadeState) {
        Intrinsics.checkNotNullParameter((Object)fadeState, "<set-?>");
        this.fadeState = fadeState;
    }

    public final void replaceModuleNotification(@NotNull String title, @NotNull String description, @NotNull Notifications.SeverityType severityType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter((Object)severityType, "severityType");
        if (this.fadeState.ordinal() > 1) {
            return;
        }
        this.stay = this.delay;
        this.severityType = severityType;
        this.title = title;
        this.description = description;
        this.textLength = Fonts.INSTANCE.getFontProductSans45().getStringWidth(this.getLongestString());
        maxTextLength = Math.max(this.textLength, maxTextLength);
        List $this$sortBy$iv = HUD.INSTANCE.getNotifications();
        boolean $i$f$sortBy = false;
        if ($this$sortBy$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortBy$iv, new Comparator(){

                public final int compare(T a2, T b2) {
                    Notification it = (Notification)a2;
                    boolean bl = false;
                    Comparable comparable = Long.valueOf(Notification.access$getStay$p(it));
                    it = (Notification)b2;
                    Comparable comparable2 = comparable;
                    bl = false;
                    return ComparisonsKt.compareValues(comparable2, Notification.access$getStay$p(it));
                }
            });
        }
    }

    public final boolean drawNotification(@NotNull Notifications element) {
        Intrinsics.checkNotNullParameter(element, "element");
        float notificationWidth = (float)(maxTextLength + 24) + 16.0f;
        float extraSpace = 4.0f;
        float currentX = switch (WhenMappings.$EnumSwitchMapping$0[this.fadeState.ordinal()]) {
            case 1 -> {
                String[] var7_4 = new String[]{"InOnly", "Both"};
                if (ArraysKt.contains(var7_4, element.getHorizontalFade())) {
                    yield this.x;
                }
                yield notificationWidth;
            }
            case 2 -> {
                String[] var7_4 = new String[]{"OutOnly", "Both"};
                if (ArraysKt.contains(var7_4, element.getHorizontalFade())) {
                    yield this.x;
                }
                yield notificationWidth;
            }
            default -> this.x;
        };
        RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, 0.0f, -this.y - (float)32, -currentX - extraSpace, -this.y, element.getColor().getRGB(), element.getRoundRadius(), null, 64, null);
        if (element.getRenderBorder()) {
            RenderUtils.INSTANCE.drawRoundedBorder(0.0f, -this.y - (float)32, -currentX - extraSpace, -this.y, element.getBorderWidth(), element.getBorderColor().getRGB(), element.getRoundRadius());
        }
        float nearTopSpot = -this.y - (float)32 + (float)10;
        Fonts.INSTANCE.getFontProductSans45().drawString(this.title, 32.0f - currentX, nearTopSpot - (float)5, Color.WHITE.getRGB());
        Fonts.INSTANCE.getFontProductSans40().drawString(this.description, 32.0f - currentX, nearTopSpot + (float)Fonts.INSTANCE.getFontProductSans45().getFontHeight() - (float)2, Integer.MAX_VALUE);
        RenderUtils.drawImage$default(RenderUtils.INSTANCE, this.severityType.getPath(), Float.valueOf(-currentX + (float)2), Float.valueOf(-this.y - (float)32 + (float)4), 24, 24, null, element.getRoundRadius(), 32, null);
        int delta = RenderUtils.INSTANCE.getDeltaTime();
        switch (WhenMappings.$EnumSwitchMapping$0[this.fadeState.ordinal()]) {
            case 1: {
                if (this.x < notificationWidth) {
                    this.x += (float)delta;
                }
                if (this.x >= notificationWidth) {
                    this.fadeState = FadeState.STAY;
                    this.x = notificationWidth;
                    this.fadeStep = notificationWidth;
                }
                this.stay = this.delay;
                break;
            }
            case 3: {
                if (this.textLength != maxTextLength) {
                    maxTextLength = Math.max(this.textLength, maxTextLength);
                    this.fadeStep = this.x = (float)(maxTextLength + 24) + 16.0f;
                }
                this.stay -= (long)delta;
                if (this.stay > 0L) break;
                this.fadeState = FadeState.OUT;
                break;
            }
            case 2: {
                if (this.x > 0.0f) {
                    this.x -= (float)delta;
                    this.y -= (float)delta / 4.0f;
                    break;
                }
                this.fadeState = FadeState.END;
                break;
            }
            case 4: {
                return true;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return false;
    }

    public static final /* synthetic */ long access$getStay$p(Notification $this) {
        return $this.stay;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nJ \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nJ \u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nJ \u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notification$Companion;", "", "<init>", "()V", "informative", "Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notification;", "title", "", "message", "delay", "", "Lnet/ccbluex/avocado/features/module/Module;", "error", "warning", "maxTextLength", "", "getMaxTextLength", "()I", "setMaxTextLength", "(I)V", "MAX_HEIGHT", "ICON_SIZE", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Notification informative(@NotNull String title, @NotNull String message, long delay) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Notification(title, message, delay, Notifications.SeverityType.INFO);
        }

        public static /* synthetic */ Notification informative$default(Companion companion, String string, String string2, long l, int n, Object object) {
            if ((n & 4) != 0) {
                l = 2000L;
            }
            return companion.informative(string, string2, l);
        }

        @NotNull
        public final Notification informative(@NotNull Module title, @NotNull String message, long delay) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Notification(title.getSpacedName(), message, delay, Notifications.SeverityType.INFO);
        }

        public static /* synthetic */ Notification informative$default(Companion companion, Module module, String string, long l, int n, Object object) {
            if ((n & 4) != 0) {
                l = 2000L;
            }
            return companion.informative(module, string, l);
        }

        @NotNull
        public final Notification error(@NotNull Module title, @NotNull String message, long delay) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Notification(title.getSpacedName(), message, delay, Notifications.SeverityType.ERROR);
        }

        public static /* synthetic */ Notification error$default(Companion companion, Module module, String string, long l, int n, Object object) {
            if ((n & 4) != 0) {
                l = 2000L;
            }
            return companion.error(module, string, l);
        }

        @NotNull
        public final Notification warning(@NotNull Module title, @NotNull String message, long delay) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Notification(title.getSpacedName(), message, delay, Notifications.SeverityType.WARNING);
        }

        public static /* synthetic */ Notification warning$default(Companion companion, Module module, String string, long l, int n, Object object) {
            if ((n & 4) != 0) {
                l = 2000L;
            }
            return companion.warning(module, string, l);
        }

        public final int getMaxTextLength() {
            return maxTextLength;
        }

        public final void setMaxTextLength(int n) {
            maxTextLength = n;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Notification$FadeState;", "", "<init>", "(Ljava/lang/String;I)V", "IN", "STAY", "OUT", "END", "Avocado"})
    public static final class FadeState
    extends Enum<FadeState> {
        public static final /* enum */ FadeState IN = new FadeState();
        public static final /* enum */ FadeState STAY = new FadeState();
        public static final /* enum */ FadeState OUT = new FadeState();
        public static final /* enum */ FadeState END = new FadeState();
        private static final /* synthetic */ FadeState[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static FadeState[] values() {
            return (FadeState[])$VALUES.clone();
        }

        public static FadeState valueOf(String value) {
            return Enum.valueOf(FadeState.class, value);
        }

        @NotNull
        public static EnumEntries<FadeState> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = fadeStateArray = new FadeState[]{FadeState.IN, FadeState.STAY, FadeState.OUT, FadeState.END};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[FadeState.values().length];
            try {
                nArray[FadeState.IN.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[FadeState.OUT.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[FadeState.STAY.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[FadeState.END.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

