/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.kotlin;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u001a:\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0086\b\u00f8\u0001\u0000\u001a\u0012\u0010\t\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u001a$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\r0\f*\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u001a&\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0012"}, d2={"removeEach", "", "T", "", "max", "", "predicate", "Lkotlin/Function1;", "", "coerceIn", "Lkotlin/ranges/IntRange;", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "swap", "", "index1", "index2", "Avocado"})
public final class CollectionExtensionKt {
    public static final <T> void removeEach(@NotNull Collection<T> $this$removeEach, int max, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$removeEach, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        boolean $i$f$removeEach = false;
        int i2 = 0;
        Iterator<T> iterator2 = $this$removeEach.iterator();
        while (iterator2.hasNext() && i2 <= max) {
            T next = iterator2.next();
            if (!predicate.invoke(next).booleanValue()) continue;
            iterator2.remove();
            ++i2;
        }
    }

    public static /* synthetic */ void removeEach$default(Collection $this$removeEach_u24default, int max, Function1 predicate, int n, Object object) {
        if ((n & 1) != 0) {
            max = $this$removeEach_u24default.size();
        }
        Intrinsics.checkNotNullParameter($this$removeEach_u24default, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        boolean $i$f$removeEach = false;
        int i2 = 0;
        Iterator iterator2 = $this$removeEach_u24default.iterator();
        while (iterator2.hasNext() && i2 <= max) {
            Object next = iterator2.next();
            if (!((Boolean)predicate.invoke(next)).booleanValue()) continue;
            iterator2.remove();
            ++i2;
        }
    }

    @NotNull
    public static final IntRange coerceIn(@NotNull IntRange $this$coerceIn, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter($this$coerceIn, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        int newStart = RangesKt.coerceIn($this$coerceIn.getFirst(), range);
        int newEnd = RangesKt.coerceIn($this$coerceIn.getLast(), range);
        return new IntRange(newStart, newEnd);
    }

    @NotNull
    public static final ClosedFloatingPointRange<Float> coerceIn(@NotNull ClosedFloatingPointRange<Float> $this$coerceIn, @NotNull ClosedFloatingPointRange<Float> range) {
        Intrinsics.checkNotNullParameter($this$coerceIn, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        float newStart = RangesKt.coerceIn(((Number)$this$coerceIn.getStart()).floatValue(), ((Number)range.getStart()).floatValue(), ((Number)range.getEndInclusive()).floatValue());
        float newEnd = RangesKt.coerceIn(((Number)$this$coerceIn.getEndInclusive()).floatValue(), ((Number)range.getStart()).floatValue(), ((Number)range.getEndInclusive()).floatValue());
        return RangesKt.rangeTo(newStart, newEnd);
    }

    /*
     * Unable to fully structure code
     */
    public static final <T> void swap(@NotNull List<T> $this$swap, int index1, int index2) {
        Intrinsics.checkNotNullParameter($this$swap, "<this>");
        v0 = 0 <= index1 ? index1 < ((Collection)$this$swap).size() : false;
        if (!v0) ** GOTO lbl-1000
        v1 = 0 <= index2 ? index2 < ((Collection)$this$swap).size() : false;
        if (v1) {
            v2 = true;
        } else lbl-1000:
        // 2 sources

        {
            v2 = false;
        }
        if (!v2) {
            var4_3 = "Failed requirement.";
            throw new IllegalArgumentException(var4_3.toString());
        }
        if (index1 == index2) {
            return;
        }
        elem = $this$swap.get(index1);
        $this$swap.set(index1, $this$swap.get(index2));
        $this$swap.set(index2, elem);
    }
}

