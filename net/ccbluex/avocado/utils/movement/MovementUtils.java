/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.movement;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010!\u001a\u00020\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%H\u0007\u00a2\u0006\u0002\u0010&J2\u0010\u001f\u001a\u00020'*\u00020'2\b\b\u0002\u0010(\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020%2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020\u0006J\u0015\u0010*\u001a\u0004\u0018\u00010 2\u0006\u0010+\u001a\u00020%\u00a2\u0006\u0002\u0010,J\u000e\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020%R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u0011\u0010-\u001a\u00020%8F\u00a2\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b7\u0010/\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b;\u0010/\"\u0004\b<\u00109R\u001a\u0010=\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b>\u0010/\"\u0004\b?\u00109R\u0013\u0010@\u001a\u00020 \u00a2\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010B\u00a8\u0006D"}, d2={"Lnet/ccbluex/avocado/utils/movement/MovementUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "affectSprintOnAttack", "", "getAffectSprintOnAttack", "()Ljava/lang/Boolean;", "setAffectSprintOnAttack", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "value", "", "speed", "getSpeed", "()F", "setSpeed", "(F)V", "hasMotion", "getHasMotion", "()Z", "airTicks", "", "getAirTicks", "()I", "setAirTicks", "(I)V", "groundTicks", "getGroundTicks", "setGroundTicks", "strafe", "", "stopWhenNoInput", "moveEvent", "Lnet/ccbluex/avocado/event/MoveEvent;", "strength", "", "(FZLnet/ccbluex/avocado/event/MoveEvent;D)Lkotlin/Unit;", "Lnet/minecraft/util/Vec3;", "yaw", "moveCheck", "forward", "distance", "(D)Lkotlin/Unit;", "direction", "getDirection", "()D", "isOnGround", "height", "serverOnGround", "getServerOnGround", "setServerOnGround", "(Z)V", "serverX", "getServerX", "setServerX", "(D)V", "serverY", "getServerY", "setServerY", "serverZ", "getServerZ", "setServerZ", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nMovementUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovementUtils.kt\nnet/ccbluex/avocado/utils/movement/MovementUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,141:1\n1#2:142\n22#3,7:143\n*S KotlinDebug\n*F\n+ 1 MovementUtils.kt\nnet/ccbluex/avocado/utils/movement/MovementUtils\n*L\n123#1:143,7\n*E\n"})
public final class MovementUtils
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final MovementUtils INSTANCE;
    @Nullable
    private static Boolean affectSprintOnAttack;
    private static int airTicks;
    private static int groundTicks;
    private static boolean serverOnGround;
    private static double serverX;
    private static double serverY;
    private static double serverZ;
    @NotNull
    private static final Unit onPacket;

    private MovementUtils() {
    }

    @Nullable
    public final Boolean getAffectSprintOnAttack() {
        return affectSprintOnAttack;
    }

    public final void setAffectSprintOnAttack(@Nullable Boolean bl) {
        affectSprintOnAttack = bl;
    }

    public final float getSpeed() {
        float f;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP != null) {
            EntityPlayerSP $this$_get_speed__u24lambda_u240 = entityPlayerSP;
            boolean bl = false;
            f = (float)Math.sqrt($this$_get_speed__u24lambda_u240.motionX * $this$_get_speed__u24lambda_u240.motionX + $this$_get_speed__u24lambda_u240.motionZ * $this$_get_speed__u24lambda_u240.motionZ);
        } else {
            f = 0.0f;
        }
        return f;
    }

    public final void setSpeed(float value) {
        MovementUtils.strafe$default(this, value, false, null, 0.0, 14, null);
    }

    public final boolean getHasMotion() {
        boolean bl;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP != null) {
            EntityPlayerSP $this$_get_hasMotion__u24lambda_u241 = entityPlayerSP;
            boolean bl2 = false;
            bl = !($this$_get_hasMotion__u24lambda_u241.motionX == 0.0 && $this$_get_hasMotion__u24lambda_u241.motionY == 0.0 && $this$_get_hasMotion__u24lambda_u241.motionZ == 0.0);
        } else {
            bl = false;
        }
        return bl;
    }

    public final int getAirTicks() {
        return airTicks;
    }

    public final void setAirTicks(int n) {
        airTicks = n;
    }

    public final int getGroundTicks() {
        return groundTicks;
    }

    public final void setGroundTicks(int n) {
        groundTicks = n;
    }

    @JvmOverloads
    @Nullable
    public final Unit strafe(float speed, boolean stopWhenNoInput, @Nullable MoveEvent moveEvent, double strength) {
        Unit unit;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP != null) {
            EntityPlayerSP $this$strafe_u24lambda_u242 = entityPlayerSP;
            boolean bl = false;
            if (!PlayerExtensionKt.isMoving(MovementUtils.INSTANCE.getMc().thePlayer)) {
                if (stopWhenNoInput) {
                    MoveEvent moveEvent2 = moveEvent;
                    if (moveEvent2 != null) {
                        moveEvent2.zeroXZ();
                    }
                    PlayerExtensionKt.stopXZ($this$strafe_u24lambda_u242);
                }
            } else {
                double prevX = $this$strafe_u24lambda_u242.motionX * (1.0 - strength);
                double prevZ = $this$strafe_u24lambda_u242.motionZ * (1.0 - strength);
                double useSpeed = (double)speed * strength;
                double yaw = INSTANCE.getDirection();
                double x = -Math.sin(yaw) * useSpeed + prevX;
                double z = Math.cos(yaw) * useSpeed + prevZ;
                if (moveEvent != null) {
                    moveEvent.setX(x);
                    moveEvent.setZ(z);
                }
                $this$strafe_u24lambda_u242.motionX = x;
                $this$strafe_u24lambda_u242.motionZ = z;
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit;
    }

    public static /* synthetic */ Unit strafe$default(MovementUtils movementUtils, float f, boolean bl, MoveEvent moveEvent, double d2, int n, Object object) {
        if ((n & 1) != 0) {
            f = INSTANCE.getSpeed();
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            moveEvent = null;
        }
        if ((n & 8) != 0) {
            d2 = 1.0;
        }
        return movementUtils.strafe(f, bl, moveEvent, d2);
    }

    @NotNull
    public final Vec3 strafe(@NotNull Vec3 $this$strafe, float yaw, double speed, double strength, boolean moveCheck) {
        Intrinsics.checkNotNullParameter($this$strafe, "<this>");
        if (moveCheck) {
            return new Vec3(0.0, $this$strafe.yCoord, 0.0);
        }
        double prevX = $this$strafe.xCoord * (1.0 - strength);
        double prevZ = $this$strafe.zCoord * (1.0 - strength);
        double useSpeed = speed * strength;
        double angle = Math.toRadians(yaw);
        double newX = -Math.sin(angle) * useSpeed + prevX;
        double newZ = Math.cos(angle) * useSpeed + prevZ;
        return new Vec3(newX, $this$strafe.yCoord, newZ);
    }

    public static /* synthetic */ Vec3 strafe$default(MovementUtils movementUtils, Vec3 vec3, float f, double d2, double d3, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            f = MathExtensionsKt.toDegreesF(movementUtils.getDirection());
        }
        if ((n & 2) != 0) {
            d2 = Math.sqrt(vec3.xCoord * vec3.xCoord + vec3.zCoord * vec3.zCoord);
        }
        if ((n & 4) != 0) {
            d3 = 1.0;
        }
        if ((n & 8) != 0) {
            bl = false;
        }
        return movementUtils.strafe(vec3, f, d2, d3, bl);
    }

    @Nullable
    public final Unit forward(double distance) {
        Unit unit;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP != null) {
            EntityPlayerSP $this$forward_u24lambda_u243 = entityPlayerSP;
            boolean bl = false;
            double yaw = MathExtensionsKt.toRadiansD($this$forward_u24lambda_u243.rotationYaw);
            $this$forward_u24lambda_u243.setPosition($this$forward_u24lambda_u243.posX - Math.sin(yaw) * distance, $this$forward_u24lambda_u243.posY, $this$forward_u24lambda_u243.posZ + Math.cos(yaw) * distance);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit;
    }

    public final double getDirection() {
        double d2;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP != null) {
            EntityPlayerSP $this$_get_direction__u24lambda_u244 = entityPlayerSP;
            boolean bl = false;
            float yaw = $this$_get_direction__u24lambda_u244.rotationYaw;
            float forward = 1.0f;
            if ($this$_get_direction__u24lambda_u244.movementInput.moveForward < 0.0f) {
                yaw += 180.0f;
                forward = -0.5f;
            } else if ($this$_get_direction__u24lambda_u244.movementInput.moveForward > 0.0f) {
                forward = 0.5f;
            }
            if ($this$_get_direction__u24lambda_u244.movementInput.moveStrafe < 0.0f) {
                yaw += 90.0f * forward;
            } else if ($this$_get_direction__u24lambda_u244.movementInput.moveStrafe > 0.0f) {
                yaw -= 90.0f * forward;
            }
            d2 = MathExtensionsKt.toRadiansD(yaw);
        } else {
            d2 = 0.0;
        }
        return d2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isOnGround(double height) {
        if (this.getMc().theWorld == null) return false;
        if (this.getMc().thePlayer == null) return false;
        WorldClient worldClient = this.getMc().theWorld;
        Entity entity = this.getMc().thePlayer;
        AxisAlignedBB axisAlignedBB = this.getMc().thePlayer.getEntityBoundingBox();
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
        List<AxisAlignedBB> list = worldClient.getCollidingBoundingBoxes(entity, MathExtensionsKt.offset(axisAlignedBB, MathExtensionsKt.withY$default(MathExtensionsKt.getVec3_ZERO(), -height, false, 2, null)));
        Intrinsics.checkNotNullExpressionValue(list, "getCollidingBoundingBoxes(...)");
        if (((Collection)list).isEmpty()) return false;
        return true;
    }

    public final boolean getServerOnGround() {
        return serverOnGround;
    }

    public final void setServerOnGround(boolean bl) {
        serverOnGround = bl;
    }

    public final double getServerX() {
        return serverX;
    }

    public final void setServerX(double d2) {
        serverX = d2;
    }

    public final double getServerY() {
        return serverY;
    }

    public final void setServerY(double d2) {
        serverY = d2;
    }

    public final double getServerZ() {
        return serverZ;
    }

    public final void setServerZ(double d2) {
        serverZ = d2;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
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

    @JvmOverloads
    @Nullable
    public final Unit strafe(float speed, boolean stopWhenNoInput, @Nullable MoveEvent moveEvent) {
        return MovementUtils.strafe$default(this, speed, stopWhenNoInput, moveEvent, 0.0, 8, null);
    }

    @JvmOverloads
    @Nullable
    public final Unit strafe(float speed, boolean stopWhenNoInput) {
        return MovementUtils.strafe$default(this, speed, stopWhenNoInput, null, 0.0, 12, null);
    }

    @JvmOverloads
    @Nullable
    public final Unit strafe(float speed) {
        return MovementUtils.strafe$default(this, speed, false, null, 0.0, 14, null);
    }

    @JvmOverloads
    @Nullable
    public final Unit strafe() {
        return MovementUtils.strafe$default(this, 0.0f, false, null, 0.0, 15, null);
    }

    private static final Unit onPacket$lambda$5(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.isCancelled()) {
            return Unit.INSTANCE;
        }
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer) {
            serverOnGround = ((C03PacketPlayer)packet).onGround;
            if (((C03PacketPlayer)packet).isMoving()) {
                serverX = ((C03PacketPlayer)packet).x;
                serverY = ((C03PacketPlayer)packet).y;
                serverZ = ((C03PacketPlayer)packet).z;
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new MovementUtils();
        Listenable listenable = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = MovementUtils::onPacket$lambda$5;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

