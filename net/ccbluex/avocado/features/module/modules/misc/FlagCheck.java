/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.exploit.Disabler;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0017\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010;\u001a\u00020<H\u0002J\b\u0010J\u001a\u00020<H\u0016J\u0018\u0010O\u001a\u00020\u001d2\u0006\u0010P\u001a\u00020\u001d2\u0006\u0010Q\u001a\u00020\u001dH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0013R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b&\u0010\u001fR\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001b\u0010.\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b/\u0010\u0013R\u000e\u00101\u001a\u000202X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u00106\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020207X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u00109\u001a\b\u0012\u0004\u0012\u0002080:X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u000202X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020CX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020CX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020CX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020CX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020CX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010K\u001a\u00020<\u00a2\u0006\n\n\u0002\u0010N\u001a\u0004\bL\u0010MR\u0013\u0010R\u001a\u00020<\u00a2\u0006\n\n\u0002\u0010N\u001a\u0004\bS\u0010MR\u0013\u0010T\u001a\u00020<\u00a2\u0006\n\n\u0002\u0010N\u001a\u0004\bU\u0010MR\u0013\u0010V\u001a\u00020<\u00a2\u0006\n\n\u0002\u0010N\u001a\u0004\bW\u0010MR\u0013\u0010X\u001a\u00020<\u00a2\u0006\n\n\u0002\u0010N\u001a\u0004\bY\u0010M\u00a8\u0006Z"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/FlagCheck;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "renderServerPos", "", "getRenderServerPos", "()Ljava/lang/String;", "renderServerPos$delegate", "Lnet/ccbluex/avocado/config/Value;", "resetFlagCounterTicks", "", "getResetFlagCounterTicks", "()I", "resetFlagCounterTicks$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "ghostBlockCheck", "", "getGhostBlockCheck", "()Z", "ghostBlockCheck$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "ghostBlockDelay", "getGhostBlockDelay", "ghostBlockDelay$delegate", "rubberbandCheck", "getRubberbandCheck", "rubberbandCheck$delegate", "rubberbandThreshold", "", "getRubberbandThreshold", "()F", "rubberbandThreshold$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "colors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "boxColors", "scale", "getScale", "scale$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "fontShadow", "getFontShadow", "fontShadow$delegate", "lastCheckTime", "", "flagCount", "lastYaw", "lastPitch", "blockPlacementAttempts", "", "Lnet/minecraft/util/BlockPos;", "successfulPlacements", "", "clearFlags", "", "lagbackDetected", "forceRotateDetected", "lastServerPos", "Lnet/minecraft/util/Vec3;", "serverPosTime", "lastMotionX", "", "lastMotionY", "lastMotionZ", "lastPosX", "lastPosY", "lastPosZ", "resetTicks", "onDisable", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "calculateAngleDelta", "newAngle", "oldAngle", "onUpdate", "getOnUpdate", "onRender3D", "getOnRender3D", "onTick", "getOnTick", "onWorld", "getOnWorld", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFlagCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlagCheck.kt\nnet/ccbluex/avocado/features/module/modules/misc/FlagCheck\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,331:1\n22#2,7:332\n22#2,7:339\n22#2,7:346\n22#2,7:353\n22#2,7:360\n*S KotlinDebug\n*F\n+ 1 FlagCheck.kt\nnet/ccbluex/avocado/features/module/modules/misc/FlagCheck\n*L\n105#1:332,7\n167#1:339,7\n260#1:346,7\n313#1:353,7\n328#1:360,7\n*E\n"})
public final class FlagCheck
extends Module {
    @NotNull
    public static final FlagCheck INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final Value renderServerPos$delegate;
    @NotNull
    private static final IntValue resetFlagCounterTicks$delegate;
    @NotNull
    private static final BoolValue ghostBlockCheck$delegate;
    @NotNull
    private static final IntValue ghostBlockDelay$delegate;
    @NotNull
    private static final BoolValue rubberbandCheck$delegate;
    @NotNull
    private static final FloatValue rubberbandThreshold$delegate;
    @NotNull
    private static final ColorSettingsInteger colors;
    @NotNull
    private static final ColorSettingsInteger boxColors;
    @NotNull
    private static final FloatValue scale$delegate;
    @NotNull
    private static final FontValue font$delegate;
    @NotNull
    private static final BoolValue fontShadow$delegate;
    private static long lastCheckTime;
    private static int flagCount;
    private static float lastYaw;
    private static float lastPitch;
    @NotNull
    private static Map<BlockPos, Long> blockPlacementAttempts;
    @NotNull
    private static Set<BlockPos> successfulPlacements;
    private static boolean lagbackDetected;
    private static boolean forceRotateDetected;
    @Nullable
    private static Vec3 lastServerPos;
    private static long serverPosTime;
    private static double lastMotionX;
    private static double lastMotionY;
    private static double lastMotionZ;
    private static double lastPosX;
    private static double lastPosY;
    private static double lastPosZ;
    private static int resetTicks;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onWorld;

    private FlagCheck() {
        super("FlagCheck", Category.MISC, 0, false, null, null, false, true, false, false, 892, null);
    }

    private final String getRenderServerPos() {
        return (String)renderServerPos$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getResetFlagCounterTicks() {
        return ((Number)resetFlagCounterTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final boolean getGhostBlockCheck() {
        return (Boolean)ghostBlockCheck$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final int getGhostBlockDelay() {
        return ((Number)ghostBlockDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final boolean getRubberbandCheck() {
        return (Boolean)rubberbandCheck$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final float getRubberbandThreshold() {
        return ((Number)rubberbandThreshold$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final FontRenderer getFont() {
        return (FontRenderer)font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7]);
    }

    private final boolean getFontShadow() {
        return (Boolean)fontShadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final void clearFlags() {
        flagCount = 0;
        blockPlacementAttempts.clear();
        successfulPlacements.clear();
        lastServerPos = null;
        serverPosTime = 0L;
    }

    @Override
    public void onDisable() {
        resetTicks = 0;
        this.clearFlags();
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final float calculateAngleDelta(float newAngle, float oldAngle) {
        float delta = newAngle - oldAngle;
        if (delta > 180.0f) {
            delta -= (float)360;
        }
        if (delta < -180.0f) {
            delta += (float)360;
        }
        return Math.abs(delta);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    private static final boolean ghostBlockDelay_delegate$lambda$0() {
        return INSTANCE.getGhostBlockCheck();
    }

    private static final boolean rubberbandThreshold_delegate$lambda$1() {
        return INSTANCE.getRubberbandCheck();
    }

    private static final boolean colors$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getRenderServerPos(), "Box");
    }

    private static final boolean boxColors$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getRenderServerPos(), "Box");
    }

    private static final boolean scale_delegate$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getRenderServerPos(), "Box");
    }

    private static final boolean font_delegate$lambda$5() {
        return Intrinsics.areEqual(INSTANCE.getRenderServerPos(), "Box");
    }

    private static final boolean fontShadow_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getRenderServerPos(), "Box");
    }

    private static final Unit onPacket$lambda$7(PacketEvent event2) {
        Packet<?> packet;
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = FlagCheck.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Packet<?> packet2 = event2.getPacket();
        if (player.ticksExisted <= 100) {
            return Unit.INSTANCE;
        }
        if (player.isDead || player.capabilities.isFlying && player.capabilities.disableDamage && !player.onGround) {
            return Unit.INSTANCE;
        }
        if (packet2 instanceof S08PacketPlayerPosLook) {
            int n;
            float deltaYaw = INSTANCE.calculateAngleDelta(((S08PacketPlayerPosLook)packet2).getYaw(), lastYaw);
            float deltaPitch = INSTANCE.calculateAngleDelta(((S08PacketPlayerPosLook)packet2).getPitch(), lastPitch);
            lastServerPos = new Vec3(((S08PacketPlayerPosLook)packet2).getX(), ((S08PacketPlayerPosLook)packet2).getY(), ((S08PacketPlayerPosLook)packet2).getZ());
            serverPosTime = System.currentTimeMillis();
            if (deltaYaw > 90.0f || deltaPitch > 90.0f) {
                forceRotateDetected = true;
                n = flagCount;
                flagCount = n + 1;
                ClientUtilsKt.chat("\u00a7dDetected \u00a73Force-Rotate \u00a7e(" + MathKt.roundToLong(deltaYaw) + "\u00b0 | " + MathKt.roundToLong(deltaPitch) + "\u00b0) \u00a7b(\u00a7c" + flagCount + "x\u00a7b)");
            } else {
                forceRotateDetected = false;
            }
            if (!forceRotateDetected) {
                lagbackDetected = true;
                n = flagCount;
                flagCount = n + 1;
                ClientUtilsKt.chat("\u00a7dDetected \u00a73Lagback \u00a7b(\u00a7c" + flagCount + "x\u00a7b)");
            }
            if (player.ticksExisted % 3 == 0) {
                lagbackDetected = false;
            }
            lastYaw = FlagCheck.INSTANCE.getMc().thePlayer.rotationYawHead;
            lastPitch = FlagCheck.INSTANCE.getMc().thePlayer.rotationPitch;
        }
        if (packet2 instanceof C08PacketPlayerBlockPlacement) {
            BlockPos blockPos = ((C08PacketPlayerBlockPlacement)packet2).getPosition();
            blockPlacementAttempts.put(blockPos, System.currentTimeMillis());
            Intrinsics.checkNotNull(blockPos);
            successfulPlacements.add(blockPos);
        }
        if ((packet = packet2) instanceof S01PacketJoinGame || packet instanceof S00PacketDisconnect) {
            INSTANCE.clearFlags();
        }
        return Unit.INSTANCE;
    }

    private static final boolean onUpdate$lambda$10$lambda$8(long $currentTime, WorldClient $world, Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        BlockPos blockPos = (BlockPos)entry.getKey();
        long timestamp = ((Number)entry.getValue()).longValue();
        if ($currentTime - timestamp > (long)INSTANCE.getGhostBlockDelay()) {
            if (blockPos.compareTo(BlockPos.ORIGIN) < 0) {
                return false;
            }
            Block block = $world.getBlockState(blockPos).getBlock();
            if (Intrinsics.areEqual(block, Blocks.air) && successfulPlacements.contains(blockPos)) {
                int n = flagCount;
                flagCount = n + 1;
                ClientUtilsKt.chat("\u00a7dDetected \u00a73GhostBlock \u00a7b(\u00a7c" + flagCount + "x\u00a7b)");
                successfulPlacements.clear();
                return true;
            }
        }
        return false;
    }

    private static final boolean onUpdate$lambda$10$lambda$9(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onUpdate$lambda$10(UpdateEvent it) {
        long currentTime;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = FlagCheck.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = FlagCheck.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        if (player.isDead || FlagCheck.INSTANCE.getMc().currentScreen instanceof GuiGameOver || player.ticksExisted <= 100) {
            return Unit.INSTANCE;
        }
        if (lastServerPos != null && System.currentTimeMillis() - serverPosTime > 5000L) {
            lastServerPos = null;
        }
        if (INSTANCE.getGhostBlockCheck() && (!Disabler.INSTANCE.handleEvents() || Disabler.INSTANCE.handleEvents() && !Disabler.INSTANCE.getVerusFly()) && (currentTime = System.currentTimeMillis()) - lastCheckTime > 2000L) {
            lastCheckTime = currentTime;
            blockPlacementAttempts.entrySet().removeIf(arg_0 -> FlagCheck.onUpdate$lambda$10$lambda$9(arg_0 -> FlagCheck.onUpdate$lambda$10$lambda$8(currentTime, world, arg_0), arg_0));
        }
        List invalidReason = new ArrayList();
        if (player.getHealth() <= 0.0f) {
            invalidReason.add("Health");
        }
        if (player.getFoodStats().getFoodLevel() <= 0) {
            invalidReason.add("Hunger");
        }
        if (!((Collection)invalidReason).isEmpty()) {
            int n = flagCount;
            flagCount = n + 1;
            String reasonString = CollectionsKt.joinToString$default(invalidReason, " \u00a78|\u00a7e ", null, null, 0, null, null, 62, null);
            ClientUtilsKt.chat("\u00a7dDetected \u00a73Invalid \u00a7e" + reasonString + " \u00a7b(\u00a7c" + flagCount + "x\u00a7b)");
            invalidReason.clear();
        }
        if (!INSTANCE.getRubberbandCheck() || player.capabilities.isFlying && player.capabilities.disableDamage && !player.onGround) {
            return Unit.INSTANCE;
        }
        double motionX = player.motionX;
        double motionY = player.motionY;
        double motionZ = player.motionZ;
        double deltaX = player.posX - lastPosX;
        double deltaY = player.posY - lastPosY;
        double deltaZ = player.posZ - lastPosZ;
        double distanceTraveled = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
        List rubberbandReason = new ArrayList();
        if (distanceTraveled > (double)INSTANCE.getRubberbandThreshold()) {
            rubberbandReason.add("Invalid Position");
        }
        if ((Math.abs(motionX) > (double)INSTANCE.getRubberbandThreshold() || Math.abs(motionY) > (double)INSTANCE.getRubberbandThreshold() || Math.abs(motionZ) > (double)INSTANCE.getRubberbandThreshold()) && !player.isCollided && !player.onGround) {
            rubberbandReason.add("Invalid Motion");
        }
        if (!((Collection)rubberbandReason).isEmpty()) {
            int n = flagCount;
            flagCount = n + 1;
            String reasonString = CollectionsKt.joinToString$default(rubberbandReason, " \u00a78|\u00a7e ", null, null, 0, null, null, 62, null);
            ClientUtilsKt.chat("\u00a7dDetected \u00a73Rubberband \u00a78(\u00a7e" + reasonString + "\u00a78) \u00a7b(\u00a7c" + flagCount + "x\u00a7b)");
            rubberbandReason.clear();
        }
        lastPosX = player.prevPosX;
        lastPosY = player.prevPosY;
        lastPosZ = player.prevPosZ;
        lastMotionX = motionX;
        lastMotionY = motionY;
        lastMotionZ = motionZ;
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$11(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = FlagCheck.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        RenderManager renderManager = INSTANCE.getMc().getRenderManager();
        Vec3 vec3 = lastServerPos;
        if (vec3 == null) {
            return Unit.INSTANCE;
        }
        Vec3 pos = vec3;
        if (!Intrinsics.areEqual(INSTANCE.getRenderServerPos(), "Box")) {
            return Unit.INSTANCE;
        }
        long remainingTime = RangesKt.coerceAtLeast(((long)6000 - (System.currentTimeMillis() - serverPosTime)) / (long)1000, 0L);
        String text = "Last Position: " + remainingTime + "sec";
        GL11.glPushAttrib(8192);
        GL11.glPushMatrix();
        Intrinsics.checkNotNull(renderManager);
        Vec3 vec32 = MathExtensionsKt.minus(pos, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1(vec32);
        double y = MathExtensionsKt.component2(vec32);
        double z = MathExtensionsKt.component3(vec32);
        GL11.glTranslated(x, y + 2.5, z);
        GL11.glRotatef(-renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        int[] nArray = new int[]{2896, 2929};
        RenderUtils.INSTANCE.disableGlCap(nArray);
        RenderUtils.INSTANCE.enableGlCap(3042);
        GL11.glBlendFunc(770, 771);
        FontRenderer fontRenderer = INSTANCE.getFont();
        double scale = RangesKt.coerceIn(player.getDistanceSq(pos.xCoord, pos.yCoord, pos.zCoord) / (double)8.0f, 1.5, 5.0) / (double)100.0f * (double)INSTANCE.getScale();
        GL11.glScaled(-scale, -scale, scale);
        float width = (float)fontRenderer.getStringWidth(text) * 0.5f;
        fontRenderer.drawString(text, -width, Intrinsics.areEqual(fontRenderer, Fonts.INSTANCE.getMinecraftFont()) ? 1.0f : 1.5f, colors.color().getRGB(), INSTANCE.getFontShadow());
        RenderUtils.INSTANCE.resetCaps();
        GL11.glPopMatrix();
        GL11.glPopAttrib();
        Vec3 vec33 = lastServerPos;
        Intrinsics.checkNotNull(vec33);
        double d2 = vec33.xCoord;
        Vec3 vec34 = lastServerPos;
        Intrinsics.checkNotNull(vec34);
        double d3 = vec34.yCoord;
        Vec3 vec35 = lastServerPos;
        Intrinsics.checkNotNull(vec35);
        RenderUtils.INSTANCE.drawPosBox(d2, d3, vec35.zCoord, 0.8f, 2.0f, boxColors.color(), true);
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$12(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (FlagCheck.INSTANCE.getMc().thePlayer == null || FlagCheck.INSTANCE.getMc().theWorld == null) {
            return Unit.INSTANCE;
        }
        if (resetTicks >= INSTANCE.getResetFlagCounterTicks()) {
            INSTANCE.clearFlags();
            resetTicks = 0;
            return Unit.INSTANCE;
        }
        if (FlagCheck.INSTANCE.getMc().thePlayer.ticksExisted > 100) {
            int n = resetTicks;
            resetTicks = n + 1;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$13(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.clearFlags();
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "renderServerPos", "getRenderServerPos()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "resetFlagCounterTicks", "getResetFlagCounterTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "ghostBlockCheck", "getGhostBlockCheck()Z", 0)), Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "ghostBlockDelay", "getGhostBlockDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "rubberbandCheck", "getRubberbandCheck()Z", 0)), Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "rubberbandThreshold", "getRubberbandThreshold()F", 0)), Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(FlagCheck.class, "fontShadow", "getFontShadow()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FlagCheck();
        object = new String[]{"None", "Box"};
        renderServerPos$delegate = Configurable.choices$default(INSTANCE, "RenderServerPos-Mode", (String[])object, "None", null, 8, null).subjective();
        resetFlagCounterTicks$delegate = Configurable.int$default(INSTANCE, "ResetCounterTicks", 5000, new IntRange(1000, 10000), null, null, 24, null);
        ghostBlockCheck$delegate = Configurable.boolean$default(INSTANCE, "GhostBlock-Check", true, null, 4, null);
        ghostBlockDelay$delegate = Configurable.int$default(INSTANCE, "GhostBlockDelay", 750, new IntRange(500, 1000), null, FlagCheck::ghostBlockDelay_delegate$lambda$0, 8, null);
        rubberbandCheck$delegate = Configurable.boolean$default(INSTANCE, "Rubberband-Check", false, null, 4, null);
        rubberbandThreshold$delegate = Configurable.float$default(INSTANCE, "RubberBandThreshold", 5.0f, RangesKt.rangeTo(0.05f, 10.0f), null, FlagCheck::rubberbandThreshold_delegate$lambda$1, 8, null);
        colors = new ColorSettingsInteger(INSTANCE, "TextColor", null, true, FlagCheck::colors$lambda$2, 4, null);
        boxColors = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "BoxColor", null, false, FlagCheck::boxColors$lambda$3, 12, null), 255, 255, 0, 0, 12, null);
        scale$delegate = Configurable.float$default(INSTANCE, "Scale", 1.0f, RangesKt.rangeTo(1.0f, 6.0f), null, FlagCheck::scale_delegate$lambda$4, 8, null);
        font$delegate = INSTANCE.font("Font", Fonts.INSTANCE.getFontProductSans45(), FlagCheck::font_delegate$lambda$5);
        fontShadow$delegate = INSTANCE.boolean("Shadow", true, FlagCheck::fontShadow_delegate$lambda$6);
        blockPlacementAttempts = new LinkedHashMap();
        successfulPlacements = new LinkedHashSet();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = FlagCheck::onPacket$lambda$7;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FlagCheck::onUpdate$lambda$10;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FlagCheck::onRender3D$lambda$11;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FlagCheck::onTick$lambda$12;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FlagCheck::onWorld$lambda$13;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

