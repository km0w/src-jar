/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lkotlinx/coroutines/channels/TickerMode;", "", "(Ljava/lang/String;I)V", "FIXED_PERIOD", "FIXED_DELAY", "kotlinx-coroutines-core"})
@ObsoleteCoroutinesApi
public final class TickerMode
extends Enum<TickerMode> {
    public static final /* enum */ TickerMode FIXED_PERIOD = new TickerMode();
    public static final /* enum */ TickerMode FIXED_DELAY = new TickerMode();
    private static final /* synthetic */ TickerMode[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static TickerMode[] values() {
        return (TickerMode[])$VALUES.clone();
    }

    public static TickerMode valueOf(String value) {
        return Enum.valueOf(TickerMode.class, value);
    }

    @NotNull
    public static EnumEntries<TickerMode> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = tickerModeArray = new TickerMode[]{TickerMode.FIXED_PERIOD, TickerMode.FIXED_DELAY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

