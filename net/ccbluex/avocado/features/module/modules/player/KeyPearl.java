/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.world.WorldSettings;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0016\u0010\u0007R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/KeyPearl;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "delayedSlotSwitch", "", "getDelayedSlotSwitch", "()Z", "delayedSlotSwitch$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "mouse", "getMouse", "mouse$delegate", "mouseButtonValue", "Lnet/ccbluex/avocado/config/ListValue;", "keyName", "", "getKeyName", "()Ljava/lang/String;", "keyName$delegate", "Lnet/ccbluex/avocado/config/TextValue;", "noEnderPearlsMessage", "getNoEnderPearlsMessage", "noEnderPearlsMessage$delegate", "wasMouseDown", "wasKeyDown", "hasThrown", "throwEnderPearl", "", "onTick", "getOnTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onEnable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nKeyPearl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyPearl.kt\nnet/ccbluex/avocado/features/module/modules/player/KeyPearl\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,100:1\n22#2,7:101\n*S KotlinDebug\n*F\n+ 1 KeyPearl.kt\nnet/ccbluex/avocado/features/module/modules/player/KeyPearl\n*L\n74#1:101,7\n*E\n"})
public final class KeyPearl
extends Module {
    @NotNull
    public static final KeyPearl INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue delayedSlotSwitch$delegate;
    @NotNull
    private static final BoolValue mouse$delegate;
    @NotNull
    private static final ListValue mouseButtonValue;
    @NotNull
    private static final TextValue keyName$delegate;
    @NotNull
    private static final BoolValue noEnderPearlsMessage$delegate;
    private static boolean wasMouseDown;
    private static boolean wasKeyDown;
    private static boolean hasThrown;
    @NotNull
    private static final Unit onTick;

    private KeyPearl() {
        super("KeyPearl", Category.PLAYER, 0, false, null, null, true, false, false, false, 828, null);
    }

    private final boolean getDelayedSlotSwitch() {
        return (Boolean)delayedSlotSwitch$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getMouse() {
        return (Boolean)mouse$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final String getKeyName() {
        return (String)keyName$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final boolean getNoEnderPearlsMessage() {
        return (Boolean)noEnderPearlsMessage$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final void throwEnderPearl() {
        Item item = Items.ender_pearl;
        Intrinsics.checkNotNullExpressionValue(item, "ender_pearl");
        Integer pearlInHotbar = InventoryUtils.INSTANCE.findItem(36, 44, item);
        if (pearlInHotbar == null) {
            if (this.getNoEnderPearlsMessage()) {
                ClientUtilsKt.chat("\u00a76\u00a7lWarning: \u00a7aThere are no ender pearls in your hotbar.");
            }
            return;
        }
        if (!this.getDelayedSlotSwitch() || SilentHotbar.INSTANCE.getCurrentSlot() == pearlInHotbar.intValue()) {
            SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, pearlInHotbar, null, true, false, true, 4, null);
            PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(this.getMc().thePlayer.getHeldItem()), false, 2, null);
            SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, this, false, 2, null);
            return;
        }
        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, pearlInHotbar, null, true, false, true, 4, null);
        PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(this.getMc().thePlayer.getHeldItem()), false, 2, null);
        hasThrown = true;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @Override
    public void onEnable() {
        hasThrown = false;
    }

    private static final boolean mouseButtonValue$lambda$0() {
        return INSTANCE.getMouse();
    }

    private static final boolean keyName_delegate$lambda$1() {
        return !INSTANCE.getMouse();
    }

    private static final Unit onTick$lambda$2(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (hasThrown) {
            SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, INSTANCE, false, 2, null);
            hasThrown = false;
        }
        if (KeyPearl.INSTANCE.getMc().currentScreen != null || KeyPearl.INSTANCE.getMc().playerController.getCurrentGameType() == WorldSettings.GameType.SPECTATOR || KeyPearl.INSTANCE.getMc().playerController.getCurrentGameType() == WorldSettings.GameType.CREATIVE) {
            return Unit.INSTANCE;
        }
        boolean isMouseDown = Mouse.isButtonDown(ArraysKt.indexOf(mouseButtonValue.getValues(), mouseButtonValue.get()));
        String string = INSTANCE.getKeyName().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toUpperCase(...)");
        boolean isKeyDown = Keyboard.isKeyDown(Keyboard.getKeyIndex(string));
        if (INSTANCE.getMouse() && !wasMouseDown && isMouseDown) {
            INSTANCE.throwEnderPearl();
        } else if (!INSTANCE.getMouse() && !wasKeyDown && isKeyDown) {
            INSTANCE.throwEnderPearl();
        }
        wasMouseDown = isMouseDown;
        wasKeyDown = isKeyDown;
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(KeyPearl.class, "delayedSlotSwitch", "getDelayedSlotSwitch()Z", 0)), Reflection.property1(new PropertyReference1Impl(KeyPearl.class, "mouse", "getMouse()Z", 0)), Reflection.property1(new PropertyReference1Impl(KeyPearl.class, "keyName", "getKeyName()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KeyPearl.class, "noEnderPearlsMessage", "getNoEnderPearlsMessage()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new KeyPearl();
        delayedSlotSwitch$delegate = Configurable.boolean$default(INSTANCE, "DelayedSlotSwitch", true, null, 4, null);
        mouse$delegate = Configurable.boolean$default(INSTANCE, "Mouse", false, null, 4, null);
        object = new String[]{"Left", "Right", "Middle", "MouseButton4", "MouseButton5"};
        mouseButtonValue = INSTANCE.choices("MouseButton", (String[])object, "Middle", KeyPearl::mouseButtonValue$lambda$0);
        keyName$delegate = INSTANCE.text("KeyName", "X", KeyPearl::keyName_delegate$lambda$1);
        noEnderPearlsMessage$delegate = Configurable.boolean$default(INSTANCE, "NoEnderPearlsMessage", true, null, 4, null);
        object = INSTANCE;
        Function1<GameTickEvent, Unit> action$iv = KeyPearl::onTick$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
    }
}

