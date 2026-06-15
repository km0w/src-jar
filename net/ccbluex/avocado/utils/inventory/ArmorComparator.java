/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.inventory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.inventory.ArmorComparatorKt;
import net.ccbluex.avocado.utils.inventory.ArmorSet;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u00a8\u0006\f"}, d2={"Lnet/ccbluex/avocado/utils/inventory/ArmorComparator;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "getBestArmorSet", "Lnet/ccbluex/avocado/utils/inventory/ArmorSet;", "stacks", "", "Lnet/minecraft/item/ItemStack;", "entityStacksMap", "", "Lnet/minecraft/entity/item/EntityItem;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nArmorComparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArmorComparator.kt\nnet/ccbluex/avocado/utils/inventory/ArmorComparator\n+ 2 ArmorComparator.kt\nnet/ccbluex/avocado/utils/inventory/ArmorComparatorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArmorComparator.kt\nnet/ccbluex/avocado/utils/inventory/ArmorComparatorKt$indexedArmorStacks$1\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 7 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,138:1\n89#2:139\n90#2,2:153\n92#2:158\n89#2:159\n90#2,2:173\n92#2:178\n88#2,2:179\n90#2:194\n91#2:196\n92#2:200\n1577#3,11:140\n1872#3,2:151\n1874#3:156\n1588#3:157\n1577#3,11:160\n1872#3,2:171\n1874#3:176\n1588#3:177\n1577#3,11:181\n1872#3,2:192\n1874#3:198\n1588#3:199\n1485#3:201\n1510#3,3:202\n1513#3,3:212\n1#4:155\n1#4:175\n1#4:197\n88#5:195\n381#6,7:205\n1437#7,14:215\n*S KotlinDebug\n*F\n+ 1 ArmorComparator.kt\nnet/ccbluex/avocado/utils/inventory/ArmorComparator\n*L\n20#1:139\n20#1:153,2\n20#1:158\n27#1:159\n27#1:173,2\n27#1:178\n30#1:179,2\n30#1:194\n30#1:196\n30#1:200\n20#1:140,11\n20#1:151,2\n20#1:156\n20#1:157\n27#1:160,11\n27#1:171,2\n27#1:176\n27#1:177\n30#1:181,11\n30#1:192,2\n30#1:198\n30#1:199\n55#1:201\n55#1:202,3\n55#1:212,3\n20#1:155\n27#1:175\n30#1:197\n30#1:195\n55#1:205,7\n72#1:215,14\n*E\n"})
public final class ArmorComparator
implements MinecraftInstance {
    @NotNull
    public static final ArmorComparator INSTANCE = new ArmorComparator();

    private ArmorComparator() {
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public final ArmorSet getBestArmorSet(@NotNull List<ItemStack> stacks2, @Nullable Map<ItemStack, ? extends EntityItem> entityStacksMap) {
        Object v19;
        void $this$maxByOrNull$iv;
        List list;
        List leggings;
        List list2;
        List chestplates;
        List list3;
        List helmets;
        void $this$groupByTo$iv$iv;
        void $this$groupBy$iv;
        void $this$mapIndexedNotNullTo$iv$iv$iv;
        List list4;
        int index$iv$iv$iv;
        List droppedStacks;
        Iterable<Object> destination$iv$iv$iv;
        Intrinsics.checkNotNullParameter(stacks2, "stacks");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        Map<ItemStack, ? extends EntityItem> map2 = entityStacksMap;
        Iterable $this$indexedArmorStacks$iv = map2 != null ? map2.keySet() : null;
        boolean $i$f$indexedArmorStacks = false;
        Iterable iterable = $this$indexedArmorStacks$iv;
        if (iterable != null) {
            void $this$mapIndexedNotNullTo$iv$iv$iv2;
            Iterable $this$mapIndexedNotNull$iv$iv = iterable;
            boolean $i$f$mapIndexedNotNull = false;
            Iterable iterable2 = $this$mapIndexedNotNull$iv$iv;
            destination$iv$iv$iv = new ArrayList();
            boolean $i$f$mapIndexedNotNullTo = false;
            void $this$forEachIndexed$iv$iv$iv$iv = $this$mapIndexedNotNullTo$iv$iv$iv2;
            boolean $i$f$forEachIndexed = false;
            int index$iv$iv$iv$iv = 0;
            for (Object item$iv$iv$iv$iv : $this$forEachIndexed$iv$iv$iv$iv) {
                Pair<Integer, void> pair;
                void stack$iv;
                void element$iv$iv$iv2;
                int n;
                if ((n = index$iv$iv$iv$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Object t = item$iv$iv$iv$iv;
                int index$iv$iv$iv2 = n;
                boolean bl = false;
                ItemStack itemStack = (ItemStack)element$iv$iv$iv2;
                int index$iv = index$iv$iv$iv2;
                boolean bl2 = false;
                void v3 = stack$iv;
                if ((v3 != null ? v3.getItem() : null) instanceof ItemArmor) {
                    int it = index$iv;
                    boolean bl3 = false;
                    pair = TuplesKt.to(-1, stack$iv);
                } else {
                    pair = null;
                }
                if (pair == null) continue;
                Pair<Integer, void> it$iv$iv$iv = pair;
                boolean bl4 = false;
                destination$iv$iv$iv.add(it$iv$iv$iv);
            }
            v5 = (List)destination$iv$iv$iv;
        } else {
            v5 = droppedStacks = CollectionsKt.emptyList();
        }
        if (thePlayer.openContainer.windowId != 0) {
            Intrinsics.checkNotNullExpressionValue(thePlayer.inventory.armorInventory, "armorInventory");
            Iterable<Object> $this$indexedArmorStacks$iv2 = ArraysKt.asIterable((Object[])thePlayer.inventory.armorInventory);
            boolean $i$f$indexedArmorStacks2 = false;
            Iterable<Object> iterable3 = $this$indexedArmorStacks$iv2;
            if (iterable3 != null) {
                void $this$mapIndexedNotNullTo$iv$iv$iv3;
                Iterable<Object> $this$mapIndexedNotNull$iv$iv = iterable3;
                boolean $i$f$mapIndexedNotNull = false;
                destination$iv$iv$iv = $this$mapIndexedNotNull$iv$iv;
                Collection destination$iv$iv$iv2 = new ArrayList();
                boolean $i$f$mapIndexedNotNullTo = false;
                void $this$forEachIndexed$iv$iv$iv$iv = $this$mapIndexedNotNullTo$iv$iv$iv3;
                boolean $i$f$forEachIndexed = false;
                int index$iv$iv$iv$iv = 0;
                for (Object item$iv$iv$iv$iv : $this$forEachIndexed$iv$iv$iv$iv) {
                    Pair<Object, void> pair;
                    void stack$iv;
                    void element$iv$iv$iv;
                    int element$iv$iv$iv2;
                    if ((element$iv$iv$iv2 = index$iv$iv$iv$iv++) < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Object index$iv$iv$iv2 = item$iv$iv$iv$iv;
                    index$iv$iv$iv = element$iv$iv$iv2;
                    boolean bl = false;
                    ItemStack index$iv = (ItemStack)element$iv$iv$iv;
                    int index$iv2 = index$iv$iv$iv;
                    boolean bl5 = false;
                    void v7 = stack$iv;
                    if ((v7 != null ? v7.getItem() : null) instanceof ItemArmor) {
                        int it = index$iv2;
                        boolean bl6 = false;
                        pair = TuplesKt.to(null, stack$iv);
                    } else {
                        pair = null;
                    }
                    if (pair == null) continue;
                    Pair<Object, void> it$iv$iv$iv = pair;
                    boolean bl7 = false;
                    destination$iv$iv$iv2.add(it$iv$iv$iv);
                }
                list4 = (List)destination$iv$iv$iv2;
            } else {
                list4 = CollectionsKt.emptyList();
            }
        } else {
            list4 = CollectionsKt.emptyList();
        }
        List equippedArmorWhenInChest = list4;
        Iterable $this$indexedArmorStacks_u24default$iv = stacks2;
        boolean $i$f$indexedArmorStacks22 = false;
        Iterable $this$mapIndexedNotNull$iv$iv = $this$indexedArmorStacks_u24default$iv;
        boolean $i$f$mapIndexedNotNull22 = false;
        Iterable $i$f$mapIndexedNotNullTo = $this$mapIndexedNotNull$iv$iv;
        Collection destination$iv$iv$iv3 = new ArrayList();
        boolean $i$f$mapIndexedNotNullTo2 = false;
        void $this$forEachIndexed$iv$iv$iv$iv = $this$mapIndexedNotNullTo$iv$iv$iv;
        boolean $i$f$forEachIndexed = false;
        int index$iv$iv$iv$iv = 0;
        for (Object item$iv$iv$iv$iv : $this$forEachIndexed$iv$iv$iv$iv) {
            Pair<Integer, void> pair;
            void stack$iv;
            void element$iv$iv$iv;
            if ((index$iv$iv$iv = index$iv$iv$iv$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Object bl = item$iv$iv$iv$iv;
            int index$iv$iv$iv3 = index$iv$iv$iv;
            boolean $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv$iv2 = false;
            ItemStack bl5 = (ItemStack)element$iv$iv$iv;
            int index$iv = index$iv$iv$iv3;
            boolean $i$a$-mapIndexedNotNull-ArmorComparatorKt$indexedArmorStacks$2$iv2 = false;
            void v10 = stack$iv;
            if ((v10 != null ? v10.getItem() : null) instanceof ItemArmor) {
                int it$iv$iv$iv = index$iv;
                boolean bl8 = false;
                int it = it$iv$iv$iv;
                pair = TuplesKt.to(it, stack$iv);
            } else {
                pair = null;
            }
            if (pair == null) continue;
            Pair<Integer, void> it$iv$iv$iv = pair;
            boolean bl9 = false;
            destination$iv$iv$iv3.add(it$iv$iv$iv);
        }
        List inventoryStacks = (List)destination$iv$iv$iv3;
        Comparator<Object> comparator = Comparator.comparingDouble(arg_0 -> ArmorComparator.getBestArmorSet$lambda$3(arg_0 -> ArmorComparator.getBestArmorSet$lambda$2(thePlayer, entityStacksMap, arg_0), arg_0)).thenComparingInt(arg_0 -> ArmorComparator.getBestArmorSet$lambda$5(arg_0 -> ArmorComparator.getBestArmorSet$lambda$4(thePlayer, arg_0), arg_0)).thenComparingInt(arg_0 -> ArmorComparator.getBestArmorSet$lambda$7(arg_0 -> ArmorComparator.getBestArmorSet$lambda$6(thePlayer, arg_0), arg_0)).thenComparingInt(arg_0 -> ArmorComparator.getBestArmorSet$lambda$9(ArmorComparator::getBestArmorSet$lambda$8, arg_0)).thenComparingInt(arg_0 -> ArmorComparator.getBestArmorSet$lambda$11(ArmorComparator::getBestArmorSet$lambda$10, arg_0)).thenComparingInt(arg_0 -> ArmorComparator.getBestArmorSet$lambda$13(ArmorComparator::getBestArmorSet$lambda$12, arg_0));
        Iterable iterable4 = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)droppedStacks, (Iterable)equippedArmorWhenInChest), (Iterable)inventoryStacks);
        Intrinsics.checkNotNull(comparator);
        Iterable $i$f$indexedArmorStacks22 = CollectionsKt.sortedWith(iterable4, comparator);
        boolean $i$f$groupBy = false;
        void $i$f$mapIndexedNotNull22 = $this$groupBy$iv;
        Map destination$iv$iv = new LinkedHashMap();
        boolean $i$f$groupByTo22 = false;
        for (Object element$iv$iv : $this$groupByTo$iv$iv) {
            Object object;
            Pair it = (Pair)element$iv$iv;
            boolean bl = false;
            Item item = ((ItemStack)it.getSecond()).getItem();
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.minecraft.item.ItemArmor");
            Integer key$iv$iv = ((ItemArmor)item).armorType;
            Map $this$getOrPut$iv$iv$iv = destination$iv$iv;
            boolean $i$f$getOrPut = false;
            Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                boolean bl10 = false;
                List answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                object = answer$iv$iv$iv;
            } else {
                object = value$iv$iv$iv;
            }
            List list$iv$iv = (List)object;
            list$iv$iv.add(element$iv$iv);
        }
        Map armorMap = destination$iv$iv;
        List list5 = (List)armorMap.get(0);
        if (list5 == null) {
            list5 = helmets = ArmorComparatorKt.access$getNULL_LIST$p();
        }
        if ((list3 = (List)armorMap.get(1)) == null) {
            list3 = chestplates = ArmorComparatorKt.access$getNULL_LIST$p();
        }
        if ((list2 = (List)armorMap.get(2)) == null) {
            list2 = leggings = ArmorComparatorKt.access$getNULL_LIST$p();
        }
        if ((list = (List)armorMap.get(3)) == null) {
            list = ArmorComparatorKt.access$getNULL_LIST$p();
        }
        List boots = list;
        Sequence $i$f$groupByTo22 = SequencesKt.sequence((Function2)new Function2<SequenceScope<? super ArmorSet>, Continuation<? super Unit>, Object>((List<Pair<Integer, ItemStack>>)helmets, (List<Pair<Integer, ItemStack>>)chestplates, (List<Pair<Integer, ItemStack>>)leggings, (List<Pair<Integer, ItemStack>>)boots, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
            Object L$10;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<Pair<Integer, ItemStack>> $helmets;
            final /* synthetic */ List<Pair<Integer, ItemStack>> $chestplates;
            final /* synthetic */ List<Pair<Integer, ItemStack>> $leggings;
            final /* synthetic */ List<Pair<Integer, ItemStack>> $boots;
            {
                this.$helmets = $helmets;
                this.$chestplates = $chestplates;
                this.$leggings = $leggings;
                this.$boots = $boots;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var31_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$sequence = (SequenceScope)this.L$0;
                        var3_4 = this.$helmets;
                        var4_5 = this.$chestplates;
                        var5_6 = this.$leggings;
                        var6_7 = this.$boots;
                        $i$f$forEach = false;
                        var8_9 = $this$forEach$iv.iterator();
                        while (var8_9.hasNext()) {
                            element$iv = var8_9.next();
                            helmet = (Pair)element$iv;
                            $i$a$-forEach-ArmorComparator$getBestArmorSet$1$1 = false;
                            $this$forEach$iv = var4_5;
                            $i$f$forEach = false;
                            var14_15 = $this$forEach$iv.iterator();
                            while (var14_15.hasNext()) {
                                element$iv = var14_15.next();
                                chestplate = (Pair)element$iv;
                                $i$a$-forEach-ArmorComparator$getBestArmorSet$1$1$1 = false;
                                $this$forEach$iv = var5_6;
                                $i$f$forEach = false;
                                var20_21 = $this$forEach$iv.iterator();
                                while (var20_21.hasNext()) {
                                    element$iv = var20_21.next();
                                    leggings = (Pair)element$iv;
                                    $i$a$-forEach-ArmorComparator$getBestArmorSet$1$1$1$1 = false;
                                    $this$forEach$iv = var6_7;
                                    $i$f$forEach = false;
                                    var26_27 = $this$forEach$iv.iterator();
lbl33:
                                    // 3 sources

                                    while (var26_27.hasNext()) {
                                        element$iv = var26_27.next();
                                        boots = (Pair)element$iv;
                                        $i$a$-forEach-ArmorComparator$getBestArmorSet$1$1$1$1$1 = false;
                                        var30_31 = new Pair[]{helmet, chestplate, leggings, boots};
                                        this.L$0 = $this$sequence;
                                        this.L$1 = var4_5;
                                        this.L$2 = var5_6;
                                        this.L$3 = var6_7;
                                        this.L$4 = var8_9;
                                        this.L$5 = helmet;
                                        this.L$6 = var14_15;
                                        this.L$7 = chestplate;
                                        this.L$8 = var20_21;
                                        this.L$9 = leggings;
                                        this.L$10 = var26_27;
                                        this.label = 1;
                                        v0 = $this$sequence.yield(new ArmorSet(var30_31), this);
                                        if (v0 != var31_2) continue;
                                        return var31_2;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    case 1: {
                        $i$f$forEach = false;
                        $i$a$-forEach-ArmorComparator$getBestArmorSet$1$1 = false;
                        $i$f$forEach = false;
                        $i$a$-forEach-ArmorComparator$getBestArmorSet$1$1$1 = false;
                        $i$f$forEach = false;
                        $i$a$-forEach-ArmorComparator$getBestArmorSet$1$1$1$1 = false;
                        $i$f$forEach = false;
                        $i$a$-forEach-ArmorComparator$getBestArmorSet$1$1$1$1$1 = false;
                        var26_27 = (Iterator<T>)this.L$10;
                        leggings = (Pair)this.L$9;
                        var20_21 = (Iterator<T>)this.L$8;
                        chestplate = (Pair)this.L$7;
                        var14_15 = (Iterator<T>)this.L$6;
                        helmet = (Pair)this.L$5;
                        var8_9 = (Iterator)this.L$4;
                        var6_7 = (List)this.L$3;
                        var5_6 = (List)this.L$2;
                        var4_5 = (List)this.L$1;
                        $this$sequence = (SequenceScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
                        ** GOTO lbl33
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return var3_3;
            }

            public final Object invoke(SequenceScope<? super ArmorSet> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        });
        boolean $i$f$maxByOrNull = false;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v19 = null;
        } else {
            Object maxElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v19 = maxElem$iv;
            } else {
                ArmorSet it = (ArmorSet)maxElem$iv;
                boolean bl = false;
                float maxValue$iv = it.getDefenseFactor();
                do {
                    Object e$iv = iterator$iv.next();
                    ArmorSet it2 = (ArmorSet)e$iv;
                    $i$a$-maxByOrNull-ArmorComparator$getBestArmorSet$2 = false;
                    float v$iv = it2.getDefenseFactor();
                    if (Float.compare(maxValue$iv, v$iv) >= 0) continue;
                    maxElem$iv = e$iv;
                    maxValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v19 = maxElem$iv;
            }
        }
        return v19;
    }

    public static /* synthetic */ ArmorSet getBestArmorSet$default(ArmorComparator armorComparator, List list, Map map2, int n, Object object) {
        if ((n & 2) != 0) {
            map2 = null;
        }
        return armorComparator.getBestArmorSet(list, map2);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final double getBestArmorSet$lambda$2(EntityPlayerSP $thePlayer, Map $entityStacksMap, Pair pair) {
        double d2;
        Integer index = (Integer)pair.component1();
        ItemStack stack = (ItemStack)pair.component2();
        Integer n = index;
        int n2 = -1;
        if (n != null && n == n2) {
            Object object = $entityStacksMap;
            if (object == null || (object = (EntityItem)object.get(stack)) == null) {
                return -1.0;
            }
            d2 = $thePlayer.getDistanceSqToEntity((Entity)object);
        } else {
            d2 = -1.0;
        }
        return d2;
    }

    private static final double getBestArmorSet$lambda$3(Function1 $tmp0, Object p0) {
        return ((Number)$tmp0.invoke(p0)).doubleValue();
    }

    private static final int getBestArmorSet$lambda$4(EntityPlayerSP $thePlayer, Pair pair) {
        int n;
        Integer index = (Integer)pair.component1();
        ItemStack stack = (ItemStack)pair.component2();
        Intrinsics.checkNotNullExpressionValue($thePlayer.inventory.armorInventory, "armorInventory");
        if (ArraysKt.contains((Object[])$thePlayer.inventory.armorInventory, stack)) {
            n = Integer.MIN_VALUE;
        } else {
            Integer n2 = index;
            n = n2 != null ? ~n2.intValue() : Integer.MIN_VALUE;
        }
        return n;
    }

    private static final int getBestArmorSet$lambda$5(Function1 $tmp0, Object p0) {
        return ((Number)$tmp0.invoke(p0)).intValue();
    }

    private static final int getBestArmorSet$lambda$6(EntityPlayerSP $thePlayer, Pair it) {
        int n;
        Intrinsics.checkNotNullExpressionValue($thePlayer.inventory.armorInventory, "armorInventory");
        if (ArraysKt.contains((Object[])$thePlayer.inventory.armorInventory, it.getSecond())) {
            n = Integer.MAX_VALUE;
        } else {
            Integer n2 = (Integer)it.getFirst();
            n = n2 != null ? n2 : Integer.MAX_VALUE;
        }
        return n;
    }

    private static final int getBestArmorSet$lambda$7(Function1 $tmp0, Object p0) {
        return ((Number)$tmp0.invoke(p0)).intValue();
    }

    private static final int getBestArmorSet$lambda$8(Pair it) {
        return -ItemUtilsKt.getTotalDurability((ItemStack)it.getSecond());
    }

    private static final int getBestArmorSet$lambda$9(Function1 $tmp0, Object p0) {
        return ((Number)$tmp0.invoke(p0)).intValue();
    }

    private static final int getBestArmorSet$lambda$10(Pair it) {
        return -ItemUtilsKt.getEnchantmentCount((ItemStack)it.getSecond());
    }

    private static final int getBestArmorSet$lambda$11(Function1 $tmp0, Object p0) {
        return ((Number)$tmp0.invoke(p0)).intValue();
    }

    private static final int getBestArmorSet$lambda$12(Pair it) {
        return -ItemUtilsKt.getEnchantmentSum((ItemStack)it.getSecond());
    }

    private static final int getBestArmorSet$lambda$13(Function1 $tmp0, Object p0) {
        return ((Number)$tmp0.invoke(p0)).intValue();
    }
}

