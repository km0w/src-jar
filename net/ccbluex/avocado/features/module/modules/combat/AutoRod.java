/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.rotation.RaycastUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010;\u001a\u000207H\u0002J\u0018\u0010<\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001aH\u0002J\u000e\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001cR\u001b\u0010\"\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001cR\u001b\u0010%\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b&\u0010\u001cR\u001b\u0010(\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b)\u0010\u001cR\u001b\u0010+\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b,\u0010\u001cR\u001b\u0010.\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u000e\u00101\u001a\u000202X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u00106\u001a\u000207\u00a2\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109\u00a8\u0006B"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoRod;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "facingEnemy", "", "getFacingEnemy", "()Z", "facingEnemy$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "ignoreOnEnemyLowHealth", "getIgnoreOnEnemyLowHealth", "ignoreOnEnemyLowHealth$delegate", "healthFromScoreboard", "getHealthFromScoreboard", "healthFromScoreboard$delegate", "absorption", "getAbsorption", "absorption$delegate", "activationDistance", "", "getActivationDistance", "()F", "activationDistance$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "enemiesNearby", "", "getEnemiesNearby", "()I", "enemiesNearby$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "playerHealthThreshold", "getPlayerHealthThreshold", "playerHealthThreshold$delegate", "enemyHealthThreshold", "getEnemyHealthThreshold", "enemyHealthThreshold$delegate", "escapeHealthThreshold", "getEscapeHealthThreshold", "escapeHealthThreshold$delegate", "pushDelay", "getPushDelay", "pushDelay$delegate", "pullbackDelay", "getPullbackDelay", "pullbackDelay$delegate", "onUsingItem", "getOnUsingItem", "onUsingItem$delegate", "pushTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "rodPullTimer", "rodInUse", "switchBack", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "rod", "findRod", "startSlot", "endSlot", "getAllNearbyEnemies", "", "Lnet/minecraft/entity/Entity;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoRod.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoRod.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoRod\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,186:1\n774#2:187\n865#2,2:188\n22#3,7:190\n*S KotlinDebug\n*F\n+ 1 AutoRod.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoRod\n*L\n180#1:187\n180#1:188,2\n57#1:190,7\n*E\n"})
public final class AutoRod
extends Module {
    @NotNull
    public static final AutoRod INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue facingEnemy$delegate;
    @NotNull
    private static final BoolValue ignoreOnEnemyLowHealth$delegate;
    @NotNull
    private static final BoolValue healthFromScoreboard$delegate;
    @NotNull
    private static final BoolValue absorption$delegate;
    @NotNull
    private static final FloatValue activationDistance$delegate;
    @NotNull
    private static final IntValue enemiesNearby$delegate;
    @NotNull
    private static final IntValue playerHealthThreshold$delegate;
    @NotNull
    private static final IntValue enemyHealthThreshold$delegate;
    @NotNull
    private static final IntValue escapeHealthThreshold$delegate;
    @NotNull
    private static final IntValue pushDelay$delegate;
    @NotNull
    private static final IntValue pullbackDelay$delegate;
    @NotNull
    private static final BoolValue onUsingItem$delegate;
    @NotNull
    private static final MSTimer pushTimer;
    @NotNull
    private static final MSTimer rodPullTimer;
    private static boolean rodInUse;
    private static int switchBack;
    @NotNull
    private static final Unit onUpdate;

    private AutoRod() {
        super("AutoRod", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getFacingEnemy() {
        return (Boolean)facingEnemy$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getIgnoreOnEnemyLowHealth() {
        return (Boolean)ignoreOnEnemyLowHealth$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getHealthFromScoreboard() {
        return (Boolean)healthFromScoreboard$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getAbsorption() {
        return (Boolean)absorption$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final float getActivationDistance() {
        return ((Number)activationDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final int getEnemiesNearby() {
        return ((Number)enemiesNearby$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final int getPlayerHealthThreshold() {
        return ((Number)playerHealthThreshold$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final int getEnemyHealthThreshold() {
        return ((Number)enemyHealthThreshold$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final int getEscapeHealthThreshold() {
        return ((Number)escapeHealthThreshold$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).intValue();
    }

    private final int getPushDelay() {
        return ((Number)pushDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).intValue();
    }

    private final int getPullbackDelay() {
        return ((Number)pullbackDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).intValue();
    }

    private final boolean getOnUsingItem() {
        return (Boolean)onUsingItem$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private final void rod() {
        int rod;
        this.getMc().thePlayer.inventory.currentItem = rod = this.findRod(36, 45);
        PlayerControllerMP playerControllerMP = this.getMc().playerController;
        EntityPlayer entityPlayer = this.getMc().thePlayer;
        World world = this.getMc().theWorld;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        playerControllerMP.sendUseItem(entityPlayer, world, ItemUtilsKt.hotBarSlot(entityPlayerSP, rod).getStack());
        rodInUse = true;
        rodPullTimer.reset();
    }

    private final int findRod(int startSlot, int endSlot) {
        for (int i2 = startSlot; i2 < endSlot; ++i2) {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            ItemStack stack = ItemUtilsKt.inventorySlot(entityPlayerSP, i2).getStack();
            if (stack == null || stack.getItem() != Items.fishing_rod) continue;
            return i2 - 36;
        }
        return -1;
    }

    /*
     * Unable to fully structure code
     */
    private final List<Entity> getAllNearbyEnemies() {
        v0 = this.getMc().thePlayer;
        if (v0 == null) {
            return CollectionsKt.emptyList();
        }
        player = v0;
        v1 = this.getMc().theWorld.loadedEntityList;
        Intrinsics.checkNotNullExpressionValue(v1, "loadedEntityList");
        $this$filter$iv = v1;
        $i$f$filter = false;
        var4_4 = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            it = (Entity)element$iv$iv;
            $i$a$-filter-AutoRod$getAllNearbyEnemies$1 = false;
            if (!EntityUtils.INSTANCE.isSelected(it, true)) ** GOTO lbl-1000
            v2 = player;
            Intrinsics.checkNotNull(it);
            if (PlayerExtensionKt.getDistanceToEntityBox(v2, it) < (double)AutoRod.INSTANCE.getActivationDistance()) {
                v3 = true;
            } else lbl-1000:
            // 2 sources

            {
                v3 = false;
            }
            if (!v3) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    private static final boolean ignoreOnEnemyLowHealth_delegate$lambda$0() {
        return INSTANCE.getFacingEnemy();
    }

    private static final boolean healthFromScoreboard_delegate$lambda$1() {
        return INSTANCE.getFacingEnemy() && INSTANCE.getIgnoreOnEnemyLowHealth();
    }

    private static final boolean absorption_delegate$lambda$2() {
        return INSTANCE.getFacingEnemy() && INSTANCE.getIgnoreOnEnemyLowHealth();
    }

    private static final boolean enemyHealthThreshold_delegate$lambda$3() {
        return INSTANCE.getFacingEnemy() && INSTANCE.getIgnoreOnEnemyLowHealth();
    }

    private static final boolean onUpdate$lambda$5$lambda$4(Entity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return EntityUtils.INSTANCE.isSelected(it, true);
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onUpdate$lambda$5(UpdateEvent it) {
        block22: {
            block21: {
                block20: {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!AutoRod.INSTANCE.getMc().thePlayer.isUsingItem()) break block20;
                    v0 = AutoRod.INSTANCE.getMc().thePlayer.getHeldItem();
                    if (Intrinsics.areEqual(v0 != null ? v0.getItem() : null, Items.fishing_rod)) ** GOTO lbl-1000
                }
                if (AutoRod.rodInUse) lbl-1000:
                // 2 sources

                {
                    v1 = true;
                } else {
                    v1 = usingRod = false;
                }
                if (!usingRod) break block21;
                if (AutoRod.rodPullTimer.hasTimePassed(AutoRod.INSTANCE.getPullbackDelay())) {
                    if (AutoRod.switchBack != -1 && AutoRod.INSTANCE.getMc().thePlayer.inventory.currentItem != AutoRod.switchBack) {
                        AutoRod.INSTANCE.getMc().thePlayer.inventory.currentItem = AutoRod.switchBack;
                        AutoRod.INSTANCE.getMc().playerController.syncCurrentPlayItem();
                    } else {
                        AutoRod.INSTANCE.getMc().thePlayer.stopUsingItem();
                    }
                    AutoRod.switchBack = -1;
                    AutoRod.rodInUse = false;
                    AutoRod.pushTimer.reset();
                }
                break block22;
            }
            rod = false;
            if (!AutoRod.INSTANCE.getFacingEnemy()) ** GOTO lbl-1000
            v2 = AutoRod.INSTANCE.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(v2, "thePlayer");
            if (EntityUtils.INSTANCE.getHealth(v2, AutoRod.INSTANCE.getHealthFromScoreboard(), AutoRod.INSTANCE.getAbsorption()) >= (float)AutoRod.INSTANCE.getPlayerHealthThreshold()) {
                v3 = AutoRod.INSTANCE.getMc().objectMouseOver;
                facingEntity = v3 != null ? v3.entityHit : null;
                nearbyEnemies = AutoRod.INSTANCE.getAllNearbyEnemies();
                if (facingEntity == null) {
                    facingEntity = RaycastUtils.raycastEntity$default(RaycastUtils.INSTANCE, AutoRod.INSTANCE.getActivationDistance(), 0.0f, 0.0f, (Function1<Entity, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, onUpdate$lambda$5$lambda$4(net.minecraft.entity.Entity ), (Lnet/minecraft/entity/Entity;)Ljava/lang/Boolean;)(), 6, null);
                }
                if (!AutoRod.INSTANCE.getOnUsingItem() && !Intrinsics.areEqual((v4 = AutoRod.INSTANCE.getMc().thePlayer) != null && (v4 = v4.itemInUse) != null ? v4.getItem() : null, Items.fishing_rod)) {
                    v5 = AutoRod.INSTANCE.getMc().thePlayer;
                    v6 = v5 != null ? v5.isUsingItem() : false;
                    if (v6 || KillAura.INSTANCE.getBlockStatus()) {
                        return Unit.INSTANCE;
                    }
                }
                if (EntityUtils.INSTANCE.isSelected(facingEntity, true) && nearbyEnemies.size() <= AutoRod.INSTANCE.getEnemiesNearby()) {
                    if (AutoRod.INSTANCE.getIgnoreOnEnemyLowHealth()) {
                        v7 = facingEntity;
                        Intrinsics.checkNotNull(v7, "null cannot be cast to non-null type net.minecraft.entity.EntityLivingBase");
                        if (EntityUtils.INSTANCE.getHealth((EntityLivingBase)v7, AutoRod.INSTANCE.getHealthFromScoreboard(), AutoRod.INSTANCE.getAbsorption()) >= (float)AutoRod.INSTANCE.getEnemyHealthThreshold()) {
                            rod = true;
                        }
                    } else {
                        rod = true;
                    }
                }
            } else lbl-1000:
            // 2 sources

            {
                v8 = AutoRod.INSTANCE.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(v8, "thePlayer");
                if (EntityUtils.INSTANCE.getHealth(v8, AutoRod.INSTANCE.getHealthFromScoreboard(), AutoRod.INSTANCE.getAbsorption()) <= (float)AutoRod.INSTANCE.getEscapeHealthThreshold()) {
                    rod = true;
                } else if (!AutoRod.INSTANCE.getFacingEnemy()) {
                    rod = true;
                }
            }
            if (rod && AutoRod.pushTimer.hasTimePassed(AutoRod.INSTANCE.getPushDelay())) {
                v9 = AutoRod.INSTANCE.getMc().thePlayer.getHeldItem();
                if (!Intrinsics.areEqual(v9 != null ? v9.getItem() : null, Items.fishing_rod)) {
                    rod = AutoRod.INSTANCE.findRod(36, 45);
                    if (rod == -1) {
                        return Unit.INSTANCE;
                    }
                    AutoRod.switchBack = AutoRod.INSTANCE.getMc().thePlayer.inventory.currentItem;
                    AutoRod.INSTANCE.getMc().thePlayer.inventory.currentItem = rod;
                    AutoRod.INSTANCE.getMc().playerController.syncCurrentPlayItem();
                }
                AutoRod.INSTANCE.rod();
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoRod.class, "facingEnemy", "getFacingEnemy()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "ignoreOnEnemyLowHealth", "getIgnoreOnEnemyLowHealth()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "healthFromScoreboard", "getHealthFromScoreboard()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "absorption", "getAbsorption()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "activationDistance", "getActivationDistance()F", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "enemiesNearby", "getEnemiesNearby()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "playerHealthThreshold", "getPlayerHealthThreshold()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "enemyHealthThreshold", "getEnemyHealthThreshold()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "escapeHealthThreshold", "getEscapeHealthThreshold()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "pushDelay", "getPushDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "pullbackDelay", "getPullbackDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoRod.class, "onUsingItem", "getOnUsingItem()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoRod();
        facingEnemy$delegate = Configurable.boolean$default(INSTANCE, "FacingEnemy", true, null, 4, null);
        ignoreOnEnemyLowHealth$delegate = INSTANCE.boolean("IgnoreOnEnemyLowHealth", true, AutoRod::ignoreOnEnemyLowHealth_delegate$lambda$0);
        healthFromScoreboard$delegate = INSTANCE.boolean("HealthFromScoreboard", false, AutoRod::healthFromScoreboard_delegate$lambda$1);
        absorption$delegate = INSTANCE.boolean("Absorption", false, AutoRod::absorption_delegate$lambda$2);
        activationDistance$delegate = Configurable.float$default(INSTANCE, "ActivationDistance", 8.0f, RangesKt.rangeTo(1.0f, 20.0f), null, null, 24, null);
        enemiesNearby$delegate = Configurable.int$default(INSTANCE, "EnemiesNearby", 1, new IntRange(1, 5), null, null, 24, null);
        playerHealthThreshold$delegate = Configurable.int$default(INSTANCE, "PlayerHealthThreshold", 5, new IntRange(1, 20), null, null, 24, null);
        enemyHealthThreshold$delegate = Configurable.int$default(INSTANCE, "EnemyHealthThreshold", 5, new IntRange(1, 20), null, AutoRod::enemyHealthThreshold_delegate$lambda$3, 8, null);
        escapeHealthThreshold$delegate = Configurable.int$default(INSTANCE, "EscapeHealthThreshold", 10, new IntRange(1, 20), null, null, 24, null);
        pushDelay$delegate = Configurable.int$default(INSTANCE, "PushDelay", 100, new IntRange(50, 1000), null, null, 24, null);
        pullbackDelay$delegate = Configurable.int$default(INSTANCE, "PullbackDelay", 500, new IntRange(50, 1000), null, null, 24, null);
        onUsingItem$delegate = Configurable.boolean$default(INSTANCE, "OnUsingItem", false, null, 4, null);
        pushTimer = new MSTimer();
        rodPullTimer = new MSTimer();
        switchBack = -1;
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = AutoRod::onUpdate$lambda$5;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

