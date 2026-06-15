/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0012H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0016\u001a\u00020\u0012\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/Sneak;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "stopMove", "", "getStopMove", "()Z", "stopMove$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "sneaking", "onMotion", "", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onWorld", "getOnWorld", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSneak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sneak.kt\nnet/ccbluex/avocado/features/module/modules/movement/Sneak\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,92:1\n22#2,7:93\n22#2,7:100\n*S KotlinDebug\n*F\n+ 1 Sneak.kt\nnet/ccbluex/avocado/features/module/modules/movement/Sneak\n*L\n29#1:93,7\n74#1:100,7\n*E\n"})
public final class Sneak
extends Module {
    @NotNull
    public static final Sneak INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue stopMove$delegate;
    private static boolean sneaking;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onWorld;

    private Sneak() {
        super("Sneak", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final boolean getStopMove() {
        return (Boolean)stopMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @Override
    public void onDisable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        String string = this.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "legit": {
                if (GameSettings.isKeyDown(this.getMc().gameSettings.keyBindSneak)) break;
                this.getMc().gameSettings.keyBindSneak.pressed = false;
                break;
            }
            case "minesecure": 
            case "vanilla": 
            case "switch": {
                PacketUtils.sendPacket$default(new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.STOP_SNEAKING), false, 2, null);
            }
        }
        sneaking = false;
    }

    private static final Unit onMotion$lambda$0(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (INSTANCE.getStopMove() && PlayerExtensionKt.isMoving(Sneak.INSTANCE.getMc().thePlayer)) {
            if (sneaking) {
                INSTANCE.onDisable();
            }
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "legit": {
                Sneak.INSTANCE.getMc().gameSettings.keyBindSneak.pressed = true;
                break;
            }
            case "vanilla": {
                if (sneaking) {
                    return Unit.INSTANCE;
                }
                PacketUtils.sendPacket$default(new C0BPacketEntityAction(Sneak.INSTANCE.getMc().thePlayer, C0BPacketEntityAction.Action.START_SNEAKING), false, 2, null);
                break;
            }
            case "switch": {
                switch (WhenMappings.$EnumSwitchMapping$0[event2.getEventState().ordinal()]) {
                    case 1: {
                        Packet[] packetArray = new Packet[]{new C0BPacketEntityAction(Sneak.INSTANCE.getMc().thePlayer, C0BPacketEntityAction.Action.START_SNEAKING), new C0BPacketEntityAction(Sneak.INSTANCE.getMc().thePlayer, C0BPacketEntityAction.Action.STOP_SNEAKING)};
                        PacketUtils.sendPackets$default(packetArray, false, 2, null);
                        break;
                    }
                    case 2: {
                        Packet[] packetArray = new Packet[]{new C0BPacketEntityAction(Sneak.INSTANCE.getMc().thePlayer, C0BPacketEntityAction.Action.STOP_SNEAKING), new C0BPacketEntityAction(Sneak.INSTANCE.getMc().thePlayer, C0BPacketEntityAction.Action.START_SNEAKING)};
                        PacketUtils.sendPackets$default(packetArray, false, 2, null);
                    }
                }
                break;
            }
            case "minesecure": {
                if (event2.getEventState() == EventState.PRE) {
                    return Unit.INSTANCE;
                }
                PacketUtils.sendPacket$default(new C0BPacketEntityAction(Sneak.INSTANCE.getMc().thePlayer, C0BPacketEntityAction.Action.START_SNEAKING), false, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$1(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        sneaking = false;
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Sneak.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Sneak.class, "stopMove", "getStopMove()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Sneak();
        object = new String[]{"Legit", "Vanilla", "Switch", "MineSecure"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "MineSecure", null, 8, null);
        stopMove$delegate = Configurable.boolean$default(INSTANCE, "StopMove", false, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Sneak::onMotion$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Sneak::onWorld$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EventState.values().length];
            try {
                nArray[EventState.PRE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EventState.POST.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

