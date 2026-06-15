/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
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
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.script.remapper.Remapper;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.network.Packet;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020&H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u00020 \u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"\u00a8\u0006'"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/PacketDebugger;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "notify", "", "getNotify", "()Ljava/lang/String;", "notify$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "packetType", "getPacketType", "packetType$delegate", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "notificationStayTime", "", "getNotificationStayTime", "()F", "notificationStayTime$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "timer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "selectedPackets", "", "getSelectedPackets", "()Ljava/util/Set;", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "logPacket", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPacketDebugger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PacketDebugger.kt\nnet/ccbluex/avocado/features/module/modules/misc/PacketDebugger\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,81:1\n13409#2,2:82\n22#3,7:84\n*S KotlinDebug\n*F\n+ 1 PacketDebugger.kt\nnet/ccbluex/avocado/features/module/modules/misc/PacketDebugger\n*L\n64#1:82,2\n30#1:84,7\n*E\n"})
public final class PacketDebugger
extends Module {
    @NotNull
    public static final PacketDebugger INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue notify$delegate;
    @NotNull
    private static final ListValue packetType$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final FloatValue notificationStayTime$delegate;
    @NotNull
    private static final MSTimer timer;
    @NotNull
    private static final Set<String> selectedPackets;
    @NotNull
    private static final Unit onPacket;

    private PacketDebugger() {
        super("PacketDebugger", Category.MISC, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getNotify() {
        return (String)notify$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @NotNull
    public final String getPacketType() {
        return (String)packetType$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final float getNotificationStayTime() {
        return ((Number)notificationStayTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    @NotNull
    public final Set<String> getSelectedPackets() {
        return selectedPackets;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final void logPacket(PacketEvent event2) {
        StringBuilder stringBuilder;
        Packet<?> packet = event2.getPacket();
        String packetEvent = event2.isCancelled() ? "\u00a77(\u00a7cCancelled\u00a77)" : "";
        StringBuilder $this$logPacket_u24lambda_u243 = stringBuilder = new StringBuilder();
        boolean bl = false;
        $this$logPacket_u24lambda_u243.append("\n");
        $this$logPacket_u24lambda_u243.append("\u00a7aPacket: \u00a7b" + packet.getClass().getSimpleName() + " " + packetEvent + "\n");
        $this$logPacket_u24lambda_u243.append("\u00a7aEventType: \u00a7b" + event2.getEventType() + "\n");
        Class<?> clazz = null;
        for (clazz = packet.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
            Field[] fieldArray = clazz.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(fieldArray, "getDeclaredFields(...)");
            Object[] $this$forEach$iv = fieldArray;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Field field = (Field)element$iv;
                boolean bl2 = false;
                field.setAccessible(true);
                String string = field.getName();
                Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                $this$logPacket_u24lambda_u243.append("\u00a7a" + Remapper.INSTANCE.remapField(clazz, string) + ": \u00a7b" + field.get(packet) + "\n");
            }
        }
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String packetInfo = string;
        if (Intrinsics.areEqual(this.getNotify(), "Chat")) {
            ClientUtilsKt.chat(packetInfo);
        } else {
            Avocado.INSTANCE.getHud().addNotification(Notification.Companion.informative(this, packetInfo, (long)(this.getNotificationStayTime() * (float)1000)));
        }
    }

    private static final boolean notificationStayTime_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getNotify(), "Notification");
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onPacket$lambda$1(PacketEvent event) {
        block9: {
            block10: {
                block11: {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (PacketDebugger.INSTANCE.getMc().thePlayer == null || PacketDebugger.INSTANCE.getMc().theWorld == null) {
                        return Unit.INSTANCE;
                    }
                    packet = event.getPacket();
                    v0 = packet.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(v0, "getName(...)");
                    isServerPacket = StringsKt.startsWith$default(v0, "net.minecraft.network.play.server", false, 2, null);
                    v1 = packet.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(v1, "getName(...)");
                    isClientPacket = StringsKt.startsWith$default(v1, "net.minecraft.network.play.client", false, 2, null);
                    if (!PacketDebugger.timer.hasTimePassed(PacketDebugger.INSTANCE.getDelay())) break block9;
                    v2 = PacketDebugger.INSTANCE.getPacketType().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(v2, "toLowerCase(...)");
                    var4_4 = v2;
                    switch (var4_4.hashCode()) {
                        case -905826493: {
                            if (var4_4.equals("server")) break;
                            ** break;
                        }
                        case -1349088399: {
                            if (!var4_4.equals("custom")) {
                                ** break;
                            }
                            break block10;
                        }
                        case -1357712437: {
                            if (!var4_4.equals("client")) {
                                ** break;
                            }
                            break block11;
                        }
                        case 3029889: {
                            if (!var4_4.equals("both")) ** break;
                            PacketDebugger.INSTANCE.logPacket(event);
                            ** break;
                        }
                    }
                    if (!isServerPacket) ** break;
                    PacketDebugger.INSTANCE.logPacket(event);
                    ** break;
                }
                if (!isClientPacket) ** break;
                PacketDebugger.INSTANCE.logPacket(event);
                ** break;
            }
            if (!PacketDebugger.selectedPackets.contains(packet.getClass().getSimpleName())) ** break;
            PacketDebugger.INSTANCE.logPacket(event);
lbl41:
            // 12 sources

            PacketDebugger.timer.reset();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PacketDebugger.class, "notify", "getNotify()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(PacketDebugger.class, "packetType", "getPacketType()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(PacketDebugger.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(PacketDebugger.class, "notificationStayTime", "getNotificationStayTime()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new PacketDebugger();
        object = new String[]{"Chat", "Notification"};
        notify$delegate = Configurable.choices$default(INSTANCE, "Notify", (String[])object, "Chat", null, 8, null);
        object = new String[]{"Both", "Server", "Client", "Custom"};
        packetType$delegate = Configurable.choices$default(INSTANCE, "PacketType", (String[])object, "Both", null, 8, null);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 100, new IntRange(0, 1000), null, null, 24, null);
        notificationStayTime$delegate = INSTANCE.float("NotificationStayTime", 3.0f, RangesKt.rangeTo(0.5f, 60.0f), "Seconds", PacketDebugger::notificationStayTime_delegate$lambda$0);
        timer = new MSTimer();
        selectedPackets = new LinkedHashSet();
        object = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = PacketDebugger::onPacket$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

