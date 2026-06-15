/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.ClickWindowEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.StrafeEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.movement.AutoWalk;
import net.ccbluex.avocado.features.module.modules.movement.Sprint;
import net.ccbluex.avocado.ui.client.clickgui.ClickGui;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.inventory.InventoryManager;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010<\u001a\u00020\u00052\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\b\u0010G\u001a\u000208H\u0016J\u0010\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u000204H\u0002J\b\u0010J\u001a\u000208H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001b\u0010\u0007R\u001b\u0010\u001d\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b\u001e\u0010\u0007R\u001b\u0010 \u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b!\u0010\u0007R\u001b\u0010#\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b$\u0010\u0007R\u001b\u0010&\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010\t\u001a\u0004\b'\u0010\u0007R\u001b\u0010)\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010\t\u001a\u0004\b*\u0010\u0007R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u001e\u00102\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u0001040403X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00106R\u0013\u00107\u001a\u000208\u00a2\u0006\n\n\u0002\u0010;\u001a\u0004\b9\u0010:R\u0013\u0010?\u001a\u000208\u00a2\u0006\n\n\u0002\u0010;\u001a\u0004\b@\u0010:R\u0013\u0010A\u001a\u000208\u00a2\u0006\n\n\u0002\u0010;\u001a\u0004\bB\u0010:R\u0013\u0010C\u001a\u000208\u00a2\u0006\n\n\u0002\u0010;\u001a\u0004\bD\u0010:R\u0013\u0010E\u001a\u000208\u00a2\u0006\n\n\u0002\u0010;\u001a\u0004\bF\u0010:R\u0016\u0010K\u001a\u0004\u0018\u00010L8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bM\u0010N\u00a8\u0006O"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/InventoryMove;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "notInChests", "", "getNotInChests", "()Z", "notInChests$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "aacAdditionPro", "getAacAdditionPro", "aacAdditionPro$delegate", "intave", "getIntave", "intave$delegate", "saveC0E", "getSaveC0E", "saveC0E$delegate", "noSprintWhenClosed", "getNoSprintWhenClosed", "noSprintWhenClosed$delegate", "isIntave", "clickWindowList", "Lkotlin/collections/ArrayDeque;", "Lnet/minecraft/network/play/client/C0EPacketClickWindow;", "noMove", "getNoMove", "noMove$delegate", "noMoveAir", "getNoMoveAir", "noMoveAir$delegate", "noMoveGround", "getNoMoveGround", "noMoveGround$delegate", "undetectable", "getUndetectable", "undetectable$delegate", "silentlyCloseAndReopen", "getSilentlyCloseAndReopen", "silentlyCloseAndReopen$delegate", "reopenOnClick", "getReopenOnClick", "reopenOnClick$delegate", "inventoryMotion", "", "getInventoryMotion", "()F", "inventoryMotion$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "affectedBindings", "", "Lnet/minecraft/client/settings/KeyBinding;", "kotlin.jvm.PlatformType", "[Lnet/minecraft/client/settings/KeyBinding;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "shouldFreezeInputs", "screen", "Lnet/minecraft/client/gui/GuiScreen;", "onStrafe", "getOnStrafe", "onJump", "getOnJump", "onClick", "getOnClick", "onPacket", "getOnPacket", "onDisable", "isButtonPressed", "keyBinding", "unPressKeys", "tag", "", "getTag", "()Ljava/lang/String;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nInventoryMove.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InventoryMove.kt\nnet/ccbluex/avocado/features/module/modules/movement/InventoryMove\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,176:1\n13409#2,2:177\n1863#3,2:179\n22#4,7:181\n22#4,7:188\n22#4,7:195\n22#4,7:202\n22#4,7:209\n*S KotlinDebug\n*F\n+ 1 InventoryMove.kt\nnet/ccbluex/avocado/features/module/modules/movement/InventoryMove\n*L\n164#1:177,2\n144#1:179,2\n69#1:181,7\n103#1:188,7\n109#1:195,7\n113#1:202,7\n121#1:209,7\n*E\n"})
public final class InventoryMove
extends Module {
    @NotNull
    public static final InventoryMove INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue notInChests$delegate;
    @NotNull
    private static final BoolValue aacAdditionPro$delegate;
    @NotNull
    private static final BoolValue intave$delegate;
    @NotNull
    private static final BoolValue saveC0E$delegate;
    @NotNull
    private static final BoolValue noSprintWhenClosed$delegate;
    private static final boolean isIntave;
    @NotNull
    private static final ArrayDeque<C0EPacketClickWindow> clickWindowList;
    @NotNull
    private static final BoolValue noMove$delegate;
    @NotNull
    private static final BoolValue noMoveAir$delegate;
    @NotNull
    private static final BoolValue noMoveGround$delegate;
    @NotNull
    private static final BoolValue undetectable$delegate;
    @NotNull
    private static final BoolValue silentlyCloseAndReopen$delegate;
    @NotNull
    private static final BoolValue reopenOnClick$delegate;
    @NotNull
    private static final FloatValue inventoryMotion$delegate;
    @NotNull
    private static final KeyBinding[] affectedBindings;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onStrafe;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onClick;
    @NotNull
    private static final Unit onPacket;

    private InventoryMove() {
        super("InventoryMove", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final boolean getNotInChests() {
        return (Boolean)notInChests$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getAacAdditionPro() {
        return (Boolean)aacAdditionPro$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getIntave() {
        return (Boolean)intave$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getSaveC0E() {
        return (Boolean)saveC0E$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getNoSprintWhenClosed() {
        return (Boolean)noSprintWhenClosed$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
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

    private final boolean getUndetectable() {
        return (Boolean)undetectable$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final boolean getSilentlyCloseAndReopen() {
        return (Boolean)silentlyCloseAndReopen$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getReopenOnClick() {
        return (Boolean)reopenOnClick$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final float getInventoryMotion() {
        return ((Number)inventoryMotion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private final boolean shouldFreezeInputs(GuiScreen screen) {
        if (screen instanceof GuiChat || screen instanceof GuiIngameMenu) {
            return true;
        }
        if (this.getUndetectable() && screen != null && !(screen instanceof GuiHudDesigner) && !(screen instanceof ClickGui)) {
            return true;
        }
        return this.getNotInChests() && screen instanceof GuiChest;
    }

    @NotNull
    public final Unit getOnStrafe() {
        return onStrafe;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @NotNull
    public final Unit getOnClick() {
        return onClick;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    public void onDisable() {
        for (KeyBinding affectedBinding : affectedBindings) {
            Intrinsics.checkNotNull(affectedBinding);
            affectedBinding.pressed = this.isButtonPressed(affectedBinding);
        }
    }

    private final boolean isButtonPressed(KeyBinding keyBinding) {
        return keyBinding.getKeyCode() < 0 ? Mouse.isButtonDown(keyBinding.getKeyCode() + 100) : GameSettings.isKeyDown(keyBinding);
    }

    private final void unPressKeys() {
        KeyBinding[] $this$forEach$iv = affectedBindings;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int j = 0; j < n; ++j) {
            KeyBinding element$iv;
            KeyBinding it = element$iv = $this$forEach$iv[j];
            boolean bl = false;
            it.pressed = false;
        }
    }

    @Override
    @Nullable
    public String getTag() {
        return this.getAacAdditionPro() ? "AACAdditionPro" : (!(this.getInventoryMotion() == 1.0f) ? String.valueOf(this.getInventoryMotion()) : null);
    }

    private static final boolean noSprintWhenClosed_delegate$lambda$0() {
        return INSTANCE.getSaveC0E();
    }

    private static final boolean silentlyCloseAndReopen_delegate$lambda$1() {
        return INSTANCE.getNoMove() && (INSTANCE.getNoMoveAir() || INSTANCE.getNoMoveGround());
    }

    private static final boolean reopenOnClick_delegate$lambda$2() {
        return INSTANCE.getSilentlyCloseAndReopen() && INSTANCE.getNoMove() && (INSTANCE.getNoMoveAir() || INSTANCE.getNoMoveGround());
    }

    private static final Unit onUpdate$lambda$3(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = InventoryMove.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        GuiScreen screen = InventoryMove.INSTANCE.getMc().currentScreen;
        if (INSTANCE.shouldFreezeInputs(screen)) {
            INSTANCE.unPressKeys();
            return Unit.INSTANCE;
        }
        if (screen instanceof GuiInventory || screen instanceof GuiChest) {
            player.motionX *= (double)INSTANCE.getInventoryMotion();
            player.motionZ *= (double)INSTANCE.getInventoryMotion();
        }
        if (INSTANCE.getSilentlyCloseAndReopen() && screen instanceof GuiInventory && InventoryManager.INSTANCE.canClickInventory(true) && !INSTANCE.getReopenOnClick()) {
            InventoryUtils.INSTANCE.setServerOpenInventory(true);
        }
        for (KeyBinding affectedBinding : affectedBindings) {
            Intrinsics.checkNotNull(affectedBinding);
            affectedBinding.pressed = INSTANCE.isButtonPressed(affectedBinding) || Intrinsics.areEqual(affectedBinding, InventoryMove.INSTANCE.getMc().gameSettings.keyBindSprint) && Sprint.INSTANCE.handleEvents() && Intrinsics.areEqual(Sprint.INSTANCE.getMode(), "Legit") && (!Sprint.INSTANCE.getOnlyOnSprintPress() || InventoryMove.INSTANCE.getMc().thePlayer.isSprinting()) || Intrinsics.areEqual(affectedBinding, InventoryMove.INSTANCE.getMc().gameSettings.keyBindForward) && AutoWalk.INSTANCE.handleEvents();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onStrafe$lambda$4(StrafeEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (isIntave) {
            InventoryMove.INSTANCE.getMc().gameSettings.keyBindSneak.pressed = true;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$5(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (isIntave) {
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onClick$lambda$6(ClickWindowEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!InventoryManager.canClickInventory$default(InventoryManager.INSTANCE, false, 1, null)) {
            event2.cancelEvent();
        } else if (INSTANCE.getReopenOnClick()) {
            InventoryManager.INSTANCE.setHasScheduledInLastLoop(false);
            InventoryUtils.INSTANCE.setServerOpenInventory(true);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$8(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        EntityPlayerSP entityPlayerSP = InventoryMove.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!INSTANCE.getSaveC0E()) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getNoSprintWhenClosed()) {
            if (!((Collection)clickWindowList).isEmpty() && !InventoryUtils.INSTANCE.getServerOpenInventory() && !InventoryUtils.INSTANCE.getServerOpenContainer()) {
                player.setSprinting(false);
            }
            if (packet instanceof C0DPacketCloseWindow) {
                event2.cancelEvent();
                player.setSprinting(false);
                if (!player.serverSprintState) {
                    PacketUtils.sendPacket(new C0DPacketCloseWindow(), false);
                }
            }
        }
        if (InventoryUtils.INSTANCE.getServerOpenInventory() || InventoryUtils.INSTANCE.getServerOpenContainer()) {
            if (packet instanceof C0EPacketClickWindow) {
                clickWindowList.add((C0EPacketClickWindow)packet);
                event2.cancelEvent();
            }
        } else if (!((Collection)clickWindowList).isEmpty()) {
            Iterable $this$forEach$iv = clickWindowList;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                C0EPacketClickWindow it = (C0EPacketClickWindow)element$iv;
                boolean bl = false;
                PacketUtils.sendPacket(it, false);
            }
            clickWindowList.clear();
        }
        return Unit.INSTANCE;
    }

    static {
        byte priority$iv;
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "notInChests", "getNotInChests()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "aacAdditionPro", "getAacAdditionPro()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "intave", "getIntave()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "saveC0E", "getSaveC0E()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "noSprintWhenClosed", "getNoSprintWhenClosed()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "noMove", "getNoMove()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "noMoveAir", "getNoMoveAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "noMoveGround", "getNoMoveGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "undetectable", "getUndetectable()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "silentlyCloseAndReopen", "getSilentlyCloseAndReopen()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "reopenOnClick", "getReopenOnClick()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryMove.class, "inventoryMotion", "getInventoryMotion()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new InventoryMove();
        notInChests$delegate = Configurable.boolean$default(INSTANCE, "NotInChests", false, null, 4, null);
        aacAdditionPro$delegate = Configurable.boolean$default(INSTANCE, "AACAdditionPro", false, null, 4, null);
        intave$delegate = Configurable.boolean$default(INSTANCE, "Intave", false, null, 4, null);
        saveC0E$delegate = Configurable.boolean$default(INSTANCE, "SaveC0E", false, null, 4, null);
        noSprintWhenClosed$delegate = INSTANCE.boolean("NoSprintWhenClosed", false, InventoryMove::noSprintWhenClosed_delegate$lambda$0);
        isIntave = (InventoryMove.INSTANCE.getMc().currentScreen instanceof GuiInventory || InventoryMove.INSTANCE.getMc().currentScreen instanceof GuiChest) && INSTANCE.getIntave();
        clickWindowList = new ArrayDeque();
        noMove$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveValue());
        noMoveAir$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveAirValue());
        noMoveGround$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveGroundValue());
        undetectable$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getUndetectableValue());
        silentlyCloseAndReopen$delegate = INSTANCE.boolean("SilentlyCloseAndReopen", false, InventoryMove::silentlyCloseAndReopen_delegate$lambda$1);
        reopenOnClick$delegate = INSTANCE.boolean("ReopenOnClick", false, InventoryMove::reopenOnClick_delegate$lambda$2);
        inventoryMotion$delegate = Configurable.float$default(INSTANCE, "InventoryMotion", 1.0f, RangesKt.rangeTo(0.0f, 2.0f), null, null, 24, null);
        object = new KeyBinding[]{InventoryMove.INSTANCE.getMc().gameSettings.keyBindForward, InventoryMove.INSTANCE.getMc().gameSettings.keyBindBack, InventoryMove.INSTANCE.getMc().gameSettings.keyBindRight, InventoryMove.INSTANCE.getMc().gameSettings.keyBindLeft, InventoryMove.INSTANCE.getMc().gameSettings.keyBindJump, InventoryMove.INSTANCE.getMc().gameSettings.keyBindSprint};
        affectedBindings = object;
        object = INSTANCE;
        int n = -1;
        Function1<Event, Unit> action$iv = InventoryMove::onUpdate$lambda$3;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = InventoryMove::onStrafe$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StrafeEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStrafe = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = InventoryMove::onJump$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = InventoryMove::onClick$lambda$6;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(ClickWindowEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onClick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = InventoryMove::onPacket$lambda$8;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

