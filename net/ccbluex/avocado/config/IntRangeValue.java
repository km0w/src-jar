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
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.RangeSlider;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.utils.io.JsonArrayBuilder;
import net.ccbluex.avocado.utils.kotlin.CollectionExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0015J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0015J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u001aH\u0014J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u0004H\u0014J\u0006\u0010\u001f\u001a\u00020\u0015J\u0006\u0010 \u001a\u00020\u0015R\u0011\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f8FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010!\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010&\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\b'\u0010#\u00a8\u0006("}, d2={"Lnet/ccbluex/avocado/config/IntRangeValue;", "Lnet/ccbluex/avocado/config/Value;", "Lkotlin/ranges/IntRange;", "name", "", "value", "range", "suffix", "<init>", "(Ljava/lang/String;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Ljava/lang/String;)V", "getRange", "()Lkotlin/ranges/IntRange;", "validate", "newValue", "lastChosenSlider", "Lnet/ccbluex/avocado/config/RangeSlider;", "getLastChosenSlider", "()Lnet/ccbluex/avocado/config/RangeSlider;", "setLastChosenSlider", "(Lnet/ccbluex/avocado/config/RangeSlider;)V", "setFirst", "", "", "immediate", "setLast", "toJson", "Lcom/google/gson/JsonElement;", "fromJsonF", "element", "fromTextF", "text", "isMinimal", "isMaximal", "minimum", "getMinimum", "()I", "maximum", "getMaximum", "random", "getRandom", "Avocado"})
@SourceDebugExtension(value={"SMAP\nValues.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Values.kt\nnet/ccbluex/avocado/config/IntRangeValue\n+ 2 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,457:1\n77#2:458\n1#3:459\n*S KotlinDebug\n*F\n+ 1 Values.kt\nnet/ccbluex/avocado/config/IntRangeValue\n*L\n107#1:458\n*E\n"})
public final class IntRangeValue
extends Value<IntRange> {
    @NotNull
    private final IntRange range;
    @Nullable
    private RangeSlider lastChosenSlider;
    private final int minimum;
    private final int maximum;

    public IntRangeValue(@NotNull String name, @NotNull IntRange value, @NotNull IntRange range, @Nullable String suffix) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        super(name, value, suffix, null, 8, null);
        this.range = range;
        this.minimum = this.range.getFirst();
        this.maximum = this.range.getLast();
    }

    public /* synthetic */ IntRangeValue(String string, IntRange intRange, IntRange intRange2, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            string2 = null;
        }
        this(string, intRange, intRange2, string2);
    }

    @NotNull
    public final IntRange getRange() {
        return this.range;
    }

    @Override
    @NotNull
    public IntRange validate(@NotNull IntRange newValue) {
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

    public final boolean setFirst(int newValue, boolean immediate) {
        return this.set(new IntRange(newValue, ((IntRange)this.getValue()).getLast()), immediate);
    }

    public static /* synthetic */ boolean setFirst$default(IntRangeValue intRangeValue, int n, boolean bl, int n2, Object object) {
        if ((n2 & 2) != 0) {
            bl = true;
        }
        return intRangeValue.setFirst(n, bl);
    }

    public final boolean setLast(int newValue, boolean immediate) {
        return this.set(new IntRange(((IntRange)this.getValue()).getFirst(), newValue), immediate);
    }

    public static /* synthetic */ boolean setLast$default(IntRangeValue intRangeValue, int n, boolean bl, int n2, Object object) {
        if ((n2 & 2) != 0) {
            bl = true;
        }
        return intRangeValue.setLast(n, bl);
    }

    @Override
    @NotNull
    public JsonElement toJson() {
        JsonArrayBuilder jsonArrayBuilder;
        boolean $i$f$jsonArray = false;
        JsonArrayBuilder $this$toJson_u24lambda_u240 = jsonArrayBuilder = new JsonArrayBuilder();
        boolean bl = false;
        $this$toJson_u24lambda_u240.unaryPlus(new JsonPrimitive(((IntRange)this.getValue()).getFirst()));
        $this$toJson_u24lambda_u240.unaryPlus(new JsonPrimitive(((IntRange)this.getValue()).getLast()));
        return jsonArrayBuilder.build();
    }

    @Override
    @Nullable
    protected IntRange fromJsonF(@NotNull JsonElement element) {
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
        return new IntRange(array.get(0).getAsInt(), array.get(1).getAsInt());
    }

    @Override
    @Nullable
    protected IntRange fromTextF(@NotNull String text) {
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
        return new IntRange(Integer.parseInt(first2), Integer.parseInt(last2));
    }

    public final boolean isMinimal() {
        return ((IntRange)this.getValue()).getFirst() <= this.minimum;
    }

    public final boolean isMaximal() {
        return ((IntRange)this.getValue()).getLast() >= this.maximum;
    }

    public final int getMinimum() {
        return this.minimum;
    }

    public final int getMaximum() {
        return this.maximum;
    }

    public final int getRandom() {
        return RandomUtils.INSTANCE.nextInt(((IntRange)this.getValue()).getFirst(), ((IntRange)this.getValue()).getLast());
    }
}

