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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\f\u001a\u00020\r\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0011\u001a\u00020\r\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/ReverseStep;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "motion", "", "getMotion", "()F", "motion$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "jumped", "", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onJump", "getOnJump", "Avocado"})
@SourceDebugExtension(value={"SMAP\nReverseStep.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReverseStep.kt\nnet/ccbluex/avocado/features/module/modules/movement/ReverseStep\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,57:1\n22#2,7:58\n22#2,7:65\n*S KotlinDebug\n*F\n+ 1 ReverseStep.kt\nnet/ccbluex/avocado/features/module/modules/movement/ReverseStep\n*L\n22#1:58,7\n52#1:65,7\n*E\n"})
public final class ReverseStep
extends Module {
    @NotNull
    public static final ReverseStep INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue motion$delegate;
    private static boolean jumped;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onJump;

    private ReverseStep() {
        super("ReverseStep", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final float getMotion() {
        return ((Number)motion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    private static final boolean onUpdate$lambda$2$lambda$0(Block it) {
        return it instanceof BlockLiquid;
    }

    private static final boolean onUpdate$lambda$2$lambda$1(Block it) {
        return it instanceof BlockLiquid;
    }

    private static final Unit onUpdate$lambda$2(UpdateEvent it) {
        EntityPlayerSP thePlayer;
        block9: {
            block8: {
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP entityPlayerSP = ReverseStep.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return Unit.INSTANCE;
                }
                thePlayer = entityPlayerSP;
                if (thePlayer.onGround) {
                    jumped = false;
                }
                if (thePlayer.motionY > 0.0) {
                    jumped = true;
                }
                if (!INSTANCE.handleEvents()) {
                    return Unit.INSTANCE;
                }
                AxisAlignedBB axisAlignedBB = thePlayer.getEntityBoundingBox();
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
                if (BlockUtils.INSTANCE.collideBlock(axisAlignedBB, ReverseStep::onUpdate$lambda$2$lambda$0)) break block8;
                AxisAlignedBB axisAlignedBB2 = AxisAlignedBB.fromBounds(thePlayer.getEntityBoundingBox().maxX, thePlayer.getEntityBoundingBox().maxY, thePlayer.getEntityBoundingBox().maxZ, thePlayer.getEntityBoundingBox().minX, thePlayer.getEntityBoundingBox().minY - 0.01, thePlayer.getEntityBoundingBox().minZ);
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB2, "fromBounds(...)");
                if (!BlockUtils.INSTANCE.collideBlock(axisAlignedBB2, ReverseStep::onUpdate$lambda$2$lambda$1)) break block9;
            }
            return Unit.INSTANCE;
        }
        if (!ReverseStep.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown() && !thePlayer.onGround && !thePlayer.movementInput.jump && thePlayer.motionY <= 0.0 && thePlayer.fallDistance <= 1.0f && !jumped) {
            thePlayer.motionY = -INSTANCE.getMotion();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$3(JumpEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        jumped = true;
        return Unit.INSTANCE;
    }

    static {
        boolean always$iv;
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ReverseStep.class, "motion", "getMotion()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new ReverseStep();
        motion$delegate = Configurable.float$default(INSTANCE, "Motion", 1.0f, RangesKt.rangeTo(0.21f, 4.0f), null, null, 24, null);
        object = INSTANCE;
        boolean bl = true;
        Function1<Event, Unit> action$iv = ReverseStep::onUpdate$lambda$2;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = ReverseStep::onJump$lambda$3;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
    }
}

