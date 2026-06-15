/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0013R\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001d\u0010\u0013R\u001b\u0010\u001f\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b \u0010\rR\u001b\u0010\"\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b#\u0010\u0013R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u000e\u0010+\u001a\u00020,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u00100\u001a\u00020&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u0010(R\u0013\u00102\u001a\u000203\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105\u00a8\u00067"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoSoup;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "health", "", "getHealth", "()F", "health$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "openInventory", "", "getOpenInventory", "()Z", "openInventory$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "startDelay", "getStartDelay", "startDelay$delegate", "autoClose", "getAutoClose", "autoClose$delegate", "autoCloseNoSoup", "getAutoCloseNoSoup", "autoCloseNoSoup$delegate", "autoCloseDelay", "getAutoCloseDelay", "autoCloseDelay$delegate", "simulateInventory", "getSimulateInventory", "simulateInventory$delegate", "bowl", "", "getBowl", "()Ljava/lang/String;", "bowl$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "timer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "startTimer", "closeTimer", "canCloseInventory", "tag", "getTag", "onGameTick", "", "getOnGameTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoSoup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoSoup.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoSoup\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,151:1\n22#2,7:152\n*S KotlinDebug\n*F\n+ 1 AutoSoup.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoSoup\n*L\n51#1:152,7\n*E\n"})
public final class AutoSoup
extends Module {
    @NotNull
    public static final AutoSoup INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue health$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final BoolValue openInventory$delegate;
    @NotNull
    private static final IntValue startDelay$delegate;
    @NotNull
    private static final BoolValue autoClose$delegate;
    @NotNull
    private static final BoolValue autoCloseNoSoup$delegate;
    @NotNull
    private static final IntValue autoCloseDelay$delegate;
    @NotNull
    private static final BoolValue simulateInventory$delegate;
    @NotNull
    private static final ListValue bowl$delegate;
    @NotNull
    private static final MSTimer timer;
    @NotNull
    private static final MSTimer startTimer;
    @NotNull
    private static final MSTimer closeTimer;
    private static boolean canCloseInventory;
    @NotNull
    private static final Unit onGameTick;

    private AutoSoup() {
        super("AutoSoup", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final float getHealth() {
        return ((Number)health$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final boolean getOpenInventory() {
        return (Boolean)openInventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final int getStartDelay() {
        return ((Number)startDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final boolean getAutoClose() {
        return (Boolean)autoClose$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getAutoCloseNoSoup() {
        return (Boolean)autoCloseNoSoup$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final int getAutoCloseDelay() {
        return ((Number)autoCloseDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final boolean getSimulateInventory() {
        return (Boolean)simulateInventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final String getBowl() {
        return (String)bowl$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8]);
    }

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(this.getHealth());
    }

    @NotNull
    public final Unit getOnGameTick() {
        return onGameTick;
    }

    private static final boolean startDelay_delegate$lambda$0() {
        return INSTANCE.getOpenInventory();
    }

    private static final boolean autoClose_delegate$lambda$1() {
        return INSTANCE.getOpenInventory();
    }

    private static final boolean autoCloseNoSoup_delegate$lambda$2() {
        return INSTANCE.getAutoClose();
    }

    private static final boolean autoCloseDelay_delegate$lambda$3() {
        return INSTANCE.getOpenInventory() && INSTANCE.getAutoClose();
    }

    private static final boolean simulateInventory_delegate$lambda$4() {
        return !INSTANCE.getOpenInventory();
    }

    private static final void onGameTick$lambda$6$lambda$5(Integer $soupInHotbar) {
        if (Intrinsics.areEqual(INSTANCE.getBowl(), "Drop")) {
            if (!SilentHotbar.INSTANCE.isSlotModified(INSTANCE)) {
                SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, $soupInHotbar, 0, true, false, false, 48, null);
            }
            PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.DROP_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN), false, 2, null);
        }
        SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, INSTANCE, false, 2, null);
    }

    private static final Unit onGameTick$lambda$6(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = AutoSoup.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!timer.hasTimePassed(INSTANCE.getDelay())) {
            return Unit.INSTANCE;
        }
        Item item = Items.mushroom_stew;
        Intrinsics.checkNotNullExpressionValue(item, "mushroom_stew");
        Integer soupInHotbar = InventoryUtils.INSTANCE.findItem(36, 44, item);
        if (thePlayer.getHealth() <= INSTANCE.getHealth() && soupInHotbar != null) {
            SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, soupInHotbar, 1, true, false, false, 48, null);
            ItemStack itemStack = thePlayer.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()];
            Intrinsics.checkNotNullExpressionValue(itemStack, "get(...)");
            PlayerExtensionKt.sendUseItem(thePlayer, itemStack);
            TickedActions.nextTick$default(TickedActions.INSTANCE, INSTANCE, 0, false, () -> AutoSoup.onGameTick$lambda$6$lambda$5(soupInHotbar), 3, null);
            timer.reset();
            return Unit.INSTANCE;
        }
        Item item2 = Items.bowl;
        Intrinsics.checkNotNullExpressionValue(item2, "bowl");
        Integer bowlInHotbar = InventoryUtils.INSTANCE.findItem(36, 44, item2);
        if (Intrinsics.areEqual(INSTANCE.getBowl(), "Move") && bowlInHotbar != null) {
            if (INSTANCE.getOpenInventory() && !(AutoSoup.INSTANCE.getMc().currentScreen instanceof GuiInventory)) {
                return Unit.INSTANCE;
            }
            boolean bowlMovable = false;
            for (int i2 = 9; i2 < 37; ++i2) {
                ItemStack itemStack = thePlayer.inventory.getStackInSlot(i2);
                if (itemStack != null && (!Intrinsics.areEqual(itemStack.getItem(), Items.bowl) || itemStack.stackSize >= 64)) continue;
                bowlMovable = true;
                break;
            }
            if (bowlMovable) {
                if (INSTANCE.getSimulateInventory()) {
                    InventoryUtils.INSTANCE.setServerOpenInventory(true);
                }
                AutoSoup.INSTANCE.getMc().playerController.windowClick(0, bowlInHotbar, 0, 1, thePlayer);
            }
        }
        Item item3 = Items.mushroom_stew;
        Intrinsics.checkNotNullExpressionValue(item3, "mushroom_stew");
        Integer soupInInventory = InventoryUtils.INSTANCE.findItem(9, 35, item3);
        if (soupInInventory != null && InventoryUtils.INSTANCE.hasSpaceInHotbar()) {
            if (InventoryUtils.INSTANCE.isFirstInventoryClick() && !startTimer.hasTimePassed(INSTANCE.getStartDelay())) {
                if (AutoSoup.INSTANCE.getMc().currentScreen instanceof GuiInventory) {
                    return Unit.INSTANCE;
                }
            } else {
                if (AutoSoup.INSTANCE.getMc().currentScreen instanceof GuiInventory) {
                    InventoryUtils.INSTANCE.setFirstInventoryClick(false);
                }
                startTimer.reset();
            }
            if (INSTANCE.getOpenInventory() && !(AutoSoup.INSTANCE.getMc().currentScreen instanceof GuiInventory)) {
                return Unit.INSTANCE;
            }
            canCloseInventory = false;
            if (INSTANCE.getSimulateInventory()) {
                InventoryUtils.INSTANCE.setServerOpenInventory(true);
            }
            AutoSoup.INSTANCE.getMc().playerController.windowClick(0, soupInInventory, 0, 1, thePlayer);
            if (INSTANCE.getSimulateInventory() && !(AutoSoup.INSTANCE.getMc().currentScreen instanceof GuiInventory)) {
                InventoryUtils.INSTANCE.setServerOpenInventory(false);
            }
            timer.reset();
            closeTimer.reset();
        } else {
            canCloseInventory = true;
        }
        if (INSTANCE.getAutoClose() && canCloseInventory && closeTimer.hasTimePassed(INSTANCE.getAutoCloseDelay())) {
            if (!INSTANCE.getAutoCloseNoSoup() && soupInInventory == null) {
                return Unit.INSTANCE;
            }
            if (AutoSoup.INSTANCE.getMc().currentScreen instanceof GuiInventory) {
                EntityPlayerSP entityPlayerSP2 = AutoSoup.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP2 != null) {
                    entityPlayerSP2.closeScreen();
                }
            }
            closeTimer.reset();
            canCloseInventory = false;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void priority$iv;
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "health", "getHealth()F", 0)), Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "openInventory", "getOpenInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "startDelay", "getStartDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "autoClose", "getAutoClose()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "autoCloseNoSoup", "getAutoCloseNoSoup()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "autoCloseDelay", "getAutoCloseDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "simulateInventory", "getSimulateInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "bowl", "getBowl()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoSoup();
        health$delegate = Configurable.float$default(INSTANCE, "Health", 15.0f, RangesKt.rangeTo(0.0f, 20.0f), null, null, 24, null);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 150, new IntRange(0, 500), null, null, 24, null);
        openInventory$delegate = Configurable.boolean$default(INSTANCE, "OpenInv", true, null, 4, null);
        startDelay$delegate = Configurable.int$default(INSTANCE, "StartDelay", 100, new IntRange(0, 1000), null, AutoSoup::startDelay_delegate$lambda$0, 8, null);
        autoClose$delegate = INSTANCE.boolean("AutoClose", false, AutoSoup::autoClose_delegate$lambda$1);
        autoCloseNoSoup$delegate = INSTANCE.boolean("AutoCloseNoSoup", true, AutoSoup::autoCloseNoSoup_delegate$lambda$2);
        autoCloseDelay$delegate = Configurable.int$default(INSTANCE, "CloseDelay", 500, new IntRange(0, 1000), null, AutoSoup::autoCloseDelay_delegate$lambda$3, 8, null);
        simulateInventory$delegate = INSTANCE.boolean("SimulateInventory", false, AutoSoup::simulateInventory_delegate$lambda$4);
        object = new String[]{"Drop", "Move", "Stay"};
        bowl$delegate = Configurable.choices$default(INSTANCE, "Bowl", (String[])object, "Drop", null, 8, null);
        timer = new MSTimer();
        startTimer = new MSTimer();
        closeTimer = new MSTimer();
        object = INSTANCE;
        int n = -1;
        Function1<GameTickEvent, Unit> action$iv = AutoSoup::onGameTick$lambda$6;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>((Listenable)$this$handler_u24default$iv, always$iv, (byte)priority$iv, action$iv));
        onGameTick = Unit.INSTANCE;
    }
}

