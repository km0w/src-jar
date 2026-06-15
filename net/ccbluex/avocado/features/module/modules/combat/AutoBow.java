/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.Unit;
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
import net.ccbluex.avocado.features.module.modules.combat.ProjectileAimbot;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u00020\u000b\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoBow;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "waitForBowAimbot", "", "getWaitForBowAimbot", "()Z", "waitForBowAimbot$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoBow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoBow.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoBow\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,34:1\n22#2,7:35\n*S KotlinDebug\n*F\n+ 1 AutoBow.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoBow\n*L\n23#1:35,7\n*E\n"})
public final class AutoBow
extends Module {
    @NotNull
    public static final AutoBow INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue waitForBowAimbot$delegate;
    @NotNull
    private static final Unit onUpdate;

    private AutoBow() {
        super("AutoBow", Category.COMBAT, 0, false, null, null, true, false, false, false, 956, null);
    }

    private final boolean getWaitForBowAimbot() {
        return (Boolean)waitForBowAimbot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP thePlayer = AutoBow.INSTANCE.getMc().thePlayer;
        if (thePlayer.isUsingItem()) {
            ItemStack itemStack = thePlayer.getHeldItem();
            if ((itemStack != null ? itemStack.getItem() : null) instanceof ItemBow && thePlayer.getItemInUseDuration() > 20 && (!INSTANCE.getWaitForBowAimbot() || !ProjectileAimbot.INSTANCE.handleEvents() || ProjectileAimbot.INSTANCE.hasTarget())) {
                thePlayer.stopUsingItem();
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN), false, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoBow.class, "waitForBowAimbot", "getWaitForBowAimbot()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoBow();
        waitForBowAimbot$delegate = Configurable.boolean$default(INSTANCE, "WaitForBowAimbot", true, null, 4, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = AutoBow::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

