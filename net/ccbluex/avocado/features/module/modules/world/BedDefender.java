/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.attack.CPSCounter;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u00102\u001a\u000203H\u0016J\u0016\u0010:\u001a\u0002032\f\u0010;\u001a\b\u0012\u0004\u0012\u00020,0<H\u0002J \u0010=\u001a\u0002032\u0006\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0002J(\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020,2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020,H\u0002J\u0010\u0010I\u001a\u0002032\u0006\u0010D\u001a\u00020EH\u0002J\u001a\u0010J\u001a\u0004\u0018\u00010K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u000f\u001a\u0004\b\u001f\u0010\rR\u001b\u0010!\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\t\u001a\u0004\b\"\u0010\u0007R\u001b\u0010$\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u000f\u001a\u0004\b%\u0010\rR\u001b\u0010'\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\u000f\u001a\u0004\b(\u0010\rR\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010,X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u00104\u001a\u000203\u00a2\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106R\u0013\u00108\u001a\u000203\u00a2\u0006\n\n\u0002\u00107\u001a\u0004\b9\u00106\u00a8\u0006P"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/BedDefender;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "autoBlock", "", "getAutoBlock", "()Ljava/lang/String;", "autoBlock$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "swing", "", "getSwing", "()Z", "swing$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "placeDelay", "", "getPlaceDelay", "()I", "placeDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "raycastMode", "getRaycastMode", "raycastMode$delegate", "scannerMode", "getScannerMode", "scannerMode$delegate", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "onSneakOnly", "getOnSneakOnly", "onSneakOnly$delegate", "autoSneak", "getAutoSneak", "autoSneak$delegate", "trackCPS", "getTrackCPS", "trackCPS$delegate", "mark", "getMark", "mark$delegate", "defenceBlocks", "", "Lnet/minecraft/util/BlockPos;", "bedTopPositions", "bedBottomPositions", "timerCounter", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "blockPosition", "onDisable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "addDefenceBlocks", "bedPositions", "", "placeBlock", "blockPos", "side", "Lnet/minecraft/util/EnumFacing;", "hitVec", "Lnet/minecraft/util/Vec3;", "tryToPlaceBlock", "stack", "Lnet/minecraft/item/ItemStack;", "clickPos", "isPlaceablePos", "pos", "switchBlockNextTickIfPossible", "performBlockRaytrace", "Lnet/minecraft/util/MovingObjectPosition;", "rotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "maxReach", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBedDefender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BedDefender.kt\nnet/ccbluex/avocado/features/module/modules/world/BedDefender\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,293:1\n1755#2,3:294\n2341#2,14:297\n22#3,7:311\n22#3,7:318\n*S KotlinDebug\n*F\n+ 1 BedDefender.kt\nnet/ccbluex/avocado/features/module/modules/world/BedDefender\n*L\n257#1:294,3\n123#1:297,14\n82#1:311,7\n154#1:318,7\n*E\n"})
public final class BedDefender
extends Module {
    @NotNull
    public static final BedDefender INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue autoBlock$delegate;
    @NotNull
    private static final BoolValue swing$delegate;
    @NotNull
    private static final IntValue placeDelay$delegate;
    @NotNull
    private static final ListValue raycastMode$delegate;
    @NotNull
    private static final ListValue scannerMode$delegate;
    @NotNull
    private static final RotationSettings options;
    @NotNull
    private static final BoolValue onSneakOnly$delegate;
    @NotNull
    private static final ListValue autoSneak$delegate;
    @NotNull
    private static final BoolValue trackCPS$delegate;
    @NotNull
    private static final BoolValue mark$delegate;
    @NotNull
    private static final List<BlockPos> defenceBlocks;
    @NotNull
    private static final List<BlockPos> bedTopPositions;
    @NotNull
    private static final List<BlockPos> bedBottomPositions;
    @NotNull
    private static final MSTimer timerCounter;
    @Nullable
    private static BlockPos blockPosition;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onRender3D;

    private BedDefender() {
        super("BedDefender", Category.WORLD, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getAutoBlock() {
        return (String)autoBlock$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getSwing() {
        return (Boolean)swing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final int getPlaceDelay() {
        return ((Number)placeDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final String getRaycastMode() {
        return (String)raycastMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final String getScannerMode() {
        return (String)scannerMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final boolean getOnSneakOnly() {
        return (Boolean)onSneakOnly$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final String getAutoSneak() {
        return (String)autoSneak$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    private final boolean getTrackCPS() {
        return (Boolean)trackCPS$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getMark() {
        return (Boolean)mark$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    @Override
    public void onDisable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!GameSettings.isKeyDown(this.getMc().gameSettings.keyBindSneak)) {
            this.getMc().gameSettings.keyBindSneak.pressed = false;
            if (player.isSneaking()) {
                player.setSneaking(false);
            }
        }
        blockPosition = null;
        defenceBlocks.clear();
        bedTopPositions.clear();
        bedBottomPositions.clear();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private final void addDefenceBlocks(List<? extends BlockPos> bedPositions) {
        for (BlockPos blockPos : bedPositions) {
            BlockPos[] blockPosArray = new BlockPos[]{blockPos.up(), blockPos.north(), blockPos.south(), blockPos.east(), blockPos.west()};
            List<BlockPos> surroundingPositions = CollectionsKt.listOf(blockPosArray);
            for (BlockPos pos : surroundingPositions) {
                if (bedTopPositions.contains(pos) || bedBottomPositions.contains(pos) || !this.getMc().theWorld.isAirBlock(pos)) continue;
                Intrinsics.checkNotNull(pos);
                defenceBlocks.add(pos);
            }
        }
    }

    private final void placeBlock(BlockPos blockPos, EnumFacing side, Vec3 hitVec) {
        ItemStack stack;
        block10: {
            EntityPlayerSP player;
            block9: {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return;
                }
                player = entityPlayerSP;
                ItemStack itemStack = ItemUtilsKt.inventorySlot(player, SilentHotbar.INSTANCE.getCurrentSlot() + 36).getStack();
                if (itemStack == null) {
                    return;
                }
                stack = itemStack;
                if (!(stack.getItem() instanceof ItemBlock)) break block9;
                Item item = stack.getItem();
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                if (((ItemBlock)item).getBlock() instanceof BlockBush) break block9;
                Set<Block> set = InventoryUtils.INSTANCE.getBLOCK_BLACKLIST();
                Item item2 = stack.getItem();
                Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                if (!set.contains(((ItemBlock)item2).getBlock()) && stack.stackSize > 0) break block10;
            }
            Integer n = InventoryUtils.INSTANCE.findBlockInHotbar();
            if (n == null) {
                return;
            }
            int blockSlot = n;
            if (!Intrinsics.areEqual(this.getAutoBlock(), "Off")) {
                SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, blockSlot, null, true, Intrinsics.areEqual(this.getAutoBlock(), "Pick"), true, 4, null);
            }
            stack = ItemUtilsKt.inventorySlot(player, blockSlot).getStack();
        }
        this.tryToPlaceBlock(stack, blockPos, side, hitVec);
        if (Intrinsics.areEqual(this.getAutoBlock(), "Switch")) {
            SilentHotbar.INSTANCE.resetSlot(this, true);
        }
        this.switchBlockNextTickIfPossible(stack);
        if (this.getTrackCPS()) {
            CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.RIGHT);
        }
    }

    private final boolean tryToPlaceBlock(ItemStack stack, BlockPos clickPos, EnumFacing side, Vec3 hitVec) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        int prevSize = stack.stackSize;
        boolean clickedSuccessfully = PlayerExtensionKt.onPlayerRightClick(player, clickPos, side, hitVec, stack);
        if (clickedSuccessfully) {
            if (this.getSwing()) {
                player.swingItem();
            } else {
                PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
            }
            if (stack.stackSize <= 0) {
                player.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = null;
            } else if (stack.stackSize != prevSize || this.getMc().playerController.isInCreativeMode()) {
                this.getMc().entityRenderer.itemRenderer.resetEquippedProgress();
            }
            blockPosition = null;
        } else if (PlayerExtensionKt.sendUseItem(player, stack)) {
            this.getMc().entityRenderer.itemRenderer.resetEquippedProgress2();
        }
        return clickedSuccessfully;
    }

    private final boolean isPlaceablePos(BlockPos pos) {
        boolean bl;
        block9: {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return false;
            }
            EntityPlayerSP player = entityPlayerSP;
            WorldClient worldClient = this.getMc().theWorld;
            if (worldClient == null) {
                return false;
            }
            WorldClient world = worldClient;
            String string = this.getRaycastMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            String string2 = string;
            if (Intrinsics.areEqual(string2, "normal")) {
                Vec3 eyesPos = PlayerExtensionKt.getEyes(player);
                MovingObjectPosition movingObjectPosition = world.rayTraceBlocks(eyesPos, BlockExtensionKt.getCenter(pos), false, true, false);
                bl = movingObjectPosition != null && Intrinsics.areEqual(movingObjectPosition.getBlockPos(), pos);
            } else if (Intrinsics.areEqual(string2, "around")) {
                Iterable $this$any$iv = EntriesMappings.entries$0;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        EnumFacing it = (EnumFacing)element$iv;
                        boolean bl2 = false;
                        BlockPos blockPos = pos.offset(it);
                        Intrinsics.checkNotNullExpressionValue(blockPos, "offset(...)");
                        if (!(!BlockUtils.isBlockBBValid$default(BlockUtils.INSTANCE, blockPos, null, false, false, 14, null))) continue;
                        bl = true;
                        break block9;
                    }
                    bl = false;
                }
            } else {
                bl = true;
            }
        }
        return bl;
    }

    private final void switchBlockNextTickIfPossible(ItemStack stack) {
        String[] stringArray = new String[]{"Off", "Switch"};
        if (ArraysKt.contains(stringArray, this.getAutoBlock()) || stack.stackSize > 0) {
            return;
        }
        Integer n = InventoryUtils.INSTANCE.findBlockInHotbar();
        if (n == null) {
            return;
        }
        int switchSlot = n;
        TickedActions.nextTick$default(TickedActions.INSTANCE, this, 0, false, () -> BedDefender.switchBlockNextTickIfPossible$lambda$6(switchSlot), 3, null);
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

    private static final boolean raycastMode_delegate$lambda$0() {
        return options.getRotationsActive();
    }

    private static final boolean autoSneak_delegate$lambda$1() {
        return !INSTANCE.getOnSneakOnly();
    }

    private static final Unit onUpdate$lambda$3(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = BedDefender.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = BedDefender.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        if (INSTANCE.getOnSneakOnly() && !BedDefender.INSTANCE.getMc().gameSettings.keyBindSneak.isKeyDown()) {
            return Unit.INSTANCE;
        }
        int radius = 4;
        int posX = (int)player.posX;
        int posY = (int)player.posY;
        int posZ = (int)player.posZ;
        bedTopPositions.clear();
        bedBottomPositions.clear();
        defenceBlocks.clear();
        int x = posX - radius;
        int n = posX + radius;
        if (x <= n) {
            while (true) {
                int n2;
                int y;
                if ((y = posY - radius) <= (n2 = posY + radius)) {
                    while (true) {
                        int n3;
                        int z;
                        if ((z = posZ - radius) <= (n3 = posZ + radius)) {
                            while (true) {
                                BlockPos blockPos;
                                Block block;
                                if (Intrinsics.areEqual(block = world.getBlockState(blockPos = new BlockPos(x, y, z)).getBlock(), Blocks.bed)) {
                                    int metadata = block.getMetaFromState(world.getBlockState(blockPos));
                                    boolean bl = metadata >= 8 ? bedTopPositions.add(blockPos) : bedBottomPositions.add(blockPos);
                                }
                                if (z == n3) break;
                                ++z;
                            }
                        }
                        if (y == n2) break;
                        ++y;
                    }
                }
                if (x == n) break;
                ++x;
            }
        }
        INSTANCE.addDefenceBlocks(bedTopPositions);
        INSTANCE.addDefenceBlocks(bedBottomPositions);
        if (!((Collection)defenceBlocks).isEmpty()) {
            BlockPos blockPos;
            BlockPos blockPos2 = player.getPosition();
            if (blockPos2 == null) {
                return Unit.INSTANCE;
            }
            BlockPos playerPos = blockPos2;
            if (Intrinsics.areEqual(INSTANCE.getScannerMode(), "Nearest")) {
                Object v4;
                Iterable $this$minByOrNull$iv = defenceBlocks;
                boolean $i$f$minByOrNull = false;
                Iterator iterator$iv = $this$minByOrNull$iv.iterator();
                if (!iterator$iv.hasNext()) {
                    v4 = null;
                } else {
                    Object minElem$iv = iterator$iv.next();
                    if (!iterator$iv.hasNext()) {
                        v4 = minElem$iv;
                    } else {
                        BlockPos it2 = (BlockPos)minElem$iv;
                        boolean bl = false;
                        double minValue$iv = it2.distanceSq(playerPos);
                        do {
                            Object e$iv = iterator$iv.next();
                            BlockPos it3 = (BlockPos)e$iv;
                            $i$a$-minByOrNull-BedDefender$onUpdate$1$pos$1 = false;
                            double v$iv = it3.distanceSq(playerPos);
                            if (Double.compare(minValue$iv, v$iv) <= 0) continue;
                            minElem$iv = e$iv;
                            minValue$iv = v$iv;
                        } while (iterator$iv.hasNext());
                        v4 = minElem$iv;
                    }
                }
                if ((blockPos = (BlockPos)v4) == null) {
                    return Unit.INSTANCE;
                }
            } else {
                blockPos = (BlockPos)CollectionsKt.random((Collection)defenceBlocks, Random.Default);
            }
            BlockPos pos = blockPos;
            BlockPos blockPos3 = new BlockPos((double)pos.getX(), (double)((float)pos.getY() - player.getEyeHeight()) + 1.5, (double)pos.getZ());
            Rotation rotation = RotationUtils.INSTANCE.toRotation(BlockExtensionKt.getCenter(blockPos3), false, player);
            MovingObjectPosition movingObjectPosition = INSTANCE.performBlockRaytrace(rotation, BedDefender.INSTANCE.getMc().playerController.getBlockReachDistance());
            if (movingObjectPosition == null) {
                return Unit.INSTANCE;
            }
            MovingObjectPosition raytrace = movingObjectPosition;
            if (options.getRotationsActive()) {
                RotationUtils.INSTANCE.setTargetRotation(rotation, options, options.getKeepRotation() ? options.getResetTicks() : 1);
            }
            blockPosition = blockPos3;
            if (timerCounter.hasTimePassed(INSTANCE.getPlaceDelay())) {
                if (!INSTANCE.isPlaceablePos(blockPos3)) {
                    return Unit.INSTANCE;
                }
                String string = INSTANCE.getAutoSneak().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string2 = string;
                if (Intrinsics.areEqual(string2, "normal")) {
                    BedDefender.INSTANCE.getMc().gameSettings.keyBindSneak.pressed = false;
                } else if (Intrinsics.areEqual(string2, "packet")) {
                    PacketUtils.sendPacket$default(new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.START_SNEAKING), false, 2, null);
                }
                EnumFacing enumFacing = raytrace.sideHit;
                Intrinsics.checkNotNullExpressionValue(enumFacing, "sideHit");
                Vec3 vec3 = raytrace.hitVec;
                Intrinsics.checkNotNullExpressionValue(vec3, "hitVec");
                INSTANCE.placeBlock(blockPos3, enumFacing, vec3);
                timerCounter.reset();
            } else {
                String string = INSTANCE.getAutoSneak().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string3 = string;
                if (Intrinsics.areEqual(string3, "normal")) {
                    BedDefender.INSTANCE.getMc().gameSettings.keyBindSneak.pressed = true;
                } else if (Intrinsics.areEqual(string3, "packet")) {
                    PacketUtils.sendPacket$default(new C0BPacketEntityAction(player, C0BPacketEntityAction.Action.STOP_SNEAKING), false, 2, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$4(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (INSTANCE.getMark() && blockPosition != null) {
            BlockPos blockPos = blockPosition;
            Intrinsics.checkNotNull(blockPos);
            int n = blockPos.getX();
            BlockPos blockPos2 = blockPosition;
            Intrinsics.checkNotNull(blockPos2);
            int n2 = blockPos2.getY() + 1;
            BlockPos blockPos3 = blockPosition;
            Intrinsics.checkNotNull(blockPos3);
            BlockPos blockPos4 = new BlockPos(n, n2, blockPos3.getZ());
            RenderUtils.INSTANCE.drawBlockBox(blockPos4, new Color(68, 117, 255, 100), false);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private static final void switchBlockNextTickIfPossible$lambda$6(int $switchSlot) {
        if (!Intrinsics.areEqual(INSTANCE.getAutoBlock(), "Off")) {
            SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, $switchSlot, null, true, Intrinsics.areEqual(INSTANCE.getAutoBlock(), "Pick"), true, 4, null);
        }
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BedDefender.class, "autoBlock", "getAutoBlock()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BedDefender.class, "swing", "getSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(BedDefender.class, "placeDelay", "getPlaceDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(BedDefender.class, "raycastMode", "getRaycastMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BedDefender.class, "scannerMode", "getScannerMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BedDefender.class, "onSneakOnly", "getOnSneakOnly()Z", 0)), Reflection.property1(new PropertyReference1Impl(BedDefender.class, "autoSneak", "getAutoSneak()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BedDefender.class, "trackCPS", "getTrackCPS()Z", 0)), Reflection.property1(new PropertyReference1Impl(BedDefender.class, "mark", "getMark()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new BedDefender();
        object = new String[]{"Off", "Pick", "Spoof", "Switch"};
        autoBlock$delegate = Configurable.choices$default(INSTANCE, "AutoBlock", (String[])object, "Spoof", null, 8, null);
        swing$delegate = Configurable.boolean$default(INSTANCE, "Swing", true, null, 4, null);
        placeDelay$delegate = Configurable.int$default(INSTANCE, "PlaceDelay", 500, new IntRange(0, 1000), null, null, 24, null);
        object = new String[]{"None", "Normal", "Around"};
        raycastMode$delegate = INSTANCE.choices("Raycast", (String[])object, "Normal", BedDefender::raycastMode_delegate$lambda$0);
        object = new String[]{"Nearest", "Random"};
        scannerMode$delegate = Configurable.choices$default(INSTANCE, "Scanner", (String[])object, "Nearest", null, 8, null);
        options = new RotationSettings(INSTANCE, null, null, 6, null);
        onSneakOnly$delegate = Configurable.boolean$default(INSTANCE, "OnSneakOnly", true, null, 4, null);
        object = new String[]{"Off", "Normal", "Packet"};
        autoSneak$delegate = INSTANCE.choices("AutoSneak", (String[])object, "Off", BedDefender::autoSneak_delegate$lambda$1);
        trackCPS$delegate = Configurable.boolean$default(INSTANCE, "TrackCPS", false, null, 4, null);
        mark$delegate = Configurable.boolean$default(INSTANCE, "Mark", false, null, 4, null);
        defenceBlocks = new ArrayList();
        bedTopPositions = new ArrayList();
        bedBottomPositions = new ArrayList();
        timerCounter = new MSTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = BedDefender::onUpdate$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = BedDefender::onRender3D$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class EntriesMappings {
        public static final /* synthetic */ EnumEntries<EnumFacing> entries$0;

        static {
            entries$0 = EnumEntriesKt.enumEntries((Enum[])EnumFacing.values());
        }
    }
}

