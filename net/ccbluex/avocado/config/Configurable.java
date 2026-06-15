/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BlockValue;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.utils.io.JsonObjectBuilder;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u000b\u001a\u00020\u00002\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0001J\u0018\u0010\r\u001a\u00020\u00002\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u000eJ(\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0011\"\u000e\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00110\u0001*\u0002H\u0010H\u0086\u0002\u00a2\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0014H\u0014J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\u001c\u0010\u0018\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u0004H\u0014J<\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!JD\u0010#\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020%2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020%0&2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!J;\u0010'\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040)2\u0006\u0010\f\u001a\u00020\u00042\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!\u00a2\u0006\u0002\u0010*J(\u0010+\u001a\u00020,2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u001c2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!J(\u0010-\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020/2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!J(\u0010\u0019\u001a\u0002002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!J(\u00101\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\"2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!J<\u00103\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!JJ\u00105\u001a\u0002062\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020%0&2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020%0&2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!J2\u00107\u001a\u0002082\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u0002092\b\b\u0002\u0010:\u001a\u00020\"2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!J2\u00107\u001a\u0002082\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u001c2\b\b\u0002\u0010:\u001a\u00020\"2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!R\u001b\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\b8F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006;"}, d2={"Lnet/ccbluex/avocado/config/Configurable;", "Lnet/ccbluex/avocado/config/Value;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "values", "", "getValues", "()Ljava/util/List;", "addValue", "value", "addValues", "", "unaryPlus", "V", "T", "(Lnet/ccbluex/avocado/config/Value;)Lnet/ccbluex/avocado/config/Value;", "toJson", "Lcom/google/gson/JsonElement;", "fromJsonF", "element", "toText", "fromTextF", "text", "int", "Lnet/ccbluex/avocado/config/IntValue;", "", "range", "Lkotlin/ranges/IntRange;", "suffix", "isSupported", "Lkotlin/Function0;", "", "float", "Lnet/ccbluex/avocado/config/FloatValue;", "", "Lkotlin/ranges/ClosedFloatingPointRange;", "choices", "Lnet/ccbluex/avocado/config/ListValue;", "", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lnet/ccbluex/avocado/config/ListValue;", "block", "Lnet/ccbluex/avocado/config/BlockValue;", "font", "Lnet/ccbluex/avocado/config/FontValue;", "Lnet/minecraft/client/gui/FontRenderer;", "Lnet/ccbluex/avocado/config/TextValue;", "boolean", "Lnet/ccbluex/avocado/config/BoolValue;", "intRange", "Lnet/ccbluex/avocado/config/IntRangeValue;", "floatRange", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "color", "Lnet/ccbluex/avocado/config/ColorValue;", "Ljava/awt/Color;", "rainbow", "Avocado"})
@SourceDebugExtension(value={"SMAP\nConfigurable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Configurable.kt\nnet/ccbluex/avocado/config/Configurable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n*L\n1#1,134:1\n1863#2,2:135\n1#3:137\n71#4:138\n*S KotlinDebug\n*F\n+ 1 Configurable.kt\nnet/ccbluex/avocado/config/Configurable\n*L\n33#1:135,2\n38#1:138\n*E\n"})
public class Configurable
extends Value<List<Value<?>>> {
    public Configurable(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        super(name, new ArrayList(), null, null, 12, null);
    }

    @NotNull
    public final List<Value<?>> getValues() {
        return (List)this.get();
    }

    @NotNull
    public final Configurable addValue(@NotNull Value<?> value) {
        Configurable configurable;
        Intrinsics.checkNotNullParameter(value, "value");
        Configurable $this$addValue_u24lambda_u240 = configurable = this;
        boolean bl = false;
        ((List)$this$addValue_u24lambda_u240.get()).add(value);
        value.setOwner($this$addValue_u24lambda_u240);
        return configurable;
    }

    @NotNull
    public final Configurable addValues(@NotNull Collection<? extends Value<?>> values2) {
        Configurable configurable;
        Intrinsics.checkNotNullParameter(values2, "values");
        Configurable $this$addValues_u24lambda_u242 = configurable = this;
        boolean bl = false;
        ((List)$this$addValues_u24lambda_u242.get()).addAll(values2);
        Iterable $this$forEach$iv = values2;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Value it = (Value)element$iv;
            boolean bl2 = false;
            it.setOwner($this$addValues_u24lambda_u242);
        }
        return configurable;
    }

    @NotNull
    public final <T, V extends Value<T>> V unaryPlus(@NotNull V $this$unaryPlus) {
        V v;
        Intrinsics.checkNotNullParameter($this$unaryPlus, "<this>");
        V p0 = v = $this$unaryPlus;
        boolean bl = false;
        this.addValue(p0);
        return v;
    }

    @Override
    @NotNull
    public JsonElement toJson() {
        JsonObjectBuilder jsonObjectBuilder;
        boolean $i$f$json = false;
        JsonObjectBuilder $this$toJson_u24lambda_u243 = jsonObjectBuilder = new JsonObjectBuilder();
        boolean bl = false;
        for (Value<?> value : this.getValues()) {
            if (value.getExcluded()) continue;
            $this$toJson_u24lambda_u243.to(value.getName(), (Object)value.toJson());
        }
        return jsonObjectBuilder.build();
    }

    @Override
    @Nullable
    protected List<Value<?>> fromJsonF(@NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        JsonObject cfr_ignored_0 = (JsonObject)element;
        List values2 = (List)this.get();
        for (Map.Entry<String, JsonElement> entry : ((JsonObject)element).entrySet()) {
            Object v0;
            JsonElement value;
            block2: {
                Intrinsics.checkNotNull(entry);
                String valueName = entry.getKey();
                value = entry.getValue();
                Iterable iterable = values2;
                for (Object t : iterable) {
                    Value it = (Value)t;
                    boolean bl = false;
                    if (!StringsKt.equals(it.getName(), valueName, true)) continue;
                    v0 = t;
                    break block2;
                }
                v0 = null;
            }
            Value value2 = v0;
            if (value2 == null) continue;
            Intrinsics.checkNotNull(value);
            value2.fromJson(value);
        }
        return values2;
    }

    @Override
    @NotNull
    public String toText() {
        String string = "Not yet implemented";
        throw new NotImplementedError("An operation is not implemented: " + string);
    }

    @Override
    @Nullable
    protected List<Value<?>> fromTextF(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = "Not yet implemented";
        throw new NotImplementedError("An operation is not implemented: " + string);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final IntValue int(@NotNull String name, int value, @NotNull IntRange range, @Nullable String suffix, @Nullable Function0<Boolean> isSupported) {
        IntValue intValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(range, "range");
        IntValue intValue2 = intValue = new IntValue(name, value, range, suffix);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$int_u24lambda_u246;
            $this$int_u24lambda_u246.setSupport(arg_0 -> Configurable.int$lambda$6$lambda$5(isSupported, arg_0));
        }
        return (IntValue)configurable.unaryPlus((Value)intValue);
    }

    public static /* synthetic */ IntValue int$default(Configurable configurable, String string, int n, IntRange intRange, String string2, Function0 function0, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: int");
        }
        if ((n2 & 8) != 0) {
            string2 = null;
        }
        if ((n2 & 0x10) != 0) {
            function0 = null;
        }
        return configurable.int(string, n, intRange, string2, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final FloatValue float(@NotNull String name, float value, @NotNull ClosedFloatingPointRange<Float> range, @Nullable String suffix, @Nullable Function0<Boolean> isSupported) {
        FloatValue floatValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(range, "range");
        FloatValue floatValue2 = floatValue = new FloatValue(name, value, range, suffix);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$float_u24lambda_u248;
            $this$float_u24lambda_u248.setSupport(arg_0 -> Configurable.float$lambda$8$lambda$7(isSupported, arg_0));
        }
        return (FloatValue)configurable.unaryPlus((Value)floatValue);
    }

    public static /* synthetic */ FloatValue float$default(Configurable configurable, String string, float f, ClosedFloatingPointRange closedFloatingPointRange, String string2, Function0 function0, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: float");
        }
        if ((n & 4) != 0) {
            closedFloatingPointRange = RangesKt.rangeTo(0.0f, Float.MAX_VALUE);
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            function0 = null;
        }
        return configurable.float(string, f, closedFloatingPointRange, string2, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final ListValue choices(@NotNull String name, @NotNull String[] values2, @NotNull String value, @Nullable Function0<Boolean> isSupported) {
        ListValue listValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values2, "values");
        Intrinsics.checkNotNullParameter(value, "value");
        ListValue listValue2 = listValue = new ListValue(name, values2, value);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$choices_u24lambda_u2410;
            $this$choices_u24lambda_u2410.setSupport(arg_0 -> Configurable.choices$lambda$10$lambda$9(isSupported, arg_0));
        }
        return (ListValue)configurable.unaryPlus((Value)listValue);
    }

    public static /* synthetic */ ListValue choices$default(Configurable configurable, String string, String[] stringArray, String string2, Function0 function0, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: choices");
        }
        if ((n & 8) != 0) {
            function0 = null;
        }
        return configurable.choices(string, stringArray, string2, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final BlockValue block(@NotNull String name, int value, @Nullable Function0<Boolean> isSupported) {
        BlockValue blockValue;
        Intrinsics.checkNotNullParameter(name, "name");
        BlockValue blockValue2 = blockValue = new BlockValue(name, value, null, 4, null);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$block_u24lambda_u2412;
            $this$block_u24lambda_u2412.setSupport(arg_0 -> Configurable.block$lambda$12$lambda$11(isSupported, arg_0));
        }
        return (BlockValue)configurable.unaryPlus((Value)blockValue);
    }

    public static /* synthetic */ BlockValue block$default(Configurable configurable, String string, int n, Function0 function0, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: block");
        }
        if ((n2 & 4) != 0) {
            function0 = null;
        }
        return configurable.block(string, n, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final FontValue font(@NotNull String name, @NotNull FontRenderer value, @Nullable Function0<Boolean> isSupported) {
        FontValue fontValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        FontValue fontValue2 = fontValue = new FontValue(name, value);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$font_u24lambda_u2414;
            $this$font_u24lambda_u2414.setSupport(arg_0 -> Configurable.font$lambda$14$lambda$13(isSupported, arg_0));
        }
        return (FontValue)configurable.unaryPlus((Value)fontValue);
    }

    public static /* synthetic */ FontValue font$default(Configurable configurable, String string, FontRenderer fontRenderer, Function0 function0, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: font");
        }
        if ((n & 4) != 0) {
            function0 = null;
        }
        return configurable.font(string, fontRenderer, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final TextValue text(@NotNull String name, @NotNull String value, @Nullable Function0<Boolean> isSupported) {
        TextValue textValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        TextValue textValue2 = textValue = new TextValue(name, value);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$text_u24lambda_u2416;
            $this$text_u24lambda_u2416.setSupport(arg_0 -> Configurable.text$lambda$16$lambda$15(isSupported, arg_0));
        }
        return (TextValue)configurable.unaryPlus((Value)textValue);
    }

    public static /* synthetic */ TextValue text$default(Configurable configurable, String string, String string2, Function0 function0, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: text");
        }
        if ((n & 4) != 0) {
            function0 = null;
        }
        return configurable.text(string, string2, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final BoolValue boolean(@NotNull String name, boolean value, @Nullable Function0<Boolean> isSupported) {
        BoolValue boolValue;
        Intrinsics.checkNotNullParameter(name, "name");
        BoolValue boolValue2 = boolValue = new BoolValue(name, value);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$boolean_u24lambda_u2418;
            $this$boolean_u24lambda_u2418.setSupport(arg_0 -> Configurable.boolean$lambda$18$lambda$17(isSupported, arg_0));
        }
        return (BoolValue)configurable.unaryPlus((Value)boolValue);
    }

    public static /* synthetic */ BoolValue boolean$default(Configurable configurable, String string, boolean bl, Function0 function0, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: boolean");
        }
        if ((n & 4) != 0) {
            function0 = null;
        }
        return configurable.boolean(string, bl, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final IntRangeValue intRange(@NotNull String name, @NotNull IntRange value, @NotNull IntRange range, @Nullable String suffix, @Nullable Function0<Boolean> isSupported) {
        IntRangeValue intRangeValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        IntRangeValue intRangeValue2 = intRangeValue = new IntRangeValue(name, value, range, suffix);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$intRange_u24lambda_u2420;
            $this$intRange_u24lambda_u2420.setSupport(arg_0 -> Configurable.intRange$lambda$20$lambda$19(isSupported, arg_0));
        }
        return (IntRangeValue)configurable.unaryPlus((Value)intRangeValue);
    }

    public static /* synthetic */ IntRangeValue intRange$default(Configurable configurable, String string, IntRange intRange, IntRange intRange2, String string2, Function0 function0, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: intRange");
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            function0 = null;
        }
        return configurable.intRange(string, intRange, intRange2, string2, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final FloatRangeValue floatRange(@NotNull String name, @NotNull ClosedFloatingPointRange<Float> value, @NotNull ClosedFloatingPointRange<Float> range, @Nullable String suffix, @Nullable Function0<Boolean> isSupported) {
        FloatRangeValue floatRangeValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        FloatRangeValue floatRangeValue2 = floatRangeValue = new FloatRangeValue(name, value, range, suffix);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$floatRange_u24lambda_u2422;
            $this$floatRange_u24lambda_u2422.setSupport(arg_0 -> Configurable.floatRange$lambda$22$lambda$21(isSupported, arg_0));
        }
        return (FloatRangeValue)configurable.unaryPlus((Value)floatRangeValue);
    }

    public static /* synthetic */ FloatRangeValue floatRange$default(Configurable configurable, String string, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, String string2, Function0 function0, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: floatRange");
        }
        if ((n & 4) != 0) {
            closedFloatingPointRange2 = RangesKt.rangeTo(0.0f, Float.MAX_VALUE);
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            function0 = null;
        }
        return configurable.floatRange(string, closedFloatingPointRange, closedFloatingPointRange2, string2, function0);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final ColorValue color(@NotNull String name, @NotNull Color value, boolean rainbow, @Nullable Function0<Boolean> isSupported) {
        ColorValue colorValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        ColorValue colorValue2 = colorValue = new ColorValue(name, value, rainbow);
        Configurable configurable = this;
        boolean bl = false;
        if (isSupported != null) {
            void $this$color_u24lambda_u2424;
            $this$color_u24lambda_u2424.setSupport(arg_0 -> Configurable.color$lambda$24$lambda$23(isSupported, arg_0));
        }
        return (ColorValue)configurable.unaryPlus((Value)colorValue);
    }

    public static /* synthetic */ ColorValue color$default(Configurable configurable, String string, Color color, boolean bl, Function0 function0, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: color");
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            function0 = null;
        }
        return configurable.color(string, color, bl, (Function0<Boolean>)function0);
    }

    @NotNull
    public final ColorValue color(@NotNull String name, int value, boolean rainbow, @Nullable Function0<Boolean> isSupported) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.color(name, new Color(value, true), rainbow, isSupported);
    }

    public static /* synthetic */ ColorValue color$default(Configurable configurable, String string, int n, boolean bl, Function0 function0, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: color");
        }
        if ((n2 & 4) != 0) {
            bl = false;
        }
        if ((n2 & 8) != 0) {
            function0 = null;
        }
        return configurable.color(string, n, bl, (Function0<Boolean>)function0);
    }

    private static final boolean int$lambda$6$lambda$5(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean float$lambda$8$lambda$7(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean choices$lambda$10$lambda$9(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean block$lambda$12$lambda$11(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean font$lambda$14$lambda$13(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean text$lambda$16$lambda$15(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean boolean$lambda$18$lambda$17(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean intRange$lambda$20$lambda$19(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean floatRange$lambda$22$lambda$21(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }

    private static final boolean color$lambda$24$lambda$23(Function0 $isSupported, boolean it) {
        return (Boolean)$isSupported.invoke();
    }
}

