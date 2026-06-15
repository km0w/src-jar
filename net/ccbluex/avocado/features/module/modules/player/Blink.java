/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.awt.Color;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.render.Breadcrumbs;
import net.ccbluex.avocado.utils.client.BlinkUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0006\u0010(\u001a\u00020\u000bJ\u0006\u0010)\u001a\u00020\u000bR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001e\u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\"\u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010!\u001a\u0004\b#\u0010 R\u0013\u0010$\u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010!\u001a\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b'\u0010\u0007\u00a8\u0006*"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/Blink;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "pulse", "", "getPulse", "()Z", "pulse$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "pulseDelay", "", "getPulseDelay", "()I", "pulseDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "fakePlayerMenu", "getFakePlayerMenu", "fakePlayerMenu$delegate", "pulseTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onEnable", "", "onDisable", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onMotion", "getOnMotion", "onRender3D", "getOnRender3D", "tag", "getTag", "blinkingSend", "blinkingReceive", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBlink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Blink.kt\nnet/ccbluex/avocado/features/module/modules/player/Blink\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,128:1\n22#2,7:129\n22#2,7:136\n22#2,7:143\n*S KotlinDebug\n*F\n+ 1 Blink.kt\nnet/ccbluex/avocado/features/module/modules/player/Blink\n*L\n42#1:129,7\n63#1:136,7\n91#1:143,7\n*E\n"})
public final class Blink
extends Module {
    @NotNull
    public static final Blink INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue pulse$delegate;
    @NotNull
    private static final IntValue pulseDelay$delegate;
    @NotNull
    private static final BoolValue fakePlayerMenu$delegate;
    @NotNull
    private static final MSTimer pulseTimer;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onRender3D;

    private Blink() {
        super("Blink", Category.PLAYER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getPulse() {
        return (Boolean)pulse$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final int getPulseDelay() {
        return ((Number)pulseDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final boolean getFakePlayerMenu() {
        return (Boolean)fakePlayerMenu$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    @Override
    public void onEnable() {
        pulseTimer.reset();
        if (this.getFakePlayerMenu()) {
            BlinkUtils.INSTANCE.addFakePlayer();
        }
    }

    @Override
    public void onDisable() {
        if (this.getMc().thePlayer == null) {
            return;
        }
        BlinkUtils.INSTANCE.unblink();
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(BlinkUtils.INSTANCE.getPackets().size() + BlinkUtils.INSTANCE.getPacketsReceived().size());
    }

    public final boolean blinkingSend() {
        return this.handleEvents() && (Intrinsics.areEqual(this.getMode(), "Sent") || Intrinsics.areEqual(this.getMode(), "Both"));
    }

    public final boolean blinkingReceive() {
        return this.handleEvents() && (Intrinsics.areEqual(this.getMode(), "Received") || Intrinsics.areEqual(this.getMode(), "Both"));
    }

    private static final boolean pulseDelay_delegate$lambda$0() {
        return INSTANCE.getPulse();
    }

    private static final Unit onPacket$lambda$1(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (Blink.INSTANCE.getMc().thePlayer == null || Blink.INSTANCE.getMc().thePlayer.isDead) {
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "sent": {
                BlinkUtils.INSTANCE.blink(packet, event2, true, false);
                break;
            }
            case "received": {
                BlinkUtils.INSTANCE.blink(packet, event2, false, true);
                break;
            }
            case "both": {
                BlinkUtils.blink$default(BlinkUtils.INSTANCE, packet, event2, null, null, 12, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onMotion$lambda$2(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getEventState() == EventState.POST) {
            EntityPlayerSP entityPlayerSP = Blink.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return Unit.INSTANCE;
            }
            EntityPlayerSP thePlayer = entityPlayerSP;
            if (thePlayer.isDead || Blink.INSTANCE.getMc().thePlayer.ticksExisted <= 10) {
                BlinkUtils.INSTANCE.unblink();
            }
            String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            String string2 = string;
            if (Intrinsics.areEqual(string2, "sent")) {
                BlinkUtils.INSTANCE.syncSent();
            } else if (Intrinsics.areEqual(string2, "received")) {
                BlinkUtils.INSTANCE.syncReceived();
            }
            if (INSTANCE.getPulse() && pulseTimer.hasTimePassed(INSTANCE.getPulseDelay())) {
                BlinkUtils.INSTANCE.unblink();
                if (INSTANCE.getFakePlayerMenu()) {
                    BlinkUtils.INSTANCE.addFakePlayer();
                }
                pulseTimer.reset();
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onRender3D$lambda$4(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Color color = Breadcrumbs.INSTANCE.getColors().color();
        List<Vec3> list = BlinkUtils.INSTANCE.getPositions();
        synchronized (list) {
            boolean bl = false;
            GL11.glPushMatrix();
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);
            GL11.glEnable(3042);
            GL11.glDisable(2929);
            Blink.INSTANCE.getMc().entityRenderer.disableLightmap();
            GL11.glBegin(3);
            RenderUtils.INSTANCE.glColor(color);
            double renderPosX = Blink.INSTANCE.getMc().getRenderManager().viewerPosX;
            double renderPosY = Blink.INSTANCE.getMc().getRenderManager().viewerPosY;
            double renderPosZ = Blink.INSTANCE.getMc().getRenderManager().viewerPosZ;
            for (Vec3 pos : BlinkUtils.INSTANCE.getPositions()) {
                GL11.glVertex3d(pos.xCoord - renderPosX, pos.yCoord - renderPosY, pos.zCoord - renderPosZ);
            }
            GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
            GL11.glEnd();
            GL11.glEnable(2929);
            GL11.glDisable(2848);
            GL11.glDisable(3042);
            GL11.glEnable(3553);
            GL11.glPopMatrix();
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Blink.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Blink.class, "pulse", "getPulse()Z", 0)), Reflection.property1(new PropertyReference1Impl(Blink.class, "pulseDelay", "getPulseDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Blink.class, "fakePlayerMenu", "getFakePlayerMenu()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Blink();
        object = new String[]{"Sent", "Received", "Both"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Sent", null, 8, null);
        pulse$delegate = Configurable.boolean$default(INSTANCE, "Pulse", false, null, 4, null);
        pulseDelay$delegate = Configurable.int$default(INSTANCE, "PulseDelay", 1000, new IntRange(500, 5000), null, Blink::pulseDelay_delegate$lambda$0, 8, null);
        fakePlayerMenu$delegate = Configurable.boolean$default(INSTANCE, "FakePlayer", true, null, 4, null);
        pulseTimer = new MSTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Blink::onPacket$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Blink::onMotion$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Blink::onRender3D$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

