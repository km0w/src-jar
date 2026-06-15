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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.utils.render.ColorSettingsFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B3\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0004\b\n\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00118FX\u0086\u0084\u0002\u00a2\u0006\f\u001a\u0004\b\u0015\u0010\u0016*\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat;", "Lnet/ccbluex/avocado/config/Configurable;", "owner", "name", "", "index", "", "generalApply", "Lkotlin/Function0;", "", "<init>", "(Lnet/ccbluex/avocado/config/Configurable;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "colors", "Lnet/ccbluex/avocado/config/Value;", "Ljava/awt/Color;", "color", "getColor$delegate", "(Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat;)Ljava/lang/Object;", "getColor", "()Ljava/awt/Color;", "Companion", "Avocado"})
public final class ColorSettingsFloat
extends Configurable {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @Nullable
    private final Integer index;
    @NotNull
    private final Value<Color> colors;

    public ColorSettingsFloat(@NotNull Configurable owner, @NotNull String name, @Nullable Integer index, @NotNull Function0<Boolean> generalApply) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(generalApply, "generalApply");
        super(name);
        this.index = index;
        Configurable configurable = this;
        Object object = this.index;
        if (object == null) {
            object = "Color";
        }
        String string = name + object;
        Integer n = this.index;
        this.colors = Configurable.color$default(configurable, string, switch (n != null ? n : 0) {
            case 1 -> new Color(0, 255, 163);
            case 2 -> new Color(0, 224, 255);
            case 3 -> new Color(0, 133, 255);
            case 4 -> new Color(0, 163, 255);
            default -> new Color(255, 255, 255);
        }, false, () -> ColorSettingsFloat.colors$lambda$1(generalApply), 4, null).subjective();
        owner.addValue(this.colors);
    }

    public /* synthetic */ ColorSettingsFloat(Configurable configurable, String string, Integer n, Function0 function0, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            n = null;
        }
        if ((n2 & 8) != 0) {
            function0 = ColorSettingsFloat::_init_$lambda$0;
        }
        this(configurable, string, n, function0);
    }

    @Nullable
    public final Integer getIndex() {
        return this.index;
    }

    @NotNull
    public final Color getColor() {
        return this.colors.getValue(this, $$delegatedProperties[0]);
    }

    private static Object getColor$delegate(ColorSettingsFloat colorSettingsFloat) {
        return colorSettingsFloat.colors;
    }

    private static final boolean _init_$lambda$0() {
        return true;
    }

    private static final boolean colors$lambda$1(Function0 $generalApply) {
        return (Boolean)$generalApply.invoke();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ColorSettingsFloat.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0014\b\u0006\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat$Companion;", "", "<init>", "()V", "create", "", "Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat;", "owner", "Lnet/ccbluex/avocado/config/Configurable;", "name", "", "colors", "", "generalApply", "Lkotlin/Function1;", "", "Avocado"})
    @SourceDebugExtension(value={"SMAP\nColorSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsFloat$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1557#2:92\n1628#2,3:93\n*S KotlinDebug\n*F\n+ 1 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsFloat$Companion\n*L\n36#1:92\n36#1:93,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final List<ColorSettingsFloat> create(@NotNull Configurable owner, @NotNull String name, int colors, @NotNull Function1<? super Integer, Boolean> generalApply) {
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
                collection.add(new ColorSettingsFloat(owner, name, (int)it, new Function0<Boolean>(generalApply, (int)it){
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
        public static /* synthetic */ List create$default(Companion $this, Configurable owner, String name, int colors, Function1 generalApply, int n, Object object) {
            void $this$mapTo$iv$iv;
            if ((n & 4) != 0) {
                colors = 9;
            }
            if ((n & 8) != 0) {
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
                collection.add(new ColorSettingsFloat(owner, name, (int)it, new /* invalid duplicate definition of identical inner class */));
            }
            return (List)destination$iv$iv;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

