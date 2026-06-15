/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.lang.invoke.LambdaMetafactory;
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
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.rotation.RaycastUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010&\u001a\u00020\"H\u0002J\b\u0010'\u001a\u00020\"H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010!\u001a\u00020\"\u00a2\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$\u00a8\u0006("}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoProjectile;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "facingEnemy", "", "getFacingEnemy", "()Z", "facingEnemy$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "throwDelay", "Lkotlin/ranges/IntRange;", "getThrowDelay", "()Lkotlin/ranges/IntRange;", "throwDelay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "switchBackDelay", "", "getSwitchBackDelay", "()I", "switchBackDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "throwTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "projectilePullTimer", "projectileInUse", "switchBack", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "throwProjectile", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoProjectile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoProjectile.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoProjectile\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,115:1\n22#2,7:116\n*S KotlinDebug\n*F\n+ 1 AutoProjectile.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoProjectile\n*L\n34#1:116,7\n*E\n"})
public final class AutoProjectile
extends Module {
    @NotNull
    public static final AutoProjectile INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue facingEnemy$delegate;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final IntRangeValue throwDelay$delegate;
    @NotNull
    private static final IntValue switchBackDelay$delegate;
    @NotNull
    private static final MSTimer throwTimer;
    @NotNull
    private static final MSTimer projectilePullTimer;
    private static boolean projectileInUse;
    private static int switchBack;
    @NotNull
    private static final Unit onUpdate;

    private AutoProjectile() {
        super("AutoProjectile", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getFacingEnemy() {
        return (Boolean)facingEnemy$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final IntRange getThrowDelay() {
        return (IntRange)throwDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final int getSwitchBackDelay() {
        return ((Number)switchBackDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private final void throwProjectile() {
        int projectile;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        Item[] itemArray = new Item[]{Items.snowball, Items.egg};
        Integer n = InventoryUtils.INSTANCE.findItemArray(36, 44, itemArray);
        if (n == null) {
            return;
        }
        player.inventory.currentItem = projectile = n.intValue();
        this.getMc().playerController.sendUseItem(player, this.getMc().theWorld, ItemUtilsKt.hotBarSlot(player, projectile).getStack());
        projectileInUse = true;
        projectilePullTimer.reset();
    }

    @Override
    public void onDisable() {
        throwTimer.reset();
        projectilePullTimer.reset();
        projectileInUse = false;
        switchBack = -1;
    }

    private static final boolean onUpdate$lambda$1$lambda$0(Entity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return EntityUtils.INSTANCE.isSelected(it, true);
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        block16: {
            Intrinsics.checkNotNullParameter(it, "it");
            v0 = AutoProjectile.INSTANCE.getMc().thePlayer;
            if (v0 == null) {
                return Unit.INSTANCE;
            }
            player = v0;
            if (!player.isUsingItem()) break block16;
            v1 = player.getHeldItem();
            if (Intrinsics.areEqual(v1 != null ? v1.getItem() : null, Items.snowball)) ** GOTO lbl-1000
            v2 = player.getHeldItem();
            if (Intrinsics.areEqual(v2 != null ? v2.getItem() : null, Items.egg)) ** GOTO lbl-1000
        }
        if (AutoProjectile.projectileInUse) lbl-1000:
        // 3 sources

        {
            v3 = true;
        } else {
            v3 = usingProjectile = false;
        }
        if (usingProjectile) {
            if (AutoProjectile.projectilePullTimer.hasTimePassed(AutoProjectile.INSTANCE.getSwitchBackDelay())) {
                if (AutoProjectile.switchBack != -1 && player.inventory.currentItem != AutoProjectile.switchBack) {
                    player.inventory.currentItem = AutoProjectile.switchBack;
                    AutoProjectile.INSTANCE.getMc().playerController.syncCurrentPlayItem();
                } else {
                    player.stopUsingItem();
                }
                AutoProjectile.switchBack = -1;
                AutoProjectile.projectileInUse = false;
                AutoProjectile.throwTimer.reset();
            }
        } else {
            throwProjectile = false;
            if (AutoProjectile.INSTANCE.getFacingEnemy()) {
                v4 = AutoProjectile.INSTANCE.getMc().objectMouseOver;
                v5 = facingEntity = v4 != null ? v4.entityHit : null;
                if (facingEntity == null) {
                    facingEntity = RaycastUtils.raycastEntity$default(RaycastUtils.INSTANCE, AutoProjectile.INSTANCE.getRange(), 0.0f, 0.0f, (Function1<Entity, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, onUpdate$lambda$1$lambda$0(net.minecraft.entity.Entity ), (Lnet/minecraft/entity/Entity;)Ljava/lang/Boolean;)(), 6, null);
                }
                if (EntityUtils.INSTANCE.isSelected(facingEntity, true)) {
                    throwProjectile = true;
                }
            } else {
                throwProjectile = true;
            }
            if (throwProjectile && AutoProjectile.throwTimer.hasTimePassed(randomThrowDelay = RangesKt.random(AutoProjectile.INSTANCE.getThrowDelay(), (Random)Random.Default))) {
                v6 = player.getHeldItem();
                if (!Intrinsics.areEqual(v6 != null ? v6.getItem() : null, Items.snowball)) {
                    v7 = player.getHeldItem();
                    if (!Intrinsics.areEqual(v7 != null ? v7.getItem() : null, Items.egg)) {
                        var6_6 = new Item[]{Items.snowball, Items.egg};
                        v8 = InventoryUtils.INSTANCE.findItemArray(36, 44, var6_6);
                        if (v8 == null) {
                            return Unit.INSTANCE;
                        }
                        projectile = v8;
                        AutoProjectile.switchBack = player.inventory.currentItem;
                        player.inventory.currentItem = projectile;
                        AutoProjectile.INSTANCE.getMc().playerController.syncCurrentPlayItem();
                    }
                }
                AutoProjectile.INSTANCE.throwProjectile();
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoProjectile.class, "facingEnemy", "getFacingEnemy()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoProjectile.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(AutoProjectile.class, "throwDelay", "getThrowDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(AutoProjectile.class, "switchBackDelay", "getSwitchBackDelay()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoProjectile();
        facingEnemy$delegate = Configurable.boolean$default(INSTANCE, "FacingEnemy", true, null, 4, null);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 8.0f, RangesKt.rangeTo(1.0f, 20.0f), null, null, 24, null);
        throwDelay$delegate = Configurable.intRange$default(INSTANCE, "ThrowDelay", new IntRange(1000, 1500), new IntRange(50, 2000), null, null, 24, null);
        switchBackDelay$delegate = Configurable.int$default(INSTANCE, "SwitchBackDelay", 500, new IntRange(50, 2000), null, null, 24, null);
        throwTimer = new MSTimer();
        projectilePullTimer = new MSTimer();
        switchBack = -1;
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = AutoProjectile::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

