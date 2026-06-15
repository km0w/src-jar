/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010 \u001a\u00020\u001f\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"\u00a8\u0006$"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/PotionSpoof;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "level", "", "getLevel", "()I", "level$delegate", "Lnet/ccbluex/avocado/config/Value;", "speedValue", "Lnet/ccbluex/avocado/config/BoolValue;", "moveSlowDownValue", "hasteValue", "digSlowDownValue", "blindnessValue", "strengthValue", "jumpBoostValue", "weaknessValue", "regenerationValue", "witherValue", "resistanceValue", "fireResistanceValue", "absorptionValue", "healthBoostValue", "poisonValue", "saturationValue", "waterBreathingValue", "potionMap", "", "onDisable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPotionSpoof.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PotionSpoof.kt\nnet/ccbluex/avocado/features/module/modules/player/PotionSpoof\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,75:1\n774#2:76\n865#2,2:77\n1863#2,2:79\n1755#2,3:82\n216#3:81\n217#3:85\n22#4,7:86\n*S KotlinDebug\n*F\n+ 1 PotionSpoof.kt\nnet/ccbluex/avocado/features/module/modules/player/PotionSpoof\n*L\n63#1:76\n63#1:77,2\n64#1:79,2\n71#1:82,3\n68#1:81\n68#1:85\n67#1:86,7\n*E\n"})
public final class PotionSpoof
extends Module {
    @NotNull
    public static final PotionSpoof INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final Value level$delegate;
    @NotNull
    private static final BoolValue speedValue;
    @NotNull
    private static final BoolValue moveSlowDownValue;
    @NotNull
    private static final BoolValue hasteValue;
    @NotNull
    private static final BoolValue digSlowDownValue;
    @NotNull
    private static final BoolValue blindnessValue;
    @NotNull
    private static final BoolValue strengthValue;
    @NotNull
    private static final BoolValue jumpBoostValue;
    @NotNull
    private static final BoolValue weaknessValue;
    @NotNull
    private static final BoolValue regenerationValue;
    @NotNull
    private static final BoolValue witherValue;
    @NotNull
    private static final BoolValue resistanceValue;
    @NotNull
    private static final BoolValue fireResistanceValue;
    @NotNull
    private static final BoolValue absorptionValue;
    @NotNull
    private static final BoolValue healthBoostValue;
    @NotNull
    private static final BoolValue poisonValue;
    @NotNull
    private static final BoolValue saturationValue;
    @NotNull
    private static final BoolValue waterBreathingValue;
    @NotNull
    private static final Map<Integer, BoolValue> potionMap;
    @NotNull
    private static final Unit onUpdate;

    private PotionSpoof() {
        super("PotionSpoof", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final int getLevel() {
        return ((Number)level$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void onDisable() {
        if (this.getMc().thePlayer == null) {
            return;
        }
        v0 = this.getMc().thePlayer.getActivePotionEffects();
        Intrinsics.checkNotNullExpressionValue(v0, "getActivePotionEffects(...)");
        $this$filter$iv = v0;
        $i$f$filter = false;
        var3_3 = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            it = (PotionEffect)element$iv$iv;
            $i$a$-filter-PotionSpoof$onDisable$1 = false;
            if (it.getDuration() != 0) ** GOTO lbl-1000
            v1 = PotionSpoof.potionMap.get(it.getPotionID());
            v2 = v1 != null ? ((Boolean)v1.get()).booleanValue() : false;
            if (v2) {
                v3 = true;
            } else lbl-1000:
            // 2 sources

            {
                v3 = false;
            }
            if (!v3) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$forEach$iv = (List)destination$iv$iv;
        $i$f$forEach = false;
        for (E element$iv : $this$forEach$iv) {
            it = (PotionEffect)element$iv;
            $i$a$-forEach-PotionSpoof$onDisable$2 = false;
            PotionSpoof.INSTANCE.getMc().thePlayer.removePotionEffect(it.getPotionID());
        }
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit level_delegate$lambda$0(int it) {
        INSTANCE.onDisable();
        return Unit.INSTANCE;
    }

    private static final Unit onUpdate$lambda$5(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Map<Integer, BoolValue> $this$forEach$iv = potionMap;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<Integer, BoolValue>> iterator2 = $this$forEach$iv.entrySet().iterator();
        while (iterator2.hasNext()) {
            boolean bl;
            int potionId;
            block5: {
                Map.Entry<Integer, BoolValue> element$iv;
                Map.Entry<Integer, BoolValue> entry = element$iv = iterator2.next();
                boolean bl2 = false;
                potionId = ((Number)entry.getKey()).intValue();
                BoolValue value = entry.getValue();
                if (((Boolean)value.get()).booleanValue()) {
                    PotionSpoof.INSTANCE.getMc().thePlayer.addPotionEffect(new PotionEffect(potionId, 0, INSTANCE.getLevel() - 1, false, false));
                    continue;
                }
                Collection<PotionEffect> collection = PotionSpoof.INSTANCE.getMc().thePlayer.getActivePotionEffects();
                Intrinsics.checkNotNullExpressionValue(collection, "getActivePotionEffects(...)");
                Iterable $this$any$iv = collection;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv2 : $this$any$iv) {
                        PotionEffect it2 = (PotionEffect)element$iv2;
                        boolean bl3 = false;
                        if (!(it2.getDuration() == 0 && it2.getPotionID() == potionId)) continue;
                        bl = true;
                        break block5;
                    }
                    bl = false;
                }
            }
            if (!bl) continue;
            PotionSpoof.INSTANCE.getMc().thePlayer.removePotionEffect(potionId);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PotionSpoof.class, "level", "getLevel()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new PotionSpoof();
        level$delegate = Configurable.int$default(INSTANCE, "PotionLevel", 2, new IntRange(1, 5), null, null, 24, null).onChanged(PotionSpoof::level_delegate$lambda$0);
        speedValue = Configurable.boolean$default(INSTANCE, "Speed", false, null, 4, null);
        moveSlowDownValue = Configurable.boolean$default(INSTANCE, "Slowness", false, null, 4, null);
        hasteValue = Configurable.boolean$default(INSTANCE, "Haste", false, null, 4, null);
        digSlowDownValue = Configurable.boolean$default(INSTANCE, "MiningFatigue", false, null, 4, null);
        blindnessValue = Configurable.boolean$default(INSTANCE, "Blindness", false, null, 4, null);
        strengthValue = Configurable.boolean$default(INSTANCE, "Strength", false, null, 4, null);
        jumpBoostValue = Configurable.boolean$default(INSTANCE, "JumpBoost", false, null, 4, null);
        weaknessValue = Configurable.boolean$default(INSTANCE, "Weakness", false, null, 4, null);
        regenerationValue = Configurable.boolean$default(INSTANCE, "Regeneration", false, null, 4, null);
        witherValue = Configurable.boolean$default(INSTANCE, "Wither", false, null, 4, null);
        resistanceValue = Configurable.boolean$default(INSTANCE, "Resistance", false, null, 4, null);
        fireResistanceValue = Configurable.boolean$default(INSTANCE, "FireResistance", false, null, 4, null);
        absorptionValue = Configurable.boolean$default(INSTANCE, "Absorption", false, null, 4, null);
        healthBoostValue = Configurable.boolean$default(INSTANCE, "HealthBoost", false, null, 4, null);
        poisonValue = Configurable.boolean$default(INSTANCE, "Poison", false, null, 4, null);
        saturationValue = Configurable.boolean$default(INSTANCE, "Saturation", false, null, 4, null);
        waterBreathingValue = Configurable.boolean$default(INSTANCE, "WaterBreathing", false, null, 4, null);
        object = new Pair[]{TuplesKt.to(Potion.moveSpeed.id, speedValue), TuplesKt.to(Potion.moveSlowdown.id, moveSlowDownValue), TuplesKt.to(Potion.digSpeed.id, hasteValue), TuplesKt.to(Potion.digSlowdown.id, digSlowDownValue), TuplesKt.to(Potion.blindness.id, blindnessValue), TuplesKt.to(Potion.damageBoost.id, strengthValue), TuplesKt.to(Potion.jump.id, jumpBoostValue), TuplesKt.to(Potion.weakness.id, weaknessValue), TuplesKt.to(Potion.regeneration.id, regenerationValue), TuplesKt.to(Potion.wither.id, witherValue), TuplesKt.to(Potion.resistance.id, resistanceValue), TuplesKt.to(Potion.fireResistance.id, fireResistanceValue), TuplesKt.to(Potion.absorption.id, absorptionValue), TuplesKt.to(Potion.healthBoost.id, healthBoostValue), TuplesKt.to(Potion.poison.id, poisonValue), TuplesKt.to(Potion.saturation.id, saturationValue), TuplesKt.to(Potion.waterBreathing.id, waterBreathingValue)};
        potionMap = MapsKt.mapOf(object);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = PotionSpoof::onUpdate$lambda$5;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

