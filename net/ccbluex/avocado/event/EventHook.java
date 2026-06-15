/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.utils.client.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B7\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00028\u0000H\u0000\u00a2\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012\u00a8\u0006\u001c"}, d2={"Lnet/ccbluex/avocado/event/EventHook;", "T", "Lnet/ccbluex/avocado/event/Event;", "", "owner", "Lnet/ccbluex/avocado/event/Listenable;", "always", "", "priority", "", "action", "Lkotlin/Function1;", "", "<init>", "(Lnet/ccbluex/avocado/event/Listenable;ZBLkotlin/jvm/functions/Function1;)V", "getOwner", "()Lnet/ccbluex/avocado/event/Listenable;", "getAlways", "()Z", "getPriority", "()B", "isActive", "processEvent", "event", "processEvent$Avocado", "(Lnet/ccbluex/avocado/event/Event;)V", "toString", "", "Avocado"})
public final class EventHook<T extends Event> {
    @NotNull
    private final Listenable owner;
    private final boolean always;
    private final byte priority;
    @NotNull
    private final Function1<T, Unit> action;

    public EventHook(@NotNull Listenable owner, boolean always, byte priority, @NotNull Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(action, "action");
        this.owner = owner;
        this.always = always;
        this.priority = priority;
        this.action = action;
    }

    public /* synthetic */ EventHook(Listenable listenable, boolean bl, byte by, Function1 function1, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            by = 0;
        }
        this(listenable, bl, by, function1);
    }

    @NotNull
    public final Listenable getOwner() {
        return this.owner;
    }

    public final boolean getAlways() {
        return this.always;
    }

    public final byte getPriority() {
        return this.priority;
    }

    public final boolean isActive() {
        return this.owner.handleEvents() || this.always;
    }

    public final void processEvent$Avocado(@NotNull T event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!this.isActive()) {
            return;
        }
        try {
            this.action.invoke(event2);
        }
        catch (Exception e2) {
            ClientUtils.INSTANCE.getLOGGER().error("Exception during processing event, owner=" + this.owner.getClass().getSimpleName() + ", event=" + event2, (Throwable)e2);
        }
    }

    @NotNull
    public String toString() {
        return "EventHook{owner=" + this.owner + ", always=" + this.always + ", priority=" + this.priority + ", action=" + this.action + "}";
    }
}

