/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.inventory;

import java.io.Serializable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00020\u0001B;\u00122\u0010\u0005\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00020\u0006\"\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0010\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00020\u0011H\u0096\u0002J\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0086\u0002J\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0003H\u0086\u0002J\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0004J!\u0010\u0017\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0003H\u0086\u0002R(\u0010\u0005\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00020\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/avocado/utils/inventory/ArmorSet;", "", "Lkotlin/Pair;", "", "Lnet/minecraft/item/ItemStack;", "armorPairs", "", "<init>", "([Lkotlin/Pair;)V", "[Lkotlin/Pair;", "defenseFactor", "", "getDefenseFactor", "()F", "defenseFactor$delegate", "Lkotlin/Lazy;", "iterator", "", "contains", "", "stack", "index", "indexOf", "get", "Avocado"})
@SourceDebugExtension(value={"SMAP\nArmorComparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArmorComparator.kt\nnet/ccbluex/avocado/utils/inventory/ArmorSet\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n12574#2,2:139\n12574#2,2:141\n1#3:143\n1863#4,2:144\n*S KotlinDebug\n*F\n+ 1 ArmorComparator.kt\nnet/ccbluex/avocado/utils/inventory/ArmorSet\n*L\n127#1:139,2\n129#1:141,2\n105#1:144,2\n*E\n"})
public final class ArmorSet
implements Iterable<Pair<? extends Integer, ? extends ItemStack>>,
KMappedMarker {
    @NotNull
    private final Pair<Integer, ItemStack>[] armorPairs;
    @NotNull
    private final Lazy defenseFactor$delegate;

    public ArmorSet(Pair<Integer, ItemStack> ... armorPairs) {
        Intrinsics.checkNotNullParameter(armorPairs, "armorPairs");
        this.armorPairs = armorPairs;
        this.defenseFactor$delegate = LazyKt.lazy(() -> ArmorSet.defenseFactor_delegate$lambda$1(this));
    }

    public final float getDefenseFactor() {
        Lazy lazy = this.defenseFactor$delegate;
        return ((Number)lazy.getValue()).floatValue();
    }

    @Override
    @NotNull
    public Iterator<Pair<Integer, ItemStack>> iterator() {
        return ArrayIteratorKt.iterator(this.armorPairs);
    }

    public final boolean contains(@NotNull ItemStack stack) {
        boolean bl;
        block1: {
            Intrinsics.checkNotNullParameter(stack, "stack");
            Pair<Integer, ItemStack>[] $this$any$iv = this.armorPairs;
            boolean $i$f$any = false;
            int n = $this$any$iv.length;
            for (int j = 0; j < n; ++j) {
                Pair<Integer, ItemStack> element$iv;
                Pair<Integer, ItemStack> it = element$iv = $this$any$iv[j];
                boolean bl2 = false;
                Pair<Integer, ItemStack> pair = it;
                if (!Intrinsics.areEqual(pair != null ? pair.getSecond() : null, stack)) continue;
                bl = true;
                break block1;
            }
            bl = false;
        }
        return bl;
    }

    public final boolean contains(int index) {
        boolean bl;
        block3: {
            Pair<Integer, ItemStack>[] $this$any$iv = this.armorPairs;
            boolean $i$f$any = false;
            int n = $this$any$iv.length;
            for (int j = 0; j < n; ++j) {
                boolean bl2;
                Pair<Integer, ItemStack> element$iv;
                Pair<Integer, ItemStack> it = element$iv = $this$any$iv[j];
                boolean bl3 = false;
                Pair<Integer, ItemStack> pair = it;
                if (pair != null) {
                    Integer n2 = pair.getFirst();
                    int n3 = index;
                    bl2 = n2 != null && n2 == n3;
                } else {
                    bl2 = false;
                }
                if (!bl2) continue;
                bl = true;
                break block3;
            }
            bl = false;
        }
        return bl;
    }

    public final int indexOf(@NotNull ItemStack stack) {
        Serializable serializable;
        Serializable serializable2;
        block1: {
            Intrinsics.checkNotNullParameter(stack, "stack");
            Pair<Integer, ItemStack>[] pairArray = this.armorPairs;
            int n = pairArray.length;
            for (int j = 0; j < n; ++j) {
                Pair<Integer, ItemStack> pair;
                Pair<Integer, ItemStack> it = pair = pairArray[j];
                boolean bl = false;
                Pair<Integer, ItemStack> pair2 = it;
                if (!Intrinsics.areEqual(pair2 != null ? pair2.getSecond() : null, stack)) continue;
                serializable2 = pair;
                break block1;
            }
            serializable2 = serializable = null;
        }
        return serializable2 != null && (serializable = (Integer)((Pair)serializable).getFirst()) != null ? (Integer)serializable : -1;
    }

    @Nullable
    public final Pair<Integer, ItemStack> get(int index) {
        return ArraysKt.getOrNull(this.armorPairs, index);
    }

    private static final float defenseFactor_delegate$lambda$1(ArmorSet this$0) {
        int baseDefensePercentage = 0;
        int epf = 0;
        Iterable $this$forEach$iv = this$0;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair)element$iv;
            boolean bl = false;
            Object object = pair;
            if (object == null || (object = (ItemStack)((Pair)object).getSecond()) == null) continue;
            Object stack = object;
            Item item = ((ItemStack)stack).getItem();
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.minecraft.item.ItemArmor");
            ItemArmor item2 = (ItemArmor)item;
            baseDefensePercentage += item2.getArmorMaterial().getDamageReductionAmount(item2.armorType) * 4;
            Enchantment enchantment = Enchantment.protection;
            Intrinsics.checkNotNullExpressionValue(enchantment, "protection");
            int protectionLvl = ItemUtilsKt.getEnchantmentLevel((ItemStack)stack, enchantment);
            if (protectionLvl <= 0) continue;
            epf += (int)((float)(6 + protectionLvl * protectionLvl) * 0.75f / (float)3);
        }
        float baseDefense = (float)baseDefensePercentage / 100.0f;
        return baseDefense + (1.0f - baseDefense) * (float)RangesKt.coerceAtMost(epf, 25) * 0.75f * 0.04f;
    }
}

