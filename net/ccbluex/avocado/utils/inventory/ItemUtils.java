/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.inventory;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBucketMilk;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007JU\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0010\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/utils/inventory/ItemUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "createItem", "Lnet/minecraft/item/ItemStack;", "itemArguments", "", "getItems", "", "", "startInclusive", "endInclusive", "itemDelay", "filter", "Lkotlin/Function2;", "", "(IILjava/lang/Integer;Lkotlin/jvm/functions/Function2;)Ljava/util/Map;", "isConsumingItem", "Avocado"})
public final class ItemUtils
implements MinecraftInstance {
    @NotNull
    public static final ItemUtils INSTANCE = new ItemUtils();

    private ItemUtils() {
    }

    @Nullable
    public final ItemStack createItem(@NotNull String itemArguments) {
        ItemStack itemStack;
        Intrinsics.checkNotNullParameter(itemArguments, "itemArguments");
        try {
            String[] stringArray = new String[]{" "};
            List args2 = StringsKt.split$default((CharSequence)StringsKt.replace$default(itemArguments, '&', '\u00a7', false, 4, null), stringArray, false, 0, 6, null);
            Object object = (String)CollectionsKt.getOrNull(args2, 1);
            int amount = object != null && (object = StringsKt.toIntOrNull((String)object)) != null ? (Integer)object : 1;
            Object object2 = (String)CollectionsKt.getOrNull(args2, 2);
            int meta = object2 != null && (object2 = StringsKt.toIntOrNull((String)object2)) != null ? (Integer)object2 : 0;
            ResourceLocation resourceLocation = new ResourceLocation((String)args2.get(0));
            Item item = Item.itemRegistry.getObject(resourceLocation);
            if (item == null) {
                return null;
            }
            Item item2 = item;
            ItemStack itemStack2 = new ItemStack(item2, amount, meta);
            if (args2.size() >= 4) {
                String nbt = CollectionsKt.joinToString$default(CollectionsKt.drop(args2, 3), " ", null, null, 0, null, null, 62, null);
                itemStack2.setTagCompound(JsonToNBT.getTagFromJson(nbt));
            }
            itemStack = itemStack2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            itemStack = null;
        }
        return itemStack;
    }

    @NotNull
    public final Map<Integer, ItemStack> getItems(int startInclusive, int endInclusive, @Nullable Integer itemDelay, @Nullable Function2<? super ItemStack, ? super Integer, Boolean> filter2) {
        Map items = new LinkedHashMap();
        int i2 = startInclusive;
        if (i2 <= endInclusive) {
            while (true) {
                ItemStack itemStack;
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                if (ItemUtilsKt.inventorySlot(entityPlayerSP, i2).getStack() != null && !ItemUtilsKt.isEmpty(itemStack) && (itemDelay == null || ItemUtilsKt.hasItemAgePassed(itemStack, itemDelay))) {
                    Function2<? super ItemStack, ? super Integer, Boolean> function2 = filter2;
                    if (!(function2 != null ? !function2.invoke(itemStack, (Integer)i2).booleanValue() : false)) {
                        Integer n = i2;
                        items.put(n, itemStack);
                    }
                }
                if (i2 == endInclusive) break;
                ++i2;
            }
        }
        return items;
    }

    public static /* synthetic */ Map getItems$default(ItemUtils itemUtils, int n, int n2, Integer n3, Function2 function2, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = 0;
        }
        if ((n4 & 2) != 0) {
            n2 = 44;
        }
        if ((n4 & 4) != 0) {
            n3 = null;
        }
        if ((n4 & 8) != 0) {
            function2 = null;
        }
        return itemUtils.getItems(n, n2, n3, function2);
    }

    public final boolean isConsumingItem() {
        if (!this.getMc().thePlayer.isUsingItem()) {
            return false;
        }
        Item usingItem = this.getMc().thePlayer.itemInUse.getItem();
        return usingItem instanceof ItemFood || usingItem instanceof ItemBucketMilk || usingItem instanceof ItemPotion;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }
}

