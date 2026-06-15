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
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0007\u00a8\u0006#"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/AutoPlay;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "hypixelMode", "getHypixelMode", "hypixelMode$delegate", "skywarsMode", "getSkywarsMode", "skywarsMode$delegate", "bedwarsMode", "getBedwarsMode", "bedwarsMode$delegate", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "delayTick", "onGameTick", "", "getOnGameTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "playerInGame", "", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoPlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoPlay.kt\nnet/ccbluex/avocado/features/module/modules/player/AutoPlay\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,103:1\n22#2,7:104\n*S KotlinDebug\n*F\n+ 1 AutoPlay.kt\nnet/ccbluex/avocado/features/module/modules/player/AutoPlay\n*L\n40#1:104,7\n*E\n"})
public final class AutoPlay
extends Module {
    @NotNull
    public static final AutoPlay INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final ListValue hypixelMode$delegate;
    @NotNull
    private static final ListValue skywarsMode$delegate;
    @NotNull
    private static final ListValue bedwarsMode$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    private static int delayTick;
    @NotNull
    private static final Unit onGameTick;

    private AutoPlay() {
        super("AutoPlay", Category.PLAYER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final String getHypixelMode() {
        return (String)hypixelMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final String getSkywarsMode() {
        return (String)skywarsMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final String getBedwarsMode() {
        return (String)bedwarsMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    @NotNull
    public final Unit getOnGameTick() {
        return onGameTick;
    }

    private final boolean playerInGame() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        return player.ticksExisted >= 20 && (player.capabilities.isFlying || player.capabilities.allowFlying || player.capabilities.disableDamage);
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private static final boolean hypixelMode_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Hypixel");
    }

    private static final boolean skywarsMode_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getHypixelMode(), "Skywars");
    }

    private static final boolean bedwarsMode_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getHypixelMode(), "Bedwars");
    }

    private static final Unit onGameTick$lambda$3(GameTickEvent it) {
        block25: {
            block27: {
                String string;
                EntityPlayerSP player;
                block26: {
                    String string2;
                    block24: {
                        Intrinsics.checkNotNullParameter(it, "it");
                        EntityPlayerSP entityPlayerSP = AutoPlay.INSTANCE.getMc().thePlayer;
                        if (entityPlayerSP == null) {
                            return Unit.INSTANCE;
                        }
                        player = entityPlayerSP;
                        if (!INSTANCE.playerInGame() || !player.inventory.hasItemStack(new ItemStack(Items.paper))) {
                            if (delayTick > 0) {
                                delayTick = 0;
                            }
                            return Unit.INSTANCE;
                        }
                        int n = delayTick;
                        delayTick = n + 1;
                        string2 = INSTANCE.getMode();
                        if (!Intrinsics.areEqual(string2, "Paper")) break block24;
                        Item item = Items.paper;
                        Intrinsics.checkNotNullExpressionValue(item, "paper");
                        Integer n2 = InventoryUtils.INSTANCE.findItem(36, 44, item);
                        if (n2 == null) {
                            return Unit.INSTANCE;
                        }
                        int paper = n2;
                        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, paper, null, true, false, true, 20, null);
                        if (delayTick >= INSTANCE.getDelay()) {
                            AutoPlay.INSTANCE.getMc().playerController.sendUseItem(player, AutoPlay.INSTANCE.getMc().theWorld, ItemUtilsKt.hotBarSlot(player, paper).getStack());
                            delayTick = 0;
                        }
                        break block25;
                    }
                    if (!Intrinsics.areEqual(string2, "Hypixel") || delayTick < INSTANCE.getDelay()) break block25;
                    String string3 = INSTANCE.getHypixelMode().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
                    string = string3;
                    if (!Intrinsics.areEqual(string, "skywars")) break block26;
                    String string4 = INSTANCE.getSkywarsMode();
                    if (Intrinsics.areEqual(string4, "SoloNormal")) {
                        player.sendChatMessage("/play solo_normal");
                    } else if (Intrinsics.areEqual(string4, "SoloInsane")) {
                        player.sendChatMessage("/play solo_insane");
                    }
                    break block27;
                }
                if (!Intrinsics.areEqual(string, "bedwars")) break block27;
                switch (INSTANCE.getBedwarsMode()) {
                    case "Solo": {
                        player.sendChatMessage("/play bedwars_eight_one");
                        break;
                    }
                    case "Double": {
                        player.sendChatMessage("/play bedwars_eight_two");
                        break;
                    }
                    case "Trio": {
                        player.sendChatMessage("/play bedwars_four_three");
                        break;
                    }
                    case "Quad": {
                        player.sendChatMessage("/play bedwars_four_four");
                    }
                }
            }
            delayTick = 0;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoPlay.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AutoPlay.class, "hypixelMode", "getHypixelMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AutoPlay.class, "skywarsMode", "getSkywarsMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AutoPlay.class, "bedwarsMode", "getBedwarsMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AutoPlay.class, "delay", "getDelay()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoPlay();
        object = new String[]{"Paper", "Hypixel"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Paper", null, 8, null);
        object = new String[]{"Skywars", "Bedwars"};
        hypixelMode$delegate = INSTANCE.choices("HypixelMode", (String[])object, "Skywars", AutoPlay::hypixelMode_delegate$lambda$0);
        object = new String[]{"SoloNormal", "SoloInsane"};
        skywarsMode$delegate = INSTANCE.choices("SkywarsMode", (String[])object, "SoloNormal", AutoPlay::skywarsMode_delegate$lambda$1);
        object = new String[]{"Solo", "Double", "Trio", "Quad"};
        bedwarsMode$delegate = INSTANCE.choices("BedwarsMode", (String[])object, "Solo", AutoPlay::bedwarsMode_delegate$lambda$2);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 50, new IntRange(0, 200), null, null, 24, null);
        object = INSTANCE;
        Function1<GameTickEvent, Unit> action$iv = AutoPlay::onGameTick$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameTick = Unit.INSTANCE;
    }
}

