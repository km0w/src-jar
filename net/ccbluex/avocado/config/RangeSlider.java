/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/config/RangeSlider;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "Avocado"})
public final class RangeSlider
extends Enum<RangeSlider> {
    public static final /* enum */ RangeSlider LEFT = new RangeSlider();
    public static final /* enum */ RangeSlider RIGHT = new RangeSlider();
    private static final /* synthetic */ RangeSlider[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static RangeSlider[] values() {
        return (RangeSlider[])$VALUES.clone();
    }

    public static RangeSlider valueOf(String value) {
        return Enum.valueOf(RangeSlider.class, value);
    }

    @NotNull
    public static EnumEntries<RangeSlider> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = rangeSliderArray = new RangeSlider[]{RangeSlider.LEFT, RangeSlider.RIGHT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

