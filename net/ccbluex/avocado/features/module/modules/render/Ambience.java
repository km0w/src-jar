/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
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
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010-\u001a\u00020.H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020 8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001b\u0010%\u001a\u00020&8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u000e\u0010+\u001a\u00020,X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010/\u001a\u00020.\u00a2\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0013\u00103\u001a\u00020.\u00a2\u0006\n\n\u0002\u00102\u001a\u0004\b4\u00101\u00a8\u00065"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/Ambience;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "timeMode", "", "getTimeMode", "()Ljava/lang/String;", "timeMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "customWorldTime", "", "getCustomWorldTime", "()I", "customWorldTime$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "changeWorldTimeSpeed", "getChangeWorldTimeSpeed", "changeWorldTimeSpeed$delegate", "dynamicSpeed", "getDynamicSpeed", "dynamicSpeed$delegate", "weatherMode", "getWeatherMode", "weatherMode$delegate", "weatherStrength", "", "getWeatherStrength", "()F", "weatherStrength$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "worldColor", "", "getWorldColor", "()Z", "worldColor$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "i", "", "onDisable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAmbience.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ambience.kt\nnet/ccbluex/avocado/features/module/modules/render/Ambience\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,99:1\n22#2,7:100\n22#2,7:107\n*S KotlinDebug\n*F\n+ 1 Ambience.kt\nnet/ccbluex/avocado/features/module/modules/render/Ambience\n*L\n39#1:100,7\n87#1:107,7\n*E\n"})
public final class Ambience
extends Module {
    @NotNull
    public static final Ambience INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue timeMode$delegate;
    @NotNull
    private static final IntValue customWorldTime$delegate;
    @NotNull
    private static final IntValue changeWorldTimeSpeed$delegate;
    @NotNull
    private static final IntValue dynamicSpeed$delegate;
    @NotNull
    private static final ListValue weatherMode$delegate;
    @NotNull
    private static final FloatValue weatherStrength$delegate;
    @NotNull
    private static final BoolValue worldColor$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    private static long i;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onPacket;

    private Ambience() {
        super("Ambience", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getTimeMode() {
        return (String)timeMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getCustomWorldTime() {
        return ((Number)customWorldTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getChangeWorldTimeSpeed() {
        return ((Number)changeWorldTimeSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final int getDynamicSpeed() {
        return ((Number)dynamicSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final String getWeatherMode() {
        return (String)weatherMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final float getWeatherStrength() {
        return ((Number)weatherStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    public final boolean getWorldColor() {
        return (Boolean)worldColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    @NotNull
    public final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    @Override
    public void onDisable() {
        i = 0L;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private static final boolean customWorldTime_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getTimeMode(), "Custom");
    }

    private static final boolean changeWorldTimeSpeed_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getTimeMode(), "Normal");
    }

    private static final boolean dynamicSpeed_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getTimeMode(), "Dynamic");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final Unit onUpdate$lambda$3(UpdateEvent it) {
        float strength;
        block29: {
            Intrinsics.checkNotNullParameter(it, "it");
            String string = INSTANCE.getTimeMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            switch (string) {
                case "normal": {
                    i += (long)INSTANCE.getChangeWorldTimeSpeed();
                    Ambience.INSTANCE.getMc().theWorld.setWorldTime(i %= (long)24000);
                    break;
                }
                case "custom": {
                    Ambience.INSTANCE.getMc().theWorld.setWorldTime((long)INSTANCE.getCustomWorldTime() * (long)1000);
                    break;
                }
                case "day": {
                    Ambience.INSTANCE.getMc().theWorld.setWorldTime(2000L);
                    break;
                }
                case "dusk": {
                    Ambience.INSTANCE.getMc().theWorld.setWorldTime(13050L);
                    break;
                }
                case "night": {
                    Ambience.INSTANCE.getMc().theWorld.setWorldTime(16000L);
                    break;
                }
                case "dynamic": {
                    i = i < 24000L ? (i += (long)INSTANCE.getDynamicSpeed()) : 0L;
                    Ambience.INSTANCE.getMc().theWorld.setWorldTime(i);
                }
            }
            strength = RangesKt.coerceIn(INSTANCE.getWeatherStrength(), 0.0f, 1.0f);
            String string2 = INSTANCE.getWeatherMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
            String string3 = string2;
            switch (string3.hashCode()) {
                case 3492756: {
                    if (string3.equals("rain")) break;
                    return Unit.INSTANCE;
                }
                case -1334895388: {
                    if (!string3.equals("thunder")) {
                        return Unit.INSTANCE;
                    }
                    break block29;
                }
                case 114252: {
                    if (!string3.equals("sun")) return Unit.INSTANCE;
                    Ambience.INSTANCE.getMc().theWorld.setRainStrength(0.0f);
                    Ambience.INSTANCE.getMc().theWorld.setThunderStrength(0.0f);
                    return Unit.INSTANCE;
                }
            }
            Ambience.INSTANCE.getMc().theWorld.setRainStrength(strength);
            Ambience.INSTANCE.getMc().theWorld.setThunderStrength(0.0f);
            return Unit.INSTANCE;
        }
        Ambience.INSTANCE.getMc().theWorld.setRainStrength(strength);
        Ambience.INSTANCE.getMc().theWorld.setThunderStrength(strength);
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$4(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (!Intrinsics.areEqual(INSTANCE.getTimeMode(), "None") && packet instanceof S03PacketTimeUpdate) {
            event2.cancelEvent();
        }
        if (!Intrinsics.areEqual(INSTANCE.getWeatherMode(), "None") && packet instanceof S2BPacketChangeGameState) {
            int n = ((S2BPacketChangeGameState)packet).getGameState();
            boolean bl = 7 <= n ? n < 9 : false;
            if (bl) {
                event2.cancelEvent();
            }
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Ambience.class, "timeMode", "getTimeMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Ambience.class, "customWorldTime", "getCustomWorldTime()I", 0)), Reflection.property1(new PropertyReference1Impl(Ambience.class, "changeWorldTimeSpeed", "getChangeWorldTimeSpeed()I", 0)), Reflection.property1(new PropertyReference1Impl(Ambience.class, "dynamicSpeed", "getDynamicSpeed()I", 0)), Reflection.property1(new PropertyReference1Impl(Ambience.class, "weatherMode", "getWeatherMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Ambience.class, "weatherStrength", "getWeatherStrength()F", 0)), Reflection.property1(new PropertyReference1Impl(Ambience.class, "worldColor", "getWorldColor()Z", 0)), Reflection.property1(new PropertyReference1Impl(Ambience.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Ambience();
        object = new String[]{"None", "Normal", "Custom", "Day", "Dusk", "Night", "Dynamic"};
        timeMode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Custom", null, 8, null);
        customWorldTime$delegate = Configurable.int$default(INSTANCE, "Time", 6, new IntRange(0, 24), null, Ambience::customWorldTime_delegate$lambda$0, 8, null);
        changeWorldTimeSpeed$delegate = Configurable.int$default(INSTANCE, "TimeSpeed", 150, new IntRange(10, 500), null, Ambience::changeWorldTimeSpeed_delegate$lambda$1, 8, null);
        dynamicSpeed$delegate = Configurable.int$default(INSTANCE, "DynamicSpeed", 20, new IntRange(1, 50), null, Ambience::dynamicSpeed_delegate$lambda$2, 8, null);
        object = new String[]{"None", "Sun", "Rain", "Thunder"};
        weatherMode$delegate = Configurable.choices$default(INSTANCE, "WeatherMode", (String[])object, "None", null, 8, null);
        weatherStrength$delegate = new FloatValue("WeatherStrength", 1.0f, RangesKt.rangeTo(0.0f, 1.0f), null, 8, null);
        worldColor$delegate = Configurable.boolean$default(INSTANCE, "WorldColor", false, null, 4, null);
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(0, 90, 255), false, null, 12, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Ambience::onUpdate$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Ambience::onPacket$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

