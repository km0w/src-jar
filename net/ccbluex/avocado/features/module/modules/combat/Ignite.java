/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.block.BlockAir;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/Ignite;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "lighter", "", "getLighter", "()Z", "lighter$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "lavaBucket", "getLavaBucket", "lavaBucket$delegate", "msTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nIgnite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ignite.kt\nnet/ccbluex/avocado/features/module/modules/combat/Ignite\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,127:1\n22#2,7:128\n*S KotlinDebug\n*F\n+ 1 Ignite.kt\nnet/ccbluex/avocado/features/module/modules/combat/Ignite\n*L\n37#1:128,7\n*E\n"})
public final class Ignite
extends Module {
    @NotNull
    public static final Ignite INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue lighter$delegate;
    @NotNull
    private static final BoolValue lavaBucket$delegate;
    @NotNull
    private static final MSTimer msTimer;
    @NotNull
    private static final Unit onUpdate;

    private Ignite() {
        super("Ignite", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getLighter() {
        return (Boolean)lighter$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getLavaBucket() {
        return (Boolean)lavaBucket$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        int n;
        Integer n2;
        Integer lighterInHotbar;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!msTimer.hasTimePassed(500)) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP entityPlayerSP = Ignite.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = Ignite.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        if (INSTANCE.getLighter()) {
            Item item = Items.flint_and_steel;
            Intrinsics.checkNotNullExpressionValue(item, "flint_and_steel");
            v3 = InventoryUtils.INSTANCE.findItem(36, 44, item);
        } else {
            v3 = lighterInHotbar = null;
        }
        if (INSTANCE.getLavaBucket()) {
            Item item = Items.lava_bucket;
            Intrinsics.checkNotNullExpressionValue(item, "lava_bucket");
            n2 = InventoryUtils.INSTANCE.findItem(36, 44, item);
        } else {
            n2 = null;
        }
        Integer lavaInHotbar = n2;
        Integer n3 = lighterInHotbar;
        if (n3 != null) {
            n = n3;
        } else {
            Integer n4 = lavaInHotbar;
            if (n4 != null) {
                n = n4;
            } else {
                return Unit.INSTANCE;
            }
        }
        int fireInHotbar = n;
        for (Entity entity : world.loadedEntityList) {
            BlockPos blockPos;
            if (!EntityUtils.INSTANCE.isSelected(entity, true) || entity.isBurning() || player.getDistanceSq(blockPos = entity.getPosition()) >= 22.3) continue;
            Intrinsics.checkNotNull(blockPos);
            if (!BlockExtensionKt.isReplaceable(blockPos) || !(BlockExtensionKt.getBlock(blockPos) instanceof BlockAir)) continue;
            RotationUtils.INSTANCE.setResetTicks(RotationUtils.INSTANCE.getResetTicks() + 1);
            SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, fireInHotbar, 0, true, false, false, 32, null);
            ItemStack itemStack = ItemUtilsKt.hotBarSlot(player, fireInHotbar).getStack();
            if (itemStack.getItem() instanceof ItemBucket) {
                double diffX = (double)blockPos.getX() + 0.5 - player.posX;
                double diffY = (double)blockPos.getY() + 0.5 - (player.getEntityBoundingBox().minY + (double)player.getEyeHeight());
                double diffZ = (double)blockPos.getZ() + 0.5 - player.posZ;
                double sqrt = Math.sqrt(diffX * diffX + diffZ * diffZ);
                float yaw = MathExtensionsKt.toDegreesF(Math.atan2(diffZ, diffX)) - 90.0f;
                float pitch = -MathExtensionsKt.toDegreesF(Math.atan2(diffY, sqrt));
                PacketUtils.sendPacket$default(new C03PacketPlayer.C05PacketPlayerLook(player.rotationYaw + MathHelper.wrapAngleTo180_float(yaw - player.rotationYaw), player.rotationPitch + MathHelper.wrapAngleTo180_float(pitch - player.rotationPitch), player.onGround), false, 2, null);
                Intrinsics.checkNotNull(itemStack);
                PlayerExtensionKt.sendUseItem(player, itemStack);
            } else {
                for (EnumFacing side : EntriesMappings.entries$0) {
                    BlockPos neighbor = blockPos.offset(side);
                    Intrinsics.checkNotNull(neighbor);
                    if (!BlockExtensionKt.canBeClicked(neighbor)) continue;
                    double diffX = (double)neighbor.getX() + 0.5 - player.posX;
                    double diffY = (double)neighbor.getY() + 0.5 - (player.getEntityBoundingBox().minY + (double)player.getEyeHeight());
                    double diffZ = (double)neighbor.getZ() + 0.5 - player.posZ;
                    double sqrt = Math.sqrt(diffX * diffX + diffZ * diffZ);
                    float yaw = MathExtensionsKt.toDegreesF(Math.atan2(diffZ, diffX)) - 90.0f;
                    float pitch = -MathExtensionsKt.toDegreesF(Math.atan2(diffY, sqrt));
                    PacketUtils.sendPacket$default(new C03PacketPlayer.C05PacketPlayerLook(player.rotationYaw + MathHelper.wrapAngleTo180_float(yaw - player.rotationYaw), player.rotationPitch + MathHelper.wrapAngleTo180_float(pitch - player.rotationPitch), player.onGround), false, 2, null);
                    EnumFacing enumFacing = side.getOpposite();
                    Intrinsics.checkNotNullExpressionValue(enumFacing, "getOpposite(...)");
                    if (!PlayerExtensionKt.onPlayerRightClick(player, neighbor, enumFacing, new Vec3(side.getDirectionVec()), itemStack)) continue;
                    player.swingItem();
                    break;
                }
            }
            SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, player.inventory.currentItem, null, true, false, true, 4, null);
            PacketUtils.sendPacket$default(new C03PacketPlayer.C05PacketPlayerLook(player.rotationYaw, player.rotationPitch, player.onGround), false, 2, null);
            SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, INSTANCE, false, 2, null);
            msTimer.reset();
            break;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Ignite.class, "lighter", "getLighter()Z", 0)), Reflection.property1(new PropertyReference1Impl(Ignite.class, "lavaBucket", "getLavaBucket()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Ignite();
        lighter$delegate = Configurable.boolean$default(INSTANCE, "Lighter", true, null, 4, null);
        lavaBucket$delegate = Configurable.boolean$default(INSTANCE, "Lava", true, null, 4, null);
        msTimer = new MSTimer();
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = Ignite::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class EntriesMappings {
        public static final /* synthetic */ EnumEntries<EnumFacing> entries$0;

        static {
            entries$0 = EnumEntriesKt.enumEntries((Enum[])EnumFacing.values());
        }
    }
}

