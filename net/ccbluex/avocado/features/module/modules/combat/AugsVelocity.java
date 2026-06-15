/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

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
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010H\u001a\u00020>H\u0002J\b\u0010I\u001a\u00020>H\u0002J\b\u0010J\u001a\u00020>H\u0002J(\u0010K\u001a\u00020>2\u0006\u0010L\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020OH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b \u0010\u0016R\u001b\u0010\"\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001cR\u001b\u0010%\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u000f\u001a\u0004\b&\u0010\rR\u001b\u0010(\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u000f\u001a\u0004\b)\u0010\rR\u001b\u0010+\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u0018\u001a\u0004\b,\u0010\u0016R\u001b\u0010.\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u000f\u001a\u0004\b/\u0010\rR\u001b\u00101\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\u0018\u001a\u0004\b2\u0010\u0016R\u001b\u00104\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\u0018\u001a\u0004\b5\u0010\u0016R\u000e\u00107\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000209X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010;\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b<\u0010\u0007R\u0013\u0010=\u001a\u00020>\u00a2\u0006\n\n\u0002\u0010A\u001a\u0004\b?\u0010@R\u0013\u0010B\u001a\u00020>\u00a2\u0006\n\n\u0002\u0010A\u001a\u0004\bC\u0010@R\u0013\u0010D\u001a\u00020>\u00a2\u0006\n\n\u0002\u0010A\u001a\u0004\bE\u0010@R\u0013\u0010F\u001a\u00020>\u00a2\u0006\n\n\u0002\u0010A\u001a\u0004\bG\u0010@R\u0018\u0010P\u001a\u00020\u0014*\u00020Q8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bP\u0010R\u00a8\u0006S"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AugsVelocity;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "xzValue", "", "getXzValue", "()I", "xzValue$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "yValue", "getYValue", "yValue$delegate", "ignoreExplosion", "", "getIgnoreExplosion", "()Z", "ignoreExplosion$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "xzValueIntave", "", "getXzValueIntave", "()F", "xzValueIntave$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "jumpIntave", "getJumpIntave", "jumpIntave$delegate", "pushXZ", "getPushXZ", "pushXZ$delegate", "pushStart", "getPushStart", "pushStart$delegate", "pushEnd", "getPushEnd", "pushEnd$delegate", "pushOnGround", "getPushOnGround", "pushOnGround$delegate", "reverseStart", "getReverseStart", "reverseStart$delegate", "reverseStrafe", "getReverseStrafe", "reverseStrafe$delegate", "hitBug", "getHitBug", "hitBug$delegate", "counter", "timeHelper", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "timeDelay", "tag", "getTag", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onUpdate", "getOnUpdate", "onJump", "getOnJump", "onMotion", "getOnMotion", "pushGround", "push", "reverse", "strafe", "yaw", "forward", "speed", "", "isMoving2", "Lnet/minecraft/client/entity/EntityPlayerSP;", "(Lnet/minecraft/client/entity/EntityPlayerSP;)Z", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAugsVelocity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AugsVelocity.kt\nnet/ccbluex/avocado/features/module/modules/combat/AugsVelocity\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,224:1\n22#2,7:225\n22#2,7:232\n22#2,7:239\n22#2,7:246\n*S KotlinDebug\n*F\n+ 1 AugsVelocity.kt\nnet/ccbluex/avocado/features/module/modules/combat/AugsVelocity\n*L\n48#1:225,7\n118#1:232,7\n126#1:239,7\n135#1:246,7\n*E\n"})
public final class AugsVelocity
extends Module {
    @NotNull
    public static final AugsVelocity INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final IntValue xzValue$delegate;
    @NotNull
    private static final IntValue yValue$delegate;
    @NotNull
    private static final BoolValue ignoreExplosion$delegate;
    @NotNull
    private static final FloatValue xzValueIntave$delegate;
    @NotNull
    private static final BoolValue jumpIntave$delegate;
    @NotNull
    private static final FloatValue pushXZ$delegate;
    @NotNull
    private static final IntValue pushStart$delegate;
    @NotNull
    private static final IntValue pushEnd$delegate;
    @NotNull
    private static final BoolValue pushOnGround$delegate;
    @NotNull
    private static final IntValue reverseStart$delegate;
    @NotNull
    private static final BoolValue reverseStrafe$delegate;
    @NotNull
    private static final BoolValue hitBug$delegate;
    private static int counter;
    @NotNull
    private static final MSTimer timeHelper;
    @NotNull
    private static final MSTimer timeDelay;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onMotion;

    private AugsVelocity() {
        super("AugsVelocity", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getXzValue() {
        return ((Number)xzValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getYValue() {
        return ((Number)yValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final boolean getIgnoreExplosion() {
        return (Boolean)ignoreExplosion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final float getXzValueIntave() {
        return ((Number)xzValueIntave$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final boolean getJumpIntave() {
        return (Boolean)jumpIntave$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final float getPushXZ() {
        return ((Number)pushXZ$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final int getPushStart() {
        return ((Number)pushStart$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final int getPushEnd() {
        return ((Number)pushEnd$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).intValue();
    }

    private final boolean getPushOnGround() {
        return (Boolean)pushOnGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final int getReverseStart() {
        return ((Number)reverseStart$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).intValue();
    }

    private final boolean getReverseStrafe() {
        return (Boolean)reverseStrafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getHitBug() {
        return (Boolean)hitBug$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    private final void pushGround() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.hurtTime > 0) {
            player.onGround = true;
        }
    }

    private final void push() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        int hurtTime = player.hurtTime;
        int maxTime = Math.max(this.getPushStart(), this.getPushEnd());
        int minTime = Math.min(this.getPushStart(), this.getPushEnd());
        boolean bl = minTime <= hurtTime ? hurtTime <= maxTime : false;
        if (bl) {
            player.moveFlying(0.0f, 0.98f, this.getPushXZ() / 100.0f);
            if (this.getPushOnGround()) {
                player.onGround = true;
            }
        }
    }

    private final void reverse() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.hurtTime == this.getReverseStart()) {
            player.motionX *= -1.0;
            player.motionZ *= -1.0;
        }
    }

    private final void strafe(float yaw, float forward, float strafe, double speed) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        float moveForward = forward;
        float moveStrafe = strafe;
        float rotationYaw = yaw;
        if (moveForward == 0.0f && moveStrafe == 0.0f) {
            player.motionX = 0.0;
            player.motionZ = 0.0;
            return;
        }
        if (!(moveForward == 0.0f)) {
            if (moveStrafe > 0.0f) {
                rotationYaw += moveForward > 0.0f ? -45.0f : 45.0f;
            } else if (moveStrafe < 0.0f) {
                rotationYaw += moveForward > 0.0f ? 45.0f : -45.0f;
            }
            moveStrafe = 0.0f;
            moveForward = moveForward > 0.0f ? 1.0f : -1.0f;
        }
        double rad = Math.toRadians(rotationYaw + 90.0f);
        player.motionX = (double)moveForward * speed * Math.cos(rad) + (double)moveStrafe * speed * Math.sin(rad);
        player.motionZ = (double)moveForward * speed * Math.sin(rad) - (double)moveStrafe * speed * Math.cos(rad);
    }

    private final boolean isMoving2(EntityPlayerSP $this$isMoving2) {
        return !($this$isMoving2.moveForward == 0.0f) || !($this$isMoving2.moveStrafing == 0.0f);
    }

    private static final boolean xzValue_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Basic");
    }

    private static final boolean yValue_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Basic");
    }

    private static final boolean ignoreExplosion_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Basic");
    }

    private static final boolean xzValueIntave_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final boolean jumpIntave_delegate$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final boolean pushXZ_delegate$lambda$5() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Push") || Intrinsics.areEqual(INSTANCE.getMode(), "PushGround");
    }

    private static final boolean pushStart_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Push");
    }

    private static final boolean pushEnd_delegate$lambda$7() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Push");
    }

    private static final boolean pushOnGround_delegate$lambda$8() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Push");
    }

    private static final boolean reverseStart_delegate$lambda$9() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Reverse");
    }

    private static final boolean reverseStrafe_delegate$lambda$10() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Reverse");
    }

    private static final Unit onPacket$lambda$11(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        EntityPlayerSP entityPlayerSP = AugsVelocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        switch (INSTANCE.getMode()) {
            case "Basic": {
                Packet<?> packet2 = packet;
                if (packet2 instanceof S12PacketEntityVelocity) {
                    if (((S12PacketEntityVelocity)packet).entityID != player.getEntityId()) break;
                    if (INSTANCE.getXzValue() <= 0 && INSTANCE.getYValue() <= 0) {
                        event2.cancelEvent();
                        return Unit.INSTANCE;
                    }
                    ((S12PacketEntityVelocity)packet).motionX = (int)((double)(((S12PacketEntityVelocity)packet).motionX * INSTANCE.getXzValue()) / 100.0);
                    ((S12PacketEntityVelocity)packet).motionY = (int)((double)(((S12PacketEntityVelocity)packet).motionY * INSTANCE.getYValue()) / 100.0);
                    ((S12PacketEntityVelocity)packet).motionZ = (int)((double)(((S12PacketEntityVelocity)packet).motionZ * INSTANCE.getXzValue()) / 100.0);
                    break;
                }
                if (!(packet2 instanceof S27PacketExplosion)) break;
                if (!INSTANCE.getIgnoreExplosion()) {
                    return Unit.INSTANCE;
                }
                if (INSTANCE.getXzValue() <= 0 && INSTANCE.getYValue() <= 0) {
                    event2.cancelEvent();
                    return Unit.INSTANCE;
                }
                float oldX = ((S27PacketExplosion)packet).field_149152_f;
                float oldY = ((S27PacketExplosion)packet).field_149153_g;
                float oldZ = ((S27PacketExplosion)packet).field_149159_h;
                ((S27PacketExplosion)packet).field_149152_f = oldX * (float)INSTANCE.getXzValue() / 100.0f;
                ((S27PacketExplosion)packet).field_149153_g = oldY * (float)INSTANCE.getYValue() / 100.0f;
                ((S27PacketExplosion)packet).field_149159_h = oldZ * (float)INSTANCE.getXzValue() / 100.0f;
                break;
            }
            case "Spoof": {
                if (!(packet instanceof S12PacketEntityVelocity) || ((S12PacketEntityVelocity)packet).entityID != player.getEntityId()) break;
                event2.cancelEvent();
                player.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(player.posX + (double)((S12PacketEntityVelocity)packet).motionX / 8000.0, player.posY + (double)((S12PacketEntityVelocity)packet).motionY / 8000.0, player.posZ + (double)((S12PacketEntityVelocity)packet).motionZ / 8000.0, false));
                break;
            }
            case "Intave": {
                if (!(packet instanceof S12PacketEntityVelocity) || ((S12PacketEntityVelocity)packet).entityID != player.getEntityId()) break;
                ((S12PacketEntityVelocity)packet).motionX = (int)((float)((S12PacketEntityVelocity)packet).motionX * INSTANCE.getXzValueIntave());
                ((S12PacketEntityVelocity)packet).motionZ = (int)((float)((S12PacketEntityVelocity)packet).motionZ * INSTANCE.getXzValueIntave());
            }
        }
        if (packet instanceof S29PacketSoundEffect && INSTANCE.getHitBug() && (StringsKt.equals(((S29PacketSoundEffect)packet).getSoundName(), "game.player.hurt", true) || StringsKt.equals(((S29PacketSoundEffect)packet).getSoundName(), "game.player.die", true))) {
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final Unit onUpdate$lambda$12(UpdateEvent it) {
        block6: {
            Intrinsics.checkNotNullParameter(it, "it");
            String string = INSTANCE.getMode();
            switch (string.hashCode()) {
                case -1530467646: {
                    if (!string.equals("Reverse")) {
                        return Unit.INSTANCE;
                    }
                    break block6;
                }
                case 2499386: {
                    if (string.equals("Push")) break;
                    return Unit.INSTANCE;
                }
                case -1047784095: {
                    if (!string.equals("PushGround")) return Unit.INSTANCE;
                    INSTANCE.pushGround();
                    return Unit.INSTANCE;
                }
            }
            INSTANCE.push();
            return Unit.INSTANCE;
        }
        INSTANCE.reverse();
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$13(JumpEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = AugsVelocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Intave") && INSTANCE.getJumpIntave() && player.hurtTime == 9 && player.onGround) {
            int n = counter;
            counter = n + 1;
            if (n % 2 == 0) {
                // empty if block
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onMotion$lambda$14(MotionEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = AugsVelocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        String string = INSTANCE.getMode();
        if (Intrinsics.areEqual(string, "Test")) {
            if (player.hurtTime > 2) {
                if (INSTANCE.isMoving2(player)) {
                    double speed = 0.01;
                    INSTANCE.strafe(player.rotationYaw, player.moveForward, player.moveStrafing, speed);
                }
                if (player.hurtTime == 9 && player.onGround) {
                    player.jump();
                }
            }
        } else if (Intrinsics.areEqual(string, "Reverse") && INSTANCE.getReverseStrafe()) {
            int speed = INSTANCE.getReverseStart();
            int n = player.hurtTime;
            boolean bl = 1 <= n ? n <= speed : false;
            if (bl && INSTANCE.isMoving2(player)) {
                double speed2 = Math.sqrt(player.motionX * player.motionX + player.motionZ * player.motionZ);
                INSTANCE.strafe(player.rotationYaw, player.moveForward, player.moveStrafing, speed2);
            }
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "xzValue", "getXzValue()I", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "yValue", "getYValue()I", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "ignoreExplosion", "getIgnoreExplosion()Z", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "xzValueIntave", "getXzValueIntave()F", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "jumpIntave", "getJumpIntave()Z", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "pushXZ", "getPushXZ()F", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "pushStart", "getPushStart()I", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "pushEnd", "getPushEnd()I", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "pushOnGround", "getPushOnGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "reverseStart", "getReverseStart()I", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "reverseStrafe", "getReverseStrafe()Z", 0)), Reflection.property1(new PropertyReference1Impl(AugsVelocity.class, "hitBug", "getHitBug()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AugsVelocity();
        object = new String[]{"Basic", "Legit", "PushGround", "Push", "Intave", "Reverse", "Spoof", "Test"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Basic", null, 8, null);
        xzValue$delegate = Configurable.int$default(INSTANCE, "XZ-Velocity", 20, new IntRange(0, 100), null, AugsVelocity::xzValue_delegate$lambda$0, 8, null);
        yValue$delegate = Configurable.int$default(INSTANCE, "Y-Velocity", 20, new IntRange(0, 100), null, AugsVelocity::yValue_delegate$lambda$1, 8, null);
        ignoreExplosion$delegate = INSTANCE.boolean("Explosion", true, AugsVelocity::ignoreExplosion_delegate$lambda$2);
        xzValueIntave$delegate = Configurable.float$default(INSTANCE, "Intave-XZ", 0.6f, RangesKt.rangeTo(-1.0f, 1.0f), null, AugsVelocity::xzValueIntave_delegate$lambda$3, 8, null);
        jumpIntave$delegate = INSTANCE.boolean("Intave-Jump", false, AugsVelocity::jumpIntave_delegate$lambda$4);
        pushXZ$delegate = Configurable.float$default(INSTANCE, "Push-XZ", 1.1f, RangesKt.rangeTo(0.01f, 20.0f), null, AugsVelocity::pushXZ_delegate$lambda$5, 8, null);
        pushStart$delegate = Configurable.int$default(INSTANCE, "Push-Start", 9, new IntRange(1, 10), null, AugsVelocity::pushStart_delegate$lambda$6, 8, null);
        pushEnd$delegate = Configurable.int$default(INSTANCE, "Push-End", 2, new IntRange(1, 10), null, AugsVelocity::pushEnd_delegate$lambda$7, 8, null);
        pushOnGround$delegate = INSTANCE.boolean("Push-OnGround", false, AugsVelocity::pushOnGround_delegate$lambda$8);
        reverseStart$delegate = Configurable.int$default(INSTANCE, "Reverse-Start", 9, new IntRange(1, 10), null, AugsVelocity::reverseStart_delegate$lambda$9, 8, null);
        reverseStrafe$delegate = INSTANCE.boolean("Reverse-Strafe", false, AugsVelocity::reverseStrafe_delegate$lambda$10);
        hitBug$delegate = Configurable.boolean$default(INSTANCE, "HitBug", false, null, 4, null);
        timeHelper = new MSTimer();
        timeDelay = new MSTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AugsVelocity::onPacket$lambda$11;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AugsVelocity::onUpdate$lambda$12;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AugsVelocity::onJump$lambda$13;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AugsVelocity::onMotion$lambda$14;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
    }
}

