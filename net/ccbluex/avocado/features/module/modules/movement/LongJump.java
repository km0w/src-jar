/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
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
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.LongJumpMode;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.aac.AACv1;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.aac.AACv2;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.aac.AACv3;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.ncp.NCP;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.other.Buzz;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.other.Hycraft;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.other.Redesky;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.other.VerusDamage;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u00100\u001a\u00020*H\u0016J\b\u00101\u001a\u00020*H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\nR\u001b\u0010\u000b\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\"R\u001a\u0010&\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\"R\u0013\u0010)\u001a\u00020*\u00a2\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0013\u0010.\u001a\u00020*\u00a2\u0006\n\n\u0002\u0010-\u001a\u0004\b/\u0010,R\u0013\u00102\u001a\u00020*\u00a2\u0006\n\n\u0002\u0010-\u001a\u0004\b3\u0010,R\u0014\u00104\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b5\u0010\rR\u0014\u00106\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b7\u00108\u00a8\u00069"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/LongJump;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "longJumpModes", "", "Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/LongJumpMode;", "[Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/LongJumpMode;", "modes", "", "[Ljava/lang/String;", "mode", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "ncpBoost", "", "getNcpBoost", "()F", "ncpBoost$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "autoJump", "", "getAutoJump", "()Z", "autoJump$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "autoDisable", "getAutoDisable", "autoDisable$delegate", "jumped", "getJumped", "setJumped", "(Z)V", "canBoost", "getCanBoost", "setCanBoost", "teleported", "getTeleported", "setTeleported", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onMove", "getOnMove", "onEnable", "onDisable", "onJump", "getOnJump", "tag", "getTag", "modeModule", "getModeModule", "()Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/LongJumpMode;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nLongJump.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongJump.kt\nnet/ccbluex/avocado/features/module/modules/movement/LongJump\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,106:1\n1#2:107\n11165#3:108\n11500#3,3:109\n37#4,2:112\n22#5,7:114\n22#5,7:121\n22#5,7:128\n*S KotlinDebug\n*F\n+ 1 LongJump.kt\nnet/ccbluex/avocado/features/module/modules/movement/LongJump\n*L\n39#1:108\n39#1:109,3\n39#1:112,2\n52#1:114,7\n78#1:121,7\n90#1:128,7\n*E\n"})
public final class LongJump
extends Module {
    @NotNull
    public static final LongJump INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final LongJumpMode[] longJumpModes;
    @NotNull
    private static final String[] modes;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue ncpBoost$delegate;
    @NotNull
    private static final BoolValue autoJump$delegate;
    @NotNull
    private static final BoolValue autoDisable$delegate;
    private static boolean jumped;
    private static boolean canBoost;
    private static boolean teleported;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onJump;

    private LongJump() {
        super("LongJump", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final float getNcpBoost() {
        return ((Number)ncpBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final boolean getAutoJump() {
        return (Boolean)autoJump$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    public final boolean getAutoDisable() {
        return (Boolean)autoDisable$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    public final boolean getJumped() {
        return jumped;
    }

    public final void setJumped(boolean bl) {
        jumped = bl;
    }

    public final boolean getCanBoost() {
        return canBoost;
    }

    public final void setCanBoost(boolean bl) {
        canBoost = bl;
    }

    public final boolean getTeleported() {
        return teleported;
    }

    public final void setTeleported(boolean bl) {
        teleported = bl;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @Override
    public void onEnable() {
        this.getModeModule().onEnable();
    }

    @Override
    public void onDisable() {
        this.getModeModule().onDisable();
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

    private final LongJumpMode getModeModule() {
        LongJumpMode longJumpMode;
        block1: {
            LongJumpMode[] longJumpModeArray = longJumpModes;
            int n = longJumpModeArray.length;
            for (int j = 0; j < n; ++j) {
                LongJumpMode longJumpMode2;
                LongJumpMode it = longJumpMode2 = longJumpModeArray[j];
                boolean bl = false;
                if (!Intrinsics.areEqual(it.getModeName(), INSTANCE.getMode())) continue;
                longJumpMode = longJumpMode2;
                break block1;
            }
            longJumpMode = null;
        }
        Intrinsics.checkNotNull(longJumpMode);
        return longJumpMode;
    }

    private static final boolean ncpBoost_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "NCP");
    }

    private static final boolean autoDisable_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "VerusDamage");
    }

    private static final Unit onUpdate$lambda$3(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (jumped) {
            String mode = INSTANCE.getMode();
            if (LongJump.INSTANCE.getMc().thePlayer.onGround || LongJump.INSTANCE.getMc().thePlayer.capabilities.isFlying) {
                jumped = false;
                if (Intrinsics.areEqual(mode, "NCP")) {
                    LongJump.INSTANCE.getMc().thePlayer.motionX = 0.0;
                    LongJump.INSTANCE.getMc().thePlayer.motionZ = 0.0;
                }
                return Unit.INSTANCE;
            }
            INSTANCE.getModeModule().onUpdate();
        }
        if (INSTANCE.getAutoJump() && LongJump.INSTANCE.getMc().thePlayer.onGround && PlayerExtensionKt.isMoving(LongJump.INSTANCE.getMc().thePlayer)) {
            if (INSTANCE.getAutoDisable() && !VerusDamage.INSTANCE.getDamaged()) {
                return Unit.INSTANCE;
            }
            jumped = true;
            EntityPlayerSP entityPlayerSP = LongJump.INSTANCE.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            PlayerExtensionKt.tryJump(entityPlayerSP);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onMove$lambda$4(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        INSTANCE.getModeModule().onMove(event2);
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$5(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        jumped = true;
        canBoost = true;
        teleported = false;
        if (INSTANCE.handleEvents()) {
            INSTANCE.getModeModule().onJump(event2);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        Listenable $this$handler_u24default$iv;
        void $this$mapTo$iv$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(LongJump.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(LongJump.class, "ncpBoost", "getNcpBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(LongJump.class, "autoJump", "getAutoJump()Z", 0)), Reflection.property1(new PropertyReference1Impl(LongJump.class, "autoDisable", "getAutoDisable()Z", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new LongJump();
        objectArray = new LongJumpMode[]{NCP.INSTANCE, AACv1.INSTANCE, AACv2.INSTANCE, AACv3.INSTANCE, Redesky.INSTANCE, Hycraft.INSTANCE, Buzz.INSTANCE, VerusDamage.INSTANCE};
        longJumpModes = objectArray;
        LongJumpMode[] $this$map$iv = longJumpModes;
        boolean $i$f$map = false;
        LongJumpMode[] longJumpModeArray = $this$map$iv;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length);
        boolean $i$f$mapTo = false;
        int n = ((void)$this$mapTo$iv$iv).length;
        for (int j = 0; j < n; ++j) {
            void it;
            void item$iv$iv;
            void var8_9 = item$iv$iv = $this$mapTo$iv$iv[j];
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getModeName());
        }
        Object $this$toTypedArray$iv = (List)destination$iv$iv;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        modes = thisCollection$iv.toArray(new String[0]);
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", modes, "NCP", null, 8, null);
        ncpBoost$delegate = Configurable.float$default(INSTANCE, "NCPBoost", 4.25f, RangesKt.rangeTo(1.0f, 10.0f), null, LongJump::ncpBoost_delegate$lambda$1, 8, null);
        autoJump$delegate = Configurable.boolean$default(INSTANCE, "AutoJump", true, null, 4, null);
        autoDisable$delegate = INSTANCE.boolean("AutoDisable", true, LongJump::autoDisable_delegate$lambda$2);
        $this$toTypedArray$iv = INSTANCE;
        Function1<Event, Unit> action$iv = LongJump::onUpdate$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = LongJump::onMove$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = LongJump::onJump$lambda$5;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
    }
}

