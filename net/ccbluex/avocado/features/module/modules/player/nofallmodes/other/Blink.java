/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.other;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.modules.player.NoFall;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.injection.implementations.IMixinEntity;
import net.ccbluex.avocado.utils.client.BlinkUtils;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.FallingPlayer;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/Blink;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "blinked", "", "tick", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "onDisable", "", "onPacket", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "onRender3D", "Lnet/ccbluex/avocado/event/Render3DEvent;", "Avocado"})
public final class Blink
extends NoFallMode {
    @NotNull
    public static final Blink INSTANCE = new Blink();
    private static boolean blinked;
    @NotNull
    private static final TickTimer tick;

    private Blink() {
        super("Blink");
    }

    @Override
    public void onDisable() {
        BlinkUtils.INSTANCE.unblink();
        blinked = false;
        tick.reset();
    }

    @Override
    public void onPacket(@NotNull PacketEvent event2) {
        int it;
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (thePlayer.isDead) {
            return;
        }
        MovementInput movementInput = thePlayer.movementInput;
        Intrinsics.checkNotNullExpressionValue(movementInput, "movementInput");
        SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(movementInput);
        simPlayer.tick();
        if (simPlayer.getOnGround() && blinked && thePlayer.onGround) {
            tick.update();
            if (tick.hasTimePassed(100)) {
                BlinkUtils.INSTANCE.unblink();
                blinked = false;
                ClientUtilsKt.chat("Unblink");
                if (NoFall.INSTANCE.getAutoOff()) {
                    NoFall.INSTANCE.setState(false);
                }
                tick.reset();
            }
        }
        if (event2.getPacket() instanceof C03PacketPlayer && blinked && thePlayer.fallDistance > ((Number)NoFall.INSTANCE.getFallDist().getStart()).floatValue()) {
            if (thePlayer.fallDistance < ((Number)NoFall.INSTANCE.getFallDist().getEndInclusive()).floatValue()) {
                if (blinked) {
                    ((C03PacketPlayer)event2.getPacket()).onGround = thePlayer.ticksExisted % 2 == 0;
                }
            } else {
                ClientUtilsKt.chat("rewriting ground");
                BlinkUtils.INSTANCE.unblink();
                blinked = false;
                ((C03PacketPlayer)event2.getPacket()).onGround = false;
            }
        }
        int n = 2;
        int n2 = 0;
        while (n2 < n) {
            it = n2++;
            boolean bl = false;
            simPlayer.tick();
        }
        if (simPlayer.isOnLadder() || simPlayer.getInWater() || simPlayer.isInLava() || simPlayer.isInWeb() || simPlayer.isCollided()) {
            return;
        }
        if (thePlayer.motionY > 0.0 && blinked) {
            return;
        }
        if (simPlayer.getOnGround()) {
            return;
        }
        if (NoFall.INSTANCE.getCheckFallDist()) {
            n = 6;
            n2 = 0;
            while (n2 < n) {
                it = n2++;
                boolean bl = false;
                simPlayer.tick();
            }
        }
        FallingPlayer fallingPlayer = new FallingPlayer(thePlayer, false, 2, null);
        if ((NoFall.INSTANCE.getCheckFallDist() && simPlayer.getFallDistance() > ((Number)NoFall.INSTANCE.getFallDist().getStart()).floatValue() || !NoFall.INSTANCE.getCheckFallDist() && fallingPlayer.findCollision(60) != null && simPlayer.getMotionY() < 0.0) && thePlayer.onGround && !blinked) {
            blinked = true;
            if (NoFall.INSTANCE.getFakePlayer()) {
                BlinkUtils.INSTANCE.addFakePlayer();
            }
            ClientUtilsKt.chat("Blinked");
            BlinkUtils.blink$default(BlinkUtils.INSTANCE, packet, event2, null, null, 12, null);
        }
    }

    @Override
    public void onRender3D(@NotNull Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!NoFall.INSTANCE.getSimulateDebug()) {
            return;
        }
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        MovementInput movementInput = thePlayer.movementInput;
        Intrinsics.checkNotNullExpressionValue(movementInput, "movementInput");
        SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(movementInput);
        int n = 4;
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            simPlayer.tick();
        }
        EntityPlayerSP $this$onRender3D_u24lambda_u243 = thePlayer;
        boolean bl = false;
        IMixinEntity targetEntity = thePlayer;
        if (targetEntity.getTruePos()) {
            Vec3 vec3 = simPlayer.getPos();
            RenderManager renderManager = INSTANCE.getMc().getRenderManager();
            Intrinsics.checkNotNullExpressionValue(renderManager, "getRenderManager(...)");
            Vec3 pos = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
            AxisAlignedBB axisAlignedBB = $this$onRender3D_u24lambda_u243.getEntityBoundingBox();
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
            AxisAlignedBB axisAlignedBB2 = MathExtensionsKt.offset(axisAlignedBB, MathExtensionsKt.plus(MathExtensionsKt.unaryMinus(PlayerExtensionKt.getCurrPos($this$onRender3D_u24lambda_u243)), pos));
            Intrinsics.checkNotNull(axisAlignedBB2);
            Color color = Color.BLUE;
            Intrinsics.checkNotNullExpressionValue(color, "BLUE");
            RenderUtils.INSTANCE.drawBacktrackBox(axisAlignedBB2, color);
        }
    }

    static {
        tick = new TickTimer();
    }
}

