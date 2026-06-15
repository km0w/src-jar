/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventState;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/event/MotionEvent;", "Lnet/ccbluex/avocado/event/Event;", "x", "", "y", "z", "onGround", "", "eventState", "Lnet/ccbluex/avocado/event/EventState;", "<init>", "(DDDZLnet/ccbluex/avocado/event/EventState;)V", "getX", "()D", "setX", "(D)V", "getY", "setY", "getZ", "setZ", "getOnGround", "()Z", "setOnGround", "(Z)V", "getEventState", "()Lnet/ccbluex/avocado/event/EventState;", "Avocado"})
public final class MotionEvent
extends Event {
    private double x;
    private double y;
    private double z;
    private boolean onGround;
    @NotNull
    private final EventState eventState;

    public MotionEvent(double x, double y, double z, boolean onGround, @NotNull EventState eventState) {
        Intrinsics.checkNotNullParameter((Object)eventState, "eventState");
        this.x = x;
        this.y = y;
        this.z = z;
        this.onGround = onGround;
        this.eventState = eventState;
    }

    public final double getX() {
        return this.x;
    }

    public final void setX(double d2) {
        this.x = d2;
    }

    public final double getY() {
        return this.y;
    }

    public final void setY(double d2) {
        this.y = d2;
    }

    public final double getZ() {
        return this.z;
    }

    public final void setZ(double d2) {
        this.z = d2;
    }

    public final boolean getOnGround() {
        return this.onGround;
    }

    public final void setOnGround(boolean bl) {
        this.onGround = bl;
    }

    @NotNull
    public final EventState getEventState() {
        return this.eventState;
    }
}

