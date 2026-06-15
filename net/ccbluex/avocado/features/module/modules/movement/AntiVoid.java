/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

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
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.player.Blink;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Tower;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.BlinkUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.movement.FallingPlayer;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.minecraft.block.BlockAir;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovementInput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u00100\u001a\u000201H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b \u0010\rR\u001b\u0010\"\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b#\u0010\u001cR\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u00102\u001a\u000201\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0013\u00106\u001a\u000201\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b7\u00104R\u0013\u00108\u001a\u000201\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b9\u00104R\u0013\u0010:\u001a\u000201\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b;\u00104\u00a8\u0006<"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/AntiVoid;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "maxFallDistance", "", "getMaxFallDistance", "()I", "maxFallDistance$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "maxDistanceWithoutGround", "", "getMaxDistanceWithoutGround", "()F", "maxDistanceWithoutGround$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "blinkDelay", "getBlinkDelay", "blinkDelay$delegate", "onScaffold", "", "getOnScaffold", "()Z", "onScaffold$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "ticksToDelay", "getTicksToDelay", "ticksToDelay$delegate", "indicator", "getIndicator", "indicator$delegate", "Lnet/ccbluex/avocado/config/Value;", "detectedLocation", "Lnet/minecraft/util/BlockPos;", "lastFound", "prevX", "", "prevY", "prevZ", "shouldSimulateBlock", "shouldBlink", "pauseTicks", "onDisable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onBlockBB", "getOnBlockBB", "onPacket", "getOnPacket", "onRender3D", "getOnRender3D", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAntiVoid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AntiVoid.kt\nnet/ccbluex/avocado/features/module/modules/movement/AntiVoid\n+ 2 WaitTickUtils.kt\nnet/ccbluex/avocado/utils/timing/WaitTickUtils\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,254:1\n20#2,2:255\n22#3,7:257\n22#3,7:264\n22#3,7:271\n22#3,7:278\n*S KotlinDebug\n*F\n+ 1 AntiVoid.kt\nnet/ccbluex/avocado/features/module/modules/movement/AntiVoid\n*L\n144#1:255,2\n77#1:257,7\n152#1:264,7\n167#1:271,7\n213#1:278,7\n*E\n"})
public final class AntiVoid
extends Module {
    @NotNull
    public static final AntiVoid INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final IntValue maxFallDistance$delegate;
    @NotNull
    private static final FloatValue maxDistanceWithoutGround$delegate;
    @NotNull
    private static final IntValue blinkDelay$delegate;
    @NotNull
    private static final BoolValue onScaffold$delegate;
    @NotNull
    private static final IntValue ticksToDelay$delegate;
    @NotNull
    private static final Value indicator$delegate;
    @Nullable
    private static BlockPos detectedLocation;
    private static float lastFound;
    private static double prevX;
    private static double prevY;
    private static double prevZ;
    private static boolean shouldSimulateBlock;
    private static boolean shouldBlink;
    private static int pauseTicks;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onBlockBB;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onRender3D;

    private AntiVoid() {
        super("AntiVoid", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getMaxFallDistance() {
        return ((Number)maxFallDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final float getMaxDistanceWithoutGround() {
        return ((Number)maxDistanceWithoutGround$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final int getBlinkDelay() {
        return ((Number)blinkDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final boolean getOnScaffold() {
        return (Boolean)onScaffold$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final int getTicksToDelay() {
        return ((Number)ticksToDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final boolean getIndicator() {
        return (Boolean)indicator$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    @Override
    public void onDisable() {
        prevX = 0.0;
        prevY = 0.0;
        prevZ = 0.0;
        pauseTicks = 0;
        shouldSimulateBlock = false;
        shouldBlink = false;
        BlinkUtils.INSTANCE.unblink();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnBlockBB() {
        return onBlockBB;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private static final boolean maxDistanceWithoutGround_delegate$lambda$0() {
        return !Intrinsics.areEqual(INSTANCE.getMode(), "Blink");
    }

    private static final boolean blinkDelay_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Blink");
    }

    private static final boolean onScaffold_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Blink");
    }

    private static final boolean ticksToDelay_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Blink") && !INSTANCE.getOnScaffold();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onUpdate$lambda$6(UpdateEvent it) {
        EntityPlayerSP thePlayer;
        block31: {
            Intrinsics.checkNotNullParameter(it, "it");
            detectedLocation = null;
            EntityPlayerSP entityPlayerSP = AntiVoid.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return Unit.INSTANCE;
            }
            thePlayer = entityPlayerSP;
            if (thePlayer.onGround) {
                BlockPos blockPos = new BlockPos(thePlayer).down();
                Intrinsics.checkNotNullExpressionValue(blockPos, "down(...)");
                if (!(BlockExtensionKt.getBlock(blockPos) instanceof BlockAir)) {
                    prevX = thePlayer.prevPosX;
                    prevY = thePlayer.prevPosY;
                    prevZ = thePlayer.prevPosZ;
                    shouldSimulateBlock = false;
                }
            }
            if (thePlayer.onGround || thePlayer.isOnLadder() || thePlayer.isInWater()) break block31;
            FallingPlayer fallingPlayer = new FallingPlayer(thePlayer, false, 2, null);
            FallingPlayer.CollisionResult collisionResult = fallingPlayer.findCollision(60);
            BlockPos blockPos = detectedLocation = collisionResult != null ? collisionResult.getPos() : null;
            if (detectedLocation != null) {
                double d2 = thePlayer.posY;
                BlockPos blockPos2 = detectedLocation;
                Intrinsics.checkNotNull(blockPos2);
                if (Math.abs(d2 - (double)blockPos2.getY()) + (double)thePlayer.fallDistance <= (double)INSTANCE.getMaxFallDistance()) {
                    lastFound = thePlayer.fallDistance;
                }
            }
            if (!(thePlayer.fallDistance - lastFound > INSTANCE.getMaxDistanceWithoutGround())) break block31;
            String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            switch (string) {
                case "teleportback": {
                    thePlayer.setPositionAndUpdate(prevX, prevY, prevZ);
                    thePlayer.fallDistance = 0.0f;
                    thePlayer.motionY = 0.0;
                    break;
                }
                case "flyflag": {
                    thePlayer.motionY += 0.1;
                    thePlayer.fallDistance = 0.0f;
                    break;
                }
                case "ongroundspoof": {
                    PacketUtils.sendPacket$default(new C03PacketPlayer(true), false, 2, null);
                    break;
                }
                case "motionteleport-flag": {
                    thePlayer.setPositionAndUpdate(thePlayer.posX, thePlayer.posY + (double)1.0f, thePlayer.posZ);
                    PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(thePlayer.posX, thePlayer.posY, thePlayer.posZ, true), false, 2, null);
                    thePlayer.motionY = 0.1;
                    MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
                    thePlayer.fallDistance = 0.0f;
                    break;
                }
                case "ghostblock": {
                    shouldSimulateBlock = true;
                }
            }
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Blink")) {
            MovementInput movementInput = thePlayer.movementInput;
            Intrinsics.checkNotNullExpressionValue(movementInput, "movementInput");
            SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(movementInput);
            int n = 20;
            int n2 = 0;
            while (n2 < n) {
                int it2 = n2++;
                boolean bl = false;
                simPlayer.tick();
            }
            if (simPlayer.isOnLadder() || simPlayer.getInWater() || simPlayer.isInLava() || simPlayer.isInWeb() || simPlayer.isSneaking()) {
                if (BlinkUtils.INSTANCE.isBlinking()) {
                    BlinkUtils.INSTANCE.unblink();
                }
                return Unit.INSTANCE;
            }
            if (thePlayer.fallDistance < 1.5f && !simPlayer.getOnGround() && simPlayer.getFallDistance() >= (float)INSTANCE.getMaxFallDistance()) {
                shouldBlink = true;
            } else if (BlinkUtils.INSTANCE.isBlinking()) {
                void $this$iv;
                WaitTickUtils waitTickUtils = WaitTickUtils.INSTANCE;
                int ticks$iv = INSTANCE.getBlinkDelay();
                Object requester$iv = null;
                boolean $i$f$schedule = false;
                $this$iv.conditionalSchedule(requester$iv, ticks$iv, false, (Function1<? super Integer, Boolean>)new Function1<Integer, Boolean>(){

                    public final Boolean invoke(int it) {
                        boolean bl = false;
                        AntiVoid.access$setShouldBlink$p(false);
                        BlinkUtils.INSTANCE.cancel();
                        return null;
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onBlockBB$lambda$7(BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Intrinsics.areEqual(INSTANCE.getMode(), "GhostBlock") && shouldSimulateBlock && event2.getY() < (int)AntiVoid.INSTANCE.getMc().thePlayer.posY) {
            event2.setBoundingBox(new AxisAlignedBB(event2.getX(), event2.getY(), event2.getZ(), (double)event2.getX() + 1.0, (double)event2.getY() + 1.0, (double)event2.getZ() + 1.0));
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$8(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = AntiVoid.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S08PacketPlayerPosLook) {
            shouldSimulateBlock = false;
        }
        if (!INSTANCE.getOnScaffold() && Intrinsics.areEqual(INSTANCE.getMode(), "Blink") && pauseTicks > 0) {
            int n = pauseTicks;
            pauseTicks = n + -1;
            return Unit.INSTANCE;
        }
        if (!INSTANCE.getOnScaffold() && Intrinsics.areEqual(INSTANCE.getMode(), "Blink")) {
            if (packet instanceof C08PacketPlayerBlockPlacement) {
                ItemStack itemStack = ((C08PacketPlayerBlockPlacement)packet).getStack();
                if ((itemStack != null ? itemStack.getItem() : null) instanceof ItemBlock) {
                    if (BlinkUtils.INSTANCE.isBlinking() && player.fallDistance < 1.5f) {
                        BlinkUtils.INSTANCE.unblink();
                    }
                    if (pauseTicks < INSTANCE.getTicksToDelay()) {
                        pauseTicks = INSTANCE.getTicksToDelay();
                    }
                }
            }
            if ((Scaffold.INSTANCE.handleEvents() || Tower.INSTANCE.handleEvents()) && Scaffold.INSTANCE.getPlaceRotation() != null) {
                if (BlinkUtils.INSTANCE.isBlinking() && player.fallDistance < 1.5f) {
                    BlinkUtils.INSTANCE.unblink();
                }
                if (pauseTicks < INSTANCE.getTicksToDelay()) {
                    pauseTicks = INSTANCE.getTicksToDelay();
                }
            }
        }
        if (!Intrinsics.areEqual(INSTANCE.getMode(), "Blink") || !shouldBlink) {
            return Unit.INSTANCE;
        }
        if (player.isDead || player.ticksExisted < 20) {
            BlinkUtils.INSTANCE.unblink();
            return Unit.INSTANCE;
        }
        if (Blink.INSTANCE.blinkingSend() || Blink.INSTANCE.blinkingReceive()) {
            BlinkUtils.INSTANCE.unblink();
            return Unit.INSTANCE;
        }
        BlinkUtils.INSTANCE.blink(packet, event2, true, false);
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$9(Render3DEvent it) {
        EntityPlayerSP thePlayer;
        block6: {
            block5: {
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP entityPlayerSP = AntiVoid.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return Unit.INSTANCE;
                }
                thePlayer = entityPlayerSP;
                if (detectedLocation == null || !INSTANCE.getIndicator()) break block5;
                double d2 = thePlayer.fallDistance;
                double d3 = thePlayer.posY;
                BlockPos blockPos = detectedLocation;
                Intrinsics.checkNotNull(blockPos);
                if (!(d2 + (d3 - (double)(blockPos.getY() + 1)) < 3.0)) break block6;
            }
            return Unit.INSTANCE;
        }
        BlockPos blockPos = detectedLocation;
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        BlockPos blockPos2 = blockPos;
        int x = MathExtensionsKt.component1(blockPos2);
        int y = MathExtensionsKt.component2(blockPos2);
        int z = MathExtensionsKt.component3(blockPos2);
        RenderManager renderManager = INSTANCE.getMc().getRenderManager();
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glLineWidth(2.0f);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        RenderUtils.INSTANCE.glColor(new Color(255, 0, 0, 90));
        AxisAlignedBB axisAlignedBB = AxisAlignedBB.fromBounds((double)x - renderManager.renderPosX, (double)(y + 1) - renderManager.renderPosY, (double)z - renderManager.renderPosZ, (double)x - renderManager.renderPosX + 1.0, (double)y + 1.2 - renderManager.renderPosY, (double)z - renderManager.renderPosZ + 1.0);
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "fromBounds(...)");
        RenderUtils.INSTANCE.drawFilledBox(axisAlignedBB);
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
        int fallDist = (int)Math.floor((double)thePlayer.fallDistance + (thePlayer.posY - ((double)y + 0.5)));
        RenderUtils.INSTANCE.renderNameTag(fallDist + "m (~" + Math.max(0, fallDist - 3) + " damage)", (double)x + 0.5, (double)y + 1.7, (double)z + 0.5);
        GlStateManager.resetColor();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$setShouldBlink$p(boolean bl) {
        shouldBlink = bl;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AntiVoid.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AntiVoid.class, "maxFallDistance", "getMaxFallDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(AntiVoid.class, "maxDistanceWithoutGround", "getMaxDistanceWithoutGround()F", 0)), Reflection.property1(new PropertyReference1Impl(AntiVoid.class, "blinkDelay", "getBlinkDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AntiVoid.class, "onScaffold", "getOnScaffold()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiVoid.class, "ticksToDelay", "getTicksToDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AntiVoid.class, "indicator", "getIndicator()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AntiVoid();
        object = new String[]{"Blink", "TeleportBack", "FlyFlag", "OnGroundSpoof", "MotionTeleport-Flag", "GhostBlock"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "FlyFlag", null, 8, null);
        maxFallDistance$delegate = Configurable.int$default(INSTANCE, "MaxFallDistance", 10, new IntRange(2, 255), null, null, 24, null);
        maxDistanceWithoutGround$delegate = Configurable.float$default(INSTANCE, "MaxDistanceToSetback", 2.5f, RangesKt.rangeTo(1.0f, 30.0f), null, AntiVoid::maxDistanceWithoutGround_delegate$lambda$0, 8, null);
        blinkDelay$delegate = Configurable.int$default(INSTANCE, "BlinkDelay", 10, new IntRange(1, 20), null, AntiVoid::blinkDelay_delegate$lambda$1, 8, null);
        onScaffold$delegate = INSTANCE.boolean("OnScaffold", false, AntiVoid::onScaffold_delegate$lambda$2);
        ticksToDelay$delegate = Configurable.int$default(INSTANCE, "TicksDelay", 5, new IntRange(1, 20), null, AntiVoid::ticksToDelay_delegate$lambda$3, 8, null);
        indicator$delegate = Configurable.boolean$default(INSTANCE, "Indicator", true, null, 4, null).subjective();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AntiVoid::onUpdate$lambda$6;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AntiVoid::onBlockBB$lambda$7;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBlockBB = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AntiVoid::onPacket$lambda$8;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AntiVoid::onRender3D$lambda$9;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

