/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.StepConfirmEvent;
import net.ccbluex.avocado.event.StepEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.event.async.GeneralKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.exploit.Phase;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.stats.StatList;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0016J\b\u00102\u001a\u00020%H\u0002J\b\u00103\u001a\u00020\u001aH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010&\u001a\u00020%\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010*\u001a\u00020%\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b+\u0010(R\u0013\u0010,\u001a\u00020%\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b-\u0010(R\u0013\u0010.\u001a\u00020%\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b/\u0010(R\u0013\u00100\u001a\u00020%\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b1\u0010(R\u0014\u00104\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b5\u0010\u0007\u00a8\u00066"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/Step;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "height", "", "getHeight", "()F", "height$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "jumpHeight", "getJumpHeight", "jumpHeight$delegate", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "isStep", "", "stepX", "", "stepY", "stepZ", "ncpNextStep", "spartanSwitch", "isAACStep", "timer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onDisable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onMove", "getOnMove", "onStep", "getOnStep", "onStepConfirm", "getOnStepConfirm", "onPacket", "getOnPacket", "fakeJump", "couldStep", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nStep.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Step.kt\nnet/ccbluex/avocado/features/module/modules/movement/Step\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,333:1\n22#2,7:334\n22#2,7:341\n22#2,7:348\n22#2,7:355\n*S KotlinDebug\n*F\n+ 1 Step.kt\nnet/ccbluex/avocado/features/module/modules/movement/Step\n*L\n150#1:334,7\n182#1:341,7\n230#1:348,7\n292#1:355,7\n*E\n"})
public final class Step
extends Module {
    @NotNull
    public static final Step INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue height$delegate;
    @NotNull
    private static final FloatValue jumpHeight$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    private static boolean isStep;
    private static double stepX;
    private static double stepY;
    private static double stepZ;
    private static int ncpNextStep;
    private static boolean spartanSwitch;
    private static boolean isAACStep;
    @NotNull
    private static final MSTimer timer;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onStep;
    @NotNull
    private static final Unit onStepConfirm;
    @NotNull
    private static final Unit onPacket;

    private Step() {
        super("Step", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getHeight() {
        return ((Number)height$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final float getJumpHeight() {
        return ((Number)jumpHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    @Override
    public void onDisable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        thePlayer.stepHeight = 0.6f;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getOnStep() {
        return onStep;
    }

    @NotNull
    public final Unit getOnStepConfirm() {
        return onStepConfirm;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final void fakeJump() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        thePlayer.isAirBorne = true;
        thePlayer.triggerAchievement(StatList.jumpStat);
    }

    private final boolean couldStep() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.isSneaking() || this.getMc().gameSettings.keyBindJump.isKeyDown()) {
            return false;
        }
        double yaw = MovementUtils.INSTANCE.getDirection();
        double heightOffset = 1.001335979112147;
        for (int i2 = -10; i2 < 11; ++i2) {
            double adjustedYaw = yaw + (double)i2 * Math.toRadians(8.0);
            double x = -Math.sin(adjustedYaw) * 0.2;
            double z = Math.cos(adjustedYaw) * 0.2;
            List<AxisAlignedBB> list = this.getMc().theWorld.getCollisionBoxes(this.getMc().thePlayer.getEntityBoundingBox().offset(x, heightOffset, z));
            Intrinsics.checkNotNullExpressionValue(list, "getCollisionBoxes(...)");
            if (!(!((Collection)list).isEmpty())) continue;
            return false;
        }
        return true;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private static final boolean height_delegate$lambda$0() {
        String[] stringArray = new String[]{"Jump", "MotionNCP", "LAAC", "AAC3.3.4", "BlocksMCTimer"};
        return !ArraysKt.contains(stringArray, INSTANCE.getMode());
    }

    private static final boolean jumpHeight_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Jump");
    }

    private static final Unit onMove$lambda$2(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Step.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!Intrinsics.areEqual(INSTANCE.getMode(), "MotionNCP") || !thePlayer.isCollidedHorizontally || Step.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown()) {
            return Unit.INSTANCE;
        }
        if (thePlayer.onGround && INSTANCE.couldStep()) {
            INSTANCE.fakeJump();
            thePlayer.motionY = 0.0;
            event2.setY(0.41999998688698);
            ncpNextStep = 1;
        } else if (ncpNextStep == 1) {
            event2.setY(0.33319999363422);
            ncpNextStep = 2;
        } else if (ncpNextStep == 2) {
            double yaw = MovementUtils.INSTANCE.getDirection();
            event2.setY(0.24813599859094704);
            event2.setX(-Math.sin(yaw) * 0.7);
            event2.setZ(Math.cos(yaw) * 0.7);
            ncpNextStep = 0;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onStep$lambda$3(StepEvent event2) {
        float height;
        String[] stringArray;
        String[] stringArray2;
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Step.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (Phase.INSTANCE.handleEvents()) {
            event2.setStepHeight(0.0f);
            return Unit.INSTANCE;
        }
        if (Fly.INSTANCE.handleEvents() && ArraysKt.contains(stringArray2 = new String[]{"Hypixel", "OtherHypixel", "LatestHypixel", "Rewinside", "Mineplex"}, Fly.INSTANCE.getMode()) && thePlayer.inventory.getCurrentItem() == null) {
            event2.setStepHeight(0.0f);
            return Unit.INSTANCE;
        }
        String mode = INSTANCE.getMode();
        if (!thePlayer.onGround || !timer.hasTimePassed(INSTANCE.getDelay()) || ArraysKt.contains(stringArray = new String[]{"Jump", "MotionNCP", "LAAC", "AAC3.3.4", "BlocksMCTimer"}, mode)) {
            thePlayer.stepHeight = 0.6f;
            event2.setStepHeight(0.6f);
            return Unit.INSTANCE;
        }
        thePlayer.stepHeight = height = INSTANCE.getHeight();
        event2.setStepHeight(height);
        if (event2.getStepHeight() > 0.6f) {
            isStep = true;
            stepX = thePlayer.posX;
            stepY = thePlayer.posY;
            stepZ = thePlayer.posZ;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onStepConfirm$lambda$4(StepConfirmEvent it) {
        block11: {
            block12: {
                Intrinsics.checkNotNullParameter(it, "it");
                thePlayer = Step.INSTANCE.getMc().thePlayer;
                if (thePlayer == null || !Step.isStep) {
                    return Unit.INSTANCE;
                }
                if (!(thePlayer.getEntityBoundingBox().minY - Step.stepY > 0.6)) break block11;
                var2_2 = Step.INSTANCE.getMode();
                switch (var2_2.hashCode()) {
                    case 64547: {
                        if (!var2_2.equals("AAC")) {
                            ** break;
                        }
                        ** GOTO lbl21
                    }
                    case -347048589: {
                        if (var2_2.equals("Spartan")) break;
                        ** break;
                    }
                    case -902259328: {
                        if (!var2_2.equals("Rewinside")) {
                            ** break;
                        }
                        break block12;
                    }
                    case 77115: {
                        if (!var2_2.equals("NCP")) ** break;
lbl21:
                        // 2 sources

                        Step.INSTANCE.fakeJump();
                        var3_3 = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 0.41999998688698, Step.stepZ, false), new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 0.7531999805212, Step.stepZ, false)};
                        PacketUtils.sendPackets$default(var3_3, false, 2, null);
                        Step.timer.reset();
                        ** break;
                    }
                }
                Step.INSTANCE.fakeJump();
                if (Step.spartanSwitch) {
                    var3_4 = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 0.41999998688698, Step.stepZ, false), new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 0.7531999805212, Step.stepZ, false), new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 1.001335979112147, Step.stepZ, false)};
                    PacketUtils.sendPackets$default(var3_4, false, 2, null);
                } else {
                    PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 0.6, Step.stepZ, false), false, 2, null);
                }
                Step.spartanSwitch = Step.spartanSwitch == false;
                Step.timer.reset();
                ** break;
            }
            Step.INSTANCE.fakeJump();
            var3_5 = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 0.41999998688698, Step.stepZ, false), new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 0.7531999805212, Step.stepZ, false), new C03PacketPlayer.C04PacketPlayerPosition(Step.stepX, Step.stepY + 1.001335979112147, Step.stepZ, false)};
            PacketUtils.sendPackets$default(var3_5, false, 2, null);
            Step.timer.reset();
lbl41:
            // 8 sources

        }
        Step.isStep = false;
        Step.stepX = 0.0;
        Step.stepY = 0.0;
        Step.stepZ = 0.0;
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$5(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer && isStep && Intrinsics.areEqual(INSTANCE.getMode(), "OldNCP")) {
            C03PacketPlayer c03PacketPlayer = (C03PacketPlayer)packet;
            c03PacketPlayer.y += 0.07;
            isStep = false;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ String access$getMode(Step $this) {
        return $this.getMode();
    }

    public static final /* synthetic */ void access$fakeJump(Step $this) {
        $this.fakeJump();
    }

    public static final /* synthetic */ float access$getJumpHeight(Step $this) {
        return $this.getJumpHeight();
    }

    public static final /* synthetic */ boolean access$couldStep(Step $this) {
        return $this.couldStep();
    }

    public static final /* synthetic */ MSTimer access$getTimer$p() {
        return timer;
    }

    public static final /* synthetic */ int access$getDelay(Step $this) {
        return $this.getDelay();
    }

    public static final /* synthetic */ void access$setStep$p(boolean bl) {
        isStep = bl;
    }

    public static final /* synthetic */ void access$setAACStep$p(boolean bl) {
        isAACStep = bl;
    }

    public static final /* synthetic */ boolean access$isAACStep$p() {
        return isAACStep;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Step.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Step.class, "height", "getHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(Step.class, "jumpHeight", "getJumpHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(Step.class, "delay", "getDelay()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Step();
        object = new String[]{"Vanilla", "Jump", "NCP", "MotionNCP", "OldNCP", "AAC", "LAAC", "AAC3.3.4", "Spartan", "Rewinside", "BlocksMCTimer"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "NCP", null, 8, null);
        height$delegate = Configurable.float$default(INSTANCE, "Height", 1.0f, RangesKt.rangeTo(0.6f, 10.0f), null, Step::height_delegate$lambda$0, 8, null);
        jumpHeight$delegate = Configurable.float$default(INSTANCE, "JumpHeight", 0.42f, RangesKt.rangeTo(0.37f, 0.42f), null, Step::jumpHeight_delegate$lambda$1, 8, null);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 0, new IntRange(0, 500), null, null, 24, null);
        timer = new MSTimer();
        ExtensionsKt.loopSequence$default(INSTANCE, null, false, (byte)0, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                block27: {
                    block26: {
                        var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        block0 : switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure(var1_1);
                                mode = Step.access$getMode(Step.INSTANCE);
                                v0 = Step.INSTANCE.getMc().thePlayer;
                                if (v0 == null) {
                                    return Unit.INSTANCE;
                                }
                                thePlayer = v0;
                                if (thePlayer.isOnLadder() || PlayerExtensionKt.isInLiquid(thePlayer) || thePlayer.isInWeb) {
                                    return Unit.INSTANCE;
                                }
                                if (!PlayerExtensionKt.isMoving(thePlayer)) {
                                    return Unit.INSTANCE;
                                }
                                var4_5 = mode;
                                switch (var4_5.hashCode()) {
                                    case 1138392763: {
                                        if (!var4_5.equals("AAC3.3.4")) {
                                            ** break;
                                        }
                                        break block26;
                                    }
                                    case 2328663: {
                                        if (var4_5.equals("LAAC")) break block0;
                                        ** break;
                                    }
                                    case -948905239: {
                                        if (var4_5.equals("BlocksMCTimer")) break;
                                        ** break;
                                    }
                                    case 2320462: {
                                        if (!var4_5.equals("Jump") || !thePlayer.isCollidedHorizontally || !thePlayer.onGround || Step.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown()) ** break;
                                        Step.access$fakeJump(Step.INSTANCE);
                                        thePlayer.motionY = Step.access$getJumpHeight(Step.INSTANCE);
                                        ** break;
                                    }
                                }
                                if (!thePlayer.onGround || !thePlayer.isCollidedHorizontally) break block27;
                                var6_6 = new Block[]{Blocks.chest, Blocks.ender_chest, Blocks.trapped_chest};
                                chest = BlockUtils.searchBlocks$default(BlockUtils.INSTANCE, 2, SetsKt.setOf(var6_6), null, null, 12, null);
                                if (!Step.access$couldStep(Step.INSTANCE) || chest.isEmpty() == false) {
                                    Step.INSTANCE.getMc().timer.timerSpeed = 1.0f;
                                    return Unit.INSTANCE;
                                }
                                Step.access$fakeJump(Step.INSTANCE);
                                PlayerExtensionKt.tryJump(thePlayer);
                                Step.INSTANCE.getMc().timer.timerSpeed = 5.0f;
                                this.label = 1;
                                v1 = GeneralKt.waitTicks(1, this);
                                if (v1 == var7_2) {
                                    return var7_2;
                                }
                                ** GOTO lbl48
                            }
                            case 1: {
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl48:
                                // 2 sources

                                Step.INSTANCE.getMc().timer.timerSpeed = 0.2f;
                                this.label = 2;
                                v2 = GeneralKt.waitTicks(1, this);
                                if (v2 == var7_2) {
                                    return var7_2;
                                }
                                ** GOTO lbl57
                            }
                            case 2: {
                                ResultKt.throwOnFailure($result);
                                v2 = $result;
lbl57:
                                // 2 sources

                                Step.INSTANCE.getMc().timer.timerSpeed = 4.0f;
                                this.label = 3;
                                v3 = GeneralKt.waitTicks(1, this);
                                if (v3 == var7_2) {
                                    return var7_2;
                                }
                                ** GOTO lbl66
                            }
                            case 3: {
                                ResultKt.throwOnFailure($result);
                                v3 = $result;
lbl66:
                                // 2 sources

                                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.27f, false, null, 0.0, 14, null);
                                Step.INSTANCE.getMc().timer.timerSpeed = 1.0f;
                                ** break;
                            }
                        }
                        if (thePlayer.isCollidedHorizontally) {
                            if (thePlayer.onGround && Step.access$getTimer$p().hasTimePassed(Boxing.boxInt(Step.access$getDelay(Step.INSTANCE)))) {
                                Step.access$setStep$p(true);
                                Step.access$fakeJump(Step.INSTANCE);
                                thePlayer.motionY += 0.620000001490116;
                                yaw = MovementUtils.INSTANCE.getDirection();
                                thePlayer.motionX -= Math.sin(yaw) * 0.2;
                                thePlayer.motionZ += Math.cos(yaw) * 0.2;
                                Step.access$getTimer$p().reset();
                            }
                            thePlayer.onGround = true;
                            ** break;
                        }
                        Step.access$setStep$p(false);
                        ** break;
                    }
                    if (thePlayer.isCollidedHorizontally && PlayerExtensionKt.isMoving(thePlayer)) {
                        if (thePlayer.onGround && Step.access$couldStep(Step.INSTANCE)) {
                            thePlayer.motionX *= 1.26;
                            thePlayer.motionZ *= 1.26;
                            PlayerExtensionKt.tryJump(thePlayer);
                            Step.access$setAACStep$p(true);
                        }
                        if (!Step.access$isAACStep$p()) ** break;
                        thePlayer.motionY -= 0.015;
                        if (!thePlayer.isUsingItem() && thePlayer.movementInput.moveStrafe == 0.0f) {
                            thePlayer.jumpMovementFactor = 0.3f;
                            ** break;
                        }
                    } else {
                        Step.access$setAACStep$p(false);
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 7, null);
        onUpdate = Unit.INSTANCE;
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Step::onMove$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Step::onStep$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StepEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStep = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = Step::onStepConfirm$lambda$4;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StepConfirmEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStepConfirm = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = Step::onPacket$lambda$5;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

