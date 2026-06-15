/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.Locale;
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
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.movement.FallingPlayer;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010>\u001a\u0004\u0018\u00010\u000b2\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u000bH\u0002\u00a2\u0006\u0002\u0010AR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0013R\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001d\u0010\u0013R\u001b\u0010\u001f\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b \u0010\u0013R\u001b\u0010\"\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b#\u0010\u0013R\u001b\u0010%\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u0015\u001a\u0004\b&\u0010\u0013R\u001b\u0010(\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u0015\u001a\u0004\b)\u0010\u0013R\u001b\u0010+\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020/8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101R\u000e\u00104\u001a\u000205X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u00109\u001a\u00020:\u00a2\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<R\u0014\u0010B\u001a\u00020/8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bC\u00101\u00a8\u0006D"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoPot;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "health", "", "getHealth", "()F", "health$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "healPotion", "", "getHealPotion", "()Z", "healPotion$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "regenerationPotion", "getRegenerationPotion", "regenerationPotion$delegate", "fireResistancePotion", "getFireResistancePotion", "fireResistancePotion$delegate", "strengthPotion", "getStrengthPotion", "strengthPotion$delegate", "jumpPotion", "getJumpPotion", "jumpPotion$delegate", "speedPotion", "getSpeedPotion", "speedPotion$delegate", "openInventory", "getOpenInventory", "openInventory$delegate", "simulateInventory", "getSimulateInventory", "simulateInventory$delegate", "groundDistance", "getGroundDistance", "groundDistance$delegate", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "msTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "potion", "onRotationUpdate", "", "getOnRotationUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "findPotion", "startSlot", "endSlot", "(II)Ljava/lang/Integer;", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoPot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoPot.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoPot\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,179:1\n22#2,7:180\n*S KotlinDebug\n*F\n+ 1 AutoPot.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoPot\n*L\n59#1:180,7\n*E\n"})
public final class AutoPot
extends Module {
    @NotNull
    public static final AutoPot INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue health$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final BoolValue healPotion$delegate;
    @NotNull
    private static final BoolValue regenerationPotion$delegate;
    @NotNull
    private static final BoolValue fireResistancePotion$delegate;
    @NotNull
    private static final BoolValue strengthPotion$delegate;
    @NotNull
    private static final BoolValue jumpPotion$delegate;
    @NotNull
    private static final BoolValue speedPotion$delegate;
    @NotNull
    private static final BoolValue openInventory$delegate;
    @NotNull
    private static final BoolValue simulateInventory$delegate;
    @NotNull
    private static final FloatValue groundDistance$delegate;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final RotationSettings options;
    @NotNull
    private static final MSTimer msTimer;
    private static int potion;
    @NotNull
    private static final Unit onRotationUpdate;

    private AutoPot() {
        super("AutoPot", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final float getHealth() {
        return ((Number)health$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final boolean getHealPotion() {
        return (Boolean)healPotion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getRegenerationPotion() {
        return (Boolean)regenerationPotion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getFireResistancePotion() {
        return (Boolean)fireResistancePotion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getStrengthPotion() {
        return (Boolean)strengthPotion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getJumpPotion() {
        return (Boolean)jumpPotion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final boolean getSpeedPotion() {
        return (Boolean)speedPotion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getOpenInventory() {
        return (Boolean)openInventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final boolean getSimulateInventory() {
        return (Boolean)simulateInventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final float getGroundDistance() {
        return ((Number)groundDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    private final Integer findPotion(int startSlot, int endSlot) {
        EntityPlayerSP player = this.getMc().thePlayer;
        int i2 = startSlot;
        if (i2 <= endSlot) {
            while (true) {
                Intrinsics.checkNotNull(player);
                ItemStack stack = ItemUtilsKt.inventorySlot(player, i2).getStack();
                if (stack != null && stack.getItem() instanceof ItemPotion && ItemUtilsKt.isSplashPotion(stack)) {
                    Item item = stack.getItem();
                    Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.minecraft.item.ItemPotion");
                    ItemPotion itemPotion = (ItemPotion)item;
                    for (PotionEffect potionEffect : itemPotion.getEffects(stack)) {
                        if (!(player.getHealth() <= this.getHealth()) || !this.getHealPotion() || potionEffect.getPotionID() != Potion.heal.id) continue;
                        return i2;
                    }
                    if (!player.isPotionActive(Potion.regeneration)) {
                        for (PotionEffect potionEffect : itemPotion.getEffects(stack)) {
                            if (!(player.getHealth() <= this.getHealth()) || !this.getRegenerationPotion() || potionEffect.getPotionID() != Potion.regeneration.id) continue;
                            return i2;
                        }
                    }
                    if (!player.isPotionActive(Potion.fireResistance)) {
                        for (PotionEffect potionEffect : itemPotion.getEffects(stack)) {
                            if (!this.getFireResistancePotion() || potionEffect.getPotionID() != Potion.fireResistance.id) continue;
                            return i2;
                        }
                    }
                    if (!player.isPotionActive(Potion.moveSpeed)) {
                        for (PotionEffect potionEffect : itemPotion.getEffects(stack)) {
                            if (!this.getSpeedPotion() || potionEffect.getPotionID() != Potion.moveSpeed.id) continue;
                            return i2;
                        }
                    }
                    if (!player.isPotionActive(Potion.jump)) {
                        for (PotionEffect potionEffect : itemPotion.getEffects(stack)) {
                            if (!this.getJumpPotion() || potionEffect.getPotionID() != Potion.jump.id) continue;
                            return i2;
                        }
                    }
                    if (!player.isPotionActive(Potion.damageBoost)) {
                        for (PotionEffect potionEffect : itemPotion.getEffects(stack)) {
                            if (!this.getStrengthPotion() || potionEffect.getPotionID() != Potion.damageBoost.id) continue;
                            return i2;
                        }
                    }
                }
                if (i2 == endSlot) break;
                ++i2;
            }
        }
        return null;
    }

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(this.getHealth());
    }

    private static final boolean health_delegate$lambda$0() {
        return INSTANCE.getHealPotion() || INSTANCE.getRegenerationPotion();
    }

    private static final boolean simulateInventory_delegate$lambda$1() {
        return !INSTANCE.getOpenInventory();
    }

    private static final void onRotationUpdate$lambda$5$lambda$3(EntityPlayerSP $player) {
        SilentHotbar.INSTANCE.selectSlotSilently(INSTANCE, potion - 36, 1, true, false, true);
        if (potion >= 0 && RotationUtils.INSTANCE.getServerRotation().getPitch() >= 75.0f) {
            ItemStack itemStack = $player.getHeldItem();
            Intrinsics.checkNotNullExpressionValue(itemStack, "getHeldItem(...)");
            PlayerExtensionKt.sendUseItem($player, itemStack);
            msTimer.reset();
            potion = -1;
        }
    }

    private static final void onRotationUpdate$lambda$5$lambda$4(int $potionInInventory, EntityPlayerSP $player) {
        if (INSTANCE.getSimulateInventory()) {
            InventoryUtils.INSTANCE.setServerOpenInventory(true);
        }
        AutoPot.INSTANCE.getMc().playerController.windowClick(0, $potionInInventory, 0, 1, $player);
        if (INSTANCE.getSimulateInventory() && !(AutoPot.INSTANCE.getMc().currentScreen instanceof GuiInventory)) {
            InventoryUtils.INSTANCE.setServerOpenInventory(false);
        }
        msTimer.reset();
    }

    private static final Unit onRotationUpdate$lambda$5(RotationUpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!msTimer.hasTimePassed(INSTANCE.getDelay()) || AutoPot.INSTANCE.getMc().playerController.isInCreativeMode()) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP entityPlayerSP = AutoPot.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Integer potionInHotbar = INSTANCE.findPotion(36, 44);
        if (potionInHotbar != null) {
            BlockPos collisionBlock;
            if (player.onGround) {
                String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string2 = string;
                if (Intrinsics.areEqual(string2, "jump")) {
                    PlayerExtensionKt.tryJump(player);
                } else if (Intrinsics.areEqual(string2, "port")) {
                    player.moveEntity(0.0, 0.42, 0.0);
                }
            }
            FallingPlayer fallingPlayer = new FallingPlayer(player, false, 2, null);
            FallingPlayer.CollisionResult collisionResult = fallingPlayer.findCollision(20);
            BlockPos blockPos = collisionBlock = collisionResult != null ? collisionResult.getPos() : null;
            if (blockPos == null) {
                return Unit.INSTANCE;
            }
            if (player.posY - (double)blockPos.getY() - 1.0 > (double)INSTANCE.getGroundDistance()) {
                return Unit.INSTANCE;
            }
            potion = potionInHotbar;
            if (player.rotationPitch <= 80.0f) {
                RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, Rotation.fixedSensitivity$default(new Rotation(player.rotationYaw, RandomUtils.INSTANCE.nextFloat(80.0f, 90.0f)), 0.0f, 1, null), options, 0, 4, null);
            }
            TickedActions.nextTick$default(TickedActions.INSTANCE, INSTANCE, 0, false, () -> AutoPot.onRotationUpdate$lambda$5$lambda$3(player), 3, null);
            return Unit.INSTANCE;
        }
        Integer n = INSTANCE.findPotion(9, 36);
        if (n == null) {
            return Unit.INSTANCE;
        }
        int potionInInventory = n;
        if (InventoryUtils.INSTANCE.hasSpaceInHotbar()) {
            if (INSTANCE.getOpenInventory() && !(AutoPot.INSTANCE.getMc().currentScreen instanceof GuiInventory)) {
                return Unit.INSTANCE;
            }
            TickedActions.nextTick$default(TickedActions.INSTANCE, INSTANCE, 0, false, () -> AutoPot.onRotationUpdate$lambda$5$lambda$4(potionInInventory, player), 3, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoPot.class, "health", "getHealth()F", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "healPotion", "getHealPotion()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "regenerationPotion", "getRegenerationPotion()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "fireResistancePotion", "getFireResistancePotion()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "strengthPotion", "getStrengthPotion()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "jumpPotion", "getJumpPotion()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "speedPotion", "getSpeedPotion()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "openInventory", "getOpenInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "simulateInventory", "getSimulateInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "groundDistance", "getGroundDistance()F", 0)), Reflection.property1(new PropertyReference1Impl(AutoPot.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoPot();
        health$delegate = Configurable.float$default(INSTANCE, "Health", 15.0f, RangesKt.rangeTo(1.0f, 20.0f), null, AutoPot::health_delegate$lambda$0, 8, null);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 500, new IntRange(500, 1000), null, null, 24, null);
        healPotion$delegate = Configurable.boolean$default(INSTANCE, "HealPotion", true, null, 4, null);
        regenerationPotion$delegate = Configurable.boolean$default(INSTANCE, "RegenPotion", true, null, 4, null);
        fireResistancePotion$delegate = Configurable.boolean$default(INSTANCE, "FireResPotion", true, null, 4, null);
        strengthPotion$delegate = Configurable.boolean$default(INSTANCE, "StrengthPotion", true, null, 4, null);
        jumpPotion$delegate = Configurable.boolean$default(INSTANCE, "JumpPotion", true, null, 4, null);
        speedPotion$delegate = Configurable.boolean$default(INSTANCE, "SpeedPotion", true, null, 4, null);
        openInventory$delegate = Configurable.boolean$default(INSTANCE, "OpenInv", false, null, 4, null);
        simulateInventory$delegate = INSTANCE.boolean("SimulateInventory", true, AutoPot::simulateInventory_delegate$lambda$1);
        groundDistance$delegate = Configurable.float$default(INSTANCE, "GroundDistance", 2.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, null);
        object = new String[]{"Normal", "Jump", "Port"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Normal", null, 8, null);
        Object $this$options_u24lambda_u242 = object = new RotationSettings(INSTANCE, null, null, 6, null).withoutKeepRotation();
        boolean bl = false;
        Value.excludeWithState$default(((RotationSettings)$this$options_u24lambda_u242).getResetTicksValue(), null, 1, null);
        ((RotationSettings)$this$options_u24lambda_u242).setImmediate(true);
        options = object;
        msTimer = new MSTimer();
        potion = -1;
        object = INSTANCE;
        Function1<RotationUpdateEvent, Unit> action$iv = AutoPot::onRotationUpdate$lambda$5;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<RotationUpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
    }
}

