/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.modules.misc.NoSlotSet;
import net.ccbluex.avocado.features.module.modules.render.SilentHotbarModule;
import net.ccbluex.avocado.features.module.modules.world.ChestAura;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J+\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,\u00a2\u0006\u0002\u0010.J%\u0010/\u001a\u0004\u0018\u00010(2\u0006\u00100\u001a\u00020(2\u0006\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020-\u00a2\u0006\u0002\u00103J\u0006\u00104\u001a\u00020\u0006J\u0006\u00105\u001a\u00020\u0006J\u0006\u00106\u001a\u00020(J\r\u00107\u001a\u0004\u0018\u00010(\u00a2\u0006\u0002\u00108J\r\u00109\u001a\u0004\u0018\u00010(\u00a2\u0006\u0002\u00108J\u0015\u0010:\u001a\u0004\u0018\u00010(2\u0006\u0010;\u001a\u00020(\u00a2\u0006\u0002\u0010<J\u0019\u0010=\u001a\u0004\u0018\u00010(*\u00020(2\u0006\u0010>\u001a\u00020(\u00a2\u0006\u0002\u0010?J\u0006\u0010@\u001a\u00020(R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001f\u0010!\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\"\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010A\u001a\u00020B\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u0013\u0010F\u001a\u00020B\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bG\u0010DR\u0013\u0010H\u001a\u00020B\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bI\u0010D\u00a8\u0006J"}, d2={"Lnet/ccbluex/avocado/utils/inventory/InventoryUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "value", "", "serverOpenInventory", "getServerOpenInventory", "()Z", "setServerOpenInventory", "(Z)V", "serverOpenContainer", "getServerOpenContainer", "_serverOpenInventory", "lerpedSlot", "", "getLerpedSlot", "()F", "setLerpedSlot", "(F)V", "isFirstInventoryClick", "setFirstInventoryClick", "timeSinceClosedInventory", "", "getTimeSinceClosedInventory", "()J", "setTimeSinceClosedInventory", "(J)V", "CLICK_TIMER", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "getCLICK_TIMER", "()Lnet/ccbluex/avocado/utils/timing/MSTimer;", "BLOCK_BLACKLIST", "", "Lnet/minecraft/block/Block;", "kotlin.jvm.PlatformType", "getBLOCK_BLACKLIST", "()Ljava/util/Set;", "findItemArray", "", "startInclusive", "endInclusive", "items", "", "Lnet/minecraft/item/Item;", "(II[Lnet/minecraft/item/Item;)Ljava/lang/Integer;", "findItem", "start", "end", "item", "(IILnet/minecraft/item/Item;)Ljava/lang/Integer;", "hasSpaceInHotbar", "hasSpaceInInventory", "countSpaceInInventory", "findBlockInHotbar", "()Ljava/lang/Integer;", "findLargestBlockStackInHotbar", "findBlockStackInHotbarGreaterThan", "amount", "(I)Ljava/lang/Integer;", "toHotbarIndex", "stacksSize", "(II)Ljava/lang/Integer;", "blocksAmount", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "onWorld", "getOnWorld", "Avocado"})
@SourceDebugExtension(value={"SMAP\nInventoryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InventoryUtils.kt\nnet/ccbluex/avocado/utils/inventory/InventoryUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,246:1\n12734#2,3:247\n774#3:250\n865#3,2:251\n2341#3,14:253\n774#3:267\n865#3,2:268\n1971#3,14:270\n774#3:284\n865#3,2:285\n2341#3,14:287\n22#4,7:301\n22#4,7:308\n22#4,7:315\n*S KotlinDebug\n*F\n+ 1 InventoryUtils.kt\nnet/ccbluex/avocado/utils/inventory/InventoryUtils\n*L\n108#1:247,3\n114#1:250\n114#1:251,2\n119#1:253,14\n126#1:267\n126#1:268,2\n131#1:270,14\n138#1:284\n138#1:285,2\n143#1:287,14\n172#1:301,7\n229#1:308,7\n237#1:315,7\n*E\n"})
public final class InventoryUtils
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final InventoryUtils INSTANCE;
    private static boolean serverOpenContainer;
    private static boolean _serverOpenInventory;
    private static float lerpedSlot;
    private static boolean isFirstInventoryClick;
    private static long timeSinceClosedInventory;
    @NotNull
    private static final MSTimer CLICK_TIMER;
    @NotNull
    private static final Set<Block> BLOCK_BLACKLIST;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onWorld;

    private InventoryUtils() {
    }

    public final boolean getServerOpenInventory() {
        return _serverOpenInventory;
    }

    public final void setServerOpenInventory(boolean value) {
        if (value != _serverOpenInventory) {
            Object object;
            PacketUtils.sendPacket$default(value ? (Packet)new C16PacketClientStatus(C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT) : (Packet)new C0DPacketCloseWindow((object = this.getMc().thePlayer) != null && (object = ((EntityPlayerSP)object).openContainer) != null ? ((Container)object).windowId : 0), false, 2, null);
            _serverOpenInventory = value;
        }
    }

    public final boolean getServerOpenContainer() {
        return serverOpenContainer;
    }

    public final float getLerpedSlot() {
        return lerpedSlot;
    }

    public final void setLerpedSlot(float f) {
        lerpedSlot = f;
    }

    public final boolean isFirstInventoryClick() {
        return isFirstInventoryClick;
    }

    public final void setFirstInventoryClick(boolean bl) {
        isFirstInventoryClick = bl;
    }

    public final long getTimeSinceClosedInventory() {
        return timeSinceClosedInventory;
    }

    public final void setTimeSinceClosedInventory(long l) {
        timeSinceClosedInventory = l;
    }

    @NotNull
    public final MSTimer getCLICK_TIMER() {
        return CLICK_TIMER;
    }

    @NotNull
    public final Set<Block> getBLOCK_BLACKLIST() {
        return BLOCK_BLACKLIST;
    }

    @Nullable
    public final Integer findItemArray(int startInclusive, int endInclusive, @NotNull Item[] items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int i2 = startInclusive;
        if (i2 <= endInclusive) {
            while (true) {
                ItemStack itemStack = this.getMc().thePlayer.openContainer.getSlot(i2).getStack();
                if (ArraysKt.contains(items, itemStack != null ? itemStack.getItem() : null)) {
                    return i2 - 36;
                }
                if (i2 == endInclusive) break;
                ++i2;
            }
        }
        return null;
    }

    @Nullable
    public final Integer findItem(int start, int end, @NotNull Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i2 = start;
        if (i2 <= end) {
            while (true) {
                ItemStack itemStack = this.getMc().thePlayer.openContainer.getSlot(i2).getStack();
                if (Intrinsics.areEqual(itemStack != null ? itemStack.getItem() : null, item)) {
                    return i2 - (start == 36 && end == 44 ? 36 : 0);
                }
                if (i2 == end) break;
                ++i2;
            }
        }
        return null;
    }

    public final boolean hasSpaceInHotbar() {
        for (int i2 = 36; i2 < 45; ++i2) {
            if (this.getMc().thePlayer.openContainer.getSlot(i2).getStack() != null) continue;
            return true;
        }
        return false;
    }

    public final boolean hasSpaceInInventory() {
        Object object = this.getMc().thePlayer;
        return !(object != null && (object = ((EntityPlayerSP)object).inventory) != null ? ((InventoryPlayer)object).getFirstEmptyStack() == -1 : false);
    }

    /*
     * WARNING - void declaration
     */
    public final int countSpaceInInventory() {
        void var3_3;
        Intrinsics.checkNotNullExpressionValue(this.getMc().thePlayer.inventory.mainInventory, "mainInventory");
        Object[] $this$count$iv = this.getMc().thePlayer.inventory.mainInventory;
        boolean $i$f$count = false;
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            ItemStack it = (ItemStack)element$iv;
            boolean bl = false;
            if (!ItemUtilsKt.isEmpty(it)) continue;
            ++count$iv;
        }
        return (int)var3_3;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Integer findBlockInHotbar() {
        v0 = this.getMc().thePlayer;
        if (v0 == null) {
            return null;
        }
        player = v0;
        inventory = player.openContainer;
        $this$filter$iv = new IntRange(36, 44);
        $i$f$filter = false;
        var6_5 = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            block10: {
                block11: {
                    block9: {
                        it = ((Number)element$iv$iv).intValue();
                        $i$a$-filter-InventoryUtils$findBlockInHotbar$1 = false;
                        if (inventory.getSlot(it).getStack() != null) break block9;
                        v1 = false;
                        break block10;
                    }
                    if (stack.getItem() instanceof ItemBlock) break block11;
                    v1 = false;
                    break block10;
                }
                v2 = stack.getItem();
                Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                block = ((ItemBlock)v2).getBlock();
                if (!(stack.getItem() instanceof ItemBlock) || stack.stackSize <= 0) ** GOTO lbl-1000
                if (!InventoryUtils.BLOCK_BLACKLIST.contains(block) && !(block instanceof BlockBush)) {
                    v1 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v1 = false;
                }
            }
            if (!v1) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        $i$f$minByOrNull = false;
        iterator$iv = $this$minByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v3 = null;
        } else {
            minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v3 = minElem$iv;
            } else {
                it = ((Number)minElem$iv).intValue();
                $i$a$-minByOrNull-InventoryUtils$findBlockInHotbar$2 = false;
                v4 = inventory.getSlot(it).getStack().getItem();
                Intrinsics.checkNotNull(v4, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                minValue$iv = ((ItemBlock)v4).getBlock().isFullCube();
                do {
                    e$iv = iterator$iv.next();
                    it = ((Number)e$iv).intValue();
                    $i$a$-minByOrNull-InventoryUtils$findBlockInHotbar$2 = false;
                    v5 = inventory.getSlot(it).getStack().getItem();
                    Intrinsics.checkNotNull(v5, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                    v$iv = ((ItemBlock)v5).getBlock().isFullCube();
                    if (minValue$iv <= v$iv) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v3 = minElem$iv;
            }
        }
        var3_17 = v3;
        return var3_17 != null ? Integer.valueOf(var3_17 - 36) : null;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Integer findLargestBlockStackInHotbar() {
        v0 = this.getMc().thePlayer;
        if (v0 == null) {
            return null;
        }
        player = v0;
        inventory = player.openContainer;
        $this$filter$iv = new IntRange(36, 44);
        $i$f$filter = false;
        var6_5 = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            block10: {
                block11: {
                    block9: {
                        it = ((Number)element$iv$iv).intValue();
                        $i$a$-filter-InventoryUtils$findLargestBlockStackInHotbar$1 = false;
                        if (inventory.getSlot(it).getStack() != null) break block9;
                        v1 = false;
                        break block10;
                    }
                    if (stack.getItem() instanceof ItemBlock) break block11;
                    v1 = false;
                    break block10;
                }
                v2 = stack.getItem();
                Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                block = ((ItemBlock)v2).getBlock();
                if (!(stack.getItem() instanceof ItemBlock) || stack.stackSize <= 0 || !block.isFullCube()) ** GOTO lbl-1000
                if (!InventoryUtils.BLOCK_BLACKLIST.contains(block) && !(block instanceof BlockBush)) {
                    v1 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v1 = false;
                }
            }
            if (!v1) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        $i$f$maxByOrNull = false;
        iterator$iv = $this$maxByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v3 = null;
        } else {
            maxElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v3 = maxElem$iv;
            } else {
                it = ((Number)maxElem$iv).intValue();
                $i$a$-maxByOrNull-InventoryUtils$findLargestBlockStackInHotbar$2 = false;
                maxValue$iv = inventory.getSlot((int)it).getStack().stackSize;
                do {
                    e$iv = iterator$iv.next();
                    it = ((Number)e$iv).intValue();
                    $i$a$-maxByOrNull-InventoryUtils$findLargestBlockStackInHotbar$2 = false;
                    v$iv = inventory.getSlot((int)it).getStack().stackSize;
                    if (maxValue$iv >= v$iv) continue;
                    maxElem$iv = e$iv;
                    maxValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v3 = maxElem$iv;
            }
        }
        var3_17 = v3;
        return var3_17 != null ? Integer.valueOf(var3_17 - 36) : null;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Integer findBlockStackInHotbarGreaterThan(int amount) {
        v0 = this.getMc().thePlayer;
        if (v0 == null) {
            return null;
        }
        player = v0;
        inventory = player.openContainer;
        $this$filter$iv = new IntRange(36, 44);
        $i$f$filter = false;
        var7_6 = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            block10: {
                block11: {
                    block9: {
                        it = ((Number)element$iv$iv).intValue();
                        $i$a$-filter-InventoryUtils$findBlockStackInHotbarGreaterThan$1 = false;
                        if (inventory.getSlot(it).getStack() != null) break block9;
                        v1 = false;
                        break block10;
                    }
                    if (stack.getItem() instanceof ItemBlock) break block11;
                    v1 = false;
                    break block10;
                }
                v2 = stack.getItem();
                Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                block = ((ItemBlock)v2).getBlock();
                if (!(stack.getItem() instanceof ItemBlock) || stack.stackSize <= amount || !block.isFullCube()) ** GOTO lbl-1000
                if (!InventoryUtils.BLOCK_BLACKLIST.contains(block) && !(block instanceof BlockBush)) {
                    v1 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v1 = false;
                }
            }
            if (!v1) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        $i$f$minByOrNull = false;
        iterator$iv = $this$minByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v3 = null;
        } else {
            minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v3 = minElem$iv;
            } else {
                it = ((Number)minElem$iv).intValue();
                $i$a$-minByOrNull-InventoryUtils$findBlockStackInHotbarGreaterThan$2 = false;
                v4 = inventory.getSlot(it).getStack().getItem();
                Intrinsics.checkNotNull(v4, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                minValue$iv = ((ItemBlock)v4).getBlock().isFullCube();
                do {
                    e$iv = iterator$iv.next();
                    it = ((Number)e$iv).intValue();
                    $i$a$-minByOrNull-InventoryUtils$findBlockStackInHotbarGreaterThan$2 = false;
                    v5 = inventory.getSlot(it).getStack().getItem();
                    Intrinsics.checkNotNull(v5, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                    v$iv = ((ItemBlock)v5).getBlock().isFullCube();
                    if (minValue$iv <= v$iv) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v3 = minElem$iv;
            }
        }
        var4_18 = v3;
        return var4_18 != null ? Integer.valueOf(var4_18 - 36) : null;
    }

    @Nullable
    public final Integer toHotbarIndex(int $this$toHotbarIndex, int stacksSize) {
        int parsed = $this$toHotbarIndex - stacksSize + 9;
        return (0 <= parsed ? parsed < 9 : false) ? Integer.valueOf(parsed) : null;
    }

    public final int blocksAmount() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return 0;
        }
        EntityPlayerSP player = entityPlayerSP;
        int amount = 0;
        for (int i2 = 36; i2 < 45; ++i2) {
            ItemStack stack;
            Item item;
            if (ItemUtilsKt.inventorySlot(player, i2).getStack() == null || !((item = stack.getItem()) instanceof ItemBlock)) continue;
            Block block = ((ItemBlock)item).getBlock();
            ItemStack heldItem = player.getHeldItem();
            if ((heldItem == null || !Intrinsics.areEqual(heldItem, stack)) && (BLOCK_BLACKLIST.contains(block) || block instanceof BlockBush)) continue;
            amount += stack.stackSize;
        }
        return amount;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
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

    private static final Boolean onPacket$lambda$8$lambda$7(Packet $packet, int $previousSlot, int it) {
        if (SilentHotbar.INSTANCE.getCurrentSlot() == ((S09PacketHeldItemChange)$packet).getHeldItemHotbarIndex()) {
            Object object = InventoryUtils.INSTANCE.getMc().thePlayer;
            if (object != null && (object = ((EntityPlayerSP)object).inventory) != null) {
                ((InventoryPlayer)object).currentItem = $previousSlot;
            }
            return true;
        }
        return false;
    }

    private static final Unit onPacket$lambda$8(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.isCancelled()) {
            return Unit.INSTANCE;
        }
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C08PacketPlayerBlockPlacement || packet instanceof C0EPacketClickWindow) {
            CLICK_TIMER.reset();
            if (packet instanceof C0EPacketClickWindow) {
                isFirstInventoryClick = false;
            }
        } else if (packet instanceof C16PacketClientStatus) {
            if (((C16PacketClientStatus)packet).getStatus() == C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT) {
                if (_serverOpenInventory) {
                    event2.cancelEvent();
                } else {
                    isFirstInventoryClick = true;
                    _serverOpenInventory = true;
                }
            }
        } else if (packet instanceof C0DPacketCloseWindow || packet instanceof S2EPacketCloseWindow || packet instanceof S2DPacketOpenWindow) {
            isFirstInventoryClick = false;
            _serverOpenInventory = false;
            serverOpenContainer = false;
            timeSinceClosedInventory = System.currentTimeMillis();
            if (packet instanceof S2DPacketOpenWindow) {
                if (Intrinsics.areEqual(((S2DPacketOpenWindow)packet).getGuiId(), "minecraft:chest") || Intrinsics.areEqual(((S2DPacketOpenWindow)packet).getGuiId(), "minecraft:container")) {
                    serverOpenContainer = true;
                }
            } else {
                ChestAura.INSTANCE.setTileTarget(null);
            }
        } else if (packet instanceof S09PacketHeldItemChange) {
            if (SilentHotbar.INSTANCE.getCurrentSlot() == ((S09PacketHeldItemChange)packet).getHeldItemHotbarIndex()) {
                return Unit.INSTANCE;
            }
            SilentHotbar.INSTANCE.setIgnoreSlotChange(true);
            int previousSlot = SilentHotbar.INSTANCE.getCurrentSlot();
            if (NoSlotSet.INSTANCE.handleEvents()) {
                WaitTickUtils.conditionalSchedule$default(WaitTickUtils.INSTANCE, null, null, false, arg_0 -> InventoryUtils.onPacket$lambda$8$lambda$7(packet, previousSlot, arg_0), 7, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$9(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SilentHotbarModule module = SilentHotbarModule.INSTANCE;
        float slotToUse = SilentHotbar.INSTANCE.renderSlot(module.handleEvents() && module.getKeepHotbarSlot());
        lerpedSlot = MathExtensionsKt.lerpWith(RangesKt.rangeTo(lerpedSlot, slotToUse), (Number)RenderUtils.deltaTimeNormalized$default(RenderUtils.INSTANCE, 0, 1, null));
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$10(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, null, false, 3, null);
        _serverOpenInventory = false;
        serverOpenContainer = false;
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        INSTANCE = new InventoryUtils();
        isFirstInventoryClick = true;
        CLICK_TIMER = new MSTimer();
        Object object = new Block[]{Blocks.chest, Blocks.ender_chest, Blocks.trapped_chest, Blocks.anvil, Blocks.sand, Blocks.web, Blocks.torch, Blocks.crafting_table, Blocks.furnace, Blocks.waterlily, Blocks.dispenser, Blocks.stone_pressure_plate, Blocks.wooden_pressure_plate, Blocks.noteblock, Blocks.dropper, Blocks.tnt, Blocks.standing_banner, Blocks.wall_banner, Blocks.redstone_torch, Blocks.ladder};
        BLOCK_BLACKLIST = SetsKt.setOf(object);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = InventoryUtils::onPacket$lambda$8;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = InventoryUtils::onRender3D$lambda$9;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = InventoryUtils::onWorld$lambda$10;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

