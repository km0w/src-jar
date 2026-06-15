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
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\"\u001a\u00020#H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010$\u001a\u00020#\u00a2\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0013\u0010(\u001a\u00020#\u00a2\u0006\n\n\u0002\u0010'\u001a\u0004\b)\u0010&R\u0013\u0010*\u001a\u00020#\u00a2\u0006\n\n\u0002\u0010'\u001a\u0004\b+\u0010&R\u0014\u0010,\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b-\u0010\u0007\u00a8\u0006."}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/Criticals;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "hurtTime", "getHurtTime", "hurtTime$delegate", "customMotionY", "", "getCustomMotionY", "()F", "customMotionY$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "msTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "getMsTimer", "()Lnet/ccbluex/avocado/utils/timing/MSTimer;", "attacked", "", "ticks", "editValues", "", "onEnable", "", "onMotion", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onAttack", "getOnAttack", "onPacket", "getOnPacket", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nCriticals.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Criticals.kt\nnet/ccbluex/avocado/features/module/modules/combat/Criticals\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,164:1\n22#2,7:165\n22#2,7:172\n22#2,7:179\n*S KotlinDebug\n*F\n+ 1 Criticals.kt\nnet/ccbluex/avocado/features/module/modules/combat/Criticals\n*L\n59#1:165,7\n79#1:172,7\n154#1:179,7\n*E\n"})
public final class Criticals
extends Module {
    @NotNull
    public static final Criticals INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final IntValue hurtTime$delegate;
    @NotNull
    private static final FloatValue customMotionY$delegate;
    @NotNull
    private static final MSTimer msTimer;
    private static boolean attacked;
    private static int ticks;
    @NotNull
    private static final double[] editValues;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onAttack;
    @NotNull
    private static final Unit onPacket;

    private Criticals() {
        super("Criticals", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getHurtTime() {
        return ((Number)hurtTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final float getCustomMotionY() {
        return ((Number)customMotionY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    @NotNull
    public final MSTimer getMsTimer() {
        return msTimer;
    }

    @Override
    public void onEnable() {
        if (Intrinsics.areEqual(this.getMode(), "NoGround")) {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            PlayerExtensionKt.tryJump(entityPlayerSP);
        }
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private static final boolean customMotionY_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "CustomMotion");
    }

    private static final Unit onMotion$lambda$1(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        if (Intrinsics.areEqual(string, "edit") && event2.getEventState() == EventState.PRE) {
            EntityPlayerSP entityPlayerSP = Criticals.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return Unit.INSTANCE;
            }
            EntityPlayerSP thePlayer = entityPlayerSP;
            if (thePlayer.onGround && attacked) {
                int n = ticks;
                ticks = n + 1;
                switch (ticks) {
                    case 1: {
                        event2.setY(event2.getY() + editValues[0]);
                        break;
                    }
                    case 2: {
                        event2.setY(event2.getY() + editValues[1]);
                        attacked = false;
                    }
                }
                event2.setOnGround(false);
            } else {
                attacked = false;
                ticks = 0;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onAttack$lambda$2(AttackEvent event2) {
        block42: {
            Entity entity;
            EntityPlayerSP thePlayer;
            block44: {
                block43: {
                    Intrinsics.checkNotNullParameter(event2, "event");
                    if (!(event2.getTargetEntity() instanceof EntityLivingBase)) break block42;
                    EntityPlayerSP entityPlayerSP = Criticals.INSTANCE.getMc().thePlayer;
                    if (entityPlayerSP == null) {
                        return Unit.INSTANCE;
                    }
                    thePlayer = entityPlayerSP;
                    entity = event2.getTargetEntity();
                    if (!thePlayer.onGround || thePlayer.isOnLadder() || thePlayer.isInWeb || PlayerExtensionKt.isInLiquid(thePlayer) || thePlayer.ridingEntity != null || ((EntityLivingBase)entity).hurtTime > INSTANCE.getHurtTime() || Fly.INSTANCE.handleEvents()) break block43;
                    if (msTimer.hasTimePassed(INSTANCE.getDelay())) break block44;
                }
                return Unit.INSTANCE;
            }
            double x = MathExtensionsKt.component1(thePlayer);
            double y = MathExtensionsKt.component2(thePlayer);
            double z = MathExtensionsKt.component3(thePlayer);
            String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            switch (string) {
                case "packet": {
                    Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.0625, z, true), new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false)};
                    PacketUtils.sendPackets$default(packetArray, false, 2, null);
                    thePlayer.onCriticalHit(entity);
                    break;
                }
                case "ncppacket": {
                    Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.11, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.1100013579, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y + 1.3579E-6, z, false)};
                    PacketUtils.sendPackets$default(packetArray, false, 2, null);
                    Criticals.INSTANCE.getMc().thePlayer.onCriticalHit(entity);
                    break;
                }
                case "blocksmc": {
                    Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.001091981, z, true), new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false)};
                    PacketUtils.sendPackets$default(packetArray, false, 2, null);
                    break;
                }
                case "blocksmc2": {
                    if (thePlayer.ticksExisted % 4 != 0) break;
                    Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.0011, z, true), new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false)};
                    PacketUtils.sendPackets$default(packetArray, false, 2, null);
                    break;
                }
                case "hop": {
                    thePlayer.motionY = 0.1;
                    thePlayer.fallDistance = 0.1f;
                    thePlayer.onGround = false;
                    break;
                }
                case "tphop": {
                    Packet[] packetArray = new Packet[]{new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.02, z, false), new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.01, z, false)};
                    PacketUtils.sendPackets$default(packetArray, false, 2, null);
                    thePlayer.setPosition(x, y + 0.01, z);
                    break;
                }
                case "jump": {
                    thePlayer.motionY = 0.42;
                    break;
                }
                case "lowjump": {
                    thePlayer.motionY = 0.3425;
                    break;
                }
                case "custommotion": {
                    thePlayer.motionY = INSTANCE.getCustomMotionY();
                    break;
                }
                case "visual": {
                    thePlayer.onCriticalHit(entity);
                    break;
                }
                case "edit": {
                    thePlayer.onCriticalHit(entity);
                    attacked = true;
                }
            }
            msTimer.reset();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$3(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C03PacketPlayer && Intrinsics.areEqual(INSTANCE.getMode(), "NoGround")) {
            ((C03PacketPlayer)packet).onGround = false;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Criticals.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Criticals.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Criticals.class, "hurtTime", "getHurtTime()I", 0)), Reflection.property1(new PropertyReference1Impl(Criticals.class, "customMotionY", "getCustomMotionY()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Criticals();
        object = new String[]{"Packet", "NCPPacket", "BlocksMC", "BlocksMC2", "NoGround", "Hop", "TPHop", "Jump", "LowJump", "CustomMotion", "Visual", "Edit"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Packet", null, 8, null);
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 0, new IntRange(0, 500), null, null, 24, null);
        hurtTime$delegate = Configurable.int$default(INSTANCE, "HurtTime", 10, new IntRange(0, 10), null, null, 24, null);
        customMotionY$delegate = Configurable.float$default(INSTANCE, "Custom-Y", 0.2f, RangesKt.rangeTo(0.01f, 0.42f), null, Criticals::customMotionY_delegate$lambda$0, 8, null);
        msTimer = new MSTimer();
        object = new double[2];
        object[0] = 5.0E-4;
        object[1] = 1.0E-4;
        editValues = (double[])object;
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Criticals::onMotion$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Criticals::onAttack$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Criticals::onPacket$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

