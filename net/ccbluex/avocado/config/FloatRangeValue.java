/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.RangeSlider;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.utils.io.JsonArrayBuilder;
import net.ccbluex.avocado.utils.kotlin.CollectionExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\t\u0010\nJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0016J\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u001aH\u0014J\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0006\u0010\u001f\u001a\u00020\u0016J\u0006\u0010 \u001a\u00020\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00108FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010!\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010&\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b'\u0010#\u00a8\u0006("}, d2={"Lnet/ccbluex/avocado/config/FloatRangeValue;", "Lnet/ccbluex/avocado/config/Value;", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "name", "", "value", "range", "suffix", "<init>", "(Ljava/lang/String;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Ljava/lang/String;)V", "getRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "validate", "newValue", "lastChosenSlider", "Lnet/ccbluex/avocado/config/RangeSlider;", "getLastChosenSlider", "()Lnet/ccbluex/avocado/config/RangeSlider;", "setLastChosenSlider", "(Lnet/ccbluex/avocado/config/RangeSlider;)V", "setFirst", "", "immediate", "setLast", "toJson", "Lcom/google/gson/JsonElement;", "fromJsonF", "element", "fromTextF", "text", "isMinimal", "isMaximal", "minimum", "getMinimum", "()F", "maximum", "getMaximum", "random", "getRandom", "Avocado"})
@SourceDebugExtension(value={"SMAP\nValues.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Values.kt\nnet/ccbluex/avocado/config/FloatRangeValue\n+ 2 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,457:1\n77#2:458\n1#3:459\n*S KotlinDebug\n*F\n+ 1 Values.kt\nnet/ccbluex/avocado/config/FloatRangeValue\n*L\n181#1:458\n*E\n"})
public final class FloatRangeValue
extends Value<ClosedFloatingPointRange<Float>> {
    @NotNull
    private final ClosedFloatingPointRange<Float> range;
    @Nullable
    private RangeSlider lastChosenSlider;
    private final float minimum;
    private final float maximum;

    public FloatRangeValue(@NotNull String name, @NotNull ClosedFloatingPointRange<Float> value, @NotNull ClosedFloatingPointRange<Float> range, @Nullable String suffix) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        super(name, value, suffix, null, 8, null);
        this.range = range;
        this.minimum = ((Number)this.range.getStart()).floatValue();
        this.maximum = ((Number)this.range.getEndInclusive()).floatValue();
    }

    public /* synthetic */ FloatRangeValue(String string, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            string2 = null;
        }
        this(string, closedFloatingPointRange, closedFloatingPointRange2, string2);
    }

    @NotNull
    public final ClosedFloatingPointRange<Float> getRange() {
        return this.range;
    }

    @Override
    @NotNull
    public ClosedFloatingPointRange<Float> validate(@NotNull ClosedFloatingPointRange<Float> newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return CollectionExtensionKt.coerceIn(newValue, this.range);
    }

    @Nullable
    public final RangeSlider getLastChosenSlider() {
        if (!Mouse.isButtonDown(0)) {
            this.lastChosenSlider = null;
        }
        return this.lastChosenSlider;
    }

    public final void setLastChosenSlider(@Nullable RangeSlider rangeSlider) {
        this.lastChosenSlider = rangeSlider;
    }

    public final boolean setFirst(float newValue, boolean immediate) {
        return this.set(RangesKt.rangeTo(newValue, ((Number)((ClosedFloatingPointRange)this.getValue()).getEndInclusive()).floatValue()), immediate);
    }

    public static /* synthetic */ boolean setFirst$default(FloatRangeValue floatRangeValue, float f, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        return floatRangeValue.setFirst(f, bl);
    }

    public final boolean setLast(float newValue, boolean immediate) {
        return this.set(RangesKt.rangeTo(((Number)((ClosedFloatingPointRange)this.getValue()).getStart()).floatValue(), newValue), immediate);
    }

    public static /* synthetic */ boolean setLast$default(FloatRangeValue floatRangeValue, float f, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        return floatRangeValue.setLast(f, bl);
    }

    @Override
    @NotNull
    public JsonElement toJson() {
        JsonArrayBuilder jsonArrayBuilder;
        boolean $i$f$jsonArray = false;
        JsonArrayBuilder $this$toJson_u24lambda_u240 = jsonArrayBuilder = new JsonArrayBuilder();
        boolean bl = false;
        $this$toJson_u24lambda_u240.unaryPlus(new JsonPrimitive((Number)((ClosedFloatingPointRange)this.getValue()).getStart()));
        $this$toJson_u24lambda_u240.unaryPlus(new JsonPrimitive((Number)((ClosedFloatingPointRange)this.getValue()).getEndInclusive()));
        return jsonArrayBuilder.build();
    }

    @Override
    @Nullable
    protected ClosedFloatingPointRange<Float> fromJsonF(@NotNull JsonElement element) {
        JsonArray jsonArray;
        block3: {
            block2: {
                JsonArray jsonArray2;
                Intrinsics.checkNotNullParameter(element, "element");
                jsonArray = element instanceof JsonArray ? (JsonArray)element : null;
                if (jsonArray == null) break block2;
                JsonArray it = jsonArray2 = jsonArray;
                boolean bl = false;
                jsonArray = it.size() == 2 ? jsonArray2 : null;
                if (jsonArray != null) break block3;
            }
            return null;
        }
        JsonArray array = jsonArray;
        return RangesKt.rangeTo(array.get(0).getAsFloat(), array.get(1).getAsFloat());
    }

    @Override
    @Nullable
    protected ClosedFloatingPointRange<Float> fromTextF(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Object object = new String[]{".."};
        Object it = object = StringsKt.split$default((CharSequence)text, (String[])object, false, 0, 6, null);
        boolean bl = false;
        Object object2 = it.size() == 2 ? object : null;
        if (object2 == null) {
            return null;
        }
        Object object3 = object2;
        String first2 = (String)object3.get(0);
        String last2 = (String)object3.get(1);
        return RangesKt.rangeTo(Float.parseFloat(first2), Float.parseFloat(last2));
    }

    public final boolean isMinimal() {
        return ((Number)((ClosedFloatingPointRange)this.getValue()).getStart()).floatValue() <= this.minimum;
    }

    public final boolean isMaximal() {
        return ((Number)((ClosedFloatingPointRange)this.getValue()).getEndInclusive()).floatValue() >= this.maximum;
    }

    public final float getMinimum() {
        return this.minimum;
    }

    public final float getMaximum() {
        return this.maximum;
    }

    public final float getRandom() {
        return RandomUtils.INSTANCE.nextFloat(((Number)((ClosedFloatingPointRange)this.getValue()).getStart()).floatValue(), ((Number)((ClosedFloatingPointRange)this.getValue()).getEndInclusive()).floatValue());
    }
}

