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
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.SuperKnockback;
import net.ccbluex.avocado.features.module.modules.movement.NoSlow;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.potion.Potion;
import net.minecraft.util.MovementInput;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u000bJ\u0018\u0010?\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u000bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b \u0010\rR\u001b\u0010\"\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u000f\u001a\u0004\b#\u0010\rR\u001b\u0010%\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u000f\u001a\u0004\b&\u0010\rR\u001b\u0010(\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u000f\u001a\u0004\b)\u0010\rR\u001b\u0010+\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u000f\u001a\u0004\b,\u0010\rR\u001b\u0010.\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u000f\u001a\u0004\b/\u0010\rR\u001b\u00101\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\u000f\u001a\u0004\b2\u0010\rR\u001b\u00104\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\u000f\u001a\u0004\b5\u0010\rR\u000e\u00107\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u00108\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u0007R\u0013\u0010@\u001a\u00020;\u00a2\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010B\u00a8\u0006D"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/Sprint;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "onlyOnSprintPress", "", "getOnlyOnSprintPress", "()Z", "onlyOnSprintPress$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "alwaysCorrect", "getAlwaysCorrect", "alwaysCorrect$delegate", "allDirections", "getAllDirections", "allDirections$delegate", "jumpDirections", "getJumpDirections", "jumpDirections$delegate", "allDirectionsLimitSpeed", "", "getAllDirectionsLimitSpeed", "()F", "allDirectionsLimitSpeed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "allDirectionsLimitSpeedGround", "getAllDirectionsLimitSpeedGround", "allDirectionsLimitSpeedGround$delegate", "blindness", "getBlindness", "blindness$delegate", "usingItem", "getUsingItem", "usingItem$delegate", "inventory", "getInventory", "inventory$delegate", "food", "getFood", "food$delegate", "checkServerSide", "getCheckServerSide", "checkServerSide$delegate", "checkServerSideGround", "getCheckServerSideGround", "checkServerSideGround$delegate", "noPackets", "getNoPackets", "noPackets$delegate", "isSprinting", "tag", "getTag", "correctSprintState", "", "movementInput", "Lnet/minecraft/util/MovementInput;", "isUsingItem", "shouldStopSprinting", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSprint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sprint.kt\nnet/ccbluex/avocado/features/module/modules/movement/Sprint\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,164:1\n22#2,7:165\n*S KotlinDebug\n*F\n+ 1 Sprint.kt\nnet/ccbluex/avocado/features/module/modules/movement/Sprint\n*L\n150#1:165,7\n*E\n"})
public final class Sprint
extends Module {
    @NotNull
    public static final Sprint INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue onlyOnSprintPress$delegate;
    @NotNull
    private static final BoolValue alwaysCorrect$delegate;
    @NotNull
    private static final BoolValue allDirections$delegate;
    @NotNull
    private static final BoolValue jumpDirections$delegate;
    @NotNull
    private static final FloatValue allDirectionsLimitSpeed$delegate;
    @NotNull
    private static final BoolValue allDirectionsLimitSpeedGround$delegate;
    @NotNull
    private static final BoolValue blindness$delegate;
    @NotNull
    private static final BoolValue usingItem$delegate;
    @NotNull
    private static final BoolValue inventory$delegate;
    @NotNull
    private static final BoolValue food$delegate;
    @NotNull
    private static final BoolValue checkServerSide$delegate;
    @NotNull
    private static final BoolValue checkServerSideGround$delegate;
    @NotNull
    private static final BoolValue noPackets$delegate;
    private static boolean isSprinting;
    @NotNull
    private static final Unit onPacket;

    private Sprint() {
        super("Sprint", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 892, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final boolean getOnlyOnSprintPress() {
        return (Boolean)onlyOnSprintPress$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getAlwaysCorrect() {
        return (Boolean)alwaysCorrect$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    public final boolean getAllDirections() {
        return (Boolean)allDirections$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    public final boolean getJumpDirections() {
        return (Boolean)jumpDirections$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final float getAllDirectionsLimitSpeed() {
        return ((Number)allDirectionsLimitSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final boolean getAllDirectionsLimitSpeedGround() {
        return (Boolean)allDirectionsLimitSpeedGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final boolean getBlindness() {
        return (Boolean)blindness$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getUsingItem() {
        return (Boolean)usingItem$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final boolean getInventory() {
        return (Boolean)inventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getFood() {
        return (Boolean)food$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getCheckServerSide() {
        return (Boolean)checkServerSide$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getCheckServerSideGround() {
        return (Boolean)checkServerSideGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final boolean getNoPackets() {
        return (Boolean)noPackets$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    public final void correctSprintState(@NotNull MovementInput movementInput, boolean isUsingItem) {
        Intrinsics.checkNotNullParameter(movementInput, "movementInput");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (SuperKnockback.INSTANCE.breakSprint()) {
            PlayerExtensionKt.setSprintSafely(player, false);
            return;
        }
        if (!this.handleEvents() || this.getOnlyOnSprintPress() && !player.isSprinting() && !this.getMc().gameSettings.keyBindSprint.isKeyDown() && !SuperKnockback.INSTANCE.startSprint() && !isSprinting) {
            return;
        }
        if (Scaffold.INSTANCE.handleEvents()) {
            if (!Scaffold.INSTANCE.getSprint()) {
                PlayerExtensionKt.setSprintSafely(player, false);
                isSprinting = false;
                return;
            }
            if (Scaffold.INSTANCE.getSprint() && Intrinsics.areEqual(Scaffold.INSTANCE.getEagle(), "Normal") && PlayerExtensionKt.isMoving(player) && player.onGround && Scaffold.INSTANCE.getEagleSneaking() && Scaffold.INSTANCE.getEagleSprint()) {
                PlayerExtensionKt.setSprintSafely(player, true);
                isSprinting = true;
                return;
            }
        }
        if (this.handleEvents() || this.getAlwaysCorrect()) {
            PlayerExtensionKt.setSprintSafely(player, !this.shouldStopSprinting(movementInput, isUsingItem));
            isSprinting = player.isSprinting();
            if (player.isSprinting() && this.getAllDirections() && !Intrinsics.areEqual(this.getMode(), "Legit") && (!this.getAllDirectionsLimitSpeedGround() || player.onGround)) {
                player.motionX *= (double)this.getAllDirectionsLimitSpeed();
                player.motionZ *= (double)this.getAllDirectionsLimitSpeed();
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private final boolean shouldStopSprinting(MovementInput movementInput, boolean isUsingItem) {
        v0 = this.getMc().thePlayer;
        if (v0 == null) {
            return false;
        }
        player = v0;
        isLegitModeActive = Intrinsics.areEqual(this.getMode(), "Legit");
        if (RotationUtils.INSTANCE.getCurrentRotation() == null) ** GOTO lbl-1000
        v1 = RotationUtils.INSTANCE.getActiveSettings();
        if (Intrinsics.areEqual(v1 != null ? v1.getStrafe() : null, "Strict")) {
            v2 = player.movementInput.moveForward;
        } else lbl-1000:
        // 2 sources

        {
            v2 = modifiedForward = movementInput.moveForward;
        }
        if (!PlayerExtensionKt.isMoving(player)) {
            return true;
        }
        if (player.isCollidedHorizontally) {
            return true;
        }
        if ((this.getBlindness() || isLegitModeActive) && player.isPotionActive(Potion.blindness) && !player.isSprinting()) {
            return true;
        }
        if ((this.getFood() || isLegitModeActive) && !((float)player.getFoodStats().getFoodLevel() > 6.0f) && !player.capabilities.allowFlying) {
            return true;
        }
        if ((this.getUsingItem() || isLegitModeActive) && !NoSlow.INSTANCE.handleEvents() && isUsingItem) {
            return true;
        }
        if ((this.getInventory() || isLegitModeActive) && InventoryUtils.INSTANCE.getServerOpenInventory()) {
            return true;
        }
        if (isLegitModeActive) {
            return (double)modifiedForward < 0.8;
        }
        if (this.getAllDirections()) {
            return false;
        }
        threshold = (this.getUsingItem() == false || NoSlow.INSTANCE.handleEvents() != false) && isUsingItem != false ? 0.2 : 0.8;
        playerForwardInput = player.movementInput.moveForward;
        if (!this.getCheckServerSide()) {
            return RotationUtils.INSTANCE.getCurrentRotation() != null ? (double)Math.abs(playerForwardInput) < threshold || playerForwardInput < 0.0f && (double)modifiedForward < threshold : (double)playerForwardInput < threshold;
        }
        if (this.getCheckServerSideGround() && !player.onGround) {
            return RotationUtils.INSTANCE.getCurrentRotation() == null && (double)modifiedForward < threshold;
        }
        return (double)modifiedForward < threshold;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private static final boolean allDirections_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final boolean jumpDirections_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla") && INSTANCE.getAllDirections();
    }

    private static final boolean allDirectionsLimitSpeed_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla") && INSTANCE.getAllDirections();
    }

    private static final boolean allDirectionsLimitSpeedGround_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla") && INSTANCE.getAllDirections();
    }

    private static final boolean blindness_delegate$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final boolean usingItem_delegate$lambda$5() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final boolean inventory_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final boolean food_delegate$lambda$7() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final boolean checkServerSide_delegate$lambda$8() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final boolean checkServerSideGround_delegate$lambda$9() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla") && INSTANCE.getCheckServerSide();
    }

    private static final boolean noPackets_delegate$lambda$10() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla");
    }

    private static final Unit onPacket$lambda$11(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Legit")) {
            return Unit.INSTANCE;
        }
        Packet<?> packet = event2.getPacket();
        if (!(packet instanceof C0BPacketEntityAction) || !INSTANCE.getNoPackets() || event2.isCancelled()) {
            return Unit.INSTANCE;
        }
        if (((C0BPacketEntityAction)packet).getAction() == C0BPacketEntityAction.Action.STOP_SPRINTING || ((C0BPacketEntityAction)packet).getAction() == C0BPacketEntityAction.Action.START_SPRINTING) {
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Sprint.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "onlyOnSprintPress", "getOnlyOnSprintPress()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "alwaysCorrect", "getAlwaysCorrect()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "allDirections", "getAllDirections()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "jumpDirections", "getJumpDirections()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "allDirectionsLimitSpeed", "getAllDirectionsLimitSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "allDirectionsLimitSpeedGround", "getAllDirectionsLimitSpeedGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "blindness", "getBlindness()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "usingItem", "getUsingItem()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "inventory", "getInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "food", "getFood()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "checkServerSide", "getCheckServerSide()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "checkServerSideGround", "getCheckServerSideGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(Sprint.class, "noPackets", "getNoPackets()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Sprint();
        object = new String[]{"Legit", "Vanilla"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Vanilla", null, 8, null);
        onlyOnSprintPress$delegate = Configurable.boolean$default(INSTANCE, "OnlyOnSprintPress", false, null, 4, null);
        alwaysCorrect$delegate = Configurable.boolean$default(INSTANCE, "AlwaysCorrectSprint", false, null, 4, null);
        allDirections$delegate = INSTANCE.boolean("AllDirections", true, Sprint::allDirections_delegate$lambda$0);
        jumpDirections$delegate = INSTANCE.boolean("JumpDirections", false, Sprint::jumpDirections_delegate$lambda$1);
        allDirectionsLimitSpeed$delegate = Configurable.float$default(INSTANCE, "AllDirectionsLimitSpeed", 1.0f, RangesKt.rangeTo(0.75f, 1.0f), null, Sprint::allDirectionsLimitSpeed_delegate$lambda$2, 8, null);
        allDirectionsLimitSpeedGround$delegate = INSTANCE.boolean("AllDirectionsLimitSpeedOnlyGround", true, Sprint::allDirectionsLimitSpeedGround_delegate$lambda$3);
        blindness$delegate = INSTANCE.boolean("Blindness", true, Sprint::blindness_delegate$lambda$4);
        usingItem$delegate = INSTANCE.boolean("UsingItem", false, Sprint::usingItem_delegate$lambda$5);
        inventory$delegate = INSTANCE.boolean("Inventory", false, Sprint::inventory_delegate$lambda$6);
        food$delegate = INSTANCE.boolean("Food", true, Sprint::food_delegate$lambda$7);
        checkServerSide$delegate = INSTANCE.boolean("CheckServerSide", false, Sprint::checkServerSide_delegate$lambda$8);
        checkServerSideGround$delegate = INSTANCE.boolean("CheckServerSideOnlyGround", false, Sprint::checkServerSideGround_delegate$lambda$9);
        noPackets$delegate = INSTANCE.boolean("NoPackets", false, Sprint::noPackets_delegate$lambda$10);
        object = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = Sprint::onPacket$lambda$11;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

