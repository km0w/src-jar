/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.timing;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/avocado/utils/timing/MSTimer;", "", "<init>", "()V", "time", "", "hasTimePassed", "", "ms", "", "hasTimeLeft", "reset", "", "zero", "Avocado"})
public final class MSTimer {
    private long time = -1L;

    public final boolean hasTimePassed(@NotNull Number ms) {
        Intrinsics.checkNotNullParameter(ms, "ms");
        return System.currentTimeMillis() >= this.time + ms.longValue();
    }

    public final long hasTimeLeft(@NotNull Number ms) {
        Intrinsics.checkNotNullParameter(ms, "ms");
        return ms.longValue() + this.time - System.currentTimeMillis();
    }

    public final void reset() {
        this.time = System.currentTimeMillis();
    }

    public final void zero() {
        this.time = -1L;
    }
}

