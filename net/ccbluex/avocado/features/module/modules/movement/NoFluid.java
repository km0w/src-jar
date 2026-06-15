/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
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
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.block.BlockStaticLiquid;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/NoFluid;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "waterValue", "", "getWaterValue", "()Z", "waterValue$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "lavaValue", "getLavaValue", "lavaValue$delegate", "oldGrim", "getOldGrim", "oldGrim$delegate", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNoFluid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoFluid.kt\nnet/ccbluex/avocado/features/module/modules/movement/NoFluid\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,30:1\n1863#2,2:31\n22#3,7:33\n*S KotlinDebug\n*F\n+ 1 NoFluid.kt\nnet/ccbluex/avocado/features/module/modules/movement/NoFluid\n*L\n23#1:31,2\n21#1:33,7\n*E\n"})
public final class NoFluid
extends Module {
    @NotNull
    public static final NoFluid INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue waterValue$delegate;
    @NotNull
    private static final BoolValue lavaValue$delegate;
    @NotNull
    private static final BoolValue oldGrim$delegate;
    @NotNull
    private static final Unit onUpdate;

    private NoFluid() {
        super("NoFluid", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    public final boolean getWaterValue() {
        return (Boolean)waterValue$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getLavaValue() {
        return (Boolean)lavaValue$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getOldGrim() {
        return (Boolean)oldGrim$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if ((INSTANCE.getWaterValue() || INSTANCE.getLavaValue()) && INSTANCE.getOldGrim()) {
            BlockStaticLiquid[] blockStaticLiquidArray = new BlockStaticLiquid[]{Blocks.water, Blocks.lava};
            Iterable $this$forEach$iv = BlockUtils.searchBlocks$default(BlockUtils.INSTANCE, 2, SetsKt.setOf(blockStaticLiquidArray), null, null, 12, null).keySet();
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                BlockPos it2 = (BlockPos)element$iv;
                boolean bl = false;
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, it2, EnumFacing.DOWN), false, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NoFluid.class, "waterValue", "getWaterValue()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoFluid.class, "lavaValue", "getLavaValue()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoFluid.class, "oldGrim", "getOldGrim()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new NoFluid();
        waterValue$delegate = Configurable.boolean$default(INSTANCE, "Water", true, null, 4, null);
        lavaValue$delegate = Configurable.boolean$default(INSTANCE, "Lava", true, null, 4, null);
        oldGrim$delegate = Configurable.boolean$default(INSTANCE, "OldGrim", false, null, 4, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = NoFluid::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

