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
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.timing.TickTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u0019H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/Eagle;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "maxSneakTime", "Lkotlin/ranges/IntRange;", "getMaxSneakTime", "()Lkotlin/ranges/IntRange;", "maxSneakTime$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "onlyWhenLookingDown", "", "getOnlyWhenLookingDown", "()Z", "onlyWhenLookingDown$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "lookDownThreshold", "", "getLookDownThreshold", "()F", "lookDownThreshold$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "sneakTimer", "Lnet/ccbluex/avocado/utils/timing/TickTimer;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nEagle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Eagle.kt\nnet/ccbluex/avocado/features/module/modules/player/Eagle\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,50:1\n22#2,7:51\n*S KotlinDebug\n*F\n+ 1 Eagle.kt\nnet/ccbluex/avocado/features/module/modules/player/Eagle\n*L\n26#1:51,7\n*E\n"})
public final class Eagle
extends Module {
    @NotNull
    public static final Eagle INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntRangeValue maxSneakTime$delegate;
    @NotNull
    private static final BoolValue onlyWhenLookingDown$delegate;
    @NotNull
    private static final FloatValue lookDownThreshold$delegate;
    @NotNull
    private static final TickTimer sneakTimer;
    @NotNull
    private static final Unit onUpdate;

    private Eagle() {
        super("Eagle", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final IntRange getMaxSneakTime() {
        return (IntRange)maxSneakTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getOnlyWhenLookingDown() {
        return (Boolean)onlyWhenLookingDown$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final float getLookDownThreshold() {
        return ((Number)lookDownThreshold$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @Override
    public void onDisable() {
        sneakTimer.reset();
        if (!GameSettings.isKeyDown(this.getMc().gameSettings.keyBindSneak)) {
            this.getMc().gameSettings.keyBindSneak.pressed = false;
        }
    }

    private static final boolean lookDownThreshold_delegate$lambda$0() {
        return INSTANCE.getOnlyWhenLookingDown();
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Eagle.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (GameSettings.isKeyDown(Eagle.INSTANCE.getMc().gameSettings.keyBindSneak)) {
            return Unit.INSTANCE;
        }
        if (thePlayer.onGround) {
            BlockPos blockPos = new BlockPos(thePlayer).down();
            Intrinsics.checkNotNullExpressionValue(blockPos, "down(...)");
            if (Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos), Blocks.air)) {
                boolean shouldSneak = !INSTANCE.getOnlyWhenLookingDown() || thePlayer.rotationPitch >= INSTANCE.getLookDownThreshold();
                Eagle.INSTANCE.getMc().gameSettings.keyBindSneak.pressed = shouldSneak && !GameSettings.isKeyDown(Eagle.INSTANCE.getMc().gameSettings.keyBindSneak);
                return Unit.INSTANCE;
            }
        }
        if (sneakTimer.hasTimePassed(RangesKt.random(INSTANCE.getMaxSneakTime(), (Random)Random.Default))) {
            Eagle.INSTANCE.getMc().gameSettings.keyBindSneak.pressed = false;
            sneakTimer.reset();
            return Unit.INSTANCE;
        }
        sneakTimer.update();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Eagle.class, "maxSneakTime", "getMaxSneakTime()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Eagle.class, "onlyWhenLookingDown", "getOnlyWhenLookingDown()Z", 0)), Reflection.property1(new PropertyReference1Impl(Eagle.class, "lookDownThreshold", "getLookDownThreshold()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Eagle();
        maxSneakTime$delegate = Configurable.intRange$default(INSTANCE, "MaxSneakTime", new IntRange(1, 5), new IntRange(0, 20), null, null, 24, null);
        onlyWhenLookingDown$delegate = Configurable.boolean$default(INSTANCE, "OnlyWhenLookingDown", false, null, 4, null);
        lookDownThreshold$delegate = Configurable.float$default(INSTANCE, "LookDownThreshold", 45.0f, RangesKt.rangeTo(0.0f, 90.0f), null, Eagle::lookDownThreshold_delegate$lambda$0, 8, null);
        sneakTimer = new TickTimer();
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = Eagle::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

