/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u00020\f\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0011\u001a\u00020\f\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/Freeze;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "motionX", "", "motionY", "motionZ", "x", "y", "z", "onEnable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFreeze.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Freeze.kt\nnet/ccbluex/avocado/features/module/modules/movement/Freeze\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,63:1\n22#2,7:64\n22#2,7:71\n*S KotlinDebug\n*F\n+ 1 Freeze.kt\nnet/ccbluex/avocado/features/module/modules/movement/Freeze\n*L\n35#1:64,7\n42#1:71,7\n*E\n"})
public final class Freeze
extends Module {
    @NotNull
    public static final Freeze INSTANCE;
    private static double motionX;
    private static double motionY;
    private static double motionZ;
    private static double x;
    private static double y;
    private static double z;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onPacket;

    private Freeze() {
        super("Freeze", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @Override
    public void onEnable() {
        if (this.getMc().thePlayer == null) {
            return;
        }
        x = this.getMc().thePlayer.posX;
        y = this.getMc().thePlayer.posY;
        z = this.getMc().thePlayer.posZ;
        motionX = this.getMc().thePlayer.motionX;
        motionY = this.getMc().thePlayer.motionY;
        motionZ = this.getMc().thePlayer.motionZ;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    public void onDisable() {
        this.getMc().thePlayer.motionX = motionX;
        this.getMc().thePlayer.motionY = motionY;
        this.getMc().thePlayer.motionZ = motionZ;
        this.getMc().thePlayer.setPositionAndRotation(x, y, z, this.getMc().thePlayer.rotationYaw, this.getMc().thePlayer.rotationPitch);
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Freeze.INSTANCE.getMc().thePlayer.motionX = 0.0;
        Freeze.INSTANCE.getMc().thePlayer.motionY = 0.0;
        Freeze.INSTANCE.getMc().thePlayer.motionZ = 0.0;
        Freeze.INSTANCE.getMc().thePlayer.setPositionAndRotation(x, y, z, Freeze.INSTANCE.getMc().thePlayer.rotationYaw, Freeze.INSTANCE.getMc().thePlayer.rotationPitch);
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$1(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getPacket() instanceof C03PacketPlayer) {
            event2.cancelEvent();
        }
        if (event2.getPacket() instanceof S08PacketPlayerPosLook) {
            x = ((S08PacketPlayerPosLook)event2.getPacket()).getX();
            y = ((S08PacketPlayerPosLook)event2.getPacket()).getY();
            z = ((S08PacketPlayerPosLook)event2.getPacket()).getZ();
            motionX = 0.0;
            motionY = 0.0;
            motionZ = 0.0;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        INSTANCE = new Freeze();
        Listenable listenable = INSTANCE;
        Function1<Event, Unit> action$iv = Freeze::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Freeze::onPacket$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

