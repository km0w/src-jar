/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.movement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameLoopEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0016\u001a\u00020\u0012\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0018\u001a\u00020\u0012\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0019\u0010\u0014\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/utils/movement/TimerBalanceUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "value", "", "balance", "getBalance", "()J", "frametime", "prevframetime", "currframetime", "inGame", "", "getInGame", "()Z", "onGameLoop", "", "getOnGameLoop", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "onWorld", "getOnWorld", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTimerBalanceUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerBalanceUtils.kt\nnet/ccbluex/avocado/utils/movement/TimerBalanceUtils\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,55:1\n22#2,7:56\n22#2,7:63\n22#2,7:70\n*S KotlinDebug\n*F\n+ 1 TimerBalanceUtils.kt\nnet/ccbluex/avocado/utils/movement/TimerBalanceUtils\n*L\n24#1:56,7\n40#1:63,7\n50#1:70,7\n*E\n"})
public final class TimerBalanceUtils
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final TimerBalanceUtils INSTANCE;
    private static long balance;
    private static long frametime;
    private static long prevframetime;
    private static long currframetime;
    @NotNull
    private static final Unit onGameLoop;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onWorld;

    private TimerBalanceUtils() {
    }

    public final long getBalance() {
        return balance;
    }

    private final boolean getInGame() {
        return this.getMc().thePlayer != null && this.getMc().theWorld != null && this.getMc().getNetHandler() != null && this.getMc().playerController != null;
    }

    @NotNull
    public final Unit getOnGameLoop() {
        return onGameLoop;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Override
    public boolean handleEvents() {
        return Listenable.DefaultImpls.handleEvents(this);
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @Nullable
    public Listenable getParent() {
        return Listenable.DefaultImpls.getParent(this);
    }

    private static final Unit onGameLoop$lambda$0(GameLoopEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (frametime == -1L) {
            frametime = 0L;
            currframetime = System.currentTimeMillis();
            prevframetime = currframetime;
        }
        prevframetime = currframetime;
        currframetime = System.currentTimeMillis();
        frametime = currframetime - prevframetime;
        if (INSTANCE.getInGame()) {
            balance -= frametime;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$1(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (INSTANCE.getInGame() && packet instanceof C03PacketPlayer) {
            balance += (long)50;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$2(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        balance = 0L;
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        INSTANCE = new TimerBalanceUtils();
        frametime = -1L;
        prevframetime = -1L;
        currframetime = -1L;
        Listenable listenable = INSTANCE;
        Function1<Event, Unit> action$iv = TimerBalanceUtils::onGameLoop$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameLoopEvent.class, new EventHook<GameLoopEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameLoop = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TimerBalanceUtils::onPacket$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<GameLoopEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TimerBalanceUtils::onWorld$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<GameLoopEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

