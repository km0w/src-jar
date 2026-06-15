/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lkotlinx/coroutines/channels/BufferOverflow;", "", "(Ljava/lang/String;I)V", "SUSPEND", "DROP_OLDEST", "DROP_LATEST", "kotlinx-coroutines-core"})
public final class BufferOverflow
extends Enum<BufferOverflow> {
    public static final /* enum */ BufferOverflow SUSPEND = new BufferOverflow();
    public static final /* enum */ BufferOverflow DROP_OLDEST = new BufferOverflow();
    public static final /* enum */ BufferOverflow DROP_LATEST = new BufferOverflow();
    private static final /* synthetic */ BufferOverflow[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static BufferOverflow[] values() {
        return (BufferOverflow[])$VALUES.clone();
    }

    public static BufferOverflow valueOf(String value) {
        return Enum.valueOf(BufferOverflow.class, value);
    }

    @NotNull
    public static EnumEntries<BufferOverflow> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = bufferOverflowArray = new BufferOverflow[]{BufferOverflow.SUSPEND, BufferOverflow.DROP_OLDEST, BufferOverflow.DROP_LATEST};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

