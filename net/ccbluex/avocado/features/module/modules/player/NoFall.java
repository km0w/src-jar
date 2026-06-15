/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.event.StepEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.aac.AAC;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.aac.AAC3311;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.aac.AAC3315;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.aac.LAAC;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.Blink;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.Cancel;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.CubeCraft;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.Hypixel;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.HypixelTimer;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.MLG;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.NoGround;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.Packet;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.Spartan;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.SpoofGround;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.VulcanFast288;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.rotation.AlwaysRotationSettings;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010K\u001a\u00020LH\u0016J\b\u0010M\u001a\u00020LH\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\nR\u001b\u0010\u000b\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u00178FX\u0086\u0084\u0002\u00a2\u0006\f\u001a\u0004\b \u0010\u0019*\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u000f\u001a\u0004\b\"\u0010\rR\u001b\u0010$\u001a\u00020%8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u0011\u0010*\u001a\u00020+\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001b\u0010.\u001a\u00020%8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b/\u0010'R!\u00101\u001a\b\u0012\u0004\u0012\u00020\u0011028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b5\u0010\u0015\u001a\u0004\b3\u00104R\u001b\u00106\u001a\u00020%8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u0010)\u001a\u0004\b7\u0010'R\u001b\u00109\u001a\u00020%8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010\u0015\u001a\u0004\b:\u0010'R\u001b\u0010<\u001a\u00020%8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b>\u0010\u0015\u001a\u0004\b=\u0010'R\u001c\u0010?\u001a\u0004\u0018\u00010@X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010E\u001a\u0004\u0018\u00010FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0013\u0010N\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\bO\u0010PR\u0013\u0010R\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\bS\u0010PR\u0013\u0010T\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\bU\u0010PR\u0013\u0010V\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\bW\u0010PR\u0013\u0010X\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\bY\u0010PR\u0013\u0010Z\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\b[\u0010PR\u0013\u0010\\\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\b]\u0010PR\u0013\u0010^\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\b_\u0010PR\u0013\u0010`\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\ba\u0010PR\u0013\u0010b\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010Q\u001a\u0004\bc\u0010PR\u0014\u0010d\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\be\u0010\rR\u0014\u0010f\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bg\u0010h\u00a8\u0006i"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/NoFall;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "noFallModes", "", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "[Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "modes", "", "[Ljava/lang/String;", "mode", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "minFallDistance", "", "getMinFallDistance", "()F", "minFallDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "retrieveDelay", "", "getRetrieveDelay", "()I", "retrieveDelay$delegate", "maxRetrievalWaitingTimeValue", "Lnet/ccbluex/avocado/config/Value;", "maxRetrievalWaitingTime", "getMaxRetrievalWaitingTime$delegate", "(Lnet/ccbluex/avocado/features/module/modules/player/NoFall;)Ljava/lang/Object;", "getMaxRetrievalWaitingTime", "autoMLG", "getAutoMLG", "autoMLG$delegate", "swing", "", "getSwing", "()Z", "swing$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "options", "Lnet/ccbluex/avocado/utils/rotation/AlwaysRotationSettings;", "getOptions", "()Lnet/ccbluex/avocado/utils/rotation/AlwaysRotationSettings;", "checkFallDist", "getCheckFallDist", "checkFallDist$delegate", "fallDist", "Lkotlin/ranges/ClosedFloatingPointRange;", "getFallDist", "()Lkotlin/ranges/ClosedFloatingPointRange;", "fallDist$delegate", "autoOff", "getAutoOff", "autoOff$delegate", "simulateDebug", "getSimulateDebug", "simulateDebug$delegate", "fakePlayer", "getFakePlayer", "fakePlayer$delegate", "currentMlgBlock", "Lnet/minecraft/util/BlockPos;", "getCurrentMlgBlock", "()Lnet/minecraft/util/BlockPos;", "setCurrentMlgBlock", "(Lnet/minecraft/util/BlockPos;)V", "retrievingPos", "Lnet/minecraft/util/Vec3;", "getRetrievingPos", "()Lnet/minecraft/util/Vec3;", "setRetrievingPos", "(Lnet/minecraft/util/Vec3;)V", "onEnable", "", "onDisable", "onTick", "getOnTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onUpdate", "getOnUpdate", "onRender3D", "getOnRender3D", "onPacket", "getOnPacket", "onBB", "getOnBB", "onJump", "getOnJump", "onStep", "getOnStep", "onMotion", "getOnMotion", "onMove", "getOnMove", "onRotationUpdate", "getOnRotationUpdate", "tag", "getTag", "modeModule", "getModeModule", "()Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNoFall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoFall.kt\nnet/ccbluex/avocado/features/module/modules/player/NoFall\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,185:1\n1#2:186\n11165#3:187\n11500#3,3:188\n37#4,2:191\n22#5,7:193\n22#5,7:200\n22#5,7:207\n22#5,7:214\n22#5,7:221\n22#5,7:228\n22#5,7:235\n22#5,7:242\n22#5,7:249\n22#5,7:256\n*S KotlinDebug\n*F\n+ 1 NoFall.kt\nnet/ccbluex/avocado/features/module/modules/player/NoFall\n*L\n54#1:187\n54#1:188,3\n54#1:191,2\n106#1:193,7\n110#1:200,7\n128#1:207,7\n132#1:214,7\n138#1:221,7\n145#1:228,7\n149#1:235,7\n153#1:242,7\n157#1:249,7\n176#1:256,7\n*E\n"})
public final class NoFall
extends Module {
    @NotNull
    public static final NoFall INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final NoFallMode[] noFallModes;
    @NotNull
    private static final String[] modes;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final Value minFallDistance$delegate;
    @NotNull
    private static final Value retrieveDelay$delegate;
    @NotNull
    private static final Value<Integer> maxRetrievalWaitingTimeValue;
    @NotNull
    private static final ListValue autoMLG$delegate;
    @NotNull
    private static final BoolValue swing$delegate;
    @NotNull
    private static final AlwaysRotationSettings options;
    @NotNull
    private static final Value checkFallDist$delegate;
    @NotNull
    private static final Value fallDist$delegate;
    @NotNull
    private static final BoolValue autoOff$delegate;
    @NotNull
    private static final Value simulateDebug$delegate;
    @NotNull
    private static final Value fakePlayer$delegate;
    @Nullable
    private static BlockPos currentMlgBlock;
    @Nullable
    private static Vec3 retrievingPos;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onBB;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onStep;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onRotationUpdate;

    private NoFall() {
        super("NoFall", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final float getMinFallDistance() {
        return ((Number)minFallDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    public final int getRetrieveDelay() {
        return ((Number)retrieveDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    public final int getMaxRetrievalWaitingTime() {
        return ((Number)maxRetrievalWaitingTimeValue.getValue(this, $$delegatedProperties[3])).intValue();
    }

    private static Object getMaxRetrievalWaitingTime$delegate(NoFall noFall) {
        return maxRetrievalWaitingTimeValue;
    }

    @NotNull
    public final String getAutoMLG() {
        return (String)autoMLG$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    public final boolean getSwing() {
        return (Boolean)swing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    @NotNull
    public final AlwaysRotationSettings getOptions() {
        return options;
    }

    public final boolean getCheckFallDist() {
        return (Boolean)checkFallDist$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    @NotNull
    public final ClosedFloatingPointRange<Float> getFallDist() {
        return (ClosedFloatingPointRange)fallDist$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7]);
    }

    public final boolean getAutoOff() {
        return (Boolean)autoOff$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    public final boolean getSimulateDebug() {
        return (Boolean)simulateDebug$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9]);
    }

    public final boolean getFakePlayer() {
        return (Boolean)fakePlayer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10]);
    }

    @Nullable
    public final BlockPos getCurrentMlgBlock() {
        return currentMlgBlock;
    }

    public final void setCurrentMlgBlock(@Nullable BlockPos blockPos) {
        currentMlgBlock = blockPos;
    }

    @Nullable
    public final Vec3 getRetrievingPos() {
        return retrievingPos;
    }

    public final void setRetrievingPos(@Nullable Vec3 vec3) {
        retrievingPos = vec3;
    }

    @Override
    public void onEnable() {
        this.getModeModule().onEnable();
        retrievingPos = null;
    }

    @Override
    public void onDisable() {
        if (Intrinsics.areEqual(this.getMode(), "MLG")) {
            currentMlgBlock = null;
            retrievingPos = null;
        }
        this.getModeModule().onDisable();
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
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
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnBB() {
        return onBB;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @NotNull
    public final Unit getOnStep() {
        return onStep;
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private final NoFallMode getModeModule() {
        NoFallMode noFallMode;
        block1: {
            NoFallMode[] noFallModeArray = noFallModes;
            int n = noFallModeArray.length;
            for (int j = 0; j < n; ++j) {
                NoFallMode noFallMode2;
                NoFallMode it = noFallMode2 = noFallModeArray[j];
                boolean bl = false;
                if (!Intrinsics.areEqual(it.getModeName(), INSTANCE.getMode())) continue;
                noFallMode = noFallMode2;
                break block1;
            }
            noFallMode = null;
        }
        Intrinsics.checkNotNull(noFallMode);
        return noFallMode;
    }

    private static final boolean minFallDistance_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "MLG");
    }

    private static final boolean retrieveDelay_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "MLG");
    }

    private static final Unit retrieveDelay_delegate$lambda$3(int it) {
        Value.set$default(maxRetrievalWaitingTimeValue, Math.max(INSTANCE.getMaxRetrievalWaitingTime(), it), false, 2, null);
        return Unit.INSTANCE;
    }

    private static final boolean maxRetrievalWaitingTimeValue$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "MLG");
    }

    private static final int maxRetrievalWaitingTimeValue$lambda$5(int n, int n2) {
        return RangesKt.coerceAtLeast(n2, INSTANCE.getRetrieveDelay());
    }

    private static final boolean autoMLG_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "MLG");
    }

    private static final boolean swing_delegate$lambda$7() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "MLG");
    }

    private static final boolean options$lambda$8() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "MLG");
    }

    private static final boolean checkFallDist_delegate$lambda$9() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Blink");
    }

    private static final boolean fallDist_delegate$lambda$10() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Blink") && INSTANCE.getCheckFallDist();
    }

    private static final boolean autoOff_delegate$lambda$11() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Blink");
    }

    private static final boolean simulateDebug_delegate$lambda$12() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Blink");
    }

    private static final boolean fakePlayer_delegate$lambda$13() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Blink");
    }

    private static final Unit onTick$lambda$14(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onTick();
        return Unit.INSTANCE;
    }

    private static final boolean onUpdate$lambda$17$lambda$15(Block it) {
        return it instanceof BlockLiquid;
    }

    private static final boolean onUpdate$lambda$17$lambda$16(Block it) {
        return it instanceof BlockLiquid;
    }

    private static final Unit onUpdate$lambda$17(UpdateEvent it) {
        block3: {
            block2: {
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP thePlayer = NoFall.INSTANCE.getMc().thePlayer;
                AxisAlignedBB axisAlignedBB = thePlayer.getEntityBoundingBox();
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
                if (BlockUtils.INSTANCE.collideBlock(axisAlignedBB, NoFall::onUpdate$lambda$17$lambda$15)) break block2;
                AxisAlignedBB axisAlignedBB2 = AxisAlignedBB.fromBounds(thePlayer.getEntityBoundingBox().maxX, thePlayer.getEntityBoundingBox().maxY, thePlayer.getEntityBoundingBox().maxZ, thePlayer.getEntityBoundingBox().minX, thePlayer.getEntityBoundingBox().minY - 0.01, thePlayer.getEntityBoundingBox().minZ);
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB2, "fromBounds(...)");
                if (!BlockUtils.INSTANCE.collideBlock(axisAlignedBB2, NoFall::onUpdate$lambda$17$lambda$16)) break block3;
            }
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onUpdate();
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$18(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onRender3D(it);
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$19(PacketEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (NoFall.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onPacket(it);
        return Unit.INSTANCE;
    }

    private static final Unit onBB$lambda$20(BlockBBEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (NoFall.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onBB(it);
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$21(JumpEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onJump(it);
        return Unit.INSTANCE;
    }

    private static final Unit onStep$lambda$22(StepEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onStep(it);
        return Unit.INSTANCE;
    }

    private static final Unit onMotion$lambda$23(MotionEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onMotion(it);
        return Unit.INSTANCE;
    }

    private static final boolean onMove$lambda$26$lambda$24(Block it) {
        return it instanceof BlockLiquid;
    }

    private static final boolean onMove$lambda$26$lambda$25(Block it) {
        return it instanceof BlockLiquid;
    }

    private static final Unit onMove$lambda$26(MoveEvent it) {
        block3: {
            block2: {
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP thePlayer = NoFall.INSTANCE.getMc().thePlayer;
                AxisAlignedBB axisAlignedBB = thePlayer.getEntityBoundingBox();
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
                if (BlockUtils.INSTANCE.collideBlock(axisAlignedBB, NoFall::onMove$lambda$26$lambda$24)) break block2;
                AxisAlignedBB axisAlignedBB2 = AxisAlignedBB.fromBounds(thePlayer.getEntityBoundingBox().maxX, thePlayer.getEntityBoundingBox().maxY, thePlayer.getEntityBoundingBox().maxZ, thePlayer.getEntityBoundingBox().minX, thePlayer.getEntityBoundingBox().minY - 0.01, thePlayer.getEntityBoundingBox().minZ);
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB2, "fromBounds(...)");
                if (!BlockUtils.INSTANCE.collideBlock(axisAlignedBB2, NoFall::onMove$lambda$26$lambda$25)) break block3;
            }
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onMove(it);
        return Unit.INSTANCE;
    }

    private static final Unit onRotationUpdate$lambda$27(RotationUpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onRotationUpdate();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        Listenable $this$handler_u24default$iv;
        void $this$mapTo$iv$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NoFall.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "minFallDistance", "getMinFallDistance()F", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "retrieveDelay", "getRetrieveDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "maxRetrievalWaitingTime", "getMaxRetrievalWaitingTime()I", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "autoMLG", "getAutoMLG()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "swing", "getSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "checkFallDist", "getCheckFallDist()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "fallDist", "getFallDist()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "autoOff", "getAutoOff()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "simulateDebug", "getSimulateDebug()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoFall.class, "fakePlayer", "getFakePlayer()Z", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new NoFall();
        objectArray = new NoFallMode[]{SpoofGround.INSTANCE, NoGround.INSTANCE, Packet.INSTANCE, Cancel.INSTANCE, MLG.INSTANCE, Blink.INSTANCE, AAC.INSTANCE, LAAC.INSTANCE, AAC3311.INSTANCE, AAC3315.INSTANCE, Hypixel.INSTANCE, HypixelTimer.INSTANCE, VulcanFast288.INSTANCE, Spartan.INSTANCE, CubeCraft.INSTANCE};
        noFallModes = objectArray;
        NoFallMode[] $this$map$iv = noFallModes;
        boolean $i$f$map = false;
        NoFallMode[] noFallModeArray = $this$map$iv;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length);
        boolean $i$f$mapTo = false;
        int n = ((void)$this$mapTo$iv$iv).length;
        for (int j = 0; j < n; ++j) {
            void it;
            void item$iv$iv;
            void var8_9 = item$iv$iv = $this$mapTo$iv$iv[j];
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getModeName());
        }
        Object $this$toTypedArray$iv = (String[])((List)destination$iv$iv);
        boolean $i$f$toTypedArray = false;
        String[] thisCollection$iv = $this$toTypedArray$iv;
        modes = thisCollection$iv.toArray(new String[0]);
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", modes, "MLG", null, 8, null);
        minFallDistance$delegate = Configurable.float$default(INSTANCE, "MinMLGHeight", 5.0f, RangesKt.rangeTo(2.0f, 50.0f), null, NoFall::minFallDistance_delegate$lambda$1, 8, null).subjective();
        retrieveDelay$delegate = Configurable.int$default(INSTANCE, "RetrieveDelayTicks", 5, new IntRange(1, 10), null, NoFall::retrieveDelay_delegate$lambda$2, 8, null).onChanged(NoFall::retrieveDelay_delegate$lambda$3).subjective();
        maxRetrievalWaitingTimeValue = Configurable.int$default(INSTANCE, "MaxRetrievalWaitingTime", 10, new IntRange(1, 20), null, NoFall::maxRetrievalWaitingTimeValue$lambda$4, 8, null).onChange(NoFall::maxRetrievalWaitingTimeValue$lambda$5);
        $this$toTypedArray$iv = new String[]{"Off", "Pick", "Spoof"};
        autoMLG$delegate = INSTANCE.choices("AutoMLG", (String[])$this$toTypedArray$iv, "Spoof", NoFall::autoMLG_delegate$lambda$6);
        swing$delegate = INSTANCE.boolean("Swing", true, NoFall::swing_delegate$lambda$7);
        options = new AlwaysRotationSettings(INSTANCE, NoFall::options$lambda$8);
        checkFallDist$delegate = INSTANCE.boolean("CheckFallDistance", false, NoFall::checkFallDist_delegate$lambda$9).subjective();
        fallDist$delegate = Configurable.floatRange$default(INSTANCE, "FallDistance", RangesKt.rangeTo(2.5f, 20.0f), RangesKt.rangeTo(0.0f, 100.0f), null, NoFall::fallDist_delegate$lambda$10, 8, null).subjective();
        autoOff$delegate = INSTANCE.boolean("AutoOff", true, NoFall::autoOff_delegate$lambda$11);
        simulateDebug$delegate = INSTANCE.boolean("SimulationDebug", false, NoFall::simulateDebug_delegate$lambda$12).subjective();
        fakePlayer$delegate = INSTANCE.boolean("FakePlayer", true, NoFall::fakePlayer_delegate$lambda$13).subjective();
        $this$toTypedArray$iv = INSTANCE;
        Function1<Event, Unit> action$iv = NoFall::onTick$lambda$14;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoFall::onUpdate$lambda$17;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoFall::onRender3D$lambda$18;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoFall::onPacket$lambda$19;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoFall::onBB$lambda$20;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBB = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = NoFall::onJump$lambda$21;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoFall::onStep$lambda$22;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StepEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStep = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoFall::onMotion$lambda$23;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoFall::onMove$lambda$26;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoFall::onRotationUpdate$lambda$27;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
    }
}

