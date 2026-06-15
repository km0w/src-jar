/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.attack.RollingArrayLongBuffer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/utils/client/PPSCounter;", "", "<init>", "()V", "TIMESTAMP_BUFFERS", "", "Lnet/ccbluex/avocado/utils/attack/RollingArrayLongBuffer;", "[Lnet/ccbluex/avocado/utils/attack/RollingArrayLongBuffer;", "registerType", "", "type", "Lnet/ccbluex/avocado/utils/client/PPSCounter$PacketType;", "getPPS", "", "PacketType", "Avocado"})
public final class PPSCounter {
    @NotNull
    public static final PPSCounter INSTANCE = new PPSCounter();
    @NotNull
    private static final RollingArrayLongBuffer[] TIMESTAMP_BUFFERS;

    private PPSCounter() {
    }

    public final void registerType(@NotNull PacketType type) {
        Intrinsics.checkNotNullParameter((Object)type, "type");
        TIMESTAMP_BUFFERS[type.ordinal()].add(System.currentTimeMillis());
    }

    public final int getPPS(@NotNull PacketType type) {
        Intrinsics.checkNotNullParameter((Object)type, "type");
        return TIMESTAMP_BUFFERS[type.ordinal()].getTimestampsSince(System.currentTimeMillis() - 1000L);
    }

    static {
        int n = 0;
        int n2 = PacketType.getEntries().size();
        RollingArrayLongBuffer[] rollingArrayLongBufferArray = new RollingArrayLongBuffer[n2];
        while (n < n2) {
            int n3 = n++;
            rollingArrayLongBufferArray[n3] = new RollingArrayLongBuffer(99999);
        }
        TIMESTAMP_BUFFERS = rollingArrayLongBufferArray;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/utils/client/PPSCounter$PacketType;", "", "<init>", "(Ljava/lang/String;I)V", "SEND", "RECEIVED", "Avocado"})
    public static final class PacketType
    extends Enum<PacketType> {
        public static final /* enum */ PacketType SEND = new PacketType();
        public static final /* enum */ PacketType RECEIVED = new PacketType();
        private static final /* synthetic */ PacketType[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static PacketType[] values() {
            return (PacketType[])$VALUES.clone();
        }

        public static PacketType valueOf(String value) {
            return Enum.valueOf(PacketType.class, value);
        }

        @NotNull
        public static EnumEntries<PacketType> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = packetTypeArray = new PacketType[]{PacketType.SEND, PacketType.RECEIVED};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

