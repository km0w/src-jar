/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010)\u001a\u00020#H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\"\u001a\u00020#\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0013\u0010'\u001a\u00020#\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\b(\u0010%R\u0014\u0010*\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u0007\u00a8\u0006,"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/FastUse;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "customSpeed", "getCustomSpeed", "customSpeed$delegate", "customTimer", "", "getCustomTimer", "()F", "customTimer$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "noMove", "", "getNoMove", "()Z", "noMove$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "msTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "usedTimer", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onMove", "getOnMove", "onDisable", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFastUse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastUse.kt\nnet/ccbluex/avocado/features/module/modules/player/FastUse\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,102:1\n22#2,7:103\n22#2,7:110\n*S KotlinDebug\n*F\n+ 1 FastUse.kt\nnet/ccbluex/avocado/features/module/modules/player/FastUse\n*L\n32#1:103,7\n83#1:110,7\n*E\n"})
public final class FastUse
extends Module {
    @NotNull
    public static final FastUse INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final IntValue customSpeed$delegate;
    @NotNull
    private static final FloatValue customTimer$delegate;
    @NotNull
    private static final BoolValue noMove$delegate;
    @NotNull
    private static final MSTimer msTimer;
    private static boolean usedTimer;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onMove;

    private FastUse() {
        super("FastUse", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getCustomSpeed() {
        return ((Number)customSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final float getCustomTimer() {
        return ((Number)customTimer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final boolean getNoMove() {
        return (Boolean)noMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @Override
    public void onDisable() {
        if (usedTimer) {
            this.getMc().timer.timerSpeed = 1.0f;
            usedTimer = false;
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private static final boolean delay_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Custom");
    }

    private static final boolean customSpeed_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Custom");
    }

    private static final boolean customTimer_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Custom");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final Unit onUpdate$lambda$6(UpdateEvent it) {
        block16: {
            block15: {
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP entityPlayerSP = FastUse.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return Unit.INSTANCE;
                }
                EntityPlayerSP thePlayer = entityPlayerSP;
                if (usedTimer) {
                    FastUse.INSTANCE.getMc().timer.timerSpeed = 1.0f;
                    usedTimer = false;
                }
                if (!ItemUtils.INSTANCE.isConsumingItem()) {
                    msTimer.reset();
                    return Unit.INSTANCE;
                }
                String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string2 = string;
                switch (string2.hashCode()) {
                    case 96323: {
                        if (!string2.equals("aac")) {
                            return Unit.INSTANCE;
                        }
                        break block15;
                    }
                    case -1349088399: {
                        if (!string2.equals("custom")) {
                            return Unit.INSTANCE;
                        }
                        break block16;
                    }
                    case 108891: {
                        if (string2.equals("ncp")) break;
                        return Unit.INSTANCE;
                    }
                    case 1957570017: {
                        if (!string2.equals("instant")) return Unit.INSTANCE;
                        int n = 35;
                        int n2 = 0;
                        while (n2 < n) {
                            int it2 = n2++;
                            boolean bl = false;
                            PacketUtils.sendPacket$default(new C03PacketPlayer(MovementUtils.INSTANCE.getServerOnGround()), false, 2, null);
                        }
                        FastUse.INSTANCE.getMc().playerController.onStoppedUsingItem(thePlayer);
                        return Unit.INSTANCE;
                    }
                }
                if (thePlayer.getItemInUseDuration() <= 14) return Unit.INSTANCE;
                int n = 20;
                int n3 = 0;
                while (n3 < n) {
                    int it3 = n3++;
                    boolean bl = false;
                    PacketUtils.sendPacket$default(new C03PacketPlayer(MovementUtils.INSTANCE.getServerOnGround()), false, 2, null);
                }
                FastUse.INSTANCE.getMc().playerController.onStoppedUsingItem(thePlayer);
                return Unit.INSTANCE;
            }
            FastUse.INSTANCE.getMc().timer.timerSpeed = 1.22f;
            usedTimer = true;
            return Unit.INSTANCE;
        }
        FastUse.INSTANCE.getMc().timer.timerSpeed = INSTANCE.getCustomTimer();
        usedTimer = true;
        if (!msTimer.hasTimePassed(INSTANCE.getDelay())) {
            return Unit.INSTANCE;
        }
        int n = INSTANCE.getCustomSpeed();
        int n4 = 0;
        while (n4 < n) {
            int it4 = n4++;
            boolean bl = false;
            PacketUtils.sendPacket$default(new C03PacketPlayer(MovementUtils.INSTANCE.getServerOnGround()), false, 2, null);
        }
        msTimer.reset();
        return Unit.INSTANCE;
    }

    private static final Unit onMove$lambda$7(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (FastUse.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        if (!ItemUtils.INSTANCE.isConsumingItem() || !INSTANCE.getNoMove()) {
            return Unit.INSTANCE;
        }
        event2.zero();
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FastUse.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(FastUse.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(FastUse.class, "customSpeed", "getCustomSpeed()I", 0)), Reflection.property1(new PropertyReference1Impl(FastUse.class, "customTimer", "getCustomTimer()F", 0)), Reflection.property1(new PropertyReference1Impl(FastUse.class, "noMove", "getNoMove()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FastUse();
        object = new String[]{"Instant", "NCP", "AAC", "Custom"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "NCP", null, 8, null);
        delay$delegate = Configurable.int$default(INSTANCE, "CustomDelay", 0, new IntRange(0, 300), null, FastUse::delay_delegate$lambda$0, 8, null);
        customSpeed$delegate = Configurable.int$default(INSTANCE, "CustomSpeed", 2, new IntRange(1, 35), null, FastUse::customSpeed_delegate$lambda$1, 8, null);
        customTimer$delegate = Configurable.float$default(INSTANCE, "CustomTimer", 1.1f, RangesKt.rangeTo(0.5f, 2.0f), null, FastUse::customTimer_delegate$lambda$2, 8, null);
        noMove$delegate = Configurable.boolean$default(INSTANCE, "NoMove", false, null, 4, null);
        msTimer = new MSTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = FastUse::onUpdate$lambda$6;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FastUse::onMove$lambda$7;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
    }
}

