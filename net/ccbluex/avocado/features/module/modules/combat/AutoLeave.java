/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoLeave;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "health", "", "getHealth", "()F", "health$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoLeave.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoLeave.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoLeave\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,44:1\n22#2,7:45\n*S KotlinDebug\n*F\n+ 1 AutoLeave.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoLeave\n*L\n22#1:45,7\n*E\n"})
public final class AutoLeave
extends Module {
    @NotNull
    public static final AutoLeave INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue health$delegate;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final Unit onUpdate;

    private AutoLeave() {
        super("AutoLeave", Category.COMBAT, 0, false, null, null, true, false, false, false, 956, null);
    }

    private final float getHealth() {
        return ((Number)health$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        block17: {
            Intrinsics.checkNotNullParameter(it, "it");
            EntityPlayerSP entityPlayerSP = AutoLeave.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return Unit.INSTANCE;
            }
            EntityPlayerSP thePlayer = entityPlayerSP;
            if (!(thePlayer.getHealth() <= INSTANCE.getHealth()) || thePlayer.capabilities.isCreativeMode || INSTANCE.getMc().isIntegratedServerRunning()) break block17;
            String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            switch (string) {
                case "quit": {
                    AutoLeave.INSTANCE.getMc().theWorld.sendQuittingDisconnectingPacket();
                    break;
                }
                case "invalidpacket": {
                    PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, !AutoLeave.INSTANCE.getMc().thePlayer.onGround), false, 2, null);
                    break;
                }
                case "selfhurt": {
                    PacketUtils.sendPacket$default(new C02PacketUseEntity((Entity)AutoLeave.INSTANCE.getMc().thePlayer, C02PacketUseEntity.Action.ATTACK), false, 2, null);
                    break;
                }
                case "illegalchat": {
                    thePlayer.sendChatMessage(RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, 0, 3, null) + "\u00a7\u00a7\u00a7" + RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, 0, 3, null));
                }
            }
            INSTANCE.setState(false);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "health", "getHealth()F", 0)), Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoLeave();
        health$delegate = Configurable.float$default(INSTANCE, "Health", 8.0f, RangesKt.rangeTo(0.0f, 20.0f), null, null, 24, null);
        object = new String[]{"Quit", "InvalidPacket", "SelfHurt", "IllegalChat"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Quit", null, 8, null);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = AutoLeave::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

