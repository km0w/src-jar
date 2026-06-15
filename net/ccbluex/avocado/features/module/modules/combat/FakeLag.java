/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import com.google.common.collect.Queues;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.GameLoopEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.Backtrack;
import net.ccbluex.avocado.features.module.modules.combat.ModelRenderData;
import net.ccbluex.avocado.features.module.modules.combat.PositionData;
import net.ccbluex.avocado.features.module.modules.combat.QueueData;
import net.ccbluex.avocado.features.module.modules.player.Blink;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.injection.implementations.IMixinEntity;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.client.PacketUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.network.status.server.S01PacketPong;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u00109\u001a\u00020:H\u0016J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0002J\u0012\u0010M\u001a\u00020:2\b\b\u0002\u0010N\u001a\u00020\u0015H\u0002J\u0012\u0010N\u001a\u00020:2\b\b\u0002\u0010O\u001a\u00020\u0015H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001b\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001e\u0010\u0017R\u001b\u0010 \u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0017R\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b&\u0010'R\u001b\u0010)\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b*\u0010\u0017R4\u0010,\u001a&\u0012\f\u0012\n /*\u0004\u0018\u00010.0. /*\u0012\u0012\f\u0012\n /*\u0004\u0018\u00010.0.\u0018\u00010-0-X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00100R4\u00101\u001a&\u0012\f\u0012\n /*\u0004\u0018\u00010202 /*\u0012\u0012\f\u0012\n /*\u0004\u0018\u00010202\u0018\u00010-0-X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00100R\u000e\u00103\u001a\u000204X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010;\u001a\u00020:\u00a2\u0006\n\n\u0002\u0010>\u001a\u0004\b<\u0010=R\u0013\u0010?\u001a\u00020:\u00a2\u0006\n\n\u0002\u0010>\u001a\u0004\b@\u0010=R\u0013\u0010E\u001a\u00020:\u00a2\u0006\n\n\u0002\u0010>\u001a\u0004\bF\u0010=R\u0013\u0010G\u001a\u00020:\u00a2\u0006\n\n\u0002\u0010>\u001a\u0004\bH\u0010=R\u0014\u0010I\u001a\u00020J8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bK\u0010L\u00a8\u0006P"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/FakeLag;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "recoilTime", "getRecoilTime", "recoilTime$delegate", "allowedDistToEnemy", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "getAllowedDistToEnemy", "()Lkotlin/ranges/ClosedFloatingPointRange;", "allowedDistToEnemy$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "blinkOnAction", "", "getBlinkOnAction", "()Z", "blinkOnAction$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "pauseOnNoMove", "getPauseOnNoMove", "pauseOnNoMove$delegate", "pauseOnChest", "getPauseOnChest", "pauseOnChest$delegate", "line", "getLine", "line$delegate", "Lnet/ccbluex/avocado/config/Value;", "lineColor", "Ljava/awt/Color;", "getLineColor", "()Ljava/awt/Color;", "lineColor$delegate", "renderModel", "getRenderModel", "renderModel$delegate", "packetQueue", "Ljava/util/ArrayDeque;", "Lnet/ccbluex/avocado/features/module/modules/combat/QueueData;", "kotlin.jvm.PlatformType", "Ljava/util/ArrayDeque;", "positions", "Lnet/ccbluex/avocado/features/module/modules/combat/PositionData;", "resetTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "wasNearEnemy", "ignoreWholeTick", "renderData", "Lnet/ccbluex/avocado/features/module/modules/combat/ModelRenderData;", "onDisable", "", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onWorld", "getOnWorld", "getTruePositionEyes", "Lnet/minecraft/util/Vec3;", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "onGameLoop", "getOnGameLoop", "onRender3D", "getOnRender3D", "tag", "", "getTag", "()Ljava/lang/String;", "blink", "handlePackets", "clear", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFakeLag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FakeLag.kt\nnet/ccbluex/avocado/features/module/modules/combat/FakeLag\n+ 2 CollectionExtension.kt\nnet/ccbluex/avocado/utils/kotlin/CollectionExtensionKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,328:1\n3#2,15:329\n3#2,15:344\n1863#3,2:359\n22#4,7:361\n22#4,7:368\n22#4,7:375\n22#4,7:382\n*S KotlinDebug\n*F\n+ 1 FakeLag.kt\nnet/ccbluex/avocado/features/module/modules/combat/FakeLag\n*L\n298#1:329,15\n307#1:344,15\n191#1:359,2\n73#1:361,7\n169#1:368,7\n179#1:375,7\n219#1:382,7\n*E\n"})
public final class FakeLag
extends Module {
    @NotNull
    public static final FakeLag INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final IntValue recoilTime$delegate;
    @NotNull
    private static final FloatRangeValue allowedDistToEnemy$delegate;
    @NotNull
    private static final BoolValue blinkOnAction$delegate;
    @NotNull
    private static final BoolValue pauseOnNoMove$delegate;
    @NotNull
    private static final BoolValue pauseOnChest$delegate;
    @NotNull
    private static final Value line$delegate;
    @NotNull
    private static final Value lineColor$delegate;
    @NotNull
    private static final Value renderModel$delegate;
    private static final ArrayDeque<QueueData> packetQueue;
    private static final ArrayDeque<PositionData> positions;
    @NotNull
    private static final MSTimer resetTimer;
    private static boolean wasNearEnemy;
    private static boolean ignoreWholeTick;
    @NotNull
    private static ModelRenderData renderData;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onWorld;
    @NotNull
    private static final Unit onGameLoop;
    @NotNull
    private static final Unit onRender3D;

    private FakeLag() {
        super("FakeLag", Category.COMBAT, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    private final int getRecoilTime() {
        return ((Number)recoilTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final ClosedFloatingPointRange<Float> getAllowedDistToEnemy() {
        return (ClosedFloatingPointRange)allowedDistToEnemy$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final boolean getBlinkOnAction() {
        return (Boolean)blinkOnAction$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getPauseOnNoMove() {
        return (Boolean)pauseOnNoMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getPauseOnChest() {
        return (Boolean)pauseOnChest$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getLine() {
        return (Boolean)line$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    private final Color getLineColor() {
        return (Color)lineColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7]);
    }

    private final boolean getRenderModel() {
        return (Boolean)renderModel$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8]);
    }

    @Override
    public void onDisable() {
        if (this.getMc().thePlayer == null) {
            return;
        }
        FakeLag.blink$default(this, false, 1, null);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    private final Vec3 getTruePositionEyes(EntityPlayer player) {
        IMixinEntity mixinPlayer;
        IMixinEntity iMixinEntity = mixinPlayer = player instanceof IMixinEntity ? (IMixinEntity)player : null;
        Intrinsics.checkNotNull(iMixinEntity);
        return new Vec3(iMixinEntity.getTrueX(), mixinPlayer.getTrueY() + (double)player.getEyeHeight(), mixinPlayer.getTrueZ());
    }

    @NotNull
    public final Unit getOnGameLoop() {
        return onGameLoop;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(packetQueue.size());
    }

    private final void blink(boolean handlePackets) {
        this.getMc().addScheduledTask(() -> FakeLag.blink$lambda$9(handlePackets));
    }

    static /* synthetic */ void blink$default(FakeLag fakeLag, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = true;
        }
        fakeLag.blink(bl);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void handlePackets(boolean clear) {
        Object object;
        Object next$iv;
        Iterator iterator$iv;
        int i$iv;
        boolean $i$f$removeEach;
        int max$iv;
        Collection $this$removeEach_u24default$iv;
        ArrayDeque<QueueData> arrayDeque = packetQueue;
        Intrinsics.checkNotNullExpressionValue(arrayDeque, "packetQueue");
        ArrayDeque<Object> arrayDeque2 = arrayDeque;
        synchronized (arrayDeque2) {
            boolean $i$a$-synchronized-FakeLag$handlePackets$32 = false;
            ArrayDeque<QueueData> arrayDeque3 = packetQueue;
            Intrinsics.checkNotNullExpressionValue(arrayDeque3, "packetQueue");
            $this$removeEach_u24default$iv = arrayDeque3;
            max$iv = $this$removeEach_u24default$iv.size();
            $i$f$removeEach = false;
            i$iv = 0;
            iterator$iv = $this$removeEach_u24default$iv.iterator();
            while (iterator$iv.hasNext() && i$iv <= max$iv) {
                boolean bl;
                next$iv = iterator$iv.next();
                object = (QueueData)next$iv;
                boolean bl2 = false;
                Packet<?> packet = ((QueueData)object).component1();
                long timestamp = ((QueueData)object).component2();
                if (timestamp <= System.currentTimeMillis() - (long)INSTANCE.getDelay() || clear) {
                    PacketUtils.sendPacket(packet, false);
                    bl = true;
                } else {
                    bl = false;
                }
                if (!bl) continue;
                iterator$iv.remove();
                ++i$iv;
            }
            Unit $i$a$-synchronized-FakeLag$handlePackets$32 = Unit.INSTANCE;
        }
        ArrayDeque<PositionData> arrayDeque4 = positions;
        Intrinsics.checkNotNullExpressionValue(arrayDeque4, "positions");
        arrayDeque2 = arrayDeque4;
        synchronized (arrayDeque2) {
            boolean bl = false;
            ArrayDeque<PositionData> arrayDeque5 = positions;
            Intrinsics.checkNotNullExpressionValue(arrayDeque5, "positions");
            $this$removeEach_u24default$iv = arrayDeque5;
            max$iv = $this$removeEach_u24default$iv.size();
            $i$f$removeEach = false;
            i$iv = 0;
            iterator$iv = $this$removeEach_u24default$iv.iterator();
            while (iterator$iv.hasNext() && i$iv <= max$iv) {
                next$iv = iterator$iv.next();
                object = (PositionData)next$iv;
                boolean bl3 = false;
                long timestamp = ((PositionData)object).component2();
                if (!(timestamp <= System.currentTimeMillis() - (long)INSTANCE.getDelay() || clear)) continue;
                iterator$iv.remove();
                ++i$iv;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    static /* synthetic */ void handlePackets$default(FakeLag fakeLag, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        fakeLag.handlePackets(bl);
    }

    private static final boolean lineColor_delegate$lambda$0() {
        return INSTANCE.getLine();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onPacket$lambda$3(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = FakeLag.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Packet<?> packet = event2.getPacket();
        if (!INSTANCE.handleEvents() || player.isDead || event2.isCancelled() || (double)((Number)INSTANCE.getAllowedDistToEnemy().getEndInclusive()).floatValue() > 0.0 && wasNearEnemy || ignoreWholeTick) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getPauseOnNoMove() && !PlayerExtensionKt.isMoving(player)) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (player.getHealth() < player.getMaxHealth() && player.hurtTime != 0) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (Scaffold.INSTANCE.handleEvents() && Scaffold.INSTANCE.getPlaceRotation() != null) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (INSTANCE.getBlinkOnAction() && packet instanceof C02PacketUseEntity) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (INSTANCE.getPauseOnChest() && FakeLag.INSTANCE.getMc().currentScreen instanceof GuiContainer) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        Packet<?> packet2 = packet;
        if (packet2 instanceof C00Handshake || packet2 instanceof C00PacketServerQuery || packet2 instanceof C01PacketPing || packet2 instanceof C01PacketChatMessage || packet2 instanceof S01PacketPong) {
            return Unit.INSTANCE;
        }
        if (packet2 instanceof C0EPacketClickWindow || packet2 instanceof C0DPacketCloseWindow) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (packet2 instanceof S08PacketPlayerPosLook || packet2 instanceof C08PacketPlayerBlockPlacement || packet2 instanceof C07PacketPlayerDigging || packet2 instanceof C12PacketUpdateSign || packet2 instanceof C19PacketResourcePackStatus) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (packet2 instanceof S12PacketEntityVelocity) {
            if (player.getEntityId() == ((S12PacketEntityVelocity)packet).entityID) {
                FakeLag.blink$default(INSTANCE, false, 1, null);
                return Unit.INSTANCE;
            }
        } else if (!(!(packet2 instanceof S27PacketExplosion) || ((S27PacketExplosion)packet).field_149153_g == 0.0f && ((S27PacketExplosion)packet).field_149152_f == 0.0f && ((S27PacketExplosion)packet).field_149159_h == 0.0f)) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (!resetTimer.hasTimePassed(INSTANCE.getRecoilTime())) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getMc().isSingleplayer() || INSTANCE.getMc().getCurrentServerData() == null) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (event2.getEventType() == EventState.SEND) {
            Collection collection;
            ArrayDeque<Object> arrayDeque;
            event2.cancelEvent();
            if (packet instanceof C03PacketPlayer && ((C03PacketPlayer)packet).isMoving()) {
                ArrayDeque<PositionData> arrayDeque2 = positions;
                Intrinsics.checkNotNullExpressionValue(arrayDeque2, "positions");
                arrayDeque = arrayDeque2;
                synchronized (arrayDeque) {
                    boolean $i$a$-synchronized-FakeLag$onPacket$1$32 = false;
                    ArrayDeque<PositionData> arrayDeque3 = positions;
                    Intrinsics.checkNotNullExpressionValue(arrayDeque3, "positions");
                    collection = arrayDeque3;
                    collection.add(new PositionData(PacketUtilsKt.getPos((C03PacketPlayer)packet), System.currentTimeMillis(), player.renderYawOffset, RotationUtils.INSTANCE.getServerRotation()));
                    Unit $i$a$-synchronized-FakeLag$onPacket$1$32 = Unit.INSTANCE;
                }
            }
            ArrayDeque<QueueData> arrayDeque4 = packetQueue;
            Intrinsics.checkNotNullExpressionValue(arrayDeque4, "packetQueue");
            arrayDeque = arrayDeque4;
            synchronized (arrayDeque) {
                boolean bl = false;
                ArrayDeque<QueueData> arrayDeque5 = packetQueue;
                Intrinsics.checkNotNullExpressionValue(arrayDeque5, "packetQueue");
                collection = arrayDeque5;
                collection.add(new QueueData(packet, System.currentTimeMillis()));
                Unit unit = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$4(WorldEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getWorldClient() == null) {
            INSTANCE.blink(false);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onGameLoop$lambda$6(GameLoopEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = FakeLag.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = FakeLag.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        if (((Number)INSTANCE.getAllowedDistToEnemy().getEndInclusive()).floatValue() > 0.0f) {
            Vec3 playerPos = PlayerExtensionKt.getCurrPos(player);
            ArrayDeque<PositionData> arrayDeque = positions;
            Intrinsics.checkNotNullExpressionValue(arrayDeque, "positions");
            Object object = (PositionData)CollectionsKt.firstOrNull((Iterable)arrayDeque);
            if (object == null || (object = ((PositionData)object).getPos()) == null) {
                object = playerPos;
            }
            Object serverPos = object;
            AxisAlignedBB playerBox = MathExtensionsKt.offset(PlayerExtensionKt.getHitBox(player), MathExtensionsKt.minus((Vec3)serverPos, playerPos));
            wasNearEnemy = false;
            List list = world.playerEntities;
            Intrinsics.checkNotNullExpressionValue(list, "playerEntities");
            Iterable $this$forEach$iv = list;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                IMixinEntity entityMixin;
                EntityPlayer otherPlayer = (EntityPlayer)element$iv;
                boolean bl = false;
                if (Intrinsics.areEqual(otherPlayer, player) || (entityMixin = otherPlayer instanceof IMixinEntity ? (IMixinEntity)otherPlayer : null) == null) continue;
                Vec3 eyes = INSTANCE.getTruePositionEyes(otherPlayer);
                ClosedRange closedRange = INSTANCE.getAllowedDistToEnemy();
                Intrinsics.checkNotNull(playerBox);
                if (!RangesKt.floatRangeContains((ClosedRange<Float>)closedRange, eyes.distanceTo(PlayerExtensionKt.getNearestPointBB(eyes, playerBox)))) continue;
                FakeLag.blink$default(INSTANCE, false, 1, null);
                wasNearEnemy = true;
                return Unit.INSTANCE;
            }
        }
        if (Blink.INSTANCE.blinkingSend() || player.isDead || player.isUsingItem()) {
            FakeLag.blink$default(INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (!resetTimer.hasTimePassed(INSTANCE.getRecoilTime())) {
            return Unit.INSTANCE;
        }
        FakeLag.handlePackets$default(INSTANCE, false, 1, null);
        ignoreWholeTick = false;
        return Unit.INSTANCE;
    }

    private static final Boolean onRender3D$lambda$8$lambda$7(RenderManager $manager, EntityPlayerSP $player, Vec3 $pos, Render3DEvent $event, Rotation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $manager.doRenderEntity($player, $pos.xCoord, $pos.yCoord, $pos.zCoord, it.getYaw(), $event.getPartialTicks(), true);
    }

    private static final Unit onRender3D$lambda$8(Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = FakeLag.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Blink.INSTANCE.blinkingSend() || positions.isEmpty()) {
            renderData.reset(player);
            return Unit.INSTANCE;
        }
        ArrayDeque<PositionData> arrayDeque = positions;
        Intrinsics.checkNotNullExpressionValue(arrayDeque, "positions");
        renderData.update(arrayDeque);
        if (INSTANCE.getLine()) {
            GL11.glPushMatrix();
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);
            GL11.glEnable(3042);
            GL11.glDisable(2929);
            FakeLag.INSTANCE.getMc().entityRenderer.disableLightmap();
            GL11.glBegin(3);
            RenderUtils.INSTANCE.glColor(INSTANCE.getLineColor());
            double renderPosX = FakeLag.INSTANCE.getMc().getRenderManager().viewerPosX;
            double renderPosY = FakeLag.INSTANCE.getMc().getRenderManager().viewerPosY;
            double renderPosZ = FakeLag.INSTANCE.getMc().getRenderManager().viewerPosZ;
            Iterator<PositionData> iterator2 = positions.iterator();
            Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
            Iterator<PositionData> iterator3 = iterator2;
            while (iterator3.hasNext()) {
                Vec3 pos = iterator3.next().component1();
                GL11.glVertex3d(pos.xCoord - renderPosX, pos.yCoord - renderPosY, pos.zCoord - renderPosZ);
            }
            GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
            GL11.glEnd();
            GL11.glEnable(2929);
            GL11.glDisable(2848);
            GL11.glDisable(3042);
            GL11.glEnable(3553);
            GL11.glPopMatrix();
        }
        if (FakeLag.INSTANCE.getMc().gameSettings.thirdPersonView == 0 || !INSTANCE.getRenderModel()) {
            return Unit.INSTANCE;
        }
        RenderManager manager = INSTANCE.getMc().getRenderManager();
        GL11.glPushMatrix();
        GL11.glPushAttrib(1048575);
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        RenderUtils.INSTANCE.glColor(color);
        ArrayDeque<PositionData> arrayDeque2 = positions;
        Intrinsics.checkNotNullExpressionValue(arrayDeque2, "positions");
        Object t = CollectionsKt.first((Iterable)arrayDeque2);
        ArrayDeque<PositionData> arrayDeque3 = positions;
        Intrinsics.checkNotNullExpressionValue(arrayDeque3, "positions");
        Pair pair = TuplesKt.to(t, CollectionsKt.elementAt((Iterable)arrayDeque3, Math.min(1, positions.size() - 1)));
        PositionData old = (PositionData)pair.component1();
        PositionData positionData = (PositionData)pair.component2();
        Vec3 vec3 = renderData.getPos();
        Intrinsics.checkNotNull(manager);
        Vec3 pos = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(manager));
        Backtrack.INSTANCE.runWithModifiedRotation(player, renderData.getRotation(), TuplesKt.to(Float.valueOf(old.getBody()), Float.valueOf(positionData.getBody())), arg_0 -> FakeLag.onRender3D$lambda$8$lambda$7(manager, player, pos, event2, arg_0));
        GL11.glPopAttrib();
        GL11.glPopMatrix();
        return Unit.INSTANCE;
    }

    private static final void blink$lambda$9(boolean $handlePackets) {
        if ($handlePackets) {
            resetTimer.reset();
        }
        INSTANCE.handlePackets(true);
        ignoreWholeTick = true;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FakeLag.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(FakeLag.class, "recoilTime", "getRecoilTime()I", 0)), Reflection.property1(new PropertyReference1Impl(FakeLag.class, "allowedDistToEnemy", "getAllowedDistToEnemy()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(FakeLag.class, "blinkOnAction", "getBlinkOnAction()Z", 0)), Reflection.property1(new PropertyReference1Impl(FakeLag.class, "pauseOnNoMove", "getPauseOnNoMove()Z", 0)), Reflection.property1(new PropertyReference1Impl(FakeLag.class, "pauseOnChest", "getPauseOnChest()Z", 0)), Reflection.property1(new PropertyReference1Impl(FakeLag.class, "line", "getLine()Z", 0)), Reflection.property1(new PropertyReference1Impl(FakeLag.class, "lineColor", "getLineColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(FakeLag.class, "renderModel", "getRenderModel()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FakeLag();
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 550, new IntRange(0, 1000), null, null, 24, null);
        recoilTime$delegate = Configurable.int$default(INSTANCE, "RecoilTime", 750, new IntRange(0, 2000), null, null, 24, null);
        allowedDistToEnemy$delegate = Configurable.floatRange$default(INSTANCE, "MinAllowedDistToEnemy", RangesKt.rangeTo(1.5f, 3.5f), RangesKt.rangeTo(0.0f, 6.0f), null, null, 24, null);
        blinkOnAction$delegate = Configurable.boolean$default(INSTANCE, "BlinkOnAction", true, null, 4, null);
        pauseOnNoMove$delegate = Configurable.boolean$default(INSTANCE, "PauseOnNoMove", true, null, 4, null);
        pauseOnChest$delegate = Configurable.boolean$default(INSTANCE, "PauseOnChest", false, null, 4, null);
        line$delegate = Configurable.boolean$default(INSTANCE, "Line", true, null, 4, null).subjective();
        Configurable configurable = INSTANCE;
        Color color = Color.GREEN;
        Intrinsics.checkNotNullExpressionValue(color, "GREEN");
        lineColor$delegate = Configurable.color$default(configurable, "LineColor", color, false, FakeLag::lineColor_delegate$lambda$0, 4, null).subjective();
        renderModel$delegate = Configurable.boolean$default(INSTANCE, "RenderModel", false, null, 4, null).subjective();
        packetQueue = Queues.newArrayDeque();
        positions = Queues.newArrayDeque();
        resetTimer = new MSTimer();
        renderData = new ModelRenderData(MathExtensionsKt.getVec3_ZERO(), Rotation.Companion.getZERO());
        object = INSTANCE;
        Function1<Event, Unit> action$iv = FakeLag::onPacket$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FakeLag::onWorld$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FakeLag::onGameLoop$lambda$6;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameLoopEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameLoop = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = FakeLag::onRender3D$lambda$8;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

