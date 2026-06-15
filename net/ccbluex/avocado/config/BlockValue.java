/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016\u00a2\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0014\u00a2\u0006\u0002\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0004H\u0014\u00a2\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u001b\u001a\u00020\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001d\u00a8\u0006 "}, d2={"Lnet/ccbluex/avocado/config/BlockValue;", "Lnet/ccbluex/avocado/config/Value;", "", "name", "", "value", "range", "Lkotlin/ranges/IntRange;", "<init>", "(Ljava/lang/String;ILkotlin/ranges/IntRange;)V", "getRange", "()Lkotlin/ranges/IntRange;", "validate", "newValue", "(I)Ljava/lang/Integer;", "toJson", "Lcom/google/gson/JsonPrimitive;", "fromJsonF", "element", "Lcom/google/gson/JsonElement;", "(Lcom/google/gson/JsonElement;)Ljava/lang/Integer;", "fromTextF", "text", "(Ljava/lang/String;)Ljava/lang/Integer;", "isMinimal", "", "isMaximal", "minimum", "getMinimum", "()I", "maximum", "getMaximum", "Avocado"})
public final class BlockValue
extends Value<Integer> {
    @NotNull
    private final IntRange range;
    private final int minimum;
    private final int maximum;

    public BlockValue(@NotNull String name, int value, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(range, "range");
        super(name, value, null, null, 8, null);
        this.range = range;
        this.minimum = this.range.getFirst();
        this.maximum = this.range.getLast();
    }

    public /* synthetic */ BlockValue(String string, int n, IntRange intRange, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            intRange = new IntRange(1, 197);
        }
        this(string, n, intRange);
    }

    @NotNull
    public final IntRange getRange() {
        return this.range;
    }

    @Override
    @NotNull
    public Integer validate(int newValue) {
        return RangesKt.coerceIn(newValue, this.range);
    }

    @Override
    @NotNull
    public JsonPrimitive toJson() {
        return new JsonPrimitive((Number)this.getValue());
    }

    @Override
    @Nullable
    protected Integer fromJsonF(@NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return element.isJsonPrimitive() ? Integer.valueOf(element.getAsInt()) : null;
    }

    @Override
    @Nullable
    protected Integer fromTextF(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return StringsKt.toIntOrNull(text);
    }

    public final boolean isMinimal() {
        return ((Number)this.getValue()).intValue() <= this.minimum;
    }

    public final boolean isMaximal() {
        return ((Number)this.getValue()).intValue() >= this.maximum;
    }

    public final int getMinimum() {
        return this.minimum;
    }

    public final int getMaximum() {
        return this.maximum;
    }
}

