/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.timing;

import kotlin.Metadata;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lnet/ccbluex/avocado/utils/timing/TickTimer;", "", "<init>", "()V", "tick", "", "update", "", "reset", "hasTimePassed", "", "ticks", "Avocado"})
public final class TickTimer {
    private int tick;

    public final void update() {
        int n = this.tick;
        this.tick = n + 1;
    }

    public final void reset() {
        this.tick = 0;
    }

    public final boolean hasTimePassed(int ticks) {
        return this.tick >= ticks;
    }
}

