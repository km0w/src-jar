/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.Locale;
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
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.potion.Potion;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001cR\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010%\u001a\u00020&\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(\u00a8\u0006*"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/Regen;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "speed", "", "getSpeed", "()I", "speed$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "delay", "getDelay", "delay$delegate", "health", "getHealth", "health$delegate", "food", "getFood", "food$delegate", "noAir", "", "getNoAir", "()Z", "noAir$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "potionEffect", "getPotionEffect", "potionEffect$delegate", "timer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "resetTimer", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRegen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regen.kt\nnet/ccbluex/avocado/features/module/modules/player/Regen\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,76:1\n22#2,7:77\n*S KotlinDebug\n*F\n+ 1 Regen.kt\nnet/ccbluex/avocado/features/module/modules/player/Regen\n*L\n35#1:77,7\n*E\n"})
public final class Regen
extends Module {
    @NotNull
    public static final Regen INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final IntValue speed$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final IntValue health$delegate;
    @NotNull
    private static final IntValue food$delegate;
    @NotNull
    private static final BoolValue noAir$delegate;
    @NotNull
    private static final BoolValue potionEffect$delegate;
    @NotNull
    private static final MSTimer timer;
    private static boolean resetTimer;
    @NotNull
    private static final Unit onUpdate;

    private Regen() {
        super("Regen", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getSpeed() {
        return ((Number)speed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final int getHealth() {
        return ((Number)health$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final int getFood() {
        return ((Number)food$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final boolean getNoAir() {
        return (Boolean)noAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getPotionEffect() {
        return (Boolean)potionEffect$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final boolean speed_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final Unit onUpdate$lambda$3(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (resetTimer) {
            Regen.INSTANCE.getMc().timer.timerSpeed = 1.0f;
        } else {
            resetTimer = false;
        }
        EntityPlayerSP entityPlayerSP = Regen.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!Regen.INSTANCE.getMc().playerController.gameIsSurvivalOrAdventure() || INSTANCE.getNoAir() && !MovementUtils.INSTANCE.getServerOnGround() || thePlayer.getFoodStats().getFoodLevel() <= INSTANCE.getFood() || !thePlayer.isEntityAlive() || thePlayer.getHealth() >= (float)INSTANCE.getHealth() || INSTANCE.getPotionEffect() && !thePlayer.isPotionActive(Potion.regeneration) || !timer.hasTimePassed(INSTANCE.getDelay())) {
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        if (Intrinsics.areEqual(string2, "vanilla")) {
            int n = INSTANCE.getSpeed();
            int n2 = 0;
            while (n2 < n) {
                int it2 = n2++;
                boolean bl = false;
                PacketUtils.sendPacket$default(new C03PacketPlayer(MovementUtils.INSTANCE.getServerOnGround()), false, 2, null);
            }
        } else if (Intrinsics.areEqual(string2, "spartan") && !PlayerExtensionKt.isMoving(thePlayer) && MovementUtils.INSTANCE.getServerOnGround()) {
            int n = 9;
            int n3 = 0;
            while (n3 < n) {
                int it3 = n3++;
                boolean bl = false;
                PacketUtils.sendPacket$default(new C03PacketPlayer(MovementUtils.INSTANCE.getServerOnGround()), false, 2, null);
            }
            Regen.INSTANCE.getMc().timer.timerSpeed = 0.45f;
            resetTimer = true;
        }
        timer.reset();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Regen.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Regen.class, "speed", "getSpeed()I", 0)), Reflection.property1(new PropertyReference1Impl(Regen.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Regen.class, "health", "getHealth()I", 0)), Reflection.property1(new PropertyReference1Impl(Regen.class, "food", "getFood()I", 0)), Reflection.property1(new PropertyReference1Impl(Regen.class, "noAir", "getNoAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(Regen.class, "potionEffect", "getPotionEffect()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Regen();
        object = new String[]{"Vanilla", "Spartan"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Vanilla", null, 8, null);
        speed$delegate = Configurable.int$default(INSTANCE, "Speed", 100, new IntRange(1, 100), null, Regen::speed_delegate$lambda$0, 8, null);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 0, new IntRange(0, 10000), null, null, 24, null);
        health$delegate = Configurable.int$default(INSTANCE, "Health", 18, new IntRange(0, 20), null, null, 24, null);
        food$delegate = Configurable.int$default(INSTANCE, "Food", 18, new IntRange(0, 20), null, null, 24, null);
        noAir$delegate = Configurable.boolean$default(INSTANCE, "NoAir", false, null, 4, null);
        potionEffect$delegate = Configurable.boolean$default(INSTANCE, "PotionEffect", false, null, 4, null);
        timer = new MSTimer();
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = Regen::onUpdate$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

