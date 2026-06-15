/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.block;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u001a\n\u0010\u0014\u001a\u00020\u0011*\u00020\u0002\u001a\n\u0010\u0015\u001a\u00020\u000e*\u00020\u0002\u001a0\u0010!\u001a\u00020\"*\u00020\"2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00172\b\b\u0002\u0010&\u001a\u00020\u00172\b\b\u0002\u0010'\u001a\u00020\u0017\u001a\u0018\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020)*\u00020\u00022\u0006\u0010*\u001a\u00020\u0017\u001a\u0018\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020)*\u00020\u00022\u0006\u0010*\u001a\u00020\u0017\u001a\u0018\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020)*\u00020\u00112\u0006\u0010*\u001a\u00020,\u001a\u0018\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020)*\u00020\u00112\u0006\u0010*\u001a\u00020,\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\r\u001a\u00020\u000e*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000f\"\u0015\u0010\u0010\u001a\u00020\u0011*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0016\u001a\u00020\u0017*\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001a\u001a\u00020\u0006*\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u0006*\u00020\u001e8F\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010 \u00a8\u0006-"}, d2={"state", "Lnet/minecraft/block/state/IBlockState;", "Lnet/minecraft/util/BlockPos;", "getState", "(Lnet/minecraft/util/BlockPos;)Lnet/minecraft/block/state/IBlockState;", "block", "Lnet/minecraft/block/Block;", "getBlock", "(Lnet/minecraft/util/BlockPos;)Lnet/minecraft/block/Block;", "material", "Lnet/minecraft/block/material/Material;", "getMaterial", "(Lnet/minecraft/util/BlockPos;)Lnet/minecraft/block/material/Material;", "isReplaceable", "", "(Lnet/minecraft/util/BlockPos;)Z", "center", "Lnet/minecraft/util/Vec3;", "getCenter", "(Lnet/minecraft/util/BlockPos;)Lnet/minecraft/util/Vec3;", "toVec", "canBeClicked", "id", "", "getId", "(Lnet/minecraft/block/Block;)I", "blockById", "getBlockById", "(I)Lnet/minecraft/block/Block;", "blockByName", "", "getBlockByName", "(Ljava/lang/String;)Lnet/minecraft/block/Block;", "set", "Lnet/minecraft/util/BlockPos$MutableBlockPos;", "vec3i", "Lnet/minecraft/util/Vec3i;", "xOffset", "yOffset", "zOffset", "getAllInBoxMutable", "", "radius", "getAllInBox", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBlockExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockExtension.kt\nnet/ccbluex/avocado/utils/block/BlockExtensionKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1755#2,3:103\n*S KotlinDebug\n*F\n+ 1 BlockExtension.kt\nnet/ccbluex/avocado/utils/block/BlockExtensionKt\n*L\n48#1:103,3\n*E\n"})
public final class BlockExtensionKt {
    @Nullable
    public static final IBlockState getState(@NotNull BlockPos $this$state) {
        Intrinsics.checkNotNullParameter($this$state, "<this>");
        WorldClient worldClient = MinecraftInstance.mc.theWorld;
        return worldClient != null ? worldClient.getBlockState($this$state) : null;
    }

    @Nullable
    public static final Block getBlock(@NotNull BlockPos $this$block) {
        Intrinsics.checkNotNullParameter($this$block, "<this>");
        IBlockState iBlockState = BlockExtensionKt.getState($this$block);
        return iBlockState != null ? iBlockState.getBlock() : null;
    }

    @Nullable
    public static final Material getMaterial(@NotNull BlockPos $this$material) {
        Intrinsics.checkNotNullParameter($this$material, "<this>");
        Block block = BlockExtensionKt.getBlock($this$material);
        return block != null ? block.getMaterial() : null;
    }

    public static final boolean isReplaceable(@NotNull BlockPos $this$isReplaceable) {
        Intrinsics.checkNotNullParameter($this$isReplaceable, "<this>");
        Material material = BlockExtensionKt.getMaterial($this$isReplaceable);
        return material != null ? material.isReplaceable() : false;
    }

    @NotNull
    public static final Vec3 getCenter(@NotNull BlockPos $this$center) {
        Intrinsics.checkNotNullParameter($this$center, "<this>");
        return new Vec3((double)$this$center.getX() + 0.5, (double)$this$center.getY() + 0.5, (double)$this$center.getZ() + 0.5);
    }

    @NotNull
    public static final Vec3 toVec(@NotNull BlockPos $this$toVec) {
        Intrinsics.checkNotNullParameter($this$toVec, "<this>");
        return new Vec3($this$toVec);
    }

    public static final boolean canBeClicked(@NotNull BlockPos $this$canBeClicked) {
        boolean bl;
        Intrinsics.checkNotNullParameter($this$canBeClicked, "<this>");
        WorldClient worldClient = MinecraftInstance.mc.theWorld;
        if (worldClient == null) {
            return false;
        }
        WorldClient world = worldClient;
        IBlockState iBlockState = BlockExtensionKt.getState($this$canBeClicked);
        if (iBlockState == null) {
            return false;
        }
        IBlockState state = iBlockState;
        Block block = state.getBlock();
        if (block == null) {
            return false;
        }
        Block block2 = block;
        if (!world.getWorldBorder().contains($this$canBeClicked)) {
            bl = false;
        } else if (!block2.canCollideCheck(state, false)) {
            bl = false;
        } else if (block2.getMaterial().isReplaceable()) {
            bl = false;
        } else if (block2.hasTileEntity()) {
            bl = false;
        } else if (!BlockUtils.INSTANCE.isBlockBBValid($this$canBeClicked, state, true, true)) {
            bl = false;
        } else {
            boolean bl2;
            block16: {
                List list = world.loadedEntityList;
                Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
                Iterable $this$any$iv = list;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl2 = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        Entity it = (Entity)element$iv;
                        boolean bl3 = false;
                        if (!(it instanceof EntityFallingBlock && Intrinsics.areEqual(((EntityFallingBlock)it).getPosition(), $this$canBeClicked))) continue;
                        bl2 = true;
                        break block16;
                    }
                    bl2 = false;
                }
            }
            bl = bl2 ? false : !(block2 instanceof BlockContainer) && !(block2 instanceof BlockWorkbench);
        }
        return bl;
    }

    public static final int getId(@NotNull Block $this$id) {
        Intrinsics.checkNotNullParameter($this$id, "<this>");
        return Block.getIdFromBlock($this$id);
    }

    @NotNull
    public static final Block getBlockById(int $this$blockById) {
        Block block = Block.getBlockById($this$blockById);
        Intrinsics.checkNotNullExpressionValue(block, "getBlockById(...)");
        return block;
    }

    @Nullable
    public static final Block getBlockByName(@NotNull String $this$blockByName) {
        Intrinsics.checkNotNullParameter($this$blockByName, "<this>");
        return Block.getBlockFromName($this$blockByName);
    }

    @NotNull
    public static final BlockPos.MutableBlockPos set(@NotNull BlockPos.MutableBlockPos $this$set, @NotNull Vec3i vec3i, int xOffset, int yOffset, int zOffset) {
        Intrinsics.checkNotNullParameter($this$set, "<this>");
        Intrinsics.checkNotNullParameter(vec3i, "vec3i");
        BlockPos.MutableBlockPos mutableBlockPos = $this$set.set(vec3i.getX() + xOffset, vec3i.getY() + yOffset, vec3i.getZ() + zOffset);
        Intrinsics.checkNotNullExpressionValue(mutableBlockPos, "set(...)");
        return mutableBlockPos;
    }

    public static /* synthetic */ BlockPos.MutableBlockPos set$default(BlockPos.MutableBlockPos mutableBlockPos, Vec3i vec3i, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 2) != 0) {
            n = 0;
        }
        if ((n4 & 4) != 0) {
            n2 = 0;
        }
        if ((n4 & 8) != 0) {
            n3 = 0;
        }
        return BlockExtensionKt.set(mutableBlockPos, vec3i, n, n2, n3);
    }

    @NotNull
    public static final Iterable<BlockPos> getAllInBoxMutable(@NotNull BlockPos $this$getAllInBoxMutable, int radius) {
        Intrinsics.checkNotNullParameter($this$getAllInBoxMutable, "<this>");
        Iterable<BlockPos> iterable = BlockPos.getAllInBoxMutable($this$getAllInBoxMutable.add(-radius, -radius, -radius), $this$getAllInBoxMutable.add(radius, radius, radius));
        Intrinsics.checkNotNullExpressionValue(iterable, "getAllInBoxMutable(...)");
        return iterable;
    }

    @NotNull
    public static final Iterable<BlockPos> getAllInBox(@NotNull BlockPos $this$getAllInBox, int radius) {
        Intrinsics.checkNotNullParameter($this$getAllInBox, "<this>");
        Iterable<BlockPos> iterable = BlockPos.getAllInBox($this$getAllInBox.add(-radius, -radius, -radius), $this$getAllInBox.add(radius, radius, radius));
        Intrinsics.checkNotNullExpressionValue(iterable, "getAllInBox(...)");
        return iterable;
    }

    @NotNull
    public static final Iterable<BlockPos> getAllInBoxMutable(@NotNull Vec3 $this$getAllInBoxMutable, double radius) {
        Intrinsics.checkNotNullParameter($this$getAllInBoxMutable, "<this>");
        BlockPos from = new BlockPos(MathExtensionsKt.floorInt($this$getAllInBoxMutable.xCoord - radius), MathExtensionsKt.floorInt($this$getAllInBoxMutable.yCoord - radius), MathExtensionsKt.floorInt($this$getAllInBoxMutable.zCoord - radius));
        BlockPos to = new BlockPos(MathExtensionsKt.ceilInt($this$getAllInBoxMutable.xCoord + radius), MathExtensionsKt.ceilInt($this$getAllInBoxMutable.yCoord + radius), MathExtensionsKt.ceilInt($this$getAllInBoxMutable.zCoord + radius));
        Iterable<BlockPos> iterable = BlockPos.getAllInBoxMutable(from, to);
        Intrinsics.checkNotNullExpressionValue(iterable, "getAllInBoxMutable(...)");
        return iterable;
    }

    @NotNull
    public static final Iterable<BlockPos> getAllInBox(@NotNull Vec3 $this$getAllInBox, double radius) {
        Intrinsics.checkNotNullParameter($this$getAllInBox, "<this>");
        BlockPos from = new BlockPos(MathExtensionsKt.floorInt($this$getAllInBox.xCoord - radius), MathExtensionsKt.floorInt($this$getAllInBox.yCoord - radius), MathExtensionsKt.floorInt($this$getAllInBox.zCoord - radius));
        BlockPos to = new BlockPos(MathExtensionsKt.ceilInt($this$getAllInBox.xCoord + radius), MathExtensionsKt.ceilInt($this$getAllInBox.yCoord + radius), MathExtensionsKt.ceilInt($this$getAllInBox.zCoord + radius));
        Iterable<BlockPos> iterable = BlockPos.getAllInBox(from, to);
        Intrinsics.checkNotNullExpressionValue(iterable, "getAllInBox(...)");
        return iterable;
    }
}

