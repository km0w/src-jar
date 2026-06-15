/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0015\u00105\u001a\n 3*\u0004\u0018\u00010202H\u0002\u00a2\u0006\u0002\u00106J\b\u00107\u001a\u00020,H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001a\u0010\u000fR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b#\u0010\u001fR\u000e\u0010%\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010+\u001a\u00020,\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u001e\u00100\u001a\u0010\u0012\f\u0012\n 3*\u0004\u0018\u0001020201X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00104\u00a8\u00068"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/AntiAFK;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "rotateValue", "Lnet/ccbluex/avocado/config/BoolValue;", "rotationDelay", "", "getRotationDelay", "()I", "rotationDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "rotationAngle", "", "getRotationAngle", "()F", "rotationAngle$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "swingValue", "swingDelay", "getSwingDelay", "swingDelay$delegate", "jump", "", "getJump", "()Z", "jump$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "move", "getMove", "move$delegate", "shouldMove", "randomTimerDelay", "", "swingDelayTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "delayTimer", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "moveKeyBindings", "", "Lnet/minecraft/client/settings/KeyBinding;", "kotlin.jvm.PlatformType", "[Lnet/minecraft/client/settings/KeyBinding;", "getRandomMoveKeyBind", "()Lnet/minecraft/client/settings/KeyBinding;", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAntiAFK.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AntiAFK.kt\nnet/ccbluex/avocado/features/module/modules/player/AntiAFK\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,129:1\n22#2,7:130\n*S KotlinDebug\n*F\n+ 1 AntiAFK.kt\nnet/ccbluex/avocado/features/module/modules/player/AntiAFK\n*L\n40#1:130,7\n*E\n"})
public final class AntiAFK
extends Module {
    @NotNull
    public static final AntiAFK INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue rotateValue;
    @NotNull
    private static final IntValue rotationDelay$delegate;
    @NotNull
    private static final FloatValue rotationAngle$delegate;
    @NotNull
    private static final BoolValue swingValue;
    @NotNull
    private static final IntValue swingDelay$delegate;
    @NotNull
    private static final BoolValue jump$delegate;
    @NotNull
    private static final BoolValue move$delegate;
    private static boolean shouldMove;
    private static long randomTimerDelay;
    @NotNull
    private static final MSTimer swingDelayTimer;
    @NotNull
    private static final MSTimer delayTimer;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final KeyBinding[] moveKeyBindings;

    private AntiAFK() {
        super("AntiAFK", Category.PLAYER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getRotationDelay() {
        return ((Number)rotationDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final float getRotationAngle() {
        return ((Number)rotationAngle$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final int getSwingDelay() {
        return ((Number)swingDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final boolean getJump() {
        return (Boolean)jump$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getMove() {
        return (Boolean)move$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private final KeyBinding getRandomMoveKeyBind() {
        return ArraysKt.random(moveKeyBindings, (Random)Random.Default);
    }

    @Override
    public void onDisable() {
        if (!GameSettings.isKeyDown(this.getMc().gameSettings.keyBindForward)) {
            this.getMc().gameSettings.keyBindForward.pressed = false;
        }
    }

    private static final boolean rotateValue$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Custom");
    }

    private static final boolean rotationDelay_delegate$lambda$1() {
        return rotateValue.isActive();
    }

    private static final boolean rotationAngle_delegate$lambda$2() {
        return rotateValue.isActive();
    }

    private static final boolean swingValue$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Custom");
    }

    private static final boolean swingDelay_delegate$lambda$4() {
        return swingValue.isActive();
    }

    private static final boolean jump_delegate$lambda$5() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Custom");
    }

    private static final boolean move_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Custom");
    }

    private static final Unit onUpdate$lambda$7(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = AntiAFK.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "old": {
                AntiAFK.INSTANCE.getMc().gameSettings.keyBindForward.pressed = true;
                if (!delayTimer.hasTimePassed(500)) break;
                PlayerExtensionKt.setFixedSensitivityYaw(thePlayer, PlayerExtensionKt.getFixedSensitivityYaw(thePlayer) + 180.0f);
                delayTimer.reset();
                break;
            }
            case "random": {
                AntiAFK.INSTANCE.getRandomMoveKeyBind().pressed = shouldMove;
                if (!delayTimer.hasTimePassed(randomTimerDelay)) {
                    return Unit.INSTANCE;
                }
                shouldMove = false;
                randomTimerDelay = 500L;
                switch (RandomUtils.INSTANCE.nextInt(0, 6)) {
                    case 0: {
                        if (thePlayer.onGround) {
                            PlayerExtensionKt.tryJump(thePlayer);
                        }
                        delayTimer.reset();
                        break;
                    }
                    case 1: {
                        if (!thePlayer.isSwingInProgress) {
                            thePlayer.swingItem();
                        }
                        delayTimer.reset();
                        break;
                    }
                    case 2: {
                        randomTimerDelay = RandomUtils.INSTANCE.nextInt(0, 1000);
                        shouldMove = true;
                        delayTimer.reset();
                        break;
                    }
                    case 3: {
                        thePlayer.inventory.currentItem = RandomUtils.INSTANCE.nextInt(0, 9);
                        AntiAFK.INSTANCE.getMc().playerController.syncCurrentPlayItem();
                        delayTimer.reset();
                        break;
                    }
                    case 4: {
                        PlayerExtensionKt.setFixedSensitivityYaw(thePlayer, PlayerExtensionKt.getFixedSensitivityYaw(thePlayer) + RandomUtils.INSTANCE.nextFloat(-180.0f, 180.0f));
                        delayTimer.reset();
                        break;
                    }
                    case 5: {
                        PlayerExtensionKt.setFixedSensitivityPitch(thePlayer, PlayerExtensionKt.getFixedSensitivityPitch(thePlayer) + RandomUtils.INSTANCE.nextFloat(-10.0f, 10.0f));
                        delayTimer.reset();
                    }
                }
                break;
            }
            case "custom": {
                if (INSTANCE.getMove()) {
                    AntiAFK.INSTANCE.getMc().gameSettings.keyBindForward.pressed = true;
                }
                if (INSTANCE.getJump() && thePlayer.onGround) {
                    PlayerExtensionKt.tryJump(thePlayer);
                }
                if (((Boolean)rotateValue.get()).booleanValue() && delayTimer.hasTimePassed(INSTANCE.getRotationDelay())) {
                    PlayerExtensionKt.setFixedSensitivityYaw(thePlayer, PlayerExtensionKt.getFixedSensitivityYaw(thePlayer) + INSTANCE.getRotationAngle());
                    PlayerExtensionKt.setFixedSensitivityPitch(thePlayer, PlayerExtensionKt.getFixedSensitivityPitch(thePlayer) + (RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f) * (float)2 - 1.0f));
                    delayTimer.reset();
                }
                if (!((Boolean)swingValue.get()).booleanValue() || thePlayer.isSwingInProgress || !swingDelayTimer.hasTimePassed(INSTANCE.getSwingDelay())) break;
                thePlayer.swingItem();
                swingDelayTimer.reset();
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AntiAFK.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AntiAFK.class, "rotationDelay", "getRotationDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AntiAFK.class, "rotationAngle", "getRotationAngle()F", 0)), Reflection.property1(new PropertyReference1Impl(AntiAFK.class, "swingDelay", "getSwingDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AntiAFK.class, "jump", "getJump()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiAFK.class, "move", "getMove()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AntiAFK();
        object = new String[]{"Old", "Random", "Custom"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Random", null, 8, null);
        rotateValue = INSTANCE.boolean("Rotate", true, AntiAFK::rotateValue$lambda$0);
        rotationDelay$delegate = Configurable.int$default(INSTANCE, "RotationDelay", 100, new IntRange(0, 1000), null, AntiAFK::rotationDelay_delegate$lambda$1, 8, null);
        rotationAngle$delegate = Configurable.float$default(INSTANCE, "RotationAngle", 1.0f, RangesKt.rangeTo(-180.0f, 180.0f), null, AntiAFK::rotationAngle_delegate$lambda$2, 8, null);
        swingValue = INSTANCE.boolean("Swing", true, AntiAFK::swingValue$lambda$3);
        swingDelay$delegate = Configurable.int$default(INSTANCE, "SwingDelay", 100, new IntRange(0, 1000), null, AntiAFK::swingDelay_delegate$lambda$4, 8, null);
        jump$delegate = INSTANCE.boolean("Jump", true, AntiAFK::jump_delegate$lambda$5);
        move$delegate = INSTANCE.boolean("Move", true, AntiAFK::move_delegate$lambda$6);
        randomTimerDelay = 500L;
        swingDelayTimer = new MSTimer();
        delayTimer = new MSTimer();
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = AntiAFK::onUpdate$lambda$7;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        object = new KeyBinding[]{AntiAFK.INSTANCE.getMc().gameSettings.keyBindForward, AntiAFK.INSTANCE.getMc().gameSettings.keyBindLeft, AntiAFK.INSTANCE.getMc().gameSettings.keyBindBack, AntiAFK.INSTANCE.getMc().gameSettings.keyBindRight};
        moveKeyBindings = object;
    }
}

