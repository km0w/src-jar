/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import com.mojang.authlib.GameProfile;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.minecraft.block.BlockTNT;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemFireball;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010 \u001a\u00020!\u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010%\u001a\u00020!\u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010#R\u0013\u0010'\u001a\u00020!\u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b(\u0010#\u00a8\u0006)"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/Notifier;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onPlayerJoin", "", "getOnPlayerJoin", "()Z", "onPlayerJoin$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onPlayerLeft", "getOnPlayerLeft", "onPlayerLeft$delegate", "onPlayerDeath", "getOnPlayerDeath", "onPlayerDeath$delegate", "onHeldExplosive", "getOnHeldExplosive", "onHeldExplosive$delegate", "onPlayerTool", "getOnPlayerTool", "onPlayerTool$delegate", "warnDelay", "", "getWarnDelay", "()I", "warnDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "recentlyWarned", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "onWorld", "getOnWorld", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Notifier.kt\nnet/ccbluex/avocado/features/module/modules/misc/Notifier\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,104:1\n22#2,7:105\n22#2,7:112\n22#2,7:119\n*S KotlinDebug\n*F\n+ 1 Notifier.kt\nnet/ccbluex/avocado/features/module/modules/misc/Notifier\n*L\n39#1:105,7\n72#1:112,7\n100#1:119,7\n*E\n"})
public final class Notifier
extends Module {
    @NotNull
    public static final Notifier INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue onPlayerJoin$delegate;
    @NotNull
    private static final BoolValue onPlayerLeft$delegate;
    @NotNull
    private static final BoolValue onPlayerDeath$delegate;
    @NotNull
    private static final BoolValue onHeldExplosive$delegate;
    @NotNull
    private static final BoolValue onPlayerTool$delegate;
    @NotNull
    private static final IntValue warnDelay$delegate;
    @NotNull
    private static final ConcurrentHashMap<String, Long> recentlyWarned;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onWorld;

    private Notifier() {
        super("Notifier", Category.MISC, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getOnPlayerJoin() {
        return (Boolean)onPlayerJoin$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getOnPlayerLeft() {
        return (Boolean)onPlayerLeft$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getOnPlayerDeath() {
        return (Boolean)onPlayerDeath$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getOnHeldExplosive() {
        return (Boolean)onHeldExplosive$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getOnPlayerTool() {
        return (Boolean)onPlayerTool$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final int getWarnDelay() {
        return ((Number)warnDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    private static final boolean warnDelay_delegate$lambda$0() {
        return INSTANCE.getOnPlayerDeath() || INSTANCE.getOnHeldExplosive() || INSTANCE.getOnPlayerTool();
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Notifier.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = Notifier.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        long currentTime = System.currentTimeMillis();
        for (EntityPlayer entity : world.playerEntities) {
            Long l;
            Object object;
            if (Intrinsics.areEqual(entity.getGameProfile().getId(), player.getUniqueID())) continue;
            Intrinsics.checkNotNull(entity);
            if (AntiBot.INSTANCE.isBot(entity)) continue;
            int entityDistance = MathKt.roundToInt(player.getDistanceToEntity(entity));
            Long l2 = recentlyWarned.get(entity.getUniqueID().toString());
            long lastNotified = l2 != null ? l2 : 0L;
            if (currentTime - lastNotified < (long)INSTANCE.getWarnDelay() || (object = entity.getHeldItem()) == null || (object = ((ItemStack)object).getItem()) == null) continue;
            Object heldItem = object;
            if (INSTANCE.getOnPlayerDeath() && (entity.isDead || !entity.isEntityAlive())) {
                ClientUtilsKt.chat("\u00a77" + entity.getName() + " has \u00a7cdied \u00a7a(" + entityDistance + "m)");
                l = currentTime;
                ((Map)recentlyWarned).put(entity.getUniqueID().toString(), l);
                continue;
            }
            if (INSTANCE.getOnHeldExplosive() && (heldItem instanceof ItemFireball || heldItem instanceof ItemBlock && ((ItemBlock)heldItem).getBlock() instanceof BlockTNT)) {
                ClientUtilsKt.chat("\u00a77" + entity.getName() + " is holding a \u00a7eFireball \u00a7a(" + entityDistance + "m)");
                l = currentTime;
                ((Map)recentlyWarned).put(entity.getUniqueID().toString(), l);
                continue;
            }
            if (!INSTANCE.getOnPlayerTool() || !(heldItem instanceof ItemTool)) continue;
            ItemStack itemStack = entity.getHeldItem();
            ClientUtilsKt.chat("\u00a77" + entity.getName() + " is holding a \u00a7b" + (itemStack != null ? itemStack.getDisplayName() : null) + " \u00a7a(" + entityDistance + "m)");
            l = currentTime;
            ((Map)recentlyWarned).put(entity.getUniqueID().toString(), l);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$2(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Notifier.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = Notifier.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        if (player.ticksExisted < 50) {
            return Unit.INSTANCE;
        }
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S38PacketPlayerListItem) {
            Object players;
            if (INSTANCE.getOnPlayerJoin() && ((S38PacketPlayerListItem)packet).getAction() == S38PacketPlayerListItem.Action.ADD_PLAYER) {
                for (S38PacketPlayerListItem.AddPlayerData playerData : ((S38PacketPlayerListItem)packet).getEntries()) {
                    if (playerData.getProfile() == null || Intrinsics.areEqual(((GameProfile)players).getId(), player.getUniqueID()) || AntiBot.INSTANCE.getBotList().contains(((GameProfile)players).getId())) continue;
                    ClientUtilsKt.chat("\u00a77" + ((GameProfile)players).getName() + " \u00a7ajoined the game.");
                }
            }
            if (INSTANCE.getOnPlayerLeft() && ((S38PacketPlayerListItem)packet).getAction() == S38PacketPlayerListItem.Action.REMOVE_PLAYER) {
                for (S38PacketPlayerListItem.AddPlayerData playerData : ((S38PacketPlayerListItem)packet).getEntries()) {
                    Object object = playerData;
                    Object object2 = world.getPlayerEntityByUUID(object != null && (object = ((S38PacketPlayerListItem.AddPlayerData)object).getProfile()) != null ? ((GameProfile)object).getId() : null);
                    if (object2 != null) {
                        if ((object2 = ((EntityPlayer)object2).getGameProfile()) == null || Intrinsics.areEqual(((GameProfile)(players = object2)).getId(), player.getUniqueID()) || AntiBot.INSTANCE.getBotList().contains(((GameProfile)players).getId())) continue;
                        ClientUtilsKt.chat("\u00a77" + ((GameProfile)players).getName() + " \u00a7cleft the game.");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$3(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        recentlyWarned.clear();
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Notifier.class, "onPlayerJoin", "getOnPlayerJoin()Z", 0)), Reflection.property1(new PropertyReference1Impl(Notifier.class, "onPlayerLeft", "getOnPlayerLeft()Z", 0)), Reflection.property1(new PropertyReference1Impl(Notifier.class, "onPlayerDeath", "getOnPlayerDeath()Z", 0)), Reflection.property1(new PropertyReference1Impl(Notifier.class, "onHeldExplosive", "getOnHeldExplosive()Z", 0)), Reflection.property1(new PropertyReference1Impl(Notifier.class, "onPlayerTool", "getOnPlayerTool()Z", 0)), Reflection.property1(new PropertyReference1Impl(Notifier.class, "warnDelay", "getWarnDelay()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Notifier();
        onPlayerJoin$delegate = Configurable.boolean$default(INSTANCE, "Join", true, null, 4, null);
        onPlayerLeft$delegate = Configurable.boolean$default(INSTANCE, "Left", true, null, 4, null);
        onPlayerDeath$delegate = Configurable.boolean$default(INSTANCE, "Death", true, null, 4, null);
        onHeldExplosive$delegate = Configurable.boolean$default(INSTANCE, "HeldExplosive", true, null, 4, null);
        onPlayerTool$delegate = Configurable.boolean$default(INSTANCE, "HeldTools", false, null, 4, null);
        warnDelay$delegate = Configurable.int$default(INSTANCE, "WarnDelay", 5000, new IntRange(1000, 50000), null, Notifier::warnDelay_delegate$lambda$0, 8, null);
        recentlyWarned = new ConcurrentHashMap();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Notifier::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Notifier::onPacket$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Notifier::onWorld$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

