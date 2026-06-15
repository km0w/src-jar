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
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.movement.FallingPlayer;
import net.minecraft.block.BlockAir;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0011R\u0013\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/SafeWalk;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "airSafe", "", "getAirSafe", "()Z", "airSafe$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "maxFallDistanceValue", "Lnet/ccbluex/avocado/config/IntValue;", "lastGroundY", "", "Ljava/lang/Double;", "lastCollisionY", "", "Ljava/lang/Integer;", "onMove", "", "getOnMove", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSafeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeWalk.kt\nnet/ccbluex/avocado/features/module/modules/movement/SafeWalk\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,43:1\n22#2,7:44\n*S KotlinDebug\n*F\n+ 1 SafeWalk.kt\nnet/ccbluex/avocado/features/module/modules/movement/SafeWalk\n*L\n25#1:44,7\n*E\n"})
public final class SafeWalk
extends Module {
    @NotNull
    public static final SafeWalk INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue airSafe$delegate;
    @NotNull
    private static final IntValue maxFallDistanceValue;
    @Nullable
    private static Double lastGroundY;
    @Nullable
    private static Integer lastCollisionY;
    @NotNull
    private static final Unit onMove;

    private SafeWalk() {
        super("SafeWalk", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getAirSafe() {
        return (Boolean)airSafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onMove$lambda$0(MoveEvent event) {
        block7: {
            Intrinsics.checkNotNullParameter(event, "event");
            v0 = SafeWalk.INSTANCE.getMc().thePlayer;
            if (v0 == null) {
                return Unit.INSTANCE;
            }
            player = v0;
            if (player.capabilities.allowFlying || player.capabilities.isFlying || !SafeWalk.INSTANCE.getMc().playerController.gameIsSurvivalOrAdventure()) {
                return Unit.INSTANCE;
            }
            if (!SafeWalk.maxFallDistanceValue.isMinimal() && player.onGround) {
                v1 = new BlockPos(player).down();
                Intrinsics.checkNotNullExpressionValue(v1, "down(...)");
                if (!(BlockExtensionKt.getBlock(v1) instanceof BlockAir)) {
                    SafeWalk.lastGroundY = player.posY;
                    v2 = new FallingPlayer(player, true).findCollision(60);
                    v3 = v2 != null && (v2 = v2.getPos()) != null ? Integer.valueOf(v2.getY()) : (SafeWalk.lastCollisionY = null);
                }
            }
            if (!SafeWalk.INSTANCE.getAirSafe() && !player.onGround) break block7;
            if (SafeWalk.maxFallDistanceValue.isMinimal()) ** GOTO lbl-1000
            if (SafeWalk.lastGroundY != null && SafeWalk.lastCollisionY != null) {
                v4 = SafeWalk.lastGroundY;
                Intrinsics.checkNotNull(v4);
                v5 = v4;
                v6 = SafeWalk.lastCollisionY;
                Intrinsics.checkNotNull(v6);
                ** if (!(v5 - (double)v6.intValue() > (double)(((Number)SafeWalk.maxFallDistanceValue.get()).intValue() + 1))) goto lbl-1000
            }
            ** GOTO lbl-1000
lbl-1000:
            // 2 sources

            {
                v7 = true;
                ** GOTO lbl30
            }
lbl-1000:
            // 2 sources

            {
                v7 = false;
            }
lbl30:
            // 2 sources

            event.setSafeWalk(v7);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SafeWalk.class, "airSafe", "getAirSafe()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new SafeWalk();
        airSafe$delegate = Configurable.boolean$default(INSTANCE, "AirSafe", false, null, 4, null);
        maxFallDistanceValue = Configurable.int$default(INSTANCE, "MaxFallDistance", 5, new IntRange(0, 100), null, null, 24, null);
        object = INSTANCE;
        Function1<MoveEvent, Unit> action$iv = SafeWalk::onMove$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<MoveEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
    }
}

