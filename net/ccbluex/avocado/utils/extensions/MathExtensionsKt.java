/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.extensions;

import java.util.Collections;
import java.util.List;
import javax.vecmath.Vector2f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.extensions.RangeIterator;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.block.Block;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import org.jetbrains.annotations.NotNull;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u00aa\u0001\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0086\u0002\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0086\u0002\u001a\r\u0010\u0000\u001a\u00020\u0005*\u00020\u0006H\u0086\u0002\u001a\r\u0010\u0003\u001a\u00020\u0005*\u00020\u0006H\u0086\u0002\u001a\r\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0086\u0002\u001a\r\u0010\u0000\u001a\u00020\u0007*\u00020\bH\u0086\u0002\u001a\r\u0010\u0003\u001a\u00020\u0007*\u00020\bH\u0086\u0002\u001a\r\u0010\u0000\u001a\u00020\u0005*\u00020\tH\u0086\u0002\u001a\r\u0010\u0003\u001a\u00020\u0005*\u00020\tH\u0086\u0002\u001a\r\u0010\u0004\u001a\u00020\u0005*\u00020\tH\u0086\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\nH\u0086\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\nH\u0086\u0002\u001a\u0015\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0086\u0002\u001a\u0015\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0086\u0002\u001a\u0015\u0010\u000e\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\u0002\u001a\u0015\u0010\u0010\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\u0002\u001a\r\u0010\u0011\u001a\u00020\u0006*\u00020\u0006H\u0086\u0002\u001a\u0012\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002\u001a(\u0010\u0014\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u0001\u001a(\u0010\u0014\u001a\u00020\u0018*\u00020\u00182\b\b\u0002\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u0001\u001a(\u0010\u0014\u001a\u00020\u0019*\u00020\u00192\b\b\u0002\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u0001\u001a(\u0010\u0014\u001a\u00020\u0006*\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u001a\n\u0010\u001a\u001a\u00020\u0018*\u00020\u0018\u001a\n\u0010\u001b\u001a\u00020\u0019*\u00020\u0018\u001a\u001a\u0010\u001c\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0005\u001a\u001c\u0010 \u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\"\u001a\n\u0010*\u001a\u00020+*\u00020\u0006\u001a\n\u0010,\u001a\u00020-*\u00020\u0006\u001a\n\u0010.\u001a\u00020\u0001*\u00020\u0007\u001a\n\u0010/\u001a\u00020\u0001*\u00020\u0007\u001a\n\u00100\u001a\u00020\u0007*\u00020\u0007\u001a\n\u00101\u001a\u00020\u0005*\u00020\u0007\u001a\n\u00102\u001a\u00020\u0007*\u00020\u0007\u001a\n\u00103\u001a\u00020\u0005*\u00020\u0007\u001a\n\u00104\u001a\u00020\u0007*\u00020\u0007\u001a\u0015\u00105\u001a\u00020\u0007*\u00020\u00012\u0006\u00106\u001a\u00020\u0001H\u0086\u0004\u001a\u0015\u00107\u001a\u00020\u0001*\u00020\u00012\u0006\u00106\u001a\u00020\u0001H\u0086\u0004\u001a\u0015\u00108\u001a\u00020\u0005*\u00020\u00012\u0006\u00106\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u00105\u001a\u00020\u0007*\u00020\u00072\u0006\u00106\u001a\u00020\u0007H\u0086\u0004\u001a\n\u0010.\u001a\u00020\u0001*\u00020\u0005\u001a\n\u0010/\u001a\u00020\u0001*\u00020\u0005\u001a\n\u00100\u001a\u00020\u0005*\u00020\u0005\u001a\n\u00109\u001a\u00020\u0007*\u00020\u0005\u001a\n\u00102\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010:\u001a\u00020\u0007*\u00020\u0005\u001a\n\u00104\u001a\u00020\u0005*\u00020\u0005\u001a\u0013\u0010>\u001a\u00020?*\b\u0012\u0004\u0012\u00020\u00050@H\u0086\u0002\u001a\u001b\u0010A\u001a\u00020?*\b\u0012\u0004\u0012\u00020\u00050@2\u0006\u0010A\u001a\u00020\u0005H\u0086\u0004\u001a\u0010\u0010B\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070@\u001a$\u0010C\u001a\b\u0012\u0004\u0012\u0002HE0D\"\u0004\b\u0000\u0010E*\b\u0012\u0004\u0012\u0002HE0F2\u0006\u0010G\u001a\u00020\"\u001a\"\u0010H\u001a\u00020\u0006*\u00020I2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005\u001a\u0012\u0010H\u001a\u00020\u0006*\u00020I2\u0006\u0010J\u001a\u00020\u0006\u001a\u0012\u0010H\u001a\u00020\u0006*\u00020I2\u0006\u0010\u001f\u001a\u00020\u0005\u001a\u001f\u0010\u001c\u001a\n K*\u0004\u0018\u00010I0I*\u00020I2\u0006\u0010L\u001a\u00020\u0006\u00a2\u0006\u0002\u0010M\u001a\u001f\u0010\u001c\u001a\n K*\u0004\u0018\u00010I0I*\u00020I2\u0006\u0010L\u001a\u00020\u0018\u00a2\u0006\u0002\u0010N\u001a\u0018\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00060S*\u00020I2\u0006\u0010A\u001a\u00020\u0005\u001a\"\u0010H\u001a\u00020\u0006*\u00020T2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005\u001a\u001a\u0010H\u001a\u00020\u0006*\u00020\u00062\u0006\u0010L\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0005\u001a\u001a\u0010H\u001a\u00020V*\u00020V2\u0006\u0010L\u001a\u00020V2\u0006\u0010U\u001a\u00020W\u001a\u001a\u0010H\u001a\u00020\u0006*\u00020\u00062\u0006\u0010L\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0007\u001a\u0018\u0010H\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050@2\u0006\u0010X\u001a\u00020W\u001a\u0018\u0010H\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070@2\u0006\u0010X\u001a\u00020W\u001a\u0012\u0010H\u001a\u00020\u0001*\u00020Y2\u0006\u0010X\u001a\u00020\u0007\u001a\u0012\u0010H\u001a\u00020\u0007*\u00020Z2\u0006\u0010X\u001a\u00020\u0007\u001a\u0012\u0010H\u001a\u00020\u0001*\u00020[2\u0006\u0010X\u001a\u00020\u0007\u001a\u0012\u0010H\u001a\u00020\u0007*\u00020\\2\u0006\u0010X\u001a\u00020\u0007\u001a\u0012\u0010H\u001a\u00020\u0007*\u00020]2\u0006\u0010X\u001a\u00020\u0007\u001a\u001a\u0010H\u001a\u00020\u0007*\u00020\u00012\u0006\u0010L\u001a\u00020\u00012\u0006\u0010X\u001a\u00020\u0007\u001a\u000e\u0010^\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0007\"\u0011\u0010#\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b$\u0010%\"\u0015\u0010&\u001a\u00020\u0006*\u00020'8F\u00a2\u0006\u0006\u001a\u0004\b(\u0010)\"\u0015\u0010;\u001a\u00020\b*\u00020\b8F\u00a2\u0006\u0006\u001a\u0004\b<\u0010=\"\u0015\u0010O\u001a\u00020\u0006*\u00020I8F\u00a2\u0006\u0006\u001a\u0004\bP\u0010Q\u00a8\u0006_"}, d2={"component1", "", "Lnet/minecraft/util/Vec3i;", "component2", "component3", "", "Lnet/minecraft/util/Vec3;", "", "Ljavax/vecmath/Vector2f;", "Lnet/minecraft/entity/Entity;", "Lnet/minecraft/client/gui/ScaledResolution;", "plus", "vec", "minus", "times", "number", "div", "unaryMinus", "manhattanDistance", "another", "copy", "x", "y", "z", "Lnet/minecraft/util/BlockPos;", "Lnet/minecraft/util/BlockPos$MutableBlockPos;", "immutableCopy", "mutableCopy", "offset", "direction", "Lnet/minecraft/util/EnumFacing;", "value", "withY", "useCurrentY", "", "Vec3_ZERO", "getVec3_ZERO", "()Lnet/minecraft/util/Vec3;", "renderPos", "Lnet/minecraft/client/renderer/entity/RenderManager;", "getRenderPos", "(Lnet/minecraft/client/renderer/entity/RenderManager;)Lnet/minecraft/util/Vec3;", "toFloatArray", "", "toDoubleArray", "", "ceilInt", "floorInt", "toRadians", "toRadiansD", "toDegrees", "toDegreesD", "withGCD", "safeDiv", "b", "safeDivI", "safeDivD", "toRadiansF", "toDegreesF", "abs", "getAbs", "(Ljavax/vecmath/Vector2f;)Ljavax/vecmath/Vector2f;", "iterator", "Lnet/ccbluex/avocado/utils/extensions/RangeIterator;", "Lkotlin/ranges/ClosedFloatingPointRange;", "step", "random", "shuffled", "", "T", "", "shuffle", "lerpWith", "Lnet/minecraft/util/AxisAlignedBB;", "point", "kotlin.jvm.PlatformType", "other", "(Lnet/minecraft/util/AxisAlignedBB;Lnet/minecraft/util/Vec3;)Lnet/minecraft/util/AxisAlignedBB;", "(Lnet/minecraft/util/AxisAlignedBB;Lnet/minecraft/util/BlockPos;)Lnet/minecraft/util/AxisAlignedBB;", "center", "getCenter", "(Lnet/minecraft/util/AxisAlignedBB;)Lnet/minecraft/util/Vec3;", "getPointSequence", "Lkotlin/sequences/Sequence;", "Lnet/minecraft/block/Block;", "tickDelta", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "", "t", "Lnet/ccbluex/avocado/config/IntRangeValue;", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "Lnet/ccbluex/avocado/config/IntValue;", "Lnet/ccbluex/avocado/config/FloatValue;", "Lkotlin/ranges/IntRange;", "decimalPlaces", "Avocado"})
@SourceDebugExtension(value={"SMAP\nMathExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MathExtensions.kt\nnet/ccbluex/avocado/utils/extensions/MathExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,249:1\n1#2:250\n*E\n"})
public final class MathExtensionsKt {
    public static final int component1(@NotNull Vec3i $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        return $this$component1.getX();
    }

    public static final int component2(@NotNull Vec3i $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        return $this$component2.getY();
    }

    public static final int component3(@NotNull Vec3i $this$component3) {
        Intrinsics.checkNotNullParameter($this$component3, "<this>");
        return $this$component3.getZ();
    }

    public static final double component1(@NotNull Vec3 $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        return $this$component1.xCoord;
    }

    public static final double component2(@NotNull Vec3 $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        return $this$component2.yCoord;
    }

    public static final double component3(@NotNull Vec3 $this$component3) {
        Intrinsics.checkNotNullParameter($this$component3, "<this>");
        return $this$component3.zCoord;
    }

    public static final float component1(@NotNull Vector2f $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        return $this$component1.x;
    }

    public static final float component2(@NotNull Vector2f $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        return $this$component2.y;
    }

    public static final double component1(@NotNull Entity $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        return $this$component1.posX;
    }

    public static final double component2(@NotNull Entity $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        return $this$component2.posY;
    }

    public static final double component3(@NotNull Entity $this$component3) {
        Intrinsics.checkNotNullParameter($this$component3, "<this>");
        return $this$component3.posZ;
    }

    public static final int component1(@NotNull ScaledResolution $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        return $this$component1.getScaledWidth();
    }

    public static final int component2(@NotNull ScaledResolution $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        return $this$component2.getScaledHeight();
    }

    @NotNull
    public static final Vec3 plus(@NotNull Vec3 $this$plus, @NotNull Vec3 vec) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(vec, "vec");
        Vec3 vec3 = $this$plus.add(vec);
        Intrinsics.checkNotNullExpressionValue(vec3, "add(...)");
        return vec3;
    }

    @NotNull
    public static final Vec3 minus(@NotNull Vec3 $this$minus, @NotNull Vec3 vec) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(vec, "vec");
        Vec3 vec3 = $this$minus.subtract(vec);
        Intrinsics.checkNotNullExpressionValue(vec3, "subtract(...)");
        return vec3;
    }

    @NotNull
    public static final Vec3 times(@NotNull Vec3 $this$times, double number) {
        Intrinsics.checkNotNullParameter($this$times, "<this>");
        return new Vec3($this$times.xCoord * number, $this$times.yCoord * number, $this$times.zCoord * number);
    }

    @NotNull
    public static final Vec3 div(@NotNull Vec3 $this$div, double number) {
        Intrinsics.checkNotNullParameter($this$div, "<this>");
        return MathExtensionsKt.times($this$div, 1.0 / number);
    }

    @NotNull
    public static final Vec3 unaryMinus(@NotNull Vec3 $this$unaryMinus) {
        Intrinsics.checkNotNullParameter($this$unaryMinus, "<this>");
        return MathExtensionsKt.times($this$unaryMinus, -1.0);
    }

    public static final int manhattanDistance(@NotNull Vec3i $this$manhattanDistance, @NotNull Vec3i another) {
        Intrinsics.checkNotNullParameter($this$manhattanDistance, "<this>");
        Intrinsics.checkNotNullParameter(another, "another");
        return Math.abs($this$manhattanDistance.getX() - another.getX()) + Math.abs($this$manhattanDistance.getY() - another.getY()) + Math.abs($this$manhattanDistance.getZ() - another.getZ());
    }

    @NotNull
    public static final Vec3i copy(@NotNull Vec3i $this$copy, int x, int y, int z) {
        Intrinsics.checkNotNullParameter($this$copy, "<this>");
        return new Vec3i(x, y, z);
    }

    public static /* synthetic */ Vec3i copy$default(Vec3i vec3i, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = vec3i.getX();
        }
        if ((n4 & 2) != 0) {
            n2 = vec3i.getY();
        }
        if ((n4 & 4) != 0) {
            n3 = vec3i.getZ();
        }
        return MathExtensionsKt.copy(vec3i, n, n2, n3);
    }

    @NotNull
    public static final BlockPos copy(@NotNull BlockPos $this$copy, int x, int y, int z) {
        Intrinsics.checkNotNullParameter($this$copy, "<this>");
        return new BlockPos(x, y, z);
    }

    public static /* synthetic */ BlockPos copy$default(BlockPos blockPos, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = blockPos.getX();
        }
        if ((n4 & 2) != 0) {
            n2 = blockPos.getY();
        }
        if ((n4 & 4) != 0) {
            n3 = blockPos.getZ();
        }
        return MathExtensionsKt.copy(blockPos, n, n2, n3);
    }

    @NotNull
    public static final BlockPos.MutableBlockPos copy(@NotNull BlockPos.MutableBlockPos $this$copy, int x, int y, int z) {
        Intrinsics.checkNotNullParameter($this$copy, "<this>");
        return new BlockPos.MutableBlockPos(x, y, z);
    }

    public static /* synthetic */ BlockPos.MutableBlockPos copy$default(BlockPos.MutableBlockPos mutableBlockPos, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = mutableBlockPos.getX();
        }
        if ((n4 & 2) != 0) {
            n2 = mutableBlockPos.getY();
        }
        if ((n4 & 4) != 0) {
            n3 = mutableBlockPos.getZ();
        }
        return MathExtensionsKt.copy(mutableBlockPos, n, n2, n3);
    }

    @NotNull
    public static final Vec3 copy(@NotNull Vec3 $this$copy, double x, double y, double z) {
        Intrinsics.checkNotNullParameter($this$copy, "<this>");
        return new Vec3(x, y, z);
    }

    public static /* synthetic */ Vec3 copy$default(Vec3 vec3, double d2, double d3, double d4, int n, Object object) {
        if ((n & 1) != 0) {
            d2 = vec3.xCoord;
        }
        if ((n & 2) != 0) {
            d3 = vec3.yCoord;
        }
        if ((n & 4) != 0) {
            d4 = vec3.zCoord;
        }
        return MathExtensionsKt.copy(vec3, d2, d3, d4);
    }

    @NotNull
    public static final BlockPos immutableCopy(@NotNull BlockPos $this$immutableCopy) {
        Intrinsics.checkNotNullParameter($this$immutableCopy, "<this>");
        return new BlockPos($this$immutableCopy.getX(), $this$immutableCopy.getY(), $this$immutableCopy.getZ());
    }

    @NotNull
    public static final BlockPos.MutableBlockPos mutableCopy(@NotNull BlockPos $this$mutableCopy) {
        Intrinsics.checkNotNullParameter($this$mutableCopy, "<this>");
        return new BlockPos.MutableBlockPos($this$mutableCopy.getX(), $this$mutableCopy.getY(), $this$mutableCopy.getZ());
    }

    @NotNull
    public static final Vec3 offset(@NotNull Vec3 $this$offset, @NotNull EnumFacing direction, double value) {
        Intrinsics.checkNotNullParameter($this$offset, "<this>");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Vec3i vec3i = direction.getDirectionVec();
        return new Vec3($this$offset.xCoord + value * (double)vec3i.getX(), $this$offset.yCoord + value * (double)vec3i.getY(), $this$offset.zCoord + value * (double)vec3i.getZ());
    }

    @NotNull
    public static final Vec3 withY(@NotNull Vec3 $this$withY, double value, boolean useCurrentY) {
        Intrinsics.checkNotNullParameter($this$withY, "<this>");
        return new Vec3($this$withY.xCoord, (useCurrentY ? $this$withY.yCoord : 0.0) + value, $this$withY.zCoord);
    }

    public static /* synthetic */ Vec3 withY$default(Vec3 vec3, double d2, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return MathExtensionsKt.withY(vec3, d2, bl);
    }

    @NotNull
    public static final Vec3 getVec3_ZERO() {
        return new Vec3(0.0, 0.0, 0.0);
    }

    @NotNull
    public static final Vec3 getRenderPos(@NotNull RenderManager $this$renderPos) {
        Intrinsics.checkNotNullParameter($this$renderPos, "<this>");
        return new Vec3($this$renderPos.renderPosX, $this$renderPos.renderPosY, $this$renderPos.renderPosZ);
    }

    @NotNull
    public static final float[] toFloatArray(@NotNull Vec3 $this$toFloatArray) {
        Intrinsics.checkNotNullParameter($this$toFloatArray, "<this>");
        float[] fArray = new float[]{(float)$this$toFloatArray.xCoord, (float)$this$toFloatArray.yCoord, (float)$this$toFloatArray.zCoord};
        return fArray;
    }

    @NotNull
    public static final double[] toDoubleArray(@NotNull Vec3 $this$toDoubleArray) {
        Intrinsics.checkNotNullParameter($this$toDoubleArray, "<this>");
        double[] dArray = new double[]{$this$toDoubleArray.xCoord, $this$toDoubleArray.yCoord, $this$toDoubleArray.zCoord};
        return dArray;
    }

    public static final int ceilInt(float $this$ceilInt) {
        return MathHelper.ceiling_float_int($this$ceilInt);
    }

    public static final int floorInt(float $this$floorInt) {
        return MathHelper.floor_float($this$floorInt);
    }

    public static final float toRadians(float $this$toRadians) {
        return $this$toRadians * ((float)Math.PI / 180);
    }

    public static final double toRadiansD(float $this$toRadiansD) {
        return MathExtensionsKt.toRadians($this$toRadiansD);
    }

    public static final float toDegrees(float $this$toDegrees) {
        return $this$toDegrees * 57.29578f;
    }

    public static final double toDegreesD(float $this$toDegreesD) {
        return MathExtensionsKt.toDegrees($this$toDegreesD);
    }

    public static final float withGCD(float $this$withGCD) {
        return (float)MathKt.roundToInt($this$withGCD / RotationUtils.getFixedAngleDelta$default(RotationUtils.INSTANCE, 0.0f, 1, null)) * RotationUtils.getFixedAngleDelta$default(RotationUtils.INSTANCE, 0.0f, 1, null);
    }

    public static final float safeDiv(int $this$safeDiv, int b2) {
        return b2 == 0 ? 0.0f : (float)$this$safeDiv / (float)b2;
    }

    public static final int safeDivI(int $this$safeDivI, int b2) {
        return b2 == 0 ? 0 : $this$safeDivI / b2;
    }

    public static final double safeDivD(int $this$safeDivD, double b2) {
        return b2 == 0.0 ? 0.0 : (double)$this$safeDivD / b2;
    }

    public static final float safeDiv(float $this$safeDiv, float b2) {
        return b2 == 0.0f ? 0.0f : $this$safeDiv / b2;
    }

    public static final int ceilInt(double $this$ceilInt) {
        return MathHelper.ceiling_double_int($this$ceilInt);
    }

    public static final int floorInt(double $this$floorInt) {
        return MathHelper.floor_double($this$floorInt);
    }

    public static final double toRadians(double $this$toRadians) {
        return $this$toRadians * 0.017453292;
    }

    public static final float toRadiansF(double $this$toRadiansF) {
        return (float)MathExtensionsKt.toRadians($this$toRadiansF);
    }

    public static final double toDegrees(double $this$toDegrees) {
        return $this$toDegrees * 57.295779513;
    }

    public static final float toDegreesF(double $this$toDegreesF) {
        return (float)MathExtensionsKt.toDegrees($this$toDegreesF);
    }

    public static final double withGCD(double $this$withGCD) {
        return (double)MathKt.roundToInt($this$withGCD / (double)RotationUtils.getFixedAngleDelta$default(RotationUtils.INSTANCE, 0.0f, 1, null)) * (double)RotationUtils.getFixedAngleDelta$default(RotationUtils.INSTANCE, 0.0f, 1, null);
    }

    @NotNull
    public static final Vector2f getAbs(@NotNull Vector2f $this$abs) {
        Intrinsics.checkNotNullParameter($this$abs, "<this>");
        return new Vector2f(Math.abs($this$abs.x), Math.abs($this$abs.y));
    }

    @NotNull
    public static final RangeIterator iterator(@NotNull ClosedFloatingPointRange<Double> $this$iterator) {
        Intrinsics.checkNotNullParameter($this$iterator, "<this>");
        return new RangeIterator($this$iterator, 0.0, 2, null);
    }

    @NotNull
    public static final RangeIterator step(@NotNull ClosedFloatingPointRange<Double> $this$step, double step) {
        Intrinsics.checkNotNullParameter($this$step, "<this>");
        return new RangeIterator($this$step, step);
    }

    public static final float random(@NotNull ClosedFloatingPointRange<Float> $this$random) {
        Intrinsics.checkNotNullParameter($this$random, "<this>");
        float f = ((Number)$this$random.getStart()).floatValue();
        if (!(!Float.isInfinite(f) && !Float.isNaN(f))) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        f = ((Number)$this$random.getEndInclusive()).floatValue();
        if (!(!Float.isInfinite(f) && !Float.isNaN(f))) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        return (float)(((Number)$this$random.getStart()).doubleValue() + (double)(((Number)$this$random.getEndInclusive()).floatValue() - ((Number)$this$random.getStart()).floatValue()) * Math.random());
    }

    @NotNull
    public static final <T> List<T> shuffled(@NotNull Iterable<? extends T> $this$shuffled, boolean shuffle) {
        List<T> list;
        Intrinsics.checkNotNullParameter($this$shuffled, "<this>");
        List<T> $this$shuffled_u24lambda_u240 = list = CollectionsKt.toMutableList($this$shuffled);
        boolean bl = false;
        if (shuffle) {
            Collections.shuffle($this$shuffled_u24lambda_u240);
        }
        return list;
    }

    @NotNull
    public static final Vec3 lerpWith(@NotNull AxisAlignedBB $this$lerpWith, double x, double y, double z) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        return new Vec3($this$lerpWith.minX + ($this$lerpWith.maxX - $this$lerpWith.minX) * x, $this$lerpWith.minY + ($this$lerpWith.maxY - $this$lerpWith.minY) * y, $this$lerpWith.minZ + ($this$lerpWith.maxZ - $this$lerpWith.minZ) * z);
    }

    @NotNull
    public static final Vec3 lerpWith(@NotNull AxisAlignedBB $this$lerpWith, @NotNull Vec3 point) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        Intrinsics.checkNotNullParameter(point, "point");
        return MathExtensionsKt.lerpWith($this$lerpWith, point.xCoord, point.yCoord, point.zCoord);
    }

    @NotNull
    public static final Vec3 lerpWith(@NotNull AxisAlignedBB $this$lerpWith, double value) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        return MathExtensionsKt.lerpWith($this$lerpWith, value, value, value);
    }

    public static final AxisAlignedBB offset(@NotNull AxisAlignedBB $this$offset, @NotNull Vec3 other) {
        Intrinsics.checkNotNullParameter($this$offset, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return $this$offset.offset(other.xCoord, other.yCoord, other.zCoord);
    }

    public static final AxisAlignedBB offset(@NotNull AxisAlignedBB $this$offset, @NotNull BlockPos other) {
        Intrinsics.checkNotNullParameter($this$offset, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return MathExtensionsKt.offset($this$offset, BlockExtensionKt.toVec(other));
    }

    @NotNull
    public static final Vec3 getCenter(@NotNull AxisAlignedBB $this$center) {
        Intrinsics.checkNotNullParameter($this$center, "<this>");
        return MathExtensionsKt.lerpWith($this$center, 0.5);
    }

    @NotNull
    public static final Sequence<Vec3> getPointSequence(@NotNull AxisAlignedBB $this$getPointSequence, double step) {
        Intrinsics.checkNotNullParameter($this$getPointSequence, "<this>");
        if (!(0.0 <= step ? step <= 1.0 : false)) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        return SequencesKt.sequence((Function2)new Function2<SequenceScope<? super Vec3>, Continuation<? super Unit>, Object>($this$getPointSequence, step, null){
            double D$0;
            double D$1;
            double D$2;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ AxisAlignedBB $this_getPointSequence;
            final /* synthetic */ double $step;
            {
                this.$this_getPointSequence = $receiver;
                this.$step = $step;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                block9: {
                    block8: {
                        var9_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        block0 : switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure(var1_1);
                                $this$sequence = (SequenceScope)this.L$0;
                                x = 0.0;
lbl7:
                                // 2 sources

                                while (x <= 1.0) {
                                    y = 0.0;
lbl9:
                                    // 2 sources

                                    while (y <= 1.0) {
                                        z = 0.0;
lbl11:
                                        // 2 sources

                                        while (z <= 1.0) {
                                            this.L$0 = $this$sequence;
                                            this.D$0 = x;
                                            this.D$1 = y;
                                            this.D$2 = z;
                                            this.label = 1;
                                            v0 = $this$sequence.yield(MathExtensionsKt.lerpWith(this.$this_getPointSequence, x, y, z), this);
                                            if (v0 == var9_2) {
                                                return var9_2;
                                            }
                                            ** GOTO lbl31
                                        }
                                        break block0;
                                    }
                                    break block8;
                                }
                                break block9;
                            }
                            case 1: {
                                z = this.D$2;
                                y = this.D$1;
                                x = this.D$0;
                                $this$sequence = (SequenceScope)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl31:
                                // 2 sources

                                z += this.$step;
                                ** GOTO lbl11
                            }
                        }
                        y += this.$step;
                        ** GOTO lbl9
                    }
                    x += this.$step;
                    ** GOTO lbl7
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return var3_3;
            }

            public final Object invoke(SequenceScope<? super Vec3> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @NotNull
    public static final Vec3 lerpWith(@NotNull Block $this$lerpWith, double x, double y, double z) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        return new Vec3($this$lerpWith.getBlockBoundsMinX() + ($this$lerpWith.getBlockBoundsMaxX() - $this$lerpWith.getBlockBoundsMinX()) * x, $this$lerpWith.getBlockBoundsMinY() + ($this$lerpWith.getBlockBoundsMaxY() - $this$lerpWith.getBlockBoundsMinY()) * y, $this$lerpWith.getBlockBoundsMinZ() + ($this$lerpWith.getBlockBoundsMaxZ() - $this$lerpWith.getBlockBoundsMinZ()) * z);
    }

    @NotNull
    public static final Vec3 lerpWith(@NotNull Vec3 $this$lerpWith, @NotNull Vec3 other, double tickDelta) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return new Vec3($this$lerpWith.xCoord + (other.xCoord - $this$lerpWith.xCoord) * tickDelta, $this$lerpWith.yCoord + (other.yCoord - $this$lerpWith.yCoord) * tickDelta, $this$lerpWith.zCoord + (other.zCoord - $this$lerpWith.zCoord) * tickDelta);
    }

    @NotNull
    public static final Rotation lerpWith(@NotNull Rotation $this$lerpWith, @NotNull Rotation other, @NotNull Number tickDelta) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(tickDelta, "tickDelta");
        return new Rotation(MathExtensionsKt.lerpWith(RangesKt.rangeTo($this$lerpWith.getYaw(), other.getYaw()), tickDelta), MathExtensionsKt.lerpWith(RangesKt.rangeTo($this$lerpWith.getPitch(), other.getPitch()), tickDelta));
    }

    @NotNull
    public static final Vec3 lerpWith(@NotNull Vec3 $this$lerpWith, @NotNull Vec3 other, float tickDelta) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return MathExtensionsKt.lerpWith($this$lerpWith, other, (double)tickDelta);
    }

    public static final double lerpWith(@NotNull ClosedFloatingPointRange<Double> $this$lerpWith, @NotNull Number t) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        Intrinsics.checkNotNullParameter(t, "t");
        return ((Number)$this$lerpWith.getStart()).doubleValue() + (((Number)$this$lerpWith.getEndInclusive()).doubleValue() - ((Number)$this$lerpWith.getStart()).doubleValue()) * t.doubleValue();
    }

    public static final float lerpWith(@NotNull ClosedFloatingPointRange<Float> $this$lerpWith, @NotNull Number t) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        Intrinsics.checkNotNullParameter(t, "t");
        return ((Number)$this$lerpWith.getStart()).floatValue() + (((Number)$this$lerpWith.getEndInclusive()).floatValue() - ((Number)$this$lerpWith.getStart()).floatValue()) * t.floatValue();
    }

    public static final int lerpWith(@NotNull IntRangeValue $this$lerpWith, float t) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        return MathKt.roundToInt((float)$this$lerpWith.getMinimum() + (float)($this$lerpWith.getMaximum() - $this$lerpWith.getMinimum()) * t);
    }

    public static final float lerpWith(@NotNull FloatRangeValue $this$lerpWith, float t) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        return $this$lerpWith.getMinimum() + ($this$lerpWith.getMaximum() - $this$lerpWith.getMinimum()) * t;
    }

    public static final int lerpWith(@NotNull IntValue $this$lerpWith, float t) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        return MathKt.roundToInt((float)$this$lerpWith.getMinimum() + (float)($this$lerpWith.getMaximum() - $this$lerpWith.getMinimum()) * t);
    }

    public static final float lerpWith(@NotNull FloatValue $this$lerpWith, float t) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        return $this$lerpWith.getMinimum() + ($this$lerpWith.getMaximum() - $this$lerpWith.getMinimum()) * t;
    }

    public static final float lerpWith(@NotNull IntRange $this$lerpWith, float t) {
        Intrinsics.checkNotNullParameter($this$lerpWith, "<this>");
        return (float)$this$lerpWith.getStart().intValue() + (float)($this$lerpWith.getEndInclusive() - $this$lerpWith.getStart()) * t;
    }

    public static final float lerpWith(int $this$lerpWith, int other, float t) {
        return (float)$this$lerpWith + (float)(other - $this$lerpWith) * t;
    }

    public static final int decimalPlaces(float value) {
        int count2 = 0;
        float v = value;
        while (!(v == (float)((int)v))) {
            v *= (float)10;
            ++count2;
        }
        return count2;
    }
}

