/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.CancellableEvent;
import net.ccbluex.avocado.event.EventState;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/event/PlayerTickEvent;", "Lnet/ccbluex/avocado/event/CancellableEvent;", "state", "Lnet/ccbluex/avocado/event/EventState;", "<init>", "(Lnet/ccbluex/avocado/event/EventState;)V", "getState", "()Lnet/ccbluex/avocado/event/EventState;", "Avocado"})
public final class PlayerTickEvent
extends CancellableEvent {
    @NotNull
    private final EventState state;

    public PlayerTickEvent(@NotNull EventState state) {
        Intrinsics.checkNotNullParameter((Object)state, "state");
        this.state = state;
    }

    @NotNull
    public final EventState getState() {
        return this.state;
    }
}

