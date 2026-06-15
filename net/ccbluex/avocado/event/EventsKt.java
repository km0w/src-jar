/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.BlockPushEvent;
import net.ccbluex.avocado.event.CameraPositionEvent;
import net.ccbluex.avocado.event.ClickBlockEvent;
import net.ccbluex.avocado.event.ClickWindowEvent;
import net.ccbluex.avocado.event.ClientShutdownEvent;
import net.ccbluex.avocado.event.ClientSlotChangeEvent;
import net.ccbluex.avocado.event.DelayedPacketProcessEvent;
import net.ccbluex.avocado.event.EntityMovementEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.GameLoopEvent;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.KeyEvent;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.MovementInputEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.PlayerTickEvent;
import net.ccbluex.avocado.event.PostSprintUpdateEvent;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.RotationSetEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.event.ScreenEvent;
import net.ccbluex.avocado.event.SessionUpdateEvent;
import net.ccbluex.avocado.event.SlowDownEvent;
import net.ccbluex.avocado.event.SneakSlowDownEvent;
import net.ccbluex.avocado.event.StartupEvent;
import net.ccbluex.avocado.event.StepConfirmEvent;
import net.ccbluex.avocado.event.StepEvent;
import net.ccbluex.avocado.event.StrafeEvent;
import net.ccbluex.avocado.event.TickEndEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u0012\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"$\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00020\u0001X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2={"ALL_EVENT_CLASSES", "", "Ljava/lang/Class;", "Lnet/ccbluex/avocado/event/Event;", "getALL_EVENT_CLASSES", "()[Ljava/lang/Class;", "[Ljava/lang/Class;", "Avocado"})
public final class EventsKt {
    @NotNull
    private static final Class<? extends Event>[] ALL_EVENT_CLASSES;

    @NotNull
    public static final Class<? extends Event>[] getALL_EVENT_CLASSES() {
        return ALL_EVENT_CLASSES;
    }

    static {
        Class[] classArray = new Class[]{PlayerTickEvent.class, StepConfirmEvent.class, SessionUpdateEvent.class, MovementInputEvent.class, GameLoopEvent.class, Render2DEvent.class, ClickWindowEvent.class, StartupEvent.class, SneakSlowDownEvent.class, PostSprintUpdateEvent.class, KeyEvent.class, SlowDownEvent.class, TickEndEvent.class, JumpEvent.class, MoveEvent.class, ClientShutdownEvent.class, GameTickEvent.class, StepEvent.class, BlockBBEvent.class, ClickBlockEvent.class, UpdateEvent.class, RotationSetEvent.class, EntityMovementEvent.class, ClientSlotChangeEvent.class, PacketEvent.class, CameraPositionEvent.class, RotationUpdateEvent.class, StrafeEvent.class, ScreenEvent.class, AttackEvent.class, BlockPushEvent.class, Render3DEvent.class, MotionEvent.class, WorldEvent.class, DelayedPacketProcessEvent.class};
        ALL_EVENT_CLASSES = classArray;
    }
}

