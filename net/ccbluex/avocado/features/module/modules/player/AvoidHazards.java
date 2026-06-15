/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/AvoidHazards;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "fire", "", "getFire", "()Z", "fire$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "cobweb", "getCobweb", "cobweb$delegate", "cactus", "getCactus", "cactus$delegate", "lava", "getLava", "lava$delegate", "water", "getWater", "water$delegate", "plate", "getPlate", "plate$delegate", "snow", "getSnow", "snow$delegate", "onBlockBB", "", "getOnBlockBB", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAvoidHazards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvoidHazards.kt\nnet/ccbluex/avocado/features/module/modules/player/AvoidHazards\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,49:1\n22#2,7:50\n*S KotlinDebug\n*F\n+ 1 AvoidHazards.kt\nnet/ccbluex/avocado/features/module/modules/player/AvoidHazards\n*L\n19#1:50,7\n*E\n"})
public final class AvoidHazards
extends Module {
    @NotNull
    public static final AvoidHazards INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue fire$delegate;
    @NotNull
    private static final BoolValue cobweb$delegate;
    @NotNull
    private static final BoolValue cactus$delegate;
    @NotNull
    private static final BoolValue lava$delegate;
    @NotNull
    private static final BoolValue water$delegate;
    @NotNull
    private static final BoolValue plate$delegate;
    @NotNull
    private static final BoolValue snow$delegate;
    @NotNull
    private static final Unit onBlockBB;

    private AvoidHazards() {
        super("AvoidHazards", Category.WORLD, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getFire() {
        return (Boolean)fire$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getCobweb() {
        return (Boolean)cobweb$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getCactus() {
        return (Boolean)cactus$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getLava() {
        return (Boolean)lava$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getWater() {
        return (Boolean)water$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getPlate() {
        return (Boolean)plate$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getSnow() {
        return (Boolean)snow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    @NotNull
    public final Unit getOnBlockBB() {
        return onBlockBB;
    }

    private static final Unit onBlockBB$lambda$0(BlockBBEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        EntityPlayerSP entityPlayerSP = AvoidHazards.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        Block block = e2.getBlock();
        if (Intrinsics.areEqual(block, Blocks.fire)) {
            if (!INSTANCE.getFire()) {
                return Unit.INSTANCE;
            }
        } else if (Intrinsics.areEqual(block, Blocks.web)) {
            if (!INSTANCE.getCobweb()) {
                return Unit.INSTANCE;
            }
        } else if (Intrinsics.areEqual(block, Blocks.snow)) {
            if (!INSTANCE.getSnow()) {
                return Unit.INSTANCE;
            }
        } else if (Intrinsics.areEqual(block, Blocks.cactus)) {
            if (!INSTANCE.getCactus()) {
                return Unit.INSTANCE;
            }
        } else if (Intrinsics.areEqual(block, Blocks.water) || Intrinsics.areEqual(block, Blocks.flowing_water)) {
            if (!INSTANCE.getWater() || (double)thePlayer.fallDistance >= 3.34627 || thePlayer.isInWater()) {
                return Unit.INSTANCE;
            }
        } else if (Intrinsics.areEqual(block, Blocks.lava) || Intrinsics.areEqual(block, Blocks.flowing_lava)) {
            if (!INSTANCE.getLava()) {
                return Unit.INSTANCE;
            }
        } else {
            if (Intrinsics.areEqual(block, Blocks.wooden_pressure_plate) || Intrinsics.areEqual(block, Blocks.stone_pressure_plate) || Intrinsics.areEqual(block, Blocks.light_weighted_pressure_plate) || Intrinsics.areEqual(block, Blocks.heavy_weighted_pressure_plate)) {
                if (INSTANCE.getPlate()) {
                    e2.setBoundingBox(new AxisAlignedBB(e2.getX(), e2.getY(), e2.getZ(), (double)e2.getX() + 1.0, (double)e2.getY() + 0.25, (double)e2.getZ() + 1.0));
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        e2.setBoundingBox(new AxisAlignedBB(e2.getX(), e2.getY(), e2.getZ(), (double)e2.getX() + 1.0, (double)e2.getY() + 1.0, (double)e2.getZ() + 1.0));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AvoidHazards.class, "fire", "getFire()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvoidHazards.class, "cobweb", "getCobweb()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvoidHazards.class, "cactus", "getCactus()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvoidHazards.class, "lava", "getLava()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvoidHazards.class, "water", "getWater()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvoidHazards.class, "plate", "getPlate()Z", 0)), Reflection.property1(new PropertyReference1Impl(AvoidHazards.class, "snow", "getSnow()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AvoidHazards();
        fire$delegate = Configurable.boolean$default(INSTANCE, "Fire", true, null, 4, null);
        cobweb$delegate = Configurable.boolean$default(INSTANCE, "Cobweb", true, null, 4, null);
        cactus$delegate = Configurable.boolean$default(INSTANCE, "Cactus", true, null, 4, null);
        lava$delegate = Configurable.boolean$default(INSTANCE, "Lava", true, null, 4, null);
        water$delegate = Configurable.boolean$default(INSTANCE, "Water", true, null, 4, null);
        plate$delegate = Configurable.boolean$default(INSTANCE, "PressurePlate", true, null, 4, null);
        snow$delegate = Configurable.boolean$default(INSTANCE, "Snow", true, null, 4, null);
        object = INSTANCE;
        Function1<BlockBBEvent, Unit> action$iv = AvoidHazards::onBlockBB$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<BlockBBEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBlockBB = Unit.INSTANCE;
    }
}

