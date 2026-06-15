/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/PotionSaver;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPotionSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PotionSaver.kt\nnet/ccbluex/avocado/features/module/modules/player/PotionSaver\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,25:1\n22#2,7:26\n*S KotlinDebug\n*F\n+ 1 PotionSaver.kt\nnet/ccbluex/avocado/features/module/modules/player/PotionSaver\n*L\n16#1:26,7\n*E\n"})
public final class PotionSaver
extends Module {
    @NotNull
    public static final PotionSaver INSTANCE;
    @NotNull
    private static final Unit onPacket;

    private PotionSaver() {
        super("PotionSaver", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private static final Unit onPacket$lambda$0(PacketEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Packet<?> packet = it.getPacket();
        if (packet instanceof C03PacketPlayer) {
            EntityPlayerSP entityPlayerSP = PotionSaver.INSTANCE.getMc().thePlayer;
            boolean bl = entityPlayerSP != null ? !entityPlayerSP.isUsingItem() : false;
            if (bl && !((C03PacketPlayer)packet).rotating && (!((C03PacketPlayer)packet).isMoving() || ((C03PacketPlayer)packet).x == PotionSaver.INSTANCE.getMc().thePlayer.lastTickPosX && ((C03PacketPlayer)packet).y == PotionSaver.INSTANCE.getMc().thePlayer.lastTickPosY && ((C03PacketPlayer)packet).z == PotionSaver.INSTANCE.getMc().thePlayer.lastTickPosZ)) {
                it.cancelEvent();
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new PotionSaver();
        Listenable listenable = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = PotionSaver::onPacket$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

