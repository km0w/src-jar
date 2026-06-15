/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.CancellableEvent;
import net.ccbluex.avocado.event.EventState;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/avocado/event/JumpEvent;", "Lnet/ccbluex/avocado/event/CancellableEvent;", "motion", "", "eventState", "Lnet/ccbluex/avocado/event/EventState;", "<init>", "(FLnet/ccbluex/avocado/event/EventState;)V", "getMotion", "()F", "setMotion", "(F)V", "getEventState", "()Lnet/ccbluex/avocado/event/EventState;", "Avocado"})
public final class JumpEvent
extends CancellableEvent {
    private float motion;
    @NotNull
    private final EventState eventState;

    public JumpEvent(float motion, @NotNull EventState eventState) {
        Intrinsics.checkNotNullParameter((Object)eventState, "eventState");
        this.motion = motion;
        this.eventState = eventState;
    }

    public final float getMotion() {
        return this.motion;
    }

    public final void setMotion(float f) {
        this.motion = f;
    }

    @NotNull
    public final EventState getEventState() {
        return this.eventState;
    }
}

