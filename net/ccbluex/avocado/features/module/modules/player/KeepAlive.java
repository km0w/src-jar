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
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\f\u001a\u00020\r\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/KeepAlive;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "runOnce", "", "onMotion", "", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nKeepAlive.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepAlive.kt\nnet/ccbluex/avocado/features/module/modules/player/KeepAlive\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,53:1\n22#2,7:54\n*S KotlinDebug\n*F\n+ 1 KeepAlive.kt\nnet/ccbluex/avocado/features/module/modules/player/KeepAlive\n*L\n24#1:54,7\n*E\n"})
public final class KeepAlive
extends Module {
    @NotNull
    public static final KeepAlive INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    private static boolean runOnce;
    @NotNull
    private static final Unit onMotion;

    private KeepAlive() {
        super("KeepAlive", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    private static final Unit onMotion$lambda$0(MotionEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = KeepAlive.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (thePlayer.isDead || thePlayer.getHealth() <= 0.0f) {
            if (runOnce) {
                return Unit.INSTANCE;
            }
            String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            String string2 = string;
            if (Intrinsics.areEqual(string2, "/heal")) {
                thePlayer.sendChatMessage("/heal");
            } else if (Intrinsics.areEqual(string2, "soup")) {
                Item item = Items.mushroom_stew;
                Intrinsics.checkNotNullExpressionValue(item, "mushroom_stew");
                Integer soupInHotbar = InventoryUtils.INSTANCE.findItem(36, 44, item);
                if (soupInHotbar != null) {
                    SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, soupInHotbar, null, true, false, true, 4, null);
                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(thePlayer.getHeldItem()), false, 2, null);
                    SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, INSTANCE, false, 2, null);
                }
            }
            runOnce = true;
        } else {
            runOnce = false;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(KeepAlive.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new KeepAlive();
        object = new String[]{"/heal", "Soup"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "/heal", null, 8, null);
        object = INSTANCE;
        Function1<MotionEvent, Unit> action$iv = KeepAlive::onMotion$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
    }
}

