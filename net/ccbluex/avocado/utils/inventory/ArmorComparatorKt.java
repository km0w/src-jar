/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.inventory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.utils.inventory.ArmorComparatorKt;
import net.ccbluex.avocado.utils.inventory.ArmorSet;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u0000\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007H\u0082\b\u001a\u0017\u0010\b\u001a\u00020\t*\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0086\u0002\"$\u0010\f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"indexedArmorStacks", "", "Lkotlin/Pair;", "", "Lnet/minecraft/item/ItemStack;", "", "indexCallback", "Lkotlin/Function1;", "contains", "", "Lnet/ccbluex/avocado/utils/inventory/ArmorSet;", "stack", "NULL_LIST", "Avocado"})
@SourceDebugExtension(value={"SMAP\nArmorComparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArmorComparator.kt\nnet/ccbluex/avocado/utils/inventory/ArmorComparatorKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1577#2,11:139\n1872#2,2:150\n1874#2:153\n1588#2:154\n1872#2,3:155\n1588#2:158\n1#3:152\n*S KotlinDebug\n*F\n+ 1 ArmorComparator.kt\nnet/ccbluex/avocado/utils/inventory/ArmorComparatorKt\n*L\n89#1:139,11\n89#1:150,2\n89#1:153\n89#1:154\n89#1:155,3\n89#1:158\n89#1:152\n*E\n"})
public final class ArmorComparatorKt {
    @NotNull
    private static final List<Pair<Integer, ItemStack>> NULL_LIST = CollectionsKt.listOf(null);

    /*
     * WARNING - void declaration
     */
    private static final List<Pair<Integer, ItemStack>> indexedArmorStacks(Iterable<ItemStack> $this$indexedArmorStacks, Function1<? super Integer, Integer> indexCallback) {
        List list;
        boolean $i$f$indexedArmorStacks = false;
        Iterable<ItemStack> iterable = $this$indexedArmorStacks;
        if (iterable != null) {
            void $this$mapIndexedNotNullTo$iv$iv;
            Iterable<ItemStack> $this$mapIndexedNotNull$iv = iterable;
            boolean $i$f$mapIndexedNotNull = false;
            Iterable<ItemStack> iterable2 = $this$mapIndexedNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapIndexedNotNullTo = false;
            void $this$forEachIndexed$iv$iv$iv = $this$mapIndexedNotNullTo$iv$iv;
            boolean $i$f$forEachIndexed = false;
            int index$iv$iv$iv = 0;
            for (Object item$iv$iv$iv : $this$forEachIndexed$iv$iv$iv) {
                Pair<Integer, void> it$iv$iv;
                void stack;
                void element$iv$iv;
                int n;
                if ((n = index$iv$iv$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Object t = item$iv$iv$iv;
                int index$iv$iv = n;
                boolean bl = false;
                ItemStack itemStack = (ItemStack)element$iv$iv;
                int index = index$iv$iv;
                boolean bl2 = false;
                void v1 = stack;
                if (((v1 != null ? v1.getItem() : null) instanceof ItemArmor ? TuplesKt.to(indexCallback.invoke((Integer)index), stack) : null) == null) continue;
                it$iv$iv = it$iv$iv;
                boolean bl3 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            list = (List)destination$iv$iv;
        } else {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    /*
     * WARNING - void declaration
     */
    static /* synthetic */ List indexedArmorStacks$default(Iterable $this$indexedArmorStacks_u24default, Function1 indexCallback, int n, Object object) {
        List list;
        if ((n & 1) != 0) {
            indexCallback = indexedArmorStacks.1.INSTANCE;
        }
        boolean $i$f$indexedArmorStacks = false;
        Iterable iterable = $this$indexedArmorStacks_u24default;
        if (iterable != null) {
            void $this$mapIndexedNotNullTo$iv$iv;
            Iterable $this$mapIndexedNotNull$iv = iterable;
            boolean $i$f$mapIndexedNotNull = false;
            Iterable iterable2 = $this$mapIndexedNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapIndexedNotNullTo = false;
            void $this$forEachIndexed$iv$iv$iv = $this$mapIndexedNotNullTo$iv$iv;
            boolean $i$f$forEachIndexed = false;
            int index$iv$iv$iv = 0;
            for (Object item$iv$iv$iv : $this$forEachIndexed$iv$iv$iv) {
                Pair it$iv$iv;
                void stack;
                void element$iv$iv;
                int n2;
                if ((n2 = index$iv$iv$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Object t = item$iv$iv$iv;
                int index$iv$iv = n2;
                boolean bl = false;
                ItemStack itemStack = (ItemStack)element$iv$iv;
                int index = index$iv$iv;
                boolean bl2 = false;
                void v1 = stack;
                if (((v1 != null ? v1.getItem() : null) instanceof ItemArmor ? TuplesKt.to(indexCallback.invoke(index), stack) : null) == null) continue;
                it$iv$iv = it$iv$iv;
                boolean bl3 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            list = (List)destination$iv$iv;
        } else {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    public static final boolean contains(@Nullable ArmorSet $this$contains, @NotNull ItemStack stack) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        ArmorSet armorSet = $this$contains;
        return armorSet != null ? armorSet.contains(stack) : true;
    }

    public static final /* synthetic */ List access$getNULL_LIST$p() {
        return NULL_LIST;
    }
}

