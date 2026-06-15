/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.DelayedPacketProcessEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.GameLoopEvent;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.PlayerTickEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.event.async.GeneralKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.AvocadoKillAura;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.features.module.modules.combat.TickBase$getNearestEntityInRange$;
import net.ccbluex.avocado.features.module.modules.player.Blink;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001_B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u000bH\u0016J\n\u0010]\u001a\u0004\u0018\u00010^H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b#\u0010\u0016R!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u001b\u0010+\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u000f\u001a\u0004\b,\u0010\rR\u001b\u0010.\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b/\u0010\u0016R\u001b\u00101\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\u000f\u001a\u0004\b2\u0010\rR\u001b\u00104\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u00107\u001a\u0004\b5\u0010\rR\u001b\u00108\u001a\u0002098BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u00107\u001a\u0004\b:\u0010;R\u000e\u0010=\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020B0AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010C\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\r\"\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bH\u0010\u0007R\u0013\u0010L\u001a\u00020J\u00a2\u0006\n\n\u0002\u0010O\u001a\u0004\bM\u0010NR\u000e\u0010P\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010Q\u001a\u00020J\u00a2\u0006\n\n\u0002\u0010O\u001a\u0004\bR\u0010NR\u0013\u0010S\u001a\u00020J\u00a2\u0006\n\n\u0002\u0010O\u001a\u0004\bT\u0010NR\u0013\u0010U\u001a\u00020J\u00a2\u0006\n\n\u0002\u0010O\u001a\u0004\bV\u0010NR\u0013\u0010W\u001a\u00020J\u00a2\u0006\n\n\u0002\u0010O\u001a\u0004\bX\u0010NR\u0013\u0010Y\u001a\u00020J\u00a2\u0006\n\n\u0002\u0010O\u001a\u0004\bZ\u0010NR\u0013\u0010[\u001a\u00020J\u00a2\u0006\n\n\u0002\u0010O\u001a\u0004\b\\\u0010N\u00a8\u0006`"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/TickBase;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "onlyOnKillAura", "", "getOnlyOnKillAura", "()Z", "onlyOnKillAura$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onlyAvocadoKillAura", "getOnlyAvocadoKillAura", "onlyAvocadoKillAura$delegate", "change", "", "getChange", "()I", "change$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "balanceMaxValue", "getBalanceMaxValue", "balanceMaxValue$delegate", "balanceRecoveryIncrement", "", "getBalanceRecoveryIncrement", "()F", "balanceRecoveryIncrement$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "maxTicksAtATime", "getMaxTicksAtATime", "maxTicksAtATime$delegate", "rangeToAttack", "Lkotlin/ranges/ClosedFloatingPointRange;", "getRangeToAttack", "()Lkotlin/ranges/ClosedFloatingPointRange;", "rangeToAttack$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "forceGround", "getForceGround", "forceGround$delegate", "pauseAfterTick", "getPauseAfterTick", "pauseAfterTick$delegate", "pauseOnFlag", "getPauseOnFlag", "pauseOnFlag$delegate", "line", "getLine", "line$delegate", "Lnet/ccbluex/avocado/config/Value;", "lineColor", "Ljava/awt/Color;", "getLineColor", "()Ljava/awt/Color;", "lineColor$delegate", "ticksToSkip", "tickBalance", "reachedTheLimit", "tickBuffer", "", "Lnet/ccbluex/avocado/features/module/modules/combat/TickBase$TickData;", "duringTickModification", "getDuringTickModification", "setDuringTickModification", "(Z)V", "tag", "getTag", "onToggle", "", "state", "onPreTick", "getOnPreTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "modificationFlag", "onGameLoop", "getOnGameLoop", "onGameTick", "getOnGameTick", "onMove", "getOnMove", "onDelayedPacketProcess", "getOnDelayedPacketProcess", "onRender3D", "getOnRender3D", "onPacket", "getOnPacket", "getNearestEntityInRange", "Lnet/minecraft/entity/EntityLivingBase;", "TickData", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTickBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickBase.kt\nnet/ccbluex/avocado/features/module/modules/combat/TickBase\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,255:1\n477#2:256\n1843#2,14:257\n22#3,7:271\n22#3,7:278\n30#3,6:285\n27#3,2:291\n22#3,7:293\n22#3,7:300\n22#3,7:307\n22#3,7:314\n*S KotlinDebug\n*F\n+ 1 TickBase.kt\nnet/ccbluex/avocado/features/module/modules/combat/TickBase\n*L\n252#1:256\n253#1:257,14\n59#1:271,7\n72#1:278,7\n79#1:285,6\n79#1:291,2\n147#1:293,7\n190#1:300,7\n196#1:307,7\n232#1:314,7\n*E\n"})
public final class TickBase
extends Module {
    @NotNull
    public static final TickBase INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue onlyOnKillAura$delegate;
    @NotNull
    private static final BoolValue onlyAvocadoKillAura$delegate;
    @NotNull
    private static final IntValue change$delegate;
    @NotNull
    private static final IntValue balanceMaxValue$delegate;
    @NotNull
    private static final FloatValue balanceRecoveryIncrement$delegate;
    @NotNull
    private static final IntValue maxTicksAtATime$delegate;
    @NotNull
    private static final FloatRangeValue rangeToAttack$delegate;
    @NotNull
    private static final BoolValue forceGround$delegate;
    @NotNull
    private static final IntValue pauseAfterTick$delegate;
    @NotNull
    private static final BoolValue pauseOnFlag$delegate;
    @NotNull
    private static final Value line$delegate;
    @NotNull
    private static final Value lineColor$delegate;
    private static int ticksToSkip;
    private static float tickBalance;
    private static boolean reachedTheLimit;
    @NotNull
    private static final List<TickData> tickBuffer;
    private static boolean duringTickModification;
    @NotNull
    private static final Unit onPreTick;
    private static boolean modificationFlag;
    @NotNull
    private static final Unit onGameLoop;
    @NotNull
    private static final Unit onGameTick;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onDelayedPacketProcess;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onPacket;

    private TickBase() {
        super("TickBase", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getOnlyOnKillAura() {
        return (Boolean)onlyOnKillAura$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getOnlyAvocadoKillAura() {
        return (Boolean)onlyAvocadoKillAura$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final int getChange() {
        return ((Number)change$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final int getBalanceMaxValue() {
        return ((Number)balanceMaxValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final float getBalanceRecoveryIncrement() {
        return ((Number)balanceRecoveryIncrement$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final int getMaxTicksAtATime() {
        return ((Number)maxTicksAtATime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final ClosedFloatingPointRange<Float> getRangeToAttack() {
        return (ClosedFloatingPointRange)rangeToAttack$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7]);
    }

    private final boolean getForceGround() {
        return (Boolean)forceGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final int getPauseAfterTick() {
        return ((Number)pauseAfterTick$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).intValue();
    }

    private final boolean getPauseOnFlag() {
        return (Boolean)pauseOnFlag$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getLine() {
        return (Boolean)line$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    private final Color getLineColor() {
        return (Color)lineColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12]);
    }

    public final boolean getDuringTickModification() {
        return duringTickModification;
    }

    public final void setDuringTickModification(boolean bl) {
        duringTickModification = bl;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    @Override
    public void onToggle(boolean state) {
        duringTickModification = false;
    }

    @NotNull
    public final Unit getOnPreTick() {
        return onPreTick;
    }

    @NotNull
    public final Unit getOnGameLoop() {
        return onGameLoop;
    }

    @NotNull
    public final Unit getOnGameTick() {
        return onGameTick;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getOnDelayedPacketProcess() {
        return onDelayedPacketProcess;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final EntityLivingBase getNearestEntityInRange() {
        EntityLivingBase entityLivingBase;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP player = entityPlayerSP;
        List list = this.getMc().theWorld.loadedEntityList;
        if (list == null) {
            return null;
        }
        List entities = list;
        Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(entities);
        boolean $i$f$filterIsInstance = false;
        Sequence sequence2 = SequencesKt.filter($this$filterIsInstance$iv, getNearestEntityInRange$$inlined$filterIsInstance$1.INSTANCE);
        Intrinsics.checkNotNull(sequence2, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Sequence<EntityLivingBase> $this$minByOrNull$iv = SequencesKt.filter(sequence2, TickBase::getNearestEntityInRange$lambda$16);
        boolean $i$f$minByOrNull = false;
        Iterator<EntityLivingBase> iterator$iv = $this$minByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            entityLivingBase = null;
        } else {
            EntityLivingBase minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                entityLivingBase = minElem$iv;
            } else {
                EntityLivingBase it = minElem$iv;
                boolean bl = false;
                float minValue$iv = player.getDistanceToEntity(it);
                do {
                    EntityLivingBase e$iv;
                    EntityLivingBase it2 = e$iv = iterator$iv.next();
                    $i$a$-minByOrNull-TickBase$getNearestEntityInRange$2 = false;
                    float v$iv = player.getDistanceToEntity(it2);
                    if (Float.compare(minValue$iv, v$iv) <= 0) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                entityLivingBase = minElem$iv;
            }
        }
        return entityLivingBase;
    }

    private static final boolean lineColor_delegate$lambda$0() {
        return INSTANCE.getLine();
    }

    private static final Unit onPreTick$lambda$1(PlayerTickEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = TickBase.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.ridingEntity != null || Blink.INSTANCE.handleEvents()) {
            return Unit.INSTANCE;
        }
        if (event2.getState() == EventState.PRE) {
            int n = ticksToSkip;
            ticksToSkip = n + -1;
            if (n > 0) {
                event2.cancelEvent();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onGameLoop$lambda$2(GameLoopEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (modificationFlag) {
            modificationFlag = false;
            duringTickModification = false;
        }
        return Unit.INSTANCE;
    }

    private static final void onGameTick$lambda$9$tick(int skipTicks, EntityPlayerSP player) {
        int n = 0;
        while (n < skipTicks) {
            int it = n++;
            boolean bl = false;
            player.onUpdate();
            tickBalance -= 1.0f;
        }
    }

    private static final Unit onMove$lambda$11(MoveEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = TickBase.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.ridingEntity != null || Blink.INSTANCE.handleEvents()) {
            return Unit.INSTANCE;
        }
        tickBuffer.clear();
        SimulatedPlayer simulatedPlayer = SimulatedPlayer.Companion.fromClientPlayer(RotationUtils.INSTANCE.getModifiedInput());
        Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
        simulatedPlayer.setRotationYaw(rotation != null ? rotation.getYaw() : player.rotationYaw);
        int effectiveBalanceMax = INSTANCE.getBalanceMaxValue();
        float effectiveRecovery = INSTANCE.getBalanceRecoveryIncrement();
        int effectiveMaxTicks = INSTANCE.getMaxTicksAtATime();
        if (tickBalance <= 0.0f) {
            reachedTheLimit = true;
        }
        if (tickBalance > (float)(effectiveBalanceMax / 2)) {
            reachedTheLimit = false;
        }
        if (tickBalance <= (float)effectiveBalanceMax) {
            tickBalance += effectiveRecovery;
        }
        if (reachedTheLimit) {
            return Unit.INSTANCE;
        }
        int n = Math.min((int)tickBalance, effectiveMaxTicks * (Intrinsics.areEqual(INSTANCE.getMode(), "Past") ? 2 : 1));
        int n2 = 0;
        while (n2 < n) {
            int it2 = n2++;
            boolean bl = false;
            simulatedPlayer.tick();
            ((Collection)tickBuffer).add(new TickData(simulatedPlayer.getPos(), simulatedPlayer.getFallDistance(), simulatedPlayer.getMotionX(), simulatedPlayer.getMotionY(), simulatedPlayer.getMotionZ(), simulatedPlayer.getOnGround(), simulatedPlayer.isCollidedHorizontally()));
        }
        return Unit.INSTANCE;
    }

    private static final Unit onDelayedPacketProcess$lambda$12(DelayedPacketProcessEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (duringTickModification) {
            it.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onRender3D$lambda$14(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!INSTANCE.getLine()) {
            return Unit.INSTANCE;
        }
        List<TickData> list = tickBuffer;
        synchronized (list) {
            boolean bl = false;
            GL11.glPushMatrix();
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);
            GL11.glEnable(3042);
            GL11.glDisable(2929);
            TickBase.INSTANCE.getMc().entityRenderer.disableLightmap();
            GL11.glBegin(3);
            RenderUtils.INSTANCE.glColor(INSTANCE.getLineColor());
            double renderPosX = TickBase.INSTANCE.getMc().getRenderManager().viewerPosX;
            double renderPosY = TickBase.INSTANCE.getMc().getRenderManager().viewerPosY;
            double renderPosZ = TickBase.INSTANCE.getMc().getRenderManager().viewerPosZ;
            for (TickData tick : tickBuffer) {
                GL11.glVertex3d(tick.getPosition().xCoord - renderPosX, tick.getPosition().yCoord - renderPosY, tick.getPosition().zCoord - renderPosZ);
            }
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glEnd();
            GL11.glEnable(2929);
            GL11.glDisable(2848);
            GL11.glDisable(3042);
            GL11.glEnable(3553);
            GL11.glPopMatrix();
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$15(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getPacket() instanceof S08PacketPlayerPosLook && INSTANCE.getPauseOnFlag()) {
            tickBalance = 0.0f;
        }
        return Unit.INSTANCE;
    }

    private static final boolean getNearestEntityInRange$lambda$16(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return EntityUtils.INSTANCE.isSelected(it, true);
    }

    public static final /* synthetic */ ClosedFloatingPointRange access$getRangeToAttack(TickBase $this) {
        return $this.getRangeToAttack();
    }

    public static final /* synthetic */ boolean access$getForceGround(TickBase $this) {
        return $this.getForceGround();
    }

    public static final /* synthetic */ List access$getTickBuffer$p() {
        return tickBuffer;
    }

    public static final /* synthetic */ EntityLivingBase access$getNearestEntityInRange(TickBase $this) {
        return $this.getNearestEntityInRange();
    }

    public static final /* synthetic */ int access$getMaxTicksAtATime(TickBase $this) {
        return $this.getMaxTicksAtATime();
    }

    public static final /* synthetic */ boolean access$getOnlyOnKillAura(TickBase $this) {
        return $this.getOnlyOnKillAura();
    }

    public static final /* synthetic */ boolean access$getOnlyAvocadoKillAura(TickBase $this) {
        return $this.getOnlyAvocadoKillAura();
    }

    public static final /* synthetic */ int access$getChange(TickBase $this) {
        return $this.getChange();
    }

    public static final /* synthetic */ void access$setTicksToSkip$p(int n) {
        ticksToSkip = n;
    }

    public static final /* synthetic */ int access$getPauseAfterTick(TickBase $this) {
        return $this.getPauseAfterTick();
    }

    public static final /* synthetic */ String access$getMode(TickBase $this) {
        return $this.getMode();
    }

    public static final /* synthetic */ void access$onGameTick$lambda$9$tick(int skipTicks, EntityPlayerSP player) {
        TickBase.onGameTick$lambda$9$tick(skipTicks, player);
    }

    public static final /* synthetic */ void access$setModificationFlag$p(boolean bl) {
        modificationFlag = bl;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler$iv$iv;
        void dispatcher$iv;
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TickBase.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "onlyOnKillAura", "getOnlyOnKillAura()Z", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "onlyAvocadoKillAura", "getOnlyAvocadoKillAura()Z", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "change", "getChange()I", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "balanceMaxValue", "getBalanceMaxValue()I", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "balanceRecoveryIncrement", "getBalanceRecoveryIncrement()F", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "maxTicksAtATime", "getMaxTicksAtATime()I", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "rangeToAttack", "getRangeToAttack()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "forceGround", "getForceGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "pauseAfterTick", "getPauseAfterTick()I", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "pauseOnFlag", "getPauseOnFlag()Z", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "line", "getLine()Z", 0)), Reflection.property1(new PropertyReference1Impl(TickBase.class, "lineColor", "getLineColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new TickBase();
        object = new String[]{"Past", "Future"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Past", null, 8, null);
        onlyOnKillAura$delegate = Configurable.boolean$default(INSTANCE, "OnlyOnKillAura", true, null, 4, null);
        onlyAvocadoKillAura$delegate = Configurable.boolean$default(INSTANCE, "OnlyAvocadoKillAura", false, null, 4, null);
        change$delegate = Configurable.int$default(INSTANCE, "Changes", 100, new IntRange(0, 100), null, null, 24, null);
        balanceMaxValue$delegate = Configurable.int$default(INSTANCE, "BalanceMaxValue", 100, new IntRange(1, 1000), null, null, 24, null);
        balanceRecoveryIncrement$delegate = Configurable.float$default(INSTANCE, "BalanceRecoveryIncrement", 0.1f, RangesKt.rangeTo(0.01f, 10.0f), null, null, 24, null);
        maxTicksAtATime$delegate = Configurable.int$default(INSTANCE, "MaxTicksAtATime", 20, new IntRange(1, 100), null, null, 24, null);
        rangeToAttack$delegate = Configurable.floatRange$default(INSTANCE, "RangeToAttack", RangesKt.rangeTo(3.0f, 5.0f), RangesKt.rangeTo(0.0f, 10.0f), null, null, 24, null);
        forceGround$delegate = Configurable.boolean$default(INSTANCE, "ForceGround", false, null, 4, null);
        pauseAfterTick$delegate = Configurable.int$default(INSTANCE, "PauseAfterTick", 0, new IntRange(0, 100), null, null, 24, null);
        pauseOnFlag$delegate = Configurable.boolean$default(INSTANCE, "PauseOnFlag", true, null, 4, null);
        line$delegate = Configurable.boolean$default(INSTANCE, "Line", true, null, 4, null).subjective();
        Configurable configurable = INSTANCE;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        lineColor$delegate = Configurable.color$default(configurable, "LineColor", color, false, TickBase::lineColor_delegate$lambda$0, 4, null).subjective();
        tickBuffer = new ArrayList();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = TickBase::onPreTick$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PlayerTickEvent.class, new EventHook<PlayerTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPreTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TickBase::onGameLoop$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameLoopEvent.class, new EventHook<PlayerTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameLoop = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        CoroutineDispatcher always$iv2 = Dispatchers.getMain();
        byte priority$iv2 = 1;
        boolean always$iv3 = false;
        $i$f$handler = false;
        Listenable listenable = $this$handler_u24default$iv;
        Function1 action$iv$iv = new Function1<GameTickEvent, Unit>($this$handler_u24default$iv, (CoroutineDispatcher)dispatcher$iv, always$iv3){
            final /* synthetic */ Listenable $this_handler;
            final /* synthetic */ CoroutineDispatcher $dispatcher;
            final /* synthetic */ boolean $always;
            {
                this.$this_handler = $receiver;
                this.$dispatcher = $dispatcher;
                this.$always = $always;
            }

            /*
             * Ignored method signature, as it can't be verified against descriptor
             */
            public final void invoke(Event it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ExtensionsKt.launchSequence(this.$this_handler, this.$dispatcher, this.$always, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(it, null){
                    int label;
                    private /* synthetic */ Object L$0;
                    final /* synthetic */ Event $it;
                    int I$0;
                    {
                        this.$it = $it;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $completion) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure($completion);
                                $this$launchSequence = (CoroutineScope)this.L$0;
                                (Continuation)this;
                                (GameTickEvent)this.$it;
                                $i$a$-handler$default-TickBase$onGameTick$1 = false;
                                v0 = TickBase.INSTANCE.getMc().thePlayer;
                                if (v0 == null) ** GOTO lbl155
                                player = v0;
                                if (player.ridingEntity != null || Blink.INSTANCE.handleEvents() || TickBase.INSTANCE.getDuringTickModification() || !(((Collection)TickBase.access$getTickBuffer$p()).isEmpty() == false)) ** GOTO lbl155
                                v1 = TickBase.access$getNearestEntityInRange(TickBase.INSTANCE);
                                if (v1 == null) ** GOTO lbl155
                                nearbyEnemy = v1;
                                currentDistance = player.getPositionVector().distanceTo(nearbyEnemy.getPositionVector());
                                effectiveMaxTicks = TickBase.access$getMaxTicksAtATime(TickBase.INSTANCE);
                                $this$mapIndexedNotNull$iv = TickBase.access$getTickBuffer$p();
                                $i$f$mapIndexedNotNull = false;
                                var12_14 = $this$mapIndexedNotNull$iv;
                                destination$iv$iv = new ArrayList<E>();
                                $i$f$mapIndexedNotNullTo = false;
                                $this$forEachIndexed$iv$iv$iv = $this$mapIndexedNotNullTo$iv$iv;
                                $i$f$forEachIndexed = false;
                                index$iv$iv$iv = 0;
                                for (T item$iv$iv$iv : $this$forEachIndexed$iv$iv$iv) {
                                    if ((var20_45 = index$iv$iv$iv++) < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    var21_48 = item$iv$iv$iv;
                                    index$iv$iv = var20_45;
                                    $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv = false;
                                    var24_52 = (TickData)element$iv$iv;
                                    index = index$iv$iv;
                                    $i$a$-mapIndexedNotNull-TickBase$onGameTick$1$possibleTicks$1 = false;
                                    tickDistance = tick.getPosition().distanceTo(nearbyEnemy.getPositionVector());
                                    var29_56 = TuplesKt.to(Boxing.boxInt(index), tick);
                                    $i$a$-takeIf-TickBase$onGameTick$1$possibleTicks$1$1 = false;
                                    if ((tickDistance < currentDistance && RangesKt.floatRangeContains((ClosedRange<Float>)TickBase.access$getRangeToAttack(TickBase.INSTANCE), tickDistance) != false && tick.isCollidedHorizontally() == false && (TickBase.access$getForceGround(TickBase.INSTANCE) == false || tick.getOnGround() != false) ? var29_56 : null) == null) continue;
                                    it$iv$iv = it$iv$iv;
                                    $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv = false;
                                    destination$iv$iv.add(it$iv$iv);
                                }
                                possibleTicks = (List)destination$iv$iv;
                                $this$filter$iv = possibleTicks;
                                $i$f$filter = false;
                                destination$iv$iv = $this$filter$iv;
                                destination$iv$iv = new ArrayList<E>();
                                $i$f$filterTo = false;
                                for (T element$iv$iv : $this$filterTo$iv$iv) {
                                    var18_36 = (Pair)element$iv$iv;
                                    $i$a$-filter-TickBase$onGameTick$1$criticalTick$1 = false;
                                    tick = (TickData)var18_36.component2();
                                    if (!(tick.getFallDistance() > 0.0f)) continue;
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                $this$minByOrNull$iv = (List)destination$iv$iv;
                                $i$f$minByOrNull = false;
                                iterator$iv = $this$minByOrNull$iv.iterator();
                                if (!iterator$iv.hasNext()) {
                                    v2 = null;
                                } else {
                                    minElem$iv = iterator$iv.next();
                                    if (!iterator$iv.hasNext()) {
                                        v2 = minElem$iv;
                                    } else {
                                        $i$f$filterTo = (Pair)minElem$iv;
                                        $i$a$-minByOrNull-TickBase$onGameTick$1$criticalTick$2 = false;
                                        minValue$iv = index = ((Number)$i$f$filterTo.component1()).intValue();
                                        do {
                                            e$iv = iterator$iv.next();
                                            index = (Pair)e$iv;
                                            $i$a$-minByOrNull-TickBase$onGameTick$1$criticalTick$2 = false;
                                            index = ((Number)index.component1()).intValue();
                                            v$iv = index;
                                            if (minValue$iv <= v$iv) continue;
                                            minElem$iv = e$iv;
                                            minValue$iv = v$iv;
                                        } while (iterator$iv.hasNext());
                                        v2 = minElem$iv;
                                    }
                                }
                                if ((v3 = (criticalTick = (Pair)v2)) != null) ** GOTO lbl110
                                $this$minByOrNull$iv = possibleTicks;
                                $i$f$minByOrNull = false;
                                iterator$iv = $this$minByOrNull$iv.iterator();
                                if (!iterator$iv.hasNext()) {
                                    v4 = null;
                                } else {
                                    minElem$iv = iterator$iv.next();
                                    if (!iterator$iv.hasNext()) {
                                        v4 = minElem$iv;
                                    } else {
                                        v$iv = (Pair)minElem$iv;
                                        $i$a$-minByOrNull-TickBase$onGameTick$1$1 = false;
                                        minValue$iv = index = ((Number)v$iv.component1()).intValue();
                                        do {
                                            e$iv = iterator$iv.next();
                                            index = (Pair)e$iv;
                                            $i$a$-minByOrNull-TickBase$onGameTick$1$1 = false;
                                            index = ((Number)index.component1()).intValue();
                                            v$iv = index;
                                            if (minValue$iv <= v$iv) continue;
                                            minElem$iv = e$iv;
                                            minValue$iv = v$iv;
                                        } while (iterator$iv.hasNext());
                                        v4 = minElem$iv;
                                    }
                                }
                                if ((v3 = (Pair)v4) == null) ** GOTO lbl155
lbl110:
                                // 2 sources

                                if ((bestTick = ((Number)v3.component1()).intValue()) == 0) ** GOTO lbl155
                                killAuraCheck = TickBase.access$getOnlyOnKillAura(TickBase.INSTANCE) != false && (TickBase.INSTANCE.getState() == false || KillAura.INSTANCE.getTarget() == null);
                                v5 = avocadoKillAuraCheck = TickBase.access$getOnlyAvocadoKillAura(TickBase.INSTANCE) != false && (AvocadoKillAura.INSTANCE.getState() == false || AvocadoKillAura.INSTANCE.getTarget() == null);
                                v6 = TickBase.access$getOnlyOnKillAura(TickBase.INSTANCE) && TickBase.access$getOnlyAvocadoKillAura(TickBase.INSTANCE) ? killAuraCheck && avocadoKillAuraCheck : (shouldSkip = killAuraCheck != false || avocadoKillAuraCheck != false);
                                if (RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, 100, 1, null) <= TickBase.access$getChange(TickBase.INSTANCE) && !shouldSkip) ** GOTO lbl118
                                TickBase.access$setTicksToSkip$p(0);
                                ** GOTO lbl155
lbl118:
                                // 1 sources

                                TickBase.INSTANCE.setDuringTickModification(true);
                                skipTicks = RangesKt.coerceAtMost(bestTick + TickBase.access$getPauseAfterTick(TickBase.INSTANCE), effectiveMaxTicks + TickBase.access$getPauseAfterTick(TickBase.INSTANCE));
                                if (!Intrinsics.areEqual(TickBase.access$getMode(TickBase.INSTANCE), "Past")) break;
                                TickBase.access$setTicksToSkip$p(skipTicks);
                                this.L$0 = player;
                                this.I$0 = skipTicks;
                                this.label = 1;
                                v7 = GeneralKt.waitTicks(skipTicks, this);
                                if (v7 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl136
                            }
                            case 1: {
                                $i$a$-handler$default-TickBase$onGameTick$1 = false;
                                skipTicks = this.I$0;
                                player = (EntityPlayerSP)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v7 = $result;
lbl136:
                                // 2 sources

                                TickBase.access$onGameTick$lambda$9$tick(skipTicks, player);
                                TickBase.access$setModificationFlag$p(true);
                                ** GOTO lbl155
                            }
                        }
                        TickBase.access$onGameTick$lambda$9$tick(skipTicks, player);
                        TickBase.access$setTicksToSkip$p(skipTicks);
                        this.label = 2;
                        v8 = GeneralKt.waitTicks(skipTicks, this);
                        if (v8 == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl153
                        {
                            case 2: {
                                $i$a$-handler$default-TickBase$onGameTick$1 = false;
                                ResultKt.throwOnFailure($result);
                                v8 = $result;
lbl153:
                                // 2 sources

                                TickBase.access$setModificationFlag$p(true);
lbl155:
                                // 8 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        var var3_3 = new /* invalid duplicate definition of identical inner class */;
                        var3_3.L$0 = value;
                        return var3_3;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                });
            }
        };
        boolean $i$f$handler2 = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook((Listenable)$this$handler$iv$iv, always$iv3, priority$iv2, action$iv$iv));
        onGameTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TickBase::onMove$lambda$11;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TickBase::onDelayedPacketProcess$lambda$12;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(DelayedPacketProcessEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onDelayedPacketProcess = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TickBase::onRender3D$lambda$14;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TickBase::onPacket$lambda$15;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<MoveEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u000bH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u000bH\u00c6\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020&H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0018\u00a8\u0006'"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/TickBase$TickData;", "", "position", "Lnet/minecraft/util/Vec3;", "fallDistance", "", "motionX", "", "motionY", "motionZ", "onGround", "", "isCollidedHorizontally", "<init>", "(Lnet/minecraft/util/Vec3;FDDDZZ)V", "getPosition", "()Lnet/minecraft/util/Vec3;", "getFallDistance", "()F", "getMotionX", "()D", "getMotionY", "getMotionZ", "getOnGround", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "Avocado"})
    private static final class TickData {
        @NotNull
        private final Vec3 position;
        private final float fallDistance;
        private final double motionX;
        private final double motionY;
        private final double motionZ;
        private final boolean onGround;
        private final boolean isCollidedHorizontally;

        public TickData(@NotNull Vec3 position, float fallDistance, double motionX, double motionY, double motionZ, boolean onGround, boolean isCollidedHorizontally) {
            Intrinsics.checkNotNullParameter(position, "position");
            this.position = position;
            this.fallDistance = fallDistance;
            this.motionX = motionX;
            this.motionY = motionY;
            this.motionZ = motionZ;
            this.onGround = onGround;
            this.isCollidedHorizontally = isCollidedHorizontally;
        }

        @NotNull
        public final Vec3 getPosition() {
            return this.position;
        }

        public final float getFallDistance() {
            return this.fallDistance;
        }

        public final double getMotionX() {
            return this.motionX;
        }

        public final double getMotionY() {
            return this.motionY;
        }

        public final double getMotionZ() {
            return this.motionZ;
        }

        public final boolean getOnGround() {
            return this.onGround;
        }

        public final boolean isCollidedHorizontally() {
            return this.isCollidedHorizontally;
        }

        @NotNull
        public final Vec3 component1() {
            return this.position;
        }

        public final float component2() {
            return this.fallDistance;
        }

        public final double component3() {
            return this.motionX;
        }

        public final double component4() {
            return this.motionY;
        }

        public final double component5() {
            return this.motionZ;
        }

        public final boolean component6() {
            return this.onGround;
        }

        public final boolean component7() {
            return this.isCollidedHorizontally;
        }

        @NotNull
        public final TickData copy(@NotNull Vec3 position, float fallDistance, double motionX, double motionY, double motionZ, boolean onGround, boolean isCollidedHorizontally) {
            Intrinsics.checkNotNullParameter(position, "position");
            return new TickData(position, fallDistance, motionX, motionY, motionZ, onGround, isCollidedHorizontally);
        }

        public static /* synthetic */ TickData copy$default(TickData tickData, Vec3 vec3, float f, double d2, double d3, double d4, boolean bl, boolean bl2, int n, Object object) {
            if ((n & 1) != 0) {
                vec3 = tickData.position;
            }
            if ((n & 2) != 0) {
                f = tickData.fallDistance;
            }
            if ((n & 4) != 0) {
                d2 = tickData.motionX;
            }
            if ((n & 8) != 0) {
                d3 = tickData.motionY;
            }
            if ((n & 0x10) != 0) {
                d4 = tickData.motionZ;
            }
            if ((n & 0x20) != 0) {
                bl = tickData.onGround;
            }
            if ((n & 0x40) != 0) {
                bl2 = tickData.isCollidedHorizontally;
            }
            return tickData.copy(vec3, f, d2, d3, d4, bl, bl2);
        }

        @NotNull
        public String toString() {
            return "TickData(position=" + this.position + ", fallDistance=" + this.fallDistance + ", motionX=" + this.motionX + ", motionY=" + this.motionY + ", motionZ=" + this.motionZ + ", onGround=" + this.onGround + ", isCollidedHorizontally=" + this.isCollidedHorizontally + ")";
        }

        public int hashCode() {
            int result2 = this.position.hashCode();
            result2 = result2 * 31 + Float.hashCode(this.fallDistance);
            result2 = result2 * 31 + Double.hashCode(this.motionX);
            result2 = result2 * 31 + Double.hashCode(this.motionY);
            result2 = result2 * 31 + Double.hashCode(this.motionZ);
            result2 = result2 * 31 + Boolean.hashCode(this.onGround);
            result2 = result2 * 31 + Boolean.hashCode(this.isCollidedHorizontally);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TickData)) {
                return false;
            }
            TickData tickData = (TickData)other;
            if (!Intrinsics.areEqual(this.position, tickData.position)) {
                return false;
            }
            if (Float.compare(this.fallDistance, tickData.fallDistance) != 0) {
                return false;
            }
            if (Double.compare(this.motionX, tickData.motionX) != 0) {
                return false;
            }
            if (Double.compare(this.motionY, tickData.motionY) != 0) {
                return false;
            }
            if (Double.compare(this.motionZ, tickData.motionZ) != 0) {
                return false;
            }
            if (this.onGround != tickData.onGround) {
                return false;
            }
            return this.isCollidedHorizontally == tickData.isCollidedHorizontally;
        }
    }
}

