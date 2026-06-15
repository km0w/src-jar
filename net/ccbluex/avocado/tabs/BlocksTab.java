/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.tabs;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/tabs/BlocksTab;", "Lnet/minecraft/creativetab/CreativeTabs;", "<init>", "()V", "itemStacks", "", "Lnet/minecraft/item/ItemStack;", "getItemStacks", "()[Lnet/minecraft/item/ItemStack;", "itemStacks$delegate", "Lkotlin/Lazy;", "displayAllReleventItems", "", "itemList", "", "getTabIconItem", "Lnet/minecraft/item/Item;", "getTranslatedTabLabel", "", "Companion", "Avocado"})
public final class BlocksTab
extends CreativeTabs {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Lazy itemStacks$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, BlocksTab::itemStacks_delegate$lambda$0);

    public BlocksTab() {
        super(BlocksTab.Companion.getNextTabId(), "Special blocks");
        this.setBackgroundImageName("item_search.png");
    }

    private final ItemStack[] getItemStacks() {
        Lazy lazy = this.itemStacks$delegate;
        return (ItemStack[])lazy.getValue();
    }

    @Override
    public void displayAllReleventItems(@NotNull List<ItemStack> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        CollectionsKt.addAll((Collection)itemList, this.getItemStacks());
    }

    @Override
    @NotNull
    public Item getTabIconItem() {
        Item item = new ItemStack(Blocks.command_block).getItem();
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        return item;
    }

    @Override
    @NotNull
    public String getTranslatedTabLabel() {
        return "Special blocks";
    }

    private static final ItemStack[] itemStacks_delegate$lambda$0() {
        ItemStack[] itemStackArray = new ItemStack[]{new ItemStack(Blocks.command_block), new ItemStack(Items.command_block_minecart), new ItemStack(Blocks.barrier), new ItemStack(Blocks.dragon_egg), new ItemStack(Blocks.brown_mushroom_block), new ItemStack(Blocks.red_mushroom_block), new ItemStack(Blocks.farmland), new ItemStack(Blocks.mob_spawner), new ItemStack(Blocks.lit_furnace)};
        return itemStackArray;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/tabs/BlocksTab$Companion;", "", "<init>", "()V", "getNextTabId", "", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        private final int getNextTabId() {
            int n = CreativeTabs.creativeTabArray.length;
            for (int i2 = 0; i2 < n; ++i2) {
                if (CreativeTabs.creativeTabArray[i2] != null) continue;
                return i2;
            }
            throw new IllegalStateException("No free CreativeTabs slots");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

