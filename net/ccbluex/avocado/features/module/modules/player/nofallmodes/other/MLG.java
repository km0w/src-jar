/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes.other;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.features.module.modules.combat.Backtrack;
import net.ccbluex.avocado.features.module.modules.player.NoFall;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.NoFallMode;
import net.ccbluex.avocado.features.module.modules.player.nofallmodes.other.MLG;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.rotation.VecRotation;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0012\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002JC\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00112\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001dH\u0082\bJ7\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001dH\u0082\bJ\u0010\u0010 \u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001a\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%H\u0002J\u0019\u0010&\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010'\u001a\u00020\u0011H\u0002\u00a2\u0006\u0002\u0010(R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u00a8\u0006)"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/MLG;", "Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "<init>", "()V", "mlgSlot", "", "getMlgSlot", "()Ljava/lang/Integer;", "currRotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "getCurrRotation", "()Lnet/ccbluex/avocado/utils/rotation/Rotation;", "onRotationUpdate", "", "onTick", "reset", "complete", "", "placeBlock", "blockPos", "Lnet/minecraft/util/BlockPos;", "side", "Lnet/minecraft/util/EnumFacing;", "hitVec", "Lnet/minecraft/util/Vec3;", "stack", "Lnet/minecraft/item/ItemStack;", "finalStage", "onSuccess", "Lkotlin/Function0;", "tryToPlaceBlock", "clickPos", "switchBlockNextTickIfPossible", "performBlockRaytrace", "Lnet/minecraft/util/MovingObjectPosition;", "rotation", "maxReach", "", "findMlgSlot", "onlyBucket", "(Z)Ljava/lang/Integer;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nMLG.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MLG.kt\nnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/MLG\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MLG.kt\nnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/MLG$placeBlock$1\n*L\n1#1,334:1\n255#1,35:336\n265#1,25:371\n247#1,34:396\n282#1,8:431\n257#1,4:439\n1#2:335\n253#3:430\n*S KotlinDebug\n*F\n+ 1 MLG.kt\nnet/ccbluex/avocado/features/module/modules/player/nofallmodes/other/MLG\n*L\n169#1:336,35\n255#1:371,25\n222#1:396,34\n222#1:431,8\n222#1:439,4\n222#1:430\n*E\n"})
public final class MLG
extends NoFallMode {
    @NotNull
    public static final MLG INSTANCE = new MLG();

    private MLG() {
        super("MLG");
    }

    private final Integer getMlgSlot() {
        return MLG.findMlgSlot$default(this, false, 1, null);
    }

    private final Rotation getCurrRotation() {
        Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation == null) {
            rotation = RotationUtils.INSTANCE.getServerRotation();
        }
        return rotation;
    }

    @Override
    public void onRotationUpdate() {
        block14: {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return;
            }
            EntityPlayerSP player = entityPlayerSP;
            Vec3 vec3 = NoFall.INSTANCE.getRetrievingPos();
            if (vec3 != null) {
                Vec3 it = vec3;
                boolean bl = false;
                ItemStack itemStack = ItemUtilsKt.hotBarSlot(player, SilentHotbar.INSTANCE.getCurrentSlot()).getStack();
                if (!Intrinsics.areEqual(itemStack != null ? itemStack.getItem() : null, Items.bucket)) {
                    NoFall.INSTANCE.setRetrievingPos(null);
                } else {
                    RotationUtils.INSTANCE.setTargetRotation(RotationUtils.toRotation$default(RotationUtils.INSTANCE, it, false, null, 6, null), NoFall.INSTANCE.getOptions(), NoFall.INSTANCE.getOptions().getKeepRotation() ? NoFall.INSTANCE.getOptions().getResetTicks() : 1);
                }
            }
            Integer n = this.getMlgSlot();
            if (n == null) {
                return;
            }
            n.intValue();
            NoFall.INSTANCE.setCurrentMlgBlock(null);
            float reach = this.getMc().playerController.getBlockReachDistance();
            if (!(player.fallDistance >= NoFall.INSTANCE.getMinFallDistance())) break block14;
            SimulatedPlayer sim = SimulatedPlayer.Companion.fromClientPlayer(RotationUtils.INSTANCE.getModifiedInput());
            boolean bl = false;
            sim.setRotationYaw(INSTANCE.getCurrRotation().getYaw());
            BlockPos suitablePos = null;
            for (int i2 = 1; i2 < 41; ++i2) {
                sim.tick();
                BlockPos pos = new BlockPos(sim.getPos()).down();
                if (!(sim.getFallDistance() == 0.0f)) continue;
                Vec3i bestOffset = null;
                double minDistance = Double.MAX_VALUE;
                for (int x = -1; x < 2; ++x) {
                    for (int z = -1; z < 2; ++z) {
                        double distance;
                        boolean bl2;
                        Vec3i offset = new Vec3i(x, 0, z);
                        BlockPos neighbor = pos.add(offset);
                        Intrinsics.checkNotNull(neighbor);
                        Vec3 center = BlockExtensionKt.getCenter(neighbor);
                        MovingObjectPosition raytrace = Backtrack.INSTANCE.runWithSimulatedPosition(player, sim.getPos(), () -> MLG.onRotationUpdate$lambda$4$lambda$1(center, reach));
                        if (raytrace != null) {
                            MovingObjectPosition it;
                            boolean bl3 = false;
                            bl2 = Intrinsics.areEqual(it.getBlockPos(), neighbor) && it.sideHit == EnumFacing.UP;
                        } else {
                            bl2 = false;
                        }
                        if (!bl2 || !((distance = new BlockPos(sim.getPos()).distanceSq(neighbor)) <= minDistance)) continue;
                        minDistance = distance;
                        bestOffset = offset;
                    }
                }
                if (bestOffset != null) {
                    BlockPos blockPos;
                    Vec3i it;
                    boolean bl4 = false;
                    suitablePos = pos.add(it);
                    Object object = suitablePos;
                    if (Intrinsics.areEqual(object != null && (object = BlockExtensionKt.getState((BlockPos)object)) != null ? object.getBlock() : null, Blocks.web) || Intrinsics.areEqual((blockPos = suitablePos) != null && (blockPos = blockPos.up()) != null ? BlockExtensionKt.getBlock(blockPos) : null, Blocks.water)) {
                        return;
                    }
                }
                if (suitablePos != null) break;
            }
            BlockPos blockPos = suitablePos;
            if (blockPos != null) {
                BlockPos blockPos2;
                BlockPos it = blockPos2 = blockPos;
                boolean bl5 = false;
                NoFall.INSTANCE.setCurrentMlgBlock(it);
                BlockPos pos = blockPos2;
                boolean bl6 = false;
                double inc = 0.2 * (double)Math.min(player.fallDistance / 30.0f, 1.0f);
                VecRotation vecRotation = RotationUtils.faceBlock$default(RotationUtils.INSTANCE, pos, false, true, RangesKt.rangeTo(0.3 + inc, 0.701 - inc), 2, null);
                if (vecRotation != null) {
                    VecRotation $this$onRotationUpdate_u24lambda_u247_u24lambda_u246 = vecRotation;
                    boolean bl7 = false;
                    RotationUtils.INSTANCE.setTargetRotation($this$onRotationUpdate_u24lambda_u247_u24lambda_u246.getRotation(), NoFall.INSTANCE.getOptions(), NoFall.INSTANCE.getOptions().getKeepRotation() ? NoFall.INSTANCE.getOptions().getResetTicks() : 1);
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onTick() {
        block30: {
            boolean wasWaterBucket;
            Integer stack;
            float reach;
            BlockPos target;
            EntityPlayerSP player;
            block29: {
                Integer n;
                block28: {
                    block27: {
                        ItemStack itemStack;
                        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                        if (entityPlayerSP == null) {
                            return;
                        }
                        player = entityPlayerSP;
                        BlockPos blockPos = NoFall.INSTANCE.getCurrentMlgBlock();
                        if (blockPos == null) {
                            MLG $this$onTick_u24lambda_u248 = this;
                            boolean bl = false;
                            if (NoFall.INSTANCE.getRetrievingPos() == null) {
                                SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, $this$onTick_u24lambda_u248, false, 2, null);
                            }
                            return;
                        }
                        target = blockPos;
                        reach = this.getMc().playerController.getBlockReachDistance();
                        n = this.getMlgSlot();
                        if (n == null) break block27;
                        int it = ((Number)n).intValue();
                        boolean bl = false;
                        if (NoFall.INSTANCE.getRetrievingPos() != null) {
                            itemStack = null;
                        } else {
                            SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, it, null, false, Intrinsics.areEqual(NoFall.INSTANCE.getAutoMLG(), "Pick"), true, 12, null);
                            itemStack = ItemUtilsKt.hotBarSlot(player, it).getStack();
                        }
                        n = itemStack;
                        if (itemStack != null) break block28;
                    }
                    return;
                }
                stack = n;
                Item item = ((ItemStack)((Object)stack)).getItem();
                if (item == null) {
                    return;
                }
                Item item2 = item;
                wasWaterBucket = Intrinsics.areEqual(item2, Items.water_bucket);
                if (wasWaterBucket) break block29;
                ItemBlock itemBlock = item2 instanceof ItemBlock ? (ItemBlock)item2 : null;
                if (!Intrinsics.areEqual(itemBlock != null ? itemBlock.getBlock() : null, Blocks.web)) break block30;
            }
            MovingObjectPosition movingObjectPosition = this.performBlockRaytrace(this.getCurrRotation(), reach);
            if (movingObjectPosition != null) {
                MovingObjectPosition it = movingObjectPosition;
                boolean bl = false;
                if (Intrinsics.areEqual(it.getBlockPos(), target) && it.sideHit == EnumFacing.UP) {
                    void this_$iv;
                    MLG mLG = INSTANCE;
                    BlockPos blockPos = it.getBlockPos();
                    Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
                    BlockPos blockPos2 = blockPos;
                    EnumFacing enumFacing = it.sideHit;
                    Intrinsics.checkNotNullExpressionValue(enumFacing, "sideHit");
                    EnumFacing enumFacing2 = enumFacing;
                    Vec3 vec3 = it.hitVec;
                    Intrinsics.checkNotNullExpressionValue(vec3, "hitVec");
                    Vec3 vec32 = vec3;
                    boolean finalStage$iv = !wasWaterBucket;
                    boolean $i$f$placeBlock = false;
                    void this_$iv$iv = this_$iv;
                    boolean $i$f$tryToPlaceBlock = false;
                    EntityPlayerSP entityPlayerSP = this_$iv$iv.getMc().thePlayer;
                    if (entityPlayerSP != null) {
                        void hitVec$iv;
                        void side$iv;
                        void blockPos$iv;
                        EntityPlayerSP player$iv$iv = entityPlayerSP;
                        int prevSize$iv$iv = ((ItemStack)((Object)stack)).stackSize;
                        boolean clickedSuccessfully$iv$iv = PlayerExtensionKt.onPlayerRightClick(player$iv$iv, (BlockPos)blockPos$iv, (EnumFacing)side$iv, (Vec3)hitVec$iv, (ItemStack)((Object)stack));
                        if (clickedSuccessfully$iv$iv) {
                            if (NoFall.INSTANCE.getSwing()) {
                                player$iv$iv.swingItem();
                            } else {
                                PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
                            }
                            if (((ItemStack)((Object)stack)).stackSize <= 0) {
                                player$iv$iv.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = null;
                            } else if (((ItemStack)((Object)stack)).stackSize != prevSize$iv$iv || this_$iv$iv.getMc().playerController.isInCreativeMode()) {
                                this_$iv$iv.getMc().entityRenderer.itemRenderer.resetEquippedProgress();
                            }
                            boolean bl2 = false;
                            if (!wasWaterBucket) {
                                NoFall.INSTANCE.setCurrentMlgBlock(null);
                                NoFall.INSTANCE.setRetrievingPos(null);
                            }
                        } else if (PlayerExtensionKt.sendUseItem(player$iv$iv, (ItemStack)((Object)stack))) {
                            this_$iv$iv.getMc().entityRenderer.itemRenderer.resetEquippedProgress2();
                            boolean bl3 = false;
                            if (!wasWaterBucket) {
                                NoFall.INSTANCE.setCurrentMlgBlock(null);
                                NoFall.INSTANCE.setRetrievingPos(null);
                            }
                        }
                    }
                    if (finalStage$iv) {
                        ((MLG)this_$iv).switchBlockNextTickIfPossible((ItemStack)((Object)stack));
                    }
                    if (wasWaterBucket) {
                        Vec3 placePos = MathExtensionsKt.withY(BlockExtensionKt.getCenter(target), 0.5, true);
                        NoFall.INSTANCE.setRetrievingPos(placePos);
                        WaitTickUtils.conditionalSchedule$default(WaitTickUtils.INSTANCE, INSTANCE, NoFall.INSTANCE.getMaxRetrievalWaitingTime(), false, arg_0 -> MLG.onTick$lambda$14$lambda$13(player, target, reach, it, arg_0), 4, null);
                    }
                }
            }
        }
    }

    private final void reset(boolean complete) {
        NoFall.INSTANCE.setCurrentMlgBlock(null);
        if (complete) {
            NoFall.INSTANCE.setRetrievingPos(null);
            SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, this, false, 2, null);
        }
    }

    static /* synthetic */ void reset$default(MLG mLG, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = true;
        }
        mLG.reset(bl);
    }

    private final void placeBlock(BlockPos blockPos, EnumFacing side, Vec3 hitVec, ItemStack stack, boolean finalStage, Function0<Unit> onSuccess) {
        boolean $i$f$placeBlock = false;
        MLG this_$iv = this;
        boolean $i$f$tryToPlaceBlock = false;
        EntityPlayerSP entityPlayerSP = this_$iv.getMc().thePlayer;
        if (entityPlayerSP != null) {
            EntityPlayerSP player$iv = entityPlayerSP;
            int prevSize$iv = stack.stackSize;
            boolean clickedSuccessfully$iv = PlayerExtensionKt.onPlayerRightClick(player$iv, blockPos, side, hitVec, stack);
            if (clickedSuccessfully$iv) {
                if (NoFall.INSTANCE.getSwing()) {
                    player$iv.swingItem();
                } else {
                    PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
                }
                if (stack.stackSize <= 0) {
                    player$iv.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = null;
                } else if (stack.stackSize != prevSize$iv || this_$iv.getMc().playerController.isInCreativeMode()) {
                    this_$iv.getMc().entityRenderer.itemRenderer.resetEquippedProgress();
                }
                onSuccess.invoke();
            } else if (PlayerExtensionKt.sendUseItem(player$iv, stack)) {
                this_$iv.getMc().entityRenderer.itemRenderer.resetEquippedProgress2();
                onSuccess.invoke();
            }
        }
        if (finalStage) {
            this.switchBlockNextTickIfPossible(stack);
        }
    }

    static /* synthetic */ void placeBlock$default(MLG $this, BlockPos blockPos, EnumFacing side, Vec3 hitVec, ItemStack stack, boolean finalStage, Function0 onSuccess, int n, Object object) {
        if ((n & 0x10) != 0) {
            finalStage = true;
        }
        if ((n & 0x20) != 0) {
            onSuccess = placeBlock.1.INSTANCE;
        }
        boolean $i$f$placeBlock = false;
        MLG this_$iv = $this;
        boolean $i$f$tryToPlaceBlock = false;
        EntityPlayerSP entityPlayerSP = this_$iv.getMc().thePlayer;
        if (entityPlayerSP != null) {
            EntityPlayerSP player$iv = entityPlayerSP;
            int prevSize$iv = stack.stackSize;
            boolean clickedSuccessfully$iv = PlayerExtensionKt.onPlayerRightClick(player$iv, blockPos, side, hitVec, stack);
            if (clickedSuccessfully$iv) {
                if (NoFall.INSTANCE.getSwing()) {
                    player$iv.swingItem();
                } else {
                    PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
                }
                if (stack.stackSize <= 0) {
                    player$iv.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = null;
                } else if (stack.stackSize != prevSize$iv || this_$iv.getMc().playerController.isInCreativeMode()) {
                    this_$iv.getMc().entityRenderer.itemRenderer.resetEquippedProgress();
                }
                onSuccess.invoke();
            } else if (PlayerExtensionKt.sendUseItem(player$iv, stack)) {
                this_$iv.getMc().entityRenderer.itemRenderer.resetEquippedProgress2();
                onSuccess.invoke();
            }
        }
        if (finalStage) {
            $this.switchBlockNextTickIfPossible(stack);
        }
    }

    private final boolean tryToPlaceBlock(ItemStack stack, BlockPos clickPos, EnumFacing side, Vec3 hitVec, Function0<Unit> onSuccess) {
        boolean $i$f$tryToPlaceBlock = false;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        int prevSize = stack.stackSize;
        boolean clickedSuccessfully = PlayerExtensionKt.onPlayerRightClick(player, clickPos, side, hitVec, stack);
        if (clickedSuccessfully) {
            if (NoFall.INSTANCE.getSwing()) {
                player.swingItem();
            } else {
                PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
            }
            if (stack.stackSize <= 0) {
                player.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = null;
            } else if (stack.stackSize != prevSize || this.getMc().playerController.isInCreativeMode()) {
                this.getMc().entityRenderer.itemRenderer.resetEquippedProgress();
            }
            onSuccess.invoke();
        } else if (PlayerExtensionKt.sendUseItem(player, stack)) {
            this.getMc().entityRenderer.itemRenderer.resetEquippedProgress2();
            onSuccess.invoke();
        }
        return clickedSuccessfully;
    }

    private final void switchBlockNextTickIfPossible(ItemStack stack) {
        if (Intrinsics.areEqual(NoFall.INSTANCE.getAutoMLG(), "Off") || stack.stackSize > 0) {
            return;
        }
        Integer n = MLG.findMlgSlot$default(this, false, 1, null);
        if (n == null) {
            return;
        }
        int switchSlot = n;
        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, switchSlot, null, false, Intrinsics.areEqual(NoFall.INSTANCE.getAutoMLG(), "Pick"), true, 12, null);
    }

    private final MovingObjectPosition performBlockRaytrace(Rotation rotation, float maxReach) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return null;
        }
        WorldClient world = worldClient;
        Vec3 eyes = PlayerExtensionKt.getEyes(player);
        Vec3 rotationVec = RotationUtils.INSTANCE.getVectorForRotation(rotation);
        Vec3 reach = MathExtensionsKt.plus(eyes, MathExtensionsKt.times(rotationVec, maxReach));
        return world.rayTraceBlocks(eyes, reach, false, true, false);
    }

    private final Integer findMlgSlot(boolean onlyBucket) {
        Item bucket;
        EntityPlayerSP player;
        block7: {
            block6: {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return null;
                }
                player = entityPlayerSP;
                bucket = onlyBucket ? Items.bucket : Items.water_bucket;
                ItemStack itemStack = ItemUtilsKt.hotBarSlot(player, SilentHotbar.INSTANCE.getCurrentSlot()).getStack();
                Item it = itemStack != null ? itemStack.getItem() : null;
                boolean bl = false;
                if (Intrinsics.areEqual(it, bucket)) break block6;
                Block[] blockArray = new Block[]{Blocks.web};
                ItemBlock itemBlock = it instanceof ItemBlock ? (ItemBlock)it : null;
                if (!ArraysKt.contains(blockArray, itemBlock != null ? itemBlock.getBlock() : null)) break block7;
            }
            return SilentHotbar.INSTANCE.getCurrentSlot();
        }
        for (int i2 = 36; i2 < 45; ++i2) {
            Object object = ItemUtilsKt.inventorySlot(player, i2).getStack();
            if (object == null || (object = ((ItemStack)object).getItem()) == null) continue;
            Object item = object;
            if (!Intrinsics.areEqual(item, bucket)) {
                if (onlyBucket) continue;
                Block[] blockArray = new Block[]{Blocks.web};
                ItemBlock itemBlock = item instanceof ItemBlock ? (ItemBlock)item : null;
                if (!ArraysKt.contains(blockArray, itemBlock != null ? itemBlock.getBlock() : null)) continue;
            }
            return i2 - 36;
        }
        return null;
    }

    static /* synthetic */ Integer findMlgSlot$default(MLG mLG, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        return mLG.findMlgSlot(bl);
    }

    private static final MovingObjectPosition onRotationUpdate$lambda$4$lambda$1(Vec3 $center, float $reach) {
        return INSTANCE.performBlockRaytrace(RotationUtils.toRotation$default(RotationUtils.INSTANCE, $center, false, null, 6, null), $reach);
    }

    /*
     * WARNING - void declaration
     */
    private static final Boolean onTick$lambda$14$lambda$13(EntityPlayerSP $player, BlockPos $target, float $reach, MovingObjectPosition $it, int elapsedTicks) {
        ItemStack newStack;
        block20: {
            block19: {
                Block block;
                ItemStack itemStack = ItemUtilsKt.hotBarSlot($player, SilentHotbar.INSTANCE.getCurrentSlot()).getStack();
                if (itemStack == null) {
                    return null;
                }
                newStack = itemStack;
                if (Intrinsics.areEqual(newStack.getItem(), Items.bucket)) {
                    Integer n = INSTANCE.findMlgSlot(true);
                    if (n != null) {
                        int slot = ((Number)n).intValue();
                        boolean bl = false;
                        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, slot, null, false, Intrinsics.areEqual(NoFall.INSTANCE.getAutoMLG(), "Pick"), true, 12, null);
                    } else {
                        MLG $this$onTick_u24lambda_u2414_u24lambda_u2413_u24lambda_u2412 = INSTANCE;
                        boolean bl = false;
                        MLG.reset$default($this$onTick_u24lambda_u2414_u24lambda_u2413_u24lambda_u2412, false, 1, null);
                        return null;
                    }
                }
                IBlockState iBlockState = BlockExtensionKt.getState($target);
                Block block2 = block = iBlockState != null ? iBlockState.getBlock() : null;
                if (block == null) break block19;
                Entity entity = $player;
                AxisAlignedBB axisAlignedBB = block.getSelectedBoundingBox(MLG.INSTANCE.getMc().theWorld, $target);
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getSelectedBoundingBox(...)");
                if (!(PlayerExtensionKt.getDistanceToBox(entity, axisAlignedBB) > (double)$reach)) break block20;
            }
            MLG.reset$default(INSTANCE, false, 1, null);
            return null;
        }
        if ($player.fallDistance == 0.0f) {
            void $this$iv;
            MovingObjectPosition raytrace = INSTANCE.performBlockRaytrace(INSTANCE.getCurrRotation(), $reach);
            if (raytrace == null || !Intrinsics.areEqual(raytrace.getBlockPos(), $target) || raytrace.sideHit != EnumFacing.UP) {
                INSTANCE.reset(elapsedTicks >= NoFall.INSTANCE.getMaxRetrievalWaitingTime());
                return null;
            }
            if (elapsedTicks < NoFall.INSTANCE.getRetrieveDelay()) {
                return false;
            }
            MLG mLG = INSTANCE;
            BlockPos blockPos = $it.getBlockPos();
            Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
            BlockPos $this$onTick_u24lambda_u2414_u24lambda_u2413_u24lambda_u2412 = blockPos;
            EnumFacing enumFacing = $it.sideHit;
            Intrinsics.checkNotNullExpressionValue(enumFacing, "sideHit");
            EnumFacing bl = enumFacing;
            Vec3 vec3 = $it.hitVec;
            Intrinsics.checkNotNullExpressionValue(vec3, "hitVec");
            Vec3 hitVec$iv = vec3;
            boolean finalStage$iv = true;
            boolean $i$f$placeBlock = false;
            void this_$iv$iv = $this$iv;
            boolean $i$f$tryToPlaceBlock = false;
            EntityPlayerSP entityPlayerSP = this_$iv$iv.getMc().thePlayer;
            if (entityPlayerSP != null) {
                void side$iv;
                void blockPos$iv;
                EntityPlayerSP player$iv$iv = entityPlayerSP;
                int prevSize$iv$iv = newStack.stackSize;
                boolean clickedSuccessfully$iv$iv = PlayerExtensionKt.onPlayerRightClick(player$iv$iv, (BlockPos)blockPos$iv, (EnumFacing)side$iv, hitVec$iv, newStack);
                if (clickedSuccessfully$iv$iv) {
                    if (NoFall.INSTANCE.getSwing()) {
                        player$iv$iv.swingItem();
                    } else {
                        PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
                    }
                    if (newStack.stackSize <= 0) {
                        player$iv$iv.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = null;
                    } else if (newStack.stackSize != prevSize$iv$iv || this_$iv$iv.getMc().playerController.isInCreativeMode()) {
                        this_$iv$iv.getMc().entityRenderer.itemRenderer.resetEquippedProgress();
                    }
                    boolean bl2 = false;
                } else if (PlayerExtensionKt.sendUseItem(player$iv$iv, newStack)) {
                    this_$iv$iv.getMc().entityRenderer.itemRenderer.resetEquippedProgress2();
                    boolean bl3 = false;
                }
            }
            ((MLG)$this$iv).switchBlockNextTickIfPossible(newStack);
            MLG.reset$default(INSTANCE, false, 1, null);
            return true;
        }
        return false;
    }
}

