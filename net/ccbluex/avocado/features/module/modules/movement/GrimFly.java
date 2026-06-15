/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.util.ChatComponentText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000eH\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0014\u0010\u001c\u001a\u00020\u00152\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\fH\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\n\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J+\u0010!\u001a\u0004\u0018\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020 0%H\u0002\u00a2\u0006\u0002\u0010&J\b\u0010'\u001a\u00020\u0015H\u0002J\b\u0010(\u001a\u00020\u0015H\u0002J\b\u0010/\u001a\u00020\u0015H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010)\u001a\u00020\u0015\u00a2\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0013\u0010-\u001a\u00020\u0015\u00a2\u0006\n\n\u0002\u0010,\u001a\u0004\b.\u0010+R\u0016\u00100\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u0010\u0007\u00a8\u00062"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/GrimFly;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "delayedPackets", "", "Lnet/minecraft/network/Packet;", "intercepting", "", "shouldStartFallFlying", "ticksUntilFallFlying", "", "msTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onEnable", "", "onDisable", "resetState", "clearQueue", "flushDelayedPackets", "displayMessage", "message", "sendPacket", "packet", "trySendStartFallFlying", "createCustomAction", "Lnet/minecraft/network/play/client/C0BPacketEntityAction$Action;", "modifyEnumValues", "actionClass", "Ljava/lang/Class;", "oldValues", "", "(Ljava/lang/Class;[Lnet/minecraft/network/play/client/C0BPacketEntityAction$Action;)Lnet/minecraft/network/play/client/C0BPacketEntityAction$Action;", "sendPositionPacket", "sendViaReflection", "onMotion", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "flushAndStopIntercepting", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGrimFly.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrimFly.kt\nnet/ccbluex/avocado/features/module/modules/movement/GrimFly\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,279:1\n1863#2,2:280\n22#3,7:282\n22#3,7:289\n*S KotlinDebug\n*F\n+ 1 GrimFly.kt\nnet/ccbluex/avocado/features/module/modules/movement/GrimFly\n*L\n66#1:280,2\n206#1:282,7\n221#1:289,7\n*E\n"})
public final class GrimFly
extends Module {
    @NotNull
    public static final GrimFly INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final List<Packet<?>> delayedPackets;
    private static boolean intercepting;
    private static boolean shouldStartFallFlying;
    private static int ticksUntilFallFlying;
    @NotNull
    private static final MSTimer msTimer;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onPacket;

    private GrimFly() {
        super("GrimFly", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @Override
    public void onEnable() {
        this.resetState(false);
        switch (this.getMode()) {
            case "Packet": {
                this.trySendStartFallFlying();
                break;
            }
            case "Reflection": {
                this.sendViaReflection();
                break;
            }
            case "Position": {
                this.sendPositionPacket();
            }
        }
    }

    @Override
    public void onDisable() {
        this.flushDelayedPackets();
        this.resetState(false);
    }

    private final void resetState(boolean clearQueue) {
        intercepting = false;
        shouldStartFallFlying = false;
        ticksUntilFallFlying = 0;
        if (clearQueue) {
            delayedPackets.clear();
        }
    }

    private final void flushDelayedPackets() {
        Iterable $this$forEach$iv = delayedPackets;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Packet packet = (Packet)element$iv;
            boolean bl = false;
            INSTANCE.getMc().getNetHandler().addToSendQueue(packet);
        }
        delayedPackets.clear();
    }

    private final void displayMessage(String message) {
        try {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP != null) {
                entityPlayerSP.addChatMessage(new ChatComponentText("\u00a77[\u00a7c\u00a7lGrimFly\u00a77] \u00a7r" + message));
            }
        }
        catch (Exception e2) {
            System.out.println((Object)("[GrimFly] " + message));
        }
    }

    private final void sendPacket(Packet<?> packet) {
        this.getMc().getNetHandler().addToSendQueue(packet);
    }

    private final void trySendStartFallFlying() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        try {
            Object object;
            Class<?> actionClass = Class.forName("net.minecraft.network.play.client.C0BPacketEntityAction$Action");
            try {
                object = actionClass.getField("START_FALL_FLYING").get(null);
                object = object instanceof C0BPacketEntityAction.Action ? (C0BPacketEntityAction.Action)((Object)object) : null;
            }
            catch (NoSuchFieldException e2) {
                object = null;
            }
            Object existingAction = object;
            if (existingAction != null) {
                C0BPacketEntityAction packet = new C0BPacketEntityAction(player, (C0BPacketEntityAction.Action)((Object)existingAction));
                this.sendPacket(packet);
                this.displayMessage("\u00a7aSent START_FALL_FLYING packet");
            } else {
                C0BPacketEntityAction.Action action = this.createCustomAction();
                if (action != null) {
                    C0BPacketEntityAction packet = new C0BPacketEntityAction(player, action);
                    this.sendPacket(packet);
                    this.displayMessage("\u00a7aSent custom fall flying packet");
                } else {
                    this.sendPositionPacket();
                }
            }
        }
        catch (Exception e3) {
            this.displayMessage("\u00a7cError: " + e3.getMessage());
        }
    }

    private final C0BPacketEntityAction.Action createCustomAction() {
        C0BPacketEntityAction.Action action;
        try {
            C0BPacketEntityAction.Action action2;
            Class<C0BPacketEntityAction.Action> actionClass = C0BPacketEntityAction.Action.class;
            C0BPacketEntityAction.Action[] actionArray = (C0BPacketEntityAction.Action[])actionClass.getEnumConstants();
            if (actionArray == null) {
                return null;
            }
            C0BPacketEntityAction.Action[] values2 = actionArray;
            try {
                Object object = new Class[]{String.class};
                Method method = actionClass.getMethod("valueOf", (Class<?>)object);
                Object[] objectArray = new Object[]{"START_FALL_FLYING"};
                object = method.invoke(null, objectArray);
                action2 = object instanceof C0BPacketEntityAction.Action ? (C0BPacketEntityAction.Action)((Object)object) : null;
            }
            catch (Exception e2) {
                action2 = this.modifyEnumValues(actionClass, values2);
            }
            action = action2;
        }
        catch (Exception e3) {
            action = null;
        }
        return action;
    }

    private final C0BPacketEntityAction.Action modifyEnumValues(Class<C0BPacketEntityAction.Action> actionClass, C0BPacketEntityAction.Action[] oldValues) {
        C0BPacketEntityAction.Action action;
        try {
            Field field = actionClass.getDeclaredField("$VALUES");
            Intrinsics.checkNotNullExpressionValue(field, "getDeclaredField(...)");
            Field valuesField = field;
            valuesField.setAccessible(true);
            Object object = Array.newInstance(actionClass, oldValues.length + 1);
            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.Array<net.minecraft.network.play.client.C0BPacketEntityAction.Action>");
            C0BPacketEntityAction.Action[] newValues = (C0BPacketEntityAction.Action[])object;
            System.arraycopy(oldValues, 0, newValues, 0, oldValues.length);
            Object[] objectArray = new Class[]{String.class, Integer.TYPE};
            Constructor<C0BPacketEntityAction.Action> constructor = actionClass.getDeclaredConstructor((Class<?>[])objectArray);
            Intrinsics.checkNotNullExpressionValue(constructor, "getDeclaredConstructor(...)");
            Constructor<C0BPacketEntityAction.Action> constructor2 = constructor;
            constructor2.setAccessible(true);
            objectArray = new Object[]{"START_FALL_FLYING", oldValues.length};
            C0BPacketEntityAction.Action newAction = constructor2.newInstance(objectArray);
            int n = oldValues.length;
            Intrinsics.checkNotNull((Object)newAction);
            newValues[n] = newAction;
            valuesField.set(null, newValues);
            action = newAction;
        }
        catch (Exception e2) {
            action = null;
        }
        return action;
    }

    private final void sendPositionPacket() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        C03PacketPlayer.C04PacketPlayerPosition packet = new C03PacketPlayer.C04PacketPlayerPosition(player.posX, player.posY + 0.42, player.posZ, false);
        this.sendPacket(packet);
        this.displayMessage("\u00a7eUsing position packet as fallback");
    }

    private final void sendViaReflection() {
        try {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return;
            }
            EntityPlayerSP player = entityPlayerSP;
            Class<?> packetClass = Class.forName("net.minecraft.network.play.client.C0BPacketEntityAction");
            Constructor<?>[] constructors = packetClass.getConstructors();
            Constructor<?> targetConstructor = null;
            Iterator<Constructor<?>> iterator2 = ArrayIteratorKt.iterator(constructors);
            while (iterator2.hasNext()) {
                Constructor<?> constructor = iterator2.next();
                Class<?>[] params = constructor.getParameterTypes();
                if (params.length != 2 || !Intrinsics.areEqual(params[0], Class.forName("net.minecraft.entity.Entity")) || !Intrinsics.areEqual(params[1], C0BPacketEntityAction.Action.class)) continue;
                targetConstructor = constructor;
                break;
            }
            if (targetConstructor != null) {
                C0BPacketEntityAction.Action sprintingAction = C0BPacketEntityAction.Action.START_SPRINTING;
                Object[] objectArray = new Object[]{player, sprintingAction};
                Object t = targetConstructor.newInstance(objectArray);
                Intrinsics.checkNotNull(t, "null cannot be cast to non-null type net.minecraft.network.Packet<*>");
                Packet packet = (Packet)t;
                this.sendPacket(packet);
                this.displayMessage("\u00a7aSent via reflection");
            }
        }
        catch (Exception e2) {
            this.displayMessage("\u00a7cReflection failed: " + e2.getMessage());
        }
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final void flushAndStopIntercepting() {
        this.flushDelayedPackets();
        intercepting = false;
        shouldStartFallFlying = false;
        ticksUntilFallFlying = 0;
        this.displayMessage("\u00a7eFlushed delayed packets");
    }

    @Override
    @Nullable
    public String getTag() {
        return this.getMode();
    }

    private static final Unit onMotion$lambda$1(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getEventState() == EventState.PRE) {
            EntityPlayerSP entityPlayerSP = GrimFly.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return Unit.INSTANCE;
            }
            EntityPlayerSP player = entityPlayerSP;
            if (shouldStartFallFlying) {
                int n = ticksUntilFallFlying;
                ticksUntilFallFlying = n + 1;
                if (ticksUntilFallFlying >= 8) {
                    INSTANCE.trySendStartFallFlying();
                    shouldStartFallFlying = false;
                    ticksUntilFallFlying = 0;
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$2(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        EntityPlayerSP entityPlayerSP = GrimFly.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        String string = packet.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
        boolean isClientPacket = StringsKt.startsWith$default(string, "net.minecraft.network.play.client", false, 2, null);
        if (packet instanceof S12PacketEntityVelocity && ((S12PacketEntityVelocity)packet).entityID == player.getEntityId()) {
            if (!intercepting && delayedPackets.isEmpty()) {
                intercepting = true;
                shouldStartFallFlying = false;
                ticksUntilFallFlying = 0;
                event2.cancelEvent();
                INSTANCE.displayMessage("\u00a7aIntercepted velocity packet");
            }
        } else if (packet instanceof S08PacketPlayerPosLook) {
            if (intercepting && !((Collection)delayedPackets).isEmpty()) {
                INSTANCE.flushAndStopIntercepting();
            }
        } else if (isClientPacket) {
            if (intercepting && Intrinsics.areEqual(packet.getClass().getSimpleName(), "C16PacketClientStatus")) {
                event2.cancelEvent();
                if (delayedPackets.isEmpty()) {
                    shouldStartFallFlying = true;
                    ticksUntilFallFlying = 0;
                }
                delayedPackets.add(packet);
                if (delayedPackets.size() > 200) {
                    INSTANCE.flushAndStopIntercepting();
                }
            } else if (packet instanceof C03PacketPlayer && intercepting && !((Collection)delayedPackets).isEmpty()) {
                INSTANCE.flushAndStopIntercepting();
            }
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(GrimFly.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new GrimFly();
        object = new String[]{"Packet", "Reflection", "Position"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Packet", null, 8, null);
        delayedPackets = new ArrayList();
        msTimer = new MSTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = GrimFly::onMotion$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = GrimFly::onPacket$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

