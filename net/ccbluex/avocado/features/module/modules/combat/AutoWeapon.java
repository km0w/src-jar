/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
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
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.network.play.client.C02PacketUseEntity;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0019\u001a\u00020\u0015\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001a\u0010\u0017\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoWeapon;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onlySword", "", "getOnlySword", "()Z", "onlySword$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "spoof", "getSpoof", "spoof$delegate", "spoofTicks", "", "getSpoofTicks", "()I", "spoofTicks$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "attackEnemy", "onAttack", "", "getOnAttack", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoWeapon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoWeapon.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoWeapon\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,65:1\n1557#2:66\n1628#2,3:67\n774#2:70\n865#2,2:71\n1971#2,14:73\n22#3,7:87\n22#3,7:94\n*S KotlinDebug\n*F\n+ 1 AutoWeapon.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoWeapon\n*L\n42#1:66\n42#1:67,3\n43#1:70\n43#1:71,2\n47#1:73,14\n30#1:87,7\n34#1:94,7\n*E\n"})
public final class AutoWeapon
extends Module {
    @NotNull
    public static final AutoWeapon INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue onlySword$delegate;
    @NotNull
    private static final BoolValue spoof$delegate;
    @NotNull
    private static final IntValue spoofTicks$delegate;
    private static boolean attackEnemy;
    @NotNull
    private static final Unit onAttack;
    @NotNull
    private static final Unit onPacket;

    private AutoWeapon() {
        super("AutoWeapon", Category.COMBAT, 0, false, null, null, true, false, false, false, 956, null);
    }

    private final boolean getOnlySword() {
        return (Boolean)onlySword$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getSpoof() {
        return (Boolean)spoof$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final int getSpoofTicks() {
        return ((Number)spoofTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private static final boolean spoofTicks_delegate$lambda$0() {
        return INSTANCE.getSpoof();
    }

    private static final Unit onAttack$lambda$1(AttackEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        attackEnemy = true;
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onPacket$lambda$5(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = AutoWeapon.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (event2.getPacket() instanceof C02PacketUseEntity && ((C02PacketUseEntity)event2.getPacket()).getAction() == C02PacketUseEntity.Action.ATTACK && attackEnemy) {
            Object v1;
            void $this$filterTo$iv$iv;
            Iterable $this$mapTo$iv$iv;
            attackEnemy = false;
            Iterable $this$map$iv = new IntRange(0, 8);
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            Iterator iterator2 = $this$mapTo$iv$iv.iterator();
            while (iterator2.hasNext()) {
                void it;
                int item$iv$iv;
                int n = item$iv$iv = ((IntIterator)iterator2).nextInt();
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(TuplesKt.to((int)it, AutoWeapon.INSTANCE.getMc().thePlayer.inventory.getStackInSlot((int)it)));
            }
            Iterable $this$filter$iv = (List)destination$iv$iv;
            boolean $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Pair it = (Pair)element$iv$iv;
                boolean bl = false;
                if (!(it.getSecond() != null && (INSTANCE.getOnlySword() && ((ItemStack)it.getSecond()).getItem() instanceof ItemSword || !INSTANCE.getOnlySword() && (((ItemStack)it.getSecond()).getItem() instanceof ItemSword || ((ItemStack)it.getSecond()).getItem() instanceof ItemTool)))) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            Iterable $this$maxByOrNull$iv = (List)destination$iv$iv;
            boolean $i$f$maxByOrNull = false;
            Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
            if (!iterator$iv.hasNext()) {
                v1 = null;
            } else {
                Object maxElem$iv = iterator$iv.next();
                if (!iterator$iv.hasNext()) {
                    v1 = maxElem$iv;
                } else {
                    Pair it = (Pair)maxElem$iv;
                    boolean bl = false;
                    Object b2 = it.getSecond();
                    Intrinsics.checkNotNullExpressionValue(b2, "<get-second>(...)");
                    double maxValue$iv = ItemUtilsKt.getAttackDamage((ItemStack)b2);
                    do {
                        Object e$iv = iterator$iv.next();
                        Pair it2 = (Pair)e$iv;
                        $i$a$-maxByOrNull-AutoWeapon$onPacket$1$3 = false;
                        Object b3 = it2.getSecond();
                        Intrinsics.checkNotNullExpressionValue(b3, "<get-second>(...)");
                        double v$iv = ItemUtilsKt.getAttackDamage((ItemStack)b3);
                        if (Double.compare(maxValue$iv, v$iv) >= 0) continue;
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    } while (iterator$iv.hasNext());
                    v1 = maxElem$iv;
                }
            }
            Pair pair = v1;
            if (pair == null) {
                return Unit.INSTANCE;
            }
            int slot = ((Number)pair.component1()).intValue();
            if (slot == AutoWeapon.INSTANCE.getMc().thePlayer.inventory.currentItem) {
                return Unit.INSTANCE;
            }
            SilentHotbar.INSTANCE.selectSlotSilently(INSTANCE, slot, INSTANCE.getSpoofTicks(), true, !INSTANCE.getSpoof(), INSTANCE.getSpoof());
            if (!INSTANCE.getSpoof()) {
                player.inventory.currentItem = slot;
                SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, INSTANCE, false, 2, null);
            }
            PacketUtils.sendPacket$default(event2.getPacket(), false, 2, null);
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoWeapon.class, "onlySword", "getOnlySword()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoWeapon.class, "spoof", "getSpoof()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoWeapon.class, "spoofTicks", "getSpoofTicks()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoWeapon();
        onlySword$delegate = Configurable.boolean$default(INSTANCE, "OnlySword", false, null, 4, null);
        spoof$delegate = Configurable.boolean$default(INSTANCE, "SpoofItem", false, null, 4, null);
        spoofTicks$delegate = Configurable.int$default(INSTANCE, "SpoofTicks", 10, new IntRange(1, 20), null, AutoWeapon::spoofTicks_delegate$lambda$0, 8, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AutoWeapon::onAttack$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AutoWeapon::onPacket$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

