/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.block.BlockPane;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001b\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u001d\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001e\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0007\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/HighJump;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "height", "", "getHeight", "()F", "height$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "glass", "", "getGlass", "()Z", "glass$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onMove", "getOnMove", "onJump", "getOnJump", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nHighJump.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HighJump.kt\nnet/ccbluex/avocado/features/module/modules/movement/HighJump\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,64:1\n22#2,7:65\n22#2,7:72\n22#2,7:79\n*S KotlinDebug\n*F\n+ 1 HighJump.kt\nnet/ccbluex/avocado/features/module/modules/movement/HighJump\n*L\n25#1:65,7\n39#1:72,7\n51#1:79,7\n*E\n"})
public final class HighJump
extends Module {
    @NotNull
    public static final HighJump INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue height$delegate;
    @NotNull
    private static final BoolValue glass$delegate;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onJump;

    private HighJump() {
        super("HighJump", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getHeight() {
        return ((Number)height$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final boolean getGlass() {
        return (Boolean)glass$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private static final boolean height_delegate$lambda$0() {
        String[] stringArray = new String[]{"Vanilla", "Damage"};
        return ArraysKt.contains(stringArray, INSTANCE.getMode());
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP thePlayer = HighJump.INSTANCE.getMc().thePlayer;
        if (INSTANCE.getGlass() && !(BlockExtensionKt.getBlock(new BlockPos(thePlayer)) instanceof BlockPane)) {
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "damage": {
                if (thePlayer.hurtTime <= 0 || !thePlayer.onGround) break;
                thePlayer.motionY += (double)(0.42f * INSTANCE.getHeight());
                break;
            }
            case "aacv3": {
                if (thePlayer.onGround) break;
                thePlayer.motionY += 0.059;
                break;
            }
            case "dac": {
                if (thePlayer.onGround) break;
                thePlayer.motionY += 0.049999;
                break;
            }
            case "mineplex": {
                if (thePlayer.onGround) break;
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.35f, false, null, 0.0, 14, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onMove$lambda$2(MoveEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = HighJump.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (INSTANCE.getGlass() && !(BlockExtensionKt.getBlock(new BlockPos(thePlayer)) instanceof BlockPane)) {
            return Unit.INSTANCE;
        }
        if (!thePlayer.onGround) {
            String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            if (Intrinsics.areEqual("mineplex", string)) {
                thePlayer.motionY = thePlayer.motionY + (thePlayer.fallDistance == 0.0f ? 0.0499 : 0.05);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$3(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = HighJump.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (INSTANCE.getGlass() && !(BlockExtensionKt.getBlock(new BlockPos(thePlayer)) instanceof BlockPane)) {
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        if (Intrinsics.areEqual(string2, "vanilla")) {
            event2.setMotion(event2.getMotion() * INSTANCE.getHeight());
        } else if (Intrinsics.areEqual(string2, "mineplex")) {
            event2.setMotion(0.47f);
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(HighJump.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(HighJump.class, "height", "getHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(HighJump.class, "glass", "getGlass()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new HighJump();
        object = new String[]{"Vanilla", "Damage", "AACv3", "DAC", "Mineplex"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Vanilla", null, 8, null);
        height$delegate = Configurable.float$default(INSTANCE, "Height", 2.0f, RangesKt.rangeTo(1.1f, 5.0f), null, HighJump::height_delegate$lambda$0, 8, null);
        glass$delegate = Configurable.boolean$default(INSTANCE, "OnlyGlassPane", false, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = HighJump::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = HighJump::onMove$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = HighJump::onJump$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
    }
}

