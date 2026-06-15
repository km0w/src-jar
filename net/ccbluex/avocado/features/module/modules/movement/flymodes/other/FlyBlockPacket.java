/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import java.awt.Color;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.BlinkUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/FlyBlockPacket;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "visibleLimit", "", "placedCount", "limitBlock", "", "onPacket", "", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "onMotion", "Lnet/ccbluex/avocado/event/MotionEvent;", "onRender3D", "Lnet/ccbluex/avocado/event/Render3DEvent;", "onEnable", "onDisable", "isServerPacket", "packet", "", "isEntityMovementPacket", "Avocado"})
public final class FlyBlockPacket
extends FlyMode {
    @NotNull
    public static final FlyBlockPacket INSTANCE = new FlyBlockPacket();
    private static int visibleLimit = 4;
    private static int placedCount;
    private static boolean limitBlock;

    private FlyBlockPacket() {
        super("FlyBlockPacket");
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.isDead) {
            return;
        }
        if (event2.getEventType() == EventState.SEND) {
            Packet<?> packet2 = packet;
            if (packet2 instanceof C03PacketPlayer) {
                BlinkUtils.INSTANCE.blink(packet, event2, true, false);
            } else if (packet2 instanceof C08PacketPlayerBlockPlacement && limitBlock) {
                if (placedCount < visibleLimit) {
                    int n = placedCount;
                    placedCount = n + 1;
                } else {
                    BlinkUtils.INSTANCE.blink(packet, event2, true, false);
                }
            }
        }
        if (event2.getEventType() == EventState.RECEIVE && this.isServerPacket(packet) && !this.isEntityMovementPacket(packet)) {
            BlinkUtils.INSTANCE.blink(packet, event2, false, true);
        }
    }

    @Override
    public void onMotion(@NotNull MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getEventState() != EventState.POST) {
            return;
        }
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.isDead || player.ticksExisted <= 10) {
            BlinkUtils.INSTANCE.unblink();
        } else {
            BlinkUtils.INSTANCE.syncReceived();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onRender3D(@NotNull Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        List<Vec3> positions = BlinkUtils.INSTANCE.getPositions();
        if (positions.isEmpty()) {
            return;
        }
        Color color = new Color(150, 200, 255, 180);
        List<Vec3> list = positions;
        synchronized (list) {
            boolean bl = false;
            GL11.glPushMatrix();
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);
            GL11.glEnable(3042);
            GL11.glDisable(2929);
            FlyBlockPacket.INSTANCE.getMc().entityRenderer.disableLightmap();
            GL11.glLineWidth(2.2f);
            GL11.glBegin(3);
            RenderUtils.INSTANCE.glColor(color);
            double renderPosX = FlyBlockPacket.INSTANCE.getMc().getRenderManager().renderPosX;
            double renderPosY = FlyBlockPacket.INSTANCE.getMc().getRenderManager().renderPosY;
            double renderPosZ = FlyBlockPacket.INSTANCE.getMc().getRenderManager().renderPosZ;
            for (Vec3 vec : positions) {
                GL11.glVertex3d(vec.xCoord - renderPosX, vec.yCoord - renderPosY, vec.zCoord - renderPosZ);
            }
            GL11.glEnd();
            GL11.glEnable(2929);
            GL11.glDisable(2848);
            GL11.glDisable(3042);
            GL11.glEnable(3553);
            GL11.glPopMatrix();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override
    public void onEnable() {
        placedCount = 0;
        BlinkUtils.INSTANCE.unblink();
    }

    @Override
    public void onDisable() {
        BlinkUtils.INSTANCE.unblink();
    }

    private final boolean isServerPacket(Object packet) {
        String string = packet.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(string, "getSimpleName(...)");
        return StringsKt.startsWith$default(string, "S", false, 2, null);
    }

    private final boolean isEntityMovementPacket(Object packet) {
        String name;
        Object object = packet;
        return object instanceof S14PacketEntity || object instanceof S18PacketEntityTeleport || object instanceof S19PacketEntityHeadLook || object instanceof S0BPacketAnimation || object instanceof S0CPacketSpawnPlayer || object instanceof S1CPacketEntityMetadata ? true : Intrinsics.areEqual(name = packet.getClass().getSimpleName(), "S15PacketEntityRelMove") || Intrinsics.areEqual(name, "S17PacketEntityLookMove") || Intrinsics.areEqual(name, "S16PacketEntityLook");
    }

    static {
        limitBlock = true;
    }
}

