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
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u00020\u000b\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/FastBow;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "packets", "", "getPackets", "()I", "packets$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFastBow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastBow.kt\nnet/ccbluex/avocado/features/module/modules/combat/FastBow\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,57:1\n22#2,7:58\n*S KotlinDebug\n*F\n+ 1 FastBow.kt\nnet/ccbluex/avocado/features/module/modules/combat/FastBow\n*L\n27#1:58,7\n*E\n"})
public final class FastBow
extends Module {
    @NotNull
    public static final FastBow INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue packets$delegate;
    @NotNull
    private static final Unit onUpdate;

    private FastBow() {
        super("FastBow", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final int getPackets() {
        return ((Number)packets$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = FastBow.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!thePlayer.isUsingItem()) {
            return Unit.INSTANCE;
        }
        ItemStack currentItem = thePlayer.inventory.getCurrentItem();
        if (currentItem != null && currentItem.getItem() instanceof ItemBow) {
            PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(BlockPos.ORIGIN, 255, FastBow.INSTANCE.getMc().thePlayer.getCurrentEquippedItem(), 0.0f, 0.0f, 0.0f), false, 2, null);
            Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
            if (rotation == null) {
                rotation = PlayerExtensionKt.getRotation(thePlayer);
            }
            Rotation rotation2 = rotation;
            float yaw = rotation2.component1();
            float pitch = rotation2.component2();
            int n = INSTANCE.getPackets();
            int n2 = 0;
            while (n2 < n) {
                int it2 = n2++;
                boolean bl = false;
                PacketUtils.sendPacket$default(new C03PacketPlayer.C05PacketPlayerLook(yaw, pitch, true), false, 2, null);
            }
            PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN), false, 2, null);
            thePlayer.itemInUseCount = currentItem.getMaxItemUseDuration() - 1;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FastBow.class, "packets", "getPackets()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FastBow();
        packets$delegate = Configurable.int$default(INSTANCE, "Packets", 20, new IntRange(3, 20), null, null, 24, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = FastBow::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

