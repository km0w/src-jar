/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\f\u001a\u00020\u000b\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/IceSpeed;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "onEnable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nIceSpeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IceSpeed.kt\nnet/ccbluex/avocado/features/module/modules/movement/IceSpeed\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,77:1\n1#2:78\n22#3,7:79\n*S KotlinDebug\n*F\n+ 1 IceSpeed.kt\nnet/ccbluex/avocado/features/module/modules/movement/IceSpeed\n*L\n27#1:79,7\n*E\n"})
public final class IceSpeed
extends Module {
    @NotNull
    public static final IceSpeed INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final Unit onUpdate;

    private IceSpeed() {
        super("IceSpeed", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @Override
    public void onEnable() {
        if (Intrinsics.areEqual(this.getMode(), "NCP")) {
            Blocks.ice.slipperiness = 0.39f;
            Blocks.packed_ice.slipperiness = 0.39f;
        }
        super.onEnable();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @Override
    public void onDisable() {
        Blocks.ice.slipperiness = 0.98f;
        Blocks.packed_ice.slipperiness = 0.98f;
        super.onDisable();
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String mode = INSTANCE.getMode();
        if (Intrinsics.areEqual(mode, "NCP")) {
            Blocks.ice.slipperiness = 0.39f;
            Blocks.packed_ice.slipperiness = 0.39f;
        } else {
            Blocks.ice.slipperiness = 0.98f;
            Blocks.packed_ice.slipperiness = 0.98f;
        }
        EntityPlayerSP entityPlayerSP = IceSpeed.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!thePlayer.onGround || thePlayer.isOnLadder() || thePlayer.isSneaking() || !thePlayer.isSprinting() || !PlayerExtensionKt.isMoving(thePlayer)) {
            return Unit.INSTANCE;
        }
        BlockPos blockPos = thePlayer.getPosition().down();
        Intrinsics.checkNotNullExpressionValue(blockPos, "down(...)");
        Block it2 = BlockExtensionKt.getBlock(blockPos);
        boolean bl = false;
        boolean bl2 = !Intrinsics.areEqual(it2, Blocks.ice) && !Intrinsics.areEqual(it2, Blocks.packed_ice);
        if (bl2) {
            return Unit.INSTANCE;
        }
        String string = mode;
        if (Intrinsics.areEqual(string, "AAC")) {
            thePlayer.motionX *= 1.342;
            thePlayer.motionZ *= 1.342;
            Blocks.ice.slipperiness = 0.6f;
            Blocks.packed_ice.slipperiness = 0.6f;
        } else if (Intrinsics.areEqual(string, "Spartan")) {
            BlockPos blockPos2 = new BlockPos(thePlayer).up(2);
            Intrinsics.checkNotNullExpressionValue(blockPos2, "up(...)");
            Block upBlock = BlockExtensionKt.getBlock(blockPos2);
            if (!Intrinsics.areEqual(upBlock, Blocks.air)) {
                thePlayer.motionX *= 1.342;
                thePlayer.motionZ *= 1.342;
            } else {
                thePlayer.motionX *= 1.18;
                thePlayer.motionZ *= 1.18;
            }
            Blocks.ice.slipperiness = 0.6f;
            Blocks.packed_ice.slipperiness = 0.6f;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(IceSpeed.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new IceSpeed();
        object = new String[]{"NCP", "AAC", "Spartan"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "NCP", null, 8, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = IceSpeed::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

