/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.rotation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.vecmath.Vector2f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.event.StrafeEvent;
import net.ccbluex.avocado.features.module.modules.combat.FastBow;
import net.ccbluex.avocado.features.module.modules.misc.NoRotateSet;
import net.ccbluex.avocado.features.module.modules.movement.StrafeFix;
import net.ccbluex.avocado.features.module.modules.render.Rotations;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.extensions.RangeIterator;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.rotation.RandomizationSettings;
import net.ccbluex.avocado.utils.rotation.RaycastUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.VecRotation;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u00ba\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u009d\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J6\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u0002012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020504J9\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002012\u0006\u0010:\u001a\u00020*2\b\b\u0002\u0010;\u001a\u00020*2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010*\u00a2\u0006\u0002\u0010=J\"\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020@2\b\b\u0002\u00109\u001a\u0002012\b\b\u0002\u0010A\u001a\u000208Jp\u0010B\u001a\u0004\u0018\u00010\u00062\u0006\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u0002012\u0006\u0010F\u001a\u0002012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010H2\u0006\u00109\u001a\u0002012\u0006\u0010I\u001a\u00020*2\u0006\u0010J\u001a\u00020*2\b\b\u0002\u0010K\u001a\u00020*2\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020N0M2\u000e\b\u0002\u0010O\u001a\b\u0012\u0004\u0012\u00020*04J\u000e\u0010P\u001a\u00020*2\u0006\u0010Q\u001a\u000208J\u0018\u0010P\u001a\u00020*2\u0006\u0010R\u001a\u00020\u00062\b\b\u0002\u0010S\u001a\u00020\u0006J \u0010T\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u001fH\u0002Jr\u0010V\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010W\u001a\u00020*2\b\b\u0002\u0010X\u001a\u00020*2\u0006\u0010Y\u001a\u0002012\u0006\u0010Z\u001a\u00020*2\u0006\u0010[\u001a\u00020N2\b\b\u0002\u0010\\\u001a\u00020N2\b\b\u0002\u0010]\u001a\u0002012\b\b\u0002\u0010^\u001a\u00020*2\b\b\u0002\u0010_\u001a\u00020*2\b\b\u0002\u0010`\u001a\u00020*JD\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020*2\u0006\u0010d\u001a\u00020*2\u0006\u0010e\u001a\u00020N2\u0006\u0010f\u001a\u0002012\u0006\u0010g\u001a\u0002012\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020b0iH\u0002J\u0016\u0010j\u001a\u00020*2\u0006\u0010R\u001a\u00020*2\u0006\u0010S\u001a\u00020*J\u0016\u0010k\u001a\u00020l2\u0006\u00107\u001a\u00020\u00062\u0006\u0010m\u001a\u00020\u0006J\u0016\u0010n\u001a\u00020@2\u0006\u0010f\u001a\u00020*2\u0006\u0010o\u001a\u00020*J\u000e\u0010n\u001a\u00020@2\u0006\u0010p\u001a\u00020\u0006J\u000e\u0010q\u001a\u00020*2\u0006\u0010f\u001a\u00020*J\u0016\u0010r\u001a\u0002012\u0006\u0010s\u001a\u0002082\u0006\u0010t\u001a\u000205J\u001e\u0010u\u001a\u0002012\u0006\u0010s\u001a\u0002082\u0006\u0010t\u001a\u0002052\u0006\u0010p\u001a\u00020\u0006J\u000e\u0010v\u001a\u0002012\u0006\u0010w\u001a\u00020@J\u000e\u0010x\u001a\u0002012\u0006\u0010Q\u001a\u000208J\u000e\u0010x\u001a\u0002012\u0006\u0010Q\u001a\u00020yJ \u0010z\u001a\u00020b2\u0006\u0010p\u001a\u00020\u00062\u0006\u0010{\u001a\u00020\u001f2\b\b\u0002\u0010|\u001a\u00020\u0011J\b\u0010}\u001a\u00020bH\u0002J\u0010\u0010~\u001a\u00020*2\b\b\u0002\u0010\u007f\u001a\u00020*J&\u0010\u0080\u0001\u001a\u00020*2\u0007\u0010\u0081\u0001\u001a\u00020*2\t\b\u0002\u0010\u0082\u0001\u001a\u00020*2\t\b\u0002\u0010\u0083\u0001\u001a\u00020*J%\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0006\u0010.\u001a\u00020/2\u0006\u0010p\u001a\u00020\u00062\t\b\u0002\u0010\u0086\u0001\u001a\u00020*J%\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0006\u0010.\u001a\u00020/2\u0006\u0010?\u001a\u00020@2\t\b\u0002\u0010\u0088\u0001\u001a\u00020@J\u0007\u0010\u0089\u0001\u001a\u00020bJ\t\u0010\u008a\u0001\u001a\u00020bH\u0002J\"\u0010\u008b\u0001\u001a\u0002012\u0007\u0010\u008c\u0001\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00062\u0006\u0010{\u001a\u00020\u001fH\u0002J\u0007\u0010\u008d\u0001\u001a\u00020bJ\"\u0010\u008e\u0001\u001a\u0002012\u0006\u0010m\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00062\t\b\u0002\u0010\u008f\u0001\u001a\u00020\u0011J&\u0010\u0098\u0001\u001a\u00030\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\b\u0010\u009b\u0001\u001a\u00030\u0099\u00012\b\u0010\u009c\u0001\u001a\u00030\u0099\u0001R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R0\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0090\u0001\u001a\u00020b\u00a2\u0006\r\n\u0003\u0010\u0093\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0017\u0010\u0094\u0001\u001a\u00020b\u00a2\u0006\r\n\u0003\u0010\u0093\u0001\u001a\u0006\b\u0095\u0001\u0010\u0092\u0001R\u0017\u0010\u0096\u0001\u001a\u00020b\u00a2\u0006\r\n\u0003\u0010\u0093\u0001\u001a\u0006\b\u0097\u0001\u0010\u0092\u0001\u00a8\u0006\u009e\u0001"}, d2={"Lnet/ccbluex/avocado/utils/rotation/RotationUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "targetRotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "currentRotation", "getCurrentRotation", "()Lnet/ccbluex/avocado/utils/rotation/Rotation;", "setCurrentRotation", "(Lnet/ccbluex/avocado/utils/rotation/Rotation;)V", "value", "serverRotation", "getServerRotation", "setServerRotation", "MAX_CAPTURE_TICKS", "", "modifiedInput", "Lnet/minecraft/util/MovementInput;", "getModifiedInput", "()Lnet/minecraft/util/MovementInput;", "setModifiedInput", "(Lnet/minecraft/util/MovementInput;)V", "", "lastRotations", "getLastRotations", "()Ljava/util/List;", "setLastRotations", "(Ljava/util/List;)V", "activeSettings", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "getActiveSettings", "()Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "setActiveSettings", "(Lnet/ccbluex/avocado/utils/rotation/RotationSettings;)V", "resetTicks", "getResetTicks", "()I", "setResetTicks", "(I)V", "accelPrevDeltaYaw", "", "accelPrevDeltaPitch", "faceBlock", "Lnet/ccbluex/avocado/utils/rotation/VecRotation;", "blockPos", "Lnet/minecraft/util/BlockPos;", "throughWalls", "", "targetUpperFace", "hRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "faceTrajectory", "target", "Lnet/minecraft/entity/Entity;", "predict", "predictSize", "gravity", "velocity", "(Lnet/minecraft/entity/Entity;ZFFLjava/lang/Float;)Lnet/ccbluex/avocado/utils/rotation/Rotation;", "toRotation", "vec", "Lnet/minecraft/util/Vec3;", "fromEntity", "searchCenter", "bb", "Lnet/minecraft/util/AxisAlignedBB;", "distanceBasedSpot", "outborder", "randomization", "Lnet/ccbluex/avocado/utils/rotation/RandomizationSettings;", "lookRange", "attackRange", "throughWallsRange", "bodyPoints", "", "", "horizontalSearch", "rotationDifference", "entity", "a", "b", "limitAngleChange", "settings", "performAngleChange", "hSpeed", "vSpeed", "legitimize", "minRotationDiff", "minRotationDiffResetTiming", "smoothMode", "accel", "yawAccelFactor", "pitchAccelFactor", "extraSmoothingFactor", "applySlowDown", "", "diff", "min", "timing", "yaw", "applyRealism", "action", "Lkotlin/Function1;", "angleDifference", "angleDifferences", "Ljavax/vecmath/Vector2f;", "current", "getVectorForRotation", "pitch", "rotation", "invertYaw", "isFaced", "targetEntity", "blockReachDistance", "isRotationFaced", "isVisible", "vec3", "isEntityHeightVisible", "Lnet/minecraft/tileentity/TileEntity;", "setTargetRotation", "options", "ticks", "resetRotation", "getFixedAngleDelta", "sensitivity", "getFixedSensitivityAngle", "targetAngle", "startAngle", "gcd", "performRaytrace", "Lnet/minecraft/util/MovingObjectPosition;", "reach", "performRayTrace", "eyes", "syncRotations", "update", "isDifferenceAcceptableForReset", "curr", "syncSpecialModuleRotations", "canUpdateRotation", "multiplier", "onRotationUpdate", "getOnRotationUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onStrafe", "getOnStrafe", "onPacket", "getOnPacket", "coerceBodyPoint", "Lnet/ccbluex/avocado/utils/rotation/RotationUtils$BodyPoint;", "point", "minPoint", "maxPoint", "BodyPoint", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRotationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotationUtils.kt\nnet/ccbluex/avocado/utils/rotation/RotationUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 WaitTickUtils.kt\nnet/ccbluex/avocado/utils/timing/WaitTickUtils\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,851:1\n1#2:852\n20#3,2:853\n12574#4,2:855\n22#5,7:857\n22#5,7:864\n22#5,7:871\n*S KotlinDebug\n*F\n+ 1 RotationUtils.kt\nnet/ccbluex/avocado/utils/rotation/RotationUtils\n*L\n379#1:853,2\n576#1:855,2\n769#1:857,7\n784#1:864,7\n809#1:871,7\n*E\n"})
public final class RotationUtils
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final RotationUtils INSTANCE;
    @Nullable
    private static Rotation targetRotation;
    @Nullable
    private static Rotation currentRotation;
    private static final int MAX_CAPTURE_TICKS = 3;
    @NotNull
    private static MovementInput modifiedInput;
    @NotNull
    private static List<Rotation> lastRotations;
    @Nullable
    private static RotationSettings activeSettings;
    private static int resetTicks;
    private static float accelPrevDeltaYaw;
    private static float accelPrevDeltaPitch;
    @NotNull
    private static final Unit onRotationUpdate;
    @NotNull
    private static final Unit onStrafe;
    @NotNull
    private static final Unit onPacket;

    private RotationUtils() {
    }

    @Nullable
    public final Rotation getCurrentRotation() {
        return currentRotation;
    }

    public final void setCurrentRotation(@Nullable Rotation rotation) {
        currentRotation = rotation;
    }

    @NotNull
    public final Rotation getServerRotation() {
        return lastRotations.get(0);
    }

    /*
     * WARNING - void declaration
     */
    public final void setServerRotation(@NotNull Rotation value) {
        void $this$_set_serverRotation__u24lambda_u240;
        List<Rotation> list;
        Intrinsics.checkNotNullParameter(value, "value");
        List<Rotation> list2 = list = CollectionsKt.toMutableList((Collection)lastRotations);
        RotationUtils rotationUtils = this;
        boolean bl = false;
        $this$_set_serverRotation__u24lambda_u240.set(0, value);
        rotationUtils.setLastRotations(list);
    }

    @NotNull
    public final MovementInput getModifiedInput() {
        return modifiedInput;
    }

    public final void setModifiedInput(@NotNull MovementInput movementInput) {
        Intrinsics.checkNotNullParameter(movementInput, "<set-?>");
        modifiedInput = movementInput;
    }

    @NotNull
    public final List<Rotation> getLastRotations() {
        return lastRotations;
    }

    public final void setLastRotations(@NotNull List<Rotation> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int n = lastRotations.size();
        ArrayList<Rotation> arrayList = new ArrayList<Rotation>(n);
        int n2 = 0;
        while (n2 < n) {
            int n3;
            int n4 = n3 = n2++;
            ArrayList<Rotation> arrayList2 = arrayList;
            boolean bl = false;
            arrayList2.add(Rotation.Companion.getZERO());
        }
        List updatedList = arrayList;
        for (int tick = 0; tick < 3; ++tick) {
            updatedList.set(tick, tick == 0 ? value.get(0) : lastRotations.get(tick - 1));
        }
        lastRotations = updatedList;
    }

    @Nullable
    public final RotationSettings getActiveSettings() {
        return activeSettings;
    }

    public final void setActiveSettings(@Nullable RotationSettings rotationSettings) {
        activeSettings = rotationSettings;
    }

    public final int getResetTicks() {
        return resetTicks;
    }

    public final void setResetTicks(int n) {
        resetTicks = n;
    }

    @Nullable
    public final VecRotation faceBlock(@Nullable BlockPos blockPos, boolean throughWalls, boolean targetUpperFace, @NotNull ClosedFloatingPointRange<Double> hRange) {
        Intrinsics.checkNotNullParameter(hRange, "hRange");
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return null;
        }
        WorldClient world = worldClient;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (blockPos == null) {
            return null;
        }
        Block block = BlockExtensionKt.getBlock(blockPos);
        if (block == null) {
            return null;
        }
        Block block2 = block;
        Vec3 eyesPos = PlayerExtensionKt.getEyes(player);
        Vec3 startPos = new Vec3(blockPos);
        VecRotation visibleVec = null;
        VecRotation invisibleVec = null;
        ClosedFloatingPointRange<Double> yRange = targetUpperFace ? RangesKt.rangeTo(0.0, 0.01) : RangesKt.rangeTo(0.0, 1.0);
        RangeIterator rangeIterator = MathExtensionsKt.iterator(hRange);
        while (rangeIterator.hasNext()) {
            double x = rangeIterator.next();
            RangeIterator rangeIterator2 = MathExtensionsKt.iterator(yRange);
            while (rangeIterator2.hasNext()) {
                double y = rangeIterator2.next();
                RangeIterator rangeIterator3 = MathExtensionsKt.iterator(hRange);
                while (rangeIterator3.hasNext()) {
                    MovingObjectPosition invisibleRaycast;
                    Rotation currentRotation;
                    double z = rangeIterator3.next();
                    Vec3 posVec = startPos.add(MathExtensionsKt.lerpWith(block2, x, y, z));
                    double dist = eyesPos.distanceTo(posVec);
                    Intrinsics.checkNotNull(posVec);
                    Vec3 vec3 = MathExtensionsKt.minus(posVec, eyesPos);
                    double diffX = MathExtensionsKt.component1(vec3);
                    double diffY = MathExtensionsKt.component2(vec3);
                    double diffZ = MathExtensionsKt.component3(vec3);
                    double diffXZ = Math.sqrt(diffX * diffX + diffZ * diffZ);
                    Rotation rotation = Rotation.fixedSensitivity$default(new Rotation(MathHelper.wrapAngleTo180_float(MathExtensionsKt.toDegreesF(Math.atan2(diffZ, diffX)) - 90.0f), MathHelper.wrapAngleTo180_float(-MathExtensionsKt.toDegreesF(Math.atan2(diffY, diffXZ)))), 0.0f, 1, null);
                    Vec3 rotationVector = this.getVectorForRotation(rotation);
                    Vec3 vector = MathExtensionsKt.plus(eyesPos, MathExtensionsKt.times(rotationVector, dist));
                    VecRotation currentVec = new VecRotation(posVec, rotation);
                    MovingObjectPosition raycast = world.rayTraceBlocks(eyesPos, vector, false, true, false);
                    Rotation rotation2 = RotationUtils.currentRotation;
                    if (rotation2 == null) {
                        rotation2 = currentRotation = PlayerExtensionKt.getRotation(player);
                    }
                    if (raycast != null && Intrinsics.areEqual(raycast.getBlockPos(), blockPos) && (!targetUpperFace || raycast.sideHit == EnumFacing.UP)) {
                        if (visibleVec != null && !(this.rotationDifference(currentVec.getRotation(), currentRotation) < this.rotationDifference(visibleVec.getRotation(), currentRotation))) continue;
                        visibleVec = currentVec;
                        continue;
                    }
                    if (!throughWalls || RotationUtils.performRaytrace$default(this, blockPos, rotation, 0.0f, 4, null) == null || !Intrinsics.areEqual(invisibleRaycast.getBlockPos(), blockPos) || invisibleVec != null && !(this.rotationDifference(currentVec.getRotation(), currentRotation) < this.rotationDifference(invisibleVec.getRotation(), currentRotation))) continue;
                    invisibleVec = currentVec;
                }
            }
        }
        VecRotation vecRotation = visibleVec;
        if (vecRotation == null) {
            vecRotation = invisibleVec;
        }
        return vecRotation;
    }

    public static /* synthetic */ VecRotation faceBlock$default(RotationUtils rotationUtils, BlockPos blockPos, boolean bl, boolean bl2, ClosedFloatingPointRange closedFloatingPointRange, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        if ((n & 4) != 0) {
            bl2 = false;
        }
        if ((n & 8) != 0) {
            closedFloatingPointRange = RangesKt.rangeTo(0.0, 1.0);
        }
        return rotationUtils.faceBlock(blockPos, bl, bl2, closedFloatingPointRange);
    }

    @NotNull
    public final Rotation faceTrajectory(@NotNull Entity target, boolean predict, float predictSize, float gravity, @Nullable Float velocity) {
        Intrinsics.checkNotNullParameter(target, "target");
        EntityPlayerSP player = this.getMc().thePlayer;
        double posX = target.posX + (predict ? (target.posX - target.prevPosX) * (double)predictSize : 0.0) - (player.posX + (predict ? player.posX - player.prevPosX : 0.0));
        double posY = target.getEntityBoundingBox().minY + (predict ? (target.getEntityBoundingBox().minY - target.prevPosY) * (double)predictSize : 0.0) + (double)target.getEyeHeight() - 0.15 - (player.getEntityBoundingBox().minY + (predict ? player.posY - player.prevPosY : 0.0)) - (double)player.getEyeHeight();
        double posZ = target.posZ + (predict ? (target.posZ - target.prevPosZ) * (double)predictSize : 0.0) - (player.posZ + (predict ? player.posZ - player.prevPosZ : 0.0));
        double posSqrt = Math.sqrt(posX * posX + posZ * posZ);
        Float finalVelocity = velocity;
        if (finalVelocity == null) {
            finalVelocity = FastBow.INSTANCE.handleEvents() ? Float.valueOf(1.0f) : Float.valueOf((float)player.getItemInUseDuration() / 20.0f);
            finalVelocity = Float.valueOf(RangesKt.coerceAtMost((finalVelocity.floatValue() * finalVelocity.floatValue() + finalVelocity.floatValue() * (float)2) / (float)3, 1.0f));
        }
        float gravityModifier = 0.12f * gravity;
        return new Rotation(MathExtensionsKt.toDegreesF(Math.atan2(posZ, posX)) - 90.0f, -MathExtensionsKt.toDegreesF(Math.atan(((double)(finalVelocity.floatValue() * finalVelocity.floatValue()) - Math.sqrt((double)(finalVelocity.floatValue() * finalVelocity.floatValue() * finalVelocity.floatValue() * finalVelocity.floatValue()) - (double)gravityModifier * ((double)gravityModifier * posSqrt * posSqrt + (double)2 * posY * (double)finalVelocity.floatValue() * (double)finalVelocity.floatValue()))) / ((double)gravityModifier * posSqrt))));
    }

    public static /* synthetic */ Rotation faceTrajectory$default(RotationUtils rotationUtils, Entity entity, boolean bl, float f, float f2, Float f3, int n, Object object) {
        if ((n & 8) != 0) {
            f2 = 0.05f;
        }
        if ((n & 0x10) != 0) {
            f3 = null;
        }
        return rotationUtils.faceTrajectory(entity, bl, f, f2, f3);
    }

    @NotNull
    public final Rotation toRotation(@NotNull Vec3 vec, boolean predict, @NotNull Entity fromEntity) {
        Intrinsics.checkNotNullParameter(vec, "vec");
        Intrinsics.checkNotNullParameter(fromEntity, "fromEntity");
        Vec3 eyesPos = PlayerExtensionKt.getEyes(fromEntity);
        if (predict) {
            eyesPos.addVector(fromEntity.motionX, fromEntity.motionY, fromEntity.motionZ);
        }
        Vec3 vec3 = MathExtensionsKt.minus(vec, eyesPos);
        double diffX = MathExtensionsKt.component1(vec3);
        double diffY = MathExtensionsKt.component2(vec3);
        double diffZ = MathExtensionsKt.component3(vec3);
        return new Rotation(MathHelper.wrapAngleTo180_float(MathExtensionsKt.toDegreesF(Math.atan2(diffZ, diffX)) - 90.0f), MathHelper.wrapAngleTo180_float(-MathExtensionsKt.toDegreesF(Math.atan2(diffY, Math.sqrt(diffX * diffX + diffZ * diffZ)))));
    }

    public static /* synthetic */ Rotation toRotation$default(RotationUtils rotationUtils, Vec3 vec3, boolean bl, Entity entity, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            entity = rotationUtils.getMc().thePlayer;
        }
        return rotationUtils.toRotation(vec3, bl, entity);
    }

    @Nullable
    public final Rotation searchCenter(@NotNull AxisAlignedBB bb, boolean distanceBasedSpot, boolean outborder, @Nullable RandomizationSettings randomization, boolean predict, float lookRange, float attackRange, float throughWallsRange, @NotNull List<String> bodyPoints, @NotNull ClosedFloatingPointRange<Float> horizontalSearch) {
        Rotation rotation;
        Intrinsics.checkNotNullParameter(bb, "bb");
        Intrinsics.checkNotNullParameter(bodyPoints, "bodyPoints");
        Intrinsics.checkNotNullParameter(horizontalSearch, "horizontalSearch");
        float scanRange = RangesKt.coerceAtLeast(lookRange, attackRange);
        double max = ((Number)BodyPoint.Companion.fromString(bodyPoints.get(0)).getRange().getEndInclusive()).doubleValue();
        double min = ((Number)BodyPoint.Companion.fromString(bodyPoints.get(1)).getRange().getStart()).doubleValue();
        if (outborder) {
            Vec3 vec3 = MathExtensionsKt.lerpWith(bb, RandomUtils.INSTANCE.nextDouble(0.5, 1.3), RandomUtils.INSTANCE.nextDouble(0.9, 1.3), RandomUtils.INSTANCE.nextDouble(0.5, 1.3));
            return Rotation.fixedSensitivity$default(RotationUtils.toRotation$default(this, vec3, predict, null, 4, null), 0.0f, 1, null);
        }
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        Vec3 eyes = PlayerExtensionKt.getEyes(entityPlayerSP);
        Rotation it = rotation = RotationUtils.toRotation$default(this, PlayerExtensionKt.getNearestPointBB(eyes, bb), predict, null, 4, null);
        boolean bl = false;
        Rotation rotation2 = distanceBasedSpot ? rotation : null;
        if (rotation2 == null && (rotation2 = currentRotation) == null) {
            rotation2 = PlayerExtensionKt.getRotation(this.getMc().thePlayer);
        }
        Rotation preferredRotation = rotation2;
        Rotation currRotation = Rotation.Companion.getZERO().plus(preferredRotation);
        Pair<Rotation, Float> attackRotation = null;
        Pair<Rotation, Float> lookRotation = null;
        RandomizationSettings randomizationSettings = randomization;
        if (randomizationSettings != null) {
            RandomizationSettings randomizationSettings2;
            RandomizationSettings it2 = randomizationSettings2 = randomizationSettings;
            boolean bl2 = false;
            randomizationSettings = it2.getRandomizationChosen() ? randomizationSettings2 : null;
            if (randomizationSettings != null) {
                RandomizationSettings $this$searchCenter_u24lambda_u245 = randomizationSettings;
                boolean bl3 = false;
                $this$searchCenter_u24lambda_u245.processNextSpot(bb, currRotation, eyes, scanRange);
            }
        }
        Pair<Double, Double> pair = TuplesKt.to(Double.valueOf(((Number)horizontalSearch.getStart()).floatValue()), Math.min(((Number)horizontalSearch.getEndInclusive()).doubleValue() + 0.01, 1.0));
        double hMin = ((Number)pair.component1()).doubleValue();
        double hMax = ((Number)pair.component2()).doubleValue();
        RangeIterator rangeIterator = MathExtensionsKt.iterator(RangesKt.rangeTo(hMin, hMax));
        while (rangeIterator.hasNext()) {
            double x = rangeIterator.next();
            RangeIterator rangeIterator2 = MathExtensionsKt.iterator(RangesKt.rangeTo(min, max));
            while (rangeIterator2.hasNext()) {
                double y = rangeIterator2.next();
                RangeIterator rangeIterator3 = MathExtensionsKt.iterator(RangesKt.rangeTo(hMin, hMax));
                while (rangeIterator3.hasNext()) {
                    Vec3 vec3;
                    double z = rangeIterator3.next();
                    Vec3 vec = MathExtensionsKt.lerpWith(bb, x, y, z);
                    Rotation rotation3 = Rotation.fixedSensitivity$default(RotationUtils.toRotation$default(this, vec, predict, null, 4, null), 0.0f, 1, null);
                    MovingObjectPosition movingObjectPosition = bb.calculateIntercept(eyes, MathExtensionsKt.plus(eyes, MathExtensionsKt.times(this.getVectorForRotation(rotation3), scanRange)));
                    if (movingObjectPosition == null || (vec3 = movingObjectPosition.hitVec) == null) continue;
                    Vec3 gcdVec = vec3;
                    double distance = eyes.distanceTo(gcdVec);
                    if (distance > (double)scanRange || attackRotation != null && distance > (double)attackRange || !this.isVisible(gcdVec) && distance > (double)throughWallsRange) continue;
                    Pair<Rotation, Float> rotationWithDiff = TuplesKt.to(rotation3, Float.valueOf(this.rotationDifference(rotation3, currRotation)));
                    if (distance <= (double)attackRange) {
                        if (attackRotation != null && !(((Number)rotationWithDiff.getSecond()).floatValue() < ((Number)attackRotation.getSecond()).floatValue())) continue;
                        attackRotation = rotationWithDiff;
                        continue;
                    }
                    if (lookRotation != null && !(((Number)rotationWithDiff.getSecond()).floatValue() < ((Number)lookRotation.getSecond()).floatValue())) continue;
                    lookRotation = rotationWithDiff;
                }
            }
        }
        Pair<Rotation, Float> pair2 = attackRotation;
        if (pair2 == null || (pair2 = (Rotation)pair2.getFirst()) == null) {
            Pair<Rotation, Float> pair3 = lookRotation;
            if (pair3 != null) {
                pair2 = (Rotation)pair3.getFirst();
            } else {
                RotationUtils $this$searchCenter_u24lambda_u246 = this;
                boolean bl4 = false;
                Vec3 vec = PlayerExtensionKt.getNearestPointBB(eyes, bb);
                double dist = eyes.distanceTo(vec);
                pair2 = dist <= (double)scanRange && (dist <= (double)throughWallsRange || $this$searchCenter_u24lambda_u246.isVisible(vec)) ? RotationUtils.toRotation$default($this$searchCenter_u24lambda_u246, vec, predict, null, 4, null) : null;
            }
        }
        return pair2;
    }

    public static /* synthetic */ Rotation searchCenter$default(RotationUtils rotationUtils, AxisAlignedBB axisAlignedBB, boolean bl, boolean bl2, RandomizationSettings randomizationSettings, boolean bl3, float f, float f2, float f3, List list, ClosedFloatingPointRange closedFloatingPointRange, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            randomizationSettings = null;
        }
        if ((n & 0x80) != 0) {
            f3 = 0.0f;
        }
        if ((n & 0x100) != 0) {
            String[] stringArray = new String[]{"Head", "Feet"};
            list = CollectionsKt.listOf(stringArray);
        }
        if ((n & 0x200) != 0) {
            closedFloatingPointRange = RangesKt.rangeTo(0.0f, 1.0f);
        }
        return rotationUtils.searchCenter(axisAlignedBB, bl, bl2, randomizationSettings, bl3, f, f2, f3, list, closedFloatingPointRange);
    }

    public final float rotationDifference(@NotNull Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return this.rotationDifference(RotationUtils.toRotation$default(this, MathExtensionsKt.getCenter(PlayerExtensionKt.getHitBox(entity)), true, null, 4, null), PlayerExtensionKt.getRotation(this.getMc().thePlayer));
    }

    public final float rotationDifference(@NotNull Rotation a2, @NotNull Rotation b2) {
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b2, "b");
        return (float)Math.hypot(this.angleDifference(a2.getYaw(), b2.getYaw()), a2.getPitch() - b2.getPitch());
    }

    public static /* synthetic */ float rotationDifference$default(RotationUtils rotationUtils, Rotation rotation, Rotation rotation2, int n, Object object) {
        if ((n & 2) != 0) {
            rotation2 = rotationUtils.getServerRotation();
        }
        return rotationUtils.rotationDifference(rotation, rotation2);
    }

    private final Rotation limitAngleChange(Rotation currentRotation, Rotation targetRotation, RotationSettings settings2) {
        Pair<Float, Float> pair = settings2.getInstant() ? TuplesKt.to(Float.valueOf(180.0f), Float.valueOf(180.0f)) : TuplesKt.to(Float.valueOf(settings2.getHorizontalSpeed()), Float.valueOf(settings2.getVerticalSpeed()));
        float hSpeed = ((Number)pair.component1()).floatValue();
        float vSpeed = ((Number)pair.component2()).floatValue();
        return this.performAngleChange(currentRotation, targetRotation, hSpeed, vSpeed, !settings2.getInstant() && settings2.getLegitimize(), settings2.getMinRotationDifference(), settings2.getMinRotationDifferenceResetTiming(), settings2.getSmoothMode(), settings2.getAccel(), MathExtensionsKt.random(settings2.getYawAccelFactor()), MathExtensionsKt.random(settings2.getPitchAccelFactor()), settings2.getExtraSmoothingFactor());
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Rotation performAngleChange(@NotNull Rotation currentRotation, @NotNull Rotation targetRotation, float hSpeed, float vSpeed, boolean legitimize, float minRotationDiff, @NotNull String minRotationDiffResetTiming, @NotNull String smoothMode, boolean accel, float yawAccelFactor, float pitchAccelFactor, float extraSmoothingFactor) {
        Pair<Float, Float> pair;
        float rotationDifference;
        float pitchDiff;
        float yawDiff;
        block10: {
            boolean isShortStopActive;
            block11: {
                block9: {
                    Intrinsics.checkNotNullParameter(currentRotation, "currentRotation");
                    Intrinsics.checkNotNullParameter(targetRotation, "targetRotation");
                    Intrinsics.checkNotNullParameter(minRotationDiffResetTiming, "minRotationDiffResetTiming");
                    Intrinsics.checkNotNullParameter(smoothMode, "smoothMode");
                    Vector2f vector2f = this.angleDifferences(targetRotation, currentRotation);
                    yawDiff = MathExtensionsKt.component1(vector2f);
                    pitchDiff = MathExtensionsKt.component2(vector2f);
                    rotationDifference = (float)Math.hypot(yawDiff, pitchDiff);
                    isShortStopActive = WaitTickUtils.INSTANCE.hasScheduled(this);
                    boolean isNoRotateSetActive = WaitTickUtils.INSTANCE.hasScheduled(NoRotateSet.INSTANCE);
                    if (!isNoRotateSetActive) break block9;
                    yawDiff = 0.0f;
                    pitchDiff = 0.0f;
                    break block10;
                }
                if (isShortStopActive) break block11;
                RotationSettings rotationSettings = activeSettings;
                boolean bl = rotationSettings != null ? rotationSettings.shouldPerformShortStop() : false;
                if (!bl) break block10;
            }
            if (!isShortStopActive) {
                void $this$iv;
                WaitTickUtils waitTickUtils = WaitTickUtils.INSTANCE;
                Object object = activeSettings;
                int ticks$iv = object != null && (object = ((RotationSettings)object).getShortStopDuration()) != null ? RangesKt.random((IntRange)object, (Random)Random.Default) + 1 : 0;
                boolean $i$f$schedule = false;
                $this$iv.conditionalSchedule(this, ticks$iv, false, (Function1<? super Integer, Boolean>)new Function1<Integer, Boolean>(){

                    public final Boolean invoke(int it) {
                        boolean bl = false;
                        return null;
                    }
                });
            }
            RotationSettings rotationSettings = activeSettings;
            if (rotationSettings != null) {
                rotationSettings.resetSimulateShortStopData();
            }
            float yawSlowdown = MathExtensionsKt.random(RangesKt.rangeTo(0.0f, 0.1f));
            float pitchSlowdown = MathExtensionsKt.random(RangesKt.rangeTo(0.0f, 0.1f));
            yawDiff = MathExtensionsKt.withGCD(yawDiff * yawSlowdown);
            pitchDiff = MathExtensionsKt.withGCD(pitchDiff * pitchSlowdown);
        }
        if (Intrinsics.areEqual(smoothMode, "Relative")) {
            float factorH = RangesKt.coerceIn(rotationDifference / 180.0f * hSpeed, RandomUtils.INSTANCE.nextFloat(4.0f, 6.0f), hSpeed);
            float factorV = RangesKt.coerceIn(rotationDifference / 180.0f * vSpeed, RandomUtils.INSTANCE.nextFloat(4.0f, 6.0f), vSpeed);
            float relYaw = Math.abs(MathExtensionsKt.safeDiv(yawDiff, rotationDifference)) * factorH;
            float relPitch = Math.abs(MathExtensionsKt.safeDiv(pitchDiff, rotationDifference)) * factorV;
            pair = legitimize ? TuplesKt.to(Float.valueOf(relYaw * MathExtensionsKt.random(RangesKt.rangeTo(0.9f, 1.1f))), Float.valueOf(relPitch * MathExtensionsKt.random(RangesKt.rangeTo(0.9f, 1.1f)))) : TuplesKt.to(Float.valueOf(relYaw), Float.valueOf(relPitch));
        } else {
            float baseYawSpeed = Math.abs(MathExtensionsKt.safeDiv(yawDiff, rotationDifference)) * hSpeed;
            float basePitchSpeed = Math.abs(MathExtensionsKt.safeDiv(pitchDiff, rotationDifference)) * vSpeed;
            pair = legitimize ? TuplesKt.to(Float.valueOf(baseYawSpeed * MathExtensionsKt.random(RangesKt.rangeTo(0.9f, 1.1f))), Float.valueOf(basePitchSpeed * MathExtensionsKt.random(RangesKt.rangeTo(0.9f, 1.1f)))) : TuplesKt.to(Float.valueOf(baseYawSpeed), Float.valueOf(basePitchSpeed));
        }
        Pair<Float, Float> pair2 = pair;
        Ref.FloatRef straightLineYaw = new Ref.FloatRef();
        straightLineYaw.element = ((Number)pair2.component1()).floatValue();
        Ref.FloatRef straightLinePitch = new Ref.FloatRef();
        straightLinePitch.element = ((Number)pair2.component2()).floatValue();
        straightLineYaw.element = RangesKt.coerceIn(yawDiff, -straightLineYaw.element, straightLineYaw.element);
        straightLinePitch.element = RangesKt.coerceIn(pitchDiff, -straightLinePitch.element, straightLinePitch.element);
        if (rotationDifference > 0.0f) {
            float yawJitter = MathExtensionsKt.random(RangesKt.rangeTo(-0.03f, 0.03f)) * straightLineYaw.element;
            float pitchJitter = MathExtensionsKt.random(RangesKt.rangeTo(-0.02f, 0.02f)) * straightLinePitch.element;
            straightLineYaw.element += yawJitter;
            straightLinePitch.element += pitchJitter;
        }
        if (accel) {
            float lerpedYaw = straightLineYaw.element * (1.0f - yawAccelFactor) + accelPrevDeltaYaw * yawAccelFactor;
            float lerpedPitch = straightLinePitch.element * (1.0f - pitchAccelFactor) + accelPrevDeltaPitch * pitchAccelFactor;
            straightLineYaw.element = lerpedYaw;
            straightLinePitch.element = lerpedPitch;
        }
        accelPrevDeltaYaw = straightLineYaw.element;
        accelPrevDeltaPitch = straightLinePitch.element;
        straightLineYaw.element *= extraSmoothingFactor;
        straightLinePitch.element *= extraSmoothingFactor;
        float minYaw = MathExtensionsKt.withGCD(RandomUtils.INSTANCE.nextFloat(Math.min(minRotationDiff, RotationUtils.getFixedAngleDelta$default(this, 0.0f, 1, null)), minRotationDiff));
        float minPitch = MathExtensionsKt.withGCD(RandomUtils.INSTANCE.nextFloat(Math.min(minRotationDiff, RotationUtils.getFixedAngleDelta$default(this, 0.0f, 1, null)), minRotationDiff));
        this.applySlowDown(straightLineYaw.element, minYaw, minRotationDiffResetTiming, true, legitimize, arg_0 -> RotationUtils.performAngleChange$lambda$7(straightLineYaw, arg_0));
        this.applySlowDown(straightLinePitch.element, minPitch, minRotationDiffResetTiming, false, legitimize, arg_0 -> RotationUtils.performAngleChange$lambda$8(straightLinePitch, arg_0));
        return currentRotation.plus(new Rotation(straightLineYaw.element, straightLinePitch.element));
    }

    public static /* synthetic */ Rotation performAngleChange$default(RotationUtils rotationUtils, Rotation rotation, Rotation rotation2, float f, float f2, boolean bl, float f3, String string, String string2, boolean bl2, float f4, float f5, float f6, int n, Object object) {
        if ((n & 8) != 0) {
            f2 = f;
        }
        if ((n & 0x80) != 0) {
            string2 = "Linear";
        }
        if ((n & 0x100) != 0) {
            bl2 = false;
        }
        if ((n & 0x200) != 0) {
            f4 = 0.25f;
        }
        if ((n & 0x400) != 0) {
            f5 = 0.25f;
        }
        if ((n & 0x800) != 0) {
            f6 = 1.0f;
        }
        return rotationUtils.performAngleChange(rotation, rotation2, f, f2, bl, f3, string, string2, bl2, f4, f5, f6);
    }

    private final void applySlowDown(float diff, float min, String timing, boolean yaw, boolean applyRealism, Function1<? super Float, Unit> action) {
        ClosedFloatingPointRange<Float> closedFloatingPointRange;
        boolean isSlowingDown;
        if (diff == 0.0f) {
            action.invoke(Float.valueOf(diff));
            return;
        }
        Vector2f diffs = this.angleDifferences(this.getServerRotation(), lastRotations.get(1));
        boolean bl = false;
        float lastTick1 = yaw ? diffs.x : diffs.y;
        float diffAbs = Math.abs(diff);
        boolean bl2 = isSlowingDown = diffAbs <= Math.abs(lastTick1);
        if (MathExtensionsKt.withGCD(diffAbs) <= min && (Intrinsics.areEqual(timing, "Always") || Intrinsics.areEqual(timing, "OnSlowDown") && isSlowingDown || Intrinsics.areEqual(timing, "OnStart") && lastTick1 == 0.0f)) {
            action.invoke(Float.valueOf(0.0f));
            return;
        }
        if (!applyRealism) {
            action.invoke(Float.valueOf(diff));
            return;
        }
        if (lastTick1 == 0.0f) {
            float inc = 0.2f * RangesKt.coerceIn(diffAbs / 50.0f, 0.0f, 1.0f);
            closedFloatingPointRange = RangesKt.rangeTo(0.1f + inc, 0.5f + inc);
        } else {
            closedFloatingPointRange = RangesKt.rangeTo(0.3f, 0.7f);
        }
        ClosedFloatingPointRange<Float> range = closedFloatingPointRange;
        float f = MathExtensionsKt.lerpWith(RangesKt.rangeTo(lastTick1, diff), (Number)Float.valueOf(MathExtensionsKt.random(range)));
        if (Math.abs(MathExtensionsKt.withGCD(f)) <= min && isSlowingDown) {
            action.invoke(Float.valueOf(diff));
        } else {
            action.invoke(Float.valueOf(f));
        }
    }

    public final float angleDifference(float a2, float b2) {
        return MathHelper.wrapAngleTo180_float(a2 - b2);
    }

    @NotNull
    public final Vector2f angleDifferences(@NotNull Rotation target, @NotNull Rotation current) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(current, "current");
        return new Vector2f(this.angleDifference(target.getYaw(), current.getYaw()), target.getPitch() - current.getPitch());
    }

    @NotNull
    public final Vec3 getVectorForRotation(float yaw, float pitch) {
        float yawRad = MathExtensionsKt.toRadians(yaw);
        float pitchRad = MathExtensionsKt.toRadians(pitch);
        float f = MathHelper.cos(-yawRad - (float)Math.PI);
        float f1 = MathHelper.sin(-yawRad - (float)Math.PI);
        float f2 = -MathHelper.cos(-pitchRad);
        float f3 = MathHelper.sin(-pitchRad);
        return new Vec3(f1 * f2, f3, f * f2);
    }

    @NotNull
    public final Vec3 getVectorForRotation(@NotNull Rotation rotation) {
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        return this.getVectorForRotation(rotation.getYaw(), rotation.getPitch());
    }

    public final float invertYaw(float yaw) {
        return (yaw + (float)180) % (float)360;
    }

    public final boolean isFaced(@NotNull Entity targetEntity, double blockReachDistance) {
        Intrinsics.checkNotNullParameter(targetEntity, "targetEntity");
        return RaycastUtils.raycastEntity$default(RaycastUtils.INSTANCE, blockReachDistance, 0.0f, 0.0f, arg_0 -> RotationUtils.isFaced$lambda$10(targetEntity, arg_0), 6, null) != null;
    }

    public final boolean isRotationFaced(@NotNull Entity targetEntity, double blockReachDistance, @NotNull Rotation rotation) {
        Intrinsics.checkNotNullParameter(targetEntity, "targetEntity");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        return RaycastUtils.INSTANCE.raycastEntity(blockReachDistance, rotation.getYaw(), rotation.getPitch(), arg_0 -> RotationUtils.isRotationFaced$lambda$11(targetEntity, arg_0)) != null;
    }

    public final boolean isVisible(@NotNull Vec3 vec3) {
        Intrinsics.checkNotNullParameter(vec3, "vec3");
        WorldClient worldClient = this.getMc().theWorld;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        return worldClient.rayTraceBlocks(PlayerExtensionKt.getEyes(entityPlayerSP), vec3) == null;
    }

    public final boolean isEntityHeightVisible(@NotNull Entity entity) {
        boolean bl;
        block1: {
            Intrinsics.checkNotNullParameter(entity, "entity");
            Vec3[] vec3Array = new Vec3[]{MathExtensionsKt.withY$default(MathExtensionsKt.getCenter(PlayerExtensionKt.getHitBox(entity)), PlayerExtensionKt.getHitBox((Entity)entity).maxY, false, 2, null), MathExtensionsKt.withY$default(MathExtensionsKt.getCenter(PlayerExtensionKt.getHitBox(entity)), PlayerExtensionKt.getHitBox((Entity)entity).minY, false, 2, null)};
            Vec3[] $this$any$iv = vec3Array;
            boolean $i$f$any = false;
            int n = $this$any$iv.length;
            for (int j = 0; j < n; ++j) {
                Vec3 element$iv;
                Vec3 it = element$iv = $this$any$iv[j];
                boolean bl2 = false;
                if (!INSTANCE.isVisible(it)) continue;
                bl = true;
                break block1;
            }
            bl = false;
        }
        return bl;
    }

    public final boolean isEntityHeightVisible(@NotNull TileEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        BlockPos pos = entity.getPos();
        double x = pos.getX();
        double y = pos.getY();
        double z = pos.getZ();
        double minY = y;
        double maxY = y + 1.0;
        double centerX = x + 0.5;
        double centerZ = z + 0.5;
        Vec3 top = new Vec3(centerX, maxY, centerZ);
        Vec3 bottom = new Vec3(centerX, minY, centerZ);
        return this.isVisible(top) || this.isVisible(bottom);
    }

    public final void setTargetRotation(@NotNull Rotation rotation, @NotNull RotationSettings options, int ticks) {
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(options, "options");
        if (Float.isNaN(rotation.getYaw()) || Float.isNaN(rotation.getPitch()) || rotation.getPitch() > 90.0f || rotation.getPitch() < -90.0f) {
            return;
        }
        if (!options.getPrioritizeRequest()) {
            RotationSettings rotationSettings = activeSettings;
            boolean bl = rotationSettings != null ? rotationSettings.getPrioritizeRequest() : false;
            if (bl) {
                return;
            }
        }
        if (!options.getApplyServerSide()) {
            Rotation rotation2 = currentRotation;
            if (rotation2 != null) {
                Rotation it = rotation2;
                boolean bl = false;
                RotationUtils.INSTANCE.getMc().thePlayer.rotationYaw = it.getYaw();
                RotationUtils.INSTANCE.getMc().thePlayer.rotationPitch = it.getPitch();
            }
            this.resetRotation();
        }
        targetRotation = rotation;
        resetTicks = !options.getApplyServerSide() || !options.getResetTicksValue().isSupported() ? 1 : ticks;
        activeSettings = options;
        if (options.getImmediate()) {
            this.update();
        }
    }

    public static /* synthetic */ void setTargetRotation$default(RotationUtils rotationUtils, Rotation rotation, RotationSettings rotationSettings, int n, int n2, Object object) {
        if ((n2 & 4) != 0) {
            n = rotationSettings.getResetTicks();
        }
        rotationUtils.setTargetRotation(rotation, rotationSettings, n);
    }

    private final void resetRotation() {
        resetTicks = 0;
        Rotation rotation = currentRotation;
        if (rotation != null) {
            Rotation rotation2 = rotation;
            boolean bl = false;
            float yaw = rotation2.component1();
            EntityPlayerSP entityPlayerSP = RotationUtils.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP != null) {
                EntityPlayerSP it = entityPlayerSP;
                boolean bl2 = false;
                it.rotationYaw = yaw + INSTANCE.angleDifference(it.rotationYaw, yaw);
                INSTANCE.syncRotations();
            }
        }
        targetRotation = null;
        currentRotation = null;
        activeSettings = null;
        accelPrevDeltaYaw = 0.0f;
        accelPrevDeltaPitch = 0.0f;
    }

    public final float getFixedAngleDelta(float sensitivity) {
        return (float)Math.pow(sensitivity * 0.6f + 0.2f, 3) * 1.2f;
    }

    public static /* synthetic */ float getFixedAngleDelta$default(RotationUtils rotationUtils, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = rotationUtils.getMc().gameSettings.mouseSensitivity;
        }
        return rotationUtils.getFixedAngleDelta(f);
    }

    public final float getFixedSensitivityAngle(float targetAngle, float startAngle, float gcd) {
        return startAngle + (float)MathKt.roundToInt((targetAngle - startAngle) / gcd) * gcd;
    }

    public static /* synthetic */ float getFixedSensitivityAngle$default(RotationUtils rotationUtils, float f, float f2, float f3, int n, Object object) {
        if ((n & 2) != 0) {
            f2 = 0.0f;
        }
        if ((n & 4) != 0) {
            f3 = RotationUtils.getFixedAngleDelta$default(rotationUtils, 0.0f, 1, null);
        }
        return rotationUtils.getFixedSensitivityAngle(f, f2, f3);
    }

    @Nullable
    public final MovingObjectPosition performRaytrace(@NotNull BlockPos blockPos, @NotNull Rotation rotation, float reach) {
        Intrinsics.checkNotNullParameter(blockPos, "blockPos");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return null;
        }
        WorldClient world = worldClient;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP player = entityPlayerSP;
        Vec3 eyes = PlayerExtensionKt.getEyes(player);
        Block block = BlockExtensionKt.getBlock(blockPos);
        return block != null ? block.collisionRayTrace(world, blockPos, eyes, MathExtensionsKt.plus(eyes, MathExtensionsKt.times(this.getVectorForRotation(rotation), reach))) : null;
    }

    public static /* synthetic */ MovingObjectPosition performRaytrace$default(RotationUtils rotationUtils, BlockPos blockPos, Rotation rotation, float f, int n, Object object) {
        if ((n & 4) != 0) {
            f = rotationUtils.getMc().playerController.getBlockReachDistance();
        }
        return rotationUtils.performRaytrace(blockPos, rotation, f);
    }

    @Nullable
    public final MovingObjectPosition performRayTrace(@NotNull BlockPos blockPos, @NotNull Vec3 vec, @NotNull Vec3 eyes) {
        MovingObjectPosition movingObjectPosition;
        Intrinsics.checkNotNullParameter(blockPos, "blockPos");
        Intrinsics.checkNotNullParameter(vec, "vec");
        Intrinsics.checkNotNullParameter(eyes, "eyes");
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient != null) {
            WorldClient it = worldClient;
            boolean bl = false;
            Block block = BlockExtensionKt.getBlock(blockPos);
            movingObjectPosition = block != null ? block.collisionRayTrace(it, blockPos, eyes, vec) : null;
        } else {
            movingObjectPosition = null;
        }
        return movingObjectPosition;
    }

    public static /* synthetic */ MovingObjectPosition performRayTrace$default(RotationUtils rotationUtils, BlockPos blockPos, Vec3 vec3, Vec3 vec32, int n, Object object) {
        if ((n & 4) != 0) {
            EntityPlayerSP entityPlayerSP = rotationUtils.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            vec32 = PlayerExtensionKt.getEyes(entityPlayerSP);
        }
        return rotationUtils.performRayTrace(blockPos, vec3, vec32);
    }

    public final void syncRotations() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        player.prevRotationYaw = player.rotationYaw;
        player.prevRotationPitch = player.rotationPitch;
        player.renderArmYaw = player.rotationYaw;
        player.renderArmPitch = player.rotationPitch;
        player.prevRenderArmYaw = player.rotationYaw;
        player.prevRotationPitch = player.rotationPitch;
    }

    private final void update() {
        Rotation serverRotation;
        boolean shouldUpdate;
        RotationSettings rotationSettings = activeSettings;
        if (rotationSettings == null) {
            return;
        }
        RotationSettings settings2 = rotationSettings;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        Rotation playerRotation = PlayerExtensionKt.getRotation(player);
        boolean bl = shouldUpdate = !InventoryUtils.INSTANCE.getServerOpenContainer() && !InventoryUtils.INSTANCE.getServerOpenInventory();
        if (!shouldUpdate) {
            return;
        }
        Rotation rotation = currentRotation;
        if (rotation == null) {
            rotation = serverRotation = this.getServerRotation();
        }
        if (resetTicks == 0) {
            if (this.isDifferenceAcceptableForReset(serverRotation, playerRotation, settings2)) {
                this.resetRotation();
                return;
            }
            currentRotation = Rotation.fixedSensitivity$default(this.limitAngleChange(serverRotation, playerRotation, settings2), 0.0f, 1, null);
            return;
        }
        Rotation rotation2 = targetRotation;
        if (rotation2 != null) {
            Rotation it = rotation2;
            boolean bl2 = false;
            Rotation rotation3 = INSTANCE.limitAngleChange(serverRotation, it, settings2);
            boolean bl3 = false;
            if (!settings2.getApplyServerSide()) {
                Rotation.toPlayer$default(rotation3, player, false, false, 6, null);
            } else {
                currentRotation = Rotation.fixedSensitivity$default(rotation3, 0.0f, 1, null);
            }
        }
        if (resetTicks > 0) {
            int n = resetTicks;
            resetTicks = n + -1;
        }
    }

    private final boolean isDifferenceAcceptableForReset(Rotation curr, Rotation target, RotationSettings options) {
        if (!options.getApplyServerSide()) {
            return true;
        }
        if (this.rotationDifference(target, curr) > options.getAngleResetDifference()) {
            return false;
        }
        Vector2f diffs = MathExtensionsKt.getAbs(this.angleDifferences(target, curr));
        Vector2f lastTickDiffs = MathExtensionsKt.getAbs(this.angleDifferences(curr, lastRotations.get(1)));
        return diffs.x <= lastTickDiffs.x && diffs.y <= lastTickDiffs.y || !options.getLegitimize();
    }

    public final void syncSpecialModuleRotations() {
        block0: {
            Rotation rotation = this.getServerRotation();
            boolean bl = false;
            float yaw = rotation.component1();
            EntityPlayerSP entityPlayerSP = RotationUtils.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) break block0;
            EntityPlayerSP it = entityPlayerSP;
            boolean bl2 = false;
            it.rotationYaw = yaw + INSTANCE.angleDifference(it.rotationYaw, yaw);
            INSTANCE.syncRotations();
        }
    }

    public final boolean canUpdateRotation(@NotNull Rotation current, @NotNull Rotation target, int multiplier) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(target, "target");
        if (Intrinsics.areEqual(current, target)) {
            return true;
        }
        float smallestAnglePossible = RotationUtils.getFixedAngleDelta$default(this, 0.0f, 1, null);
        return MathExtensionsKt.withGCD(this.rotationDifference(target, current)) > smallestAnglePossible * (float)multiplier;
    }

    public static /* synthetic */ boolean canUpdateRotation$default(RotationUtils rotationUtils, Rotation rotation, Rotation rotation2, int n, int n2, Object object) {
        if ((n2 & 4) != 0) {
            n = 1;
        }
        return rotationUtils.canUpdateRotation(rotation, rotation2, n);
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    @NotNull
    public final Unit getOnStrafe() {
        return onStrafe;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final BodyPoint coerceBodyPoint(@NotNull BodyPoint point, @NotNull BodyPoint minPoint, @NotNull BodyPoint maxPoint) {
        Intrinsics.checkNotNullParameter((Object)point, "point");
        Intrinsics.checkNotNullParameter((Object)minPoint, "minPoint");
        Intrinsics.checkNotNullParameter((Object)maxPoint, "maxPoint");
        return point.getRank() < minPoint.getRank() ? minPoint : (point.getRank() > maxPoint.getRank() ? maxPoint : point);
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

    private static final Unit performAngleChange$lambda$7(Ref.FloatRef $straightLineYaw, float it) {
        $straightLineYaw.element = it;
        return Unit.INSTANCE;
    }

    private static final Unit performAngleChange$lambda$8(Ref.FloatRef $straightLinePitch, float it) {
        $straightLinePitch.element = it;
        return Unit.INSTANCE;
    }

    private static final boolean isFaced$lambda$10(Entity $targetEntity, Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return Intrinsics.areEqual($targetEntity, entity);
    }

    private static final boolean isRotationFaced$lambda$11(Entity $targetEntity, Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return Intrinsics.areEqual($targetEntity, entity);
    }

    private static final Unit onRotationUpdate$lambda$22(RotationUpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RotationSettings rotationSettings = activeSettings;
        if (rotationSettings != null) {
            RotationSettings it2 = rotationSettings;
            boolean bl = false;
            if (it2.getImmediate()) {
                it2.setImmediate(false);
                return Unit.INSTANCE;
            }
        }
        INSTANCE.update();
        return Unit.INSTANCE;
    }

    private static final Unit onStrafe$lambda$24(StrafeEvent event2) {
        block2: {
            String string;
            block3: {
                Intrinsics.checkNotNullParameter(event2, "event");
                RotationSettings rotationSettings = activeSettings;
                if (rotationSettings == null) {
                    return Unit.INSTANCE;
                }
                RotationSettings data = rotationSettings;
                String strafeMode = data.getStrafe();
                if (Intrinsics.areEqual(strafeMode, "Off")) {
                    return Unit.INSTANCE;
                }
                Rotation rotation = currentRotation;
                if (rotation == null) break block2;
                Rotation it = rotation;
                boolean bl = false;
                string = strafeMode;
                if (!Intrinsics.areEqual(string, "Strict")) break block3;
                it.applyStrafeToPlayer(event2, true);
                event2.cancelEvent();
                break block2;
            }
            if (!Intrinsics.areEqual(string, "Silent")) break block2;
            StrafeFix.INSTANCE.runStrafeFixLoop(true, event2);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$26(PacketEvent event2) {
        block6: {
            Intrinsics.checkNotNullParameter(event2, "event");
            Packet<?> packet = event2.getPacket();
            if (!(packet instanceof C03PacketPlayer)) {
                return Unit.INSTANCE;
            }
            if (!((C03PacketPlayer)packet).rotating) {
                RotationSettings rotationSettings = activeSettings;
                if (rotationSettings != null) {
                    rotationSettings.resetSimulateShortStopData();
                }
                return Unit.INSTANCE;
            }
            Rotation rotation = currentRotation;
            if (rotation != null) {
                Rotation it = rotation;
                boolean bl = false;
                PacketUtilsKt.setRotation((C03PacketPlayer)packet, it);
            }
            Vector2f diffs = INSTANCE.angleDifferences(PacketUtilsKt.getRotation((C03PacketPlayer)packet), INSTANCE.getServerRotation());
            if (Rotations.INSTANCE.getDebugRotations()) {
                if (currentRotation != null) {
                    ClientUtilsKt.chat("PREV YAW: " + diffs.x + ", PREV PITCH: " + diffs.y);
                }
            }
            RotationSettings rotationSettings = activeSettings;
            if (rotationSettings == null) break block6;
            rotationSettings.updateSimulateShortStopData(diffs.x);
        }
        return Unit.INSTANCE;
    }

    static {
        byte priority$iv;
        Listenable $this$handler_u24default$iv;
        INSTANCE = new RotationUtils();
        modifiedInput = new MovementInput();
        int n = 3;
        ArrayList<Rotation> arrayList = new ArrayList<Rotation>(n);
        int n2 = 0;
        while (n2 < n) {
            int n3;
            int n4 = n3 = n2++;
            ArrayList<Rotation> arrayList2 = arrayList;
            boolean bl = false;
            arrayList2.add(Rotation.Companion.getZERO());
        }
        lastRotations = arrayList;
        Listenable listenable = INSTANCE;
        n2 = -1;
        Function1<Event, Unit> action$iv = RotationUtils::onRotationUpdate$lambda$22;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = RotationUtils::onStrafe$lambda$24;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StrafeEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStrafe = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = RotationUtils::onPacket$lambda$26;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/utils/rotation/RotationUtils$BodyPoint;", "", "rank", "", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "displayName", "", "<init>", "(Ljava/lang/String;IILkotlin/ranges/ClosedFloatingPointRange;Ljava/lang/String;)V", "getRank", "()I", "getRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "getDisplayName", "()Ljava/lang/String;", "HEAD", "BODY", "FEET", "UNKNOWN", "Companion", "Avocado"})
    public static final class BodyPoint
    extends Enum<BodyPoint> {
        @NotNull
        public static final Companion Companion;
        private final int rank;
        @NotNull
        private final ClosedFloatingPointRange<Double> range;
        @NotNull
        private final String displayName;
        public static final /* enum */ BodyPoint HEAD;
        public static final /* enum */ BodyPoint BODY;
        public static final /* enum */ BodyPoint FEET;
        public static final /* enum */ BodyPoint UNKNOWN;
        private static final /* synthetic */ BodyPoint[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        private BodyPoint(int rank, ClosedFloatingPointRange<Double> range, String displayName) {
            this.rank = rank;
            this.range = range;
            this.displayName = displayName;
        }

        public final int getRank() {
            return this.rank;
        }

        @NotNull
        public final ClosedFloatingPointRange<Double> getRange() {
            return this.range;
        }

        @NotNull
        public final String getDisplayName() {
            return this.displayName;
        }

        public static BodyPoint[] values() {
            return (BodyPoint[])$VALUES.clone();
        }

        public static BodyPoint valueOf(String value) {
            return Enum.valueOf(BodyPoint.class, value);
        }

        @NotNull
        public static EnumEntries<BodyPoint> getEntries() {
            return $ENTRIES;
        }

        static {
            HEAD = new BodyPoint(1, RangesKt.rangeTo(0.75, 0.9), "Head");
            BODY = new BodyPoint(0, RangesKt.rangeTo(0.5, 0.75), "Body");
            FEET = new BodyPoint(-1, RangesKt.rangeTo(0.1, 0.4), "Feet");
            UNKNOWN = new BodyPoint(-2, RangesKt.rangeTo(0.0, 0.0), "Unknown");
            $VALUES = bodyPointArray = new BodyPoint[]{BodyPoint.HEAD, BodyPoint.BODY, BodyPoint.FEET, BodyPoint.UNKNOWN};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
            Companion = new Companion(null);
        }

        @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/utils/rotation/RotationUtils$BodyPoint$Companion;", "", "<init>", "()V", "fromString", "Lnet/ccbluex/avocado/utils/rotation/RotationUtils$BodyPoint;", "point", "", "Avocado"})
        @SourceDebugExtension(value={"SMAP\nRotationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotationUtils.kt\nnet/ccbluex/avocado/utils/rotation/RotationUtils$BodyPoint$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,851:1\n1#2:852\n*E\n"})
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final BodyPoint fromString(@NotNull String point) {
                BodyPoint bodyPoint;
                Object v0;
                block2: {
                    Intrinsics.checkNotNullParameter(point, "point");
                    Iterable iterable = BodyPoint.getEntries();
                    for (Object t : iterable) {
                        BodyPoint it = (BodyPoint)((Object)t);
                        boolean bl = false;
                        if (!StringsKt.equals(it.name(), point, true)) continue;
                        v0 = t;
                        break block2;
                    }
                    v0 = null;
                }
                if ((bodyPoint = (BodyPoint)v0) == null) {
                    bodyPoint = UNKNOWN;
                }
                return bodyPoint;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }
}

