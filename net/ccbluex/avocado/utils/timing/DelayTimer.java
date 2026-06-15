/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.timing;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TimeUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/timing/DelayTimer;", "", "minDelayValue", "", "maxDelayValue", "baseTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "<init>", "(IILnet/ccbluex/avocado/utils/timing/MSTimer;)V", "delay", "hasTimePassed", "", "resetDelay", "", "resetTimer", "reset", "Avocado"})
public class DelayTimer {
    private final int minDelayValue;
    private final int maxDelayValue;
    @NotNull
    private final MSTimer baseTimer;
    private int delay;

    public DelayTimer(int minDelayValue, int maxDelayValue, @NotNull MSTimer baseTimer) {
        Intrinsics.checkNotNullParameter(baseTimer, "baseTimer");
        this.minDelayValue = minDelayValue;
        this.maxDelayValue = maxDelayValue;
        this.baseTimer = baseTimer;
    }

    public /* synthetic */ DelayTimer(int n, int n2, MSTimer mSTimer, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 2) != 0) {
            n2 = n;
        }
        if ((n3 & 4) != 0) {
            mSTimer = InventoryUtils.INSTANCE.getCLICK_TIMER();
        }
        this(n, n2, mSTimer);
    }

    public boolean hasTimePassed() {
        return this.baseTimer.hasTimePassed(this.delay);
    }

    public final void resetDelay() {
        this.delay = TimeUtils.INSTANCE.randomDelay(this.minDelayValue, this.maxDelayValue);
    }

    public final void resetTimer() {
        this.baseTimer.reset();
    }

    public final void reset() {
        this.resetTimer();
        this.resetDelay();
    }
}

