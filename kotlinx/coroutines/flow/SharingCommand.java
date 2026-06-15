/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lkotlinx/coroutines/flow/SharingCommand;", "", "(Ljava/lang/String;I)V", "START", "STOP", "STOP_AND_RESET_REPLAY_CACHE", "kotlinx-coroutines-core"})
public final class SharingCommand
extends Enum<SharingCommand> {
    public static final /* enum */ SharingCommand START = new SharingCommand();
    public static final /* enum */ SharingCommand STOP = new SharingCommand();
    public static final /* enum */ SharingCommand STOP_AND_RESET_REPLAY_CACHE = new SharingCommand();
    private static final /* synthetic */ SharingCommand[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static SharingCommand[] values() {
        return (SharingCommand[])$VALUES.clone();
    }

    public static SharingCommand valueOf(String value) {
        return Enum.valueOf(SharingCommand.class, value);
    }

    @NotNull
    public static EnumEntries<SharingCommand> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = sharingCommandArray = new SharingCommand[]{SharingCommand.START, SharingCommand.STOP, SharingCommand.STOP_AND_RESET_REPLAY_CACHE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

