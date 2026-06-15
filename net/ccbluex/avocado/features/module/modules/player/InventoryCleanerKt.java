/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemSword;
import net.minecraft.potion.Potion;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000*\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u001e\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0004\"\u001e\u0010\u0005\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0004\"\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010\"\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010\u00a8\u0006\u0012"}, d2={"ITEMS_WHITELIST", "", "Lnet/minecraft/item/Item;", "kotlin.jvm.PlatformType", "[Lnet/minecraft/item/Item;", "THROWABLE_ITEMS", "NEGATIVE_EFFECT_IDS", "", "getNEGATIVE_EFFECT_IDS", "()[I", "SORTING_TARGETS", "", "", "Lkotlin/Function1;", "", "SORTING_KEYS", "[Ljava/lang/String;", "SINGLE_KEYS", "Avocado"})
@SourceDebugExtension(value={"SMAP\nInventoryCleaner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InventoryCleaner.kt\nnet/ccbluex/avocado/features/module/modules/player/InventoryCleanerKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1026:1\n37#2,2:1027\n*S KotlinDebug\n*F\n+ 1 InventoryCleaner.kt\nnet/ccbluex/avocado/features/module/modules/player/InventoryCleanerKt\n*L\n1023#1:1027,2\n*E\n"})
public final class InventoryCleanerKt {
    @NotNull
    private static final Item[] ITEMS_WHITELIST;
    @NotNull
    private static final Item[] THROWABLE_ITEMS;
    @NotNull
    private static final int[] NEGATIVE_EFFECT_IDS;
    @NotNull
    private static final Map<String, Function1<Item, Boolean>> SORTING_TARGETS;
    @NotNull
    private static final String[] SORTING_KEYS;
    @NotNull
    private static final String[] SINGLE_KEYS;

    @NotNull
    public static final int[] getNEGATIVE_EFFECT_IDS() {
        return NEGATIVE_EFFECT_IDS;
    }

    private static final boolean SORTING_TARGETS$lambda$0(Item it) {
        return it instanceof ItemSword;
    }

    private static final boolean SORTING_TARGETS$lambda$1(Item it) {
        return it instanceof ItemBow;
    }

    private static final boolean SORTING_TARGETS$lambda$2(Item it) {
        return it instanceof ItemPickaxe;
    }

    private static final boolean SORTING_TARGETS$lambda$3(Item it) {
        return it instanceof ItemAxe;
    }

    private static final boolean SORTING_TARGETS$lambda$4(Item it) {
        return it instanceof ItemSpade;
    }

    private static final boolean SORTING_TARGETS$lambda$5(Item it) {
        return it instanceof ItemFood;
    }

    private static final boolean SORTING_TARGETS$lambda$6(Item it) {
        return it instanceof ItemBlock;
    }

    private static final boolean SORTING_TARGETS$lambda$7(Item it) {
        return Intrinsics.areEqual(it, Items.water_bucket) || Intrinsics.areEqual(it, Items.bucket);
    }

    private static final boolean SORTING_TARGETS$lambda$8(Item it) {
        return it instanceof ItemFlintAndSteel || Intrinsics.areEqual(it, Items.lava_bucket) || Intrinsics.areEqual(it, Items.bucket);
    }

    private static final boolean SORTING_TARGETS$lambda$9(Item it) {
        return it instanceof ItemAppleGold;
    }

    private static final boolean SORTING_TARGETS$lambda$10(Item it) {
        return it instanceof ItemEnderPearl;
    }

    private static final boolean SORTING_TARGETS$lambda$11(Item it) {
        return it instanceof ItemPotion;
    }

    private static final boolean SORTING_TARGETS$lambda$12(Item it) {
        return it instanceof ItemEgg || it instanceof ItemSnowball;
    }

    private static final boolean SORTING_TARGETS$lambda$13(Item it) {
        return it instanceof ItemFishingRod;
    }

    private static final boolean SORTING_TARGETS$lambda$14(Item it) {
        return Intrinsics.areEqual(it, Item.getItemFromBlock(Blocks.tnt));
    }

    private static final boolean SORTING_TARGETS$lambda$15(Item it) {
        return it instanceof ItemShears;
    }

    public static final /* synthetic */ Map access$getSORTING_TARGETS$p() {
        return SORTING_TARGETS;
    }

    public static final /* synthetic */ Item[] access$getITEMS_WHITELIST$p() {
        return ITEMS_WHITELIST;
    }

    public static final /* synthetic */ Item[] access$getTHROWABLE_ITEMS$p() {
        return THROWABLE_ITEMS;
    }

    public static final /* synthetic */ String[] access$getSORTING_KEYS$p() {
        return SORTING_KEYS;
    }

    public static final /* synthetic */ String[] access$getSINGLE_KEYS$p() {
        return SINGLE_KEYS;
    }

    static {
        Object[] objectArray = new Item[]{Items.arrow, Items.diamond, Items.iron_ingot, Items.gold_ingot, Items.stick};
        ITEMS_WHITELIST = objectArray;
        objectArray = new Item[]{Items.egg, Items.snowball};
        THROWABLE_ITEMS = objectArray;
        objectArray = new int[9];
        objectArray[0] = (Item)Potion.moveSlowdown.id;
        objectArray[1] = (Item)Potion.digSlowdown.id;
        objectArray[2] = (Item)Potion.harm.id;
        objectArray[3] = (Item)Potion.confusion.id;
        objectArray[4] = (Item)Potion.blindness.id;
        objectArray[5] = (Item)Potion.hunger.id;
        objectArray[6] = (Item)Potion.weakness.id;
        objectArray[7] = (Item)Potion.poison.id;
        objectArray[8] = (Item)Potion.wither.id;
        NEGATIVE_EFFECT_IDS = (int[])objectArray;
        objectArray = new Pair[]{TuplesKt.to("Sword", InventoryCleanerKt::SORTING_TARGETS$lambda$0), TuplesKt.to("Bow", InventoryCleanerKt::SORTING_TARGETS$lambda$1), TuplesKt.to("Pickaxe", InventoryCleanerKt::SORTING_TARGETS$lambda$2), TuplesKt.to("Axe", InventoryCleanerKt::SORTING_TARGETS$lambda$3), TuplesKt.to("Shovel", InventoryCleanerKt::SORTING_TARGETS$lambda$4), TuplesKt.to("Food", InventoryCleanerKt::SORTING_TARGETS$lambda$5), TuplesKt.to("Block", InventoryCleanerKt::SORTING_TARGETS$lambda$6), TuplesKt.to("Water", InventoryCleanerKt::SORTING_TARGETS$lambda$7), TuplesKt.to("Fire", InventoryCleanerKt::SORTING_TARGETS$lambda$8), TuplesKt.to("Gapple", InventoryCleanerKt::SORTING_TARGETS$lambda$9), TuplesKt.to("Pearl", InventoryCleanerKt::SORTING_TARGETS$lambda$10), TuplesKt.to("Potion", InventoryCleanerKt::SORTING_TARGETS$lambda$11), TuplesKt.to("Throwable", InventoryCleanerKt::SORTING_TARGETS$lambda$12), TuplesKt.to("FishingRod", InventoryCleanerKt::SORTING_TARGETS$lambda$13), TuplesKt.to("TNT", InventoryCleanerKt::SORTING_TARGETS$lambda$14), TuplesKt.to("Shears", InventoryCleanerKt::SORTING_TARGETS$lambda$15), TuplesKt.to("Ignore", null)};
        SORTING_TARGETS = MapsKt.mapOf(objectArray);
        Collection $this$toTypedArray$iv = SORTING_TARGETS.keySet();
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        SORTING_KEYS = thisCollection$iv.toArray(new String[0]);
        objectArray = SORTING_KEYS;
        int n = 0;
        int n2 = 5;
        SINGLE_KEYS = (String[])ArraysKt.copyOfRange(objectArray, n, n2);
    }
}

