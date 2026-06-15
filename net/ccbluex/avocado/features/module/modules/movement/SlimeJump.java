/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.Locale;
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
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.minecraft.block.BlockSlime;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/SlimeJump;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "motion", "", "getMotion", "()F", "motion$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "onJump", "", "getOnJump", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSlimeJump.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlimeJump.kt\nnet/ccbluex/avocado/features/module/modules/movement/SlimeJump\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,32:1\n22#2,7:33\n*S KotlinDebug\n*F\n+ 1 SlimeJump.kt\nnet/ccbluex/avocado/features/module/modules/movement/SlimeJump\n*L\n20#1:33,7\n*E\n"})
public final class SlimeJump
extends Module {
    @NotNull
    public static final SlimeJump INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue motion$delegate;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final Unit onJump;

    private SlimeJump() {
        super("SlimeJump", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final float getMotion() {
        return ((Number)motion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    private static final Unit onJump$lambda$0(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = SlimeJump.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (SlimeJump.INSTANCE.getMc().thePlayer != null && SlimeJump.INSTANCE.getMc().theWorld != null) {
            BlockPos blockPos = thePlayer.getPosition().down();
            Intrinsics.checkNotNullExpressionValue(blockPos, "down(...)");
            if (BlockExtensionKt.getBlock(blockPos) instanceof BlockSlime) {
                event2.cancelEvent();
                String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string2 = string;
                if (Intrinsics.areEqual(string2, "set")) {
                    thePlayer.motionY = INSTANCE.getMotion();
                } else if (Intrinsics.areEqual(string2, "add")) {
                    thePlayer.motionY += (double)INSTANCE.getMotion();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SlimeJump.class, "motion", "getMotion()F", 0)), Reflection.property1(new PropertyReference1Impl(SlimeJump.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new SlimeJump();
        motion$delegate = Configurable.float$default(INSTANCE, "Motion", 0.42f, RangesKt.rangeTo(0.2f, 1.0f), null, null, 24, null);
        object = new String[]{"Set", "Add"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Add", null, 8, null);
        object = INSTANCE;
        Function1<JumpEvent, Unit> action$iv = SlimeJump::onJump$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<JumpEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
    }
}

