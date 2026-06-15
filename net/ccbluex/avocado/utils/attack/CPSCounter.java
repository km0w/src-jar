/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.attack;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.attack.RollingArrayLongBuffer;
import net.ccbluex.avocado.utils.client.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\t\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/avocado/utils/attack/CPSCounter;", "", "<init>", "()V", "MAX_CPS", "", "TIMESTAMP_BUFFERS", "", "Lnet/ccbluex/avocado/utils/attack/RollingArrayLongBuffer;", "[Lnet/ccbluex/avocado/utils/attack/RollingArrayLongBuffer;", "registerClick", "", "button", "Lnet/ccbluex/avocado/utils/attack/CPSCounter$MouseButton;", "getCPS", "timeStampsSince", "MouseButton", "Avocado"})
public final class CPSCounter {
    @NotNull
    public static final CPSCounter INSTANCE = new CPSCounter();
    private static final int MAX_CPS = 50;
    @NotNull
    private static final RollingArrayLongBuffer[] TIMESTAMP_BUFFERS;

    private CPSCounter() {
    }

    public final void registerClick(@NotNull MouseButton button) {
        Intrinsics.checkNotNullParameter((Object)button, "button");
        TIMESTAMP_BUFFERS[button.ordinal()].add(ClientUtils.INSTANCE.getRunTimeTicks());
    }

    public final int getCPS(@NotNull MouseButton button, int timeStampsSince) {
        Intrinsics.checkNotNullParameter((Object)button, "button");
        return TIMESTAMP_BUFFERS[button.ordinal()].getTimestampsSince(timeStampsSince);
    }

    public static /* synthetic */ int getCPS$default(CPSCounter cPSCounter, MouseButton mouseButton, int n, int n2, Object object) {
        if ((n2 & 2) != 0) {
            n = ClientUtils.INSTANCE.getRunTimeTicks() - 20;
        }
        return cPSCounter.getCPS(mouseButton, n);
    }

    static {
        int n = 0;
        int n2 = MouseButton.getEntries().size();
        RollingArrayLongBuffer[] rollingArrayLongBufferArray = new RollingArrayLongBuffer[n2];
        while (n < n2) {
            int n3 = n++;
            rollingArrayLongBufferArray[n3] = new RollingArrayLongBuffer(50);
        }
        TIMESTAMP_BUFFERS = rollingArrayLongBufferArray;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/avocado/utils/attack/CPSCounter$MouseButton;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "MIDDLE", "RIGHT", "Avocado"})
    public static final class MouseButton
    extends Enum<MouseButton> {
        public static final /* enum */ MouseButton LEFT = new MouseButton();
        public static final /* enum */ MouseButton MIDDLE = new MouseButton();
        public static final /* enum */ MouseButton RIGHT = new MouseButton();
        private static final /* synthetic */ MouseButton[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static MouseButton[] values() {
            return (MouseButton[])$VALUES.clone();
        }

        public static MouseButton valueOf(String value) {
            return Enum.valueOf(MouseButton.class, value);
        }

        @NotNull
        public static EnumEntries<MouseButton> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = mouseButtonArray = new MouseButton[]{MouseButton.LEFT, MouseButton.MIDDLE, MouseButton.RIGHT};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

