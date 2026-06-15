/*
 * Decompiled with CFR 0.152.
 */
package kotlin.time;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.DurationUnitKt;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0002\u0010\t\u001a'\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\b\u0010\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0000\u00a2\u0006\u0002\u0010\u0014\u001a%\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0002\u00a2\u0006\u0002\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0000\u00a2\u0006\u0002\u0010\u0014\u001a\r\u0010\u001b\u001a\u00020\u001c*\u00020\u0001H\u0080\b\u00a8\u0006\u001d"}, d2={"checkInfiniteSumDefined", "", "value", "duration", "Lkotlin/time/Duration;", "durationInUnit", "checkInfiniteSumDefined-PjuGub4", "(JJJ)J", "infinityOfSign", "(J)J", "saturatingAdd", "unit", "Lkotlin/time/DurationUnit;", "saturatingAdd-NuflL3o", "(JLkotlin/time/DurationUnit;J)J", "saturatingAddInHalves", "saturatingAddInHalves-NuflL3o", "saturatingDiff", "valueNs", "origin", "(JJLkotlin/time/DurationUnit;)J", "saturatingFiniteDiff", "value1", "value2", "saturatingOriginsDiff", "origin1", "origin2", "isSaturated", "", "kotlin-stdlib"})
@SourceDebugExtension(value={"SMAP\nlongSaturatedMath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,81:1\n80#1:82\n80#1:83\n80#1:84\n80#1:85\n80#1:86\n80#1:87\n*S KotlinDebug\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n14#1:82\n17#1:83\n36#1:84\n46#1:85\n53#1:86\n57#1:87\n*E\n"})
public final class LongSaturatedMathKt {
    public static final long saturatingAdd-NuflL3o(long value, @NotNull DurationUnit unit, long duration) {
        Intrinsics.checkNotNullParameter((Object)unit, "unit");
        long durationInUnit = Duration.toLong-impl(duration, unit);
        long $this$isSaturated$iv = value;
        boolean $i$f$isSaturated = false;
        if (($this$isSaturated$iv - 1L | 1L) == Long.MAX_VALUE) {
            return LongSaturatedMathKt.checkInfiniteSumDefined-PjuGub4(value, duration, durationInUnit);
        }
        $this$isSaturated$iv = durationInUnit;
        $i$f$isSaturated = false;
        if (($this$isSaturated$iv - 1L | 1L) == Long.MAX_VALUE) {
            return LongSaturatedMathKt.saturatingAddInHalves-NuflL3o(value, unit, duration);
        }
        long result2 = value + durationInUnit;
        if (((value ^ result2) & (durationInUnit ^ result2)) < 0L) {
            return value < 0L ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return result2;
    }

    private static final long checkInfiniteSumDefined-PjuGub4(long value, long duration, long durationInUnit) {
        if (Duration.isInfinite-impl(duration) && (value ^ durationInUnit) < 0L) {
            throw new IllegalArgumentException("Summing infinities of different signs");
        }
        return value;
    }

    private static final long saturatingAddInHalves-NuflL3o(long value, DurationUnit unit, long duration) {
        long halfInUnit;
        long half = Duration.div-UwyO8pc(duration, 2);
        long $this$isSaturated$iv = halfInUnit = Duration.toLong-impl(half, unit);
        boolean $i$f$isSaturated = false;
        if (($this$isSaturated$iv - 1L | 1L) == Long.MAX_VALUE) {
            return halfInUnit;
        }
        return LongSaturatedMathKt.saturatingAdd-NuflL3o(LongSaturatedMathKt.saturatingAdd-NuflL3o(value, unit, half), unit, Duration.minus-LRDsOJo(duration, half));
    }

    private static final long infinityOfSign(long value) {
        return value < 0L ? Duration.Companion.getNEG_INFINITE-UwyO8pc$kotlin_stdlib() : Duration.Companion.getINFINITE-UwyO8pc();
    }

    public static final long saturatingDiff(long valueNs, long origin, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter((Object)unit, "unit");
        long $this$isSaturated$iv = origin;
        boolean $i$f$isSaturated = false;
        if (($this$isSaturated$iv - 1L | 1L) == Long.MAX_VALUE) {
            return Duration.unaryMinus-UwyO8pc(LongSaturatedMathKt.infinityOfSign(origin));
        }
        return LongSaturatedMathKt.saturatingFiniteDiff(valueNs, origin, unit);
    }

    public static final long saturatingOriginsDiff(long origin1, long origin2, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter((Object)unit, "unit");
        long $this$isSaturated$iv = origin2;
        boolean $i$f$isSaturated = false;
        if (($this$isSaturated$iv - 1L | 1L) == Long.MAX_VALUE) {
            if (origin1 == origin2) {
                return Duration.Companion.getZERO-UwyO8pc();
            }
            return Duration.unaryMinus-UwyO8pc(LongSaturatedMathKt.infinityOfSign(origin2));
        }
        $this$isSaturated$iv = origin1;
        $i$f$isSaturated = false;
        if (($this$isSaturated$iv - 1L | 1L) == Long.MAX_VALUE) {
            return LongSaturatedMathKt.infinityOfSign(origin1);
        }
        return LongSaturatedMathKt.saturatingFiniteDiff(origin1, origin2, unit);
    }

    private static final long saturatingFiniteDiff(long value1, long value2, DurationUnit unit) {
        long result2 = value1 - value2;
        if (((result2 ^ value1) & (result2 ^ value2 ^ 0xFFFFFFFFFFFFFFFFL)) < 0L) {
            if (unit.compareTo((Enum)DurationUnit.MILLISECONDS) < 0) {
                long unitsInMilli = DurationUnitKt.convertDurationUnit(1L, DurationUnit.MILLISECONDS, unit);
                long resultMs = value1 / unitsInMilli - value2 / unitsInMilli;
                long resultUnit = value1 % unitsInMilli - value2 % unitsInMilli;
                return Duration.plus-LRDsOJo(DurationKt.toDuration(resultMs, DurationUnit.MILLISECONDS), DurationKt.toDuration(resultUnit, unit));
            }
            return Duration.unaryMinus-UwyO8pc(LongSaturatedMathKt.infinityOfSign(result2));
        }
        return DurationKt.toDuration(result2, unit);
    }

    public static final boolean isSaturated(long $this$isSaturated) {
        boolean $i$f$isSaturated = false;
        return ($this$isSaturated - 1L | 1L) == Long.MAX_VALUE;
    }
}

