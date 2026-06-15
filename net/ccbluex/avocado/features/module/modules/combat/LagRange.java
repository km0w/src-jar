/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.CancellableEvent;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.PlayerTickEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.attack.LagManager;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020\u001fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010#\u001a\u00020\u001f\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b$\u0010!R\u0014\u0010&\u001a\u00020'8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010)\u00a8\u0006*"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/LagRange;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "tickIndex", "delayCounter", "", "hasTarget", "", "lastPosition", "Lnet/minecraft/util/Vec3;", "currentPosition", "isValidTarget", "entityPlayer", "Lnet/minecraft/entity/player/EntityPlayer;", "shouldResetOnPacket", "packet", "", "onTick", "", "getOnTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "onDisable", "tag", "", "getTag", "()Ljava/lang/String;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nLagRange.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LagRange.kt\nnet/ccbluex/avocado/features/module/modules/combat/LagRange\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,126:1\n774#2:127\n865#2,2:128\n22#3,7:130\n22#3,7:137\n*S KotlinDebug\n*F\n+ 1 LagRange.kt\nnet/ccbluex/avocado/features/module/modules/combat/LagRange\n*L\n67#1:127\n67#1:128,2\n59#1:130,7\n108#1:137,7\n*E\n"})
public final class LagRange
extends Module {
    @NotNull
    public static final LagRange INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final FloatValue range$delegate;
    private static int tickIndex;
    private static long delayCounter;
    private static boolean hasTarget;
    @Nullable
    private static Vec3 lastPosition;
    @Nullable
    private static Vec3 currentPosition;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onPacket;

    private LagRange() {
        super("LagRange", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final boolean isValidTarget(EntityPlayer entityPlayer) {
        block5: {
            block4: {
                if (Intrinsics.areEqual(entityPlayer, this.getMc().thePlayer) || Intrinsics.areEqual(entityPlayer, this.getMc().thePlayer.ridingEntity)) {
                    return false;
                }
                if (Intrinsics.areEqual(entityPlayer, this.getMc().getRenderViewEntity())) break block4;
                Entity entity = this.getMc().getRenderViewEntity();
                if (!Intrinsics.areEqual(entityPlayer, entity != null ? entity.ridingEntity : null)) break block5;
            }
            return false;
        }
        return entityPlayer.deathTime <= 0;
    }

    private final boolean shouldResetOnPacket(Object packet) {
        ItemStack item;
        Object object = packet;
        boolean bl = object instanceof C02PacketUseEntity ? true : (object instanceof C07PacketPlayerDigging ? ((C07PacketPlayerDigging)packet).getStatus() != C07PacketPlayerDigging.Action.RELEASE_USE_ITEM : (object instanceof C08PacketPlayerBlockPlacement ? (item = ((C08PacketPlayerBlockPlacement)packet).getStack()) == null || !(item.getItem() instanceof ItemSword) : false));
        return bl;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    public void onDisable() {
        LagManager.INSTANCE.setDelay(0);
        tickIndex = -1;
        delayCounter = 0L;
        hasTarget = false;
        lastPosition = null;
        currentPosition = null;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getDelay() + "ms";
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onTick$lambda$1(PlayerTickEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event2.getState().ordinal()]) {
            case 1: {
                LagManager.INSTANCE.setDelay(0);
                hasTarget = false;
                if (!LagRange.INSTANCE.getMc().thePlayer.isUsingItem() || LagRange.INSTANCE.getMc().thePlayer.isBlocking()) {
                    void $this$filterTo$iv$iv;
                    List list = LagRange.INSTANCE.getMc().theWorld.playerEntities;
                    Intrinsics.checkNotNullExpressionValue(list, "playerEntities");
                    Iterable $this$filter$iv = list;
                    boolean $i$f$filter = false;
                    Iterable iterable = $this$filter$iv;
                    Collection destination$iv$iv = new ArrayList();
                    boolean $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        EntityPlayer it = (EntityPlayer)element$iv$iv;
                        boolean bl = false;
                        Intrinsics.checkNotNull(it);
                        if (!INSTANCE.isValidTarget(it)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    List players = (List)destination$iv$iv;
                    if (players.isEmpty()) {
                        tickIndex = -1;
                        break;
                    }
                    double height = LagRange.INSTANCE.getMc().thePlayer.getEyeHeight();
                    Vec3 eyePosition = new Vec3(LagRange.INSTANCE.getMc().thePlayer.posX, LagRange.INSTANCE.getMc().thePlayer.posY + height, LagRange.INSTANCE.getMc().thePlayer.posZ);
                    for (EntityPlayer player : players) {
                        EntityPlayerSP entityPlayerSP = LagRange.INSTANCE.getMc().thePlayer;
                        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                        Entity entity = entityPlayerSP;
                        Intrinsics.checkNotNull(player);
                        double distance = PlayerExtensionKt.getDistanceToEntityBox(entity, player);
                        if (!(distance <= (double)INSTANCE.getRange())) continue;
                        if (tickIndex < 0) {
                            tickIndex = 0;
                            delayCounter += (long)INSTANCE.getDelay();
                            while (delayCounter > 0L) {
                                int n = tickIndex;
                                tickIndex = n + 1;
                                delayCounter -= (long)50;
                            }
                        }
                        LagManager.INSTANCE.setDelay(tickIndex);
                        hasTarget = true;
                        return Unit.INSTANCE;
                    }
                    break;
                }
                tickIndex = -1;
                break;
            }
            case 2: {
                Vec3 savedPosition = LagManager.INSTANCE.getLastPosition();
                Vec3 vec3 = currentPosition;
                if (vec3 == null) {
                    vec3 = savedPosition;
                }
                lastPosition = vec3;
                currentPosition = savedPosition;
                break;
            }
            case 3: {
                throw new NotImplementedError(null, 1, null);
            }
            case 4: {
                throw new NotImplementedError(null, 1, null);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$2(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (INSTANCE.shouldResetOnPacket(event2.getPacket())) {
            LagManager.INSTANCE.setDelay(0);
            tickIndex = -1;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(LagRange.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(LagRange.class, "range", "getRange()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new LagRange();
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 150, new IntRange(0, 1000), null, null, 24, null);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 10.0f, RangesKt.rangeTo(3.0f, 100.0f), null, null, 24, null);
        tickIndex = -1;
        object = INSTANCE;
        Function1<CancellableEvent, Unit> action$iv = LagRange::onTick$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PlayerTickEvent.class, new EventHook<PlayerTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = LagRange::onPacket$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PlayerTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EventState.values().length];
            try {
                nArray[EventState.PRE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EventState.POST.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EventState.SEND.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EventState.RECEIVE.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

