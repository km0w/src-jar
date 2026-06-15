/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.Collection;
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
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.SlowDownEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.utils.client.BlinkUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemBucketMilk;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.network.status.server.S01PacketPong;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010@\u001a\u00020AH\u0016J\u001a\u0010J\u001a\u00020\u00112\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020#H\u0002J\u0006\u0010N\u001a\u00020#J\u0006\u0010O\u001a\u00020#J\b\u0010P\u001a\u00020AH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001d\u0010\u0013R\u001b\u0010\u001f\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b \u0010\u0013R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b)\u0010%R\u001b\u0010+\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b/\u0010\u0013R\u001b\u00101\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\u0015\u001a\u0004\b2\u0010\u0013R\u001b\u00104\u001a\u00020#8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b5\u0010%R\u001b\u00107\u001a\u00020#8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010'\u001a\u0004\b8\u0010%R\u000e\u0010:\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010B\u001a\u00020A\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u0013\u0010F\u001a\u00020A\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bG\u0010DR\u0013\u0010H\u001a\u00020A\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bI\u0010D\u00a8\u0006Q"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/NoSlow;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "swordMode", "", "getSwordMode", "()Ljava/lang/String;", "swordMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "reblinkTicks", "", "getReblinkTicks", "()I", "reblinkTicks$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "blockForwardMultiplier", "", "getBlockForwardMultiplier", "()F", "blockForwardMultiplier$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "blockStrafeMultiplier", "getBlockStrafeMultiplier", "blockStrafeMultiplier$delegate", "consumeMode", "getConsumeMode", "consumeMode$delegate", "consumeForwardMultiplier", "getConsumeForwardMultiplier", "consumeForwardMultiplier$delegate", "consumeStrafeMultiplier", "getConsumeStrafeMultiplier", "consumeStrafeMultiplier$delegate", "consumeFoodOnly", "", "getConsumeFoodOnly", "()Z", "consumeFoodOnly$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "consumeDrinkOnly", "getConsumeDrinkOnly", "consumeDrinkOnly$delegate", "bowPacket", "getBowPacket", "bowPacket$delegate", "bowForwardMultiplier", "getBowForwardMultiplier", "bowForwardMultiplier$delegate", "bowStrafeMultiplier", "getBowStrafeMultiplier", "bowStrafeMultiplier$delegate", "soulSand", "getSoulSand", "soulSand$delegate", "liquidPush", "getLiquidPush", "liquidPush$delegate", "shouldSwap", "shouldBlink", "shouldNoSlow", "hasDropped", "BlinkTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "onDisable", "", "onMotion", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "onSlowDown", "getOnSlowDown", "getMultiplier", "item", "Lnet/minecraft/item/Item;", "isForward", "isUNCPBlocking", "usingItemFunc", "updateSlot", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNoSlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoSlow.kt\nnet/ccbluex/avocado/features/module/modules/movement/NoSlow\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,353:1\n22#2,7:354\n22#2,7:361\n22#2,7:368\n*S KotlinDebug\n*F\n+ 1 NoSlow.kt\nnet/ccbluex/avocado/features/module/modules/movement/NoSlow\n*L\n91#1:354,7\n211#1:361,7\n313#1:368,7\n*E\n"})
public final class NoSlow
extends Module {
    @NotNull
    public static final NoSlow INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue swordMode$delegate;
    @NotNull
    private static final IntValue reblinkTicks$delegate;
    @NotNull
    private static final FloatValue blockForwardMultiplier$delegate;
    @NotNull
    private static final FloatValue blockStrafeMultiplier$delegate;
    @NotNull
    private static final ListValue consumeMode$delegate;
    @NotNull
    private static final FloatValue consumeForwardMultiplier$delegate;
    @NotNull
    private static final FloatValue consumeStrafeMultiplier$delegate;
    @NotNull
    private static final BoolValue consumeFoodOnly$delegate;
    @NotNull
    private static final BoolValue consumeDrinkOnly$delegate;
    @NotNull
    private static final ListValue bowPacket$delegate;
    @NotNull
    private static final FloatValue bowForwardMultiplier$delegate;
    @NotNull
    private static final FloatValue bowStrafeMultiplier$delegate;
    @NotNull
    private static final BoolValue soulSand$delegate;
    @NotNull
    private static final BoolValue liquidPush$delegate;
    private static boolean shouldSwap;
    private static boolean shouldBlink;
    private static boolean shouldNoSlow;
    private static boolean hasDropped;
    @NotNull
    private static final TickTimer BlinkTimer;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onSlowDown;

    private NoSlow() {
        super("NoSlow", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getSwordMode() {
        return (String)swordMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getReblinkTicks() {
        return ((Number)reblinkTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final float getBlockForwardMultiplier() {
        return ((Number)blockForwardMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final float getBlockStrafeMultiplier() {
        return ((Number)blockStrafeMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final String getConsumeMode() {
        return (String)consumeMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final float getConsumeForwardMultiplier() {
        return ((Number)consumeForwardMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final float getConsumeStrafeMultiplier() {
        return ((Number)consumeStrafeMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final boolean getConsumeFoodOnly() {
        return (Boolean)consumeFoodOnly$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getConsumeDrinkOnly() {
        return (Boolean)consumeDrinkOnly$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final String getBowPacket() {
        return (String)bowPacket$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9]);
    }

    private final float getBowForwardMultiplier() {
        return ((Number)bowForwardMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final float getBowStrafeMultiplier() {
        return ((Number)bowStrafeMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    public final boolean getSoulSand() {
        return (Boolean)soulSand$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    public final boolean getLiquidPush() {
        return (Boolean)liquidPush$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    @Override
    public void onDisable() {
        shouldSwap = false;
        shouldBlink = true;
        BlinkTimer.reset();
        BlinkUtils.INSTANCE.unblink();
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnSlowDown() {
        return onSlowDown;
    }

    private final float getMultiplier(Item item, boolean isForward) {
        Item item2 = item;
        return item2 instanceof ItemFood || item2 instanceof ItemPotion || item2 instanceof ItemBucketMilk ? (isForward ? this.getConsumeForwardMultiplier() : this.getConsumeStrafeMultiplier()) : (item2 instanceof ItemSword ? (isForward ? this.getBlockForwardMultiplier() : this.getBlockStrafeMultiplier()) : (item2 instanceof ItemBow ? (isForward ? this.getBowForwardMultiplier() : this.getBowStrafeMultiplier()) : 0.2f));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isUNCPBlocking() {
        if (!Intrinsics.areEqual(this.getSwordMode(), "UpdatedNCP")) return false;
        if (!this.getMc().gameSettings.keyBindUseItem.isKeyDown()) return false;
        ItemStack itemStack = this.getMc().thePlayer.getHeldItem();
        if (!((itemStack != null ? itemStack.getItem() : null) instanceof ItemSword)) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean usingItemFunc() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) return false;
        ItemStack itemStack = entityPlayerSP.getHeldItem();
        if (itemStack == null) return false;
        if (this.getMc().thePlayer.isUsingItem()) return true;
        ItemStack itemStack2 = this.getMc().thePlayer.getHeldItem();
        if ((itemStack2 != null ? itemStack2.getItem() : null) instanceof ItemSword) {
            if (KillAura.INSTANCE.getBlockStatus()) return true;
        }
        if (!this.isUNCPBlocking()) return false;
        return true;
    }

    private final void updateSlot() {
        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, (SilentHotbar.INSTANCE.getCurrentSlot() + 1) % 9, null, true, false, false, 52, null);
        SilentHotbar.INSTANCE.resetSlot(this, true);
    }

    private static final boolean reblinkTicks_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getSwordMode(), "Blink");
    }

    private static final boolean consumeFoodOnly_delegate$lambda$1() {
        return INSTANCE.getConsumeForwardMultiplier() > 0.2f || INSTANCE.getConsumeStrafeMultiplier() > 0.2f;
    }

    private static final boolean consumeDrinkOnly_delegate$lambda$2() {
        return INSTANCE.getConsumeForwardMultiplier() > 0.2f || INSTANCE.getConsumeStrafeMultiplier() > 0.2f;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onMotion$lambda$3(MotionEvent event) {
        block55: {
            block52: {
                block54: {
                    block53: {
                        block48: {
                            block49: {
                                block51: {
                                    block50: {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        v0 = NoSlow.INSTANCE.getMc().thePlayer;
                                        if (v0 == null) {
                                            return Unit.INSTANCE;
                                        }
                                        player = v0;
                                        v1 = player.getHeldItem();
                                        if (v1 == null) {
                                            return Unit.INSTANCE;
                                        }
                                        heldItem = v1;
                                        isUsingItem = NoSlow.INSTANCE.usingItemFunc();
                                        if (!MovementUtils.INSTANCE.getHasMotion() && !NoSlow.shouldSwap) {
                                            return Unit.INSTANCE;
                                        }
                                        if (!isUsingItem && !NoSlow.shouldSwap || heldItem.getItem() instanceof ItemSword || heldItem.getItem() instanceof ItemBow || (!NoSlow.INSTANCE.getConsumeFoodOnly() || !(heldItem.getItem() instanceof ItemFood)) && (!NoSlow.INSTANCE.getConsumeDrinkOnly() || !(heldItem.getItem() instanceof ItemPotion) && !(heldItem.getItem() instanceof ItemBucketMilk))) break block48;
                                        v2 = NoSlow.INSTANCE.getConsumeMode().toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(v2, "toLowerCase(...)");
                                        var4_4 = v2;
                                        switch (var4_4.hashCode()) {
                                            case -1183766399: {
                                                if (!var4_4.equals("intave")) {
                                                    ** break;
                                                }
                                                break block49;
                                            }
                                            case -346654649: {
                                                if (var4_4.equals("switchitem")) break;
                                                ** break;
                                            }
                                            case -295449920: {
                                                if (!var4_4.equals("updatedncp")) {
                                                    ** break;
                                                }
                                                break block50;
                                            }
                                            case -1831849900: {
                                                if (!var4_4.equals("invalidc08")) {
                                                    ** break;
                                                }
                                                break block51;
                                            }
                                            case 2986066: {
                                                if (!var4_4.equals("aac5")) ** break;
                                                PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(new BlockPos(-1, -1, -1), 255, heldItem, 0.0f, 0.0f, 0.0f), false, 2, null);
                                                ** break;
                                            }
                                        }
                                        if (event.getEventState() != EventState.PRE) ** break;
                                        NoSlow.INSTANCE.updateSlot();
                                        ** break;
                                    }
                                    if (event.getEventState() == EventState.PRE && NoSlow.shouldSwap) {
                                        NoSlow.INSTANCE.updateSlot();
                                        PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(BlockPos.ORIGIN, 255, heldItem, 0.0f, 0.0f, 0.0f), false, 2, null);
                                        NoSlow.shouldSwap = false;
                                        ** break;
                                    }
                                    break block48;
                                }
                                if (event.getEventState() == EventState.PRE && InventoryUtils.INSTANCE.hasSpaceInInventory() && player.ticksExisted % 3 == 0) {
                                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(new BlockPos(-1, -1, -1), 1, null, 0.0f, 0.0f, 0.0f), false, 2, null);
                                    ** break;
                                }
                                break block48;
                            }
                            if (event.getEventState() != EventState.PRE) ** break;
                            PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.UP), false, 2, null);
                        }
                        if (!(heldItem.getItem() instanceof ItemBow) || !isUsingItem && !NoSlow.shouldSwap) break block52;
                        v3 = NoSlow.INSTANCE.getBowPacket().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(v3, "toLowerCase(...)");
                        var4_4 = v3;
                        switch (var4_4.hashCode()) {
                            case -346654649: {
                                if (var4_4.equals("switchitem")) break;
                                ** break;
                            }
                            case -295449920: {
                                if (!var4_4.equals("updatedncp")) {
                                    ** break;
                                }
                                break block53;
                            }
                            case -1831849900: {
                                if (!var4_4.equals("invalidc08")) {
                                    ** break;
                                }
                                break block54;
                            }
                            case 2986066: {
                                if (!var4_4.equals("aac5")) ** break;
                                PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(new BlockPos(-1, -1, -1), 255, heldItem, 0.0f, 0.0f, 0.0f), false, 2, null);
                                ** break;
                            }
                        }
                        if (event.getEventState() != EventState.PRE) ** break;
                        NoSlow.INSTANCE.updateSlot();
                        ** break;
                    }
                    if (event.getEventState() == EventState.PRE && NoSlow.shouldSwap) {
                        NoSlow.INSTANCE.updateSlot();
                        PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(BlockPos.ORIGIN, 255, heldItem, 0.0f, 0.0f, 0.0f), false, 2, null);
                        NoSlow.shouldSwap = false;
                        ** break;
                    }
                    break block52;
                }
                if (event.getEventState() == EventState.PRE && InventoryUtils.INSTANCE.hasSpaceInInventory() && player.ticksExisted % 3 == 0) {
                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(new BlockPos(-1, -1, -1), 1, null, 0.0f, 0.0f, 0.0f), false, 2, null);
                }
            }
            if (!(heldItem.getItem() instanceof ItemSword) || !isUsingItem) break block55;
            v4 = NoSlow.INSTANCE.getSwordMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(v4, "toLowerCase(...)");
            var4_4 = v4;
            tmp = -1;
            switch (var4_4.hashCode()) {
                case -346654649: {
                    if (var4_4.equals("switchitem")) {
                        tmp = 1;
                    }
                    break;
                }
                case -295449920: {
                    if (var4_4.equals("updatedncp")) {
                        tmp = 2;
                    }
                    break;
                }
                case -1831849900: {
                    if (var4_4.equals("invalidc08")) {
                        tmp = 3;
                    }
                    break;
                }
                case 108891: {
                    if (var4_4.equals("ncp")) {
                        tmp = 4;
                    }
                    break;
                }
                case 2986066: {
                    if (var4_4.equals("aac5")) {
                        tmp = 5;
                    }
                    break;
                }
            }
            block20 : switch (tmp) {
                case 4: {
                    switch (WhenMappings.$EnumSwitchMapping$0[event.getEventState().ordinal()]) {
                        case 1: {
                            PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN), false, 2, null);
                            break block20;
                        }
                        case 2: {
                            PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(new BlockPos(-1, -1, -1), 255, heldItem, 0.0f, 0.0f, 0.0f), false, 2, null);
                            break block20;
                        }
                    }
                    return Unit.INSTANCE;
                }
                case 2: {
                    if (event.getEventState() != EventState.POST) break;
                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(BlockPos.ORIGIN, 255, heldItem, 0.0f, 0.0f, 0.0f), false, 2, null);
                    break;
                }
                case 5: {
                    if (event.getEventState() != EventState.POST) break;
                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(new BlockPos(-1, -1, -1), 255, player.getHeldItem(), 0.0f, 0.0f, 0.0f), false, 2, null);
                    break;
                }
                case 1: {
                    if (event.getEventState() != EventState.PRE) break;
                    NoSlow.INSTANCE.updateSlot();
                    break;
                }
                case 3: {
                    if (event.getEventState() != EventState.PRE || !InventoryUtils.INSTANCE.hasSpaceInInventory() || player.ticksExisted % 3 != 0) break;
                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(new BlockPos(-1, -1, -1), 1, null, 0.0f, 0.0f, 0.0f), false, 2, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$4(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        EntityPlayerSP entityPlayerSP = NoSlow.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (event2.isCancelled() || shouldSwap) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(INSTANCE.getConsumeMode(), "Drop")) {
            boolean isUsingItem;
            ItemStack itemStack = player.getHeldItem();
            if (!((itemStack != null ? itemStack.getItem() : null) instanceof ItemFood) || !PlayerExtensionKt.isMoving(player)) {
                shouldNoSlow = false;
                return Unit.INSTANCE;
            }
            boolean bl = isUsingItem = packet instanceof C08PacketPlayerBlockPlacement && ((C08PacketPlayerBlockPlacement)packet).getPlacedBlockDirection() == 255;
            if (!player.isUsingItem()) {
                shouldNoSlow = false;
                hasDropped = false;
            }
            if (isUsingItem && !hasDropped) {
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.DROP_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN), false, 2, null);
                shouldNoSlow = false;
                hasDropped = true;
            } else if (packet instanceof S2FPacketSetSlot && player.isUsingItem()) {
                if (((S2FPacketSetSlot)packet).func_149175_c() != 0 || ((S2FPacketSetSlot)packet).func_149173_d() != SilentHotbar.INSTANCE.getCurrentSlot() + 36) {
                    return Unit.INSTANCE;
                }
                event2.cancelEvent();
                shouldNoSlow = true;
                player.itemInUse = ((S2FPacketSetSlot)packet).func_149174_e();
                if (!player.isUsingItem()) {
                    player.itemInUseCount = 0;
                }
                player.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = ((S2FPacketSetSlot)packet).func_149174_e();
            }
        }
        if (Intrinsics.areEqual(INSTANCE.getSwordMode(), "Blink")) {
            Packet<?> packet2 = packet;
            if (packet2 instanceof C00Handshake || packet2 instanceof C00PacketServerQuery || packet2 instanceof C01PacketPing || packet2 instanceof C01PacketChatMessage || packet2 instanceof S01PacketPong) {
                return Unit.INSTANCE;
            }
            if (packet2 instanceof C07PacketPlayerDigging || packet2 instanceof C02PacketUseEntity || packet2 instanceof C12PacketUpdateSign || packet2 instanceof C19PacketResourcePackStatus) {
                BlinkTimer.update();
                if (shouldBlink && BlinkTimer.hasTimePassed(INSTANCE.getReblinkTicks()) && (!((Collection)BlinkUtils.INSTANCE.getPacketsReceived()).isEmpty() || !((Collection)BlinkUtils.INSTANCE.getPackets()).isEmpty())) {
                    BlinkUtils.INSTANCE.unblink();
                    BlinkTimer.reset();
                    shouldBlink = false;
                } else if (!BlinkTimer.hasTimePassed(INSTANCE.getReblinkTicks())) {
                    shouldBlink = true;
                }
                return Unit.INSTANCE;
            }
            if (packet2 instanceof S12PacketEntityVelocity) {
                if (NoSlow.INSTANCE.getMc().thePlayer.getEntityId() == ((S12PacketEntityVelocity)packet).entityID) {
                    BlinkUtils.INSTANCE.unblink();
                    return Unit.INSTANCE;
                }
            } else if (packet2 instanceof S27PacketExplosion) {
                if (!(((S27PacketExplosion)packet).field_149153_g == 0.0f && ((S27PacketExplosion)packet).field_149152_f == 0.0f && ((S27PacketExplosion)packet).field_149159_h == 0.0f)) {
                    BlinkUtils.INSTANCE.unblink();
                    return Unit.INSTANCE;
                }
            } else if (packet2 instanceof C03PacketPlayer && Intrinsics.areEqual(INSTANCE.getSwordMode(), "Blink") && PlayerExtensionKt.isMoving(player)) {
                ItemStack itemStack = player.getHeldItem();
                if ((itemStack != null ? itemStack.getItem() : null) instanceof ItemSword && INSTANCE.usingItemFunc()) {
                    if (shouldBlink) {
                        BlinkUtils.blink$default(BlinkUtils.INSTANCE, packet, event2, null, null, 12, null);
                    }
                } else {
                    shouldBlink = true;
                    BlinkUtils.INSTANCE.unblink();
                }
            }
        }
        if (packet instanceof C08PacketPlayerBlockPlacement) {
            ItemStack itemStack = ((C08PacketPlayerBlockPlacement)packet).getStack();
            if ((itemStack != null ? itemStack.getItem() : null) != null) {
                ItemStack itemStack2 = player.getHeldItem();
                if ((itemStack2 != null ? itemStack2.getItem() : null) != null) {
                    ItemStack itemStack3 = NoSlow.INSTANCE.getMc().thePlayer.getHeldItem();
                    if (Intrinsics.areEqual(((C08PacketPlayerBlockPlacement)packet).getStack().getItem(), itemStack3 != null ? itemStack3.getItem() : null) && (Intrinsics.areEqual(INSTANCE.getConsumeMode(), "UpdatedNCP") && (((C08PacketPlayerBlockPlacement)packet).getStack().getItem() instanceof ItemFood || ((C08PacketPlayerBlockPlacement)packet).getStack().getItem() instanceof ItemPotion || ((C08PacketPlayerBlockPlacement)packet).getStack().getItem() instanceof ItemBucketMilk) || Intrinsics.areEqual(INSTANCE.getBowPacket(), "UpdatedNCP") && ((C08PacketPlayerBlockPlacement)packet).getStack().getItem() instanceof ItemBow)) {
                        shouldSwap = true;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onSlowDown$lambda$5(SlowDownEvent event2) {
        Item heldItem;
        Intrinsics.checkNotNullParameter(event2, "event");
        ItemStack itemStack = NoSlow.INSTANCE.getMc().thePlayer.getHeldItem();
        Item item = heldItem = itemStack != null ? itemStack.getItem() : null;
        if (!(heldItem instanceof ItemSword)) {
            if (!INSTANCE.getConsumeFoodOnly() && heldItem instanceof ItemFood || !INSTANCE.getConsumeDrinkOnly() && (heldItem instanceof ItemPotion || heldItem instanceof ItemBucketMilk)) {
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(INSTANCE.getConsumeMode(), "Drop") && !shouldNoSlow) {
                return Unit.INSTANCE;
            }
        }
        event2.setForward(INSTANCE.getMultiplier(heldItem, true));
        event2.setStrafe(INSTANCE.getMultiplier(heldItem, false));
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NoSlow.class, "swordMode", "getSwordMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "reblinkTicks", "getReblinkTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "blockForwardMultiplier", "getBlockForwardMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "blockStrafeMultiplier", "getBlockStrafeMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "consumeMode", "getConsumeMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "consumeForwardMultiplier", "getConsumeForwardMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "consumeStrafeMultiplier", "getConsumeStrafeMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "consumeFoodOnly", "getConsumeFoodOnly()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "consumeDrinkOnly", "getConsumeDrinkOnly()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "bowPacket", "getBowPacket()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "bowForwardMultiplier", "getBowForwardMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "bowStrafeMultiplier", "getBowStrafeMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "soulSand", "getSoulSand()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoSlow.class, "liquidPush", "getLiquidPush()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new NoSlow();
        object = new String[]{"None", "NCP", "UpdatedNCP", "AAC5", "SwitchItem", "InvalidC08", "Blink"};
        swordMode$delegate = Configurable.choices$default(INSTANCE, "SwordMode", (String[])object, "None", null, 8, null);
        reblinkTicks$delegate = Configurable.int$default(INSTANCE, "ReblinkTicks", 10, new IntRange(1, 20), null, NoSlow::reblinkTicks_delegate$lambda$0, 8, null);
        blockForwardMultiplier$delegate = Configurable.float$default(INSTANCE, "BlockForwardMultiplier", 1.0f, RangesKt.rangeTo(0.2f, 1.0f), null, null, 24, null);
        blockStrafeMultiplier$delegate = Configurable.float$default(INSTANCE, "BlockStrafeMultiplier", 1.0f, RangesKt.rangeTo(0.2f, 1.0f), null, null, 24, null);
        object = new String[]{"None", "UpdatedNCP", "AAC5", "SwitchItem", "InvalidC08", "Intave", "Drop"};
        consumeMode$delegate = Configurable.choices$default(INSTANCE, "ConsumeMode", (String[])object, "None", null, 8, null);
        consumeForwardMultiplier$delegate = Configurable.float$default(INSTANCE, "ConsumeForwardMultiplier", 1.0f, RangesKt.rangeTo(0.2f, 1.0f), null, null, 24, null);
        consumeStrafeMultiplier$delegate = Configurable.float$default(INSTANCE, "ConsumeStrafeMultiplier", 1.0f, RangesKt.rangeTo(0.2f, 1.0f), null, null, 24, null);
        consumeFoodOnly$delegate = INSTANCE.boolean("ConsumeFood", true, NoSlow::consumeFoodOnly_delegate$lambda$1);
        consumeDrinkOnly$delegate = INSTANCE.boolean("ConsumeDrink", true, NoSlow::consumeDrinkOnly_delegate$lambda$2);
        object = new String[]{"None", "UpdatedNCP", "AAC5", "SwitchItem", "InvalidC08"};
        bowPacket$delegate = Configurable.choices$default(INSTANCE, "BowMode", (String[])object, "None", null, 8, null);
        bowForwardMultiplier$delegate = Configurable.float$default(INSTANCE, "BowForwardMultiplier", 1.0f, RangesKt.rangeTo(0.2f, 1.0f), null, null, 24, null);
        bowStrafeMultiplier$delegate = Configurable.float$default(INSTANCE, "BowStrafeMultiplier", 1.0f, RangesKt.rangeTo(0.2f, 1.0f), null, null, 24, null);
        soulSand$delegate = Configurable.boolean$default(INSTANCE, "SoulSand", true, null, 4, null);
        liquidPush$delegate = Configurable.boolean$default(INSTANCE, "LiquidPush", true, null, 4, null);
        shouldBlink = true;
        BlinkTimer = new TickTimer();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = NoSlow::onMotion$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoSlow::onPacket$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = NoSlow::onSlowDown$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(SlowDownEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onSlowDown = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EventState.values().length];
            try {
                nArray[EventState.PRE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EventState.POST.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

