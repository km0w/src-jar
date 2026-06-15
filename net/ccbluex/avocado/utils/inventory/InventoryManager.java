/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.inventory;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.modules.combat.AutoArmor;
import net.ccbluex.avocado.features.module.modules.player.InventoryCleaner;
import net.ccbluex.avocado.features.module.modules.world.ChestStealer;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.inventory.Container;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010O\u001a\u00020\u001e2\b\b\u0002\u0010P\u001a\u00020\u001eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010)\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR$\u0010,\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u001e@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u00102\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\u001a\u0010:\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\u001a\u0010=\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b>\u00104\"\u0004\b?\u00106R\u001a\u0010@\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bA\u00104\"\u0004\bB\u00106R\u001a\u0010C\u001a\u00020%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bD\u00104\"\u0004\bE\u00106R\u0011\u0010F\u001a\u00020\u001e8F\u00a2\u0006\u0006\u001a\u0004\bG\u0010.R\u0010\u0010H\u001a\u00020IX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010JR\u0016\u0010K\u001a\u0004\u0018\u00010L8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bM\u0010N\u00a8\u0006Q"}, d2={"Lnet/ccbluex/avocado/utils/inventory/InventoryManager;", "Lnet/ccbluex/avocado/config/Configurable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "noMoveValue", "Lnet/ccbluex/avocado/config/BoolValue;", "getNoMoveValue", "()Lnet/ccbluex/avocado/config/BoolValue;", "noMoveAirValue", "getNoMoveAirValue", "noMoveGroundValue", "getNoMoveGroundValue", "invOpenValue", "getInvOpenValue", "simulateInventoryValue", "getSimulateInventoryValue", "autoCloseValue", "getAutoCloseValue", "postInventoryCloseDelayValue", "Lnet/ccbluex/avocado/config/IntValue;", "getPostInventoryCloseDelayValue", "()Lnet/ccbluex/avocado/config/IntValue;", "startDelayValue", "getStartDelayValue", "closeDelayValue", "getCloseDelayValue", "highlightSlotValue", "Lnet/ccbluex/avocado/config/Value;", "", "getHighlightSlotValue", "()Lnet/ccbluex/avocado/config/Value;", "backgroundColor", "Ljava/awt/Color;", "getBackgroundColor", "borderStrength", "", "getBorderStrength", "borderColor", "getBorderColor", "undetectableValue", "getUndetectableValue", "value", "hasScheduledInLastLoop", "getHasScheduledInLastLoop", "()Z", "setHasScheduledInLastLoop", "(Z)V", "canCloseInventory", "chestStealerCurrentSlot", "getChestStealerCurrentSlot", "()I", "setChestStealerCurrentSlot", "(I)V", "chestStealerLastSlot", "getChestStealerLastSlot", "setChestStealerLastSlot", "invCleanerCurrentSlot", "getInvCleanerCurrentSlot", "setInvCleanerCurrentSlot", "invCleanerLastSlot", "getInvCleanerLastSlot", "setInvCleanerLastSlot", "autoArmorCurrentSlot", "getAutoArmorCurrentSlot", "setAutoArmorCurrentSlot", "autoArmorLastSlot", "getAutoArmorLastSlot", "setAutoArmorLastSlot", "passedPostInventoryCloseDelay", "getPassedPostInventoryCloseDelay", "managerLoop", "", "Lkotlin/Unit;", "closingAction", "Ljava/lang/Runnable;", "getClosingAction", "()Ljava/lang/Runnable;", "canClickInventory", "closeWhenViolating", "Avocado"})
public final class InventoryManager
extends Configurable
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final InventoryManager INSTANCE = new InventoryManager();
    @NotNull
    private static final BoolValue noMoveValue = Configurable.boolean$default(INSTANCE, "NoMoveClicks", false, null, 4, null);
    @NotNull
    private static final BoolValue noMoveAirValue = INSTANCE.boolean("NoClicksInAir", false, InventoryManager::noMoveAirValue$lambda$0);
    @NotNull
    private static final BoolValue noMoveGroundValue = INSTANCE.boolean("NoClicksOnGround", true, InventoryManager::noMoveGroundValue$lambda$1);
    @NotNull
    private static final BoolValue invOpenValue = Configurable.boolean$default(INSTANCE, "InvOpen", false, null, 4, null);
    @NotNull
    private static final BoolValue simulateInventoryValue = INSTANCE.boolean("SimulateInventory", true, InventoryManager::simulateInventoryValue$lambda$2);
    @NotNull
    private static final BoolValue autoCloseValue = INSTANCE.boolean("AutoClose", false, InventoryManager::autoCloseValue$lambda$3);
    @NotNull
    private static final IntValue postInventoryCloseDelayValue = Configurable.int$default(INSTANCE, "PostInventoryCloseDelay", 0, new IntRange(0, 500), null, null, 24, null);
    @NotNull
    private static final IntValue startDelayValue = Configurable.int$default(INSTANCE, "StartDelay", 0, new IntRange(0, 500), null, InventoryManager::startDelayValue$lambda$4, 8, null);
    @NotNull
    private static final IntValue closeDelayValue = Configurable.int$default(INSTANCE, "CloseDelay", 0, new IntRange(0, 500), null, InventoryManager::closeDelayValue$lambda$5, 8, null);
    @NotNull
    private static final Value<Boolean> highlightSlotValue = Configurable.boolean$default(INSTANCE, "Highlight-Slot", false, null, 4, null).subjective();
    @NotNull
    private static final Value<Color> backgroundColor = Configurable.color$default((Configurable)INSTANCE, "BackgroundColor", new Color(128, 128, 128), false, InventoryManager::backgroundColor$lambda$6, 4, null).subjective();
    @NotNull
    private static final Value<Integer> borderStrength = Configurable.int$default(INSTANCE, "Border-Strength", 3, new IntRange(1, 5), null, InventoryManager::borderStrength$lambda$7, 8, null).subjective();
    @NotNull
    private static final Value<Color> borderColor = Configurable.color$default((Configurable)INSTANCE, "BorderColor", new Color(128, 128, 128), false, InventoryManager::borderColor$lambda$8, 4, null).subjective();
    @NotNull
    private static final BoolValue undetectableValue = Configurable.boolean$default(INSTANCE, "Undetectable", false, null, 4, null);
    private static boolean hasScheduledInLastLoop;
    private static boolean canCloseInventory;
    private static int chestStealerCurrentSlot;
    private static int chestStealerLastSlot;
    private static int invCleanerCurrentSlot;
    private static int invCleanerLastSlot;
    private static int autoArmorCurrentSlot;
    private static int autoArmorLastSlot;
    @NotNull
    private static final Unit managerLoop;

    private InventoryManager() {
        super("InventoryManager");
    }

    @NotNull
    public final BoolValue getNoMoveValue() {
        return noMoveValue;
    }

    @NotNull
    public final BoolValue getNoMoveAirValue() {
        return noMoveAirValue;
    }

    @NotNull
    public final BoolValue getNoMoveGroundValue() {
        return noMoveGroundValue;
    }

    @NotNull
    public final BoolValue getInvOpenValue() {
        return invOpenValue;
    }

    @NotNull
    public final BoolValue getSimulateInventoryValue() {
        return simulateInventoryValue;
    }

    @NotNull
    public final BoolValue getAutoCloseValue() {
        return autoCloseValue;
    }

    @NotNull
    public final IntValue getPostInventoryCloseDelayValue() {
        return postInventoryCloseDelayValue;
    }

    @NotNull
    public final IntValue getStartDelayValue() {
        return startDelayValue;
    }

    @NotNull
    public final IntValue getCloseDelayValue() {
        return closeDelayValue;
    }

    @NotNull
    public final Value<Boolean> getHighlightSlotValue() {
        return highlightSlotValue;
    }

    @NotNull
    public final Value<Color> getBackgroundColor() {
        return backgroundColor;
    }

    @NotNull
    public final Value<Integer> getBorderStrength() {
        return borderStrength;
    }

    @NotNull
    public final Value<Color> getBorderColor() {
        return borderColor;
    }

    @NotNull
    public final BoolValue getUndetectableValue() {
        return undetectableValue;
    }

    public final boolean getHasScheduledInLastLoop() {
        return hasScheduledInLastLoop;
    }

    public final void setHasScheduledInLastLoop(boolean value) {
        if (value) {
            canCloseInventory = true;
        }
        hasScheduledInLastLoop = value;
    }

    public final int getChestStealerCurrentSlot() {
        return chestStealerCurrentSlot;
    }

    public final void setChestStealerCurrentSlot(int n) {
        chestStealerCurrentSlot = n;
    }

    public final int getChestStealerLastSlot() {
        return chestStealerLastSlot;
    }

    public final void setChestStealerLastSlot(int n) {
        chestStealerLastSlot = n;
    }

    public final int getInvCleanerCurrentSlot() {
        return invCleanerCurrentSlot;
    }

    public final void setInvCleanerCurrentSlot(int n) {
        invCleanerCurrentSlot = n;
    }

    public final int getInvCleanerLastSlot() {
        return invCleanerLastSlot;
    }

    public final void setInvCleanerLastSlot(int n) {
        invCleanerLastSlot = n;
    }

    public final int getAutoArmorCurrentSlot() {
        return autoArmorCurrentSlot;
    }

    public final void setAutoArmorCurrentSlot(int n) {
        autoArmorCurrentSlot = n;
    }

    public final int getAutoArmorLastSlot() {
        return autoArmorLastSlot;
    }

    public final void setAutoArmorLastSlot(int n) {
        autoArmorLastSlot = n;
    }

    public final boolean getPassedPostInventoryCloseDelay() {
        return System.currentTimeMillis() - InventoryUtils.INSTANCE.getTimeSinceClosedInventory() >= (long)((Number)postInventoryCloseDelayValue.get()).intValue();
    }

    private final Runnable getClosingAction() {
        Object object;
        return !canCloseInventory ? null : (!((object = this.getMc().thePlayer) != null && (object = ((EntityPlayerSP)object).openContainer) != null ? ((Container)object).windowId == 0 : false) ? null : (this.getMc().currentScreen instanceof GuiInventory && (Boolean)invOpenValue.get() != false && (Boolean)autoCloseValue.get() != false ? InventoryManager::_get_closingAction_$lambda$9 : (!(this.getMc().currentScreen instanceof GuiInventory) && (Boolean)simulateInventoryValue.get() != false && InventoryUtils.INSTANCE.getServerOpenInventory() ? InventoryManager::_get_closingAction_$lambda$10 : null)));
    }

    public final boolean canClickInventory(boolean closeWhenViolating) {
        boolean bl;
        if (((Boolean)noMoveValue.get()).booleanValue() && PlayerExtensionKt.isMoving(this.getMc().thePlayer) && (MovementUtils.INSTANCE.getServerOnGround() ? ((Boolean)noMoveGroundValue.get()).booleanValue() : ((Boolean)noMoveAirValue.get()).booleanValue())) {
            if (closeWhenViolating) {
                InventoryUtils.INSTANCE.setServerOpenInventory(false);
            }
            bl = false;
        } else {
            bl = true;
        }
        return bl;
    }

    public static /* synthetic */ boolean canClickInventory$default(InventoryManager inventoryManager, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        return inventoryManager.canClickInventory(bl);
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

    private static final boolean noMoveAirValue$lambda$0() {
        return (Boolean)noMoveValue.get();
    }

    private static final boolean noMoveGroundValue$lambda$1() {
        return (Boolean)noMoveValue.get();
    }

    private static final boolean simulateInventoryValue$lambda$2() {
        return (Boolean)invOpenValue.get() == false;
    }

    private static final boolean autoCloseValue$lambda$3() {
        return (Boolean)invOpenValue.get();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean startDelayValue$lambda$4() {
        if ((Boolean)invOpenValue.get() != false) return true;
        if ((Boolean)simulateInventoryValue.get() == false) return false;
        return true;
    }

    private static final boolean closeDelayValue$lambda$5() {
        return ((Boolean)invOpenValue.get()).booleanValue() ? ((Boolean)autoCloseValue.get()).booleanValue() : ((Boolean)simulateInventoryValue.get()).booleanValue();
    }

    private static final boolean backgroundColor$lambda$6() {
        return highlightSlotValue.get();
    }

    private static final boolean borderStrength$lambda$7() {
        return highlightSlotValue.get();
    }

    private static final boolean borderColor$lambda$8() {
        return highlightSlotValue.get();
    }

    private static final void _get_closingAction_$lambda$9() {
        block0: {
            EntityPlayerSP entityPlayerSP = InventoryManager.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) break block0;
            entityPlayerSP.closeScreen();
        }
    }

    private static final void _get_closingAction_$lambda$10() {
        InventoryUtils.INSTANCE.setServerOpenInventory(false);
    }

    public static final /* synthetic */ void access$setCanCloseInventory$p(boolean bl) {
        canCloseInventory = bl;
    }

    public static final /* synthetic */ Runnable access$getClosingAction(InventoryManager $this) {
        return $this.getClosingAction();
    }

    static {
        chestStealerCurrentSlot = -1;
        chestStealerLastSlot = -1;
        invCleanerCurrentSlot = -1;
        invCleanerLastSlot = -1;
        autoArmorCurrentSlot = -1;
        autoArmorLastSlot = -1;
        ExtensionsKt.loopSequence$default(INSTANCE, Dispatchers.getDefault(), false, (byte)100, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;
            private /* synthetic */ Object L$0;

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        this.L$0 = $this$loopSequence;
                        this.label = 1;
                        v0 = ChestStealer.INSTANCE.stealFromChest(this);
                        if (v0 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        this.L$0 = $this$loopSequence;
                        this.label = 2;
                        v1 = AutoArmor.INSTANCE.equipFromHotbar(this);
                        if (v1 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl26
                    }
                    case 2: {
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl26:
                        // 2 sources

                        if (InventoryManager.canClickInventory$default(InventoryManager.INSTANCE, false, 1, null) && (!((Boolean)InventoryManager.INSTANCE.getInvOpenValue().get()).booleanValue() || InventoryManager.INSTANCE.getMc().currentScreen instanceof GuiInventory)) break;
                        this.L$0 = null;
                        this.label = 3;
                        v2 = DelayKt.delay(50L, this);
                        if (v2 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl36
                    }
                    case 3: {
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl36:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                InventoryManager.access$setCanCloseInventory$p(false);
                this.L$0 = $this$loopSequence;
                this.label = 4;
                v3 = AutoArmor.INSTANCE.equipFromInventory(this);
                if (v3 == var5_2) {
                    return var5_2;
                }
                ** GOTO lbl49
                {
                    case 4: {
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v3 = $result;
lbl49:
                        // 2 sources

                        this.L$0 = $this$loopSequence;
                        this.label = 5;
                        v4 = InventoryCleaner.INSTANCE.repairEquipment(this);
                        if (v4 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl59
                    }
                    case 5: {
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v4 = $result;
lbl59:
                        // 2 sources

                        this.L$0 = $this$loopSequence;
                        this.label = 6;
                        v5 = InventoryCleaner.INSTANCE.mergeStacks(this);
                        if (v5 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl69
                    }
                    case 6: {
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v5 = $result;
lbl69:
                        // 2 sources

                        this.L$0 = $this$loopSequence;
                        this.label = 7;
                        v6 = InventoryCleaner.INSTANCE.sortHotbar(this);
                        if (v6 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl79
                    }
                    case 7: {
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v6 = $result;
lbl79:
                        // 2 sources

                        this.L$0 = $this$loopSequence;
                        this.label = 8;
                        v7 = InventoryCleaner.INSTANCE.dropGarbage(this);
                        if (v7 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl89
                    }
                    case 8: {
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v7 = $result;
lbl89:
                        // 2 sources

                        v8 = InventoryManager.access$getClosingAction(InventoryManager.INSTANCE);
                        if (v8 != null) break;
                        $i$a$-run-InventoryManager$managerLoop$1$action$1 = false;
                        this.L$0 = null;
                        this.label = 9;
                        v9 = DelayKt.delay(50L, this);
                        if (v9 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl102
                    }
                    case 9: {
                        $i$a$-run-InventoryManager$managerLoop$1$action$1 = false;
                        ResultKt.throwOnFailure($result);
                        v9 = $result;
lbl102:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                action = v8;
                this.L$0 = action;
                this.label = 10;
                v10 = DelayKt.delay(((Number)InventoryManager.INSTANCE.getCloseDelayValue().get()).intValue(), this);
                if (v10 == var5_2) {
                    return var5_2;
                }
                ** GOTO lbl114
                {
                    case 10: {
                        action = (Runnable)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v10 = $result;
lbl114:
                        // 2 sources

                        if (!InventoryManager.INSTANCE.getHasScheduledInLastLoop()) {
                            action.run();
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 2, null);
        managerLoop = Unit.INSTANCE;
    }
}

