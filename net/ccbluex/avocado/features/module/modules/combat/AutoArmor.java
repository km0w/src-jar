/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.AutoArmor;
import net.ccbluex.avocado.features.module.modules.player.InventoryCleaner;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.inventory.ArmorComparator;
import net.ccbluex.avocado.utils.inventory.ArmorSet;
import net.ccbluex.avocado.utils.inventory.InventoryManager;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.EntityLiving;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010I\u001a\u00020JH\u0086@\u00a2\u0006\u0002\u0010KJ\u000e\u0010L\u001a\u00020JH\u0086@\u00a2\u0006\u0002\u0010KJ\u001d\u0010M\u001a\u00020J2\b\u0010N\u001a\u0004\u0018\u00010\u000b2\u0006\u0010O\u001a\u00020P\u00a2\u0006\u0002\u0010QJ\u0006\u0010R\u001a\u00020\u0011J\u0018\u0010S\u001a\u00020\u00112\b\b\u0002\u0010T\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010UJ0\u0010V\u001a\u00020J2\u0006\u0010W\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u000b2\b\b\u0002\u0010Z\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010[R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001a\u0010\rR\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001d\u0010\u0013R\u001b\u0010\u001f\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b \u0010\rR\u001b\u0010\"\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u000f\u001a\u0004\b#\u0010\rR\u001b\u0010%\u001a\u00020\u00118FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u0015\u001a\u0004\b&\u0010\u0013R\u001b\u0010(\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u0015\u001a\u0004\b)\u0010\u0013R\u001b\u0010+\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u0015\u001a\u0004\b,\u0010\u0013R\u001b\u0010.\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b/\u0010\u0013R\u001b\u00101\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\u0015\u001a\u0004\b2\u0010\u0013R\u001b\u00104\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\u0015\u001a\u0004\b5\u0010\u0013R\u001b\u00107\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\u0015\u001a\u0004\b8\u0010\u0013R\u001b\u0010:\u001a\u00020\u00118FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b;\u0010\u0013R\u001b\u0010>\u001a\u00020?8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010=\u001a\u0004\b@\u0010AR\u001b\u0010C\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010=\u001a\u0004\bD\u0010\rR\u001b\u0010F\u001a\u00020?8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010=\u001a\u0004\bG\u0010A\u00a8\u0006\\"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoArmor;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "delay", "Lkotlin/ranges/IntRange;", "getDelay", "()Lkotlin/ranges/IntRange;", "delay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "minItemAge", "", "getMinItemAge", "()I", "minItemAge$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "invOpen", "", "getInvOpen", "()Z", "invOpen$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "simulateInventory", "getSimulateInventory", "simulateInventory$delegate", "postInventoryCloseDelay", "getPostInventoryCloseDelay", "postInventoryCloseDelay$delegate", "autoClose", "getAutoClose", "autoClose$delegate", "startDelay", "getStartDelay", "startDelay$delegate", "closeDelay", "getCloseDelay", "closeDelay$delegate", "smartSwap", "getSmartSwap", "smartSwap$delegate", "noMove", "getNoMove", "noMove$delegate", "noMoveAir", "getNoMoveAir", "noMoveAir$delegate", "noMoveGround", "getNoMoveGround", "noMoveGround$delegate", "hotbar", "getHotbar", "hotbar$delegate", "delayedSlotSwitch", "getDelayedSlotSwitch", "delayedSlotSwitch$delegate", "notInContainers", "getNotInContainers", "notInContainers$delegate", "highlightSlot", "getHighlightSlot", "highlightSlot$delegate", "Lnet/ccbluex/avocado/config/Value;", "backgroundColor", "Ljava/awt/Color;", "getBackgroundColor", "()Ljava/awt/Color;", "backgroundColor$delegate", "borderStrength", "getBorderStrength", "borderStrength$delegate", "borderColor", "getBorderColor", "borderColor$delegate", "equipFromHotbar", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "equipFromInventory", "equipFromHotbarInChest", "hotbarIndex", "stack", "Lnet/minecraft/item/ItemStack;", "(Ljava/lang/Integer;Lnet/minecraft/item/ItemStack;)V", "canEquipFromChest", "shouldOperate", "onlyHotbar", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "click", "slot", "button", "mode", "allowDuplicates", "(IIIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoArmor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoArmor.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoArmor\n+ 2 TickedActions.kt\nnet/ccbluex/avocado/utils/timing/TickedActions\n*L\n1#1,301:1\n61#2,8:302\n*S KotlinDebug\n*F\n+ 1 AutoArmor.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoArmor\n*L\n295#1:302,8\n*E\n"})
public final class AutoArmor
extends Module {
    @NotNull
    public static final AutoArmor INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntRangeValue delay$delegate;
    @NotNull
    private static final IntValue minItemAge$delegate;
    @NotNull
    private static final BoolValue invOpen$delegate;
    @NotNull
    private static final BoolValue simulateInventory$delegate;
    @NotNull
    private static final IntValue postInventoryCloseDelay$delegate;
    @NotNull
    private static final BoolValue autoClose$delegate;
    @NotNull
    private static final IntValue startDelay$delegate;
    @NotNull
    private static final IntValue closeDelay$delegate;
    @NotNull
    private static final BoolValue smartSwap$delegate;
    @NotNull
    private static final BoolValue noMove$delegate;
    @NotNull
    private static final BoolValue noMoveAir$delegate;
    @NotNull
    private static final BoolValue noMoveGround$delegate;
    @NotNull
    private static final BoolValue hotbar$delegate;
    @NotNull
    private static final BoolValue delayedSlotSwitch$delegate;
    @NotNull
    private static final BoolValue notInContainers$delegate;
    @NotNull
    private static final Value highlightSlot$delegate;
    @NotNull
    private static final Value backgroundColor$delegate;
    @NotNull
    private static final Value borderStrength$delegate;
    @NotNull
    private static final Value borderColor$delegate;

    private AutoArmor() {
        super("AutoArmor", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final IntRange getDelay() {
        return (IntRange)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getMinItemAge() {
        return ((Number)minItemAge$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final boolean getInvOpen() {
        return (Boolean)invOpen$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getSimulateInventory() {
        return (Boolean)simulateInventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final int getPostInventoryCloseDelay() {
        return ((Number)postInventoryCloseDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final boolean getAutoClose() {
        return (Boolean)autoClose$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final int getStartDelay() {
        return ((Number)startDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final int getCloseDelay() {
        return ((Number)closeDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    public final boolean getSmartSwap() {
        return (Boolean)smartSwap$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final boolean getNoMove() {
        return (Boolean)noMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getNoMoveAir() {
        return (Boolean)noMoveAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getNoMoveGround() {
        return (Boolean)noMoveGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getHotbar() {
        return (Boolean)hotbar$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final boolean getDelayedSlotSwitch() {
        return (Boolean)delayedSlotSwitch$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    private final boolean getNotInContainers() {
        return (Boolean)notInContainers$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    public final boolean getHighlightSlot() {
        return (Boolean)highlightSlot$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15]);
    }

    @NotNull
    public final Color getBackgroundColor() {
        return (Color)backgroundColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16]);
    }

    public final int getBorderStrength() {
        return ((Number)borderStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17])).intValue();
    }

    @NotNull
    public final Color getBorderColor() {
        return (Color)borderColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18]);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object equipFromHotbar(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof equipFromHotbar.1)) ** GOTO lbl-1000
        var14_2 = $completion;
        if ((var14_2.label & -2147483648) != 0) {
            var14_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ AutoArmor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.equipFromHotbar(this);
                }
            };
        }
        $result = $continuation.result;
        var15_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.shouldOperate(true, $continuation);
                if (v0 == var15_4) {
                    return var15_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    InventoryManager.INSTANCE.setAutoArmorCurrentSlot(-1);
                    InventoryManager.INSTANCE.setAutoArmorLastSlot(-1);
                    return Unit.INSTANCE;
                }
                v1 = this.getMc().thePlayer;
                if (v1 == null) {
                    return Unit.INSTANCE;
                }
                thePlayer = v1;
                hasClickedHotbar = 0;
                $continuation.L$0 = this;
                $continuation.L$1 = thePlayer;
                $continuation.I$0 = hasClickedHotbar;
                $continuation.label = 2;
                v2 = BuildersKt.withContext(Dispatchers.getMain(), (Function2)new Function2<CoroutineScope, Continuation<? super List<? extends ItemStack>>, Object>(thePlayer, null){
                    int label;
                    final /* synthetic */ EntityPlayerSP $thePlayer;
                    {
                        this.$thePlayer = $thePlayer;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void $this$mapTo$iv$iv;
                                ResultKt.throwOnFailure(object);
                                List<Slot> list = this.$thePlayer.openContainer.inventorySlots;
                                Intrinsics.checkNotNullExpressionValue(list, "inventorySlots");
                                Iterable $this$map$iv = list;
                                boolean $i$f$map = false;
                                Iterable iterable = $this$map$iv;
                                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                boolean $i$f$mapTo = false;
                                for (T item$iv$iv : $this$mapTo$iv$iv) {
                                    void it;
                                    Slot slot = (Slot)item$iv$iv;
                                    Collection collection = destination$iv$iv;
                                    boolean bl = false;
                                    collection.add(it.getStack());
                                }
                                return (List)destination$iv$iv;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super List<ItemStack>> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }, $continuation);
                if (v2 == var15_4) {
                    return var15_4;
                }
                ** GOTO lbl45
            }
            case 2: {
                hasClickedHotbar = $continuation.I$0;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v2 = $result;
lbl45:
                // 2 sources

                stacks = (List)v2;
                v3 = ArmorComparator.getBestArmorSet$default(ArmorComparator.INSTANCE, stacks, null, 2, null);
                if (v3 == null) {
                    return Unit.INSTANCE;
                }
                bestArmorSet = v3;
                armorType = 0;
lbl51:
                // 2 sources

                while (armorType < 4) {
                    if (bestArmorSet.get(armorType) != null) {
                        index = var7_10.component1();
                        stack = var7_10.component2();
                        v4 = index;
                        if (v4 == null || (v4 = InventoryUtils.INSTANCE.toHotbarIndex(v4, stacks.size())) == null) {
                        } else {
                            hotbarIndex = v4;
                            if (!TickedActions.INSTANCE.isTicked(this, index) && !TickedActions.INSTANCE.isTicked(this, armorType + 5) && ItemUtilsKt.hasItemAgePassed(stack, this.getMinItemAge()) && thePlayer.inventory.armorInventory[armorPos = EntityLiving.getArmorPosition(stack) - 1] == null) {
                                hasClickedHotbar = 1;
                                equippingAction = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, equipFromHotbar$lambda$2(int net.minecraft.item.ItemStack net.minecraft.client.entity.EntityPlayerSP int ), ()Lkotlin/Unit;)((int)hotbarIndex, (ItemStack)stack, (EntityPlayerSP)thePlayer, (int)armorPos);
                                TickedActions.nextTick$default(TickedActions.INSTANCE, this, 0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, equipFromHotbar$lambda$3(kotlin.jvm.functions.Function0 ), ()V)(equippingAction), 3, null);
                                if (this.getDelayedSlotSwitch()) {
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = thePlayer;
                                    $continuation.L$2 = stacks;
                                    $continuation.L$3 = bestArmorSet;
                                    $continuation.I$0 = hasClickedHotbar;
                                    $continuation.I$1 = armorType;
                                    $continuation.label = 3;
                                    v5 = DelayKt.delay(RangesKt.random(this.getDelay(), (Random)Random.Default), $continuation);
                                    if (v5 == var15_4) {
                                        return var15_4;
                                    }
                                }
                            }
                        }
                    }
                    ** GOTO lbl86
                }
                break;
            }
            case 3: {
                armorType = $continuation.I$1;
                hasClickedHotbar = $continuation.I$0;
                bestArmorSet = (ArmorSet)$continuation.L$3;
                stacks = (List)$continuation.L$2;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v5 = $result;
lbl86:
                // 3 sources

                ++armorType;
                ** GOTO lbl51
            }
        }
        $continuation.L$0 = this;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.I$0 = hasClickedHotbar;
        $continuation.label = 4;
        v6 = DelayKt.delay(RangesKt.random(this.getDelay(), (Random)Random.Default), $continuation);
        if (v6 == var15_4) {
            return var15_4;
        }
        ** GOTO lbl103
        {
            case 4: {
                hasClickedHotbar = $continuation.I$0;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v6 = $result;
lbl103:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.I$0 = hasClickedHotbar;
                $continuation.label = 5;
                v7 = TickedActions.INSTANCE.awaitTicked(this, $continuation);
                if (v7 == var15_4) {
                    return var15_4;
                }
                ** GOTO lbl115
            }
            case 5: {
                hasClickedHotbar = $continuation.I$0;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v7 = $result;
lbl115:
                // 2 sources

                if (hasClickedHotbar != 0) {
                    TickedActions.nextTick$default(TickedActions.INSTANCE, this, 0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, equipFromHotbar$lambda$4(), ()V)(), 3, null);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object equipFromInventory(@NotNull Continuation<? super Unit> $completion) {
        block34: {
            if (!($completion instanceof equipFromInventory.1)) ** GOTO lbl-1000
            var11_2 = $completion;
            if ((var11_2.label & -2147483648) != 0) {
                var11_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int I$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ AutoArmor this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.equipFromInventory(this);
                    }
                };
            }
            $result = $continuation.result;
            var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure($result);
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = AutoArmor.shouldOperate$default(this, false, $continuation, 1, null);
                    if (v0 == var12_4) {
                        return var12_4;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    this = (AutoArmor)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) {
                        InventoryManager.INSTANCE.setAutoArmorCurrentSlot(-1);
                        InventoryManager.INSTANCE.setAutoArmorLastSlot(-1);
                        return Unit.INSTANCE;
                    }
                    v1 = this.getMc().thePlayer;
                    if (v1 == null) {
                        return Unit.INSTANCE;
                    }
                    thePlayer = v1;
                    armorType = 0;
lbl31:
                    // 2 sources

                    while (armorType < 4) {
                        $continuation.L$0 = this;
                        $continuation.L$1 = thePlayer;
                        $continuation.I$0 = armorType;
                        $continuation.label = 2;
                        v2 = AutoArmor.shouldOperate$default(this, false, $continuation, 1, null);
                        if (v2 == var12_4) {
                            return var12_4;
                        }
                        ** GOTO lbl47
                    }
                    break;
                }
                case 2: {
                    armorType = $continuation.I$0;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (AutoArmor)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v2 = $result;
lbl47:
                    // 2 sources

                    if (!((Boolean)v2).booleanValue()) {
                        InventoryManager.INSTANCE.setAutoArmorCurrentSlot(-1);
                        InventoryManager.INSTANCE.setAutoArmorLastSlot(-1);
                        return Unit.INSTANCE;
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.I$0 = armorType;
                    $continuation.label = 3;
                    v3 = BuildersKt.withContext(Dispatchers.getMain(), (Function2)new Function2<CoroutineScope, Continuation<? super List<? extends ItemStack>>, Object>(thePlayer, null){
                        int label;
                        final /* synthetic */ EntityPlayerSP $thePlayer;
                        {
                            this.$thePlayer = $thePlayer;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object object) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void $this$mapTo$iv$iv;
                                    ResultKt.throwOnFailure(object);
                                    List<Slot> list = this.$thePlayer.openContainer.inventorySlots;
                                    Intrinsics.checkNotNullExpressionValue(list, "inventorySlots");
                                    Iterable $this$map$iv = list;
                                    boolean $i$f$map = false;
                                    Iterable iterable = $this$map$iv;
                                    Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                    boolean $i$f$mapTo = false;
                                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                                        void it;
                                        Slot slot = (Slot)item$iv$iv;
                                        Collection collection = destination$iv$iv;
                                        boolean bl = false;
                                        collection.add(it.getStack());
                                    }
                                    return (List)destination$iv$iv;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super List<ItemStack>> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }, $continuation);
                    if (v3 == var12_4) {
                        return var12_4;
                    }
                    ** GOTO lbl65
                }
                case 3: {
                    armorType = $continuation.I$0;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (AutoArmor)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v3 = $result;
lbl65:
                    // 2 sources

                    if (ArmorComparator.getBestArmorSet$default(ArmorComparator.INSTANCE, stacks = (List)v3, null, 2, null) != null && armorSet.get(armorType) != null) {
                        index = var6_9.component1();
                        stack = var6_9.component2();
                        v4 = index;
                        if (v4 != null) {
                            v4.intValue();
                            if (!TickedActions.INSTANCE.isTicked(this, index) && !TickedActions.INSTANCE.isTicked(this, armorType + 5) && ItemUtilsKt.hasItemAgePassed(stack, this.getMinItemAge()) && !InventoryCleaner.INSTANCE.canBeRepairedWithOther(stack, stacks)) {
                                InventoryManager.INSTANCE.setAutoArmorCurrentSlot(index);
                                var9_12 = (ItemStack)stacks.get(armorType + 5);
                                if (Intrinsics.areEqual(var9_12, stack)) {
                                    InventoryManager.INSTANCE.setAutoArmorCurrentSlot(-1);
                                    InventoryManager.INSTANCE.setAutoArmorLastSlot(-1);
                                } else {
                                    if (var9_12 != null) break;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = thePlayer;
                                    $continuation.I$0 = armorType;
                                    $continuation.label = 4;
                                    v5 = AutoArmor.click$default(this, index, 0, 1, false, $continuation, 8, null);
                                    if (v5 == var12_4) {
                                        return var12_4;
                                    }
                                }
                            }
                        }
                    }
                    ** GOTO lbl170
                }
                case 4: {
                    armorType = $continuation.I$0;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (AutoArmor)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v5 = $result;
                    ** GOTO lbl170
                }
            }
            if (!this.getSmartSwap()) break block34;
            $continuation.L$0 = this;
            $continuation.L$1 = thePlayer;
            $continuation.I$0 = armorType;
            $continuation.label = 5;
            v6 = AutoArmor.click$default(this, index, 0, 0, false, $continuation, 8, null);
            if (v6 == var12_4) {
                return var12_4;
            }
            ** GOTO lbl109
            {
                case 5: {
                    armorType = $continuation.I$0;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (AutoArmor)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v6 = $result;
lbl109:
                    // 2 sources

                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.I$0 = armorType;
                    $continuation.label = 6;
                    v7 = AutoArmor.click$default(this, armorType + 5, 0, 0, false, $continuation, 8, null);
                    if (v7 == var12_4) {
                        return var12_4;
                    }
                    ** GOTO lbl123
                }
                case 6: {
                    armorType = $continuation.I$0;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (AutoArmor)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v7 = $result;
lbl123:
                    // 2 sources

                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.I$0 = armorType;
                    $continuation.label = 7;
                    v8 = AutoArmor.click$default(this, -999, 0, 0, false, $continuation, 8, null);
                    if (v8 == var12_4) {
                        return var12_4;
                    }
                    ** GOTO lbl170
                }
                case 7: {
                    armorType = $continuation.I$0;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (AutoArmor)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v8 = $result;
                    ** GOTO lbl170
                }
            }
        }
        $continuation.L$0 = this;
        $continuation.L$1 = thePlayer;
        $continuation.L$2 = index;
        $continuation.I$0 = armorType;
        $continuation.label = 8;
        v9 = AutoArmor.click$default(this, armorType + 5, 0, 4, false, $continuation, 8, null);
        if (v9 == var12_4) {
            return var12_4;
        }
        ** GOTO lbl155
        {
            case 8: {
                armorType = $continuation.I$0;
                index = (Integer)$continuation.L$2;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v9 = $result;
lbl155:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = thePlayer;
                $continuation.L$2 = null;
                $continuation.I$0 = armorType;
                $continuation.label = 9;
                v10 = AutoArmor.click$default(this, index, 0, 1, false, $continuation, 8, null);
                if (v10 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl170
            }
            case 9: {
                armorType = $continuation.I$0;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v10 = $result;
lbl170:
                // 7 sources

                ++armorType;
                ** GOTO lbl31
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.label = 10;
        v11 = TickedActions.INSTANCE.awaitTicked(this, $continuation);
        if (v11 == var12_4) {
            return var12_4;
        }
        ** GOTO lbl182
        {
            case 10: {
                ResultKt.throwOnFailure($result);
                v11 = $result;
lbl182:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final void equipFromHotbarInChest(@Nullable Integer hotbarIndex, @NotNull ItemStack stack) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        if (hotbarIndex == null || !this.canEquipFromChest()) {
            InventoryManager.INSTANCE.setAutoArmorCurrentSlot(-1);
            InventoryManager.INSTANCE.setAutoArmorLastSlot(-1);
            return;
        }
        InventoryManager.INSTANCE.setAutoArmorCurrentSlot(hotbarIndex);
        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, hotbarIndex, null, true, false, true, 4, null);
        PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(stack), false, 2, null);
    }

    public final boolean canEquipFromChest() {
        return this.handleEvents() && this.getHotbar() && !this.getNotInContainers();
    }

    /*
     * Unable to fully structure code
     */
    private final Object shouldOperate(boolean var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof shouldOperate.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutoArmor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AutoArmor.access$shouldOperate(this.this$0, false, this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
lbl13:
                // 2 sources

                while (true) {
                    if (!this.handleEvents()) {
                        return Boxing.boxBoolean(false);
                    }
                    if (!InventoryManager.INSTANCE.getPassedPostInventoryCloseDelay()) {
                        return Boxing.boxBoolean(false);
                    }
                    v0 = this.getMc().playerController;
                    if (!(v0 != null && (v0 = v0.getCurrentGameType()) != null ? v0.isSurvivalOrAdventure() : false)) {
                        return Boxing.boxBoolean(false);
                    }
                    v1 = this.getMc().thePlayer;
                    if (!((v1 != null && (v1 = v1.openContainer) != null ? v1.windowId == 0 : false) || onlyHotbar && !this.getNotInContainers())) {
                        return Boxing.boxBoolean(false);
                    }
                    if (onlyHotbar) {
                        return Boxing.boxBoolean(this.getHotbar());
                    }
                    if (this.getInvOpen() && !(this.getMc().currentScreen instanceof GuiInventory)) {
                        return Boxing.boxBoolean(false);
                    }
                    if (InventoryManager.INSTANCE.canClickInventory(true)) {
                        return Boxing.boxBoolean(true);
                    }
                    $continuation.L$0 = this;
                    $continuation.Z$0 = onlyHotbar;
                    $continuation.label = 1;
                    v2 = DelayKt.delay(50L, $continuation);
                    if (v2 != var5_5) continue;
                    return var5_5;
                }
            }
            case 1: {
                onlyHotbar = $continuation.Z$0;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v2 = $result;
                ** continue;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object shouldOperate$default(AutoArmor autoArmor, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        return autoArmor.shouldOperate(bl, continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object click(int var1_1, int var2_2, int var3_3, boolean var4_4, Continuation<? super Unit> $completion) {
        if (!($completion instanceof click.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                int I$1;
                int I$2;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutoArmor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AutoArmor.access$click(this.this$0, 0, 0, 0, false, this);
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $continuation.L$0 = this;
                $continuation.I$0 = slot;
                $continuation.I$1 = button;
                $continuation.I$2 = mode;
                $continuation.Z$0 = allowDuplicates;
                $continuation.label = 1;
                v0 = AutoArmor.shouldOperate$default(this, false, $continuation, 1, null);
                if (v0 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                allowDuplicates = $continuation.Z$0;
                mode = $continuation.I$2;
                button = $continuation.I$1;
                slot = $continuation.I$0;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl30:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    return Unit.INSTANCE;
                }
                if (this.getSimulateInventory() || this.getInvOpen()) {
                    InventoryUtils.INSTANCE.setServerOpenInventory(true);
                }
                if (InventoryUtils.INSTANCE.isFirstInventoryClick()) {
                    InventoryUtils.INSTANCE.setFirstInventoryClick(false);
                    $continuation.L$0 = this;
                    $continuation.I$0 = slot;
                    $continuation.I$1 = button;
                    $continuation.I$2 = mode;
                    $continuation.Z$0 = allowDuplicates;
                    $continuation.label = 2;
                    v1 = DelayKt.delay(this.getStartDelay(), $continuation);
                    if (v1 == var11_8) {
                        return var11_8;
                    }
                }
                ** GOTO lbl54
            }
            case 2: {
                allowDuplicates = $continuation.Z$0;
                mode = $continuation.I$2;
                button = $continuation.I$1;
                slot = $continuation.I$0;
                this = (AutoArmor)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v1 = $result;
lbl54:
                // 2 sources

                $this$iv = TickedActions.INSTANCE;
                windowId$iv = ((Module)this).getMc().thePlayer.openContainer.windowId;
                $i$f$clickNextTick = false;
                $this$iv.nextTick(this, slot, allowDuplicates != false, new Runnable(this, windowId$iv, slot, button, mode){
                    final /* synthetic */ Module $this_clickNextTick;
                    final /* synthetic */ int $windowId;
                    final /* synthetic */ int $slot;
                    final /* synthetic */ int $button;
                    final /* synthetic */ int $mode;
                    {
                        this.$this_clickNextTick = $receiver;
                        this.$windowId = $windowId;
                        this.$slot = $slot;
                        this.$button = $button;
                        this.$mode = $mode;
                    }

                    public final void run() {
                        ItemStack newStack;
                        PlayerControllerMP playerControllerMP = this.$this_clickNextTick.getMc().playerController;
                        ItemStack itemStack = newStack = playerControllerMP != null ? playerControllerMP.windowClick(this.$windowId, this.$slot, this.$button, this.$mode, this.$this_clickNextTick.getMc().thePlayer) : null;
                        boolean bl = false;
                    }
                });
                InventoryManager.INSTANCE.setHasScheduledInLastLoop(true);
                $continuation.L$0 = null;
                $continuation.label = 3;
                v2 = DelayKt.delay(RangesKt.random(this.getDelay(), (Random)Random.Default), $continuation);
                if (v2 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl70
            }
            case 3: {
                ResultKt.throwOnFailure($result);
                v2 = $result;
lbl70:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object click$default(AutoArmor autoArmor, int n, int n2, int n3, boolean bl, Continuation continuation, int n4, Object object) {
        if ((n4 & 8) != 0) {
            bl = false;
        }
        return autoArmor.click(n, n2, n3, bl, continuation);
    }

    private static final boolean delayedSlotSwitch_delegate$lambda$0() {
        return INSTANCE.getHotbar();
    }

    private static final boolean notInContainers_delegate$lambda$1() {
        return INSTANCE.getHotbar();
    }

    private static final Unit equipFromHotbar$lambda$2(int $hotbarIndex, ItemStack $stack, EntityPlayerSP $thePlayer, int $armorPos) {
        InventoryManager.INSTANCE.setAutoArmorCurrentSlot($hotbarIndex);
        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, $hotbarIndex, null, true, false, true, 4, null);
        PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement($stack), false, 2, null);
        $thePlayer.inventory.armorInventory[$armorPos] = $stack;
        $thePlayer.inventory.mainInventory[$hotbarIndex] = null;
        return Unit.INSTANCE;
    }

    private static final void equipFromHotbar$lambda$3(Function0 $tmp0) {
        $tmp0.invoke();
    }

    private static final void equipFromHotbar$lambda$4() {
        SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, INSTANCE, false, 2, null);
    }

    public static final /* synthetic */ Object access$shouldOperate(AutoArmor $this, boolean onlyHotbar, Continuation $completion) {
        return $this.shouldOperate(onlyHotbar, $completion);
    }

    public static final /* synthetic */ Object access$click(AutoArmor $this, int slot, int button, int mode, boolean allowDuplicates, Continuation $completion) {
        return $this.click(slot, button, mode, allowDuplicates, $completion);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "delay", "getDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "minItemAge", "getMinItemAge()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "invOpen", "getInvOpen()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "simulateInventory", "getSimulateInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "postInventoryCloseDelay", "getPostInventoryCloseDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "autoClose", "getAutoClose()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "startDelay", "getStartDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "closeDelay", "getCloseDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "smartSwap", "getSmartSwap()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "noMove", "getNoMove()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "noMoveAir", "getNoMoveAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "noMoveGround", "getNoMoveGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "hotbar", "getHotbar()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "delayedSlotSwitch", "getDelayedSlotSwitch()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "notInContainers", "getNotInContainers()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "highlightSlot", "getHighlightSlot()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "backgroundColor", "getBackgroundColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "borderStrength", "getBorderStrength()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoArmor.class, "borderColor", "getBorderColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new AutoArmor();
        delay$delegate = Configurable.intRange$default(INSTANCE, "Delay", new IntRange(50, 50), new IntRange(0, 1000), null, null, 24, null);
        minItemAge$delegate = Configurable.int$default(INSTANCE, "MinItemAge", 0, new IntRange(0, 2000), null, null, 24, null);
        invOpen$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getInvOpenValue());
        simulateInventory$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getSimulateInventoryValue());
        postInventoryCloseDelay$delegate = (IntValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getPostInventoryCloseDelayValue());
        autoClose$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getAutoCloseValue());
        startDelay$delegate = (IntValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getStartDelayValue());
        closeDelay$delegate = (IntValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getCloseDelayValue());
        smartSwap$delegate = Configurable.boolean$default(INSTANCE, "SmartSwap", true, null, 4, null);
        noMove$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveValue());
        noMoveAir$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveAirValue());
        noMoveGround$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveGroundValue());
        hotbar$delegate = Configurable.boolean$default(INSTANCE, "Hotbar", true, null, 4, null);
        delayedSlotSwitch$delegate = INSTANCE.boolean("DelayedSlotSwitch", true, AutoArmor::delayedSlotSwitch_delegate$lambda$0);
        notInContainers$delegate = INSTANCE.boolean("NotInContainers", false, AutoArmor::notInContainers_delegate$lambda$1);
        highlightSlot$delegate = INSTANCE.unaryPlus(InventoryManager.INSTANCE.getHighlightSlotValue());
        backgroundColor$delegate = INSTANCE.unaryPlus(InventoryManager.INSTANCE.getBorderColor());
        borderStrength$delegate = INSTANCE.unaryPlus(InventoryManager.INSTANCE.getBorderStrength());
        borderColor$delegate = INSTANCE.unaryPlus(InventoryManager.INSTANCE.getBorderColor());
    }
}

