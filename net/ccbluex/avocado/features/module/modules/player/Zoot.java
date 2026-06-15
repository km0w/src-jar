/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.player.InventoryCleanerKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/Zoot;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "badEffects", "", "getBadEffects", "()Z", "badEffects$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "fire", "getFire", "fire$delegate", "noAir", "getNoAir", "noAir$delegate", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nZoot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zoot.kt\nnet/ccbluex/avocado/features/module/modules/player/Zoot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,48:1\n774#2:49\n865#2,2:50\n1971#2,14:52\n22#3,7:66\n*S KotlinDebug\n*F\n+ 1 Zoot.kt\nnet/ccbluex/avocado/features/module/modules/player/Zoot\n*L\n31#1:49\n31#1:50,2\n32#1:52,14\n22#1:66,7\n*E\n"})
public final class Zoot
extends Module {
    @NotNull
    public static final Zoot INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue badEffects$delegate;
    @NotNull
    private static final BoolValue fire$delegate;
    @NotNull
    private static final BoolValue noAir$delegate;
    @NotNull
    private static final Unit onUpdate;

    private Zoot() {
        super("Zoot", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getBadEffects() {
        return (Boolean)badEffects$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getFire() {
        return (Boolean)fire$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getNoAir() {
        return (Boolean)noAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onUpdate$lambda$4(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Zoot.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (INSTANCE.getNoAir() && !MovementUtils.INSTANCE.getServerOnGround()) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getBadEffects()) {
            Object v2;
            void $this$filterTo$iv$iv;
            Collection<PotionEffect> collection = thePlayer.getActivePotionEffects();
            Intrinsics.checkNotNullExpressionValue(collection, "getActivePotionEffects(...)");
            Iterable $this$filter$iv = collection;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                PotionEffect it2 = (PotionEffect)element$iv$iv;
                boolean bl = false;
                if (!ArraysKt.contains(InventoryCleanerKt.getNEGATIVE_EFFECT_IDS(), it2.getPotionID())) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            Iterable $this$maxByOrNull$iv = (List)destination$iv$iv;
            int $i$f$maxByOrNull = 0;
            Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
            if (!iterator$iv.hasNext()) {
                v2 = null;
            } else {
                Object maxElem$iv = iterator$iv.next();
                if (!iterator$iv.hasNext()) {
                    v2 = maxElem$iv;
                } else {
                    PotionEffect it3 = (PotionEffect)maxElem$iv;
                    boolean bl = false;
                    int maxValue$iv = it3.getDuration();
                    do {
                        Object e$iv = iterator$iv.next();
                        PotionEffect it4 = (PotionEffect)e$iv;
                        $i$a$-maxByOrNull-Zoot$onUpdate$1$effect$2 = false;
                        int v$iv = it4.getDuration();
                        if (maxValue$iv >= v$iv) continue;
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    } while (iterator$iv.hasNext());
                    v2 = maxElem$iv;
                }
            }
            PotionEffect effect = v2;
            if (effect != null) {
                int n = effect.getDuration() / 20;
                $i$f$maxByOrNull = 0;
                while ($i$f$maxByOrNull < n) {
                    int it5 = $i$f$maxByOrNull++;
                    boolean bl = false;
                    PacketUtils.sendPacket$default(new C03PacketPlayer(MovementUtils.INSTANCE.getServerOnGround()), false, 2, null);
                }
            }
        }
        if (INSTANCE.getFire() && Zoot.INSTANCE.getMc().playerController.gameIsSurvivalOrAdventure() && thePlayer.isBurning()) {
            int n = 9;
            int n2 = 0;
            while (n2 < n) {
                int it6 = n2++;
                boolean bl = false;
                PacketUtils.sendPacket$default(new C03PacketPlayer(MovementUtils.INSTANCE.getServerOnGround()), false, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Zoot.class, "badEffects", "getBadEffects()Z", 0)), Reflection.property1(new PropertyReference1Impl(Zoot.class, "fire", "getFire()Z", 0)), Reflection.property1(new PropertyReference1Impl(Zoot.class, "noAir", "getNoAir()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Zoot();
        badEffects$delegate = Configurable.boolean$default(INSTANCE, "BadEffects", true, null, 4, null);
        fire$delegate = Configurable.boolean$default(INSTANCE, "Fire", true, null, 4, null);
        noAir$delegate = Configurable.boolean$default(INSTANCE, "NoAir", false, null, 4, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = Zoot::onUpdate$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

