/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aBA\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0014J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "Lnet/ccbluex/avocado/config/Configurable;", "owner", "name", "", "index", "", "applyMax", "", "generalApply", "Lkotlin/Function0;", "<init>", "(Lnet/ccbluex/avocado/config/Configurable;Ljava/lang/String;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;)V", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "max", "colors", "Lnet/ccbluex/avocado/config/ColorValue;", "color", "Ljava/awt/Color;", "a", "with", "r", "g", "b", "Companion", "Avocado"})
public final class ColorSettingsInteger
extends Configurable {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final Integer index;
    private final int max;
    @NotNull
    private final ColorValue colors;

    public ColorSettingsInteger(@NotNull Configurable owner, @Nullable String name, @Nullable Integer index, boolean applyMax, @NotNull Function0<Boolean> generalApply) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(generalApply, "generalApply");
        String string = name;
        if (string == null) {
            string = "Color";
        }
        super(string);
        this.index = index;
        this.max = applyMax ? 255 : 0;
        Configurable configurable = this;
        String string2 = this.getName();
        Object object = this.index;
        if (object == null) {
            object = "";
        }
        Value value = Configurable.color$default(configurable, string2 + object, new Color(this.max, this.max, this.max, 255), false, () -> ColorSettingsInteger.colors$lambda$1(generalApply), 4, null).subjective();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type net.ccbluex.avocado.config.ColorValue");
        this.colors = (ColorValue)value;
        owner.addValue(this.colors);
    }

    public /* synthetic */ ColorSettingsInteger(Configurable configurable, String string, Integer n, boolean bl, Function0 function0, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            string = null;
        }
        if ((n2 & 4) != 0) {
            n = null;
        }
        if ((n2 & 8) != 0) {
            bl = false;
        }
        if ((n2 & 0x10) != 0) {
            function0 = ColorSettingsInteger::_init_$lambda$0;
        }
        this(configurable, string, n, bl, function0);
    }

    @Nullable
    public final Integer getIndex() {
        return this.index;
    }

    @NotNull
    public final Color color(int a2) {
        return ColorUtils.INSTANCE.withAlpha(this.color(), a2);
    }

    public static /* synthetic */ Color color$default(ColorSettingsInteger colorSettingsInteger, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = colorSettingsInteger.colors.selectedColor().getAlpha();
        }
        return colorSettingsInteger.color(n);
    }

    @NotNull
    public final Color color() {
        return this.colors.selectedColor();
    }

    @NotNull
    public final ColorSettingsInteger with(int r, int g, int b2, int a2) {
        Color it = new Color(r, g, b2, a2);
        boolean bl = false;
        this.colors.setAndUpdateDefault(it);
        this.colors.setupSliders(it);
        return this;
    }

    public static /* synthetic */ ColorSettingsInteger with$default(ColorSettingsInteger colorSettingsInteger, int n, int n2, int n3, int n4, int n5, Object object) {
        if ((n5 & 1) != 0) {
            n = colorSettingsInteger.color().getRed();
        }
        if ((n5 & 2) != 0) {
            n2 = colorSettingsInteger.color().getGreen();
        }
        if ((n5 & 4) != 0) {
            n3 = colorSettingsInteger.color().getBlue();
        }
        if ((n5 & 8) != 0) {
            n4 = colorSettingsInteger.color().getAlpha();
        }
        return colorSettingsInteger.with(n, n2, n3, n4);
    }

    @NotNull
    public final ColorSettingsInteger with(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        return this.with(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    private static final boolean _init_$lambda$0() {
        return true;
    }

    private static final boolean colors$lambda$1(Function0 $generalApply) {
        return (Boolean)$generalApply.invoke();
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0014\b\u0006\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\u0010H\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger$Companion;", "", "<init>", "()V", "create", "", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "owner", "Lnet/ccbluex/avocado/config/Configurable;", "name", "", "colors", "", "applyMax", "", "generalApply", "Lkotlin/Function1;", "Avocado"})
    @SourceDebugExtension(value={"SMAP\nColorSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsInteger$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1557#2:92\n1628#2,3:93\n*S KotlinDebug\n*F\n+ 1 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsInteger$Companion\n*L\n75#1:92\n75#1:93,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final List<ColorSettingsInteger> create(@NotNull Configurable owner, @NotNull String name, int colors, boolean applyMax, @NotNull Function1<? super Integer, Boolean> generalApply) {
            void $this$mapTo$iv$iv;
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(generalApply, "generalApply");
            boolean $i$f$create = false;
            Iterable $this$map$iv = new IntRange(1, colors);
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            Iterator iterator2 = $this$mapTo$iv$iv.iterator();
            while (iterator2.hasNext()) {
                void it;
                int item$iv$iv;
                int n = item$iv$iv = ((IntIterator)iterator2).nextInt();
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(new ColorSettingsInteger(owner, name, (int)it, applyMax, new Function0<Boolean>(generalApply, (int)it){
                    final /* synthetic */ Function1<Integer, Boolean> $generalApply;
                    final /* synthetic */ int $it;
                    {
                        this.$generalApply = $generalApply;
                        this.$it = $it;
                    }

                    public final Boolean invoke() {
                        return this.$generalApply.invoke(this.$it);
                    }
                }));
            }
            return (List)destination$iv$iv;
        }

        /*
         * WARNING - void declaration
         */
        public static /* synthetic */ List create$default(Companion $this, Configurable owner, String name, int colors, boolean applyMax, Function1 generalApply, int n, Object object) {
            void $this$mapTo$iv$iv;
            if ((n & 8) != 0) {
                applyMax = false;
            }
            if ((n & 0x10) != 0) {
                generalApply = create.1.INSTANCE;
            }
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(generalApply, "generalApply");
            boolean $i$f$create = false;
            Iterable $this$map$iv = new IntRange(1, colors);
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            Iterator iterator2 = $this$mapTo$iv$iv.iterator();
            while (iterator2.hasNext()) {
                void it;
                int item$iv$iv;
                int n2 = item$iv$iv = ((IntIterator)iterator2).nextInt();
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(new ColorSettingsInteger(owner, name, (int)it, applyMax, new /* invalid duplicate definition of identical inner class */));
            }
            return (List)destination$iv$iv;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

