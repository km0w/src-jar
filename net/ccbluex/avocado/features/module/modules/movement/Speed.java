/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.StrafeEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.SpeedMode;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.aac.AACHop3313;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.aac.AACHop350;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.aac.AACHop4;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.aac.AACHop5;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.hypixel.HypixelHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.hypixel.HypixelLowHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.intave.IntaveHop14;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.matrix.MatrixHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.matrix.MatrixSlowHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.matrix.OldMatrixHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.Boost;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.Frame;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.MiJump;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.NCPBHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.NCPFHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.NCPHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.NCPYPort;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.OnGround;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.SNCPBHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.UNCPHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.ncp.UNCPHopNew;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.other.BlocksMCHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.other.CustomSpeed;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.other.Legit;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.other.SlowHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.other.SpeedGrimCollide;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.other.TeleportCubeCraft;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.spartan.SpartanYPort;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.spectre.SpectreBHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.spectre.SpectreLowHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.spectre.SpectreOnGround;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.verus.VerusFHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.verus.VerusHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.verus.VerusLowHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.verus.VerusLowHopNew;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.vulcan.VulcanGround288;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.vulcan.VulcanHop;
import net.ccbluex.avocado.features.module.modules.movement.speedmodes.vulcan.VulcanLowHop;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\bc\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0098\u0001\u001a\u00030\u0088\u0001H\u0016J\n\u0010\u0099\u0001\u001a\u00030\u0088\u0001H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001b\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001e\u0010\u0017R\u001b\u0010 \u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b!\u0010\u0017R\u001b\u0010#\u001a\u00020$8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u001b\u0010)\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010\u0019\u001a\u0004\b*\u0010\u0017R\u001b\u0010,\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b-\u0010\fR\u001b\u00100\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b1\u0010\fR\u001b\u00103\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b5\u0010/\u001a\u0004\b4\u0010\fR\u001b\u00106\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b7\u0010\fR\u001b\u00109\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010/\u001a\u0004\b:\u0010\fR\u001b\u0010<\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b>\u0010\u0019\u001a\u0004\b=\u0010\u0017R\u001b\u0010?\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bA\u0010/\u001a\u0004\b@\u0010\fR\u001b\u0010B\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010\u0019\u001a\u0004\bC\u0010\u0017R\u001b\u0010E\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bG\u0010/\u001a\u0004\bF\u0010\fR\u001b\u0010H\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bJ\u0010\u0019\u001a\u0004\bI\u0010\u0017R\u001b\u0010K\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bM\u0010\u0019\u001a\u0004\bL\u0010\u0017R\u001b\u0010N\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bP\u0010\u0019\u001a\u0004\bO\u0010\u0017R\u001b\u0010Q\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bS\u0010/\u001a\u0004\bR\u0010\fR\u001b\u0010T\u001a\u00020$8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bV\u0010(\u001a\u0004\bU\u0010&R\u001b\u0010W\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bY\u0010/\u001a\u0004\bX\u0010\fR\u001b\u0010Z\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\\\u0010/\u001a\u0004\b[\u0010\fR\u001b\u0010]\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b_\u0010/\u001a\u0004\b^\u0010\fR\u001b\u0010`\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bb\u0010/\u001a\u0004\ba\u0010\fR\u001b\u0010c\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\be\u0010/\u001a\u0004\bd\u0010\fR\u001b\u0010f\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bh\u0010/\u001a\u0004\bg\u0010\fR\u001b\u0010i\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bk\u0010/\u001a\u0004\bj\u0010\fR\u001b\u0010l\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bn\u0010\u0019\u001a\u0004\bm\u0010\u0017R\u001b\u0010o\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bq\u0010/\u001a\u0004\bp\u0010\fR\u001b\u0010r\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bt\u0010/\u001a\u0004\bs\u0010\fR\u001b\u0010u\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bw\u0010/\u001a\u0004\bv\u0010\fR\u001b\u0010x\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bz\u0010/\u001a\u0004\by\u0010\fR\u001b\u0010{\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b}\u0010/\u001a\u0004\b|\u0010\fR\u001c\u0010~\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\r\n\u0005\b\u0080\u0001\u0010/\u001a\u0004\b\u007f\u0010\fR\u001e\u0010\u0081\u0001\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0019\u001a\u0005\b\u0082\u0001\u0010\u0017R\u001e\u0010\u0084\u0001\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0086\u0001\u0010\u0019\u001a\u0005\b\u0085\u0001\u0010\u0017R\u0018\u0010\u0087\u0001\u001a\u00030\u0088\u0001\u00a2\u0006\r\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0088\u0001\u00a2\u0006\r\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u008d\u0001\u0010\u008a\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u0088\u0001\u00a2\u0006\r\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u008f\u0001\u0010\u008a\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u0088\u0001\u00a2\u0006\r\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u0091\u0001\u0010\u008a\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0088\u0001\u00a2\u0006\r\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u0093\u0001\u0010\u008a\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0088\u0001\u00a2\u0006\r\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u0095\u0001\u0010\u008a\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0088\u0001\u00a2\u0006\r\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u0097\u0001\u0010\u008a\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u009b\u00018VX\u0096\u0004\u00a2\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010\u009e\u0001\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\b\u001a\u0006\b\u009f\u0001\u0010\u00a0\u0001R\u0016\u0010\u00a1\u0001\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00a2\u0001\u0010\f\u00a8\u0006\u00a3\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/Speed;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "speedModes", "", "Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "[Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "deprecatedMode", "showDeprecated", "", "getShowDeprecated", "()Z", "showDeprecated$delegate", "Lnet/ccbluex/avocado/config/Value;", "modesList", "mode", "Lnet/ccbluex/avocado/config/ListValue;", "getMode", "()Lnet/ccbluex/avocado/config/ListValue;", "customY", "", "getCustomY", "()F", "customY$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "customGroundStrafe", "getCustomGroundStrafe", "customGroundStrafe$delegate", "customAirStrafe", "getCustomAirStrafe", "customAirStrafe$delegate", "customGroundTimer", "getCustomGroundTimer", "customGroundTimer$delegate", "customAirTimerTick", "", "getCustomAirTimerTick", "()I", "customAirTimerTick$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "customAirTimer", "getCustomAirTimer", "customAirTimer$delegate", "resetXZ", "getResetXZ", "resetXZ$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "resetY", "getResetY", "resetY$delegate", "notOnConsuming", "getNotOnConsuming", "notOnConsuming$delegate", "notOnFalling", "getNotOnFalling", "notOnFalling$delegate", "notOnVoid", "getNotOnVoid", "notOnVoid$delegate", "cubecraftPortLength", "getCubecraftPortLength", "cubecraftPortLength$delegate", "boost", "getBoost", "boost$delegate", "initialBoostMultiplier", "getInitialBoostMultiplier", "initialBoostMultiplier$delegate", "intaveLowHop", "getIntaveLowHop", "intaveLowHop$delegate", "strafeStrength", "getStrafeStrength", "strafeStrength$delegate", "groundTimer", "getGroundTimer", "groundTimer$delegate", "airTimer", "getAirTimer", "airTimer$delegate", "pullDown", "getPullDown", "pullDown$delegate", "onTick", "getOnTick", "onTick$delegate", "onHurt", "getOnHurt", "onHurt$delegate", "shouldBoost", "getShouldBoost", "shouldBoost$delegate", "timerBoost", "getTimerBoost", "timerBoost$delegate", "damageBoost", "getDamageBoost", "damageBoost$delegate", "lowHop", "getLowHop", "lowHop$delegate", "airStrafe", "getAirStrafe", "airStrafe$delegate", "matrixLowHop", "getMatrixLowHop", "matrixLowHop$delegate", "extraGroundBoost", "getExtraGroundBoost", "extraGroundBoost$delegate", "glide", "getGlide", "glide$delegate", "fullStrafe", "getFullStrafe", "fullStrafe$delegate", "bmcLowHop", "getBmcLowHop", "bmcLowHop$delegate", "bmcDamageBoost", "getBmcDamageBoost", "bmcDamageBoost$delegate", "damageLowHop", "getDamageLowHop", "damageLowHop$delegate", "safeY", "getSafeY", "safeY$delegate", "grimCollideBoostSpeed", "getGrimCollideBoostSpeed", "grimCollideBoostSpeed$delegate", "grimCollideShrinkBox", "getGrimCollideShrinkBox", "grimCollideShrinkBox$delegate", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onMotion", "getOnMotion", "onMove", "getOnMove", "tickHandler", "getTickHandler", "onStrafe", "getOnStrafe", "onJump", "getOnJump", "onPacket", "getOnPacket", "onEnable", "onDisable", "tag", "", "getTag", "()Ljava/lang/String;", "modeModule", "getModeModule", "()Lnet/ccbluex/avocado/features/module/modules/movement/speedmodes/SpeedMode;", "sprintManually", "getSprintManually", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSpeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Speed.kt\nnet/ccbluex/avocado/features/module/modules/movement/Speed\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,279:1\n1#2:280\n1137#3,2:281\n3829#3:283\n4344#3,2:284\n11165#3:292\n11500#3,3:293\n1557#4:286\n1628#4,3:287\n37#5,2:290\n37#5,2:296\n22#6,7:298\n22#6,7:305\n22#6,7:312\n22#6,7:319\n22#6,7:326\n22#6,7:333\n22#6,7:340\n*S KotlinDebug\n*F\n+ 1 Speed.kt\nnet/ccbluex/avocado/features/module/modules/movement/Speed\n*L\n121#1:281,2\n122#1:283\n122#1:284,2\n127#1:292\n127#1:293,3\n122#1:286\n122#1:287,3\n122#1:290,2\n127#1:296,2\n192#1:298,7\n204#1:305,7\n216#1:312,7\n223#1:319,7\n230#1:326,7\n237#1:333,7\n244#1:340,7\n*E\n"})
public final class Speed
extends Module {
    @NotNull
    public static final Speed INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final SpeedMode[] speedModes;
    @NotNull
    private static final SpeedMode[] deprecatedMode;
    @NotNull
    private static final Value showDeprecated$delegate;
    @NotNull
    private static SpeedMode[] modesList;
    @NotNull
    private static final ListValue mode;
    @NotNull
    private static final FloatValue customY$delegate;
    @NotNull
    private static final FloatValue customGroundStrafe$delegate;
    @NotNull
    private static final FloatValue customAirStrafe$delegate;
    @NotNull
    private static final FloatValue customGroundTimer$delegate;
    @NotNull
    private static final IntValue customAirTimerTick$delegate;
    @NotNull
    private static final FloatValue customAirTimer$delegate;
    @NotNull
    private static final BoolValue resetXZ$delegate;
    @NotNull
    private static final BoolValue resetY$delegate;
    @NotNull
    private static final BoolValue notOnConsuming$delegate;
    @NotNull
    private static final BoolValue notOnFalling$delegate;
    @NotNull
    private static final BoolValue notOnVoid$delegate;
    @NotNull
    private static final FloatValue cubecraftPortLength$delegate;
    @NotNull
    private static final BoolValue boost$delegate;
    @NotNull
    private static final FloatValue initialBoostMultiplier$delegate;
    @NotNull
    private static final BoolValue intaveLowHop$delegate;
    @NotNull
    private static final FloatValue strafeStrength$delegate;
    @NotNull
    private static final FloatValue groundTimer$delegate;
    @NotNull
    private static final FloatValue airTimer$delegate;
    @NotNull
    private static final BoolValue pullDown$delegate;
    @NotNull
    private static final IntValue onTick$delegate;
    @NotNull
    private static final BoolValue onHurt$delegate;
    @NotNull
    private static final BoolValue shouldBoost$delegate;
    @NotNull
    private static final BoolValue timerBoost$delegate;
    @NotNull
    private static final BoolValue damageBoost$delegate;
    @NotNull
    private static final BoolValue lowHop$delegate;
    @NotNull
    private static final BoolValue airStrafe$delegate;
    @NotNull
    private static final BoolValue matrixLowHop$delegate;
    @NotNull
    private static final FloatValue extraGroundBoost$delegate;
    @NotNull
    private static final BoolValue glide$delegate;
    @NotNull
    private static final BoolValue fullStrafe$delegate;
    @NotNull
    private static final BoolValue bmcLowHop$delegate;
    @NotNull
    private static final BoolValue bmcDamageBoost$delegate;
    @NotNull
    private static final BoolValue damageLowHop$delegate;
    @NotNull
    private static final BoolValue safeY$delegate;
    @NotNull
    private static final FloatValue grimCollideBoostSpeed$delegate;
    @NotNull
    private static final FloatValue grimCollideShrinkBox$delegate;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit tickHandler;
    @NotNull
    private static final Unit onStrafe;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onPacket;

    private Speed() {
        super("Speed", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getShowDeprecated() {
        return (Boolean)showDeprecated$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @NotNull
    public final ListValue getMode() {
        return mode;
    }

    public final float getCustomY() {
        return ((Number)customY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    public final float getCustomGroundStrafe() {
        return ((Number)customGroundStrafe$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    public final float getCustomAirStrafe() {
        return ((Number)customAirStrafe$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    public final float getCustomGroundTimer() {
        return ((Number)customGroundTimer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    public final int getCustomAirTimerTick() {
        return ((Number)customAirTimerTick$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    public final float getCustomAirTimer() {
        return ((Number)customAirTimer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    public final boolean getResetXZ() {
        return (Boolean)resetXZ$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    public final boolean getResetY() {
        return (Boolean)resetY$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    public final boolean getNotOnConsuming() {
        return (Boolean)notOnConsuming$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    public final boolean getNotOnFalling() {
        return (Boolean)notOnFalling$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    public final boolean getNotOnVoid() {
        return (Boolean)notOnVoid$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    public final float getCubecraftPortLength() {
        return ((Number)cubecraftPortLength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).floatValue();
    }

    public final boolean getBoost() {
        return (Boolean)boost$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    public final float getInitialBoostMultiplier() {
        return ((Number)initialBoostMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14])).floatValue();
    }

    public final boolean getIntaveLowHop() {
        return (Boolean)intaveLowHop$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[15]);
    }

    public final float getStrafeStrength() {
        return ((Number)strafeStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).floatValue();
    }

    public final float getGroundTimer() {
        return ((Number)groundTimer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17])).floatValue();
    }

    public final float getAirTimer() {
        return ((Number)airTimer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18])).floatValue();
    }

    private final boolean getPullDown() {
        return (Boolean)pullDown$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    public final int getOnTick() {
        return ((Number)onTick$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[20])).intValue();
    }

    public final boolean getOnHurt() {
        return (Boolean)onHurt$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[21]);
    }

    public final boolean getShouldBoost() {
        return (Boolean)shouldBoost$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[22]);
    }

    public final boolean getTimerBoost() {
        return (Boolean)timerBoost$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[23]);
    }

    public final boolean getDamageBoost() {
        return (Boolean)damageBoost$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[24]);
    }

    public final boolean getLowHop() {
        return (Boolean)lowHop$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[25]);
    }

    public final boolean getAirStrafe() {
        return (Boolean)airStrafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[26]);
    }

    public final boolean getMatrixLowHop() {
        return (Boolean)matrixLowHop$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[27]);
    }

    public final float getExtraGroundBoost() {
        return ((Number)extraGroundBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[28])).floatValue();
    }

    public final boolean getGlide() {
        return (Boolean)glide$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[29]);
    }

    public final boolean getFullStrafe() {
        return (Boolean)fullStrafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[30]);
    }

    public final boolean getBmcLowHop() {
        return (Boolean)bmcLowHop$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[31]);
    }

    public final boolean getBmcDamageBoost() {
        return (Boolean)bmcDamageBoost$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[32]);
    }

    public final boolean getDamageLowHop() {
        return (Boolean)damageLowHop$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[33]);
    }

    public final boolean getSafeY() {
        return (Boolean)safeY$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[34]);
    }

    public final float getGrimCollideBoostSpeed() {
        return ((Number)grimCollideBoostSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[35])).floatValue();
    }

    public final float getGrimCollideShrinkBox() {
        return ((Number)grimCollideShrinkBox$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[36])).floatValue();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getTickHandler() {
        return tickHandler;
    }

    @NotNull
    public final Unit getOnStrafe() {
        return onStrafe;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    public void onEnable() {
        if (this.getMc().thePlayer == null) {
            return;
        }
        this.getMc().timer.timerSpeed = 1.0f;
        this.getModeModule().onEnable();
    }

    @Override
    public void onDisable() {
        if (this.getMc().thePlayer == null) {
            return;
        }
        this.getMc().timer.timerSpeed = 1.0f;
        this.getMc().thePlayer.speedInAir = 0.02f;
        this.getModeModule().onDisable();
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)mode.get();
    }

    private final SpeedMode getModeModule() {
        SpeedMode speedMode;
        block1: {
            SpeedMode[] speedModeArray = speedModes;
            int n = speedModeArray.length;
            for (int j = 0; j < n; ++j) {
                SpeedMode speedMode2;
                SpeedMode it = speedMode2 = speedModeArray[j];
                boolean bl = false;
                if (!Intrinsics.areEqual(it.getModeName(), mode.get())) continue;
                speedMode = speedMode2;
                break block1;
            }
            speedMode = null;
        }
        Intrinsics.checkNotNull(speedMode);
        return speedMode;
    }

    private final boolean getSprintManually() {
        Legit[] legitArray = new Legit[]{Legit.INSTANCE};
        return ArraysKt.contains(legitArray, this.getModeModule());
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit showDeprecated_delegate$lambda$3(boolean value) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv;
        void element$iv;
        SpeedMode[] $this$first$iv;
        ListValue listValue;
        block4: {
            SpeedMode[] speedModeArray = modesList;
            listValue = mode;
            boolean $i$f$first = false;
            int n = $this$first$iv.length;
            for (int j = 0; j < n; ++j) {
                void it = element$iv = $this$first$iv[j];
                int n2 = 0;
                if (!(!ArraysKt.contains(deprecatedMode, it))) {
                    continue;
                }
                break block4;
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        listValue.changeValue(element$iv.getModeName());
        $this$first$iv = modesList;
        listValue = mode;
        boolean $i$f$filter = false;
        void var3_5 = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (SpeedMode element$iv$iv : $this$filterTo$iv$iv) {
            void it = element$iv$iv;
            boolean bl = false;
            if (!(value || !ArraysKt.contains(deprecatedMode, it))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$map = false;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            SpeedMode element$iv$iv;
            element$iv$iv = (SpeedMode)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getModeName());
        }
        Collection $this$toTypedArray$iv = (List)destination$iv$iv;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        listValue.updateValues(thisCollection$iv.toArray(new String[0]));
        return Unit.INSTANCE;
    }

    private static final boolean customY_delegate$lambda$5() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean customGroundStrafe_delegate$lambda$6() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean customAirStrafe_delegate$lambda$7() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean customGroundTimer_delegate$lambda$8() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean customAirTimerTick_delegate$lambda$9() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean customAirTimer_delegate$lambda$10() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean resetXZ_delegate$lambda$11() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean resetY_delegate$lambda$12() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean notOnConsuming_delegate$lambda$13() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean notOnFalling_delegate$lambda$14() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean notOnVoid_delegate$lambda$15() {
        return Intrinsics.areEqual(mode.get(), "Custom");
    }

    private static final boolean cubecraftPortLength_delegate$lambda$16() {
        return Intrinsics.areEqual(mode.get(), "TeleportCubeCraft");
    }

    private static final boolean boost_delegate$lambda$17() {
        return Intrinsics.areEqual(mode.get(), "IntaveHop14");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean initialBoostMultiplier_delegate$lambda$18() {
        if (!INSTANCE.getBoost()) return false;
        if (!Intrinsics.areEqual(mode.get(), "IntaveHop14")) return false;
        return true;
    }

    private static final boolean intaveLowHop_delegate$lambda$19() {
        return Intrinsics.areEqual(mode.get(), "IntaveHop14");
    }

    private static final boolean strafeStrength_delegate$lambda$20() {
        return Intrinsics.areEqual(mode.get(), "IntaveHop14");
    }

    private static final boolean groundTimer_delegate$lambda$21() {
        return Intrinsics.areEqual(mode.get(), "IntaveHop14");
    }

    private static final boolean airTimer_delegate$lambda$22() {
        return Intrinsics.areEqual(mode.get(), "IntaveHop14");
    }

    private static final boolean pullDown_delegate$lambda$23() {
        return Intrinsics.areEqual(mode.get(), "UNCPHopNew");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean onTick_delegate$lambda$24() {
        if (!INSTANCE.getPullDown()) return false;
        if (!Intrinsics.areEqual(mode.get(), "UNCPHopNew")) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean onHurt_delegate$lambda$25() {
        if (!INSTANCE.getPullDown()) return false;
        if (!Intrinsics.areEqual(mode.get(), "UNCPHopNew")) return false;
        return true;
    }

    private static final boolean shouldBoost_delegate$lambda$26() {
        return Intrinsics.areEqual(mode.get(), "UNCPHopNew");
    }

    private static final boolean timerBoost_delegate$lambda$27() {
        return Intrinsics.areEqual(mode.get(), "UNCPHopNew");
    }

    private static final boolean damageBoost_delegate$lambda$28() {
        return Intrinsics.areEqual(mode.get(), "UNCPHopNew");
    }

    private static final boolean lowHop_delegate$lambda$29() {
        return Intrinsics.areEqual(mode.get(), "UNCPHopNew");
    }

    private static final boolean airStrafe_delegate$lambda$30() {
        return Intrinsics.areEqual(mode.get(), "UNCPHopNew");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean matrixLowHop_delegate$lambda$31() {
        if (Intrinsics.areEqual(mode.get(), "MatrixHop")) return true;
        if (!Intrinsics.areEqual(mode.get(), "MatrixSlowHop")) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean extraGroundBoost_delegate$lambda$32() {
        if (Intrinsics.areEqual(mode.get(), "MatrixHop")) return true;
        if (!Intrinsics.areEqual(mode.get(), "MatrixSlowHop")) return false;
        return true;
    }

    private static final boolean glide_delegate$lambda$33() {
        return Intrinsics.areEqual(mode.get(), "HypixelLowHop");
    }

    private static final boolean fullStrafe_delegate$lambda$34() {
        return Intrinsics.areEqual(mode.get(), "BlocksMCHop");
    }

    private static final boolean bmcLowHop_delegate$lambda$35() {
        return Intrinsics.areEqual(mode.get(), "BlocksMCHop");
    }

    private static final boolean bmcDamageBoost_delegate$lambda$36() {
        return Intrinsics.areEqual(mode.get(), "BlocksMCHop");
    }

    private static final boolean damageLowHop_delegate$lambda$37() {
        return Intrinsics.areEqual(mode.get(), "BlocksMCHop");
    }

    private static final boolean safeY_delegate$lambda$38() {
        return Intrinsics.areEqual(mode.get(), "BlocksMCHop");
    }

    private static final boolean grimCollideBoostSpeed_delegate$lambda$39() {
        return Intrinsics.areEqual(mode.get(), "GrimCollide");
    }

    private static final boolean grimCollideShrinkBox_delegate$lambda$40() {
        return Intrinsics.areEqual(mode.get(), "GrimCollide");
    }

    private static final Unit onUpdate$lambda$41(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Speed.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (thePlayer.isSneaking()) {
            return Unit.INSTANCE;
        }
        if (PlayerExtensionKt.isMoving(thePlayer) && !INSTANCE.getSprintManually()) {
            thePlayer.setSprinting(true);
        }
        INSTANCE.getModeModule().onUpdate();
        return Unit.INSTANCE;
    }

    private static final Unit onMotion$lambda$42(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Speed.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (thePlayer.isSneaking() || event2.getEventState() != EventState.PRE) {
            return Unit.INSTANCE;
        }
        if (PlayerExtensionKt.isMoving(thePlayer) && !INSTANCE.getSprintManually()) {
            thePlayer.setSprinting(true);
        }
        INSTANCE.getModeModule().onMotion();
        return Unit.INSTANCE;
    }

    private static final Unit onMove$lambda$43(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Speed.INSTANCE.getMc().thePlayer;
        boolean bl = entityPlayerSP != null ? entityPlayerSP.isSneaking() : false;
        if (bl) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onMove(event2);
        return Unit.INSTANCE;
    }

    private static final Unit tickHandler$lambda$44(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Speed.INSTANCE.getMc().thePlayer;
        boolean bl = entityPlayerSP != null ? entityPlayerSP.isSneaking() : false;
        if (bl) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onTick();
        return Unit.INSTANCE;
    }

    private static final Unit onStrafe$lambda$45(StrafeEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Speed.INSTANCE.getMc().thePlayer;
        boolean bl = entityPlayerSP != null ? entityPlayerSP.isSneaking() : false;
        if (bl) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onStrafe();
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$46(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Speed.INSTANCE.getMc().thePlayer;
        boolean bl = entityPlayerSP != null ? entityPlayerSP.isSneaking() : false;
        if (bl) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onJump(event2);
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$47(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Speed.INSTANCE.getMc().thePlayer;
        boolean bl = entityPlayerSP != null ? entityPlayerSP.isSneaking() : false;
        if (bl) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onPacket(event2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        Listenable $this$handler_u24default$iv;
        Collection<String> collection;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Speed.class, "showDeprecated", "getShowDeprecated()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "customY", "getCustomY()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "customGroundStrafe", "getCustomGroundStrafe()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "customAirStrafe", "getCustomAirStrafe()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "customGroundTimer", "getCustomGroundTimer()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "customAirTimerTick", "getCustomAirTimerTick()I", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "customAirTimer", "getCustomAirTimer()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "resetXZ", "getResetXZ()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "resetY", "getResetY()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "notOnConsuming", "getNotOnConsuming()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "notOnFalling", "getNotOnFalling()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "notOnVoid", "getNotOnVoid()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "cubecraftPortLength", "getCubecraftPortLength()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "boost", "getBoost()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "initialBoostMultiplier", "getInitialBoostMultiplier()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "intaveLowHop", "getIntaveLowHop()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "strafeStrength", "getStrafeStrength()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "groundTimer", "getGroundTimer()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "airTimer", "getAirTimer()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "pullDown", "getPullDown()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "onTick", "getOnTick()I", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "onHurt", "getOnHurt()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "shouldBoost", "getShouldBoost()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "timerBoost", "getTimerBoost()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "damageBoost", "getDamageBoost()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "lowHop", "getLowHop()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "airStrafe", "getAirStrafe()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "matrixLowHop", "getMatrixLowHop()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "extraGroundBoost", "getExtraGroundBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "glide", "getGlide()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "fullStrafe", "getFullStrafe()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "bmcLowHop", "getBmcLowHop()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "bmcDamageBoost", "getBmcDamageBoost()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "damageLowHop", "getDamageLowHop()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "safeY", "getSafeY()Z", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "grimCollideBoostSpeed", "getGrimCollideBoostSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Speed.class, "grimCollideShrinkBox", "getGrimCollideShrinkBox()F", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new Speed();
        objectArray = new SpeedMode[]{NCPBHop.INSTANCE, NCPFHop.INSTANCE, SNCPBHop.INSTANCE, NCPHop.INSTANCE, NCPYPort.INSTANCE, UNCPHop.INSTANCE, UNCPHopNew.INSTANCE, AACHop3313.INSTANCE, AACHop350.INSTANCE, AACHop4.INSTANCE, AACHop5.INSTANCE, SpartanYPort.INSTANCE, SpectreLowHop.INSTANCE, SpectreBHop.INSTANCE, SpectreOnGround.INSTANCE, VerusHop.INSTANCE, VerusFHop.INSTANCE, VerusLowHop.INSTANCE, VerusLowHopNew.INSTANCE, VulcanHop.INSTANCE, VulcanLowHop.INSTANCE, VulcanGround288.INSTANCE, OldMatrixHop.INSTANCE, MatrixHop.INSTANCE, MatrixSlowHop.INSTANCE, IntaveHop14.INSTANCE, TeleportCubeCraft.INSTANCE, HypixelHop.INSTANCE, HypixelLowHop.INSTANCE, BlocksMCHop.INSTANCE, Boost.INSTANCE, Frame.INSTANCE, MiJump.INSTANCE, OnGround.INSTANCE, SlowHop.INSTANCE, Legit.INSTANCE, CustomSpeed.INSTANCE, SpeedGrimCollide.INSTANCE};
        speedModes = objectArray;
        objectArray = new SpeedMode[]{TeleportCubeCraft.INSTANCE, OldMatrixHop.INSTANCE, VerusLowHop.INSTANCE, SpectreLowHop.INSTANCE, SpectreBHop.INSTANCE, SpectreOnGround.INSTANCE, AACHop3313.INSTANCE, AACHop350.INSTANCE, AACHop4.INSTANCE, NCPBHop.INSTANCE, NCPFHop.INSTANCE, SNCPBHop.INSTANCE, NCPHop.INSTANCE, NCPYPort.INSTANCE, MiJump.INSTANCE, Frame.INSTANCE};
        deprecatedMode = objectArray;
        showDeprecated$delegate = Configurable.boolean$default(INSTANCE, "DeprecatedMode", true, null, 4, null).onChanged(Speed::showDeprecated_delegate$lambda$3);
        modesList = speedModes;
        objectArray = modesList;
        String string = "Mode";
        Configurable configurable = INSTANCE;
        boolean $i$f$map = false;
        void var2_4 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(((void)$this$map$iv).length);
        boolean $i$f$mapTo = false;
        int n = ((void)$this$mapTo$iv$iv).length;
        for (int j = 0; j < n; ++j) {
            void it;
            void item$iv$iv;
            void var8_11 = item$iv$iv = $this$mapTo$iv$iv[j];
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getModeName());
        }
        collection = (List)destination$iv$iv;
        Object $this$toTypedArray$iv = collection;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        mode = Configurable.choices$default(configurable, string, thisCollection$iv.toArray(new String[0]), "NCPBHop", null, 8, null);
        customY$delegate = Configurable.float$default(INSTANCE, "CustomY", 0.42f, RangesKt.rangeTo(0.0f, 4.0f), null, Speed::customY_delegate$lambda$5, 8, null);
        customGroundStrafe$delegate = Configurable.float$default(INSTANCE, "CustomGroundStrafe", 1.6f, RangesKt.rangeTo(0.0f, 2.0f), null, Speed::customGroundStrafe_delegate$lambda$6, 8, null);
        customAirStrafe$delegate = Configurable.float$default(INSTANCE, "CustomAirStrafe", 0.0f, RangesKt.rangeTo(0.0f, 2.0f), null, Speed::customAirStrafe_delegate$lambda$7, 8, null);
        customGroundTimer$delegate = Configurable.float$default(INSTANCE, "CustomGroundTimer", 1.0f, RangesKt.rangeTo(0.1f, 2.0f), null, Speed::customGroundTimer_delegate$lambda$8, 8, null);
        customAirTimerTick$delegate = Configurable.int$default(INSTANCE, "CustomAirTimerTick", 5, new IntRange(1, 20), null, Speed::customAirTimerTick_delegate$lambda$9, 8, null);
        customAirTimer$delegate = Configurable.float$default(INSTANCE, "CustomAirTimer", 1.0f, RangesKt.rangeTo(0.1f, 2.0f), null, Speed::customAirTimer_delegate$lambda$10, 8, null);
        resetXZ$delegate = INSTANCE.boolean("ResetXZ", false, Speed::resetXZ_delegate$lambda$11);
        resetY$delegate = INSTANCE.boolean("ResetY", false, Speed::resetY_delegate$lambda$12);
        notOnConsuming$delegate = INSTANCE.boolean("NotOnConsuming", false, Speed::notOnConsuming_delegate$lambda$13);
        notOnFalling$delegate = INSTANCE.boolean("NotOnFalling", false, Speed::notOnFalling_delegate$lambda$14);
        notOnVoid$delegate = INSTANCE.boolean("NotOnVoid", true, Speed::notOnVoid_delegate$lambda$15);
        cubecraftPortLength$delegate = Configurable.float$default(INSTANCE, "CubeCraft-PortLength", 1.0f, RangesKt.rangeTo(0.1f, 2.0f), null, Speed::cubecraftPortLength_delegate$lambda$16, 8, null);
        boost$delegate = INSTANCE.boolean("Boost", true, Speed::boost_delegate$lambda$17);
        initialBoostMultiplier$delegate = Configurable.float$default(INSTANCE, "InitialBoostMultiplier", 1.0f, RangesKt.rangeTo(0.01f, 10.0f), null, Speed::initialBoostMultiplier_delegate$lambda$18, 8, null);
        intaveLowHop$delegate = INSTANCE.boolean("LowHop", true, Speed::intaveLowHop_delegate$lambda$19);
        strafeStrength$delegate = Configurable.float$default(INSTANCE, "StrafeStrength", 0.29f, RangesKt.rangeTo(0.1f, 0.29f), null, Speed::strafeStrength_delegate$lambda$20, 8, null);
        groundTimer$delegate = Configurable.float$default(INSTANCE, "GroundTimer", 0.5f, RangesKt.rangeTo(0.1f, 5.0f), null, Speed::groundTimer_delegate$lambda$21, 8, null);
        airTimer$delegate = Configurable.float$default(INSTANCE, "AirTimer", 1.09f, RangesKt.rangeTo(0.1f, 5.0f), null, Speed::airTimer_delegate$lambda$22, 8, null);
        pullDown$delegate = INSTANCE.boolean("PullDown", true, Speed::pullDown_delegate$lambda$23);
        onTick$delegate = Configurable.int$default(INSTANCE, "OnTick", 5, new IntRange(5, 9), null, Speed::onTick_delegate$lambda$24, 8, null);
        onHurt$delegate = INSTANCE.boolean("OnHurt", true, Speed::onHurt_delegate$lambda$25);
        shouldBoost$delegate = INSTANCE.boolean("ShouldBoost", true, Speed::shouldBoost_delegate$lambda$26);
        timerBoost$delegate = INSTANCE.boolean("TimerBoost", true, Speed::timerBoost_delegate$lambda$27);
        damageBoost$delegate = INSTANCE.boolean("DamageBoost", true, Speed::damageBoost_delegate$lambda$28);
        lowHop$delegate = INSTANCE.boolean("LowHop", true, Speed::lowHop_delegate$lambda$29);
        airStrafe$delegate = INSTANCE.boolean("AirStrafe", true, Speed::airStrafe_delegate$lambda$30);
        matrixLowHop$delegate = INSTANCE.boolean("LowHop", true, Speed::matrixLowHop_delegate$lambda$31);
        extraGroundBoost$delegate = Configurable.float$default(INSTANCE, "ExtraGroundBoost", 0.2f, RangesKt.rangeTo(0.0f, 0.5f), null, Speed::extraGroundBoost_delegate$lambda$32, 8, null);
        glide$delegate = INSTANCE.boolean("Glide", true, Speed::glide_delegate$lambda$33);
        fullStrafe$delegate = INSTANCE.boolean("FullStrafe", true, Speed::fullStrafe_delegate$lambda$34);
        bmcLowHop$delegate = INSTANCE.boolean("LowHop", true, Speed::bmcLowHop_delegate$lambda$35);
        bmcDamageBoost$delegate = INSTANCE.boolean("DamageBoost", true, Speed::bmcDamageBoost_delegate$lambda$36);
        damageLowHop$delegate = INSTANCE.boolean("DamageLowHop", false, Speed::damageLowHop_delegate$lambda$37);
        safeY$delegate = INSTANCE.boolean("SafeY", true, Speed::safeY_delegate$lambda$38);
        grimCollideBoostSpeed$delegate = Configurable.float$default(INSTANCE, "GrimCollide-BoostSpeed", 0.08f, RangesKt.rangeTo(0.01f, 0.08f), null, Speed::grimCollideBoostSpeed_delegate$lambda$39, 8, null);
        grimCollideShrinkBox$delegate = Configurable.float$default(INSTANCE, "GrimCollide-ShrinkBox", 0.5f, RangesKt.rangeTo(0.1f, 2.0f), null, Speed::grimCollideShrinkBox_delegate$lambda$40, 8, null);
        $this$toTypedArray$iv = INSTANCE;
        Function1<Event, Unit> action$iv = Speed::onUpdate$lambda$41;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Speed::onMotion$lambda$42;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Speed::onMove$lambda$43;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Speed::tickHandler$lambda$44;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        tickHandler = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Speed::onStrafe$lambda$45;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StrafeEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStrafe = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Speed::onJump$lambda$46;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Speed::onPacket$lambda$47;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

