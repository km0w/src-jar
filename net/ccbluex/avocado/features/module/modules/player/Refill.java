/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.inventory.InventoryManager;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J&\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001d\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b \u0010\u0016R\u001b\u0010\"\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b#\u0010\u0016R\u0013\u0010%\u001a\u00020&\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(\u00a8\u0006/"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/Refill;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "minItemAge", "getMinItemAge", "minItemAge$delegate", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "invOpen", "", "getInvOpen", "()Z", "invOpen$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "simulateInventory", "getSimulateInventory", "simulateInventory$delegate", "noMove", "getNoMove", "noMove$delegate", "noMoveAir", "getNoMoveAir", "noMoveAir$delegate", "noMoveGround", "getNoMoveGround", "noMoveGround$delegate", "onTick", "", "getOnTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "click", "slot", "button", "stack", "Lnet/minecraft/item/ItemStack;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRefill.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Refill.kt\nnet/ccbluex/avocado/features/module/modules/player/Refill\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,105:1\n774#2:106\n865#2,2:107\n1971#2,14:109\n774#2:123\n865#2,2:124\n2341#2,14:126\n22#3,7:140\n*S KotlinDebug\n*F\n+ 1 Refill.kt\nnet/ccbluex/avocado/features/module/modules/player/Refill\n*L\n54#1:106\n54#1:107,2\n59#1:109,14\n71#1:123\n71#1:124,2\n73#1:126,14\n37#1:140,7\n*E\n"})
public final class Refill
extends Module {
    @NotNull
    public static final Refill INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final IntValue minItemAge$delegate;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue invOpen$delegate;
    @NotNull
    private static final BoolValue simulateInventory$delegate;
    @NotNull
    private static final BoolValue noMove$delegate;
    @NotNull
    private static final BoolValue noMoveAir$delegate;
    @NotNull
    private static final BoolValue noMoveGround$delegate;
    @NotNull
    private static final Unit onTick;

    private Refill() {
        super("Refill", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    private final int getMinItemAge() {
        return ((Number)minItemAge$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final boolean getInvOpen() {
        return (Boolean)invOpen$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getSimulateInventory() {
        return (Boolean)simulateInventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getNoMove() {
        return (Boolean)noMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getNoMoveAir() {
        return (Boolean)noMoveAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final boolean getNoMoveGround() {
        return (Boolean)noMoveGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    public final void click(int slot, int button, int mode, @NotNull ItemStack stack) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        if (this.getSimulateInventory()) {
            InventoryUtils.INSTANCE.setServerOpenInventory(true);
        }
        PacketUtils.sendPacket$default(new C0EPacketClickWindow(this.getMc().thePlayer.openContainer.windowId, slot, button, mode, stack, this.getMc().thePlayer.openContainer.getNextTransactionID(this.getMc().thePlayer.inventory)), false, 2, null);
    }

    private static final boolean simulateInventory_delegate$lambda$0() {
        return !INSTANCE.getInvOpen();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onTick$lambda$5(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!InventoryUtils.INSTANCE.getCLICK_TIMER().hasTimePassed(INSTANCE.getDelay())) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getInvOpen() && !(Refill.INSTANCE.getMc().currentScreen instanceof GuiInventory)) {
            return Unit.INSTANCE;
        }
        if (!InventoryManager.canClickInventory$default(InventoryManager.INSTANCE, false, 1, null)) {
            return Unit.INSTANCE;
        }
        for (int slot = 36; slot < 45; ++slot) {
            Object v4;
            void $this$minByOrNull$iv;
            IndexedValue bestOption;
            Iterator e$iv;
            Iterator iterator$iv;
            ItemStack searchStack;
            int index;
            void $this$filterTo$iv$iv;
            boolean $i$f$filterTo;
            Collection destination$iv$iv;
            Iterable $this$filter$iv;
            boolean $i$f$filter;
            ItemStack stack;
            EntityPlayerSP entityPlayerSP = Refill.INSTANCE.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            if (ItemUtilsKt.inventorySlot(entityPlayerSP, slot).getStack() == null || stack.stackSize == stack.getMaxStackSize() || !ItemUtilsKt.hasItemAgePassed(stack, INSTANCE.getMinItemAge())) continue;
            String string = INSTANCE.getMode();
            if (Intrinsics.areEqual(string, "Swap")) {
                Object v2;
                void $this$maxByOrNull$iv;
                List<ItemStack> list = Refill.INSTANCE.getMc().thePlayer.inventoryContainer.getInventory();
                Intrinsics.checkNotNullExpressionValue(list, "getInventory(...)");
                Iterable iterable = CollectionsKt.withIndex((Iterable)list);
                $i$f$filter = false;
                void var7_11 = $this$filter$iv;
                destination$iv$iv = new ArrayList();
                $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    IndexedValue indexedValue = (IndexedValue)element$iv$iv;
                    boolean bl = false;
                    index = indexedValue.component1();
                    searchStack = (ItemStack)indexedValue.component2();
                    if (!(index < 36 && searchStack != null && searchStack.stackSize > stack.stackSize && (ItemStack.areItemsEqual(stack, searchStack) || searchStack.getItem().getClass().isAssignableFrom(stack.getItem().getClass()) || stack.getItem().getClass().isAssignableFrom(searchStack.getItem().getClass())))) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = (List)destination$iv$iv;
                boolean $i$f$maxByOrNull = false;
                iterator$iv = $this$maxByOrNull$iv.iterator();
                if (!iterator$iv.hasNext()) {
                    v2 = null;
                } else {
                    Object maxElem$iv = iterator$iv.next();
                    if (!iterator$iv.hasNext()) {
                        v2 = maxElem$iv;
                    } else {
                        IndexedValue it2 = (IndexedValue)maxElem$iv;
                        boolean bl = false;
                        int maxValue$iv = ((ItemStack)it2.getValue()).stackSize;
                        do {
                            e$iv = iterator$iv.next();
                            IndexedValue it3 = (IndexedValue)((Object)e$iv);
                            indexedValue = false;
                            int v$iv = ((ItemStack)it3.getValue()).stackSize;
                            if (maxValue$iv >= v$iv) continue;
                            maxElem$iv = e$iv;
                            maxValue$iv = v$iv;
                        } while (iterator$iv.hasNext());
                        v2 = maxElem$iv;
                    }
                }
                bestOption = v2;
                if (bestOption == null) continue;
                int index2 = bestOption.component1();
                ItemStack betterStack = (ItemStack)bestOption.component2();
                Intrinsics.checkNotNull(betterStack);
                INSTANCE.click(index2, slot - 36, 2, betterStack);
                break;
            }
            if (!Intrinsics.areEqual(string, "Merge")) continue;
            List<ItemStack> list = Refill.INSTANCE.getMc().thePlayer.inventoryContainer.getInventory();
            Intrinsics.checkNotNullExpressionValue(list, "getInventory(...)");
            Iterable index2 = CollectionsKt.withIndex((Iterable)list);
            $i$f$filter = false;
            iterator$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList();
            $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                IndexedValue indexedValue = (IndexedValue)element$iv$iv;
                boolean bl = false;
                index = indexedValue.component1();
                searchStack = (ItemStack)indexedValue.component2();
                if (!(index < 36 && searchStack != null && ItemStack.areItemsEqual(stack, searchStack))) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$filter$iv = (List)destination$iv$iv;
            boolean $i$f$minByOrNull = false;
            iterator$iv = $this$minByOrNull$iv.iterator();
            if (!iterator$iv.hasNext()) {
                v4 = null;
            } else {
                Object minElem$iv = iterator$iv.next();
                if (!iterator$iv.hasNext()) {
                    v4 = minElem$iv;
                } else {
                    IndexedValue it4 = (IndexedValue)minElem$iv;
                    boolean bl = false;
                    int minValue$iv = ((ItemStack)it4.getValue()).stackSize;
                    do {
                        e$iv = iterator$iv.next();
                        IndexedValue it5 = (IndexedValue)((Object)e$iv);
                        $i$a$-minByOrNull-Refill$onTick$1$bestOption$4 = false;
                        int v$iv = ((ItemStack)it5.getValue()).stackSize;
                        if (minValue$iv <= v$iv) continue;
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    } while (iterator$iv.hasNext());
                    v4 = minElem$iv;
                }
            }
            bestOption = v4;
            if (bestOption == null) continue;
            int otherSlot = bestOption.component1();
            ItemStack otherStack = (ItemStack)bestOption.component2();
            Intrinsics.checkNotNull(otherStack);
            INSTANCE.click(otherSlot, 0, 0, otherStack);
            INSTANCE.click(slot, 0, 0, stack);
            if (stack.stackSize + otherStack.stackSize <= stack.getMaxStackSize()) break;
            INSTANCE.click(otherSlot, 0, 0, otherStack);
            break;
        }
        if (INSTANCE.getSimulateInventory() && InventoryUtils.INSTANCE.getServerOpenInventory() && !(Refill.INSTANCE.getMc().currentScreen instanceof GuiInventory)) {
            InventoryUtils.INSTANCE.setServerOpenInventory(false);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Refill.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Refill.class, "minItemAge", "getMinItemAge()I", 0)), Reflection.property1(new PropertyReference1Impl(Refill.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Refill.class, "invOpen", "getInvOpen()Z", 0)), Reflection.property1(new PropertyReference1Impl(Refill.class, "simulateInventory", "getSimulateInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(Refill.class, "noMove", "getNoMove()Z", 0)), Reflection.property1(new PropertyReference1Impl(Refill.class, "noMoveAir", "getNoMoveAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(Refill.class, "noMoveGround", "getNoMoveGround()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Refill();
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 400, new IntRange(10, 1000), null, null, 24, null);
        minItemAge$delegate = Configurable.int$default(INSTANCE, "MinItemAge", 400, new IntRange(0, 1000), null, null, 24, null);
        object = new String[]{"Swap", "Merge"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Swap", null, 8, null);
        invOpen$delegate = Configurable.boolean$default(INSTANCE, "InvOpen", false, null, 4, null);
        simulateInventory$delegate = INSTANCE.boolean("SimulateInventory", false, Refill::simulateInventory_delegate$lambda$0);
        noMove$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveValue());
        noMoveAir$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveAirValue());
        noMoveGround$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveGroundValue());
        object = INSTANCE;
        Function1<GameTickEvent, Unit> action$iv = Refill::onTick$lambda$5;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
    }
}

