/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.extensions;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\t\u001a\u00020\nH\u0096\u0002J\u000e\u0010\u000b\u001a\u00020\u0002H\u0096\u0002\u00a2\u0006\u0002\u0010\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0002X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/utils/extensions/RangeIterator;", "", "", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "step", "<init>", "(Lkotlin/ranges/ClosedFloatingPointRange;D)V", "value", "hasNext", "", "next", "()Ljava/lang/Double;", "Avocado"})
public final class RangeIterator
implements Iterator<Double>,
KMappedMarker {
    @NotNull
    private final ClosedFloatingPointRange<Double> range;
    private final double step;
    private double value;

    public RangeIterator(@NotNull ClosedFloatingPointRange<Double> range, double step) {
        Intrinsics.checkNotNullParameter(range, "range");
        this.range = range;
        this.step = step;
        this.value = ((Number)this.range.getStart()).doubleValue();
    }

    public /* synthetic */ RangeIterator(ClosedFloatingPointRange closedFloatingPointRange, double d2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            d2 = 0.1;
        }
        this(closedFloatingPointRange, d2);
    }

    @Override
    public boolean hasNext() {
        return this.value < ((Number)this.range.getEndInclusive()).doubleValue();
    }

    @Override
    @NotNull
    public Double next() {
        double returned = this.value;
        this.value = RangesKt.coerceAtMost(this.value + this.step, ((Number)this.range.getEndInclusive()).doubleValue());
        return returned;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

